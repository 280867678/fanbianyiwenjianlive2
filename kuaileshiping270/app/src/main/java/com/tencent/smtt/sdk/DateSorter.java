package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

/* loaded from: classes4.dex */
public class DateSorter {
    public static int DAY_COUNT = 5;

    /* renamed from: a */
    public android.webkit.DateSorter f1300a;

    /* renamed from: b */
    public IX5DateSorter f1301b;

    static {
        m911a();
    }

    public DateSorter(Context context) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            this.f1300a = new android.webkit.DateSorter(context);
        } else {
            this.f1301b = a.m349c().m308h(context);
        }
    }

    /* renamed from: a */
    public static boolean m911a() {
        C2661x a = C2661x.m354a();
        return a != null && a.m351b();
    }

    public long getBoundary(int i) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? this.f1300a.getBoundary(i) : this.f1301b.getBoundary(i);
    }

    public int getIndex(long j) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? this.f1300a.getIndex(j) : this.f1301b.getIndex(j);
    }

    public String getLabel(int i) {
        C2661x a = C2661x.m354a();
        return (a == null || !a.m351b()) ? this.f1300a.getLabel(i) : this.f1301b.getLabel(i);
    }
}
