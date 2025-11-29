package com.scwang.smartrefresh.layout.p394c;

import android.annotation.SuppressLint;
import android.view.View;
import com.scwang.smartrefresh.layout.p392a.RefreshFooter;
import com.scwang.smartrefresh.layout.p395d.InternalAbstract;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.scwang.smartrefresh.layout.c.b */
/* loaded from: classes.dex */
public class RefreshFooterWrapper extends InternalAbstract implements RefreshFooter {
    public RefreshFooterWrapper(View view) {
        super(view);
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshFooter
    /* renamed from: a */
    public boolean mo6472a(boolean z) {
        return (this.f17743x instanceof RefreshFooter) && ((RefreshFooter) this.f17743x).mo6472a(z);
    }
}
