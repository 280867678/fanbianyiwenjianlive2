package com.cjt2325.cameralibrary;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* renamed from: com.cjt2325.cameralibrary.e */
/* loaded from: classes.dex */
public class TypeButton extends View {

    /* renamed from: a */
    private int f14557a;

    /* renamed from: b */
    private int f14558b;

    /* renamed from: c */
    private float f14559c;

    /* renamed from: d */
    private float f14560d;

    /* renamed from: e */
    private float f14561e;

    /* renamed from: f */
    private Paint f14562f = new Paint();

    /* renamed from: g */
    private Path f14563g = new Path();

    /* renamed from: h */
    private float f14564h;

    /* renamed from: i */
    private float f14565i;

    /* renamed from: j */
    private RectF f14566j;

    public TypeButton(Context context, int i, int i2) {
        super(context);
        this.f14557a = i;
        this.f14558b = i2;
        float f = i2;
        float f2 = f / 2.0f;
        this.f14561e = f2;
        this.f14559c = f2;
        this.f14560d = f2;
        this.f14564h = f / 50.0f;
        this.f14565i = this.f14558b / 12.0f;
        float f3 = this.f14559c;
        float f4 = this.f14560d;
        float f5 = this.f14565i;
        this.f14566j = new RectF(f3, f4 - f5, (2.0f * f5) + f3, f4 + f5);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f14558b;
        setMeasuredDimension(i3, i3);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f14557a == 1) {
            this.f14562f.setAntiAlias(true);
            this.f14562f.setColor(-287515428);
            this.f14562f.setStyle(Paint.Style.FILL);
            canvas.drawCircle(this.f14559c, this.f14560d, this.f14561e, this.f14562f);
            this.f14562f.setColor(-16777216);
            this.f14562f.setStyle(Paint.Style.STROKE);
            this.f14562f.setStrokeWidth(this.f14564h);
            Path path = this.f14563g;
            float f = this.f14559c;
            float f2 = this.f14565i;
            path.moveTo(f - (f2 / 7.0f), this.f14560d + f2);
            Path path2 = this.f14563g;
            float f3 = this.f14559c;
            float f4 = this.f14565i;
            path2.lineTo(f3 + f4, this.f14560d + f4);
            this.f14563g.arcTo(this.f14566j, 90.0f, -180.0f);
            Path path3 = this.f14563g;
            float f5 = this.f14559c;
            float f6 = this.f14565i;
            path3.lineTo(f5 - f6, this.f14560d - f6);
            canvas.drawPath(this.f14563g, this.f14562f);
            this.f14562f.setStyle(Paint.Style.FILL);
            this.f14563g.reset();
            Path path4 = this.f14563g;
            float f7 = this.f14559c;
            float f8 = this.f14565i;
            path4.moveTo(f7 - f8, (float) (this.f14560d - (f8 * 1.5d)));
            Path path5 = this.f14563g;
            float f9 = this.f14559c;
            float f10 = this.f14565i;
            path5.lineTo(f9 - f10, (float) (this.f14560d - (f10 / 2.3d)));
            Path path6 = this.f14563g;
            float f11 = this.f14565i;
            path6.lineTo((float) (this.f14559c - (f11 * 1.6d)), this.f14560d - f11);
            this.f14563g.close();
            canvas.drawPath(this.f14563g, this.f14562f);
        }
        if (this.f14557a == 2) {
            this.f14562f.setAntiAlias(true);
            this.f14562f.setColor(-1);
            this.f14562f.setStyle(Paint.Style.FILL);
            canvas.drawCircle(this.f14559c, this.f14560d, this.f14561e, this.f14562f);
            this.f14562f.setAntiAlias(true);
            this.f14562f.setStyle(Paint.Style.STROKE);
            this.f14562f.setColor(-16724992);
            this.f14562f.setStrokeWidth(this.f14564h);
            this.f14563g.moveTo(this.f14559c - (this.f14558b / 6.0f), this.f14560d);
            Path path7 = this.f14563g;
            float f12 = this.f14559c;
            int i = this.f14558b;
            path7.lineTo(f12 - (i / 21.2f), this.f14560d + (i / 7.7f));
            Path path8 = this.f14563g;
            float f13 = this.f14559c;
            int i2 = this.f14558b;
            path8.lineTo(f13 + (i2 / 4.0f), this.f14560d - (i2 / 8.5f));
            Path path9 = this.f14563g;
            float f14 = this.f14559c;
            int i3 = this.f14558b;
            path9.lineTo(f14 - (i3 / 21.2f), this.f14560d + (i3 / 9.4f));
            this.f14563g.close();
            canvas.drawPath(this.f14563g, this.f14562f);
        }
    }
}
