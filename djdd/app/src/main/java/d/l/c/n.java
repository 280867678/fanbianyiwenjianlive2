package d.l.c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import d.l.c.m;

/* loaded from: classes.dex */
class n extends Handler {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ m f10651a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m mVar, Looper looper) {
        super(looper);
        this.f10651a = mVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        m.b bVar = (m.b) message.obj;
        int i2 = message.what;
        if (i2 == 0) {
            bVar.a();
        } else if (i2 == 1) {
            bVar.mo5715c();
        }
        super.handleMessage(message);
    }
}
