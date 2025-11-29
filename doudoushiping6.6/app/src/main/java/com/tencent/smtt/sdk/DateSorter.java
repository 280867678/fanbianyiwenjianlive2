package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

/* loaded from: classes5.dex */
public class DateSorter {
    public static int DAY_COUNT = 5;

    /* renamed from: a */
    private android.webkit.DateSorter f45802a;

    /* renamed from: b */
    private IX5DateSorter f45803b;

    static {
        m27258a();
    }

    public DateSorter(Context context) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            this.f45802a = new android.webkit.DateSorter(context);
        } else {
            this.f45803b = a.m26722c().m26681h(context);
        }
    }

    /* renamed from: a */
    private static boolean m27258a() {
        C13253w a = C13253w.m26727a();
        return a != null && a.m26724b();
    }

    public long getBoundary(int i) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? this.f45802a.getBoundary(i) : this.f45803b.getBoundary(i);
    }

    public int getIndex(long j) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? this.f45802a.getIndex(j) : this.f45803b.getIndex(j);
    }

    public String getLabel(int i) {
        C13253w a = C13253w.m26727a();
        return (a == null || !a.m26724b()) ? this.f45802a.getLabel(i) : this.f45803b.getLabel(i);
    }
}
