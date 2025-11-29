package com.gg.ssp.video.videoview.e;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* compiled from: TimerCounterProxy */
public class l {
    private final int a = 1;
    private int b;
    private boolean c = true;
    private n d;
    private Handler e = new m(this, Looper.getMainLooper());

    public l(int i) {
        this.b = i;
    }

    public void setOnCounterUpdateListener(n nVar) {
        this.d = nVar;
    }

    public void a(int i, Bundle bundle) {
        switch (i) {
            case -99016:
            case -99009:
            case -99008:
            case -99007:
                b();
                return;
            case -99015:
            case -99014:
            case -99011:
            case -99010:
            case -99006:
            case -99005:
            case -99001:
                if (this.c) {
                    a();
                    return;
                }
                return;
            case -99013:
            case -99012:
            case -99004:
            case -99003:
            case -99002:
            default:
                return;
        }
    }

    public void b(int i, Bundle bundle) {
        b();
    }

    public void a() {
        d();
        this.e.sendEmptyMessage(1);
    }

    /* access modifiers changed from: private */
    public void c() {
        d();
        this.e.sendEmptyMessageDelayed(1, (long) this.b);
    }

    public void b() {
        d();
    }

    private void d() {
        this.e.removeMessages(1);
    }
}
