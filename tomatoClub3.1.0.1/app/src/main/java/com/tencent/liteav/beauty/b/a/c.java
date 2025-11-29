package com.tencent.liteav.beauty.b.a;

import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.beauty.NativeLoad;

/* compiled from: TXCTILSkinFilter.java */
/* loaded from: classes2.dex */
public class c extends g {
    @Override // com.tencent.liteav.basic.e.g
    public boolean c() {
        NativeLoad.getInstance();
        this.a = NativeLoad.nativeLoadGLProgram(6);
        if (this.a == 0 || !a()) {
            this.g = false;
        } else {
            this.g = true;
        }
        d();
        return this.g;
    }
}
