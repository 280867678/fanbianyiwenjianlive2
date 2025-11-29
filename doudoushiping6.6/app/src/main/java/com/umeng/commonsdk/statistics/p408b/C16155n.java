package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.statistics.b.n */
/* loaded from: classes3.dex */
public class C16155n extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50265a = "umtt4";

    /* renamed from: b */
    private Context f50266b;

    public C16155n(Context context) {
        super(f50265a);
        this.f50266b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.internal.utils.c");
            if (cls != null) {
                return (String) cls.getMethod("getUmtt4", Context.class).invoke(cls, this.f50266b);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
