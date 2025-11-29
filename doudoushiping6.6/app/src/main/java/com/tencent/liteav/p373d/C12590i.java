package com.tencent.liteav.p373d;

import android.graphics.Bitmap;
import com.tencent.liteav.p378i.C12757a;

/* renamed from: com.tencent.liteav.d.i */
/* loaded from: classes5.dex */
public class C12590i extends C12591j {

    /* renamed from: a */
    private final int f43459a = 3000;

    /* renamed from: b */
    private int f43460b;

    public C12590i(Bitmap bitmap, C12757a.C12764g gVar, int i) {
        super(bitmap, gVar);
        this.f43460b = i;
    }

    /* renamed from: a */
    public int m29300a() {
        return this.f43460b;
    }

    @Override // com.tencent.liteav.p373d.C12591j
    /* renamed from: b */
    public void mo29299b() {
        super.mo29299b();
        this.f43460b = 0;
    }
}
