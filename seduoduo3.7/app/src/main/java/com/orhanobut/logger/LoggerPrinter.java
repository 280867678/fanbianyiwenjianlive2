package com.orhanobut.logger;

/* loaded from: classes2.dex */
public final class LoggerPrinter implements Printer {

    /* renamed from: a */
    public String f32582a;

    /* renamed from: b */
    public final ThreadLocal<String> f32583b = new ThreadLocal<>();

    /* renamed from: c */
    public final ThreadLocal<Integer> f32584c = new ThreadLocal<>();

    /* renamed from: d */
    public final Settings f32585d = new Settings();

    public LoggerPrinter() {
        m8585a("PRETTYLOGGER");
    }

    /* renamed from: a */
    public Settings m8585a(String str) {
        if (str == null) {
            throw new NullPointerException("tag may not be null");
        } else if (str.trim().length() != 0) {
            this.f32582a = str;
            return this.f32585d;
        } else {
            throw new IllegalStateException("tag may not be empty");
        }
    }
}
