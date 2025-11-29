package tencent.p186f7;

import android.os.Looper;
import android.os.Message;
import tencent.p434n7.HandlerC3414d;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.s */
/* loaded from: classes.dex */
public final class HandlerC1895s extends HandlerC3414d {

    /* renamed from: a */
    public final /* synthetic */ AbstractC1864b f9024a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1895s(AbstractC1864b bVar, Looper looper) {
        super(looper);
        this.f9024a = bVar;
    }

    /* renamed from: a */
    public static final boolean m8661a(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        if (r0 == 5) goto L15;
     */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleMessage(android.os.Message r8) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p186f7.HandlerC1895s.handleMessage(android.os.Message):void");
    }
}
