package com.google.common.base;

import java.util.Locale;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class Platform {

    /* renamed from: a */
    public static final Logger f24452a = Logger.getLogger(Platform.class.getName());

    /* renamed from: b */
    public static final PatternCompiler f24453b = m19043a();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class JdkPatternCompiler implements PatternCompiler {
        public JdkPatternCompiler() {
        }

        @Override // com.google.common.base.PatternCompiler
        public CommonPattern compile(String str) {
            return new JdkPattern(Pattern.compile(str));
        }
    }

    /* renamed from: a */
    public static String m19042a(double d) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d));
    }

    /* renamed from: b */
    public static long m19040b() {
        return System.nanoTime();
    }

    /* renamed from: b */
    public static String m19039b(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static CommonPattern m19041a(String str) {
        Preconditions.m19035a(str);
        return f24453b.compile(str);
    }

    /* renamed from: a */
    public static PatternCompiler m19043a() {
        return new JdkPatternCompiler();
    }
}
