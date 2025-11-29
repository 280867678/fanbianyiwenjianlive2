package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

/* loaded from: classes2.dex */
public class DateSorter {
    public static int DAY_COUNT = 5;

    /* renamed from: a  reason: collision with root package name */
    public android.webkit.DateSorter f6732a;

    /* renamed from: b  reason: collision with root package name */
    public IX5DateSorter f6733b;

    static {
        a();
    }

    public DateSorter(Context context) {
        w a2 = w.a();
        if (a2 == null || !a2.b()) {
            this.f6732a = new android.webkit.DateSorter(context);
        } else {
            this.f6733b = a2.c().h(context);
        }
    }

    public static boolean a() {
        w a2 = w.a();
        return a2 != null && a2.b();
    }

    public long getBoundary(int i2) {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? this.f6732a.getBoundary(i2) : this.f6733b.getBoundary(i2);
    }

    public int getIndex(long j) {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? this.f6732a.getIndex(j) : this.f6733b.getIndex(j);
    }

    public String getLabel(int i2) {
        w a2 = w.a();
        return (a2 == null || !a2.b()) ? this.f6732a.getLabel(i2) : this.f6733b.getLabel(i2);
    }
}
