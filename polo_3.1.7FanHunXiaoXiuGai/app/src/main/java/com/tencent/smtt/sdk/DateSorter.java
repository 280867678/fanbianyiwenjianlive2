package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

/* loaded from: classes2.dex */
public class DateSorter {
    public static int DAY_COUNT = 5;

    /* renamed from: a */
    public android.webkit.DateSorter f10750a;

    /* renamed from: b */
    public IX5DateSorter f10751b;

    static {
        m11997a();
    }

    public DateSorter(Context context) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            this.f10750a = new android.webkit.DateSorter(context);
        } else {
            this.f10751b = a.m11461c().m11420h(context);
        }
    }

    /* renamed from: a */
    public static boolean m11997a() {
        C3777w a = C3777w.m11466a();
        return a != null && a.m11463b();
    }

    public long getBoundary(int i) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? this.f10750a.getBoundary(i) : this.f10751b.getBoundary(i);
    }

    public int getIndex(long j) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? this.f10750a.getIndex(j) : this.f10751b.getIndex(j);
    }

    public String getLabel(int i) {
        C3777w a = C3777w.m11466a();
        return (a == null || !a.m11463b()) ? this.f10750a.getLabel(i) : this.f10751b.getLabel(i);
    }
}
