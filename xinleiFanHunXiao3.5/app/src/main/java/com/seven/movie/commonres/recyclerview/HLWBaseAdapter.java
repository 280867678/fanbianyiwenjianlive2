package com.seven.movie.commonres.recyclerview;

import android.view.View;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.List;

/* loaded from: classes.dex */
public abstract class HLWBaseAdapter<T, K extends HLWBaseViewHolder> extends BaseQuickAdapter<T, K> {
    protected HOnItemClickListener<T> hOnItemClickListener;
    private Object tag;

    /* loaded from: classes10.dex */
    public interface HOnItemClickListener<T> {
        void onItemClick(View view, T t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, Object obj) {
        convert((HLWBaseAdapter<T, K>) ((HLWBaseViewHolder) baseViewHolder), (HLWBaseViewHolder) obj);
    }

    public HLWBaseAdapter(int i) {
        super(i);
    }

    public HLWBaseAdapter(int i, @Nullable List<T> list) {
        super(i, list);
    }

    public HLWBaseAdapter(@Nullable List<T> list) {
        super(list);
    }

    public HLWBaseAdapter() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final K k, final T t) {
        if (this.hOnItemClickListener != null) {
            k.itemView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.recyclerview.HLWBaseAdapter.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    HLWBaseAdapter.this.hOnItemClickListener.onItemClick(k.itemView, t);
                }
            });
        }
    }

    public Object getTag() {
        return this.tag;
    }

    public void setTag(Object obj) {
        this.tag = obj;
    }

    public HOnItemClickListener<T> gethOnItemClickListener() {
        return this.hOnItemClickListener;
    }

    public void sethOnItemClickListener(HOnItemClickListener<T> hOnItemClickListener) {
        this.hOnItemClickListener = hOnItemClickListener;
    }
}
