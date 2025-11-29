package com.scwang.smartrefresh.layout.header;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.p416ut.device.AidConstants;
import com.scwang.smartrefresh.layout.C3788a;
import com.scwang.smartrefresh.layout.p392a.RefreshHeader;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p393b.RefreshState;
import com.scwang.smartrefresh.layout.p393b.SpinnerStyle;
import com.scwang.smartrefresh.layout.p395d.InternalAbstract;
import com.scwang.smartrefresh.layout.p397f.DensityUtil;
import com.tencent.imsdk.TIMGroupMemberRoleType;
import com.tencent.imsdk.TIMImageElem;
import com.tencent.openqq.protocol.imsdk.im_common;

/* renamed from: com.scwang.smartrefresh.layout.header.a */
/* loaded from: classes.dex */
public class BezierRadarHeader extends InternalAbstract implements RefreshHeader {

    /* renamed from: a */
    protected int f17807a;

    /* renamed from: b */
    protected int f17808b;

    /* renamed from: c */
    protected boolean f17809c;

    /* renamed from: d */
    protected boolean f17810d;

    /* renamed from: e */
    protected boolean f17811e;

    /* renamed from: f */
    protected boolean f17812f;

    /* renamed from: g */
    protected Path f17813g;

    /* renamed from: h */
    protected Paint f17814h;

    /* renamed from: i */
    protected int f17815i;

    /* renamed from: j */
    protected int f17816j;

    /* renamed from: k */
    protected int f17817k;

    /* renamed from: l */
    protected float f17818l;

    /* renamed from: m */
    protected float f17819m;

    /* renamed from: n */
    protected float f17820n;

    /* renamed from: o */
    protected float f17821o;

    /* renamed from: p */
    protected int f17822p;

    /* renamed from: q */
    protected float f17823q;

    /* renamed from: r */
    protected float f17824r;

    /* renamed from: s */
    protected float f17825s;

    /* renamed from: t */
    protected Animator f17826t;

    /* renamed from: u */
    protected RectF f17827u;

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f17812f = false;
        this.f17817k = -1;
        this.f17822p = 0;
        this.f17823q = 0.0f;
        this.f17824r = 0.0f;
        this.f17825s = 0.0f;
        this.f17827u = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f17742w = SpinnerStyle.Scale;
        DensityUtil bVar = new DensityUtil();
        this.f17813g = new Path();
        this.f17814h = new Paint();
        this.f17814h.setAntiAlias(true);
        this.f17820n = bVar.m6488b(7.0f);
        this.f17823q = bVar.m6488b(20.0f);
        this.f17824r = bVar.m6488b(7.0f);
        this.f17814h.setStrokeWidth(bVar.m6488b(3.0f));
        setMinimumHeight(bVar.m6488b(100.0f));
        if (isInEditMode()) {
            this.f17815i = AidConstants.EVENT_REQUEST_STARTED;
            this.f17825s = 1.0f;
            this.f17822p = im_common.WPA_QZONE;
        } else {
            this.f17825s = 0.0f;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3788a.C3790b.BezierRadarHeader);
        this.f17812f = obtainStyledAttributes.getBoolean(C3788a.C3790b.BezierRadarHeader_srlEnableHorizontalDrag, this.f17812f);
        m6457b(obtainStyledAttributes.getColor(C3788a.C3790b.BezierRadarHeader_srlAccentColor, -1));
        m6464a(obtainStyledAttributes.getColor(C3788a.C3790b.BezierRadarHeader_srlPrimaryColor, -14540254));
        this.f17810d = obtainStyledAttributes.hasValue(C3788a.C3790b.BezierRadarHeader_srlAccentColor);
        this.f17809c = obtainStyledAttributes.hasValue(C3788a.C3790b.BezierRadarHeader_srlPrimaryColor);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.f17826t;
        if (animator != null) {
            animator.removeAllListeners();
            this.f17826t.end();
            this.f17826t = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        m6463a(canvas, width);
        m6462a(canvas, width, height);
        m6456b(canvas, width, height);
        m6455c(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    /* renamed from: a */
    protected void m6463a(Canvas canvas, int i) {
        int i2;
        this.f17813g.reset();
        this.f17813g.lineTo(0.0f, this.f17815i);
        Path path = this.f17813g;
        int i3 = this.f17817k;
        if (i3 < 0) {
            i3 = i / 2;
        }
        float f = i;
        path.quadTo(i3, this.f17816j + i2, f, this.f17815i);
        this.f17813g.lineTo(f, 0.0f);
        this.f17814h.setColor(this.f17808b);
        canvas.drawPath(this.f17813g, this.f17814h);
    }

    /* renamed from: a */
    protected void m6462a(Canvas canvas, int i, int i2) {
        float f = 0.0f;
        if (this.f17818l > 0.0f) {
            this.f17814h.setColor(this.f17807a);
            float a = DensityUtil.m6489a(i2);
            float f2 = i / 7;
            float f3 = this.f17819m;
            float f4 = 1.0f;
            float f5 = (f2 * f3) - (f3 > 1.0f ? ((f3 - 1.0f) * f2) / f3 : 0.0f);
            float f6 = i2;
            float f7 = this.f17819m;
            float f8 = 2.0f;
            if (f7 > 1.0f) {
                f = (((f7 - 1.0f) * f6) / 2.0f) / f7;
            }
            float f9 = f6 - f;
            int i3 = 0;
            while (i3 < 7) {
                float f10 = (i3 + f4) - 4.0f;
                this.f17814h.setAlpha((int) (this.f17818l * (f4 - ((Math.abs(f10) / 7.0f) * f8)) * 255.0f * (1.0d - (1.0d / Math.pow((a / 800.0d) + 1.0d, 15.0d)))));
                float f11 = this.f17820n * (1.0f - (1.0f / ((a / 10.0f) + 1.0f)));
                canvas.drawCircle(((i / 2) - (f11 / 2.0f)) + (f10 * f5), f9 / 2.0f, f11, this.f17814h);
                i3++;
                f4 = 1.0f;
                f8 = 2.0f;
            }
            this.f17814h.setAlpha(TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        }
    }

    /* renamed from: b */
    protected void m6456b(Canvas canvas, int i, int i2) {
        if (this.f17826t != null || isInEditMode()) {
            float f = this.f17823q;
            float f2 = this.f17825s;
            float f3 = f * f2;
            float f4 = this.f17824r * f2;
            this.f17814h.setColor(this.f17807a);
            this.f17814h.setStyle(Paint.Style.FILL);
            float f5 = i / 2;
            float f6 = i2 / 2;
            canvas.drawCircle(f5, f6, f3, this.f17814h);
            this.f17814h.setStyle(Paint.Style.STROKE);
            float f7 = f4 + f3;
            canvas.drawCircle(f5, f6, f7, this.f17814h);
            this.f17814h.setColor((this.f17808b & 16777215) | 1426063360);
            this.f17814h.setStyle(Paint.Style.FILL);
            this.f17827u.set(f5 - f3, f6 - f3, f5 + f3, f3 + f6);
            canvas.drawArc(this.f17827u, 270.0f, this.f17822p, true, this.f17814h);
            this.f17814h.setStyle(Paint.Style.STROKE);
            this.f17827u.set(f5 - f7, f6 - f7, f5 + f7, f6 + f7);
            canvas.drawArc(this.f17827u, 270.0f, this.f17822p, false, this.f17814h);
            this.f17814h.setStyle(Paint.Style.FILL);
        }
    }

    /* renamed from: c */
    protected void m6455c(Canvas canvas, int i, int i2) {
        if (this.f17821o > 0.0f) {
            this.f17814h.setColor(this.f17807a);
            canvas.drawCircle(i / 2, i2 / 2, this.f17821o, this.f17814h);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public void mo6458a(boolean z, float f, int i, int i2, int i3) {
        if (z || this.f17811e) {
            this.f17811e = true;
            this.f17815i = Math.min(i2, i);
            this.f17816j = (int) (Math.max(0, i - i2) * 1.9f);
            this.f17819m = f;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public void mo6461a(RefreshLayout iVar, int i, int i2) {
        this.f17815i = i;
        this.f17811e = false;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, SpatialRelationUtil.A_CIRCLE_DEGREE);
        ofInt.setDuration(720L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new C3797a((byte) 4));
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(decelerateInterpolator);
        ofFloat.addUpdateListener(new C3797a((byte) 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(decelerateInterpolator);
        ofFloat2.addUpdateListener(new C3797a((byte) 0));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2, ofInt);
        animatorSet.start();
        int i3 = this.f17816j;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(i3, 0, -((int) (i3 * 0.8f)), 0, -((int) (i3 * 0.4f)), 0);
        ofInt2.addUpdateListener(new C3797a((byte) 1));
        ofInt2.setInterpolator(decelerateInterpolator);
        ofInt2.setDuration(800L);
        ofInt2.start();
        this.f17826t = animatorSet;
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public int mo6459a(RefreshLayout iVar, boolean z) {
        Animator animator = this.f17826t;
        if (animator != null) {
            animator.removeAllListeners();
            this.f17826t.end();
            this.f17826t = null;
        }
        int width = getWidth();
        int height = getHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, (float) Math.sqrt((width * width) + (height * height)));
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener(new C3797a((byte) 3));
        ofFloat.start();
        return TIMGroupMemberRoleType.ROLE_TYPE_OWNER;
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p396e.OnStateChangedListener
    /* renamed from: a */
    public void mo6460a(RefreshLayout iVar, RefreshState bVar, RefreshState bVar2) {
        switch (bVar2) {
            case None:
            case PullDownToRefresh:
                this.f17818l = 1.0f;
                this.f17825s = 0.0f;
                this.f17821o = 0.0f;
                return;
            default:
                return;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0 && !this.f17809c) {
            m6464a(iArr[0]);
            this.f17809c = false;
        }
        if (iArr.length > 1 && !this.f17810d) {
            m6457b(iArr[1]);
            this.f17810d = false;
        }
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public boolean mo6466a() {
        return this.f17812f;
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public void mo6465a(float f, int i, int i2) {
        this.f17817k = i;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    /* renamed from: a */
    public BezierRadarHeader m6464a(int i) {
        this.f17808b = i;
        this.f17809c = true;
        return this;
    }

    /* renamed from: b */
    public BezierRadarHeader m6457b(int i) {
        this.f17807a = i;
        this.f17810d = true;
        return this;
    }

    /* compiled from: BezierRadarHeader.java */
    /* renamed from: com.scwang.smartrefresh.layout.header.a$a */
    /* loaded from: classes.dex */
    protected class C3797a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        byte f17829a;

        C3797a(byte b) {
            this.f17829a = b;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b = this.f17829a;
            if (b == 0) {
                BezierRadarHeader.this.f17825s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (1 == b) {
                if (BezierRadarHeader.this.f17811e) {
                    valueAnimator.cancel();
                    return;
                } else {
                    BezierRadarHeader.this.f17816j = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
                }
            } else if (2 == b) {
                BezierRadarHeader.this.f17818l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (3 == b) {
                BezierRadarHeader.this.f17821o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (4 == b) {
                BezierRadarHeader.this.f17822p = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }
}
