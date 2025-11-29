package com.amap.api.p215b.p216a;

import android.content.Context;

/* renamed from: com.amap.api.b.a.cu */
/* loaded from: classes.dex */
abstract class PoiHandler<T, V> extends BasicLBSRestHandler<T, V> {
    public PoiHandler(Context context, T t) {
        super(context, t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public boolean m13273e(String str) {
        return str == null || str.equals("") || str.equals("[]");
    }
}
