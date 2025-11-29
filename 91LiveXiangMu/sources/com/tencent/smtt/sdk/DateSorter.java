package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

/* loaded from: classes3.dex */
public class DateSorter {
    public static int DAY_COUNT = 5;

    /* renamed from: a  reason: collision with root package name */
    private android.webkit.DateSorter f653a;

    /* renamed from: b  reason: collision with root package name */
    private IX5DateSorter f654b;

    static {
        a();
    }

    public DateSorter(Context context) {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            this.f653a = new android.webkit.DateSorter(context);
        } else {
            this.f654b = a2.c().h(context);
        }
    }

    private static boolean a() {
        w a2 = w.a();
        return a2 != null && a2.b();
    }

    public long getBoundary(int i) {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? this.f653a.getBoundary(i) : this.f654b.getBoundary(i);
    }

    public int getIndex(long j) {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? this.f653a.getIndex(j) : this.f654b.getIndex(j);
    }

    public String getLabel(int i) {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? this.f653a.getLabel(i) : this.f654b.getLabel(i);
    }
}
