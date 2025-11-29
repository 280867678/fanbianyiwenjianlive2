package com.tencent.open.p414b;

import com.tencent.open.utils.C4234e;
import com.tencent.open.utils.C4235f;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.b.e */
/* loaded from: classes.dex */
public class C4205e {
    /* renamed from: a */
    public static int m5556a(String str) {
        int a;
        if (C4234e.m5503a() == null || (a = C4235f.m5498a(C4234e.m5503a(), str).m5494a("Common_BusinessReportFrequency")) == 0) {
            return 100;
        }
        return a;
    }

    /* renamed from: a */
    public static int m5557a() {
        int a = C4235f.m5498a(C4234e.m5503a(), (String) null).m5494a("Common_HttpRetryCount");
        if (a == 0) {
            return 2;
        }
        return a;
    }
}
