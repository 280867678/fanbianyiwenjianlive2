package p451h.p452k0.p455e;

import com.p385uc.crashsdk.export.CrashStatKey;
import java.util.Arrays;
import java.util.logging.Logger;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7613u;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: h.k0.e.b */
/* loaded from: classes2.dex */
public final class C7710b {
    /* renamed from: b */
    public static final String m1505b(long j) {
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
                C7613u c7613u = C7613u.f29964a;
                String format = String.format("%6s", Arrays.copyOf(new Object[]{sb2}, 1));
                C7603l.m1981d(format, "java.lang.String.format(format, *args)");
                return format;
            }
            sb = new StringBuilder();
            j3 = j - 500000;
            sb.append(j3 / ((long) CrashStatKey.STATS_REPORT_FINISHED));
            sb.append(" ms");
            String sb22 = sb.toString();
            C7613u c7613u2 = C7613u.f29964a;
            String format2 = String.format("%6s", Arrays.copyOf(new Object[]{sb22}, 1));
            C7603l.m1981d(format2, "java.lang.String.format(format, *args)");
            return format2;
        }
        sb = new StringBuilder();
        j2 = j - 500000000;
        sb.append(j2 / 1000000000);
        sb.append(" s ");
        String sb222 = sb.toString();
        C7613u c7613u22 = C7613u.f29964a;
        String format22 = String.format("%6s", Arrays.copyOf(new Object[]{sb222}, 1));
        C7603l.m1981d(format22, "java.lang.String.format(format, *args)");
        return format22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m1504c(AbstractC7709a abstractC7709a, C7712d c7712d, String str) {
        Logger m1479a = C7713e.f30424c.m1479a();
        StringBuilder sb = new StringBuilder();
        sb.append(c7712d.m1498f());
        sb.append(' ');
        C7613u c7613u = C7613u.f29964a;
        String format = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        C7603l.m1981d(format, "java.lang.String.format(format, *args)");
        sb.append(format);
        sb.append(": ");
        sb.append(abstractC7709a.m1511b());
        m1479a.fine(sb.toString());
    }
}
