package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.statistics.b.m */
/* loaded from: classes3.dex */
public class C16154m extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50263a = "umtt5";

    /* renamed from: b */
    private Context f50264b;

    public C16154m(Context context) {
        super(f50263a);
        this.f50264b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.internal.utils.c");
            if (cls != null) {
                return (String) cls.getMethod("getUmtt5", Context.class).invoke(cls, this.f50264b);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
