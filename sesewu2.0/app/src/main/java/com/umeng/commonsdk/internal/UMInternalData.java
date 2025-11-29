package com.umeng.commonsdk.internal;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.internal.b */
/* loaded from: classes.dex */
public class UMInternalData {

    /* renamed from: b */
    private static UMInternalData f4081b;

    /* renamed from: a */
    private Context f4082a;

    /* renamed from: c */
    private UMInternalDataProtocol f4083c;

    private UMInternalData(Context context) {
        this.f4082a = context;
        this.f4083c = new UMInternalDataProtocol(context);
    }

    /* renamed from: a */
    public static synchronized UMInternalData m10932a(Context context) {
        UMInternalData bVar;
        synchronized (UMInternalData.class) {
            if (f4081b == null) {
                f4081b = new UMInternalData(context.getApplicationContext());
            }
            bVar = f4081b;
        }
        return bVar;
    }

    /* renamed from: a */
    public UMInternalDataProtocol m10933a() {
        return this.f4083c;
    }
}
