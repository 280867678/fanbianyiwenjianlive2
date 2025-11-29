package com.efs.sdk.pa.a;

import android.os.SystemClock;
import android.util.Printer;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes7.dex */
final class e implements Printer {
    private long f;

    /* renamed from: b  reason: collision with root package name */
    private boolean f1314b = false;
    private String c = null;
    private long d = -1;
    private long e = -1;

    /* renamed from: a  reason: collision with root package name */
    Vector<d> f1313a = new Vector<>();

    @Override // android.util.Printer
    public final void println(String str) {
        if (str.startsWith(">")) {
            this.d = SystemClock.elapsedRealtime();
            this.e = SystemClock.currentThreadTimeMillis();
            this.c = str;
            this.f1314b = true;
            Iterator<d> it = this.f1313a.iterator();
            while (it.hasNext()) {
                it.next();
            }
        } else if (!this.f1314b || !str.startsWith("<")) {
        } else {
            this.f1314b = false;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            if (elapsedRealtime <= this.f) {
                return;
            }
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis() - this.e;
            Iterator<d> it2 = this.f1313a.iterator();
            while (it2.hasNext()) {
                it2.next().a(this.c, elapsedRealtime, currentThreadTimeMillis);
            }
        }
    }
}
