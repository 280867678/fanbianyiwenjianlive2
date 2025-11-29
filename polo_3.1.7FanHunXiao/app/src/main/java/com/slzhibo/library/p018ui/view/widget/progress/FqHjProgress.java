package com.slzhibo.library.p018ui.view.widget.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.p001v4.app.NotificationCompat;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$styleable;
import com.tencent.smtt.sdk.TbsListener;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.progress.FqHjProgress */
/* loaded from: classes2.dex */
public class FqHjProgress extends View {

    /* renamed from: A */
    public float f9247A;

    /* renamed from: B */
    public int f9248B;

    /* renamed from: C */
    public String f9249C;

    /* renamed from: D */
    public String f9250D;

    /* renamed from: E */
    public String f9251E;

    /* renamed from: F */
    public float f9252F;

    /* renamed from: G */
    public String f9253G;

    /* renamed from: H */
    public float f9254H;

    /* renamed from: I */
    public final float f9255I;

    /* renamed from: J */
    public final int f9256J;

    /* renamed from: K */
    public final int f9257K;

    /* renamed from: L */
    public final int f9258L;

    /* renamed from: M */
    public final int f9259M;

    /* renamed from: N */
    public final float f9260N;

    /* renamed from: O */
    public final float f9261O;

    /* renamed from: P */
    public final int f9262P;

    /* renamed from: b */
    public Paint f9263b;

    /* renamed from: c */
    public Paint f9264c;

    /* renamed from: d */
    public Paint f9265d;

    /* renamed from: e */
    public Paint f9266e;

    /* renamed from: f */
    public Paint f9267f;

    /* renamed from: g */
    public RectF f9268g;

    /* renamed from: h */
    public RectF f9269h;

    /* renamed from: i */
    public int f9270i;

    /* renamed from: j */
    public int f9271j;

    /* renamed from: k */
    public int f9272k;

    /* renamed from: l */
    public int f9273l;

    /* renamed from: m */
    public int f9274m;

    /* renamed from: n */
    public int f9275n;

    /* renamed from: o */
    public boolean f9276o;

    /* renamed from: p */
    public float f9277p;

    /* renamed from: q */
    public int f9278q;

    /* renamed from: r */
    public int f9279r;

    /* renamed from: s */
    public float f9280s;

    /* renamed from: t */
    public int f9281t;

    /* renamed from: u */
    public int f9282u;

    /* renamed from: v */
    public int f9283v;

    /* renamed from: w */
    public int f9284w;

    /* renamed from: x */
    public int f9285x;

    /* renamed from: y */
    public int f9286y;

    /* renamed from: z */
    public float f9287z;

    public FqHjProgress(Context context) {
        this(context, null);
    }

    private float getProgressAngle() {
        return (getProgress() / this.f9281t) * 360.0f;
    }

    /* renamed from: a */
    public void m13419a() {
        if (this.f9276o) {
            this.f9266e = new TextPaint();
            this.f9266e.setColor(this.f9278q);
            this.f9266e.setTextSize(this.f9277p);
            this.f9266e.setAntiAlias(true);
            this.f9267f = new TextPaint();
            this.f9267f.setColor(this.f9279r);
            this.f9267f.setTextSize(this.f9252F);
            this.f9267f.setAntiAlias(true);
        }
        this.f9263b = new Paint();
        this.f9263b.setColor(this.f9282u);
        this.f9263b.setStyle(Paint.Style.STROKE);
        this.f9263b.setAntiAlias(true);
        this.f9263b.setStrokeWidth(this.f9287z);
        this.f9264c = new Paint();
        this.f9264c.setColor(this.f9285x);
        this.f9264c.setStyle(Paint.Style.STROKE);
        this.f9264c.setAntiAlias(true);
        this.f9264c.setStrokeWidth(this.f9247A);
        this.f9265d = new Paint();
        this.f9265d.setColor(this.f9248B);
        this.f9265d.setAntiAlias(true);
    }

    public int getFinishedStrokeColor() {
        return this.f9282u;
    }

    public float getFinishedStrokeWidth() {
        return this.f9287z;
    }

    public int getInnerBackgroundColor() {
        return this.f9248B;
    }

    public String getInnerBottomText() {
        return this.f9253G;
    }

    public int getInnerBottomTextColor() {
        return this.f9279r;
    }

    public float getInnerBottomTextSize() {
        return this.f9252F;
    }

    public int getMax() {
        return this.f9281t;
    }

    public int getNormalResourceId() {
        return this.f9271j;
    }

    public String getPrefixText() {
        return this.f9249C;
    }

    public float getProgress() {
        return this.f9280s;
    }

    public int getStartingDegree() {
        return this.f9286y;
    }

    public String getSuffixText() {
        return this.f9250D;
    }

    public String getText() {
        return this.f9251E;
    }

    public int getTextColor() {
        return this.f9278q;
    }

    public float getTextSize() {
        return this.f9277p;
    }

    public int getUnfinishedStrokeColor() {
        return this.f9285x;
    }

    public float getUnfinishedStrokeWidth() {
        return this.f9247A;
    }

    @Override // android.view.View
    public void invalidate() {
        m13419a();
        super.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap decodeResource;
        super.onDraw(canvas);
        float max = Math.max(this.f9287z, this.f9247A);
        this.f9268g.set(max, max, getWidth() - max, getHeight() - max);
        this.f9269h.set(max, max, getWidth() - max, getHeight() - max);
        if (this.f9270i != 0) {
            canvas.drawBitmap(BitmapFactory.decodeResource(getResources(), this.f9270i), (getWidth() - decodeResource.getWidth()) / 2.0f, (getHeight() - decodeResource.getHeight()) / 2.0f, (Paint) null);
        }
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((getWidth() - Math.min(this.f9287z, this.f9247A)) + Math.abs(this.f9287z - this.f9247A)) / 2.0f, this.f9265d);
        canvas.drawArc(this.f9268g, getStartingDegree(), getProgressAngle(), false, this.f9263b);
        canvas.drawArc(this.f9269h, getProgressAngle() + getStartingDegree(), 360.0f - getProgressAngle(), false, this.f9264c);
        if (this.f9276o) {
            String str = this.f9251E;
            if (str == null) {
                str = this.f9249C + this.f9280s + this.f9250D;
            }
            if (!TextUtils.isEmpty(str)) {
                canvas.drawText(str, (getWidth() - this.f9266e.measureText(str)) / 2.0f, (getWidth() - (this.f9266e.descent() + this.f9266e.ascent())) / 2.0f, this.f9266e);
            }
            if (!TextUtils.isEmpty(getInnerBottomText())) {
                this.f9267f.setTextSize(this.f9252F);
                canvas.drawText(getInnerBottomText(), (getWidth() - this.f9267f.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.f9254H) - ((this.f9266e.descent() + this.f9266e.ascent()) / 2.0f), this.f9267f);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(m13418a(i), m13418a(i2));
        this.f9254H = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f9278q = bundle.getInt("text_color");
            this.f9277p = bundle.getFloat("text_size");
            this.f9252F = bundle.getFloat("inner_bottom_text_size");
            this.f9253G = bundle.getString("inner_bottom_text");
            this.f9279r = bundle.getInt("inner_bottom_text_color");
            this.f9282u = bundle.getInt("finished_stroke_color");
            this.f9285x = bundle.getInt("unfinished_stroke_color");
            this.f9287z = bundle.getFloat("finished_stroke_width");
            this.f9247A = bundle.getFloat("unfinished_stroke_width");
            this.f9248B = bundle.getInt("inner_background_color");
            this.f9271j = bundle.getInt("inner_drawable");
            m13419a();
            setMax(bundle.getInt("max"));
            setStartingDegree(bundle.getInt("starting_degree"));
            setProgress(bundle.getFloat(NotificationCompat.CATEGORY_PROGRESS));
            this.f9249C = bundle.getString("prefix");
            this.f9250D = bundle.getString("suffix");
            this.f9251E = bundle.getString("text");
            super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        bundle.putFloat("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putString("inner_bottom_text", getInnerBottomText());
        bundle.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt("unfinished_stroke_color", getUnfinishedStrokeColor());
        bundle.putInt("max", getMax());
        bundle.putInt("starting_degree", getStartingDegree());
        bundle.putFloat(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putString("text", getText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putFloat("unfinished_stroke_width", getUnfinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        bundle.putInt("inner_drawable", getNormalResourceId());
        return bundle;
    }

    public void setDonut_progress(String str) {
        if (!TextUtils.isEmpty(str)) {
            setProgress(Integer.parseInt(str));
        }
    }

    public void setFail() {
        this.f9270i = this.f9274m;
        this.f9282u = this.f9284w;
        invalidate();
    }

    public void setFinishResourceId(int i) {
        this.f9272k = i;
    }

    public void setFinishedStrokeWidth(float f) {
        this.f9287z = f;
        invalidate();
    }

    public void setInnerBackgroundColor(int i) {
        this.f9248B = i;
        invalidate();
    }

    public void setInnerBottomText(String str) {
        this.f9253G = str;
        invalidate();
    }

    public void setInnerBottomTextColor(int i) {
        this.f9279r = i;
        invalidate();
    }

    public void setInnerBottomTextSize(float f) {
        this.f9252F = f;
        invalidate();
    }

    public void setMax(int i) {
        if (i > 0) {
            this.f9281t = i;
            invalidate();
        }
    }

    public void setNormalResourceId(int i) {
        this.f9271j = i;
    }

    public void setPause() {
        this.f9270i = this.f9273l;
        this.f9282u = this.f9283v;
        invalidate();
    }

    public void setPrefixText(String str) {
        this.f9249C = str;
        invalidate();
    }

    public void setProgress(float f) {
        this.f9280s = f;
        if (this.f9280s > getMax()) {
            this.f9280s %= getMax();
        }
        setResume();
        invalidate();
    }

    public void setResume() {
        this.f9270i = this.f9271j;
        this.f9282u = this.f9283v;
    }

    public void setShowText(boolean z) {
        this.f9276o = z;
    }

    public void setStartingDegree(int i) {
        this.f9286y = i;
        invalidate();
    }

    public void setSuc() {
        this.f9280s = 100.0f;
        this.f9270i = this.f9272k;
        this.f9282u = this.f9283v;
        invalidate();
    }

    public void setSuffixText(String str) {
        this.f9250D = str;
        invalidate();
    }

    public void setText(String str) {
        this.f9251E = str;
        invalidate();
    }

    public void setTextColor(int i) {
        this.f9278q = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f9277p = f;
        invalidate();
    }

    public void setTranscodeFail() {
        this.f9270i = this.f9275n;
        this.f9282u = this.f9284w;
        invalidate();
    }

    public void setUnfinishedStrokeColor(int i) {
        this.f9285x = i;
        invalidate();
    }

    public void setUnfinishedStrokeWidth(float f) {
        this.f9247A = f;
        invalidate();
    }

    public FqHjProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FqHjProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9268g = new RectF();
        this.f9269h = new RectF();
        this.f9271j = 0;
        this.f9272k = 0;
        this.f9273l = 0;
        this.f9274m = 0;
        this.f9275n = 0;
        this.f9280s = 0.0f;
        this.f9249C = "";
        this.f9250D = "%";
        this.f9251E = null;
        this.f9256J = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.f9257K = Color.rgb((int) TbsListener.ErrorCode.APK_INVALID, (int) TbsListener.ErrorCode.APK_INVALID, (int) TbsListener.ErrorCode.APK_INVALID);
        this.f9258L = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.f9259M = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.f9260N = ConvertUtils.m10354c(18.0f);
        this.f9262P = ConvertUtils.m10356a(100.0f);
        this.f9255I = ConvertUtils.m10356a(10.0f);
        this.f9261O = ConvertUtils.m10354c(18.0f);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.FqHjProgress, i, 0);
        m13417a(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        m13419a();
    }

    /* renamed from: a */
    public void m13417a(TypedArray typedArray) {
        this.f9283v = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_finished_normal_color, this.f9256J);
        this.f9284w = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_finished_fail_color, this.f9256J);
        this.f9282u = this.f9283v;
        this.f9285x = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_unfinished_color, this.f9257K);
        this.f9276o = typedArray.getBoolean(R$styleable.FqHjProgress_fq_hj_show_text, true);
        this.f9271j = typedArray.getResourceId(R$styleable.FqHjProgress_fq_hj_normal_drawable, 0);
        this.f9272k = typedArray.getResourceId(R$styleable.FqHjProgress_fq_hj_finish_drawable, 0);
        this.f9273l = typedArray.getResourceId(R$styleable.FqHjProgress_fq_hj_pause_drawable, 0);
        this.f9274m = typedArray.getResourceId(R$styleable.FqHjProgress_fq_hj_fail_drawable, 0);
        this.f9275n = typedArray.getResourceId(R$styleable.FqHjProgress_fq_hj_transcode_fail_drawable, 0);
        this.f9270i = this.f9271j;
        setMax(typedArray.getInt(R$styleable.FqHjProgress_fq_hj_max, 100));
        setProgress(typedArray.getFloat(R$styleable.FqHjProgress_fq_hj_progress, 0.0f));
        this.f9287z = typedArray.getDimension(R$styleable.FqHjProgress_fq_hj_finished_stroke_width, this.f9255I);
        this.f9247A = typedArray.getDimension(R$styleable.FqHjProgress_fq_hj_unfinished_stroke_width, this.f9255I);
        if (this.f9276o) {
            if (typedArray.getString(R$styleable.FqHjProgress_fq_hj_prefix_text) != null) {
                this.f9249C = typedArray.getString(R$styleable.FqHjProgress_fq_hj_prefix_text);
            }
            if (typedArray.getString(R$styleable.FqHjProgress_fq_hj_suffix_text) != null) {
                this.f9250D = typedArray.getString(R$styleable.FqHjProgress_fq_hj_suffix_text);
            }
            if (typedArray.getString(R$styleable.FqHjProgress_fq_hj_text) != null) {
                this.f9251E = typedArray.getString(R$styleable.FqHjProgress_fq_hj_text);
            }
            this.f9278q = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_text_color, this.f9258L);
            this.f9277p = typedArray.getDimension(R$styleable.FqHjProgress_fq_hj_text_size, this.f9260N);
            this.f9252F = typedArray.getDimension(R$styleable.FqHjProgress_fq_hj_inner_bottom_text_size, this.f9261O);
            this.f9279r = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_inner_bottom_text_color, this.f9259M);
            this.f9253G = typedArray.getString(R$styleable.FqHjProgress_fq_hj_inner_bottom_text);
        }
        this.f9252F = typedArray.getDimension(R$styleable.FqHjProgress_fq_hj_inner_bottom_text_size, this.f9261O);
        this.f9279r = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_inner_bottom_text_color, this.f9259M);
        this.f9253G = typedArray.getString(R$styleable.FqHjProgress_fq_hj_inner_bottom_text);
        this.f9286y = typedArray.getInt(R$styleable.FqHjProgress_fq_hj_circle_starting_degree, 90);
        this.f9248B = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_background_color, 0);
    }

    /* renamed from: a */
    public final int m13418a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int i2 = this.f9262P;
        return mode == Integer.MIN_VALUE ? Math.min(i2, size) : i2;
    }
}
