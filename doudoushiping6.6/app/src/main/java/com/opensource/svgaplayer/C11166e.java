package com.opensource.svgaplayer;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.opensource.svgaplayer.p306a.C11155b;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u000fH\u0016J\u0010\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u000fH\u0016J\u0012\u0010(\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006+"}, m10020e = {"Lcom/opensource/svgaplayer/SVGADrawable;", "Landroid/graphics/drawable/Drawable;", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "(Lcom/opensource/svgaplayer/SVGAVideoEntity;)V", "dynamicItem", "Lcom/opensource/svgaplayer/SVGADynamicEntity;", "(Lcom/opensource/svgaplayer/SVGAVideoEntity;Lcom/opensource/svgaplayer/SVGADynamicEntity;)V", "value", "", "cleared", "getCleared", "()Z", "setCleared$library_release", "(Z)V", "", "currentFrame", "getCurrentFrame", "()I", "setCurrentFrame$library_release", "(I)V", "drawer", "Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer;", "getDynamicItem", "()Lcom/opensource/svgaplayer/SVGADynamicEntity;", "scaleType", "Landroid/widget/ImageView$ScaleType;", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "getVideoItem", "()Lcom/opensource/svgaplayer/SVGAVideoEntity;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getOpacity", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "library_release"})
/* renamed from: com.opensource.svgaplayer.e */
/* loaded from: classes4.dex */
public final class C11166e extends Drawable {

    /* renamed from: a */
    private boolean f38164a;

    /* renamed from: b */
    private int f38165b;
    @AbstractC21186d

    /* renamed from: c */
    private ImageView.ScaleType f38166c;

    /* renamed from: d */
    private final C11155b f38167d;
    @AbstractC21186d

    /* renamed from: e */
    private final C11190i f38168e;
    @AbstractC21186d

    /* renamed from: f */
    private final C11175f f38169f;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@AbstractC21187e ColorFilter colorFilter) {
    }

    public C11166e(@AbstractC21186d C11190i videoItem, @AbstractC21186d C11175f dynamicItem) {
        C19563ae.m10736f(videoItem, "videoItem");
        C19563ae.m10736f(dynamicItem, "dynamicItem");
        this.f38168e = videoItem;
        this.f38169f = dynamicItem;
        this.f38164a = true;
        this.f38166c = ImageView.ScaleType.MATRIX;
        this.f38167d = new C11155b(this.f38168e, this.f38169f);
    }

    @AbstractC21186d
    /* renamed from: d */
    public final C11190i m34468d() {
        return this.f38168e;
    }

    @AbstractC21186d
    /* renamed from: e */
    public final C11175f m34467e() {
        return this.f38169f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11166e(@AbstractC21186d C11190i videoItem) {
        this(videoItem, new C11175f());
        C19563ae.m10736f(videoItem, "videoItem");
    }

    /* renamed from: a */
    public final boolean m34474a() {
        return this.f38164a;
    }

    /* renamed from: a */
    public final void m34471a(boolean z) {
        if (this.f38164a != z) {
            this.f38164a = z;
            invalidateSelf();
        }
    }

    /* renamed from: b */
    public final int m34470b() {
        return this.f38165b;
    }

    /* renamed from: a */
    public final void m34473a(int i) {
        if (this.f38165b != i) {
            this.f38165b = i;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public final void m34472a(@AbstractC21186d ImageView.ScaleType scaleType) {
        C19563ae.m10736f(scaleType, "<set-?>");
        this.f38166c = scaleType;
    }

    @AbstractC21186d
    /* renamed from: c */
    public final ImageView.ScaleType m34469c() {
        return this.f38166c;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@AbstractC21187e Canvas canvas) {
        if (!this.f38164a && canvas != null) {
            this.f38167d.mo34519a(canvas, this.f38165b, this.f38166c);
        }
    }
}
