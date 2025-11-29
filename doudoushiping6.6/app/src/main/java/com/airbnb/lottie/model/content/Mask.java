package com.airbnb.lottie.model.content;

import com.airbnb.lottie.model.p055a.C2563d;
import com.airbnb.lottie.model.p055a.C2567h;

/* loaded from: classes2.dex */
public class Mask {

    /* renamed from: a */
    private final MaskMode f4959a;

    /* renamed from: b */
    private final C2567h f4960b;

    /* renamed from: c */
    private final C2563d f4961c;

    /* loaded from: classes2.dex */
    public enum MaskMode {
        MaskModeAdd,
        MaskModeSubtract,
        MaskModeIntersect
    }

    public Mask(MaskMode maskMode, C2567h hVar, C2563d dVar) {
        this.f4959a = maskMode;
        this.f4960b = hVar;
        this.f4961c = dVar;
    }

    /* renamed from: a */
    public MaskMode m67353a() {
        return this.f4959a;
    }

    /* renamed from: b */
    public C2567h m67352b() {
        return this.f4960b;
    }

    /* renamed from: c */
    public C2563d m67351c() {
        return this.f4961c;
    }
}
