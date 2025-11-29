package com.seven.movie.commonres.Holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.seven.movie.commonres.listener.StaticListener;

public abstract class SimpleViewHolder extends ViewHolder {
    protected SimpleViewHolder$ItemClickListener onItemClickListener;

    protected abstract void initView(View view);

    public SimpleViewHolder(ViewGroup viewGroup, int i) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        initView(this.itemView);
        this.itemView.setOnClickListener(new StaticListener() {
            public void onCanClick(View view) {
                view = SimpleViewHolder.this;
                SimpleViewHolder$ItemClickListener simpleViewHolder$ItemClickListener = view.onItemClickListener;
                if (simpleViewHolder$ItemClickListener != null) {
                    simpleViewHolder$ItemClickListener.onItemClick(view.getAdapterPosition());
                }
            }
        });
    }
}
