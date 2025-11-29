package com.chad.library.adapter.base.module;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnUpFetchListener;
import com.chad.library.adapter.base.listener.UpFetchListenerImp;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpFetchModule.kt */
/* loaded from: classes.dex */
public class BaseUpFetchModule implements UpFetchListenerImp {

    /* renamed from: a */
    public OnUpFetchListener f12525a;

    /* renamed from: b */
    public boolean f12526b;

    /* renamed from: c */
    public boolean f12527c;

    /* renamed from: d */
    public int f12528d = 1;

    /* renamed from: e */
    public final BaseQuickAdapter<?, ?> f12529e;

    public BaseUpFetchModule(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.m3921d(baseQuickAdapter, "baseQuickAdapter");
        this.f12529e = baseQuickAdapter;
    }

    /* renamed from: a */
    public final void m31805a(int i) {
        OnUpFetchListener onUpFetchListener;
        if (this.f12526b && !this.f12527c && i <= this.f12528d && (onUpFetchListener = this.f12525a) != null) {
            onUpFetchListener.m31856a();
        }
    }
}
