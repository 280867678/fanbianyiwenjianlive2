package com.google.android.exoplayer2.text.p216h;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.h.h */
/* loaded from: classes4.dex */
public final class C6664h {

    /* renamed from: a */
    private static final Pattern f21708a = Pattern.compile("^NOTE(( |\t).*)?$");

    /* renamed from: b */
    private static final Pattern f21709b = Pattern.compile("^\ufeff?WEBVTT(( |\t).*)?$");

    private C6664h() {
    }

    /* renamed from: a */
    public static void m48460a(C6836r rVar) throws SubtitleDecoderException {
        String E = rVar.m47608E();
        if (E == null || !f21709b.matcher(E).matches()) {
            throw new SubtitleDecoderException("Expected WEBVTT. Got " + E);
        }
    }

    /* renamed from: a */
    public static long m48459a(String str) throws NumberFormatException {
        String[] b = C6812ad.m47749b(str, "\\.");
        long j = 0;
        for (String str2 : C6812ad.m47775a(b[0], C16737c.f52579I)) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (b.length == 2) {
            j2 += Long.parseLong(b[1]);
        }
        return j2 * 1000;
    }

    /* renamed from: b */
    public static float m48457b(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: b */
    public static Matcher m48458b(C6836r rVar) {
        String E;
        while (true) {
            String E2 = rVar.m47608E();
            if (E2 == null) {
                return null;
            }
            if (f21708a.matcher(E2).matches()) {
                do {
                    E = rVar.m47608E();
                    if (E != null) {
                    }
                } while (!E.isEmpty());
            } else {
                Matcher matcher = C6660f.f21667a.matcher(E2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }
}
