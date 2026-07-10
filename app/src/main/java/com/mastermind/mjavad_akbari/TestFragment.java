package com.mastermind.mjavad_akbari;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mastermind.mjavad_akbari.databases.create_results.DB_Connector;
import com.mastermind.mjavad_akbari.models.Model_GameResults;

import java.util.List;


public class TestFragment extends Fragment {

    View layout;
    RecyclerView recyclerView;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
         layout = inflater.inflate(R.layout.fragment_test, container, false);
         recyclerView = layout.findViewById(R.id.fragmentTest_recyclerView);

         recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
         recyclerView.setAdapter(new MyAdapter());

         return layout;
    }

    class MyAdapter  extends RecyclerView.Adapter<MyAdapter.ViewHolder> {

        List<Model_GameResults> list;

        public MyAdapter()
        {
            list = new DB_Connector(getContext())
                    .getAllLevels();
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.test_layout_rv,parent,false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

            holder.levelNo.setText((position+1)+"");

            holder.number_1.setText(list.get(position).getNumber1()+"");
            holder.number_2.setText(list.get(position).getNumber2()+"");
            holder.number_3.setText(list.get(position).getNumber3()+"");
            holder.number_4.setText(list.get(position).getNumber4()+"");

            holder.minAndMax_1.setText(list.get(position).getMinAndMaxNumber1().getMinimum()+","+list.get(position).getMinAndMaxNumber1().getMaximum());
            holder.minAndMax_2.setText(list.get(position).getMinAndMaxNumber2().getMinimum()+","+list.get(position).getMinAndMaxNumber2().getMaximum());
            holder.minAndMax_3.setText(list.get(position).getMinAndMaxNumber3().getMinimum()+","+list.get(position).getMinAndMaxNumber3().getMaximum());
            holder.minAndMax_4.setText(list.get(position).getMinAndMaxNumber4().getMinimum()+","+list.get(position).getMinAndMaxNumber4().getMaximum());

            holder.minimum.setText(list.get(position).getMinimumRange()+"");
            holder.maximum.setText(list.get(position).getMaximumRange()+"");

        }

        @Override
        public int getItemCount() {
            return list.size();
        }


        class ViewHolder extends RecyclerView.ViewHolder {

            private TextView levelNo,number_1,minAndMax_1,number_2,minAndMax_2
                    ,number_3,minAndMax_3,number_4,minAndMax_4,minimum,maximum;



            public ViewHolder(@NonNull View itemView) {
                super(itemView);

                levelNo = itemView.findViewById(R.id.testLayoutRv_level);

                number_1 = itemView.findViewById(R.id.testLayoutRv_number1);
                number_2 = itemView.findViewById(R.id.testLayoutRv_number2);
                number_3 = itemView.findViewById(R.id.testLayoutRv_number3);
                number_4 = itemView.findViewById(R.id.testLayoutRv_number4);

                minAndMax_1 = itemView.findViewById(R.id.testLayoutRv_MinAndMax_1);
                minAndMax_2 = itemView.findViewById(R.id.testLayoutRv_MinAndMax_2);
                minAndMax_3 = itemView.findViewById(R.id.testLayoutRv_MinAndMax_3);
                minAndMax_4 = itemView.findViewById(R.id.testLayoutRv_MinAndMax_4);

                minimum = itemView.findViewById(R.id.testLayoutRv_MinimumThenAll);
                maximum = itemView.findViewById(R.id.testLayoutRv_MaximumThenAll);

            }


        }

    }


}