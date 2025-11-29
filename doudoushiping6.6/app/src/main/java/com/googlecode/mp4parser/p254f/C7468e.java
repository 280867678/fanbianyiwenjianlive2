package com.googlecode.mp4parser.p254f;

import java.util.Date;

/* renamed from: com.googlecode.mp4parser.f.e */
/* loaded from: classes4.dex */
public class C7468e {
    /* renamed from: a */
    public static Date m45134a(long j) {
        return new Date((j - 2082844800) * 1000);
    }

    /* renamed from: a */
    public static long m45133a(Date date) {
        return (date.getTime() / 1000) + 2082844800;
    }
}
