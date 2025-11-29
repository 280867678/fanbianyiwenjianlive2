package e.t.a.h.f.k.x.f;

import android.os.Handler;
import android.os.Message;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;

/* compiled from: MessageHandler.java */
/* loaded from: classes2.dex */
public final class b extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final WheelView f13682a;

    public b(WheelView wheelView) {
        this.f13682a = wheelView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 1000) {
            this.f13682a.invalidate();
        } else if (i2 == 2000) {
            this.f13682a.a(WheelView.ACTION.FLING);
        } else if (i2 == 3000) {
            this.f13682a.f();
        }
    }
}
