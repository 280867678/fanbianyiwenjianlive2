package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.ArcMotion;
import android.transition.PathMotion;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.transition.platform.TransitionUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class MaterialContainerTransform extends Transition {

    /* renamed from: a */
    public static final String f24214a = "MaterialContainerTransform";

    /* renamed from: b */
    public static final String[] f24215b = {"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};

    /* renamed from: c */
    public static final ProgressThresholdsGroup f24216c = new ProgressThresholdsGroup(new ProgressThresholds(0.0f, 0.25f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 0.75f));

    /* renamed from: d */
    public static final ProgressThresholdsGroup f24217d = new ProgressThresholdsGroup(new ProgressThresholds(0.6f, 0.9f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.3f, 0.9f));

    /* renamed from: e */
    public static final ProgressThresholdsGroup f24218e = new ProgressThresholdsGroup(new ProgressThresholds(0.1f, 0.4f), new ProgressThresholds(0.1f, 1.0f), new ProgressThresholds(0.1f, 1.0f), new ProgressThresholds(0.1f, 0.9f));

    /* renamed from: f */
    public static final ProgressThresholdsGroup f24219f = new ProgressThresholdsGroup(new ProgressThresholds(0.6f, 0.9f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.2f, 0.9f));
    @Nullable

    /* renamed from: A */
    public ProgressThresholds f24220A;
    @Nullable

    /* renamed from: B */
    public ProgressThresholds f24221B;

    /* renamed from: C */
    public boolean f24222C;

    /* renamed from: D */
    public float f24223D;

    /* renamed from: E */
    public float f24224E;

    /* renamed from: g */
    public boolean f24225g = false;

    /* renamed from: h */
    public boolean f24226h = false;

    /* renamed from: i */
    public boolean f24227i = false;

    /* renamed from: j */
    public boolean f24228j = false;
    @IdRes

    /* renamed from: k */
    public int f24229k = 16908290;
    @IdRes

    /* renamed from: l */
    public int f24230l = -1;
    @IdRes

    /* renamed from: m */
    public int f24231m = -1;
    @ColorInt

    /* renamed from: n */
    public int f24232n = 0;
    @ColorInt

    /* renamed from: o */
    public int f24233o = 0;
    @ColorInt

    /* renamed from: p */
    public int f24234p = 0;
    @ColorInt

    /* renamed from: q */
    public int f24235q = 1375731712;

    /* renamed from: r */
    public int f24236r = 0;

    /* renamed from: s */
    public int f24237s = 0;

    /* renamed from: t */
    public int f24238t = 0;
    @Nullable

    /* renamed from: u */
    public View f24239u;
    @Nullable

    /* renamed from: v */
    public View f24240v;
    @Nullable

    /* renamed from: w */
    public ShapeAppearanceModel f24241w;
    @Nullable

    /* renamed from: x */
    public ShapeAppearanceModel f24242x;
    @Nullable

    /* renamed from: y */
    public ProgressThresholds f24243y;
    @Nullable

    /* renamed from: z */
    public ProgressThresholds f24244z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FadeMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FitMode {
    }

    /* loaded from: classes.dex */
    public static class ProgressThresholds {

        /* renamed from: a */
        public final float f24250a;

        /* renamed from: b */
        public final float f24251b;

        public ProgressThresholds(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
            this.f24250a = f;
            this.f24251b = f2;
        }

        /* renamed from: a */
        public float m19230a() {
            return this.f24251b;
        }

        /* renamed from: b */
        public float m19228b() {
            return this.f24250a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ProgressThresholdsGroup {
        @NonNull

        /* renamed from: a */
        public final ProgressThresholds f24252a;
        @NonNull

        /* renamed from: b */
        public final ProgressThresholds f24253b;
        @NonNull

        /* renamed from: c */
        public final ProgressThresholds f24254c;
        @NonNull

        /* renamed from: d */
        public final ProgressThresholds f24255d;

        public ProgressThresholdsGroup(@NonNull ProgressThresholds progressThresholds, @NonNull ProgressThresholds progressThresholds2, @NonNull ProgressThresholds progressThresholds3, @NonNull ProgressThresholds progressThresholds4) {
            this.f24252a = progressThresholds;
            this.f24253b = progressThresholds2;
            this.f24254c = progressThresholds3;
            this.f24255d = progressThresholds4;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TransitionDirection {
    }

    /* loaded from: classes.dex */
    private static final class TransitionDrawable extends Drawable {

        /* renamed from: A */
        public final ProgressThresholdsGroup f24256A;

        /* renamed from: B */
        public final FadeModeEvaluator f24257B;

        /* renamed from: C */
        public final FitModeEvaluator f24258C;

        /* renamed from: D */
        public final boolean f24259D;

        /* renamed from: E */
        public final Paint f24260E;

        /* renamed from: F */
        public final Path f24261F;

        /* renamed from: G */
        public FadeModeResult f24262G;

        /* renamed from: H */
        public FitModeResult f24263H;

        /* renamed from: I */
        public RectF f24264I;

        /* renamed from: J */
        public float f24265J;

        /* renamed from: K */
        public float f24266K;

        /* renamed from: L */
        public float f24267L;

        /* renamed from: a */
        public final View f24268a;

        /* renamed from: b */
        public final RectF f24269b;

        /* renamed from: c */
        public final ShapeAppearanceModel f24270c;

        /* renamed from: d */
        public final float f24271d;

        /* renamed from: e */
        public final View f24272e;

        /* renamed from: f */
        public final RectF f24273f;

        /* renamed from: g */
        public final ShapeAppearanceModel f24274g;

        /* renamed from: h */
        public final float f24275h;

        /* renamed from: i */
        public final Paint f24276i;

        /* renamed from: j */
        public final Paint f24277j;

        /* renamed from: k */
        public final Paint f24278k;

        /* renamed from: l */
        public final Paint f24279l;

        /* renamed from: m */
        public final Paint f24280m;

        /* renamed from: n */
        public final MaskEvaluator f24281n;

        /* renamed from: o */
        public final PathMeasure f24282o;

        /* renamed from: p */
        public final float f24283p;

        /* renamed from: q */
        public final float[] f24284q;

        /* renamed from: r */
        public final boolean f24285r;

        /* renamed from: s */
        public final float f24286s;

        /* renamed from: t */
        public final float f24287t;

        /* renamed from: u */
        public final boolean f24288u;

        /* renamed from: v */
        public final MaterialShapeDrawable f24289v;

        /* renamed from: w */
        public final RectF f24290w;

        /* renamed from: x */
        public final RectF f24291x;

        /* renamed from: y */
        public final RectF f24292y;

        /* renamed from: z */
        public final RectF f24293z;

        /* renamed from: c */
        public final void m19209c(Canvas canvas) {
            ShapeAppearanceModel a = this.f24281n.m19247a();
            if (a.m20127a(this.f24264I)) {
                float a2 = a.m20115k().mo20138a(this.f24264I);
                canvas.drawRoundRect(this.f24264I, a2, a2, this.f24279l);
                return;
            }
            canvas.drawPath(this.f24281n.m19244b(), this.f24279l);
        }

        /* renamed from: d */
        public final void m19208d(Canvas canvas) {
            m19220a(canvas, this.f24278k);
            Rect bounds = getBounds();
            RectF rectF = this.f24292y;
            TransitionUtils.m19170a(canvas, bounds, rectF.left, rectF.top, this.f24263H.f24204b, this.f24262G.f24183b, new TransitionUtils.CanvasOperation() { // from class: com.google.android.material.transition.platform.MaterialContainerTransform.TransitionDrawable.2
                @Override // com.google.android.material.transition.platform.TransitionUtils.CanvasOperation
                /* renamed from: a */
                public void mo19150a(Canvas canvas2) {
                    TransitionDrawable.this.f24272e.draw(canvas2);
                }
            });
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            if (this.f24280m.getAlpha() > 0) {
                canvas.drawRect(getBounds(), this.f24280m);
            }
            int save = this.f24259D ? canvas.save() : -1;
            if (this.f24288u && this.f24265J > 0.0f) {
                m19221a(canvas);
            }
            this.f24281n.m19245a(canvas);
            m19220a(canvas, this.f24276i);
            if (this.f24262G.f24184c) {
                m19207e(canvas);
                m19208d(canvas);
            } else {
                m19208d(canvas);
                m19207e(canvas);
            }
            if (this.f24259D) {
                canvas.restoreToCount(save);
                m19218a(canvas, this.f24290w, this.f24261F, -65281);
                m19219a(canvas, this.f24291x, -256);
                m19219a(canvas, this.f24290w, -16711936);
                m19219a(canvas, this.f24293z, -16711681);
                m19219a(canvas, this.f24292y, -16776961);
            }
        }

        /* renamed from: e */
        public final void m19207e(Canvas canvas) {
            m19220a(canvas, this.f24277j);
            Rect bounds = getBounds();
            RectF rectF = this.f24290w;
            TransitionUtils.m19170a(canvas, bounds, rectF.left, rectF.top, this.f24263H.f24203a, this.f24262G.f24182a, new TransitionUtils.CanvasOperation() { // from class: com.google.android.material.transition.platform.MaterialContainerTransform.TransitionDrawable.1
                @Override // com.google.android.material.transition.platform.TransitionUtils.CanvasOperation
                /* renamed from: a */
                public void mo19150a(Canvas canvas2) {
                    TransitionDrawable.this.f24268a.draw(canvas2);
                }
            });
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            throw new UnsupportedOperationException("Setting alpha on is not supported");
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
            throw new UnsupportedOperationException("Setting a color filter is not supported");
        }

        public TransitionDrawable(PathMotion pathMotion, View view, RectF rectF, ShapeAppearanceModel shapeAppearanceModel, float f, View view2, RectF rectF2, ShapeAppearanceModel shapeAppearanceModel2, float f2, @ColorInt int i, @ColorInt int i2, @ColorInt int i3, int i4, boolean z, boolean z2, FadeModeEvaluator fadeModeEvaluator, FitModeEvaluator fitModeEvaluator, ProgressThresholdsGroup progressThresholdsGroup, boolean z3) {
            this.f24276i = new Paint();
            this.f24277j = new Paint();
            this.f24278k = new Paint();
            this.f24279l = new Paint();
            this.f24280m = new Paint();
            this.f24281n = new MaskEvaluator();
            this.f24284q = new float[2];
            this.f24289v = new MaterialShapeDrawable();
            this.f24260E = new Paint();
            this.f24261F = new Path();
            this.f24268a = view;
            this.f24269b = rectF;
            this.f24270c = shapeAppearanceModel;
            this.f24271d = f;
            this.f24272e = view2;
            this.f24273f = rectF2;
            this.f24274g = shapeAppearanceModel2;
            this.f24275h = f2;
            this.f24285r = z;
            this.f24288u = z2;
            this.f24257B = fadeModeEvaluator;
            this.f24258C = fitModeEvaluator;
            this.f24256A = progressThresholdsGroup;
            this.f24259D = z3;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            this.f24286s = displayMetrics.widthPixels;
            this.f24287t = displayMetrics.heightPixels;
            this.f24276i.setColor(i);
            this.f24277j.setColor(i2);
            this.f24278k.setColor(i3);
            this.f24289v.m20200a(ColorStateList.valueOf(0));
            this.f24289v.m20172d(2);
            this.f24289v.m20188a(false);
            this.f24289v.m20184b(-7829368);
            this.f24290w = new RectF(rectF);
            this.f24291x = new RectF(this.f24290w);
            this.f24292y = new RectF(this.f24290w);
            this.f24293z = new RectF(this.f24292y);
            PointF a = m19217a(rectF);
            PointF a2 = m19217a(rectF2);
            this.f24282o = new PathMeasure(pathMotion.getPath(a.x, a.y, a2.x, a2.y), false);
            this.f24283p = this.f24282o.getLength();
            this.f24284q[0] = rectF.centerX();
            this.f24284q[1] = rectF.top;
            this.f24280m.setStyle(Paint.Style.FILL);
            this.f24280m.setShader(TransitionUtils.m19174a(i4));
            this.f24260E.setStyle(Paint.Style.STROKE);
            this.f24260E.setStrokeWidth(10.0f);
            m19213b(0.0f);
        }

        /* renamed from: b */
        public final void m19212b(Canvas canvas) {
            MaterialShapeDrawable materialShapeDrawable = this.f24289v;
            RectF rectF = this.f24264I;
            materialShapeDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.f24289v.m20185b(this.f24265J);
            this.f24289v.m20168e((int) this.f24266K);
            this.f24289v.setShapeAppearanceModel(this.f24281n.m19247a());
            this.f24289v.draw(canvas);
        }

        /* renamed from: a */
        public final void m19221a(Canvas canvas) {
            canvas.save();
            canvas.clipPath(this.f24281n.m19244b(), Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                m19209c(canvas);
            } else {
                m19212b(canvas);
            }
            canvas.restore();
        }

        /* renamed from: b */
        public final void m19213b(float f) {
            float f2;
            float f3;
            this.f24267L = f;
            this.f24280m.setAlpha((int) (this.f24285r ? TransitionUtils.m19177a(0.0f, 255.0f, f) : TransitionUtils.m19177a(255.0f, 0.0f, f)));
            this.f24282o.getPosTan(this.f24283p * f, this.f24284q, null);
            float[] fArr = this.f24284q;
            float f4 = fArr[0];
            float f5 = fArr[1];
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i > 0 || f < 0.0f) {
                if (i > 0) {
                    f3 = 0.99f;
                    f2 = (f - 1.0f) / 0.00999999f;
                } else {
                    f3 = 0.01f;
                    f2 = (f / 0.01f) * (-1.0f);
                }
                this.f24282o.getPosTan(this.f24283p * f3, this.f24284q, null);
                float[] fArr2 = this.f24284q;
                f4 += (f4 - fArr2[0]) * f2;
                f5 += (f5 - fArr2[1]) * f2;
            }
            float f6 = f5;
            float f7 = f4;
            Float valueOf = Float.valueOf(this.f24256A.f24253b.f24250a);
            Preconditions.m39784a(valueOf);
            float floatValue = valueOf.floatValue();
            Float valueOf2 = Float.valueOf(this.f24256A.f24253b.f24251b);
            Preconditions.m39784a(valueOf2);
            this.f24263H = this.f24258C.mo19250a(f, floatValue, valueOf2.floatValue(), this.f24269b.width(), this.f24269b.height(), this.f24273f.width(), this.f24273f.height());
            RectF rectF = this.f24290w;
            FitModeResult fitModeResult = this.f24263H;
            float f8 = fitModeResult.f24205c;
            rectF.set(f7 - (f8 / 2.0f), f6, (f8 / 2.0f) + f7, fitModeResult.f24206d + f6);
            RectF rectF2 = this.f24292y;
            FitModeResult fitModeResult2 = this.f24263H;
            float f9 = fitModeResult2.f24207e;
            rectF2.set(f7 - (f9 / 2.0f), f6, f7 + (f9 / 2.0f), fitModeResult2.f24208f + f6);
            this.f24291x.set(this.f24290w);
            this.f24293z.set(this.f24292y);
            Float valueOf3 = Float.valueOf(this.f24256A.f24254c.f24250a);
            Preconditions.m39784a(valueOf3);
            float floatValue2 = valueOf3.floatValue();
            Float valueOf4 = Float.valueOf(this.f24256A.f24254c.f24251b);
            Preconditions.m39784a(valueOf4);
            float floatValue3 = valueOf4.floatValue();
            boolean a = this.f24258C.mo19248a(this.f24263H);
            RectF rectF3 = a ? this.f24291x : this.f24293z;
            float a2 = TransitionUtils.m19176a(0.0f, 1.0f, floatValue2, floatValue3, f);
            if (!a) {
                a2 = 1.0f - a2;
            }
            this.f24258C.mo19249a(rectF3, a2, this.f24263H);
            this.f24264I = new RectF(Math.min(this.f24291x.left, this.f24293z.left), Math.min(this.f24291x.top, this.f24293z.top), Math.max(this.f24291x.right, this.f24293z.right), Math.max(this.f24291x.bottom, this.f24293z.bottom));
            this.f24281n.m19246a(f, this.f24270c, this.f24274g, this.f24290w, this.f24291x, this.f24293z, this.f24256A.f24255d);
            this.f24265J = TransitionUtils.m19177a(this.f24271d, this.f24275h, f);
            float a3 = m19216a(this.f24264I, this.f24286s);
            float b = m19211b(this.f24264I, this.f24287t);
            float f10 = this.f24265J;
            this.f24266K = (int) (b * f10);
            this.f24279l.setShadowLayer(f10, (int) (a3 * f10), this.f24266K, 754974720);
            Float valueOf5 = Float.valueOf(this.f24256A.f24252a.f24250a);
            Preconditions.m39784a(valueOf5);
            float floatValue4 = valueOf5.floatValue();
            Float valueOf6 = Float.valueOf(this.f24256A.f24252a.f24251b);
            Preconditions.m39784a(valueOf6);
            this.f24262G = this.f24257B.mo19258a(f, floatValue4, valueOf6.floatValue(), 0.35f);
            if (this.f24277j.getColor() != 0) {
                this.f24277j.setAlpha(this.f24262G.f24182a);
            }
            if (this.f24278k.getColor() != 0) {
                this.f24278k.setAlpha(this.f24262G.f24183b);
            }
            invalidateSelf();
        }

        /* renamed from: a */
        public final void m19220a(Canvas canvas, Paint paint) {
            if (paint.getColor() != 0 && paint.getAlpha() > 0) {
                canvas.drawRect(getBounds(), paint);
            }
        }

        /* renamed from: a */
        public final void m19222a(float f) {
            if (this.f24267L != f) {
                m19213b(f);
            }
        }

        /* renamed from: a */
        public static PointF m19217a(RectF rectF) {
            return new PointF(rectF.centerX(), rectF.top);
        }

        /* renamed from: a */
        public static float m19216a(RectF rectF, float f) {
            return ((rectF.centerX() / (f / 2.0f)) - 1.0f) * 0.3f;
        }

        /* renamed from: a */
        public final void m19218a(Canvas canvas, RectF rectF, Path path, @ColorInt int i) {
            PointF a = m19217a(rectF);
            if (this.f24267L == 0.0f) {
                path.reset();
                path.moveTo(a.x, a.y);
                return;
            }
            path.lineTo(a.x, a.y);
            this.f24260E.setColor(i);
            canvas.drawPath(path, this.f24260E);
        }

        /* renamed from: a */
        public final void m19219a(Canvas canvas, RectF rectF, @ColorInt int i) {
            this.f24260E.setColor(i);
            canvas.drawRect(rectF, this.f24260E);
        }

        /* renamed from: b */
        public static float m19211b(RectF rectF, float f) {
            return (rectF.centerY() / f) * 1.5f;
        }
    }

    public MaterialContainerTransform() {
        boolean z = false;
        this.f24222C = Build.VERSION.SDK_INT >= 28 ? true : z;
        this.f24223D = -1.0f;
        this.f24224E = -1.0f;
    }

    /* renamed from: b */
    public void m19231b(boolean z) {
        this.f24226h = z;
    }

    @Override // android.transition.Transition
    public void captureEndValues(@NonNull TransitionValues transitionValues) {
        m19238a(transitionValues, this.f24240v, this.f24231m, this.f24242x);
    }

    @Override // android.transition.Transition
    public void captureStartValues(@NonNull TransitionValues transitionValues) {
        m19238a(transitionValues, this.f24239u, this.f24230l, this.f24241w);
    }

    @Override // android.transition.Transition
    @Nullable
    public Animator createAnimator(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        final View view;
        View view2;
        if (!(transitionValues == null || transitionValues2 == null)) {
            RectF rectF = (RectF) transitionValues.values.get("materialContainerTransition:bounds");
            ShapeAppearanceModel shapeAppearanceModel = (ShapeAppearanceModel) transitionValues.values.get("materialContainerTransition:shapeAppearance");
            if (rectF == null || shapeAppearanceModel == null) {
                Log.w(f24214a, "Skipping due to null start bounds. Ensure start view is laid out and measured.");
            } else {
                RectF rectF2 = (RectF) transitionValues2.values.get("materialContainerTransition:bounds");
                ShapeAppearanceModel shapeAppearanceModel2 = (ShapeAppearanceModel) transitionValues2.values.get("materialContainerTransition:shapeAppearance");
                if (rectF2 == null || shapeAppearanceModel2 == null) {
                    Log.w(f24214a, "Skipping due to null end bounds. Ensure end view is laid out and measured.");
                    return null;
                }
                final View view3 = transitionValues.view;
                final View view4 = transitionValues2.view;
                View view5 = view4.getParent() != null ? view4 : view3;
                if (this.f24229k == view5.getId()) {
                    view = (View) view5.getParent();
                    view2 = view5;
                } else {
                    view = TransitionUtils.m19164a(view5, this.f24229k);
                    view2 = null;
                }
                RectF a = TransitionUtils.m19165a(view);
                float f = -a.left;
                float f2 = -a.top;
                RectF a2 = m19236a(view, view2, f, f2);
                rectF.offset(f, f2);
                rectF2.offset(f, f2);
                boolean a3 = m19239a(rectF, rectF2);
                if (!this.f24228j) {
                    m19240a(view5.getContext(), a3);
                }
                final TransitionDrawable transitionDrawable = new TransitionDrawable(getPathMotion(), view3, rectF, shapeAppearanceModel, m19242a(this.f24223D, view3), view4, rectF2, shapeAppearanceModel2, m19242a(this.f24224E, view4), this.f24232n, this.f24233o, this.f24234p, this.f24235q, a3, this.f24222C, FadeModeEvaluators.m19259a(this.f24237s, a3), FitModeEvaluators.m19252a(this.f24238t, a3, rectF, rectF2), m19233a(a3), this.f24225g);
                transitionDrawable.setBounds(Math.round(a2.left), Math.round(a2.top), Math.round(a2.right), Math.round(a2.bottom));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.transition.platform.MaterialContainerTransform.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        transitionDrawable.m19222a(valueAnimator.getAnimatedFraction());
                    }
                });
                addListener(new TransitionListenerAdapter() { // from class: com.google.android.material.transition.platform.MaterialContainerTransform.2
                    @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                    public void onTransitionEnd(@NonNull Transition transition) {
                        MaterialContainerTransform.this.removeListener(this);
                        if (!MaterialContainerTransform.this.f24226h) {
                            view3.setAlpha(1.0f);
                            view4.setAlpha(1.0f);
                            ViewUtils.m20476c(view).mo20483b(transitionDrawable);
                        }
                    }

                    @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                    public void onTransitionStart(@NonNull Transition transition) {
                        ViewUtils.m20476c(view).mo20484a(transitionDrawable);
                        view3.setAlpha(0.0f);
                        view4.setAlpha(0.0f);
                    }
                });
                return ofFloat;
            }
        }
        return null;
    }

    @Override // android.transition.Transition
    @Nullable
    public String[] getTransitionProperties() {
        return f24215b;
    }

    @Override // android.transition.Transition
    public void setPathMotion(@Nullable PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.f24227i = true;
    }

    /* renamed from: a */
    public static void m19238a(@NonNull TransitionValues transitionValues, @Nullable View view, @IdRes int i, @Nullable ShapeAppearanceModel shapeAppearanceModel) {
        if (i != -1) {
            transitionValues.view = TransitionUtils.m19155b(transitionValues.view, i);
        } else if (view != null) {
            transitionValues.view = view;
        } else if (transitionValues.view.getTag(C3162R.C3166id.mtrl_motion_snapshot_view) instanceof View) {
            transitionValues.view.setTag(C3162R.C3166id.mtrl_motion_snapshot_view, null);
            transitionValues.view = (View) transitionValues.view.getTag(C3162R.C3166id.mtrl_motion_snapshot_view);
        }
        View view2 = transitionValues.view;
        if (ViewCompat.m39666K(view2) || view2.getWidth() != 0 || view2.getHeight() != 0) {
            RectF b = view2.getParent() == null ? TransitionUtils.m19156b(view2) : TransitionUtils.m19165a(view2);
            transitionValues.values.put("materialContainerTransition:bounds", b);
            transitionValues.values.put("materialContainerTransition:shapeAppearance", m19237a(view2, b, shapeAppearanceModel));
        }
    }

    /* renamed from: a */
    public static ShapeAppearanceModel m19237a(@NonNull View view, @NonNull RectF rectF, @Nullable ShapeAppearanceModel shapeAppearanceModel) {
        return TransitionUtils.m19163a(m19235a(view, shapeAppearanceModel), rectF);
    }

    /* renamed from: a */
    public static ShapeAppearanceModel m19235a(@NonNull View view, @Nullable ShapeAppearanceModel shapeAppearanceModel) {
        if (shapeAppearanceModel != null) {
            return shapeAppearanceModel;
        }
        if (view.getTag(C3162R.C3166id.mtrl_motion_snapshot_view) instanceof ShapeAppearanceModel) {
            return (ShapeAppearanceModel) view.getTag(C3162R.C3166id.mtrl_motion_snapshot_view);
        }
        Context context = view.getContext();
        int a = m19241a(context);
        if (a != -1) {
            return ShapeAppearanceModel.m20134a(context, a, 0).m20111a();
        }
        if (view instanceof Shapeable) {
            return ((Shapeable) view).getShapeAppearanceModel();
        }
        return ShapeAppearanceModel.m20136a().m20111a();
    }

    @StyleRes
    /* renamed from: a */
    public static int m19241a(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{C3162R.attr.transitionShapeAppearance});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: a */
    public final void m19240a(Context context, boolean z) {
        TransitionUtils.m19166a(this, context, C3162R.attr.motionEasingStandard, AnimationUtils.f22133b);
        TransitionUtils.m19167a(this, context, z ? C3162R.attr.motionDurationLong1 : C3162R.attr.motionDurationMedium2);
        if (!this.f24227i) {
            TransitionUtils.m19157b(this, context, C3162R.attr.motionPath);
        }
    }

    /* renamed from: a */
    public static float m19242a(float f, View view) {
        return f != -1.0f ? f : ViewCompat.m39596m(view);
    }

    /* renamed from: a */
    public static RectF m19236a(View view, @Nullable View view2, float f, float f2) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        }
        RectF a = TransitionUtils.m19165a(view2);
        a.offset(f, f2);
        return a;
    }

    /* renamed from: a */
    public final boolean m19239a(@NonNull RectF rectF, @NonNull RectF rectF2) {
        int i = this.f24236r;
        if (i == 0) {
            return TransitionUtils.m19168a(rectF2) > TransitionUtils.m19168a(rectF);
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.f24236r);
    }

    /* renamed from: a */
    public final ProgressThresholdsGroup m19233a(boolean z) {
        PathMotion pathMotion = getPathMotion();
        if ((pathMotion instanceof ArcMotion) || (pathMotion instanceof MaterialArcMotion)) {
            return m19232a(z, f24218e, f24219f);
        }
        return m19232a(z, f24216c, f24217d);
    }

    /* renamed from: a */
    public final ProgressThresholdsGroup m19232a(boolean z, ProgressThresholdsGroup progressThresholdsGroup, ProgressThresholdsGroup progressThresholdsGroup2) {
        if (!z) {
            progressThresholdsGroup = progressThresholdsGroup2;
        }
        return new ProgressThresholdsGroup((ProgressThresholds) TransitionUtils.m19160a(this.f24243y, progressThresholdsGroup.f24252a), (ProgressThresholds) TransitionUtils.m19160a(this.f24244z, progressThresholdsGroup.f24253b), (ProgressThresholds) TransitionUtils.m19160a(this.f24220A, progressThresholdsGroup.f24254c), (ProgressThresholds) TransitionUtils.m19160a(this.f24221B, progressThresholdsGroup.f24255d));
    }
}
