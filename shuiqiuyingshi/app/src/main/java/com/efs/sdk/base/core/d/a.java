package com.efs.sdk.base.core.d;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public String f1207a;

    /* renamed from: b  reason: collision with root package name */
    public byte f1208b;
    public int c = 0;
    public String d = "none";
    public int e = 1;
    long f = 0;
    int g = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, byte b2) {
        this.f1208b = (byte) 2;
        this.f1207a = str;
        if (b2 <= 0 || 3 < b2) {
            throw new IllegalArgumentException("log protocol flag invalid : ".concat(String.valueOf((int) b2)));
        }
        this.f1208b = b2;
    }
}
