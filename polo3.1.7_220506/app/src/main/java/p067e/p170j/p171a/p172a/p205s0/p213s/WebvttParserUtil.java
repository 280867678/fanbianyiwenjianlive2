package p067e.p170j.p171a.p172a.p205s0.p213s;

import com.google.android.exoplayer2.ParserException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.s.h */
/* loaded from: classes.dex */
public final class WebvttParserUtil {

    /* renamed from: a */
    public static final Pattern f16049a = Pattern.compile("^NOTE(( |\t).*)?$");

    /* renamed from: a */
    public static float m6691a(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: b */
    public static boolean m6690b(ParsableByteArray vVar) {
        String k = vVar.m6108k();
        return k != null && k.startsWith("WEBVTT");
    }

    /* renamed from: c */
    public static void m6688c(ParsableByteArray vVar) throws ParserException {
        int c = vVar.m6120c();
        if (!m6690b(vVar)) {
            vVar.m6115e(c);
            throw new ParserException("Expected WEBVTT. Got " + vVar.m6108k());
        }
    }

    /* renamed from: b */
    public static long m6689b(String str) throws NumberFormatException {
        String[] b = C4643i0.m6237b(str, "\\.");
        long j = 0;
        for (String str2 : C4643i0.m6260a(b[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (b.length == 2) {
            j2 += Long.parseLong(b[1]);
        }
        return j2 * 1000;
    }

    /* renamed from: a */
    public static Matcher m6692a(ParsableByteArray vVar) {
        String k;
        while (true) {
            String k2 = vVar.m6108k();
            if (k2 == null) {
                return null;
            }
            if (f16049a.matcher(k2).matches()) {
                do {
                    k = vVar.m6108k();
                    if (k != null) {
                    }
                } while (!k.isEmpty());
            } else {
                Matcher matcher = WebvttCueParser.f16034b.matcher(k2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }
}
