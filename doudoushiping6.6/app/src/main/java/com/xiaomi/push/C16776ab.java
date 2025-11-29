package com.xiaomi.push;

import android.content.Context;

/* renamed from: com.xiaomi.push.ab */
/* loaded from: classes3.dex */
class C16776ab {

    /* renamed from: a */
    static int f52710a;

    /* renamed from: a */
    public static AbstractC17233w m21461a(Context context) {
        if (C16775aa.m21464a(context)) {
            f52710a = 1;
            return new C16775aa(context);
        } else if (C17229u.m19073a(context)) {
            f52710a = 2;
            return new C17229u(context);
        } else if (C16778ad.m21455a(context)) {
            f52710a = 4;
            return new C16778ad(context);
        } else if (C16786ai.m21416a(context)) {
            f52710a = 5;
            return new C16786ai(context);
        } else if (C17237z.m19046a(context)) {
            f52710a = 3;
            return new C17234x(context);
        } else {
            f52710a = 0;
            return new C16785ah();
        }
    }
}
