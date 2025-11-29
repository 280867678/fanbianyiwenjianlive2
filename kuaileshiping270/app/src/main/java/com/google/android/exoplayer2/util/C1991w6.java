package com.google.android.exoplayer2.util;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.didi.drouter.remote.RemoteCommand;
import com.didi.drouter.remote.RemoteResult;
import com.google.android.exoplayer2.util.AbstractC1883t6;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.exoplayer2.util.w6 */
/* loaded from: classes6.dex */
public class C1991w6 {
    public static final AtomicInteger OooO0O0 = new AtomicInteger(0);
    public final RemoteResult OooO00o = new RemoteResult("executing");

    /* renamed from: com.google.android.exoplayer2.util.w6$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements Runnable {
        public final /* synthetic */ RemoteCommand OooO0Oo;

        public OooO00o(RemoteCommand remoteCommand) {
            this.OooO0Oo = remoteCommand;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1991w6.this.OooO0OO(this.OooO0Oo);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.w6$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 implements AbstractC1386f7 {
        public final /* synthetic */ RemoteCommand OooO00o;

        public OooO0O0(C1991w6 w6Var, RemoteCommand remoteCommand) {
            this.OooO00o = remoteCommand;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1386f7
        public void OooO00o(@NonNull C1349e7 e7Var) {
            if (this.OooO00o.OooO != null) {
                C1387f8.OooO0o0().OooO0O0("[Server] \"%s\" result start callback", this.OooO00o);
                RemoteCommand remoteCommand = new RemoteCommand(1);
                remoteCommand.OooOO0 = e7Var.OooO();
                remoteCommand.OooOO0O = e7Var.OooO0oo();
                remoteCommand.OooOO0o = e7Var.OooO0O0();
                remoteCommand.OooOOO0 = e7Var.OooO00o();
                try {
                    AbstractC1883t6.OooO00o.OooOOoo(this.OooO00o.OooO).OooO0oO(remoteCommand);
                } catch (RemoteException e) {
                    C1387f8.OooO0o0().OooO0OO("[Server] \"%s\" callback Exception %s", this.OooO00o, e);
                }
            }
        }
    }

    @NonNull
    public RemoteResult OooO0O0(RemoteCommand remoteCommand) {
        OooO0O0.incrementAndGet();
        if (OooO0O0.get() >= 16) {
            C1387f8.OooO0o0().OooO0OO("[Server] binder thread pool %s is exploding, \"%s\"", Integer.valueOf(OooO0O0.get()), remoteCommand);
        }
        if (remoteCommand.OooO0oo != null) {
            if (OooO0O0.get() >= 16) {
                C1350e8.OooO0Oo(new OooO00o(remoteCommand));
            } else {
                OooO0OO(remoteCommand);
            }
        } else if (remoteCommand.OooOOO != null) {
            OooO0Oo(remoteCommand);
        }
        OooO0O0.decrementAndGet();
        return this.OooO00o;
    }

    public final void OooO0OO(RemoteCommand remoteCommand) {
        C1313d7 OooO00o2 = C1810r6.OooO00o(remoteCommand.OooO0oo);
        Bundle bundle = remoteCommand.OooOO0o;
        if (bundle != null) {
            OooO00o2.OooO0O0 = bundle;
        }
        Map<String, Object> map = remoteCommand.OooOOO0;
        if (map != null) {
            OooO00o2.OooO0OO = map;
        }
        OooO00o2.OooOOO0(C1810r6.OooO0OO(), remoteCommand.OooO != null ? new OooO0O0(this, remoteCommand) : null);
        this.OooO00o.OooO0Oo = "success";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[Catch: Exception -> 0x0072, TRY_ENTER, TryCatch #1 {Exception -> 0x0072, blocks: (B:5:0x001a, B:7:0x0024, B:10:0x0039, B:11:0x003c, B:15:0x0052, B:16:0x005e), top: B:25:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void OooO0Oo(com.didi.drouter.remote.RemoteCommand r8) {
        /*
            r7 = this;
            java.lang.Class<?> r0 = r8.OooOOO
            com.google.android.exoplayer2.util.u7 r0 = com.google.android.exoplayer2.util.C1810r6.OooO0O0(r0)
            java.lang.String r1 = r8.OooOOOO
            r0.OooO0OO(r1)
            java.lang.Object r1 = r8.OooOOOo
            r0.OooO0Oo(r1)
            java.lang.Object[] r1 = r8.OooOOo
            java.lang.Object r1 = r0.OooO0O0(r1)
            if (r1 == 0) goto L80
            r2 = 1
            r3 = 0
            java.lang.Class r4 = r1.getClass()     // Catch: java.lang.Exception -> L72
            com.google.android.exoplayer2.util.v7 r0 = com.google.android.exoplayer2.util.C1884t7.OooO00o(r0, r4)     // Catch: java.lang.Exception -> L72
            if (r0 == 0) goto L4f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            r4.<init>()     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            java.lang.String r5 = r8.OooOOo0     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            r4.append(r5)     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            java.lang.String r5 = "_$$_"
            r4.append(r5)     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            java.lang.Object[] r5 = r8.OooOOoo     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            if (r5 != 0) goto L39
            r5 = 0
            goto L3c
        L39:
            java.lang.Object[] r5 = r8.OooOOoo     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            int r5 = r5.length     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
        L3c:
            r4.append(r5)     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            java.lang.String r4 = r4.toString()     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            com.didi.drouter.remote.RemoteResult r5 = r7.OooO00o     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            java.lang.Object[] r6 = r8.OooOOoo     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            java.lang.Object r0 = r0.OooO0O0(r1, r4, r6)     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            r5.OooO0o0 = r0     // Catch: com.google.android.exoplayer2.util.AbstractC1955v7.OooO00o -> L4f java.lang.Exception -> L72
            r0 = 1
            goto L50
        L4f:
            r0 = 0
        L50:
            if (r0 != 0) goto L5e
            com.didi.drouter.remote.RemoteResult r0 = r7.OooO00o     // Catch: java.lang.Exception -> L72
            java.lang.String r4 = r8.OooOOo0     // Catch: java.lang.Exception -> L72
            java.lang.Object[] r5 = r8.OooOOoo     // Catch: java.lang.Exception -> L72
            java.lang.Object r1 = com.google.android.exoplayer2.util.C1314d8.OooO0O0(r1, r4, r5)     // Catch: java.lang.Exception -> L72
            r0.OooO0o0 = r1     // Catch: java.lang.Exception -> L72
        L5e:
            com.google.android.exoplayer2.util.f8 r0 = com.google.android.exoplayer2.util.C1387f8.OooO0o0()     // Catch: java.lang.Exception -> L72
            java.lang.String r1 = "[Server] \"%s\" execute success"
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L72
            r4[r3] = r8     // Catch: java.lang.Exception -> L72
            r0.OooO0O0(r1, r4)     // Catch: java.lang.Exception -> L72
            com.didi.drouter.remote.RemoteResult r8 = r7.OooO00o     // Catch: java.lang.Exception -> L72
            java.lang.String r0 = "success"
            r8.OooO0Oo = r0     // Catch: java.lang.Exception -> L72
            return
        L72:
            r8 = move-exception
            com.google.android.exoplayer2.util.f8 r0 = com.google.android.exoplayer2.util.C1387f8.OooO0o0()
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r1[r3] = r8
            java.lang.String r8 = "[Server] invoke Exception %s"
            r0.OooO0OO(r8, r1)
        L80:
            com.didi.drouter.remote.RemoteResult r8 = r7.OooO00o
            java.lang.String r0 = "fail"
            r8.OooO0Oo = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1991w6.OooO0Oo(com.didi.drouter.remote.RemoteCommand):void");
    }
}
