package com;

import java.io.File;

/* compiled from: ۢۢۖۢۖۖۢۢۢۖۢۢۢۖۖۢۢۢۖۢۢۖۢۖۢۖۖۢۖۢ */
/* renamed from: com.pt */
/* loaded from: classes6.dex */
public class C11360pt implements AbstractC8106mW {

    /* renamed from: a */
    public final AbstractC2382aB f38911a;

    /* renamed from: b */
    public volatile AbstractC3460bA f38912b;

    public C11360pt(AbstractC2382aB aBVar) {
        this.f38911a = aBVar;
    }

    /* renamed from: a */
    public AbstractC3460bA m33750a() {
        if (this.f38912b == null) {
            synchronized (this) {
                if (this.f38912b == null) {
                    C2383aC aCVar = (C2383aC) this.f38911a;
                    C3939cF cFVar = (C3939cF) aCVar.f4481b;
                    File cacheDir = cFVar.f11618a.getCacheDir();
                    C3461bB bBVar = null;
                    if (cacheDir == null) {
                        cacheDir = null;
                    } else if (cFVar.f11619b != null) {
                        cacheDir = new File(cacheDir, cFVar.f11619b);
                    }
                    if (cacheDir != null && (cacheDir.mkdirs() || (cacheDir.exists() && cacheDir.isDirectory()))) {
                        bBVar = new C3461bB(cacheDir, aCVar.f4480a);
                    }
                    this.f38912b = bBVar;
                }
                if (this.f38912b == null) {
                    this.f38912b = new C15955ty();
                }
            }
        }
        return this.f38912b;
    }
}
