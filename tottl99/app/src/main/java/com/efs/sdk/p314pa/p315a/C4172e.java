package com.efs.sdk.p314pa.p315a;

import android.os.SystemClock;
import android.util.Printer;
import java.util.Iterator;
import java.util.Vector;

/* renamed from: com.efs.sdk.pa.a.e */
/* loaded from: classes.dex */
final class C4172e implements Printer {

    /* renamed from: f */
    private long f15507f;

    /* renamed from: b */
    private boolean f15503b = false;

    /* renamed from: c */
    private String f15504c = null;

    /* renamed from: d */
    private long f15505d = -1;

    /* renamed from: e */
    private long f15506e = -1;

    /* renamed from: a */
    Vector<AbstractC4171d> f15502a = new Vector<>();

    @Override // android.util.Printer
    public final void println(String str) {
        if (str.startsWith(">")) {
            this.f15505d = SystemClock.elapsedRealtime();
            this.f15506e = SystemClock.currentThreadTimeMillis();
            this.f15504c = str;
            this.f15503b = true;
            Iterator<AbstractC4171d> it = this.f15502a.iterator();
            while (it.hasNext()) {
                it.next();
            }
        } else if (!this.f15503b || !str.startsWith("<")) {
        } else {
            this.f15503b = false;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f15505d;
            if (elapsedRealtime <= this.f15507f) {
                return;
            }
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis() - this.f15506e;
            Iterator<AbstractC4171d> it2 = this.f15502a.iterator();
            while (it2.hasNext()) {
                it2.next().mo14706a(this.f15504c, elapsedRealtime, currentThreadTimeMillis);
            }
        }
    }
}
