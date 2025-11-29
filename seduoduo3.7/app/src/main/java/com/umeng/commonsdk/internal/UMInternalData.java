package com.umeng.commonsdk.internal;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.internal.b */
/* loaded from: classes2.dex */
public class UMInternalData {

    /* renamed from: a */
    public static UMInternalData f34443a;

    /* renamed from: b */
    public Context f34444b;

    /* renamed from: c */
    public UMInternalDataProtocol f34445c;

    public UMInternalData(Context context) {
        this.f34444b = context;
        this.f34445c = new UMInternalDataProtocol(context);
    }

    /* renamed from: a */
    public static synchronized UMInternalData m7021a(Context context) {
        UMInternalData bVar;
        synchronized (UMInternalData.class) {
            if (f34443a == null) {
                f34443a = new UMInternalData(context.getApplicationContext());
            }
            bVar = f34443a;
        }
        return bVar;
    }

    /* renamed from: a */
    public UMInternalDataProtocol m7022a() {
        return this.f34445c;
    }
}
