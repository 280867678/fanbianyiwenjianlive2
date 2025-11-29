package com.scwang.smartrefresh.layout.impl;

import android.annotation.SuppressLint;
import android.view.View;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p317a.RefreshFooter;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class RefreshFooterWrapper extends InternalAbstract implements RefreshFooter {
    public RefreshFooterWrapper(View view) {
        super(view);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshFooter
    /* renamed from: a */
    public boolean mo5756a(boolean z) {
        return (this.f33571C instanceof RefreshFooter) && ((RefreshFooter) this.f33571C).mo5756a(z);
    }
}
