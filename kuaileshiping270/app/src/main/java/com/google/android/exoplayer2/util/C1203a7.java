package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.AbstractC2101z6;
import java.util.Queue;

/* renamed from: com.google.android.exoplayer2.util.a7 */
/* loaded from: classes6.dex */
public class C1203a7 {

    /* renamed from: com.google.android.exoplayer2.util.a7$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o implements AbstractC2101z6.OooO00o {
        public final /* synthetic */ Queue OooO00o;
        public final /* synthetic */ C1313d7 OooO0O0;
        public final /* synthetic */ AbstractC2101z6.OooO00o OooO0OO;

        public OooO00o(Queue queue, C1313d7 d7Var, AbstractC2101z6.OooO00o oooO00o, AbstractC2101z6 z6Var) {
            this.OooO00o = queue;
            this.OooO0O0 = d7Var;
            this.OooO0OO = oooO00o;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2101z6.OooO00o
        public void OooO00o() {
            C1203a7.OooO0OO(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }
    }

    public static void OooO0O0(C1313d7 d7Var, C2065y7 y7Var, AbstractC2101z6.OooO00o oooO00o) {
        C1387f8.OooO0o0().OooO0O0(">> Enter request \"%s\" all interceptors", d7Var.OooOO0());
        OooO0OO(C1239b7.OooO0OO(y7Var), d7Var, oooO00o);
    }

    public static void OooO0OO(@NonNull Queue<AbstractC2101z6> queue, C1313d7 d7Var, AbstractC2101z6.OooO00o oooO00o) {
        AbstractC2101z6 poll = queue.poll();
        if (poll == null) {
            C1387f8.OooO0o0().OooO0O0("<< Pass request \"%s\" all interceptors", d7Var.OooOO0());
            oooO00o.OooO00o();
            return;
        }
        C2065y7 y7Var = C2102z7.OooO0Oo().get(poll.getClass());
        C1387f8.OooO0o0().OooO0O0("interceptor \"%s\" execute, for request \"%s\", global:%s, priority:%s", poll.getClass().getSimpleName(), d7Var.OooOO0(), Boolean.valueOf(y7Var.OooOoO0()), Integer.valueOf(y7Var.OooOOO0()));
        d7Var.OooOO0o = new OooO00o(queue, d7Var, oooO00o, poll);
        poll.OooO00o(d7Var);
    }
}
