package defpackage;

import android.os.Handler;
import android.os.Message;
import com.contrarywind.view.WheelView;

/* compiled from: MessageHandler.java */
/* renamed from: g4  reason: default package */
/* loaded from: classes.dex */
public final class g4 extends Handler {
    private final WheelView a;

    public g4(WheelView wheelView) {
        this.a = wheelView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1000) {
            this.a.invalidate();
        } else if (i == 2000) {
            this.a.a(WheelView.ACTION.FLING);
        } else if (i == 3000) {
            this.a.c();
        }
    }
}
