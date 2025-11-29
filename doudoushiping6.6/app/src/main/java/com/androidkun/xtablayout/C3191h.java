package com.androidkun.xtablayout;

import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: com.androidkun.xtablayout.h */
/* loaded from: classes2.dex */
class C3191h {
    C3191h() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m61422a(View view) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
    }
}
