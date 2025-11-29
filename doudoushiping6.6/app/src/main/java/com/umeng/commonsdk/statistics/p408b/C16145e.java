package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import com.umeng.commonsdk.statistics.p407a.C16127f;

/* renamed from: com.umeng.commonsdk.statistics.b.e */
/* loaded from: classes3.dex */
public class C16145e extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50236a = "idfa";

    /* renamed from: b */
    private Context f50237b;

    public C16145e(Context context) {
        super(f50236a);
        this.f50237b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        String a = C16127f.m23936a(this.f50237b);
        return a == null ? "" : a;
    }
}
