package com.google.android.exoplayer2.text.p212d;

import android.util.Log;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.text.AbstractC6625c;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6826l;
import com.google.android.exoplayer2.util.C6836r;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.d.a */
/* loaded from: classes4.dex */
public final class C6630a extends AbstractC6625c {

    /* renamed from: a */
    private static final String f21454a = "SsaDecoder";

    /* renamed from: b */
    private static final Pattern f21455b = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)(?::|\\.)(\\d+)");

    /* renamed from: c */
    private static final String f21456c = "Format: ";

    /* renamed from: d */
    private static final String f21457d = "Dialogue: ";

    /* renamed from: e */
    private final boolean f21458e;

    /* renamed from: f */
    private int f21459f;

    /* renamed from: g */
    private int f21460g;

    /* renamed from: h */
    private int f21461h;

    /* renamed from: i */
    private int f21462i;

    public C6630a() {
        this(null);
    }

    public C6630a(List<byte[]> list) {
        super(f21454a);
        if (list == null || list.isEmpty()) {
            this.f21458e = false;
            return;
        }
        this.f21458e = true;
        String a = C6812ad.m47767a(list.get(0));
        C6808a.m47824a(a.startsWith(f21456c));
        m48613b(a);
        m48617a(new C6836r(list.get(1)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6631b mo48463a(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        C6826l lVar = new C6826l();
        C6836r rVar = new C6836r(bArr, i);
        if (!this.f21458e) {
            m48617a(rVar);
        }
        m48616a(rVar, arrayList, lVar);
        C6610b[] bVarArr = new C6610b[arrayList.size()];
        arrayList.toArray(bVarArr);
        return new C6631b(bVarArr, lVar.m47658b());
    }

    /* renamed from: a */
    private void m48617a(C6836r rVar) {
        String E;
        do {
            E = rVar.m47608E();
            if (E == null) {
                return;
            }
        } while (!E.startsWith("[Events]"));
    }

    /* renamed from: a */
    private void m48616a(C6836r rVar, List<C6610b> list, C6826l lVar) {
        while (true) {
            String E = rVar.m47608E();
            if (E == null) {
                return;
            }
            if (!this.f21458e && E.startsWith(f21456c)) {
                m48613b(E);
            } else if (E.startsWith(f21457d)) {
                m48614a(E, list, lVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m48613b(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 8
            java.lang.String r9 = r9.substring(r0)
            java.lang.String r0 = ","
            java.lang.String[] r9 = android.text.TextUtils.split(r9, r0)
            int r0 = r9.length
            r8.f21459f = r0
            r0 = -1
            r8.f21460g = r0
            r8.f21461h = r0
            r8.f21462i = r0
            r1 = 0
            r2 = 0
        L18:
            int r3 = r8.f21459f
            if (r2 >= r3) goto L6d
            r3 = r9[r2]
            java.lang.String r3 = r3.trim()
            java.lang.String r3 = com.google.android.exoplayer2.util.C6812ad.m47737d(r3)
            int r4 = r3.hashCode()
            r5 = 100571(0x188db, float:1.4093E-40)
            r6 = 2
            r7 = 1
            if (r4 == r5) goto L50
            r5 = 3556653(0x36452d, float:4.983932E-39)
            if (r4 == r5) goto L46
            r5 = 109757538(0x68ac462, float:5.219839E-35)
            if (r4 == r5) goto L3c
            goto L5a
        L3c:
            java.lang.String r4 = "start"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L5a
            r3 = 0
            goto L5b
        L46:
            java.lang.String r4 = "text"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L5a
            r3 = 2
            goto L5b
        L50:
            java.lang.String r4 = "end"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L5a
            r3 = 1
            goto L5b
        L5a:
            r3 = -1
        L5b:
            if (r3 == 0) goto L68
            if (r3 == r7) goto L65
            if (r3 == r6) goto L62
            goto L6a
        L62:
            r8.f21462i = r2
            goto L6a
        L65:
            r8.f21461h = r2
            goto L6a
        L68:
            r8.f21460g = r2
        L6a:
            int r2 = r2 + 1
            goto L18
        L6d:
            int r9 = r8.f21460g
            if (r9 == r0) goto L79
            int r9 = r8.f21461h
            if (r9 == r0) goto L79
            int r9 = r8.f21462i
            if (r9 != r0) goto L7b
        L79:
            r8.f21459f = r1
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.p212d.C6630a.m48613b(java.lang.String):void");
    }

    /* renamed from: a */
    private void m48614a(String str, List<C6610b> list, C6826l lVar) {
        long j;
        if (this.f21459f == 0) {
            Log.w(f21454a, "Skipping dialogue line before complete format: " + str);
            return;
        }
        String[] split = str.substring(10).split(C16737c.f52602r, this.f21459f);
        if (split.length != this.f21459f) {
            Log.w(f21454a, "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long a = m48615a(split[this.f21460g]);
        if (a == C6011c.f17743b) {
            Log.w(f21454a, "Skipping invalid timing: " + str);
            return;
        }
        String str2 = split[this.f21461h];
        if (!str2.trim().isEmpty()) {
            j = m48615a(str2);
            if (j == C6011c.f17743b) {
                Log.w(f21454a, "Skipping invalid timing: " + str);
                return;
            }
        } else {
            j = -9223372036854775807L;
        }
        list.add(new C6610b(split[this.f21462i].replaceAll("\\{.*?\\}", "").replaceAll("\\\\N", "\n").replaceAll("\\\\n", "\n")));
        lVar.m47659a(a);
        if (j != C6011c.f17743b) {
            list.add(null);
            lVar.m47659a(j);
        }
    }

    /* renamed from: a */
    public static long m48615a(String str) {
        Matcher matcher = f21455b.matcher(str);
        return !matcher.matches() ? C6011c.f17743b : (Long.parseLong(matcher.group(1)) * 60 * 60 * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }
}
