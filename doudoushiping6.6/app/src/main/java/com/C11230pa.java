package com;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* compiled from: ۢۖۢۢۖۖۖۢۖۢۖۖۖۢۢۖۢۢۖۖۢۖۢۢۢۢۖۖۢۖ */
/* renamed from: com.pa */
/* loaded from: classes6.dex */
public class C11230pa extends AbstractC8592oZ {

    /* renamed from: a */
    public final /* synthetic */ ComponentCallbacksC4668fJ f38405a;

    public C11230pa(ComponentCallbacksC4668fJ fJVar) {
        this.f38405a = fJVar;
    }

    @Override // com.AbstractC8592oZ
    /* renamed from: a */
    public View mo34205a(int i) {
        View view = this.f38405a.f13579I;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment does not have a view");
    }

    @Override // com.AbstractC8592oZ
    /* renamed from: a */
    public ComponentCallbacksC4668fJ mo34204a(Context context, String str, Bundle bundle) {
        if (this.f38405a.f13611s != null) {
            return ComponentCallbacksC4668fJ.m55163a(context, str, bundle);
        }
        throw null;
    }

    @Override // com.AbstractC8592oZ
    /* renamed from: a */
    public boolean mo34206a() {
        return this.f38405a.f13579I != null;
    }
}
