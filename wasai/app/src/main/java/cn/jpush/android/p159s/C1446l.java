package cn.jpush.android.p159s;

import android.os.CountDownTimer;

/* renamed from: cn.jpush.android.s.l */
/* loaded from: classes.dex */
public class C1446l {

    /* renamed from: a */
    private CountDownTimer f7034a;

    /* renamed from: cn.jpush.android.s.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC1448a {
        /* renamed from: a */
        void mo17845a();
    }

    /* renamed from: a */
    public void m17920a() {
        CountDownTimer countDownTimer = this.f7034a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f7034a = null;
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [cn.jpush.android.s.l$1] */
    /* renamed from: a */
    public void m17919a(final AbstractC1448a aVar, long j, long j2) {
        this.f7034a = new CountDownTimer(j, j2) { // from class: cn.jpush.android.s.l.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                AbstractC1448a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo17845a();
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j3) {
            }
        }.start();
    }
}
