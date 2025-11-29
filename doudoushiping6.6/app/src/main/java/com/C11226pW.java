package com;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: ۢۢۢۢۖۢۢۖۖۢۖۢۢۢۖۖۖۖۖۢۢۢۢۢۖۢۖۢۖۖ */
/* renamed from: com.pW */
/* loaded from: classes6.dex */
public class C11226pW extends ImageView {

    /* renamed from: a */
    public boolean f38389a;

    /* renamed from: f */
    public Paint f38394f;

    /* renamed from: g */
    public Paint f38395g;

    /* renamed from: h */
    public Paint f38396h;

    /* renamed from: i */
    public Paint f38397i;

    /* renamed from: b */
    public EnumC11225pV f38390b = EnumC11225pV.ROUND_DRAWABLE;

    /* renamed from: c */
    public int f38391c = 0;

    /* renamed from: d */
    public int f38392d = 0;

    /* renamed from: e */
    public int f38393e = 0;

    /* renamed from: j */
    public Rect f38398j = new Rect();

    /* renamed from: k */
    public float f38399k = 0.0f;

    /* renamed from: l */
    public float f38400l = 0.0f;

    /* renamed from: m */
    public float f38401m = 0.0f;

    public C11226pW(Context context) {
        super(context);
        m34208a();
    }

    public C11226pW(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m34208a();
    }

    public C11226pW(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m34208a();
    }

    /* renamed from: a */
    public final void m34208a() {
        Paint paint = new Paint();
        this.f38397i = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f38394f = paint2;
        paint2.setAntiAlias(true);
        this.f38394f.setColor(0);
        this.f38394f.setStrokeWidth(0.0f);
        this.f38394f.setStyle(Paint.Style.STROKE);
        Paint paint3 = new Paint();
        this.f38395g = paint3;
        paint3.setAntiAlias(true);
        this.f38395g.setColor(0);
        this.f38395g.setStyle(Paint.Style.FILL);
        Paint paint4 = new Paint();
        this.f38396h = paint4;
        paint4.setAntiAlias(true);
        this.f38396h.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* renamed from: a */
    public final void m34207a(Canvas canvas) {
        if (this.f38390b == EnumC11225pV.ROUND_DRAWABLE) {
            if (getCropToPadding()) {
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                canvas.clipRect(getPaddingLeft() + scrollX, getPaddingTop() + scrollY, ((getRight() + scrollX) - getLeft()) - getPaddingRight(), ((getBottom() + scrollY) - getTop()) - getPaddingBottom());
            }
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getImageMatrix() != null) {
                canvas.concat(new Matrix(getImageMatrix()));
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f38389a) {
            super.onDraw(canvas);
        } else if (getDrawable() == null && this.f38390b == EnumC11225pV.ROUND_DRAWABLE) {
            super.onDraw(canvas);
        } else {
            EnumC11225pV pVVar = this.f38390b;
            if (pVVar == EnumC11225pV.ROUND_VIEW) {
                this.f38398j.left = getPaddingLeft();
                this.f38398j.top = getPaddingTop();
                this.f38398j.right = getWidth() - getPaddingRight();
                this.f38398j.bottom = getHeight() - getPaddingBottom();
            } else if (pVVar == EnumC11225pV.ROUND_DRAWABLE) {
                getDrawable().copyBounds(this.f38398j);
            } else {
                StringBuilder a = C7565hQ.m44562a("unknown round mode:");
                a.append(this.f38390b);
                throw new RuntimeException(a.toString());
            }
            this.f38399k = Math.min(this.f38398j.width(), this.f38398j.height()) / 2.0f;
            Rect rect = this.f38398j;
            this.f38400l = (rect.width() / 2.0f) + rect.left;
            Rect rect2 = this.f38398j;
            this.f38401m = (rect2.height() / 2.0f) + rect2.top;
            int saveCount = canvas.getSaveCount();
            canvas.save();
            m34207a(canvas);
            canvas.drawCircle(this.f38400l, this.f38401m, this.f38399k, this.f38395g);
            int i = this.f38392d;
            if (i > 0) {
                canvas.drawCircle(this.f38400l, this.f38401m, this.f38399k - (i / 2.0f), this.f38394f);
            }
            canvas.restoreToCount(saveCount);
            Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_4444);
            super.onDraw(new Canvas(createBitmap));
            Bitmap createBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_4444);
            Canvas canvas2 = new Canvas(createBitmap2);
            int saveCount2 = canvas2.getSaveCount();
            canvas2.save();
            m34207a(canvas2);
            canvas2.drawCircle(this.f38400l, this.f38401m, this.f38399k, this.f38397i);
            canvas2.restoreToCount(saveCount2);
            canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, this.f38396h);
            createBitmap.recycle();
            canvas.drawBitmap(createBitmap2, 0.0f, 0.0f, (Paint) null);
            createBitmap2.recycle();
        }
    }

    public void setBorderColor(int i) {
        if (this.f38391c != i) {
            this.f38391c = i;
            this.f38394f.setColor(i);
            invalidate();
        }
    }

    public void setBorderWidth(int i) {
        if (this.f38392d != i) {
            this.f38392d = i;
            this.f38394f.setStrokeWidth(i);
            invalidate();
        }
    }

    public void setFillColor(int i) {
        if (this.f38393e != i) {
            this.f38393e = i;
            this.f38395g.setColor(i);
            invalidate();
        }
    }

    public void setRoundDisable(boolean z) {
        if (this.f38389a != z) {
            this.f38389a = z;
            invalidate();
        }
    }

    public void setRoundMode(EnumC11225pV pVVar) {
        if (pVVar == null) {
            throw new IllegalArgumentException("roundMode is null.");
        } else if (this.f38390b != pVVar) {
            this.f38390b = pVVar;
            invalidate();
        }
    }
}
