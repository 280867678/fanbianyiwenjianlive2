package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MLCityEntity;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter;

public class MLCityAdapter extends IndexableAdapter<MLCityEntity> {
    private LayoutInflater mInflater;

    private class ContentVH extends ViewHolder {
        TextView tv;

        public ContentVH(View view) {
            super(view);
            this.tv = (TextView) view.findViewById(R.id.tv_name);
        }
    }

    private class IndexVH extends ViewHolder {
        TextView tv;

        public IndexVH(View view) {
            super(view);
            this.tv = (TextView) view.findViewById(R.id.tv_index);
        }
    }

    public MLCityAdapter(Context context) {
        this.mInflater = LayoutInflater.from(context);
    }

    public ViewHolder onCreateTitleViewHolder(ViewGroup viewGroup) {
        return new IndexVH(this.mInflater.inflate(R.layout.fq_ml_item_list_index_city, viewGroup, false));
    }

    public ViewHolder onCreateContentViewHolder(ViewGroup viewGroup) {
        return new ContentVH(this.mInflater.inflate(R.layout.fq_ml_item_list_city, viewGroup, false));
    }

    public void onBindTitleViewHolder(ViewHolder viewHolder, String str) {
        ((IndexVH) viewHolder).tv.setText(str);
    }

    public void onBindContentViewHolder(ViewHolder viewHolder, MLCityEntity mLCityEntity) {
        ((ContentVH) viewHolder).tv.setText(mLCityEntity.getName());
    }
}
