package com.opensource.svgaplayer.p307b;

import android.widget.ImageView;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u00020\u001cH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\b¨\u0006$"}, m10020e = {"Lcom/opensource/svgaplayer/utils/SVGAScaleInfo;", "", "()V", "ratio", "", "getRatio", "()F", "setRatio", "(F)V", "ratioX", "", "getRatioX", "()Z", "setRatioX", "(Z)V", "scaleFx", "getScaleFx", "setScaleFx", "scaleFy", "getScaleFy", "setScaleFy", "tranFx", "getTranFx", "setTranFx", "tranFy", "getTranFy", "setTranFy", "performScaleType", "", "canvasWidth", "canvasHeight", "videoWidth", "videoHeight", "scaleType", "Landroid/widget/ImageView$ScaleType;", "resetVar", "library_release"})
/* renamed from: com.opensource.svgaplayer.b.d */
/* loaded from: classes4.dex */
public final class C11162d {

    /* renamed from: a */
    private float f38157a;

    /* renamed from: b */
    private float f38158b;

    /* renamed from: c */
    private float f38159c = 1.0f;

    /* renamed from: d */
    private float f38160d = 1.0f;

    /* renamed from: e */
    private float f38161e = 1.0f;

    /* renamed from: f */
    private boolean f38162f;

    /* renamed from: a */
    public final float m34489a() {
        return this.f38157a;
    }

    /* renamed from: a */
    public final void m34488a(float f) {
        this.f38157a = f;
    }

    /* renamed from: b */
    public final float m34485b() {
        return this.f38158b;
    }

    /* renamed from: b */
    public final void m34484b(float f) {
        this.f38158b = f;
    }

    /* renamed from: c */
    public final float m34483c() {
        return this.f38159c;
    }

    /* renamed from: c */
    public final void m34482c(float f) {
        this.f38159c = f;
    }

    /* renamed from: d */
    public final float m34481d() {
        return this.f38160d;
    }

    /* renamed from: d */
    public final void m34480d(float f) {
        this.f38160d = f;
    }

    /* renamed from: e */
    public final float m34479e() {
        return this.f38161e;
    }

    /* renamed from: e */
    public final void m34478e(float f) {
        this.f38161e = f;
    }

    /* renamed from: a */
    public final void m34486a(boolean z) {
        this.f38162f = z;
    }

    /* renamed from: f */
    public final boolean m34477f() {
        return this.f38162f;
    }

    /* renamed from: g */
    private final void m34476g() {
        this.f38157a = 0.0f;
        this.f38158b = 0.0f;
        this.f38159c = 1.0f;
        this.f38160d = 1.0f;
        this.f38161e = 1.0f;
        this.f38162f = false;
    }

    /* renamed from: a */
    public final void m34487a(float f, float f2, float f3, float f4, @AbstractC21186d ImageView.ScaleType scaleType) {
        C19563ae.m10736f(scaleType, "scaleType");
        if (f != 0.0f && f2 != 0.0f && f3 != 0.0f && f4 != 0.0f) {
            m34476g();
            float f5 = (f - f3) / 2.0f;
            float f6 = (f2 - f4) / 2.0f;
            float f7 = f3 / f4;
            float f8 = f / f2;
            float f9 = f2 / f4;
            float f10 = f / f3;
            boolean z = false;
            switch (C11163e.f38163a[scaleType.ordinal()]) {
                case 1:
                    this.f38157a = f5;
                    this.f38158b = f6;
                    return;
                case 2:
                    if (f7 > f8) {
                        this.f38161e = f9;
                        this.f38162f = false;
                        this.f38159c = f9;
                        this.f38160d = f9;
                        this.f38157a = (f - (f3 * f9)) / 2.0f;
                        return;
                    }
                    this.f38161e = f10;
                    this.f38162f = true;
                    this.f38159c = f10;
                    this.f38160d = f10;
                    this.f38158b = (f2 - (f4 * f10)) / 2.0f;
                    return;
                case 3:
                    if (f3 < f && f4 < f2) {
                        this.f38157a = f5;
                        this.f38158b = f6;
                        return;
                    } else if (f7 > f8) {
                        this.f38161e = f10;
                        this.f38162f = true;
                        this.f38159c = f10;
                        this.f38160d = f10;
                        this.f38158b = (f2 - (f4 * f10)) / 2.0f;
                        return;
                    } else {
                        this.f38161e = f9;
                        this.f38162f = false;
                        this.f38159c = f9;
                        this.f38160d = f9;
                        this.f38157a = (f - (f3 * f9)) / 2.0f;
                        return;
                    }
                case 4:
                    if (f7 > f8) {
                        this.f38161e = f10;
                        this.f38162f = true;
                        this.f38159c = f10;
                        this.f38160d = f10;
                        this.f38158b = (f2 - (f4 * f10)) / 2.0f;
                        return;
                    }
                    this.f38161e = f9;
                    this.f38162f = false;
                    this.f38159c = f9;
                    this.f38160d = f9;
                    this.f38157a = (f - (f3 * f9)) / 2.0f;
                    return;
                case 5:
                    if (f7 > f8) {
                        this.f38161e = f10;
                        this.f38162f = true;
                        this.f38159c = f10;
                        this.f38160d = f10;
                        return;
                    }
                    this.f38161e = f9;
                    this.f38162f = false;
                    this.f38159c = f9;
                    this.f38160d = f9;
                    return;
                case 6:
                    if (f7 > f8) {
                        this.f38161e = f10;
                        this.f38162f = true;
                        this.f38159c = f10;
                        this.f38160d = f10;
                        this.f38158b = f2 - (f4 * f10);
                        return;
                    }
                    this.f38161e = f9;
                    this.f38162f = false;
                    this.f38159c = f9;
                    this.f38160d = f9;
                    this.f38157a = f - (f3 * f9);
                    return;
                case 7:
                    this.f38161e = Math.max(f10, f9);
                    if (f10 > f9) {
                        z = true;
                    }
                    this.f38162f = z;
                    this.f38159c = f10;
                    this.f38160d = f9;
                    return;
                default:
                    this.f38161e = f10;
                    this.f38162f = true;
                    this.f38159c = f10;
                    this.f38160d = f10;
                    return;
            }
        }
    }
}
