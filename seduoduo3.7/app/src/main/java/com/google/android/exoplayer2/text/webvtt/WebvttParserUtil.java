package com.google.android.exoplayer2.text.webvtt;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class WebvttParserUtil {

    /* renamed from: a */
    public static final Pattern f18414a = Pattern.compile("^NOTE([ \t].*)?$");

    /* renamed from: a */
    public static float m26620a(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: b */
    public static boolean m26619b(ParsableByteArray parsableByteArray) {
        String l = parsableByteArray.m25492l();
        return l != null && l.startsWith("WEBVTT");
    }

    /* renamed from: c */
    public static void m26617c(ParsableByteArray parsableByteArray) throws ParserException {
        int d = parsableByteArray.m25504d();
        if (!m26619b(parsableByteArray)) {
            parsableByteArray.m25499f(d);
            String valueOf = String.valueOf(parsableByteArray.m25492l());
            throw new ParserException(valueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(valueOf) : new String("Expected WEBVTT. Got "));
        }
    }

    /* renamed from: b */
    public static long m26618b(String str) throws NumberFormatException {
        String[] b = Util.m25294b(str, "\\.");
        long j = 0;
        for (String str2 : Util.m25330a(b[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (b.length == 2) {
            j2 += Long.parseLong(b[1]);
        }
        return j2 * 1000;
    }

    @Nullable
    /* renamed from: a */
    public static Matcher m26621a(ParsableByteArray parsableByteArray) {
        String l;
        while (true) {
            String l2 = parsableByteArray.m25492l();
            if (l2 == null) {
                return null;
            }
            if (f18414a.matcher(l2).matches()) {
                do {
                    l = parsableByteArray.m25492l();
                    if (l != null) {
                    }
                } while (!l.isEmpty());
            } else {
                Matcher matcher = WebvttCueParser.f18388a.matcher(l2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }
}
