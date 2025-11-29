package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import com.umeng.commonsdk.statistics.p407a.C16113b;

/* renamed from: com.umeng.commonsdk.statistics.b.d */
/* loaded from: classes3.dex */
public class C16144d extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50234a = "android_id";

    /* renamed from: b */
    private Context f50235b;

    public C16144d(Context context) {
        super("android_id");
        this.f50235b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        return C16113b.m24015c(this.f50235b);
    }
}
