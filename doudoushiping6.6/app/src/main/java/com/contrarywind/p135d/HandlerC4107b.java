package com.contrarywind.p135d;

import android.os.Handler;
import android.os.Message;
import com.contrarywind.view.WheelView;

/* renamed from: com.contrarywind.d.b */
/* loaded from: classes2.dex */
public final class HandlerC4107b extends Handler {

    /* renamed from: a */
    public static final int f11913a = 1000;

    /* renamed from: b */
    public static final int f11914b = 2000;

    /* renamed from: c */
    public static final int f11915c = 3000;

    /* renamed from: d */
    private final WheelView f11916d;

    public HandlerC4107b(WheelView wheelView) {
        this.f11916d = wheelView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1000) {
            this.f11916d.invalidate();
        } else if (i == 2000) {
            this.f11916d.m56898a(WheelView.ACTION.FLING);
        } else if (i == 3000) {
            this.f11916d.m56893b();
        }
    }
}
