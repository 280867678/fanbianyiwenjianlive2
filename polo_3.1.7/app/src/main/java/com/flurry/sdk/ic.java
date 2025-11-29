package com.flurry.sdk;

/* loaded from: classes.dex */
public final class ic extends jn {

    /* renamed from: a  reason: collision with root package name */
    public static int f2226a;

    public ic(jp jpVar) {
        super(jpVar);
    }

    @Override // com.flurry.sdk.jq
    public final jo a() {
        return jo.APP_ORIENTATION;
    }

    public static void a(int i2) {
        if (i2 != 0 && f2226a != i2) {
            f2226a = i2;
            fb.a().a(new ic(new id(i2)));
        }
    }
}
