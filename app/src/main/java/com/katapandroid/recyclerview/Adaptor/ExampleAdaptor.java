package com.katapandroid.recyclerview.Adaptor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.katapandroid.recyclerview.Model.ExampleItem;
import com.katapandroid.recyclerview.R;

import java.util.List;

/**
 * Адаптер для RecyclerView - связывает данные (ExampleItem) с элементами списка (ViewHolder)
 * Адаптер управляет созданием и заполнением элементов списка
 */
public class ExampleAdaptor extends RecyclerView.Adapter<ExampleAdaptor.ExampleViewHolder> {
    // Список данных, которые нужно отобразить
    private final List<ExampleItem> exampleItems;

    /**
     * Конструктор адаптера
     * @param dataSet список элементов ExampleItem для отображения
     */
    public ExampleAdaptor(List<ExampleItem> dataSet) {
        exampleItems = dataSet;
    }


    /**
     * Вызывается, когда RecyclerView нужен новый ViewHolder для отображения элемента
     * Создает новый ViewHolder с разметкой recycler_view_item.xml
     * 
     * @param parent родительский ViewGroup (RecyclerView)
     * @param viewType тип представления (если используются разные типы элементов)
     * @return новый ViewHolder для элемента списка
     */
    @NonNull
    @Override
    public ExampleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Надуваем (inflate) layout для одного элемента списка
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_view_item, parent, false);
        // Создаем и возвращаем ViewHolder с этим view
        return new ExampleViewHolder(view);
    }

    /**
     * Вызывается для заполнения данных в существующий ViewHolder
     * Связывает данные из списка (position) с элементами интерфейса в ViewHolder
     * 
     * @param holder ViewHolder, который нужно заполнить данными
     * @param position позиция элемента в списке данных
     */
    @Override
    public void onBindViewHolder(@NonNull ExampleViewHolder holder, int position) {
        // Получаем элемент данных по позиции
        ExampleItem currentItem = exampleItems.get(position);
        // Заполняем TextView в ViewHolder данными из элемента
        holder.getTextView().setText(currentItem.getTitle());
        holder.getDescriptionView().setText(currentItem.getDescription());
    }

    /**
     * Возвращает общее количество элементов в списке
     * RecyclerView использует это значение для определения, сколько элементов нужно отобразить
     * 
     * @return количество элементов в списке
     */
    @Override
    public int getItemCount() {
        return exampleItems.size();
    }


    /**
     * ViewHolder - хранит ссылки на элементы интерфейса одного элемента списка
     * ViewHolder переиспользуется для разных элементов, что повышает производительность
     * Вместо создания новых View для каждого элемента, RecyclerView переиспользует существующие
     */
    public static class ExampleViewHolder extends RecyclerView.ViewHolder {
        // Ссылки на TextView в layout элемента списка
        private final TextView textView;        // TextView для заголовка
        private final TextView descriptionView;  // TextView для описания

        /**
         * Конструктор ViewHolder
         * @param view корневой View элемента списка (из recycler_view_item.xml)
         */
        public ExampleViewHolder(View view) {
            super(view);
            // Находим TextView в layout по их ID
            textView = view.findViewById(R.id.title);
            descriptionView = view.findViewById(R.id.description);
        }

        // Геттеры для доступа к TextView из адаптера
        public TextView getTextView() {
            return textView;
        }
        public TextView getDescriptionView() {
            return descriptionView;
        }
    }


}


