package com.tencent.liteav.beauty.p369b.p370a;

import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.beauty.NativeLoad;

/* renamed from: com.tencent.liteav.beauty.b.a.c */
/* loaded from: classes5.dex */
public class C12490c extends C12431g {
    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: c */
    public boolean mo29655c() {
        NativeLoad.getInstance();
        this.f42600a = NativeLoad.nativeLoadGLProgram(6);
        if (this.f42600a == 0 || !mo28323a()) {
            this.f42606g = false;
        } else {
            this.f42606g = true;
        }
        mo29645d();
        return this.f42606g;
    }
}
