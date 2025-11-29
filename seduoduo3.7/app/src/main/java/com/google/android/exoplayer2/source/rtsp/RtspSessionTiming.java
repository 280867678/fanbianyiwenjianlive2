package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class RtspSessionTiming {

    /* renamed from: a */
    public static final RtspSessionTiming f17826a = new RtspSessionTiming(0, -9223372036854775807L);

    /* renamed from: b */
    public static final Pattern f17827b = Pattern.compile("npt=([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* renamed from: c */
    public final long f17828c;

    /* renamed from: d */
    public final long f17829d;

    public RtspSessionTiming(long j, long j2) {
        this.f17828c = j;
        this.f17829d = j2;
    }

    /* renamed from: a */
    public static RtspSessionTiming m27106a(String str) throws ParserException {
        String str2;
        long parseFloat;
        Matcher matcher = f17827b.matcher(str);
        Assertions.m25714a(matcher.matches());
        boolean z = true;
        String group = matcher.group(1);
        Assertions.m25717a(group);
        long parseFloat2 = group.equals("now") ? 0L : Float.parseFloat(str2) * 1000.0f;
        String group2 = matcher.group(2);
        if (group2 != null) {
            try {
                parseFloat = Float.parseFloat(group2) * 1000.0f;
                if (parseFloat <= parseFloat2) {
                    z = false;
                }
                Assertions.m25714a(z);
            } catch (NumberFormatException e) {
                throw new ParserException(e);
            }
        } else {
            parseFloat = -9223372036854775807L;
        }
        return new RtspSessionTiming(parseFloat2, parseFloat);
    }

    /* renamed from: b */
    public boolean m27105b() {
        return this.f17829d == -9223372036854775807L;
    }

    /* renamed from: a */
    public static String m27107a(long j) {
        return Util.m25329a("npt=%.3f-", Double.valueOf(j / 1000.0d));
    }

    /* renamed from: a */
    public long m27108a() {
        return this.f17829d - this.f17828c;
    }
}
