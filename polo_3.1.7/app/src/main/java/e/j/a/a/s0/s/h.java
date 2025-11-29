package e.j.a.a.s0.s;

import com.google.android.exoplayer2.ParserException;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: WebvttParserUtil.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f10571a = Pattern.compile("^NOTE(( |\t).*)?$");

    public static float a(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static boolean b(v vVar) {
        String k = vVar.k();
        return k != null && k.startsWith("WEBVTT");
    }

    public static void c(v vVar) throws ParserException {
        int c2 = vVar.c();
        if (!b(vVar)) {
            vVar.e(c2);
            throw new ParserException("Expected WEBVTT. Got " + vVar.k());
        }
    }

    public static long b(String str) throws NumberFormatException {
        String[] b2 = i0.b(str, "\\.");
        long j = 0;
        for (String str2 : i0.a(b2[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (b2.length == 2) {
            j2 += Long.parseLong(b2[1]);
        }
        return j2 * 1000;
    }

    public static Matcher a(v vVar) {
        String k;
        while (true) {
            String k2 = vVar.k();
            if (k2 == null) {
                return null;
            }
            if (f10571a.matcher(k2).matches()) {
                do {
                    k = vVar.k();
                    if (k != null) {
                    }
                } while (!k.isEmpty());
            } else {
                Matcher matcher = f.f10561b.matcher(k2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }
}
