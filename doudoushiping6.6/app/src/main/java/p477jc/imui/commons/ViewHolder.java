package p477jc.imui.commons;

import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* renamed from: jc.imui.commons.ViewHolder */
/* loaded from: classes.dex */
public abstract class ViewHolder<DATA> extends RecyclerView.ViewHolder {
    public abstract void onBind(DATA data, int i);

    public ViewHolder(View view) {
        super(view);
    }
}
