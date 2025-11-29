package tencent.p619t6;

import java.util.regex.Pattern;
import tencent.p679v4.ParserException;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.t6.j */
/* loaded from: classes.dex */
public final class WebvttParserUtil {

    /* renamed from: a */
    public static final Pattern f20516a = Pattern.compile("^NOTE([ \t].*)?$");

    /* renamed from: a */
    public static boolean m3396a(ParsableByteArray b0Var) {
        String g = b0Var.m724g();
        return g != null && g.startsWith("WEBVTT");
    }

    /* renamed from: b */
    public static float m3395b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: c */
    public static long m3394c(String str) {
        int i = C6958m0.f26345a;
        String[] split = str.split("\\.", 2);
        long j = 0;
        for (String str2 : C6958m0.m635R(split[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (split.length == 2) {
            j2 += Long.parseLong(split[1]);
        }
        return j2 * 1000;
    }

    /* renamed from: d */
    public static void m3393d(ParsableByteArray b0Var) {
        int i = b0Var.f26284b;
        if (!m3396a(b0Var)) {
            b0Var.m732E(i);
            String valueOf = String.valueOf(b0Var.m724g());
            throw new ParserException(valueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(valueOf) : new String("Expected WEBVTT. Got "));
        }
    }
}
