package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.statistics.b.p */
/* loaded from: classes3.dex */
public class C16157p extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50269a = "umtt3";

    /* renamed from: b */
    private Context f50270b;

    public C16157p(Context context) {
        super(f50269a);
        this.f50270b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.internal.utils.c");
            if (cls != null) {
                return (String) cls.getMethod("getUmtt3", Context.class).invoke(cls, this.f50270b);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
