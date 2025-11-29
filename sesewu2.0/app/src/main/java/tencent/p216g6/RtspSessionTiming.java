package tencent.p216g6;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.g6.y */
/* loaded from: classes.dex */
public final class RtspSessionTiming {

    /* renamed from: c */
    public static final RtspSessionTiming f9857c = new RtspSessionTiming(0, -9223372036854775807L);

    /* renamed from: d */
    public static final Pattern f9858d = Pattern.compile("npt=([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* renamed from: a */
    public final long f9859a;

    /* renamed from: b */
    public final long f9860b;

    public RtspSessionTiming(long j, long j2) {
        this.f9859a = j;
        this.f9860b = j2;
    }

    /* renamed from: a */
    public static RtspSessionTiming m8438a(String str) {
        long parseFloat;
        Matcher matcher = f9858d.matcher(str);
        C5817h0.m2460f(matcher.matches());
        boolean z = true;
        String group = matcher.group(1);
        Objects.requireNonNull(group);
        long parseFloat2 = group.equals("now") ? 0L : Float.parseFloat(group) * 1000.0f;
        String group2 = matcher.group(2);
        if (group2 != null) {
            try {
                parseFloat = Float.parseFloat(group2) * 1000.0f;
                if (parseFloat <= parseFloat2) {
                    z = false;
                }
                C5817h0.m2460f(z);
            } catch (NumberFormatException e) {
                throw new ParserException(e);
            }
        } else {
            parseFloat = -9223372036854775807L;
        }
        return new RtspSessionTiming(parseFloat2, parseFloat);
    }
}
