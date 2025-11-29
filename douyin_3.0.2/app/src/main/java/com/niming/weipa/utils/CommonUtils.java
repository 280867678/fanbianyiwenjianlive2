package com.niming.weipa.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.niming.weipa.utils.j */
/* loaded from: classes2.dex */
public class CommonUtils {

    /* renamed from: a */
    static SimpleDateFormat f29136a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    private CommonUtils() {
    }

    /* renamed from: a */
    public static CommonUtils m6447a() {
        return C5510a.f29137a;
    }

    /* renamed from: a */
    public boolean m6446a(String str, String str2, boolean z, long j) {
        try {
            return Long.valueOf(f29136a.parse(str2).getTime()).longValue() > Long.valueOf((j > (-1L) ? 1 : (j == (-1L) ? 0 : -1)) == 0 ? Calendar.getInstance().getTimeInMillis() : j + f29136a.parse(str).getTime()).longValue();
        } catch (Throwable unused) {
            return z;
        }
    }

    /* compiled from: CommonUtils.java */
    /* renamed from: com.niming.weipa.utils.j$a */
    /* loaded from: classes2.dex */
    private static class C5510a {

        /* renamed from: a */
        static final CommonUtils f29137a = new CommonUtils();

        private C5510a() {
        }
    }
}
