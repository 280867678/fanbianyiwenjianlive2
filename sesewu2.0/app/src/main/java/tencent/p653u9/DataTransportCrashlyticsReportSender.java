package tencent.p653u9;

import tencent.p214g4.Transformer;
import tencent.p214g4.Transport;
import tencent.p529q9.CrashlyticsReport;
import tencent.p560r9.CrashlyticsReportJsonTransform;

/* renamed from: tencent.u9.c */
/* loaded from: classes.dex */
public class DataTransportCrashlyticsReportSender {

    /* renamed from: b */
    public static final CrashlyticsReportJsonTransform f21269b = new CrashlyticsReportJsonTransform();

    /* renamed from: c */
    public static final String f21270c = m3076a("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* renamed from: d */
    public static final String f21271d = m3076a("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* renamed from: e */
    public static final Transformer<CrashlyticsReport, byte[]> f21272e = C5584a.f21266a;

    /* renamed from: a */
    public final Transport<CrashlyticsReport> f21273a;

    public DataTransportCrashlyticsReportSender(Transport<CrashlyticsReport> dVar, Transformer<CrashlyticsReport, byte[]> cVar) {
        this.f21273a = dVar;
    }

    /* renamed from: a */
    public static String m3076a(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }
}
