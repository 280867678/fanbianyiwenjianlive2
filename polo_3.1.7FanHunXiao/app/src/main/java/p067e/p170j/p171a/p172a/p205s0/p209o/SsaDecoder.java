package p067e.p170j.p171a.p172a.p205s0.p209o;

import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.LongArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.o.a */
/* loaded from: classes.dex */
public final class SsaDecoder extends SimpleSubtitleDecoder {

    /* renamed from: s */
    public static final Pattern f15917s = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)(?::|\\.)(\\d+)");

    /* renamed from: n */
    public final boolean f15918n;

    /* renamed from: o */
    public int f15919o;

    /* renamed from: p */
    public int f15920p;

    /* renamed from: q */
    public int f15921q;

    /* renamed from: r */
    public int f15922r;

    public SsaDecoder(List<byte[]> list) {
        super("SsaDecoder");
        if (list == null || list.isEmpty()) {
            this.f15918n = false;
            return;
        }
        this.f15918n = true;
        String a = C4643i0.m6252a(list.get(0));
        Assertions.m6343a(a.startsWith("Format: "));
        m6836a(a);
        m6838a(new ParsableByteArray(list.get(1)));
    }

    /* renamed from: b */
    public static long m6834b(String str) {
        Matcher matcher = f15917s.matcher(str);
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        return (Long.parseLong(matcher.group(1)) * 60 * 60 * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.SimpleSubtitleDecoder
    /* renamed from: a */
    public SsaSubtitle mo6694a(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        LongArray pVar = new LongArray();
        ParsableByteArray vVar = new ParsableByteArray(bArr, i);
        if (!this.f15918n) {
            m6838a(vVar);
        }
        m6837a(vVar, arrayList, pVar);
        Cue[] bVarArr = new Cue[arrayList.size()];
        arrayList.toArray(bVarArr);
        return new SsaSubtitle(bVarArr, pVar.m6178b());
    }

    /* renamed from: a */
    public final void m6838a(ParsableByteArray vVar) {
        String k;
        do {
            k = vVar.m6108k();
            if (k == null) {
                return;
            }
        } while (!k.startsWith("[Events]"));
    }

    /* renamed from: a */
    public final void m6837a(ParsableByteArray vVar, List<Cue> list, LongArray pVar) {
        while (true) {
            String k = vVar.m6108k();
            if (k == null) {
                return;
            }
            if (!this.f15918n && k.startsWith("Format: ")) {
                m6836a(k);
            } else if (k.startsWith("Dialogue: ")) {
                m6835a(k, list, pVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6836a(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 8
            java.lang.String r9 = r9.substring(r0)
            java.lang.String r0 = ","
            java.lang.String[] r9 = android.text.TextUtils.split(r9, r0)
            int r0 = r9.length
            r8.f15919o = r0
            r0 = -1
            r8.f15920p = r0
            r8.f15921q = r0
            r8.f15922r = r0
            r1 = 0
            r2 = 0
        L_0x0018:
            int r3 = r8.f15919o
            if (r2 >= r3) goto L_0x006d
            r3 = r9[r2]
            java.lang.String r3 = r3.trim()
            java.lang.String r3 = p067e.p170j.p171a.p172a.p219w0.C4643i0.m6219j(r3)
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
            r8.f15922r = r2
            goto L_0x006a
        L_0x0065:
            r8.f15921q = r2
            goto L_0x006a
        L_0x0068:
            r8.f15920p = r2
        L_0x006a:
            int r2 = r2 + 1
            goto L_0x0018
        L_0x006d:
            int r9 = r8.f15920p
            if (r9 == r0) goto L_0x0079
            int r9 = r8.f15921q
            if (r9 == r0) goto L_0x0079
            int r9 = r8.f15922r
            if (r9 != r0) goto L_0x007b
        L_0x0079:
            r8.f15919o = r1
        L_0x007b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p205s0.p209o.SsaDecoder.m6836a(java.lang.String):void");
    }

    /* renamed from: a */
    public final void m6835a(String str, List<Cue> list, LongArray pVar) {
        long j;
        if (this.f15919o == 0) {
            C4646o.m6182d("SsaDecoder", "Skipping dialogue line before complete format: " + str);
            return;
        }
        String[] split = str.substring(10).split(",", this.f15919o);
        if (split.length != this.f15919o) {
            C4646o.m6182d("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long b = m6834b(split[this.f15920p]);
        if (b == -9223372036854775807L) {
            C4646o.m6182d("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        String str2 = split[this.f15921q];
        if (!str2.trim().isEmpty()) {
            j = m6834b(str2);
            if (j == -9223372036854775807L) {
                C4646o.m6182d("SsaDecoder", "Skipping invalid timing: " + str);
                return;
            }
        } else {
            j = -9223372036854775807L;
        }
        list.add(new Cue(split[this.f15922r].replaceAll("\\{.*?\\}", "").replaceAll("\\\\N", IOUtils.LINE_SEPARATOR_UNIX).replaceAll("\\\\n", IOUtils.LINE_SEPARATOR_UNIX)));
        pVar.m6179a(b);
        if (j != -9223372036854775807L) {
            list.add(null);
            pVar.m6179a(j);
        }
    }
}
