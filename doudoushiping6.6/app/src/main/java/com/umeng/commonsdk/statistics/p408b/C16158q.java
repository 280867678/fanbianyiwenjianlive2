package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.statistics.b.q */
/* loaded from: classes3.dex */
public class C16158q extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50271a = "umtt2";

    /* renamed from: b */
    private Context f50272b;

    public C16158q(Context context) {
        super(f50271a);
        this.f50272b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.internal.utils.c");
            if (cls != null) {
                return (String) cls.getMethod("getUmtt2", Context.class).invoke(cls, this.f50272b);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
