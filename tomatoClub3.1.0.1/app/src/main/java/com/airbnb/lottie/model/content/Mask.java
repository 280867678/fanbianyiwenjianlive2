package com.airbnb.lottie.model.content;

/* loaded from: classes.dex */
public class Mask {
    private final MaskMode a;
    private final g1 b;
    private final c1 c;

    /* loaded from: classes.dex */
    public enum MaskMode {
        MaskModeAdd,
        MaskModeSubtract,
        MaskModeIntersect
    }

    public Mask(MaskMode maskMode, g1 g1Var, c1 c1Var) {
        this.a = maskMode;
        this.b = g1Var;
        this.c = c1Var;
    }

    public MaskMode a() {
        return this.a;
    }

    public g1 b() {
        return this.b;
    }

    public c1 c() {
        return this.c;
    }
}
