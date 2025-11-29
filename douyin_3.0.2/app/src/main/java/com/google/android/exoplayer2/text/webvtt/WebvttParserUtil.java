package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.webvtt.g */
/* loaded from: classes.dex */
public final class WebvttParserUtil {

    /* renamed from: a */
    private static final Pattern f17584a = Pattern.compile("^NOTE(( |\t).*)?$");

    /* renamed from: b */
    private static final Pattern f17585b = Pattern.compile("^\ufeff?WEBVTT(( |\t).*)?$");

    private WebvttParserUtil() {
    }

    /* renamed from: a */
    public static void m21025a(ParsableByteArray qVar) throws SubtitleDecoderException {
        String E = qVar.m20202E();
        if (E == null || !f17585b.matcher(E).matches()) {
            throw new SubtitleDecoderException("Expected WEBVTT. Got " + E);
        }
    }

    /* renamed from: a */
    public static long m21024a(String str) throws NumberFormatException {
        String[] b = C2493ab.m20341b(str, "\\.");
        long j = 0;
        for (String str2 : C2493ab.m20367a(b[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (b.length == 2) {
            j2 += Long.parseLong(b[1]);
        }
        return j2 * 1000;
    }

    /* renamed from: b */
    public static float m21022b(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: b */
    public static Matcher m21023b(ParsableByteArray qVar) {
        String E;
        while (true) {
            String E2 = qVar.m20202E();
            if (E2 == null) {
                return null;
            }
            if (f17584a.matcher(E2).matches()) {
                do {
                    E = qVar.m20202E();
                    if (E != null) {
                    }
                } while (!E.isEmpty());
            } else {
                Matcher matcher = WebvttCueParser.f17543a.matcher(E2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }
}
