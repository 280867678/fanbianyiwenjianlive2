package tencent.p494p5;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Objects;
import tencent.p494p5.C4282n;

/* renamed from: tencent.p5.m */
/* loaded from: classes.dex */
public class AsynchronousMediaCodecBufferEnqueuer extends Handler {
    public final /* synthetic */ C4282n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsynchronousMediaCodecBufferEnqueuer(C4282n nVar, Looper looper) {
        super(looper);
        this.this$0 = nVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C4282n.C4283a aVar;
        C4282n nVar = this.this$0;
        Objects.requireNonNull(nVar);
        int i = message.what;
        if (i == 0) {
            aVar = (C4282n.C4283a) message.obj;
            try {
                nVar.f16974a.queueInputBuffer(aVar.f16981a, aVar.f16982b, aVar.f16983c, aVar.f16985e, aVar.f16986f);
            } catch (RuntimeException e) {
                nVar.f16977d.set(e);
            }
        } else if (i != 1) {
            if (i != 2) {
                nVar.f16977d.set(new IllegalStateException(String.valueOf(message.what)));
            } else {
                nVar.f16978e.m665b();
            }
            aVar = null;
        } else {
            aVar = (C4282n.C4283a) message.obj;
            int i2 = aVar.f16981a;
            int i3 = aVar.f16982b;
            MediaCodec.CryptoInfo cryptoInfo = aVar.f16984d;
            long j = aVar.f16985e;
            int i4 = aVar.f16986f;
            try {
                if (nVar.f16979f) {
                    synchronized (C4282n.f16973i) {
                        nVar.f16974a.queueSecureInputBuffer(i2, i3, cryptoInfo, j, i4);
                    }
                } else {
                    nVar.f16974a.queueSecureInputBuffer(i2, i3, cryptoInfo, j, i4);
                }
            } catch (RuntimeException e2) {
                nVar.f16977d.set(e2);
            }
        }
        if (aVar != null) {
            ArrayDeque<C4282n.C4283a> arrayDeque = C4282n.f16972h;
            synchronized (arrayDeque) {
                arrayDeque.add(aVar);
            }
        }
    }
}
