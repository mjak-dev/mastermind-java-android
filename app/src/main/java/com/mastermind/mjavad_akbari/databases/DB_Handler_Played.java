package com.mastermind.mjavad_akbari.databases;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.mastermind.mjavad_akbari.models.Model_StarsCount;

public class DB_Handler_Played extends SQLiteOpenHelper {

    //database is for both of classes
    private static final String DATABASE_NAME = "mastermindGame_database_played";
    private static final int DATABASE_VERSION = 5;
    private static final String TABLE_NAME = "table_played_status";

    private static final String KEY_LEVEL_NO = "level_no";
    private static final String KEY_STAR_COUNT = "star_count";


    public DB_Handler_Played(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);

        //create table if not exists
        createTableIfNotExists();
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ( " +
                KEY_LEVEL_NO + " INTEGER NOT NULL UNIQUE PRIMARY KEY  , " +
                KEY_STAR_COUNT + " INTEGER NOT NULL                       " +
                " ); ";


        db.execSQL(query);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE " + TABLE_NAME);
        onCreate(db);
    }

    //get stars count  : for when win (1star or 2star or 3star)
    public int getStarCount(int level_no) {
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT " + KEY_STAR_COUNT + " FROM " + TABLE_NAME + " WHERE " + KEY_LEVEL_NO + " = " + level_no;
        Cursor cursor = db.rawQuery(query, null);

        //move to first in cursor
        cursor.moveToFirst();
        int columnIndexForStartCount = cursor.getColumnIndex(KEY_STAR_COUNT);
        int starCount = cursor.getInt(columnIndexForStartCount);
        db.close();

        return starCount;
    }

    //add star count for new level
    public void add_starStatus(Model_StarsCount starCount_model) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(KEY_LEVEL_NO, starCount_model.getLevelNo());
        values.put(KEY_STAR_COUNT, starCount_model.getStarsCount());

        //insert data in database
        db.insert(TABLE_NAME, null, values);


        db.close();
    }

    //update star count for level that we have played that
    public void update_starStatus(Model_StarsCount starCount_model) {
        SQLiteDatabase db = this.getWritableDatabase();

//        String query = "UPDATE "+TABLE_NAME+
//                " SET "+KEY_STAR_COUNT+" = "+starCount_model+
//                " where  "+KEY_LEVEL_NO+" = "+starCount_model.getLevelNo();
//        db.execSQL(query);

        ContentValues values = new ContentValues();
        values.put(KEY_STAR_COUNT, starCount_model.getStarsCount());

        db.update(TABLE_NAME, values, KEY_LEVEL_NO + " =? ", new String[]{starCount_model.getLevelNo() + ""});

        db.close();

    }

    //creating table if not exists : check in constructor (when object of this class)
    private void createTableIfNotExists() {
        SQLiteDatabase db = this.getWritableDatabase();

        String query = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ( " +
                KEY_LEVEL_NO + " INTEGER NOT NULL UNIQUE PRIMARY KEY  , " +
                KEY_STAR_COUNT + " INTEGER NOT NULL                       " +
                " ); ";


        db.execSQL(query);

    }


}
