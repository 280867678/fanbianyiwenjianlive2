package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

/* loaded from: classes3.dex */
public class DateSorter {
    public static int DAY_COUNT = 5;

    /* renamed from: a  reason: collision with root package name */
    private android.webkit.DateSorter f1618a;

    /* renamed from: b  reason: collision with root package name */
    private IX5DateSorter f1619b;

    static {
        a();
    }

    public DateSorter(Context context) {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            this.f1618a = new android.webkit.DateSorter(context);
        } else {
            this.f1619b = a2.c().h(context);
        }
    }

    private static boolean a() {
        w a2 = w.a();
        return a2 != null && a2.b();
    }

    public long getBoundary(int i) {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? this.f1618a.getBoundary(i) : this.f1619b.getBoundary(i);
    }

    public int getIndex(long j) {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? this.f1618a.getIndex(j) : this.f1619b.getIndex(j);
    }

    public String getLabel(int i) {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? this.f1618a.getLabel(i) : this.f1619b.getLabel(i);
    }
}
