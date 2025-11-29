package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: WebvttParserUtil.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f5437a = Pattern.compile("^NOTE(( |\t).*)?$");

    /* renamed from: b  reason: collision with root package name */
    private static final Pattern f5438b = Pattern.compile("^\ufeff?WEBVTT(( |\t).*)?$");

    private g() {
    }

    public static float a(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static void b(q qVar) throws SubtitleDecoderException {
        String k = qVar.k();
        if (k == null || !f5438b.matcher(k).matches()) {
            throw new SubtitleDecoderException("Expected WEBVTT. Got " + k);
        }
    }

    public static Matcher a(q qVar) {
        String k;
        while (true) {
            String k2 = qVar.k();
            if (k2 == null) {
                return null;
            }
            if (f5437a.matcher(k2).matches()) {
                do {
                    k = qVar.k();
                    if (k != null) {
                    }
                } while (!k.isEmpty());
            } else {
                Matcher matcher = e.f5429b.matcher(k2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static long b(String str) throws NumberFormatException {
        String[] b2 = b0.b(str, "\\.");
        long j = 0;
        for (String str2 : b0.a(b2[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (b2.length == 2) {
            j2 += Long.parseLong(b2[1]);
        }
        return j2 * 1000;
    }
}
