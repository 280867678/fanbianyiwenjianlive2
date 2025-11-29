package tencent.p740x3;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p740x3.C6621v3;

/* renamed from: tencent.x3.s4 */
/* loaded from: classes.dex */
public final class C6589s4 implements AbstractC6480k7<C6344b> {
    @Override // tencent.p740x3.AbstractC6480k7
    /* renamed from: a */
    public final void mo1472a(C6344b bVar) {
        String sb;
        int i;
        int i2;
        AbstractC6664y2 y2Var;
        C6344b bVar2 = bVar;
        AtomicInteger atomicInteger = C6621v3.f24708e;
        C6621v3.EnumC6622a aVar = C6621v3.EnumC6622a.UNRECOVERABLE_CRASH;
        EnumC6614u7 u7Var = EnumC6614u7.UNCAUGHT_EXCEPTION_ID;
        if (bVar2 == null) {
            C6483l1.m1574a(2, "StreamingErrorFrame", "Error is null, do not send the frame.");
        } else {
            boolean equals = u7Var.f24680c.equals(bVar2.f24122a);
            List<C6578r7> list = equals ? bVar2.f24129h : null;
            int incrementAndGet = C6621v3.f24708e.incrementAndGet();
            String str = bVar2.f24122a;
            long j = bVar2.f24123b;
            String str2 = bVar2.f24124c;
            String str3 = bVar2.f24125d;
            Throwable th = bVar2.f24126e;
            if (th == null) {
                sb = "";
            } else {
                StringBuilder sb2 = new StringBuilder();
                StackTraceElement[] stackTrace = th.getStackTrace();
                int length = stackTrace.length;
                for (int i3 = 0; i3 < length; i3++) {
                    length = length;
                    sb2.append(stackTrace[i3]);
                    sb2.append(C6572r2.f24602a);
                }
                if (th.getCause() != null) {
                    sb2.append(C6572r2.f24602a);
                    sb2.append("Caused by: ");
                    for (StackTraceElement stackTraceElement : th.getCause().getStackTrace()) {
                        sb2.append(stackTraceElement);
                        sb2.append(C6572r2.f24602a);
                    }
                }
                sb = sb2.toString();
            }
            String str4 = sb;
            String str5 = bVar2.f24122a;
            if (bVar2.f24126e != null) {
                if (u7Var.f24680c.equals(str5)) {
                    i = aVar.f24713d;
                } else {
                    i = C6621v3.EnumC6622a.CAUGHT_EXCEPTION.f24713d;
                }
            } else if (EnumC6614u7.NATIVE_CRASH.f24680c.equals(str5)) {
                i = aVar.f24713d;
            } else {
                i = C6621v3.EnumC6622a.RECOVERABLE_ERROR.f24713d;
            }
            int i4 = i;
            if (bVar2.f24126e == null) {
                i2 = C6621v3.EnumC6623b.NO_LOG.f24718d;
            } else {
                i2 = C6621v3.EnumC6623b.ANDROID_LOG_ATTACHED.f24718d;
            }
            int i5 = i2;
            Map<String, String> map = bVar2.f24127f;
            Map<String, String> map2 = bVar2.f24128g;
            char[] cArr = C6593s7.f24636d;
            C6621v3 v3Var = new C6621v3(new C6639w3(incrementAndGet, str, j, str2, str3, str4, i4, i5, map, map2, 1, list, "", ""));
            if (equals) {
                C6619v2 v2Var = C6555q2.m1529a().f24554a.f24672a.f24115a;
                if (!(v2Var == null || (y2Var = v2Var.f24185i) == null)) {
                    y2Var.mo1474a(v3Var);
                }
            } else {
                C6555q2.m1529a().m1528b(v3Var);
            }
        }
        String str6 = bVar2.f24125d;
    }
}
