package com.slzhibo.library.p115ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.MLCityEntity;
import com.slzhibo.library.p115ui.view.widget.indexablerv.IndexableAdapter;

/* renamed from: com.slzhibo.library.ui.adapter.MLCityAdapter */
/* loaded from: classes6.dex */
public class MLCityAdapter extends IndexableAdapter<MLCityEntity> {
    private LayoutInflater mInflater;

    public MLCityAdapter(Context context) {
        this.mInflater = LayoutInflater.from(context);
    }

    @Override // com.slzhibo.library.p115ui.view.widget.indexablerv.IndexableAdapter
    public RecyclerView.ViewHolder onCreateTitleViewHolder(ViewGroup viewGroup) {
        return new IndexVH(this.mInflater.inflate(C6134R.C6141layout.fq_ml_item_list_index_city, viewGroup, false));
    }

    @Override // com.slzhibo.library.p115ui.view.widget.indexablerv.IndexableAdapter
    public RecyclerView.ViewHolder onCreateContentViewHolder(ViewGroup viewGroup) {
        return new ContentVH(this.mInflater.inflate(C6134R.C6141layout.fq_ml_item_list_city, viewGroup, false));
    }

    @Override // com.slzhibo.library.p115ui.view.widget.indexablerv.IndexableAdapter
    public void onBindTitleViewHolder(RecyclerView.ViewHolder viewHolder, String str) {
        ((IndexVH) viewHolder).f3114tv.setText(str);
    }

    public void onBindContentViewHolder(RecyclerView.ViewHolder viewHolder, MLCityEntity mLCityEntity) {
        ((ContentVH) viewHolder).f3113tv.setText(mLCityEntity.getName());
    }

    /* renamed from: com.slzhibo.library.ui.adapter.MLCityAdapter$IndexVH */
    /* loaded from: classes6.dex */
    private class IndexVH extends RecyclerView.ViewHolder {

        /* renamed from: tv */
        TextView f3114tv;

        public IndexVH(View view) {
            super(view);
            this.f3114tv = (TextView) view.findViewById(C6134R.C6139id.tv_index);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.slzhibo.library.ui.adapter.MLCityAdapter$ContentVH */
    /* loaded from: classes6.dex */
    public class ContentVH extends RecyclerView.ViewHolder {

        /* renamed from: tv */
        TextView f3113tv;

        public ContentVH(View view) {
            super(view);
            this.f3113tv = (TextView) view.findViewById(C6134R.C6139id.tv_name);
        }
    }
}
