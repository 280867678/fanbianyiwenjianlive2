package com.flurry.sdk;

import android.support.annotation.NonNull;

/* loaded from: classes.dex */
public final class io extends jn {
    public io(jp jpVar) {
        super(jpVar);
    }

    @Override // com.flurry.sdk.jq
    public final jo a() {
        return jo.FLUSH_FRAME;
    }

    public static io a(int i2, @NonNull String str) {
        return new io(new ip(i2, str));
    }
}
