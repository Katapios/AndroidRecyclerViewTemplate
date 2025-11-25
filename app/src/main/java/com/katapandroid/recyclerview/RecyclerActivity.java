package com.katapandroid.recyclerview;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.katapandroid.recyclerview.Adaptor.ExampleAdaptor;
import com.katapandroid.recyclerview.Model.ExampleItem;
import java.util.ArrayList;
import java.util.List;


public class RecyclerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler);
        List<ExampleItem> list = generateList();
        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
//        recyclerView.setLayoutManager(new GridLayoutManager(this,3));
//        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(8, 0));

        ExampleAdaptor adapter = new ExampleAdaptor(list);
        recyclerView.setAdapter(adapter);
    }

    private List<ExampleItem> generateList() {
        List<ExampleItem> items = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            items.add(new ExampleItem(
                    "Это элемент #" + i,
                    "Описание элемента номер " + i
            ));
        }

        return items;
    }

}