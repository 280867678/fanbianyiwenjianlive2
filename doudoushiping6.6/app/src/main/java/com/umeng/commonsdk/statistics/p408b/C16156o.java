package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.statistics.b.o */
/* loaded from: classes3.dex */
public class C16156o extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50267a = "umtt1";

    /* renamed from: b */
    private Context f50268b;

    public C16156o(Context context) {
        super(f50267a);
        this.f50268b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.internal.utils.c");
            if (cls != null) {
                return (String) cls.getMethod("getUmtt1", Context.class).invoke(cls, this.f50268b);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
