package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

/* loaded from: classes2.dex */
public class DateSorter {
    public static int DAY_COUNT = 5;

    /* renamed from: a */
    public android.webkit.DateSorter f33165a;

    /* renamed from: b */
    public IX5DateSorter f33166b;

    static {
        m8217a();
    }

    public DateSorter(Context context) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            this.f33165a = new android.webkit.DateSorter(context);
        } else {
            this.f33166b = a.m7798c().m7698h(context);
        }
    }

    /* renamed from: a */
    public static boolean m8217a() {
        C4851u a = C4851u.m7803a();
        return a != null && a.m7800b();
    }

    public long getBoundary(int i) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? this.f33165a.getBoundary(i) : this.f33166b.getBoundary(i);
    }

    public int getIndex(long j) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? this.f33165a.getIndex(j) : this.f33166b.getIndex(j);
    }

    public String getLabel(int i) {
        C4851u a = C4851u.m7803a();
        return (a == null || !a.m7800b()) ? this.f33165a.getLabel(i) : this.f33166b.getLabel(i);
    }
}
