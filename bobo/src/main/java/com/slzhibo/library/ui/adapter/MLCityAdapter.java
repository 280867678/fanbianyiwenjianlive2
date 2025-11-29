package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MLCityEntity;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter;

public class MLCityAdapter extends IndexableAdapter<MLCityEntity> {
    private LayoutInflater mInflater;

    public MLCityAdapter(Context context) {
        this.mInflater = LayoutInflater.from(context);
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter
    public RecyclerView.ViewHolder onCreateTitleViewHolder(ViewGroup viewGroup) {
        return new IndexVH(this.mInflater.inflate(R.layout.fq_ml_item_list_index_city, viewGroup, false));
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter
    public RecyclerView.ViewHolder onCreateContentViewHolder(ViewGroup viewGroup) {
        return new ContentVH(this.mInflater.inflate(R.layout.fq_ml_item_list_city, viewGroup, false));
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter
    public void onBindTitleViewHolder(RecyclerView.ViewHolder viewHolder, String str) {
        ((IndexVH) viewHolder).tv.setText(str);
    }

    public void onBindContentViewHolder(RecyclerView.ViewHolder viewHolder, MLCityEntity mLCityEntity) {
        ((ContentVH) viewHolder).tv.setText(mLCityEntity.getName());
    }

    private class IndexVH extends RecyclerView.ViewHolder {
        TextView tv;

        public IndexVH(View view) {
            super(view);
            this.tv = (TextView) view.findViewById(R.id.tv_index);
        }
    }

    /* access modifiers changed from: private */
    public class ContentVH extends RecyclerView.ViewHolder {
        TextView tv;

        public ContentVH(View view) {
            super(view);
            this.tv = (TextView) view.findViewById(R.id.tv_name);
        }
    }
}
