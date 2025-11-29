package p067e.slzhibo.library.ui.view.widget.pickView.timer;

import android.os.Handler;
import android.os.Message;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;

/* renamed from: e.t.a.h.f.k.x.f.b */
/* loaded from: classes2.dex */
public final class MessageHandler extends Handler {

    /* renamed from: a */
    public final WheelView f19820a;

    public MessageHandler(WheelView wheelView) {
        this.f19820a = wheelView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1000) {
            this.f19820a.invalidate();
        } else if (i == 2000) {
            this.f19820a.m13702a(WheelView.ACTION.FLING);
        } else if (i == 3000) {
            this.f19820a.m13690f();
        }
    }
}
