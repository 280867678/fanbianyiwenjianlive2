package com.kwad.sdk.crash.report.upload;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static e f3595a = new e(-11, "Please init.");

    /* renamed from: b  reason: collision with root package name */
    public static e f3596b = new e(-12, "error when zip_file");
    public static e c = new e(-13, "There is no valid network.");
    public static e d = new e(-14, "Token is invalid.");
    public static e e = new e(-15, "upload task execute frequence exceed.");
    public static e f = new e(-16, "process request fail.");
    public static e g = new e(-17, "sever response error http code");
    public static e h = new e(-18, "sever response error result code");
    public static e i = new e(-19, "server bad response.");
    private final int j;
    private final String k;

    private e(int i2, String str) {
        this.j = i2;
        this.k = str;
    }

    public final String a() {
        return this.k;
    }
}
