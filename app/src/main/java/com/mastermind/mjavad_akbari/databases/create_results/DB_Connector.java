package com.mastermind.mjavad_akbari.databases.create_results;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.mastermind.mjavad_akbari.models.Model_GameResults;
import com.mastermind.mjavad_akbari.models.Model_min_and_max;

import java.util.ArrayList;
import java.util.List;

public class DB_Connector extends SQLiteOpenHelper
{

    private static final String DATABASE_NAME    = "mastermindGame_database" ;
    private static final int    DATABASE_VERSION = 4;
    private static final String TABLE_NAME       = "table_levels_name";

    private static final String KEY_LEVEL_NO    = "level_no";
    private static final String KEY_NUMBER_1    = "number_1";
    private static final String KEY_NUMBER_2    = "number_2";
    private static final String KEY_NUMBER_3    = "number_3";
    private static final String KEY_NUMBER_4    = "number_4";

    private static final String KEY_MIN_NUM_1    = "min_number_1";
    private static final String KEY_MIN_NUM_2    = "min_number_2";
    private static final String KEY_MIN_NUM_3    = "min_number_3";
    private static final String KEY_MIN_NUM_4    = "min_number_4";

    private static final String KEY_MAX_NUM_1    = "max_number_1";
    private static final String KEY_MAX_NUM_2    = "max_number_2";
    private static final String KEY_MAX_NUM_3    = "max_number_3";
    private static final String KEY_MAX_NUM_4    = "max_number_4";

    private static final String KEY_MINIMUM_NUMBER = "minimum_of_all_numbers";
    private static final String KEY_MAXIMUM_NUMBER = "maximum_of_all_numbers";



    Context context ;

    public DB_Connector(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);

        createTableIfNotExists();

        this.context = context;

    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE IF NOT EXISTS "+TABLE_NAME+" ( " +
                KEY_LEVEL_NO +" INTEGER NOT NULL UNIQUE PRIMARY KEY  , " +
                KEY_NUMBER_1       +" INTEGER NOT NULL                                  , " +
                KEY_NUMBER_2       +" INTEGER NOT NULL                                  , " +
                KEY_NUMBER_3       +" INTEGER NOT NULL                                  , " +
                KEY_NUMBER_4       +" INTEGER NOT NULL                                  , " +
                KEY_MIN_NUM_1      +" INTEGER NOT NULL                                  , " +
                KEY_MIN_NUM_2      +" INTEGER NOT NULL                                  , " +
                KEY_MIN_NUM_3      +" INTEGER NOT NULL                                  , " +
                KEY_MIN_NUM_4      +" INTEGER NOT NULL                                  , " +
                KEY_MAX_NUM_1      +" INTEGER NOT NULL                                  , " +
                KEY_MAX_NUM_2      +" INTEGER NOT NULL                                  , " +
                KEY_MAX_NUM_3      +" INTEGER NOT NULL                                  , " +
                KEY_MAX_NUM_4      +" INTEGER NOT NULL                                  , " +
                KEY_MINIMUM_NUMBER +" INTEGER NOT NULL                                  , " +
                KEY_MAXIMUM_NUMBER +" INTEGER NOT NULL                                    " +
                " ) ; ";

        //execute sql code : execute query
        db.execSQL(query);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS "+TABLE_NAME);
        onCreate(db);
    }

    //creating table if not exists : check in constructor (when object of this class)
    private void createTableIfNotExists() {
        SQLiteDatabase db = this.getWritableDatabase();

        String query = "CREATE TABLE IF NOT EXISTS "+TABLE_NAME+" ( " +
                KEY_LEVEL_NO +" INTEGER NOT NULL UNIQUE PRIMARY KEY  , " +
                KEY_NUMBER_1       +" INTEGER NOT NULL               , " +
                KEY_NUMBER_2       +" INTEGER NOT NULL               , " +
                KEY_NUMBER_3       +" INTEGER NOT NULL               , " +
                KEY_NUMBER_4       +" INTEGER NOT NULL               , " +
                KEY_MIN_NUM_1      +" INTEGER NOT NULL               , " +
                KEY_MIN_NUM_2      +" INTEGER NOT NULL               , " +
                KEY_MIN_NUM_3      +" INTEGER NOT NULL               , " +
                KEY_MIN_NUM_4      +" INTEGER NOT NULL               , " +
                KEY_MAX_NUM_1      +" INTEGER NOT NULL               , " +
                KEY_MAX_NUM_2      +" INTEGER NOT NULL               , " +
                KEY_MAX_NUM_3      +" INTEGER NOT NULL               , " +
                KEY_MAX_NUM_4      +" INTEGER NOT NULL               , " +
                KEY_MINIMUM_NUMBER +" INTEGER NOT NULL               , " +
                KEY_MAXIMUM_NUMBER +" INTEGER NOT NULL               " +
                " ) ; ";

        //execute sql code : execute query
        db.execSQL(query);

    }

    //for adding new Level
    public void addLevel(Model_GameResults results)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(KEY_LEVEL_NO,results.getLevelNo());

        values.put(KEY_NUMBER_1,results.getNumber1());
        values.put(KEY_NUMBER_2,results.getNumber2());
        values.put(KEY_NUMBER_3,results.getNumber3());
        values.put(KEY_NUMBER_4,results.getNumber4());

        values.put(KEY_MIN_NUM_1,results.getMinAndMaxNumber1().getMinimum());
        values.put(KEY_MIN_NUM_2,results.getMinAndMaxNumber2().getMinimum());
        values.put(KEY_MIN_NUM_3,results.getMinAndMaxNumber3().getMinimum());
        values.put(KEY_MIN_NUM_4,results.getMinAndMaxNumber4().getMinimum());

        values.put(KEY_MAX_NUM_1,results.getMinAndMaxNumber1().getMaximum());
        values.put(KEY_MAX_NUM_2,results.getMinAndMaxNumber2().getMaximum());
        values.put(KEY_MAX_NUM_3,results.getMinAndMaxNumber3().getMaximum());
        values.put(KEY_MAX_NUM_4,results.getMinAndMaxNumber4().getMaximum());

        values.put(KEY_MINIMUM_NUMBER,results.getMinimumRange());
        values.put(KEY_MAXIMUM_NUMBER,results.getMaximumRange());


        db.insert(TABLE_NAME,null,values);
    }

    //for getting level : getLevel by level number  (you give me level number and get all parameter for the level)
    public Model_GameResults getLevel (int levelNo) {
        SQLiteDatabase db        = this.getReadableDatabase();
        Model_GameResults result = new Model_GameResults();

        String query = "SELECT * FROM "+TABLE_NAME+" WHERE "+
                KEY_LEVEL_NO+" = "+levelNo;

        Cursor cursor = db.rawQuery(query,null);

        //if cursor.moveToFirst =  if cursor not null (there is first value in cursor)
        if (cursor.moveToFirst()) {

            result.setLevelNo(cursor.getInt(cursor.getColumnIndex(KEY_LEVEL_NO)));
            result.setNumber1(cursor.getInt(cursor.getColumnIndex(KEY_NUMBER_1)));
            result.setNumber2(cursor.getInt(cursor.getColumnIndex(KEY_NUMBER_2)));
            result.setNumber3(cursor.getInt(cursor.getColumnIndex(KEY_NUMBER_3)));
            result.setNumber4(cursor.getInt(cursor.getColumnIndex(KEY_NUMBER_4)));

            result.setMinimumRange(cursor.getInt(cursor.getColumnIndex(KEY_MINIMUM_NUMBER)));
            result.setMaximumRange(cursor.getInt(cursor.getColumnIndex(KEY_MAXIMUM_NUMBER)));

            int minimum_range_num1 = cursor.getInt(cursor.getColumnIndex(KEY_MIN_NUM_1));
            int maximum_range_num1 = cursor.getInt(cursor.getColumnIndex(KEY_MAX_NUM_1));

            int minimum_range_num2 = cursor.getInt(cursor.getColumnIndex(KEY_MIN_NUM_2));
            int maximum_range_num2 = cursor.getInt(cursor.getColumnIndex(KEY_MAX_NUM_2));

            int minimum_range_num3 = cursor.getInt(cursor.getColumnIndex(KEY_MIN_NUM_3));
            int maximum_range_num3 = cursor.getInt(cursor.getColumnIndex(KEY_MAX_NUM_3));

            int minimum_range_num4 = cursor.getInt(cursor.getColumnIndex(KEY_MIN_NUM_4));
            int maximum_range_num4 = cursor.getInt(cursor.getColumnIndex(KEY_MAX_NUM_4));

            result.setMinAndMaxNumber1(new Model_min_and_max(minimum_range_num1, maximum_range_num1));
            result.setMinAndMaxNumber2(new Model_min_and_max(minimum_range_num2, maximum_range_num2));
            result.setMinAndMaxNumber3(new Model_min_and_max(minimum_range_num3, maximum_range_num3));
            result.setMinAndMaxNumber4(new Model_min_and_max(minimum_range_num4, maximum_range_num4));
        }

        return result;
    }


    //get all levels
    public List<Model_GameResults> getAllLevels()
    {
        List<Model_GameResults> list = new ArrayList<>();
        SQLiteDatabase          db   = this.getReadableDatabase();

        String query = "SELECT * FROM "+TABLE_NAME;
        Cursor cursor = db.rawQuery(query,null);

        while (cursor.moveToNext())
        {
            Model_GameResults result = new Model_GameResults();

            result.setNumber1(cursor.getInt(cursor.getColumnIndex(KEY_NUMBER_1)));
            result.setNumber2(cursor.getInt(cursor.getColumnIndex(KEY_NUMBER_2)));
            result.setNumber3(cursor.getInt(cursor.getColumnIndex(KEY_NUMBER_3)));
            result.setNumber4(cursor.getInt(cursor.getColumnIndex(KEY_NUMBER_4)));

            result.setMinimumRange(cursor.getInt(cursor.getColumnIndex(KEY_MINIMUM_NUMBER)));
            result.setMaximumRange(cursor.getInt(cursor.getColumnIndex(KEY_MAXIMUM_NUMBER)));

            int minimum_range_num1 = cursor.getInt(cursor.getColumnIndex(KEY_MIN_NUM_1));
            int maximum_range_num1 = cursor.getInt(cursor.getColumnIndex(KEY_MAX_NUM_1));

            int minimum_range_num2 = cursor.getInt(cursor.getColumnIndex(KEY_MIN_NUM_2));
            int maximum_range_num2 = cursor.getInt(cursor.getColumnIndex(KEY_MAX_NUM_2));

            int minimum_range_num3 = cursor.getInt(cursor.getColumnIndex(KEY_MIN_NUM_3));
            int maximum_range_num3 = cursor.getInt(cursor.getColumnIndex(KEY_MAX_NUM_3));

            int minimum_range_num4 = cursor.getInt(cursor.getColumnIndex(KEY_MIN_NUM_4));
            int maximum_range_num4 = cursor.getInt(cursor.getColumnIndex(KEY_MAX_NUM_4));

            result.setMinAndMaxNumber1(new Model_min_and_max(minimum_range_num1,maximum_range_num1));
            result.setMinAndMaxNumber2(new Model_min_and_max(minimum_range_num2,maximum_range_num2));
            result.setMinAndMaxNumber3(new Model_min_and_max(minimum_range_num3,maximum_range_num3));
            result.setMinAndMaxNumber4(new Model_min_and_max(minimum_range_num4,maximum_range_num4));


            list.add(result);
        }

        return list;
    }

    //for delete table : delete all records
    public void deleteAllRecords() {
        //query = delete table
        String query = "DELETE FROM "+TABLE_NAME;

        //execute query
        this.getWritableDatabase()
                .execSQL(query);
    }




}
