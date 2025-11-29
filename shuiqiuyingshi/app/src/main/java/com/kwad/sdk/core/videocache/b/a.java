package com.kwad.sdk.core.videocache.b;

import android.content.Context;
import com.kwad.sdk.core.videocache.f;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    private static f f3467a;

    /* renamed from: com.kwad.sdk.core.videocache.b.a$a */
    /* loaded from: classes6.dex */
    public static class C0319a {

        /* renamed from: a */
        public String f3468a;
    }

    public static f a(Context context) {
        f fVar = f3467a;
        if (fVar == null) {
            f b2 = b(context);
            f3467a = b2;
            return b2;
        }
        return fVar;
    }

    private static f b(Context context) {
        return new f.a(context).a(104857600L).a();
    }
}
