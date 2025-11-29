package tencent.p619t6;

import java.util.regex.Pattern;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.t6.c */
/* loaded from: classes.dex */
public final class CssParser {

    /* renamed from: c */
    public static final Pattern f20466c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: a */
    public final ParsableByteArray f20467a = new ParsableByteArray();

    /* renamed from: b */
    public final StringBuilder f20468b = new StringBuilder();

    /* renamed from: a */
    public static String m3411a(ParsableByteArray b0Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = b0Var.f26284b;
        int i2 = b0Var.f26285c;
        while (i < i2 && !z) {
            char c = (char) b0Var.f26283a[i];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c);
            }
        }
        b0Var.m731F(i - b0Var.f26284b);
        return sb.toString();
    }

    /* renamed from: b */
    public static String m3410b(ParsableByteArray b0Var, StringBuilder sb) {
        m3409c(b0Var);
        if (b0Var.m730a() == 0) {
            return null;
        }
        String a = m3411a(b0Var, sb);
        if (!"".equals(a)) {
            return a;
        }
        StringBuilder sb2 = new StringBuilder(1);
        sb2.append((char) b0Var.m711t());
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0068 A[LOOP:1: B:4:0x0002->B:37:0x0068, LOOP_END] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m3409c(tencent.p774y6.ParsableByteArray r8) {
        /*
            r0 = 1
        L1:
            r1 = r0
        L2:
            int r2 = r8.m730a()
            if (r2 <= 0) goto L6a
            if (r1 == 0) goto L6a
            int r1 = r8.f26284b
            byte[] r2 = r8.f26283a
            r1 = r2[r1]
            char r1 = (char) r1
            r2 = 9
            r3 = 0
            if (r1 == r2) goto L28
            r2 = 10
            if (r1 == r2) goto L28
            r2 = 12
            if (r1 == r2) goto L28
            r2 = 13
            if (r1 == r2) goto L28
            r2 = 32
            if (r1 == r2) goto L28
            r1 = r3
            goto L2c
        L28:
            r8.m731F(r0)
            r1 = r0
        L2c:
            if (r1 != 0) goto L1
            int r1 = r8.f26284b
            int r2 = r8.f26285c
            byte[] r4 = r8.f26283a
            int r5 = r1 + 2
            if (r5 > r2) goto L64
            int r5 = r1 + 1
            r1 = r4[r1]
            r6 = 47
            if (r1 != r6) goto L64
            int r1 = r5 + 1
            r5 = r4[r5]
            r7 = 42
            if (r5 != r7) goto L64
        L48:
            int r5 = r1 + 1
            if (r5 >= r2) goto L5c
            r1 = r4[r1]
            char r1 = (char) r1
            if (r1 != r7) goto L5a
            r1 = r4[r5]
            char r1 = (char) r1
            if (r1 != r6) goto L5a
            int r2 = r5 + 1
            r1 = r2
            goto L48
        L5a:
            r1 = r5
            goto L48
        L5c:
            int r1 = r8.f26284b
            int r2 = r2 - r1
            r8.m731F(r2)
            r1 = r0
            goto L65
        L64:
            r1 = r3
        L65:
            if (r1 == 0) goto L68
            goto L1
        L68:
            r1 = r3
            goto L2
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p619t6.CssParser.m3409c(tencent.y6.b0):void");
    }
}
