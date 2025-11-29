package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.C16111a;
import com.umeng.commonsdk.statistics.p407a.C16113b;

/* renamed from: com.umeng.commonsdk.statistics.b.i */
/* loaded from: classes3.dex */
public class C16150i extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50254a = "mac";

    /* renamed from: b */
    private Context f50255b;

    public C16150i(Context context) {
        super("mac");
        this.f50255b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        try {
            return C16113b.m23993s(this.f50255b);
        } catch (Exception e) {
            if (C16111a.f50125f) {
                e.printStackTrace();
            }
            C16030ag.m24421a(this.f50255b, e);
            return null;
        }
    }
}
