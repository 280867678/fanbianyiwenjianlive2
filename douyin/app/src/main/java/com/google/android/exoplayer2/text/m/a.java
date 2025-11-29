package com.google.android.exoplayer2.text.m;

import android.util.Log;
import androidx.work.s;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.l;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: SsaDecoder.java */
/* loaded from: classes.dex */
public final class a extends com.google.android.exoplayer2.text.a {
    private static final String t = "SsaDecoder";
    private static final Pattern u = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)(?::|\\.)(\\d+)");
    private static final String v = "Format: ";
    private static final String w = "Dialogue: ";
    private final boolean o;
    private int p;
    private int q;
    private int r;
    private int s;

    public a() {
        this(null);
    }

    public static long b(String str) {
        Matcher matcher = u.matcher(str);
        return !matcher.matches() ? C.f4435b : (Long.parseLong(matcher.group(1)) * 60 * 60 * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * s.f);
    }

    public a(List<byte[]> list) {
        super(t);
        if (list == null || list.isEmpty()) {
            this.o = false;
            return;
        }
        this.o = true;
        String a2 = b0.a(list.get(0));
        com.google.android.exoplayer2.util.a.a(a2.startsWith(v));
        a(a2);
        a(new q(list.get(1)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.text.a
    public b a(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        l lVar = new l();
        q qVar = new q(bArr, i);
        if (!this.o) {
            a(qVar);
        }
        a(qVar, arrayList, lVar);
        Cue[] cueArr = new Cue[arrayList.size()];
        arrayList.toArray(cueArr);
        return new b(cueArr, lVar.b());
    }

    private void a(q qVar) {
        String k;
        do {
            k = qVar.k();
            if (k == null) {
                return;
            }
        } while (!k.startsWith("[Events]"));
    }

    private void a(q qVar, List<Cue> list, l lVar) {
        while (true) {
            String k = qVar.k();
            if (k == null) {
                return;
            }
            if (!this.o && k.startsWith(v)) {
                a(k);
            } else if (k.startsWith(w)) {
                a(k, list, lVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 8
            java.lang.String r9 = r9.substring(r0)
            java.lang.String r0 = ","
            java.lang.String[] r9 = android.text.TextUtils.split(r9, r0)
            int r0 = r9.length
            r8.p = r0
            r0 = -1
            r8.q = r0
            r8.r = r0
            r8.s = r0
            r1 = 0
            r2 = 0
        L_0x0018:
            int r3 = r8.p
            if (r2 >= r3) goto L_0x006d
            r3 = r9[r2]
            java.lang.String r3 = r3.trim()
            java.lang.String r3 = com.google.android.exoplayer2.util.b0.k(r3)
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
            r8.s = r2
            goto L_0x006a
        L_0x0065:
            r8.r = r2
            goto L_0x006a
        L_0x0068:
            r8.q = r2
        L_0x006a:
            int r2 = r2 + 1
            goto L_0x0018
        L_0x006d:
            int r9 = r8.q
            if (r9 == r0) goto L_0x0079
            int r9 = r8.r
            if (r9 == r0) goto L_0x0079
            int r9 = r8.s
            if (r9 != r0) goto L_0x007b
        L_0x0079:
            r8.p = r1
        L_0x007b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.m.a.a(java.lang.String):void");
    }

    private void a(String str, List<Cue> list, l lVar) {
        long j;
        if (this.p == 0) {
            Log.w(t, "Skipping dialogue line before complete format: " + str);
            return;
        }
        String[] split = str.substring(10).split(",", this.p);
        if (split.length != this.p) {
            Log.w(t, "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long b2 = b(split[this.q]);
        if (b2 == C.f4435b) {
            Log.w(t, "Skipping invalid timing: " + str);
            return;
        }
        String str2 = split[this.r];
        if (!str2.trim().isEmpty()) {
            j = b(str2);
            if (j == C.f4435b) {
                Log.w(t, "Skipping invalid timing: " + str);
                return;
            }
        } else {
            j = -9223372036854775807L;
        }
        list.add(new Cue(split[this.s].replaceAll("\\{.*?\\}", "").replaceAll("\\\\N", "\n").replaceAll("\\\\n", "\n")));
        lVar.a(b2);
        if (j != C.f4435b) {
            list.add(null);
            lVar.a(j);
        }
    }
}
