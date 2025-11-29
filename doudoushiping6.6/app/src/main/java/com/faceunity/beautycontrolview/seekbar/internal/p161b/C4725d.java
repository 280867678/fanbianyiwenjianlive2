package com.faceunity.beautycontrolview.seekbar.internal.p161b;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import android.support.annotation.AbstractC0208af;

/* renamed from: com.faceunity.beautycontrolview.seekbar.internal.b.d */
/* loaded from: classes4.dex */
public class C4725d extends AbstractC4724c implements Animatable {

    /* renamed from: a */
    public static final int f13847a = 12;

    /* renamed from: b */
    private final int f13848b;

    /* renamed from: c */
    private boolean f13849c;

    /* renamed from: d */
    private boolean f13850d;

    /* renamed from: e */
    private Runnable f13851e = new Runnable() { // from class: com.faceunity.beautycontrolview.seekbar.internal.b.d.1
        @Override // java.lang.Runnable
        public void run() {
            C4725d.this.f13849c = true;
            C4725d.this.invalidateSelf();
            C4725d.this.f13850d = false;
        }
    };

    @Override // android.graphics.drawable.Animatable
    public void start() {
    }

    public C4725d(@AbstractC0208af ColorStateList colorStateList, int i) {
        super(colorStateList);
        this.f13848b = i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f13848b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f13848b;
    }

    @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.AbstractC4724c
    /* renamed from: a */
    public void mo54922a(Canvas canvas, Paint paint) {
        if (!this.f13849c) {
            Rect bounds = getBounds();
            canvas.drawCircle(bounds.centerX(), bounds.centerY(), this.f13848b / 2, paint);
        }
    }

    /* renamed from: a */
    public void m54926a() {
        scheduleSelf(this.f13851e, SystemClock.uptimeMillis() + 100);
        this.f13850d = true;
    }

    /* renamed from: b */
    public void m54924b() {
        this.f13849c = false;
        this.f13850d = false;
        unscheduleSelf(this.f13851e);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m54924b();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13850d;
    }
}
