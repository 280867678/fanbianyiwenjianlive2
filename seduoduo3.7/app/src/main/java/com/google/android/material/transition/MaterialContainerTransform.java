package com.google.android.material.transition;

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
import androidx.transition.ArcMotion;
import androidx.transition.PathMotion;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.transition.TransitionUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class MaterialContainerTransform extends Transition {

    /* renamed from: K */
    public static final String f24066K = "MaterialContainerTransform";

    /* renamed from: L */
    public static final String[] f24067L = {"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};

    /* renamed from: M */
    public static final ProgressThresholdsGroup f24068M = new ProgressThresholdsGroup(new ProgressThresholds(0.0f, 0.25f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 0.75f));

    /* renamed from: N */
    public static final ProgressThresholdsGroup f24069N = new ProgressThresholdsGroup(new ProgressThresholds(0.6f, 0.9f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.3f, 0.9f));

    /* renamed from: O */
    public static final ProgressThresholdsGroup f24070O = new ProgressThresholdsGroup(new ProgressThresholds(0.1f, 0.4f), new ProgressThresholds(0.1f, 1.0f), new ProgressThresholds(0.1f, 1.0f), new ProgressThresholds(0.1f, 0.9f));

    /* renamed from: P */
    public static final ProgressThresholdsGroup f24071P = new ProgressThresholdsGroup(new ProgressThresholds(0.6f, 0.9f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.2f, 0.9f));

    /* renamed from: Q */
    public boolean f24072Q = false;

    /* renamed from: R */
    public boolean f24073R = false;

    /* renamed from: S */
    public boolean f24074S = false;

    /* renamed from: T */
    public boolean f24075T = false;
    @IdRes

    /* renamed from: U */
    public int f24076U = 16908290;
    @IdRes

    /* renamed from: V */
    public int f24077V = -1;
    @IdRes

    /* renamed from: W */
    public int f24078W = -1;
    @ColorInt

    /* renamed from: X */
    public int f24079X = 0;
    @ColorInt

    /* renamed from: Y */
    public int f24080Y = 0;
    @ColorInt

    /* renamed from: Z */
    public int f24081Z = 0;
    @ColorInt

    /* renamed from: aa */
    public int f24082aa = 1375731712;

    /* renamed from: ba */
    public int f24083ba = 0;

    /* renamed from: ca */
    public int f24084ca = 0;

    /* renamed from: da */
    public int f24085da = 0;
    @Nullable

    /* renamed from: ea */
    public View f24086ea;
    @Nullable

    /* renamed from: fa */
    public View f24087fa;
    @Nullable

    /* renamed from: ga */
    public ShapeAppearanceModel f24088ga;
    @Nullable

    /* renamed from: ha */
    public ShapeAppearanceModel f24089ha;
    @Nullable

    /* renamed from: ia */
    public ProgressThresholds f24090ia;
    @Nullable

    /* renamed from: ja */
    public ProgressThresholds f24091ja;
    @Nullable

    /* renamed from: ka */
    public ProgressThresholds f24092ka;
    @Nullable

    /* renamed from: la */
    public ProgressThresholds f24093la;

    /* renamed from: ma */
    public boolean f24094ma;

    /* renamed from: na */
    public float f24095na;

    /* renamed from: oa */
    public float f24096oa;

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
        public final float f24102a;

        /* renamed from: b */
        public final float f24103b;

        public ProgressThresholds(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
            this.f24102a = f;
            this.f24103b = f2;
        }

        /* renamed from: a */
        public float m19333a() {
            return this.f24103b;
        }

        /* renamed from: b */
        public float m19331b() {
            return this.f24102a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ProgressThresholdsGroup {
        @NonNull

        /* renamed from: a */
        public final ProgressThresholds f24104a;
        @NonNull

        /* renamed from: b */
        public final ProgressThresholds f24105b;
        @NonNull

        /* renamed from: c */
        public final ProgressThresholds f24106c;
        @NonNull

        /* renamed from: d */
        public final ProgressThresholds f24107d;

        public ProgressThresholdsGroup(@NonNull ProgressThresholds progressThresholds, @NonNull ProgressThresholds progressThresholds2, @NonNull ProgressThresholds progressThresholds3, @NonNull ProgressThresholds progressThresholds4) {
            this.f24104a = progressThresholds;
            this.f24105b = progressThresholds2;
            this.f24106c = progressThresholds3;
            this.f24107d = progressThresholds4;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TransitionDirection {
    }

    /* loaded from: classes.dex */
    private static final class TransitionDrawable extends Drawable {

        /* renamed from: A */
        public final ProgressThresholdsGroup f24108A;

        /* renamed from: B */
        public final FadeModeEvaluator f24109B;

        /* renamed from: C */
        public final FitModeEvaluator f24110C;

        /* renamed from: D */
        public final boolean f24111D;

        /* renamed from: E */
        public final Paint f24112E;

        /* renamed from: F */
        public final Path f24113F;

        /* renamed from: G */
        public FadeModeResult f24114G;

        /* renamed from: H */
        public FitModeResult f24115H;

        /* renamed from: I */
        public RectF f24116I;

        /* renamed from: J */
        public float f24117J;

        /* renamed from: K */
        public float f24118K;

        /* renamed from: L */
        public float f24119L;

        /* renamed from: a */
        public final View f24120a;

        /* renamed from: b */
        public final RectF f24121b;

        /* renamed from: c */
        public final ShapeAppearanceModel f24122c;

        /* renamed from: d */
        public final float f24123d;

        /* renamed from: e */
        public final View f24124e;

        /* renamed from: f */
        public final RectF f24125f;

        /* renamed from: g */
        public final ShapeAppearanceModel f24126g;

        /* renamed from: h */
        public final float f24127h;

        /* renamed from: i */
        public final Paint f24128i;

        /* renamed from: j */
        public final Paint f24129j;

        /* renamed from: k */
        public final Paint f24130k;

        /* renamed from: l */
        public final Paint f24131l;

        /* renamed from: m */
        public final Paint f24132m;

        /* renamed from: n */
        public final MaskEvaluator f24133n;

        /* renamed from: o */
        public final PathMeasure f24134o;

        /* renamed from: p */
        public final float f24135p;

        /* renamed from: q */
        public final float[] f24136q;

        /* renamed from: r */
        public final boolean f24137r;

        /* renamed from: s */
        public final float f24138s;

        /* renamed from: t */
        public final float f24139t;

        /* renamed from: u */
        public final boolean f24140u;

        /* renamed from: v */
        public final MaterialShapeDrawable f24141v;

        /* renamed from: w */
        public final RectF f24142w;

        /* renamed from: x */
        public final RectF f24143x;

        /* renamed from: y */
        public final RectF f24144y;

        /* renamed from: z */
        public final RectF f24145z;

        /* renamed from: c */
        public final void m19312c(Canvas canvas) {
            ShapeAppearanceModel a = this.f24133n.m19351a();
            if (a.m20127a(this.f24116I)) {
                float a2 = a.m20115k().mo20138a(this.f24116I);
                canvas.drawRoundRect(this.f24116I, a2, a2, this.f24131l);
                return;
            }
            canvas.drawPath(this.f24133n.m19348b(), this.f24131l);
        }

        /* renamed from: d */
        public final void m19311d(Canvas canvas) {
            m19323a(canvas, this.f24130k);
            Rect bounds = getBounds();
            RectF rectF = this.f24144y;
            TransitionUtils.m19281a(canvas, bounds, rectF.left, rectF.top, this.f24115H.f24056b, this.f24114G.f24035b, new TransitionUtils.CanvasOperation() { // from class: com.google.android.material.transition.MaterialContainerTransform.TransitionDrawable.2
                @Override // com.google.android.material.transition.TransitionUtils.CanvasOperation
                /* renamed from: a */
                public void mo19263a(Canvas canvas2) {
                    TransitionDrawable.this.f24124e.draw(canvas2);
                }
            });
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            if (this.f24132m.getAlpha() > 0) {
                canvas.drawRect(getBounds(), this.f24132m);
            }
            int save = this.f24111D ? canvas.save() : -1;
            if (this.f24140u && this.f24117J > 0.0f) {
                m19324a(canvas);
            }
            this.f24133n.m19349a(canvas);
            m19323a(canvas, this.f24128i);
            if (this.f24114G.f24036c) {
                m19310e(canvas);
                m19311d(canvas);
            } else {
                m19311d(canvas);
                m19310e(canvas);
            }
            if (this.f24111D) {
                canvas.restoreToCount(save);
                m19321a(canvas, this.f24142w, this.f24113F, -65281);
                m19322a(canvas, this.f24143x, -256);
                m19322a(canvas, this.f24142w, -16711936);
                m19322a(canvas, this.f24145z, -16711681);
                m19322a(canvas, this.f24144y, -16776961);
            }
        }

        /* renamed from: e */
        public final void m19310e(Canvas canvas) {
            m19323a(canvas, this.f24129j);
            Rect bounds = getBounds();
            RectF rectF = this.f24142w;
            TransitionUtils.m19281a(canvas, bounds, rectF.left, rectF.top, this.f24115H.f24055a, this.f24114G.f24034a, new TransitionUtils.CanvasOperation() { // from class: com.google.android.material.transition.MaterialContainerTransform.TransitionDrawable.1
                @Override // com.google.android.material.transition.TransitionUtils.CanvasOperation
                /* renamed from: a */
                public void mo19263a(Canvas canvas2) {
                    TransitionDrawable.this.f24120a.draw(canvas2);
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
            this.f24128i = new Paint();
            this.f24129j = new Paint();
            this.f24130k = new Paint();
            this.f24131l = new Paint();
            this.f24132m = new Paint();
            this.f24133n = new MaskEvaluator();
            this.f24136q = new float[2];
            this.f24141v = new MaterialShapeDrawable();
            this.f24112E = new Paint();
            this.f24113F = new Path();
            this.f24120a = view;
            this.f24121b = rectF;
            this.f24122c = shapeAppearanceModel;
            this.f24123d = f;
            this.f24124e = view2;
            this.f24125f = rectF2;
            this.f24126g = shapeAppearanceModel2;
            this.f24127h = f2;
            this.f24137r = z;
            this.f24140u = z2;
            this.f24109B = fadeModeEvaluator;
            this.f24110C = fitModeEvaluator;
            this.f24108A = progressThresholdsGroup;
            this.f24111D = z3;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            this.f24138s = displayMetrics.widthPixels;
            this.f24139t = displayMetrics.heightPixels;
            this.f24128i.setColor(i);
            this.f24129j.setColor(i2);
            this.f24130k.setColor(i3);
            this.f24141v.m20200a(ColorStateList.valueOf(0));
            this.f24141v.m20172d(2);
            this.f24141v.m20188a(false);
            this.f24141v.m20184b(-7829368);
            this.f24142w = new RectF(rectF);
            this.f24143x = new RectF(this.f24142w);
            this.f24144y = new RectF(this.f24142w);
            this.f24145z = new RectF(this.f24144y);
            PointF a = m19320a(rectF);
            PointF a2 = m19320a(rectF2);
            this.f24134o = new PathMeasure(pathMotion.mo19347a(a.x, a.y, a2.x, a2.y), false);
            this.f24135p = this.f24134o.getLength();
            this.f24136q[0] = rectF.centerX();
            this.f24136q[1] = rectF.top;
            this.f24132m.setStyle(Paint.Style.FILL);
            this.f24132m.setShader(TransitionUtils.m19285a(i4));
            this.f24112E.setStyle(Paint.Style.STROKE);
            this.f24112E.setStrokeWidth(10.0f);
            m19316b(0.0f);
        }

        /* renamed from: b */
        public final void m19315b(Canvas canvas) {
            MaterialShapeDrawable materialShapeDrawable = this.f24141v;
            RectF rectF = this.f24116I;
            materialShapeDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.f24141v.m20185b(this.f24117J);
            this.f24141v.m20168e((int) this.f24118K);
            this.f24141v.setShapeAppearanceModel(this.f24133n.m19351a());
            this.f24141v.draw(canvas);
        }

        /* renamed from: a */
        public final void m19324a(Canvas canvas) {
            canvas.save();
            canvas.clipPath(this.f24133n.m19348b(), Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                m19312c(canvas);
            } else {
                m19315b(canvas);
            }
            canvas.restore();
        }

        /* renamed from: b */
        public final void m19316b(float f) {
            float f2;
            float f3;
            this.f24119L = f;
            this.f24132m.setAlpha((int) (this.f24137r ? TransitionUtils.m19288a(0.0f, 255.0f, f) : TransitionUtils.m19288a(255.0f, 0.0f, f)));
            this.f24134o.getPosTan(this.f24135p * f, this.f24136q, null);
            float[] fArr = this.f24136q;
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
                this.f24134o.getPosTan(this.f24135p * f3, this.f24136q, null);
                float[] fArr2 = this.f24136q;
                f4 += (f4 - fArr2[0]) * f2;
                f5 += (f5 - fArr2[1]) * f2;
            }
            float f6 = f5;
            float f7 = f4;
            Float valueOf = Float.valueOf(this.f24108A.f24105b.f24102a);
            Preconditions.m39784a(valueOf);
            float floatValue = valueOf.floatValue();
            Float valueOf2 = Float.valueOf(this.f24108A.f24105b.f24103b);
            Preconditions.m39784a(valueOf2);
            this.f24115H = this.f24110C.mo19354a(f, floatValue, valueOf2.floatValue(), this.f24121b.width(), this.f24121b.height(), this.f24125f.width(), this.f24125f.height());
            RectF rectF = this.f24142w;
            FitModeResult fitModeResult = this.f24115H;
            float f8 = fitModeResult.f24057c;
            rectF.set(f7 - (f8 / 2.0f), f6, (f8 / 2.0f) + f7, fitModeResult.f24058d + f6);
            RectF rectF2 = this.f24144y;
            FitModeResult fitModeResult2 = this.f24115H;
            float f9 = fitModeResult2.f24059e;
            rectF2.set(f7 - (f9 / 2.0f), f6, f7 + (f9 / 2.0f), fitModeResult2.f24060f + f6);
            this.f24143x.set(this.f24142w);
            this.f24145z.set(this.f24144y);
            Float valueOf3 = Float.valueOf(this.f24108A.f24106c.f24102a);
            Preconditions.m39784a(valueOf3);
            float floatValue2 = valueOf3.floatValue();
            Float valueOf4 = Float.valueOf(this.f24108A.f24106c.f24103b);
            Preconditions.m39784a(valueOf4);
            float floatValue3 = valueOf4.floatValue();
            boolean a = this.f24110C.mo19352a(this.f24115H);
            RectF rectF3 = a ? this.f24143x : this.f24145z;
            float a2 = TransitionUtils.m19287a(0.0f, 1.0f, floatValue2, floatValue3, f);
            if (!a) {
                a2 = 1.0f - a2;
            }
            this.f24110C.mo19353a(rectF3, a2, this.f24115H);
            this.f24116I = new RectF(Math.min(this.f24143x.left, this.f24145z.left), Math.min(this.f24143x.top, this.f24145z.top), Math.max(this.f24143x.right, this.f24145z.right), Math.max(this.f24143x.bottom, this.f24145z.bottom));
            this.f24133n.m19350a(f, this.f24122c, this.f24126g, this.f24142w, this.f24143x, this.f24145z, this.f24108A.f24107d);
            this.f24117J = TransitionUtils.m19288a(this.f24123d, this.f24127h, f);
            float a3 = m19319a(this.f24116I, this.f24138s);
            float b = m19314b(this.f24116I, this.f24139t);
            float f10 = this.f24117J;
            this.f24118K = (int) (b * f10);
            this.f24131l.setShadowLayer(f10, (int) (a3 * f10), this.f24118K, 754974720);
            Float valueOf5 = Float.valueOf(this.f24108A.f24104a.f24102a);
            Preconditions.m39784a(valueOf5);
            float floatValue4 = valueOf5.floatValue();
            Float valueOf6 = Float.valueOf(this.f24108A.f24104a.f24103b);
            Preconditions.m39784a(valueOf6);
            this.f24114G = this.f24109B.mo19362a(f, floatValue4, valueOf6.floatValue(), 0.35f);
            if (this.f24129j.getColor() != 0) {
                this.f24129j.setAlpha(this.f24114G.f24034a);
            }
            if (this.f24130k.getColor() != 0) {
                this.f24130k.setAlpha(this.f24114G.f24035b);
            }
            invalidateSelf();
        }

        /* renamed from: a */
        public final void m19323a(Canvas canvas, Paint paint) {
            if (paint.getColor() != 0 && paint.getAlpha() > 0) {
                canvas.drawRect(getBounds(), paint);
            }
        }

        /* renamed from: a */
        public final void m19325a(float f) {
            if (this.f24119L != f) {
                m19316b(f);
            }
        }

        /* renamed from: a */
        public static PointF m19320a(RectF rectF) {
            return new PointF(rectF.centerX(), rectF.top);
        }

        /* renamed from: a */
        public static float m19319a(RectF rectF, float f) {
            return ((rectF.centerX() / (f / 2.0f)) - 1.0f) * 0.3f;
        }

        /* renamed from: a */
        public final void m19321a(Canvas canvas, RectF rectF, Path path, @ColorInt int i) {
            PointF a = m19320a(rectF);
            if (this.f24119L == 0.0f) {
                path.reset();
                path.moveTo(a.x, a.y);
                return;
            }
            path.lineTo(a.x, a.y);
            this.f24112E.setColor(i);
            canvas.drawPath(path, this.f24112E);
        }

        /* renamed from: a */
        public final void m19322a(Canvas canvas, RectF rectF, @ColorInt int i) {
            this.f24112E.setColor(i);
            canvas.drawRect(rectF, this.f24112E);
        }

        /* renamed from: b */
        public static float m19314b(RectF rectF, float f) {
            return (rectF.centerY() / f) * 1.5f;
        }
    }

    public MaterialContainerTransform() {
        boolean z = false;
        this.f24094ma = Build.VERSION.SDK_INT >= 28 ? true : z;
        this.f24095na = -1.0f;
        this.f24096oa = -1.0f;
    }

    /* renamed from: b */
    public final ProgressThresholdsGroup m19334b(boolean z) {
        PathMotion h = m36503h();
        if ((h instanceof ArcMotion) || (h instanceof MaterialArcMotion)) {
            return m19335a(z, f24070O, f24071P);
        }
        return m19335a(z, f24068M, f24069N);
    }

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        m19337a(transitionValues, this.f24086ea, this.f24077V, this.f24088ga);
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: p */
    public String[] mo7447p() {
        return f24067L;
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo19338a(@Nullable PathMotion pathMotion) {
        super.mo19338a(pathMotion);
        this.f24074S = true;
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        m19337a(transitionValues, this.f24087fa, this.f24078W, this.f24089ha);
    }

    /* renamed from: a */
    public static void m19337a(@NonNull TransitionValues transitionValues, @Nullable View view, @IdRes int i, @Nullable ShapeAppearanceModel shapeAppearanceModel) {
        if (i != -1) {
            transitionValues.f6136b = TransitionUtils.m19267b(transitionValues.f6136b, i);
        } else if (view != null) {
            transitionValues.f6136b = view;
        } else if (transitionValues.f6136b.getTag(C3162R.C3166id.mtrl_motion_snapshot_view) instanceof View) {
            transitionValues.f6136b.setTag(C3162R.C3166id.mtrl_motion_snapshot_view, null);
            transitionValues.f6136b = (View) transitionValues.f6136b.getTag(C3162R.C3166id.mtrl_motion_snapshot_view);
        }
        View view2 = transitionValues.f6136b;
        if (ViewCompat.m39666K(view2) || view2.getWidth() != 0 || view2.getHeight() != 0) {
            RectF b = view2.getParent() == null ? TransitionUtils.m19268b(view2) : TransitionUtils.m19278a(view2);
            transitionValues.f6135a.put("materialContainerTransition:bounds", b);
            transitionValues.f6135a.put("materialContainerTransition:shapeAppearance", m19341a(view2, b, shapeAppearanceModel));
        }
    }

    /* renamed from: a */
    public static ShapeAppearanceModel m19341a(@NonNull View view, @NonNull RectF rectF, @Nullable ShapeAppearanceModel shapeAppearanceModel) {
        return TransitionUtils.m19274a(m19339a(view, shapeAppearanceModel), rectF);
    }

    /* renamed from: a */
    public static ShapeAppearanceModel m19339a(@NonNull View view, @Nullable ShapeAppearanceModel shapeAppearanceModel) {
        if (shapeAppearanceModel != null) {
            return shapeAppearanceModel;
        }
        if (view.getTag(C3162R.C3166id.mtrl_motion_snapshot_view) instanceof ShapeAppearanceModel) {
            return (ShapeAppearanceModel) view.getTag(C3162R.C3166id.mtrl_motion_snapshot_view);
        }
        Context context = view.getContext();
        int a = m19344a(context);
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
    public static int m19344a(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{C3162R.attr.transitionShapeAppearance});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo7451a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        final View view;
        View view2;
        if (!(transitionValues == null || transitionValues2 == null)) {
            RectF rectF = (RectF) transitionValues.f6135a.get("materialContainerTransition:bounds");
            ShapeAppearanceModel shapeAppearanceModel = (ShapeAppearanceModel) transitionValues.f6135a.get("materialContainerTransition:shapeAppearance");
            if (rectF == null || shapeAppearanceModel == null) {
                Log.w(f24066K, "Skipping due to null start bounds. Ensure start view is laid out and measured.");
            } else {
                RectF rectF2 = (RectF) transitionValues2.f6135a.get("materialContainerTransition:bounds");
                ShapeAppearanceModel shapeAppearanceModel2 = (ShapeAppearanceModel) transitionValues2.f6135a.get("materialContainerTransition:shapeAppearance");
                if (rectF2 == null || shapeAppearanceModel2 == null) {
                    Log.w(f24066K, "Skipping due to null end bounds. Ensure end view is laid out and measured.");
                    return null;
                }
                final View view3 = transitionValues.f6136b;
                final View view4 = transitionValues2.f6136b;
                View view5 = view4.getParent() != null ? view4 : view3;
                if (this.f24076U == view5.getId()) {
                    view = (View) view5.getParent();
                    view2 = view5;
                } else {
                    view = TransitionUtils.m19277a(view5, this.f24076U);
                    view2 = null;
                }
                RectF a = TransitionUtils.m19278a(view);
                float f = -a.left;
                float f2 = -a.top;
                RectF a2 = m19340a(view, view2, f, f2);
                rectF.offset(f, f2);
                rectF2.offset(f, f2);
                boolean a3 = m19342a(rectF, rectF2);
                if (!this.f24075T) {
                    m19343a(view5.getContext(), a3);
                }
                final TransitionDrawable transitionDrawable = new TransitionDrawable(m36503h(), view3, rectF, shapeAppearanceModel, m19345a(this.f24095na, view3), view4, rectF2, shapeAppearanceModel2, m19345a(this.f24096oa, view4), this.f24079X, this.f24080Y, this.f24081Z, this.f24082aa, a3, this.f24094ma, FadeModeEvaluators.m19363a(this.f24084ca, a3), FitModeEvaluators.m19356a(this.f24085da, a3, rectF, rectF2), m19334b(a3), this.f24072Q);
                transitionDrawable.setBounds(Math.round(a2.left), Math.round(a2.top), Math.round(a2.right), Math.round(a2.bottom));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.transition.MaterialContainerTransform.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        transitionDrawable.m19325a(valueAnimator.getAnimatedFraction());
                    }
                });
                mo36481a(new TransitionListenerAdapter() { // from class: com.google.android.material.transition.MaterialContainerTransform.2
                    @Override // com.google.android.material.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    /* renamed from: b */
                    public void mo19290b(@NonNull Transition transition) {
                        ViewUtils.m20476c(view).mo20484a(transitionDrawable);
                        view3.setAlpha(0.0f);
                        view4.setAlpha(0.0f);
                    }

                    @Override // com.google.android.material.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    /* renamed from: d */
                    public void mo7452d(@NonNull Transition transition) {
                        MaterialContainerTransform.this.mo36476b(this);
                        if (!MaterialContainerTransform.this.f24073R) {
                            view3.setAlpha(1.0f);
                            view4.setAlpha(1.0f);
                            ViewUtils.m20476c(view).mo20483b(transitionDrawable);
                        }
                    }
                });
                return ofFloat;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m19343a(Context context, boolean z) {
        TransitionUtils.m19275a(this, context, C3162R.attr.motionEasingStandard, AnimationUtils.f22133b);
        TransitionUtils.m19276a(this, context, z ? C3162R.attr.motionDurationLong1 : C3162R.attr.motionDurationMedium2);
        if (!this.f24074S) {
            TransitionUtils.m19266b(this, context, C3162R.attr.motionPath);
        }
    }

    /* renamed from: a */
    public static float m19345a(float f, View view) {
        return f != -1.0f ? f : ViewCompat.m39596m(view);
    }

    /* renamed from: a */
    public static RectF m19340a(View view, @Nullable View view2, float f, float f2) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        }
        RectF a = TransitionUtils.m19278a(view2);
        a.offset(f, f2);
        return a;
    }

    /* renamed from: a */
    public final boolean m19342a(@NonNull RectF rectF, @NonNull RectF rectF2) {
        int i = this.f24083ba;
        if (i == 0) {
            return TransitionUtils.m19279a(rectF2) > TransitionUtils.m19279a(rectF);
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.f24083ba);
    }

    /* renamed from: a */
    public final ProgressThresholdsGroup m19335a(boolean z, ProgressThresholdsGroup progressThresholdsGroup, ProgressThresholdsGroup progressThresholdsGroup2) {
        if (!z) {
            progressThresholdsGroup = progressThresholdsGroup2;
        }
        return new ProgressThresholdsGroup((ProgressThresholds) TransitionUtils.m19271a(this.f24090ia, progressThresholdsGroup.f24104a), (ProgressThresholds) TransitionUtils.m19271a(this.f24091ja, progressThresholdsGroup.f24105b), (ProgressThresholds) TransitionUtils.m19271a(this.f24092ka, progressThresholdsGroup.f24106c), (ProgressThresholds) TransitionUtils.m19271a(this.f24093la, progressThresholdsGroup.f24107d));
    }
}
