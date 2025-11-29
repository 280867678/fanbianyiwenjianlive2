package com.umeng.socialize.shareboard.widgets;

import android.view.MotionEvent;

/* renamed from: com.umeng.socialize.shareboard.widgets.b */
/* loaded from: classes5.dex */
class C16472b {

    /* renamed from: a */
    static final int f51681a = 255;

    /* renamed from: b */
    static final int f51682b = 65280;

    /* renamed from: c */
    static final int f51683c = 8;

    /* renamed from: d */
    static final int f51684d = 5;

    /* renamed from: e */
    static final int f51685e = 6;

    C16472b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m22678a(MotionEvent motionEvent) {
        return (motionEvent.getAction() & 65280) >> 8;
    }
}
