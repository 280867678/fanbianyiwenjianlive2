package p448h.p449i0.p452e;

import com.p381uc.crashsdk.export.CrashStatKey;
import java.util.Arrays;
import java.util.logging.Logger;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7243t;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: h.i0.e.b */
/* loaded from: classes2.dex */
public final class C7336b {
    /* renamed from: b */
    public static final String m31118b(long j) {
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
                C7243t c7243t = C7243t.f26356a;
                String format = String.format("%6s", Arrays.copyOf(new Object[]{sb2}, 1));
                C7234l.m30616d(format, "java.lang.String.format(format, *args)");
                return format;
            }
            sb = new StringBuilder();
            j3 = j - 500000;
            sb.append(j3 / ((long) CrashStatKey.STATS_REPORT_FINISHED));
            sb.append(" ms");
            String sb22 = sb.toString();
            C7243t c7243t2 = C7243t.f26356a;
            String format2 = String.format("%6s", Arrays.copyOf(new Object[]{sb22}, 1));
            C7234l.m30616d(format2, "java.lang.String.format(format, *args)");
            return format2;
        }
        sb = new StringBuilder();
        j2 = j - 500000000;
        sb.append(j2 / 1000000000);
        sb.append(" s ");
        String sb222 = sb.toString();
        C7243t c7243t22 = C7243t.f26356a;
        String format22 = String.format("%6s", Arrays.copyOf(new Object[]{sb222}, 1));
        C7234l.m30616d(format22, "java.lang.String.format(format, *args)");
        return format22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m31119c(AbstractC7335a abstractC7335a, C7338d c7338d, String str) {
        Logger mo25415a = C7339e.f26815c.mo25415a();
        StringBuilder sb = new StringBuilder();
        sb.append(c7338d.mo25397f());
        sb.append(' ');
        C7243t c7243t = C7243t.f26356a;
        String format = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        C7234l.m30616d(format, "java.lang.String.format(format, *args)");
        sb.append(format);
        sb.append(": ");
        sb.append(abstractC7335a.mo25386b());
        mo25415a.fine(sb.toString());
    }
}
