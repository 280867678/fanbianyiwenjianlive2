package com.google.android.ads.z__;

import android.content.Context;

/* renamed from: com.google.android.ads.z__.t */
/* loaded from: classes8.dex */
public class C1073t {
    /* renamed from: a */
    public static long m983a(Context context) {
        int i = -1;
        switch (context.getResources().getConfiguration().orientation) {
            case 1:
                i = 1;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 20;
                break;
        }
        return i;
    }
}
