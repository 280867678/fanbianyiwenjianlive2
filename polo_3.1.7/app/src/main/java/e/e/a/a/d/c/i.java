package e.e.a.a.d.c;

import android.os.Looper;
import android.os.Message;
import e.e.a.a.c.a;
import e.e.a.a.d.b;

/* loaded from: classes.dex */
public class i extends b {

    /* renamed from: a  reason: collision with root package name */
    public final String f8654a = i.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    public h f8655b;

    /* renamed from: c  reason: collision with root package name */
    public f f8656c;

    /* renamed from: d  reason: collision with root package name */
    public e f8657d;

    public i(Looper looper, h hVar) {
        super(looper);
        this.f8655b = hVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i2 = message.what;
        a.b(this.f8654a, "business handler what ".concat(String.valueOf(i2)));
        if (i2 == 100) {
            f fVar = this.f8656c;
            if (fVar != null) {
                fVar.onConnectionSucceed();
            }
            Message obtain = Message.obtain();
            obtain.what = 5;
            this.f8655b.sendMessage(obtain);
        } else if (i2 == 101) {
            int i3 = message.arg1;
            e eVar = this.f8657d;
            if (eVar != null) {
                eVar.a(new e.e.a.a.d.a(i3));
                return;
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 5;
            this.f8655b.sendMessage(obtain2);
        }
    }
}
