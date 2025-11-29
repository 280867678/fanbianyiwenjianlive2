package com.seven.movie.commonres.recyclerview;

import androidx.annotation.Nullable;
import com.chad.library.adapter.base.BaseQuickAdapter;
import java.util.List;

public abstract class HLWBaseAdapter<T, K extends HLWBaseViewHolder> extends BaseQuickAdapter<T, K> {
    protected HLWBaseAdapter$HOnItemClickListener<T> hOnItemClickListener;
    private Object tag;

    public HLWBaseAdapter(int i) {
        super(i);
    }

    public HLWBaseAdapter(int i, @Nullable List<T> list) {
        super(i, list);
    }

    public HLWBaseAdapter(@Nullable List<T> list) {
        super((List) list);
    }

    protected void convert(K k, T t) {
        if (this.hOnItemClickListener != null) {
            k.itemView.setOnClickListener(new HLWBaseAdapter$1(this, k, t));
        }
    }

    public Object getTag() {
        return this.tag;
    }

    public void setTag(Object obj) {
        this.tag = obj;
    }

    public HLWBaseAdapter$HOnItemClickListener<T> gethOnItemClickListener() {
        return this.hOnItemClickListener;
    }

    public void sethOnItemClickListener(HLWBaseAdapter$HOnItemClickListener<T> hLWBaseAdapter$HOnItemClickListener) {
        this.hOnItemClickListener = hLWBaseAdapter$HOnItemClickListener;
    }
}
