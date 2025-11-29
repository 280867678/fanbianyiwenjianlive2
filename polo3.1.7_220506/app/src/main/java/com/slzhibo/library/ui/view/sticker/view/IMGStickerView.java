package com.slzhibo.library.ui.view.sticker.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import p067e.slzhibo.library.ui.view.sticker.core.sticker.IMGSticker;
import p067e.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerAdjustHelper;
import p067e.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerHelper;
import p067e.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerMoveHelper;
import p067e.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait;

/* renamed from: com.slzhibo.library.ui.view.sticker.view.IMGStickerView */
/* loaded from: classes2.dex */
public abstract class IMGStickerView extends ViewGroup implements IMGSticker, View.OnClickListener {

    /* renamed from: b */
    public View f8066b;

    /* renamed from: c */
    public float f8067c;

    /* renamed from: d */
    public int f8068d;

    /* renamed from: e */
    public IMGStickerMoveHelper f8069e;

    /* renamed from: f */
    public IMGStickerHelper<IMGStickerView> f8070f;

    /* renamed from: g */
    public ImageView f8071g;

    /* renamed from: h */
    public ImageView f8072h;

    /* renamed from: i */
    public Paint f8073i;

    /* renamed from: j */
    public Matrix f8074j;

    /* renamed from: k */
    public RectF f8075k;

    /* renamed from: l */
    public Rect f8076l;

    public IMGStickerView(Context context) {
        this(context, null, 0);
    }

    private ViewGroup.LayoutParams getAnchorLayoutParams() {
        return new ViewGroup.LayoutParams(38, 38);
    }

    private ViewGroup.LayoutParams getContentLayoutParams() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    /* renamed from: a */
    public abstract View mo14402a(Context context);

    /* renamed from: a */
    public void mo14403a() {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.IMGViewPortrait
    /* renamed from: a */
    public void mo2887a(float f) {
        setScale(getScale() * f);
    }

    /* renamed from: b */
    public void mo14400b(Context context) {
        setBackgroundColor(0);
        this.f8066b = mo14402a(context);
        addView(this.f8066b, getContentLayoutParams());
        this.f8071g = new ImageView(context);
        this.f8071g.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f8071g.setImageResource(R$drawable.fq_icons_fork_4);
        addView(this.f8071g, getAnchorLayoutParams());
        this.f8071g.setOnClickListener(this);
        this.f8072h = new ImageView(context);
        this.f8072h.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f8072h.setImageResource(R$drawable.fq_icon_scaling);
        addView(this.f8072h, getAnchorLayoutParams());
        new IMGStickerAdjustHelper(this, this.f8072h);
        this.f8070f = new IMGStickerHelper<>(this);
        this.f8069e = new IMGStickerMoveHelper(this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    public boolean dismiss() {
        return this.f8070f.dismiss();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (isShowing()) {
            canvas.drawRect(19.0f, 19.0f, getWidth() - 19, getHeight() - 19, this.f8073i);
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return isShowing() && super.drawChild(canvas, view, j);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    public RectF getFrame() {
        return this.f8070f.getFrame();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.IMGViewPortrait
    public float getScale() {
        return this.f8067c;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    public boolean isShowing() {
        return this.f8070f.isShowing();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f8071g) {
            m14401b();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isShowing() || motionEvent.getAction() != 0) {
            return isShowing() && super.onInterceptTouchEvent(motionEvent);
        }
        this.f8068d = 0;
        show();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f8075k.set(i, i2, i3, i4);
        if (getChildCount() != 0) {
            ImageView imageView = this.f8071g;
            imageView.layout(0, 0, imageView.getMeasuredWidth(), this.f8071g.getMeasuredHeight());
            ImageView imageView2 = this.f8072h;
            int i5 = i3 - i;
            int i6 = i4 - i2;
            imageView2.layout(i5 - imageView2.getMeasuredWidth(), i6 - this.f8072h.getMeasuredHeight(), i5, i6);
            int i7 = i5 >> 1;
            int i8 = i6 >> 1;
            int measuredWidth = this.f8066b.getMeasuredWidth() >> 1;
            int measuredHeight = this.f8066b.getMeasuredHeight() >> 1;
            this.f8066b.layout(i7 - measuredWidth, i8 - measuredHeight, i7 + measuredWidth, i8 + measuredHeight);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                childAt.measure(i, i2);
                i4 = Math.round(Math.max(i4, childAt.getMeasuredWidth() * childAt.getScaleX()));
                i3 = Math.round(Math.max(i3, childAt.getMeasuredHeight() * childAt.getScaleY()));
                i5 = ViewGroup.combineMeasuredStates(i5, childAt.getMeasuredState());
            }
        }
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(i4, getSuggestedMinimumWidth()), i, i5), ViewGroup.resolveSizeAndState(Math.max(i3, getSuggestedMinimumHeight()), i2, i5 << 16));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a = this.f8069e.m2861a(this, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f8068d++;
        } else if (actionMasked == 1 && this.f8068d > 1 && motionEvent.getEventTime() - motionEvent.getDownTime() < ViewConfiguration.getTapTimeout()) {
            mo14403a();
            return true;
        }
        return a || super.onTouchEvent(motionEvent);
    }

    public void setScale(float f) {
        if (f <= 1.2f && f >= 0.9f) {
            this.f8067c = f;
            float left = (getLeft() + getRight()) >> 1;
            float top = (getTop() + getBottom()) >> 1;
            this.f8075k.set(left, top, left, top);
            this.f8075k.inset(-(this.f8066b.getMeasuredWidth() >> 1), -(this.f8066b.getMeasuredHeight() >> 1));
            Matrix matrix = this.f8074j;
            float f2 = this.f8067c;
            matrix.setScale(f2, f2, this.f8075k.centerX(), this.f8075k.centerY());
            this.f8074j.mapRect(this.f8075k);
            this.f8075k.round(this.f8076l);
            this.f8066b.setScaleX(this.f8067c);
            this.f8066b.setScaleY(this.f8067c);
            Rect rect = this.f8076l;
            layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    public boolean show() {
        return this.f8070f.show();
    }

    public IMGStickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    /* renamed from: a */
    public void mo2860a(Canvas canvas) {
        canvas.translate(this.f8066b.getX(), this.f8066b.getY());
        this.f8066b.draw(canvas);
    }

    public IMGStickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8067c = 1.0f;
        this.f8068d = 0;
        this.f8074j = new Matrix();
        this.f8075k = new RectF();
        this.f8076l = new Rect();
        this.f8073i = new Paint(1);
        this.f8073i.setColor(-1);
        this.f8073i.setStyle(Paint.Style.STROKE);
        this.f8073i.setStrokeWidth(1.0f);
        mo14400b(context);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    /* renamed from: a */
    public void mo2859a(IMGStickerPortrait.AbstractC5789a aVar) {
        this.f8070f.mo2859a(aVar);
    }

    /* renamed from: b */
    public void m14401b() {
        this.f8070f.m2862a();
    }
}
