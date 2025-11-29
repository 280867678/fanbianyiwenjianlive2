package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

public class DateSorter {
    public static int DAY_COUNT = 5;

    /* renamed from: a */
    private android.webkit.DateSorter f2095a;

    /* renamed from: b */
    private IX5DateSorter f2096b;

    static {
        m2303a();
    }

    public DateSorter(Context context) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            this.f2095a = new android.webkit.DateSorter(context);
        } else {
            this.f2096b = a.mo52501c().mo52541h(context);
        }
    }

    /* renamed from: a */
    private static boolean m2303a() {
        C4714w a = C4714w.m2839a();
        return a != null && a.mo52500b();
    }

    public long getBoundary(int i) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? this.f2095a.getBoundary(i) : this.f2096b.getBoundary(i);
    }

    public int getIndex(long j) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? this.f2095a.getIndex(j) : this.f2096b.getIndex(j);
    }

    public String getLabel(int i) {
        C4714w a = C4714w.m2839a();
        return (a == null || !a.mo52500b()) ? this.f2095a.getLabel(i) : this.f2096b.getLabel(i);
    }
}
