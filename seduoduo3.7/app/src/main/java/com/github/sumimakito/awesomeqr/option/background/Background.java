package com.github.sumimakito.awesomeqr.option.background;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* compiled from: Background.kt */
/* loaded from: classes.dex */
public abstract class Background {

    /* renamed from: a */
    public float f13211a;
    @Nullable

    /* renamed from: b */
    public Rect f13212b;
    @Nullable

    /* renamed from: c */
    public Bitmap f13213c;

    @JvmOverloads
    public Background() {
        this(0.0f, null, null, 7, null);
    }

    @JvmOverloads
    public Background(float f, @Nullable Rect rect, @Nullable Bitmap bitmap) {
        this.f13211a = f;
        this.f13212b = rect;
        this.f13213c = bitmap;
    }

    /* renamed from: a */
    public final float m31306a() {
        return this.f13211a;
    }

    @Nullable
    /* renamed from: b */
    public final Bitmap m31305b() {
        return this.f13213c;
    }

    @Nullable
    /* renamed from: c */
    public final Rect m31304c() {
        return this.f13212b;
    }

    @Nullable
    /* renamed from: d */
    public final RectF m31303d() {
        Rect rect = this.f13212b;
        if (rect == null) {
            return null;
        }
        return new RectF(rect);
    }

    @JvmOverloads
    public /* synthetic */ Background(float f, Rect rect, Bitmap bitmap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.6f : f, (i & 2) != 0 ? null : rect, (i & 4) != 0 ? null : bitmap);
    }
}
