package com.seven.movie.commonres.adapter;

import android.view.View;
import android.view.ViewGroup;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.content.bean.TypeBean;

public class MovieTypeTagAdapter extends HLWBaseAdapter<TypeBean, HLWBaseViewHolder> {
    ItemClickListener itemClickListener;

    public interface ItemClickListener {
        void onTypeItemClick(TypeBean typeBean, int i);
    }

    public void setItemClickListener(ItemClickListener itemClickListener) {
        this.itemClickListener = itemClickListener;
    }

    public MovieTypeTagAdapter(int i) {
        super(i, null);
    }

    public HLWBaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (HLWBaseViewHolder) super.onCreateViewHolder(viewGroup, i);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, TypeBean typeBean) {
        hLWBaseViewHolder.setText(R$id.tv_g_btn, typeBean.getName());
        hLWBaseViewHolder.itemView.setOnClickListener(new -$$Lambda$MovieTypeTagAdapter$_b7hYjsZ6xOocCKB3fu7UCcITho(this, typeBean, hLWBaseViewHolder));
    }

    public /* synthetic */ void lambda$convert$0$MovieTypeTagAdapter(TypeBean typeBean, HLWBaseViewHolder hLWBaseViewHolder, View view) {
        view = this.itemClickListener;
        if (view != null) {
            view.onTypeItemClick(typeBean, hLWBaseViewHolder.getLayoutPosition());
        }
    }
}
