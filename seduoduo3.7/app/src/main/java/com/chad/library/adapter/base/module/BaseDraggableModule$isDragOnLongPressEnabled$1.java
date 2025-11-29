package com.chad.library.adapter.base.module;

import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.C2887R;
import kotlin.TypeCastException;

/* compiled from: DraggableModule.kt */
/* loaded from: classes.dex */
public final class BaseDraggableModule$isDragOnLongPressEnabled$1 implements View.OnLongClickListener {
    public final /* synthetic */ BaseDraggableModule this$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (!this.this$0.m31837d()) {
            return true;
        }
        ItemTouchHelper a = this.this$0.m31848a();
        Object tag = view.getTag(C2887R.C2891id.BaseQuickAdapter_viewholder_support);
        if (tag != null) {
            a.m37764c((RecyclerView.ViewHolder) tag);
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
    }
}
