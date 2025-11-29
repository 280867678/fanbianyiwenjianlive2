package com.seven.movie.commonres.Holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonres.listener.StaticListener;

/* loaded from: classes10.dex */
public abstract class SimpleViewHolder extends RecyclerView.ViewHolder {
    protected ItemClickListener onItemClickListener;

    /* loaded from: classes10.dex */
    public interface ItemClickListener {
        void onItemClick(int i);
    }

    protected abstract void initView(View view);

    public SimpleViewHolder(ViewGroup viewGroup, int i) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        initView(this.itemView);
        this.itemView.setOnClickListener(new StaticListener() { // from class: com.seven.movie.commonres.Holder.SimpleViewHolder.1
            @Override // com.seven.movie.commonres.listener.StaticListener
            public void onCanClick(View view) {
                SimpleViewHolder simpleViewHolder = SimpleViewHolder.this;
                ItemClickListener itemClickListener = simpleViewHolder.onItemClickListener;
                if (itemClickListener != null) {
                    itemClickListener.onItemClick(simpleViewHolder.getAdapterPosition());
                }
            }
        });
    }
}
