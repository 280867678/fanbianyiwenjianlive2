package com.hex.wanshiwu.ui;

import android.os.CountDownTimer;
import android.util.Log;

/* renamed from: com.hex.wanshiwu.ui.BDCountDownTimer */
/* loaded from: classes2.dex */
public class BDCountDownTimer extends CountDownTimer {

    /* renamed from: a */
    public long f28709a;

    /* renamed from: b */
    public BDCountDownTimeListener f28710b;

    /* renamed from: com.hex.wanshiwu.ui.BDCountDownTimer$BDCountDownTimeListener */
    /* loaded from: classes2.dex */
    public interface BDCountDownTimeListener {
        /* renamed from: a */
        void m14739a();

        /* renamed from: a */
        void m14738a(long j);
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        this.f28710b.m14739a();
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
        Log.d("BDCountDownTimer", "millisUntilFinished ==" + j);
        this.f28709a = j;
        this.f28710b.m14738a(j);
    }
}
