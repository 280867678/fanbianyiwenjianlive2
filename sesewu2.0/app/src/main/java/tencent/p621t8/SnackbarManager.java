package tencent.p621t8;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Objects;

/* renamed from: tencent.t8.d */
/* loaded from: classes.dex */
public class SnackbarManager {

    /* renamed from: c */
    public static SnackbarManager f20574c;

    /* renamed from: a */
    public final Object f20575a = new Object();

    /* renamed from: b */
    public final Handler f20576b = new Handler(Looper.getMainLooper(), new C5436a());

    /* compiled from: SnackbarManager.java */
    /* renamed from: tencent.t8.d$a */
    /* loaded from: classes.dex */
    public class C5436a implements Handler.Callback {
        public C5436a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            SnackbarManager dVar = SnackbarManager.this;
            C5437b bVar = (C5437b) message.obj;
            synchronized (dVar.f20575a) {
                if (bVar == null) {
                    Objects.requireNonNull(bVar);
                    throw null;
                }
            }
            return true;
        }
    }

    /* compiled from: SnackbarManager.java */
    /* renamed from: tencent.t8.d$b */
    /* loaded from: classes.dex */
    public static class C5437b {
    }
}
