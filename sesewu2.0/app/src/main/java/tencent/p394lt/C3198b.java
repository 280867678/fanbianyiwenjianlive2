package tencent.p394lt;

import javax.annotation.Nullable;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;

/* compiled from: CacheInterceptor.java */
/* renamed from: tencent.lt.b */
/* loaded from: classes.dex */
public final class C3198b implements Interceptor {
    @Nullable

    /* renamed from: a */
    public final InternalCache f13570a;

    public C3198b(@Nullable InternalCache gVar) {
        this.f13570a = gVar;
    }

    /* renamed from: b */
    public static boolean m7113b(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }

    /* renamed from: c */
    public static boolean m7112c(String str) {
        return !"Connection".equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }

    /* renamed from: d */
    public static C2793i0 m7111d(C2793i0 i0Var) {
        if (i0Var == null || i0Var.f12177g == null) {
            return i0Var;
        }
        C2793i0.C2794a aVar = new C2793i0.C2794a(i0Var);
        aVar.f12191g = null;
        return aVar.m7641a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x020f, code lost:
        if (r3 > 0) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0364 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x036f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0, types: [tencent.jt.d0, tencent.jt.i0] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p332jt.C2793i0 mo61a(tencent.p332jt.Interceptor.AbstractC2808a r26) {
        /*
            Method dump skipped, instructions count: 1438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p394lt.C3198b.mo61a(tencent.jt.x$a):tencent.jt.i0");
    }
}
