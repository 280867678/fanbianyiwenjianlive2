package com.efs.sdk.p318pa.p319a;

import android.os.SystemClock;
import android.util.Printer;
import java.util.Iterator;
import java.util.Vector;

/* renamed from: com.efs.sdk.pa.a.e */
/* loaded from: classes.dex */
final class C4267e implements Printer {

    /* renamed from: f */
    private long f15692f;

    /* renamed from: b */
    private boolean f15688b = false;

    /* renamed from: c */
    private String f15689c = null;

    /* renamed from: d */
    private long f15690d = -1;

    /* renamed from: e */
    private long f15691e = -1;

    /* renamed from: a */
    Vector<AbstractC4266d> f15687a = new Vector<>();

    @Override // android.util.Printer
    public final void println(String str) {
        if (str.startsWith(">")) {
            this.f15690d = SystemClock.elapsedRealtime();
            this.f15691e = SystemClock.currentThreadTimeMillis();
            this.f15689c = str;
            this.f15688b = true;
            Iterator<AbstractC4266d> it = this.f15687a.iterator();
            while (it.hasNext()) {
                it.next();
            }
        } else if (!this.f15688b || !str.startsWith("<")) {
        } else {
            this.f15688b = false;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f15690d;
            if (elapsedRealtime <= this.f15692f) {
                return;
            }
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis() - this.f15691e;
            Iterator<AbstractC4266d> it2 = this.f15687a.iterator();
            while (it2.hasNext()) {
                it2.next().mo13356a(this.f15689c, elapsedRealtime, currentThreadTimeMillis);
            }
        }
    }
}
