package com.chad.library.adapter.base.module;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.p166g.OnUpFetchListener;
import com.chad.library.adapter.base.p166g.UpFetchListenerImp;
import com.google.android.gms.common.internal.C3158ac;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: UpFetchModule.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0017J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, m3940d2 = {"Lcom/chad/library/adapter/base/module/BaseUpFetchModule;", "Lcom/chad/library/adapter/base/listener/UpFetchListenerImp;", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)V", "isUpFetchEnable", "", "()Z", "setUpFetchEnable", "(Z)V", "isUpFetching", "setUpFetching", "mUpFetchListener", "Lcom/chad/library/adapter/base/listener/OnUpFetchListener;", "startUpFetchPosition", "", "getStartUpFetchPosition", "()I", "setStartUpFetchPosition", "(I)V", "autoUpFetch", "", "position", "autoUpFetch$com_github_CymChad_brvah", "setOnUpFetchListener", C3158ac.AbstractC3159a.f21455a, "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.h.c  reason: from Kotlin metadata and invalid package */
/* loaded from: classes.dex */
public class BaseUpFetchModule implements UpFetchListenerImp {

    /* renamed from: a */
    private OnUpFetchListener f14546a;

    /* renamed from: b */
    private boolean f14547b;

    /* renamed from: c */
    private boolean f14548c;

    /* renamed from: d */
    private int f14549d = 1;

    /* renamed from: e */
    private final BaseQuickAdapter<?, ?> f14550e;

    public BaseUpFetchModule(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.checkParameterIsNotNull(baseQuickAdapter, "baseQuickAdapter");
        this.f14550e = baseQuickAdapter;
    }

    /* renamed from: a */
    public final void m26886a(boolean z) {
        this.f14547b = z;
    }

    /* renamed from: a */
    public final boolean m26889a() {
        return this.f14547b;
    }

    /* renamed from: b */
    public final void m26883b(boolean z) {
        this.f14548c = z;
    }

    /* renamed from: b */
    public final boolean m26885b() {
        return this.f14548c;
    }

    /* renamed from: a */
    public final void m26888a(int i) {
        this.f14549d = i;
    }

    /* renamed from: c */
    public final int m26882c() {
        return this.f14549d;
    }

    /* renamed from: b */
    public final void m26884b(int i) {
        OnUpFetchListener lVar;
        if (this.f14547b && !this.f14548c && i <= this.f14549d && (lVar = this.f14546a) != null) {
            lVar.m26965a();
        }
    }

    @Override // com.chad.library.adapter.base.p166g.UpFetchListenerImp
    /* renamed from: a */
    public void mo26887a(@Nullable OnUpFetchListener lVar) {
        this.f14546a = lVar;
    }
}
