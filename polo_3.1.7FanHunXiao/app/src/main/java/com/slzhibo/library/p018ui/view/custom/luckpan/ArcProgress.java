package com.slzhibo.library.p018ui.view.custom.luckpan;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.p001v4.app.NotificationCompat;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$styleable;
import com.tencent.smtt.sdk.TbsListener;
import java.text.DecimalFormat;
import p067e.p304t.p305a.p432i.SystemUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.luckpan.ArcProgress */
/* loaded from: classes2.dex */
public class ArcProgress extends View {

    /* renamed from: b */
    public Paint f6505b;

    /* renamed from: c */
    public Paint f6506c;

    /* renamed from: d */
    public RectF f6507d;

    /* renamed from: e */
    public float f6508e;

    /* renamed from: f */
    public float f6509f;

    /* renamed from: g */
    public String f6510g;

    /* renamed from: h */
    public float f6511h;

    /* renamed from: i */
    public int f6512i;

    /* renamed from: j */
    public float f6513j;

    /* renamed from: k */
    public int f6514k;

    /* renamed from: l */
    public int f6515l;

    /* renamed from: m */
    public float f6516m;

    /* renamed from: n */
    public float f6517n;

    /* renamed from: o */
    public final int f6518o;

    /* renamed from: p */
    public final int f6519p;

    /* renamed from: q */
    public final float f6520q;

    /* renamed from: r */
    public final float f6521r;

    /* renamed from: s */
    public final float f6522s;

    /* renamed from: t */
    public float f6523t;

    /* renamed from: u */
    public final int f6524u;

    public ArcProgress(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m15966a(TypedArray typedArray) {
        this.f6515l = typedArray.getColor(R$styleable.ArcProgress_arc_finished_color, this.f6518o);
        this.f6512i = typedArray.getColor(R$styleable.ArcProgress_arc_text_color, this.f6519p);
        this.f6511h = typedArray.getDimension(R$styleable.ArcProgress_arc_text_size, this.f6523t);
        this.f6516m = typedArray.getFloat(R$styleable.ArcProgress_arc_angle, 288.0f);
        setMax(typedArray.getInt(R$styleable.ArcProgress_arc_max, 100));
        setProgress(typedArray.getFloat(R$styleable.ArcProgress_arc_progress, 0.0f));
        this.f6508e = typedArray.getDimension(R$styleable.ArcProgress_arc_stroke_width, this.f6522s);
        this.f6509f = typedArray.getDimension(R$styleable.ArcProgress_arc_suffix_text_size, this.f6520q);
        this.f6517n = typedArray.getDimension(R$styleable.ArcProgress_arc_suffix_text_padding, this.f6521r);
        this.f6510g = typedArray.getString(R$styleable.ArcProgress_arc_bottom_text);
    }

    public float getArcAngle() {
        return this.f6516m;
    }

    public String getBottomText() {
        return this.f6510g;
    }

    public int getFinishedStrokeColor() {
        return this.f6515l;
    }

    public int getMax() {
        return this.f6514k;
    }

    public float getProgress() {
        return this.f6513j;
    }

    public float getStrokeWidth() {
        return this.f6508e;
    }

    public float getSuffixTextPadding() {
        return this.f6517n;
    }

    public float getSuffixTextSize() {
        return this.f6509f;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return this.f6524u;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return this.f6524u;
    }

    public int getTextColor() {
        return this.f6512i;
    }

    @Override // android.view.View
    public void invalidate() {
        m15967a();
        super.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = 270.0f - (this.f6516m / 2.0f);
        float max = (this.f6513j / getMax()) * this.f6516m;
        float f2 = this.f6513j == 0.0f ? 0.01f : f;
        canvas.drawArc(this.f6507d, f, this.f6516m, false, this.f6506c);
        canvas.drawArc(this.f6507d, f2, max, false, this.f6505b);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        float f = min;
        this.f6507d.set((this.f6508e / 2.0f) + getPaddingLeft(), (this.f6508e / 2.0f) + getPaddingTop(), (f - (this.f6508e / 2.0f)) - getPaddingRight(), (f - (this.f6508e / 2.0f)) - getPaddingBottom());
        setMeasuredDimension(min, min);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f6508e = bundle.getFloat("stroke_width");
            this.f6509f = bundle.getFloat("suffix_text_size");
            this.f6517n = bundle.getFloat("suffix_text_padding");
            this.f6510g = bundle.getString("bottom_text");
            this.f6511h = bundle.getFloat("text_size");
            this.f6512i = bundle.getInt("text_color");
            setMax(bundle.getInt("max"));
            setProgress(bundle.getFloat(NotificationCompat.CATEGORY_PROGRESS));
            this.f6515l = bundle.getInt("finished_stroke_color");
            m15967a();
            super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putFloat("stroke_width", getStrokeWidth());
        bundle.putFloat("suffix_text_size", getSuffixTextSize());
        bundle.putFloat("suffix_text_padding", getSuffixTextPadding());
        bundle.putString("bottom_text", getBottomText());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putInt("max", getMax());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putFloat("arc_angle", getArcAngle());
        return bundle;
    }

    public void setMax(int i) {
        if (i > 0) {
            this.f6514k = i;
            invalidate();
        }
    }

    public void setProgress(float f) {
        this.f6513j = Float.valueOf(new DecimalFormat("#.##").format(f)).floatValue();
        if (this.f6513j > getMax()) {
            this.f6513j %= getMax();
        }
        invalidate();
    }

    public void setStrokeWidth(float f) {
        this.f6508e = f;
        invalidate();
    }

    public void setTextColor(int i) {
        this.f6512i = i;
        invalidate();
    }

    public ArcProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ArcProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6507d = new RectF();
        this.f6513j = 0.0f;
        this.f6518o = Color.parseColor("#24ffffff");
        this.f6519p = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.f6523t = SystemUtils.m1595b(18.0f);
        this.f6524u = (int) SystemUtils.m1600a(100.0f);
        this.f6523t = SystemUtils.m1595b(40.0f);
        this.f6520q = SystemUtils.m1595b(15.0f);
        this.f6521r = SystemUtils.m1600a(4.0f);
        SystemUtils.m1595b(10.0f);
        this.f6522s = SystemUtils.m1600a(8.0f);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.ArcProgress, i, 0);
        m15966a(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        m15967a();
    }

    /* renamed from: a */
    public void m15967a() {
        this.f6506c = new TextPaint();
        this.f6506c.setTextSize(this.f6511h);
        this.f6506c.setAntiAlias(true);
        this.f6506c.setStrokeWidth(this.f6508e);
        this.f6506c.setStyle(Paint.Style.STROKE);
        this.f6506c.setStrokeCap(Paint.Cap.ROUND);
        this.f6506c.setColor(this.f6515l);
        this.f6505b = new Paint();
        this.f6505b.setShader(new LinearGradient(0.0f, getHeight() / 2, getWidth(), getHeight() / 2, Color.parseColor("#FF8013"), Color.parseColor("#FF4154"), Shader.TileMode.CLAMP));
        this.f6505b.setAntiAlias(true);
        this.f6505b.setStrokeWidth(this.f6508e);
        this.f6505b.setStyle(Paint.Style.STROKE);
        this.f6505b.setStrokeCap(Paint.Cap.ROUND);
    }
}
