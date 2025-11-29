package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import com.umeng.commonsdk.statistics.p407a.C16113b;

/* renamed from: com.umeng.commonsdk.statistics.b.h */
/* loaded from: classes3.dex */
public class C16149h extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50252a = "imei";

    /* renamed from: b */
    private Context f50253b;

    public C16149h(Context context) {
        super("imei");
        this.f50253b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        return C16113b.m24018b(this.f50253b);
    }
}
