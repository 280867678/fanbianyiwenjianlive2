package com.chad.library.adapter.base.diff;

import androidx.recyclerview.widget.ListUpdateCallback;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BrvahListUpdateCallback.kt */
/* loaded from: classes.dex */
public final class BrvahListUpdateCallback implements ListUpdateCallback {

    /* renamed from: a */
    public final BaseQuickAdapter<?, ?> f12485a;

    public BrvahListUpdateCallback(@NotNull BaseQuickAdapter<?, ?> mAdapter) {
        Intrinsics.m3921d(mAdapter, "mAdapter");
        this.f12485a = mAdapter;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo31889a(int i, int i2) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.f12485a;
        baseQuickAdapter.m37429c(i + baseQuickAdapter.m31946o(), i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: b */
    public void mo31887b(int i, int i2) {
        BaseLoadMoreModule s = this.f12485a.m31942s();
        if (s != null && s.m31812f() && this.f12485a.mo8888b() == 0) {
            BaseQuickAdapter<?, ?> baseQuickAdapter = this.f12485a;
            baseQuickAdapter.m37426d(i + baseQuickAdapter.m31946o(), i2 + 1);
            return;
        }
        BaseQuickAdapter<?, ?> baseQuickAdapter2 = this.f12485a;
        baseQuickAdapter2.m37426d(i + baseQuickAdapter2.m31946o(), i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: c */
    public void mo31886c(int i, int i2) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.f12485a;
        baseQuickAdapter.m37439a(i + baseQuickAdapter.m31946o(), i2 + this.f12485a.m31946o());
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo31888a(int i, int i2, @Nullable Object obj) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.f12485a;
        baseQuickAdapter.m37438a(i + baseQuickAdapter.m31946o(), i2, obj);
    }
}
