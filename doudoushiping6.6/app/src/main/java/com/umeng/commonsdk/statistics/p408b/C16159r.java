package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.statistics.b.r */
/* loaded from: classes3.dex */
public class C16159r extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50273a = "umtt0";

    /* renamed from: b */
    private Context f50274b;

    public C16159r(Context context) {
        super(f50273a);
        this.f50274b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.internal.utils.c");
            if (cls != null) {
                return (String) cls.getMethod("getUmtt0", Context.class).invoke(cls, this.f50274b);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
