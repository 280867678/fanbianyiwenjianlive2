package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import com.umeng.commonsdk.framework.C15970a;

/* renamed from: com.umeng.commonsdk.statistics.b.j */
/* loaded from: classes3.dex */
public class C16151j extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50256a = "newumid";

    /* renamed from: b */
    private Context f50257b;

    public C16151j(Context context) {
        super(f50256a);
        this.f50257b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        return C15970a.m24685a(this.f50257b, "umid", (String) null);
    }
}
