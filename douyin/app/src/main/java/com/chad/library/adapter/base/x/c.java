package com.chad.library.adapter.base.x;

import androidx.recyclerview.widget.t;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.b0.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BrvahListUpdateCallback.kt */
/* loaded from: classes.dex */
public final class c implements t {
    private final BaseQuickAdapter<?, ?> o0;

    public c(@NotNull BaseQuickAdapter<?, ?> mAdapter) {
        Intrinsics.checkParameterIsNotNull(mAdapter, "mAdapter");
        this.o0 = mAdapter;
    }

    @Override // androidx.recyclerview.widget.t
    public void a(int i, int i2) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.o0;
        baseQuickAdapter.notifyItemMoved(i + baseQuickAdapter.s(), i2 + this.o0.s());
    }

    @Override // androidx.recyclerview.widget.t
    public void b(int i, int i2) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.o0;
        baseQuickAdapter.notifyItemRangeInserted(i + baseQuickAdapter.s(), i2);
    }

    @Override // androidx.recyclerview.widget.t
    public void c(int i, int i2) {
        b x = this.o0.x();
        if (x != null && x.g() && this.o0.getItemCount() == 0) {
            BaseQuickAdapter<?, ?> baseQuickAdapter = this.o0;
            baseQuickAdapter.notifyItemRangeRemoved(i + baseQuickAdapter.s(), i2 + 1);
            return;
        }
        BaseQuickAdapter<?, ?> baseQuickAdapter2 = this.o0;
        baseQuickAdapter2.notifyItemRangeRemoved(i + baseQuickAdapter2.s(), i2);
    }

    @Override // androidx.recyclerview.widget.t
    public void a(int i, int i2, @Nullable Object obj) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.o0;
        baseQuickAdapter.notifyItemRangeChanged(i + baseQuickAdapter.s(), i2, obj);
    }
}
