package e.j.a.a.s0.o;

import com.tencent.qcloud.core.util.IOUtils;
import e.j.a.a.s0.b;
import e.j.a.a.s0.c;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.p;
import e.j.a.a.w0.v;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: SsaDecoder.java */
/* loaded from: classes.dex */
public final class a extends c {
    public static final Pattern s = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)(?::|\\.)(\\d+)");
    public final boolean n;
    public int o;
    public int p;
    public int q;
    public int r;

    public a(List<byte[]> list) {
        super("SsaDecoder");
        if (list == null || list.isEmpty()) {
            this.n = false;
            return;
        }
        this.n = true;
        String a2 = i0.a(list.get(0));
        e.a(a2.startsWith("Format: "));
        a(a2);
        a(new v(list.get(1)));
    }

    public static long b(String str) {
        Matcher matcher = s.matcher(str);
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        return (Long.parseLong(matcher.group(1)) * 60 * 60 * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    @Override // e.j.a.a.s0.c
    public b a(byte[] bArr, int i2, boolean z) {
        ArrayList arrayList = new ArrayList();
        p pVar = new p();
        v vVar = new v(bArr, i2);
        if (!this.n) {
            a(vVar);
        }
        a(vVar, arrayList, pVar);
        b[] bVarArr = new b[arrayList.size()];
        arrayList.toArray(bVarArr);
        return new b(bVarArr, pVar.b());
    }

    public final void a(v vVar) {
        String k;
        do {
            k = vVar.k();
            if (k == null) {
                return;
            }
        } while (!k.startsWith("[Events]"));
    }

    public final void a(v vVar, List<b> list, p pVar) {
        while (true) {
            String k = vVar.k();
            if (k == null) {
                return;
            }
            if (!this.n && k.startsWith("Format: ")) {
                a(k);
            } else if (k.startsWith("Dialogue: ")) {
                a(k, list, pVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 8
            java.lang.String r9 = r9.substring(r0)
            java.lang.String r0 = ","
            java.lang.String[] r9 = android.text.TextUtils.split(r9, r0)
            int r0 = r9.length
            r8.o = r0
            r0 = -1
            r8.p = r0
            r8.q = r0
            r8.r = r0
            r1 = 0
            r2 = 0
        L_0x0018:
            int r3 = r8.o
            if (r2 >= r3) goto L_0x006d
            r3 = r9[r2]
            java.lang.String r3 = r3.trim()
            java.lang.String r3 = e.j.a.a.w0.i0.j(r3)
            int r4 = r3.hashCode()
            r5 = 100571(0x188db, float:1.4093E-40)
            r6 = 2
            r7 = 1
            if (r4 == r5) goto L_0x0050
            r5 = 3556653(0x36452d, float:4.983932E-39)
            if (r4 == r5) goto L_0x0046
            r5 = 109757538(0x68ac462, float:5.219839E-35)
            if (r4 == r5) goto L_0x003c
            goto L_0x005a
        L_0x003c:
            java.lang.String r4 = "start"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x005a
            r3 = 0
            goto L_0x005b
        L_0x0046:
            java.lang.String r4 = "text"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x005a
            r3 = 2
            goto L_0x005b
        L_0x0050:
            java.lang.String r4 = "end"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x005a
            r3 = 1
            goto L_0x005b
        L_0x005a:
            r3 = -1
        L_0x005b:
            if (r3 == 0) goto L_0x0068
            if (r3 == r7) goto L_0x0065
            if (r3 == r6) goto L_0x0062
            goto L_0x006a
        L_0x0062:
            r8.r = r2
            goto L_0x006a
        L_0x0065:
            r8.q = r2
            goto L_0x006a
        L_0x0068:
            r8.p = r2
        L_0x006a:
            int r2 = r2 + 1
            goto L_0x0018
        L_0x006d:
            int r9 = r8.p
            if (r9 == r0) goto L_0x0079
            int r9 = r8.q
            if (r9 == r0) goto L_0x0079
            int r9 = r8.r
            if (r9 != r0) goto L_0x007b
        L_0x0079:
            r8.o = r1
        L_0x007b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.s0.o.a.a(java.lang.String):void");
    }

    public final void a(String str, List<b> list, p pVar) {
        long j;
        if (this.o == 0) {
            o.d("SsaDecoder", "Skipping dialogue line before complete format: " + str);
            return;
        }
        String[] split = str.substring(10).split(",", this.o);
        if (split.length != this.o) {
            o.d("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long b2 = b(split[this.p]);
        if (b2 == -9223372036854775807L) {
            o.d("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        String str2 = split[this.q];
        if (!str2.trim().isEmpty()) {
            j = b(str2);
            if (j == -9223372036854775807L) {
                o.d("SsaDecoder", "Skipping invalid timing: " + str);
                return;
            }
        } else {
            j = -9223372036854775807L;
        }
        list.add(new b(split[this.r].replaceAll("\\{.*?\\}", "").replaceAll("\\\\N", IOUtils.LINE_SEPARATOR_UNIX).replaceAll("\\\\n", IOUtils.LINE_SEPARATOR_UNIX)));
        pVar.a(b2);
        if (j != -9223372036854775807L) {
            list.add(null);
            pVar.a(j);
        }
    }
}
