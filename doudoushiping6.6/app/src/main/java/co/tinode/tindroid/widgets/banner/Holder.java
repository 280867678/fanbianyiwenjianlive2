package co.tinode.tindroid.widgets.banner;

import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes2.dex */
public abstract class Holder<T> extends RecyclerView.ViewHolder {
    public Holder(View view) {
        super(view);
        initView(view);
    }

    public abstract void initView(View view);

    public abstract void updateUI(T t);
}
