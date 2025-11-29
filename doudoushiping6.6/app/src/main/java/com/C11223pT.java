package com;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* compiled from: ۖۢۖۢۢۖۖۢۖۢۖۖۖۢۖۢۢۖۢۢۖۢۢۢۢۢۖۢۖۢ */
/* renamed from: com.pT */
/* loaded from: classes6.dex */
public class C11223pT extends LinearLayout {

    /* renamed from: a */
    public final String f38375a = C11223pT.class.getSimpleName();

    public C11223pT(Context context) {
        super(context);
    }

    public C11223pT(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C11223pT(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: a */
    public void m34212a(Context context, String str) {
        String.format("load %s", str);
        new C11222pS(this, str, context).start();
    }
}
