package com.chad.library.adapter.base.module;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.C2887R;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DraggableModule.kt */
/* loaded from: classes.dex */
public final class BaseDraggableModule$isDragOnLongPressEnabled$2 implements View.OnTouchListener {
    public final /* synthetic */ BaseDraggableModule this$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        Intrinsics.m3932a((Object) event, "event");
        if (event.getAction() != 0 || this.this$0.m31835e()) {
            return false;
        }
        if (this.this$0.m31837d()) {
            ItemTouchHelper a = this.this$0.m31848a();
            Object tag = view.getTag(C2887R.C2891id.BaseQuickAdapter_viewholder_support);
            if (tag != null) {
                a.m37764c((RecyclerView.ViewHolder) tag);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
            }
        }
        return true;
    }
}
