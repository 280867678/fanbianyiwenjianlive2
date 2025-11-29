package com.amap.api.p213a.p214a;

import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.amap.api.a.a.bv */
/* loaded from: classes.dex */
public abstract class AbstractGlOverlay {

    /* renamed from: a */
    private IAMapDelegate f8757a;

    public abstract int getZIndex();

    public abstract void onDrawFrame(GL10 gl10);

    public void destroy() {
        IAMapDelegate lmVar = this.f8757a;
    }
}
