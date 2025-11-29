package com.google.android.exoplayer2.text.p177d;

import android.util.Log;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.d.a */
/* loaded from: classes.dex */
public final class SsaDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private static final String f17311a = "SsaDecoder";

    /* renamed from: b */
    private static final Pattern f17312b = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)(?::|\\.)(\\d+)");

    /* renamed from: c */
    private static final String f17313c = "Format: ";

    /* renamed from: d */
    private static final String f17314d = "Dialogue: ";

    /* renamed from: e */
    private final boolean f17315e;

    /* renamed from: f */
    private int f17316f;

    /* renamed from: g */
    private int f17317g;

    /* renamed from: h */
    private int f17318h;

    /* renamed from: i */
    private int f17319i;

    public SsaDecoder() {
        this(null);
    }

    public SsaDecoder(List<byte[]> list) {
        super(f17311a);
        if (list == null || list.isEmpty()) {
            this.f17315e = false;
            return;
        }
        this.f17315e = true;
        String a = C2493ab.m20359a(list.get(0));
        Assertions.m20402a(a.startsWith(f17313c));
        m21189b(a);
        m21193a(new ParsableByteArray(list.get(1)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public SsaSubtitle mo21028a(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        LongArray lVar = new LongArray();
        ParsableByteArray qVar = new ParsableByteArray(bArr, i);
        if (!this.f17315e) {
            m21193a(qVar);
        }
        m21192a(qVar, arrayList, lVar);
        Cue[] cueArr = new Cue[arrayList.size()];
        arrayList.toArray(cueArr);
        return new SsaSubtitle(cueArr, lVar.m20250b());
    }

    /* renamed from: a */
    private void m21193a(ParsableByteArray qVar) {
        String E;
        do {
            E = qVar.m20202E();
            if (E == null) {
                return;
            }
        } while (!E.startsWith("[Events]"));
    }

    /* renamed from: a */
    private void m21192a(ParsableByteArray qVar, List<Cue> list, LongArray lVar) {
        while (true) {
            String E = qVar.m20202E();
            if (E == null) {
                return;
            }
            if (!this.f17315e && E.startsWith(f17313c)) {
                m21189b(E);
            } else if (E.startsWith(f17314d)) {
                m21190a(E, list, lVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m21189b(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 8
            java.lang.String r7 = r7.substring(r0)
            java.lang.String r0 = ","
            java.lang.String[] r7 = android.text.TextUtils.split(r7, r0)
            int r0 = r7.length
            r6.f17316f = r0
            r0 = -1
            r6.f17317g = r0
            r6.f17318h = r0
            r6.f17319i = r0
            r1 = 0
            r2 = 0
        L_0x0018:
            int r3 = r6.f17316f
            if (r2 >= r3) goto L_0x0068
            r3 = r7[r2]
            java.lang.String r3 = r3.trim()
            java.lang.String r3 = com.google.android.exoplayer2.util.C2493ab.m20329d(r3)
            int r4 = r3.hashCode()
            r5 = 100571(0x188db, float:1.4093E-40)
            if (r4 == r5) goto L_0x004e
            r5 = 3556653(0x36452d, float:4.983932E-39)
            if (r4 == r5) goto L_0x0044
            r5 = 109757538(0x68ac462, float:5.219839E-35)
            if (r4 == r5) goto L_0x003a
            goto L_0x0058
        L_0x003a:
            java.lang.String r4 = "start"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0058
            r3 = 0
            goto L_0x0059
        L_0x0044:
            java.lang.String r4 = "text"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0058
            r3 = 2
            goto L_0x0059
        L_0x004e:
            java.lang.String r4 = "end"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0058
            r3 = 1
            goto L_0x0059
        L_0x0058:
            r3 = -1
        L_0x0059:
            switch(r3) {
                case 0: goto L_0x0063;
                case 1: goto L_0x0060;
                case 2: goto L_0x005d;
                default: goto L_0x005c;
            }
        L_0x005c:
            goto L_0x0065
        L_0x005d:
            r6.f17319i = r2
            goto L_0x0065
        L_0x0060:
            r6.f17318h = r2
            goto L_0x0065
        L_0x0063:
            r6.f17317g = r2
        L_0x0065:
            int r2 = r2 + 1
            goto L_0x0018
        L_0x0068:
            int r7 = r6.f17317g
            if (r7 == r0) goto L_0x0074
            int r7 = r6.f17318h
            if (r7 == r0) goto L_0x0074
            int r7 = r6.f17319i
            if (r7 != r0) goto L_0x0076
        L_0x0074:
            r6.f17316f = r1
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.p177d.SsaDecoder.m21189b(java.lang.String):void");
    }

    /* renamed from: a */
    private void m21190a(String str, List<Cue> list, LongArray lVar) {
        long j;
        if (this.f17316f == 0) {
            Log.w(f17311a, "Skipping dialogue line before complete format: " + str);
            return;
        }
        String[] split = str.substring(10).split(",", this.f17316f);
        if (split.length != this.f17316f) {
            Log.w(f17311a, "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long a = m21191a(split[this.f17317g]);
        if (a == C2061C.f13111b) {
            Log.w(f17311a, "Skipping invalid timing: " + str);
            return;
        }
        String str2 = split[this.f17318h];
        if (!str2.trim().isEmpty()) {
            j = m21191a(str2);
            if (j == C2061C.f13111b) {
                Log.w(f17311a, "Skipping invalid timing: " + str);
                return;
            }
        } else {
            j = -9223372036854775807L;
        }
        list.add(new Cue(split[this.f17319i].replaceAll("\\{.*?\\}", "").replaceAll("\\\\N", "\n").replaceAll("\\\\n", "\n")));
        lVar.m20251a(a);
        if (j != C2061C.f13111b) {
            list.add(null);
            lVar.m20251a(j);
        }
    }

    /* renamed from: a */
    public static long m21191a(String str) {
        Matcher matcher = f17312b.matcher(str);
        return !matcher.matches() ? C2061C.f13111b : (Long.parseLong(matcher.group(1)) * 60 * 60 * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * WorkRequest.f8541e);
    }
}
