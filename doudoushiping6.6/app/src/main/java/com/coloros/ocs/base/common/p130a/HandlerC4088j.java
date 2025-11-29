package com.coloros.ocs.base.common.p130a;

import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.common.C4059a;
import com.coloros.ocs.base.common.HandlerC4094b;
import com.coloros.ocs.base.p128a.C4014b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.common.a.j */
/* loaded from: classes2.dex */
public class HandlerC4088j extends HandlerC4094b {

    /* renamed from: a */
    AbstractC4082g f11856a;

    /* renamed from: b */
    AbstractC4081f f11857b;

    /* renamed from: c */
    private final String f11858c = HandlerC4088j.class.getSimpleName();

    /* renamed from: d */
    private HandlerC4087i f11859d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HandlerC4088j(Looper looper, HandlerC4087i iVar) {
        super(looper);
        this.f11859d = iVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        C4014b.m57132b(this.f11858c, "business handler what ".concat(String.valueOf(i)));
        if (i == 100) {
            AbstractC4082g gVar = this.f11856a;
            if (gVar != null) {
                gVar.onConnectionSucceed();
            }
            Message obtain = Message.obtain();
            obtain.what = 5;
            this.f11859d.sendMessage(obtain);
        } else if (i == 101) {
            int i2 = message.arg1;
            AbstractC4081f fVar = this.f11857b;
            if (fVar != null) {
                fVar.m56956a(new C4059a(i2));
                return;
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 5;
            this.f11859d.sendMessage(obtain2);
        }
    }
}
