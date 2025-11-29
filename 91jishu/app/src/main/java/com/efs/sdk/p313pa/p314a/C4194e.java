package com.efs.sdk.p313pa.p314a;

import android.os.SystemClock;
import android.util.Printer;
import java.util.Iterator;
import java.util.Vector;

/* renamed from: com.efs.sdk.pa.a.e */
/* loaded from: classes.dex */
final class C4194e implements Printer {

    /* renamed from: f */
    private long f15519f;

    /* renamed from: b */
    private boolean f15515b = false;

    /* renamed from: c */
    private String f15516c = null;

    /* renamed from: d */
    private long f15517d = -1;

    /* renamed from: e */
    private long f15518e = -1;

    /* renamed from: a */
    Vector<AbstractC4193d> f15514a = new Vector<>();

    @Override // android.util.Printer
    public final void println(String str) {
        if (str.startsWith(">")) {
            this.f15517d = SystemClock.elapsedRealtime();
            this.f15518e = SystemClock.currentThreadTimeMillis();
            this.f15516c = str;
            this.f15515b = true;
            Iterator<AbstractC4193d> it = this.f15514a.iterator();
            while (it.hasNext()) {
                it.next();
            }
        } else if (!this.f15515b || !str.startsWith("<")) {
        } else {
            this.f15515b = false;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f15517d;
            if (elapsedRealtime <= this.f15519f) {
                return;
            }
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis() - this.f15518e;
            Iterator<AbstractC4193d> it2 = this.f15514a.iterator();
            while (it2.hasNext()) {
                it2.next().mo12445a(this.f15516c, elapsedRealtime, currentThreadTimeMillis);
            }
        }
    }
}
