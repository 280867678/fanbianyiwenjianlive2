package p446h.p447i0.p450e;

import com.p380uc.crashsdk.export.CrashStatKey;
import java.util.Arrays;
import java.util.logging.Logger;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7270t;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: h.i0.e.b */
/* loaded from: classes2.dex */
public final class C7363b {
    /* renamed from: b */
    public static final String m1403b(long j) {
        StringBuilder sb;
        long j2;
        long j3;
        long j4;
        if (j > -999500000) {
            if (j > -999500) {
                if (j <= 0) {
                    sb = new StringBuilder();
                    j4 = j - 500;
                } else if (j < 999500) {
                    sb = new StringBuilder();
                    j4 = j + 500;
                } else if (j < 999500000) {
                    sb = new StringBuilder();
                    j3 = j + 500000;
                } else {
                    sb = new StringBuilder();
                    j2 = j + 500000000;
                }
                sb.append(j4 / ((long) IjkMediaCodecInfo.RANK_MAX));
                sb.append(" µs");
                String sb2 = sb.toString();
                C7270t c7270t = C7270t.f29205a;
                String format = String.format("%6s", Arrays.copyOf(new Object[]{sb2}, 1));
                C7261l.m1864d(format, "java.lang.String.format(format, *args)");
                return format;
            }
            sb = new StringBuilder();
            j3 = j - 500000;
            sb.append(j3 / ((long) CrashStatKey.STATS_REPORT_FINISHED));
            sb.append(" ms");
            String sb22 = sb.toString();
            C7270t c7270t2 = C7270t.f29205a;
            String format2 = String.format("%6s", Arrays.copyOf(new Object[]{sb22}, 1));
            C7261l.m1864d(format2, "java.lang.String.format(format, *args)");
            return format2;
        }
        sb = new StringBuilder();
        j2 = j - 500000000;
        sb.append(j2 / 1000000000);
        sb.append(" s ");
        String sb222 = sb.toString();
        C7270t c7270t22 = C7270t.f29205a;
        String format22 = String.format("%6s", Arrays.copyOf(new Object[]{sb222}, 1));
        C7261l.m1864d(format22, "java.lang.String.format(format, *args)");
        return format22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m1402c(AbstractC7362a abstractC7362a, C7365d c7365d, String str) {
        Logger m1377a = C7366e.f29664c.m1377a();
        StringBuilder sb = new StringBuilder();
        sb.append(c7365d.m1396f());
        sb.append(' ');
        C7270t c7270t = C7270t.f29205a;
        String format = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        C7261l.m1864d(format, "java.lang.String.format(format, *args)");
        sb.append(format);
        sb.append(": ");
        sb.append(abstractC7362a.m1409b());
        m1377a.fine(sb.toString());
    }
}
