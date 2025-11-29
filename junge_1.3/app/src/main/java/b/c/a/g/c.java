package b.c.a.g;

import de.robv.android.xposed.XC_MethodHook;

/* loaded from: classes.dex */
public class c extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f2645b;

    public c(e eVar) {
        this.f2645b = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051 A[Catch: Exception -> 0x00a1, TryCatch #0 {Exception -> 0x00a1, blocks: (B:2:0x0000, B:4:0x001d, B:6:0x0021, B:9:0x0038, B:11:0x0044, B:13:0x0047, B:14:0x004d, B:16:0x0051, B:18:0x0054, B:19:0x0059, B:21:0x005e, B:24:0x006b, B:26:0x007f, B:27:0x0086), top: B:31:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e A[Catch: Exception -> 0x00a1, TryCatch #0 {Exception -> 0x00a1, blocks: (B:2:0x0000, B:4:0x001d, B:6:0x0021, B:9:0x0038, B:11:0x0044, B:13:0x0047, B:14:0x004d, B:16:0x0051, B:18:0x0054, B:19:0x0059, B:21:0x005e, B:24:0x006b, B:26:0x007f, B:27:0x0086), top: B:31:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f A[Catch: Exception -> 0x00a1, TryCatch #0 {Exception -> 0x00a1, blocks: (B:2:0x0000, B:4:0x001d, B:6:0x0021, B:9:0x0038, B:11:0x0044, B:13:0x0047, B:14:0x004d, B:16:0x0051, B:18:0x0054, B:19:0x0059, B:21:0x005e, B:24:0x006b, B:26:0x007f, B:27:0x0086), top: B:31:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void afterHookedMethod(de.robv.android.xposed.XC_MethodHook.MethodHookParam r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r9.thisObject     // Catch: Exception -> 0x00a1
            r1 = r0
            javax.crypto.Cipher r1 = (javax.crypto.Cipher) r1     // Catch: Exception -> 0x00a1
            int r0 = java.lang.System.identityHashCode(r0)     // Catch: Exception -> 0x00a1
            b.c.a.g.e r2 = r8.f2645b     // Catch: Exception -> 0x00a1
            java.util.HashMap<java.lang.Integer, b.c.a.e.a> r2 = r2.f2647a     // Catch: Exception -> 0x00a1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)     // Catch: Exception -> 0x00a1
            java.lang.Object r2 = r2.get(r3)     // Catch: Exception -> 0x00a1
            b.c.a.e.a r2 = (b.c.a.e.a) r2     // Catch: Exception -> 0x00a1
            java.lang.Object[] r3 = r9.args     // Catch: Exception -> 0x00a1
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x0042
            int r6 = r3.length     // Catch: Exception -> 0x00a1
            r7 = 3
            if (r6 != r7) goto L_0x0042
            r3 = r3[r4]     // Catch: Exception -> 0x00a1
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: Exception -> 0x00a1
            int r3 = r3.intValue()     // Catch: Exception -> 0x00a1
            java.lang.Object[] r4 = r9.args     // Catch: Exception -> 0x00a1
            r6 = 2
            r4 = r4[r6]     // Catch: Exception -> 0x00a1
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: Exception -> 0x00a1
            int r4 = r4.intValue()     // Catch: Exception -> 0x00a1
            if (r3 < 0) goto L_0x004d
            if (r4 <= 0) goto L_0x004d
            byte[] r6 = new byte[r4]     // Catch: Exception -> 0x00a1
            java.lang.Object[] r7 = r9.args     // Catch: Exception -> 0x00a1
            r7 = r7[r5]     // Catch: Exception -> 0x00a1
            java.lang.System.arraycopy(r7, r3, r6, r5, r4)     // Catch: Exception -> 0x00a1
            goto L_0x004f
        L_0x0042:
            if (r3 == 0) goto L_0x004d
            int r6 = r3.length     // Catch: Exception -> 0x00a1
            if (r6 != r4) goto L_0x004d
            r3 = r3[r5]     // Catch: Exception -> 0x00a1
            r6 = r3
            byte[] r6 = (byte[]) r6     // Catch: Exception -> 0x00a1
            goto L_0x004f
        L_0x004d:
            byte[] r6 = new byte[r5]     // Catch: Exception -> 0x00a1
        L_0x004f:
            if (r6 == 0) goto L_0x0059
            int r3 = r6.length     // Catch: Exception -> 0x00a1
            if (r3 <= 0) goto L_0x0059
            java.io.ByteArrayOutputStream r3 = r2.f2624d     // Catch: Exception -> 0x00a1
            r3.write(r6)     // Catch: Exception -> 0x00a1
        L_0x0059:
            int r3 = r6.length     // Catch: Exception -> 0x00a1
            r4 = 117(0x75, float:1.64E-43)
            if (r3 < r4) goto L_0x006b
            java.lang.String r3 = r1.getAlgorithm()     // Catch: Exception -> 0x00a1
            java.lang.String r4 = "RSA"
            boolean r3 = r3.contains(r4)     // Catch: Exception -> 0x00a1
            if (r3 == 0) goto L_0x006b
            return
        L_0x006b:
            java.lang.Object r9 = r9.getResult()     // Catch: Exception -> 0x00a1
            java.lang.Class r3 = r9.getClass()     // Catch: Exception -> 0x00a1
            java.lang.String r3 = r3.getName()     // Catch: Exception -> 0x00a1
            java.lang.String r4 = "[B"
            boolean r3 = r3.equals(r4)     // Catch: Exception -> 0x00a1
            if (r3 == 0) goto L_0x0086
            java.io.ByteArrayOutputStream r3 = r2.f2622b     // Catch: Exception -> 0x00a1
            byte[] r9 = (byte[]) r9     // Catch: Exception -> 0x00a1
            r3.write(r9)     // Catch: Exception -> 0x00a1
        L_0x0086:
            java.lang.String r9 = r1.getAlgorithm()     // Catch: Exception -> 0x00a1
            r2.f2621a = r9     // Catch: Exception -> 0x00a1
            java.lang.String r9 = com.junge.algorithmAide.hook.Tools.e()     // Catch: Exception -> 0x00a1
            r2.f2623c = r9     // Catch: Exception -> 0x00a1
            r2.a()     // Catch: Exception -> 0x00a1
            b.c.a.g.e r9 = r8.f2645b     // Catch: Exception -> 0x00a1
            java.util.HashMap<java.lang.Integer, b.c.a.e.a> r9 = r9.f2647a     // Catch: Exception -> 0x00a1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: Exception -> 0x00a1
            r9.remove(r0)     // Catch: Exception -> 0x00a1
            goto L_0x00a5
        L_0x00a1:
            r9 = move-exception
            r9.printStackTrace()
        L_0x00a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b.c.a.g.c.afterHookedMethod(de.robv.android.xposed.XC_MethodHook$MethodHookParam):void");
    }
}
