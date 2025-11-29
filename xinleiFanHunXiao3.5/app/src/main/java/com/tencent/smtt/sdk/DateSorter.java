package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

/* loaded from: classes9.dex */
public class DateSorter {
    public static int DAY_COUNT = 5;

    /* renamed from: a */
    private android.webkit.DateSorter f3345a;

    /* renamed from: b */
    private IX5DateSorter f3346b;

    static {
        m1057a();
    }

    public DateSorter(Context context) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            this.f3345a = new android.webkit.DateSorter(context);
        } else {
            this.f3346b = a.m521c().m480h(context);
        }
    }

    /* renamed from: a */
    private static boolean m1057a() {
        C8615w a = C8615w.m526a();
        return a != null && a.m523b();
    }

    public long getBoundary(int i) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? this.f3345a.getBoundary(i) : this.f3346b.getBoundary(i);
    }

    public int getIndex(long j) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? this.f3345a.getIndex(j) : this.f3346b.getIndex(j);
    }

    public String getLabel(int i) {
        C8615w a = C8615w.m526a();
        return (a == null || !a.m523b()) ? this.f3345a.getLabel(i) : this.f3346b.getLabel(i);
    }
}
