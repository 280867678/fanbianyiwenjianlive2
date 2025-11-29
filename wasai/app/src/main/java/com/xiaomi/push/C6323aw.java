package com.xiaomi.push;

import android.content.Context;

/* renamed from: com.xiaomi.push.aw */
/* loaded from: classes2.dex */
class C6323aw {

    /* renamed from: a */
    static int f24049a;

    /* renamed from: a */
    public static AbstractC6317ar m2632a(Context context) {
        if (C6322av.m2634a(context)) {
            f24049a = 1;
            return new C6322av(context);
        } else if (C6313ap.m2658a(context)) {
            f24049a = 2;
            return new C6313ap(context);
        } else if (C6325ay.m2625a(context)) {
            f24049a = 4;
            return new C6325ay(context);
        } else if (C6333bc.m2586a(context)) {
            f24049a = 5;
            return new C6333bc(context);
        } else if (C6321au.m2637a(context)) {
            f24049a = 3;
            return new C6318as(context);
        } else {
            f24049a = 0;
            return new C6332bb();
        }
    }
}
