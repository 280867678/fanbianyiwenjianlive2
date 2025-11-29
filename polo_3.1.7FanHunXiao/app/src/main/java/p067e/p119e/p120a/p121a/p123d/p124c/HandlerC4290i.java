package p067e.p119e.p120a.p121a.p123d.p124c;

import android.os.Looper;
import android.os.Message;
import p067e.p119e.p120a.p121a.p122c.C4263a;
import p067e.p119e.p120a.p121a.p123d.C4267a;
import p067e.p119e.p120a.p121a.p123d.HandlerC4268b;

/* renamed from: e.e.a.a.d.c.i */
/* loaded from: classes.dex */
public class HandlerC4290i extends HandlerC4268b {

    /* renamed from: a */
    public final String f13123a = HandlerC4290i.class.getSimpleName();

    /* renamed from: b */
    public HandlerC4289h f13124b;

    /* renamed from: c */
    public AbstractC4284f f13125c;

    /* renamed from: d */
    public AbstractC4283e f13126d;

    public HandlerC4290i(Looper looper, HandlerC4289h hVar) {
        super(looper);
        this.f13124b = hVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        C4263a.m9335b(this.f13123a, "business handler what ".concat(String.valueOf(i)));
        if (i == 100) {
            AbstractC4284f fVar = this.f13125c;
            if (fVar != null) {
                fVar.onConnectionSucceed();
            }
            Message obtain = Message.obtain();
            obtain.what = 5;
            this.f13124b.sendMessage(obtain);
        } else if (i == 101) {
            int i2 = message.arg1;
            AbstractC4283e eVar = this.f13126d;
            if (eVar != null) {
                eVar.m9293a(new C4267a(i2));
                return;
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 5;
            this.f13124b.sendMessage(obtain2);
        }
    }
}
