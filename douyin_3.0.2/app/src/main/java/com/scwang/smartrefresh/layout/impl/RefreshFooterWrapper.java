package com.scwang.smartrefresh.layout.impl;

import android.annotation.SuppressLint;
import android.view.View;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p288a.RefreshFooter;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class RefreshFooterWrapper extends InternalAbstract implements RefreshFooter {
    public RefreshFooterWrapper(View view) {
        super(view);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshFooter
    /* renamed from: a */
    public boolean mo5835a(boolean z) {
        return (this.f29938C instanceof RefreshFooter) && ((RefreshFooter) this.f29938C).mo5835a(z);
    }
}
