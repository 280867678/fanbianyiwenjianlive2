package tencent.p342k8;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p396m0.TextDirectionHeuristicsCompat;
import tencent.p458o0.ViewCompat;
import tencent.p466o8.CancelableFontCallback;
import tencent.p466o8.TextAppearance;
import tencent.p583s1.outline;
import tencent.p682v7.AnimationUtils;

/* renamed from: tencent.k8.a */
/* loaded from: classes.dex */
public final class CollapsingTextHelper {

    /* renamed from: A */
    public CancelableFontCallback f12619A;

    /* renamed from: B */
    public CharSequence f12620B;

    /* renamed from: C */
    public CharSequence f12621C;

    /* renamed from: D */
    public boolean f12622D;

    /* renamed from: F */
    public Bitmap f12624F;

    /* renamed from: G */
    public float f12625G;

    /* renamed from: H */
    public float f12626H;

    /* renamed from: I */
    public int[] f12627I;

    /* renamed from: J */
    public boolean f12628J;

    /* renamed from: K */
    public final TextPaint f12629K;

    /* renamed from: L */
    public final TextPaint f12630L;

    /* renamed from: M */
    public TimeInterpolator f12631M;

    /* renamed from: N */
    public TimeInterpolator f12632N;

    /* renamed from: O */
    public float f12633O;

    /* renamed from: P */
    public float f12634P;

    /* renamed from: Q */
    public float f12635Q;

    /* renamed from: R */
    public ColorStateList f12636R;

    /* renamed from: S */
    public float f12637S;

    /* renamed from: T */
    public float f12638T;

    /* renamed from: U */
    public float f12639U;

    /* renamed from: V */
    public ColorStateList f12640V;

    /* renamed from: W */
    public float f12641W;

    /* renamed from: X */
    public float f12642X;

    /* renamed from: Y */
    public StaticLayout f12643Y;

    /* renamed from: Z */
    public float f12644Z;

    /* renamed from: a */
    public final View f12645a;

    /* renamed from: a0 */
    public float f12646a0;

    /* renamed from: b */
    public boolean f12647b;

    /* renamed from: b0 */
    public float f12648b0;

    /* renamed from: c */
    public float f12649c;

    /* renamed from: c0 */
    public CharSequence f12650c0;

    /* renamed from: d */
    public boolean f12651d;

    /* renamed from: e */
    public float f12653e;

    /* renamed from: f */
    public float f12655f;

    /* renamed from: g */
    public int f12657g;

    /* renamed from: o */
    public ColorStateList f12666o;

    /* renamed from: p */
    public ColorStateList f12667p;

    /* renamed from: q */
    public float f12668q;

    /* renamed from: r */
    public float f12669r;

    /* renamed from: s */
    public float f12670s;

    /* renamed from: t */
    public float f12671t;

    /* renamed from: u */
    public float f12672u;

    /* renamed from: v */
    public float f12673v;

    /* renamed from: w */
    public Typeface f12674w;

    /* renamed from: x */
    public Typeface f12675x;

    /* renamed from: y */
    public Typeface f12676y;

    /* renamed from: z */
    public CancelableFontCallback f12677z;

    /* renamed from: k */
    public int f12662k = 16;

    /* renamed from: l */
    public int f12663l = 16;

    /* renamed from: m */
    public float f12664m = 15.0f;

    /* renamed from: n */
    public float f12665n = 15.0f;

    /* renamed from: E */
    public boolean f12623E = true;

    /* renamed from: d0 */
    public int f12652d0 = 1;

    /* renamed from: e0 */
    public float f12654e0 = 0.0f;

    /* renamed from: f0 */
    public float f12656f0 = 1.0f;

    /* renamed from: g0 */
    public int f12658g0 = 1;

    /* renamed from: i */
    public final Rect f12660i = new Rect();

    /* renamed from: h */
    public final Rect f12659h = new Rect();

    /* renamed from: j */
    public final RectF f12661j = new RectF();

    /* compiled from: CollapsingTextHelper.java */
    /* renamed from: tencent.k8.a$a */
    /* loaded from: classes.dex */
    public class C2850a implements CancelableFontCallback.AbstractC4053a {
        public C2850a() {
        }

        @Override // tencent.p466o8.CancelableFontCallback.AbstractC4053a
        /* renamed from: a */
        public void mo5442a(Typeface typeface) {
            CollapsingTextHelper.this.m7426r(typeface);
        }
    }

    /* compiled from: CollapsingTextHelper.java */
    /* renamed from: tencent.k8.a$b */
    /* loaded from: classes.dex */
    public class C2851b implements CancelableFontCallback.AbstractC4053a {
        public C2851b() {
        }

        @Override // tencent.p466o8.CancelableFontCallback.AbstractC4053a
        /* renamed from: a */
        public void mo5442a(Typeface typeface) {
            CollapsingTextHelper.this.m7422v(typeface);
        }
    }

    public CollapsingTextHelper(View view) {
        this.f12645a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f12629K = textPaint;
        this.f12630L = new TextPaint(textPaint);
        float f = this.f12653e;
        this.f12655f = outline.m3639a(1.0f, f, 0.5f, f);
    }

    /* renamed from: a */
    public static int m7443a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), (int) ((Color.red(i2) * f) + (Color.red(i) * f2)), (int) ((Color.green(i2) * f) + (Color.green(i) * f2)), (int) ((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    /* renamed from: k */
    public static float m7433k(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return AnimationUtils.m2383a(f, f2, f3);
    }

    /* renamed from: n */
    public static boolean m7430n(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    /* renamed from: A */
    public void m7445A(Typeface typeface) {
        boolean z;
        CancelableFontCallback aVar = this.f12619A;
        boolean z2 = true;
        if (aVar != null) {
            aVar.f16188c = true;
        }
        if (this.f12674w != typeface) {
            this.f12674w = typeface;
            z = true;
        } else {
            z = false;
        }
        CancelableFontCallback aVar2 = this.f12677z;
        if (aVar2 != null) {
            aVar2.f16188c = true;
        }
        if (this.f12675x != typeface) {
            this.f12675x = typeface;
        } else {
            z2 = false;
        }
        if (z || z2) {
            m7431m(false);
        }
    }

    /* renamed from: B */
    public final boolean m7444B() {
        return this.f12652d0 > 1 && (!this.f12622D || this.f12651d);
    }

    /* renamed from: b */
    public float m7442b() {
        if (this.f12620B == null) {
            return 0.0f;
        }
        TextPaint textPaint = this.f12630L;
        textPaint.setTextSize(this.f12665n);
        textPaint.setTypeface(this.f12674w);
        textPaint.setLetterSpacing(this.f12641W);
        TextPaint textPaint2 = this.f12630L;
        CharSequence charSequence = this.f12620B;
        return textPaint2.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: c */
    public final boolean m7441c(CharSequence charSequence) {
        View view = this.f12645a;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        boolean z = true;
        if (view.getLayoutDirection() != 1) {
            z = false;
        }
        if (!this.f12623E) {
            return z;
        }
        return ((TextDirectionHeuristicsCompat.AbstractC3210c) (z ? TextDirectionHeuristicsCompat.f13629d : TextDirectionHeuristicsCompat.f13628c)).m7079b(charSequence, 0, charSequence.length());
    }

    /* renamed from: d */
    public final void m7440d(float f) {
        float f2;
        float f3;
        if (this.f12651d) {
            this.f12661j.set(f < this.f12655f ? this.f12659h : this.f12660i);
        } else {
            this.f12661j.left = m7433k(this.f12659h.left, this.f12660i.left, f, this.f12631M);
            this.f12661j.top = m7433k(this.f12668q, this.f12669r, f, this.f12631M);
            this.f12661j.right = m7433k(this.f12659h.right, this.f12660i.right, f, this.f12631M);
            this.f12661j.bottom = m7433k(this.f12659h.bottom, this.f12660i.bottom, f, this.f12631M);
        }
        if (!this.f12651d) {
            this.f12672u = m7433k(this.f12670s, this.f12671t, f, this.f12631M);
            this.f12673v = m7433k(this.f12668q, this.f12669r, f, this.f12631M);
            m7420x(m7433k(this.f12664m, this.f12665n, f, this.f12632N));
            f2 = f;
        } else if (f < this.f12655f) {
            this.f12672u = this.f12670s;
            this.f12673v = this.f12668q;
            m7420x(this.f12664m);
            f2 = 0.0f;
        } else {
            this.f12672u = this.f12671t;
            this.f12673v = this.f12669r - Math.max(0, this.f12657g);
            m7420x(this.f12665n);
            f2 = 1.0f;
        }
        TimeInterpolator timeInterpolator = AnimationUtils.f22476b;
        this.f12644Z = 1.0f - m7433k(0.0f, 1.0f, 1.0f - f, timeInterpolator);
        View view = this.f12645a;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        view.postInvalidateOnAnimation();
        this.f12646a0 = m7433k(1.0f, 0.0f, f, timeInterpolator);
        this.f12645a.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f12667p;
        ColorStateList colorStateList2 = this.f12666o;
        if (colorStateList != colorStateList2) {
            this.f12629K.setColor(m7443a(m7434j(colorStateList2), m7435i(), f2));
        } else {
            this.f12629K.setColor(m7435i());
        }
        float f4 = this.f12641W;
        float f5 = this.f12642X;
        if (f4 != f5) {
            this.f12629K.setLetterSpacing(m7433k(f5, f4, f, timeInterpolator));
        } else {
            this.f12629K.setLetterSpacing(f4);
        }
        this.f12629K.setShadowLayer(m7433k(this.f12637S, this.f12633O, f, null), m7433k(this.f12638T, this.f12634P, f, null), m7433k(this.f12639U, this.f12635Q, f, null), m7443a(m7434j(this.f12640V), m7434j(this.f12636R), f));
        if (this.f12651d) {
            float f6 = this.f12655f;
            if (f <= f6) {
                f3 = AnimationUtils.m2382b(1.0f, 0.0f, this.f12653e, f6, f);
            } else {
                f3 = AnimationUtils.m2382b(0.0f, 1.0f, f6, 1.0f, f);
            }
            this.f12629K.setAlpha((int) (f3 * 255.0f));
        }
        this.f12645a.postInvalidateOnAnimation();
    }

    /* renamed from: e */
    public final void m7439e(float f, boolean z) {
        boolean z2;
        float f2;
        StaticLayout staticLayout;
        if (this.f12620B != null) {
            float width = this.f12660i.width();
            float width2 = this.f12659h.width();
            if (Math.abs(f - this.f12665n) < 0.001f) {
                f2 = this.f12665n;
                this.f12625G = 1.0f;
                Typeface typeface = this.f12676y;
                Typeface typeface2 = this.f12674w;
                if (typeface != typeface2) {
                    this.f12676y = typeface2;
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                float f3 = this.f12664m;
                Typeface typeface3 = this.f12676y;
                Typeface typeface4 = this.f12675x;
                if (typeface3 != typeface4) {
                    this.f12676y = typeface4;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (Math.abs(f - f3) < 0.001f) {
                    this.f12625G = 1.0f;
                } else {
                    this.f12625G = f / this.f12664m;
                }
                float f4 = this.f12665n / this.f12664m;
                width = (!z && width2 * f4 > width) ? Math.min(width / f4, width2) : width2;
                f2 = f3;
            }
            if (width > 0.0f) {
                z2 = this.f12626H != f2 || this.f12628J || z2;
                this.f12626H = f2;
                this.f12628J = false;
            }
            if (this.f12621C == null || z2) {
                this.f12629K.setTextSize(this.f12626H);
                this.f12629K.setTypeface(this.f12676y);
                this.f12629K.setLinearText(this.f12625G != 1.0f);
                this.f12622D = m7441c(this.f12620B);
                int i = m7444B() ? this.f12652d0 : 1;
                boolean z3 = this.f12622D;
                try {
                    CharSequence charSequence = this.f12620B;
                    TextPaint textPaint = this.f12629K;
                    int length = charSequence.length();
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    float f5 = this.f12654e0;
                    float f6 = this.f12656f0;
                    int i2 = this.f12658g0;
                    int max = Math.max(0, (int) width);
                    if (i == 1) {
                        charSequence = TextUtils.ellipsize(charSequence, textPaint, max, truncateAt);
                    }
                    int min = Math.min(charSequence.length(), length);
                    if (z3 && i == 1) {
                        alignment2 = Layout.Alignment.ALIGN_OPPOSITE;
                    }
                    StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, min, textPaint, max);
                    obtain.setAlignment(alignment2);
                    obtain.setIncludePad(false);
                    obtain.setTextDirection(z3 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
                    if (truncateAt != null) {
                        obtain.setEllipsize(truncateAt);
                    }
                    obtain.setMaxLines(i);
                    if (!(f5 == 0.0f && f6 == 1.0f)) {
                        obtain.setLineSpacing(f5, f6);
                    }
                    if (i > 1) {
                        obtain.setHyphenationFrequency(i2);
                    }
                    staticLayout = obtain.build();
                } catch (StaticLayoutBuilderCompat e) {
                    Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
                    staticLayout = null;
                }
                Objects.requireNonNull(staticLayout);
                this.f12643Y = staticLayout;
                this.f12621C = staticLayout.getText();
            }
        }
    }

    /* renamed from: f */
    public final void m7438f() {
        Bitmap bitmap = this.f12624F;
        if (bitmap != null) {
            bitmap.recycle();
            this.f12624F = null;
        }
    }

    /* renamed from: g */
    public void m7437g(Canvas canvas) {
        int save = canvas.save();
        if (this.f12621C != null && this.f12647b) {
            float lineStart = (this.f12672u + (this.f12652d0 > 1 ? this.f12643Y.getLineStart(0) : this.f12643Y.getLineLeft(0))) - (this.f12648b0 * 2.0f);
            this.f12629K.setTextSize(this.f12626H);
            float f = this.f12672u;
            float f2 = this.f12673v;
            float f3 = this.f12625G;
            if (f3 != 1.0f && !this.f12651d) {
                canvas.scale(f3, f3, f, f2);
            }
            if (!m7444B() || (this.f12651d && this.f12649c <= this.f12655f)) {
                canvas.translate(f, f2);
                this.f12643Y.draw(canvas);
            } else {
                int alpha = this.f12629K.getAlpha();
                canvas.translate(lineStart, f2);
                float f4 = alpha;
                this.f12629K.setAlpha((int) (this.f12646a0 * f4));
                this.f12643Y.draw(canvas);
                this.f12629K.setAlpha((int) (this.f12644Z * f4));
                int lineBaseline = this.f12643Y.getLineBaseline(0);
                CharSequence charSequence = this.f12650c0;
                float f5 = lineBaseline;
                canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f5, this.f12629K);
                if (!this.f12651d) {
                    String trim = this.f12650c0.toString().trim();
                    if (trim.endsWith("…")) {
                        trim = trim.substring(0, trim.length() - 1);
                    }
                    String str = trim;
                    this.f12629K.setAlpha(alpha);
                    canvas.drawText(str, 0, Math.min(this.f12643Y.getLineEnd(0), str.length()), 0.0f, f5, (Paint) this.f12629K);
                }
            }
            canvas.restoreToCount(save);
        }
    }

    /* renamed from: h */
    public float m7436h() {
        TextPaint textPaint = this.f12630L;
        textPaint.setTextSize(this.f12665n);
        textPaint.setTypeface(this.f12674w);
        textPaint.setLetterSpacing(this.f12641W);
        return -this.f12630L.ascent();
    }

    /* renamed from: i */
    public int m7435i() {
        return m7434j(this.f12667p);
    }

    /* renamed from: j */
    public final int m7434j(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f12627I;
        if (iArr != null) {
            return colorStateList.getColorForState(iArr, 0);
        }
        return colorStateList.getDefaultColor();
    }

    /* renamed from: l */
    public void m7432l() {
        this.f12647b = this.f12660i.width() > 0 && this.f12660i.height() > 0 && this.f12659h.width() > 0 && this.f12659h.height() > 0;
    }

    /* renamed from: m */
    public void m7431m(boolean z) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if ((this.f12645a.getHeight() > 0 && this.f12645a.getWidth() > 0) || z) {
            float f = this.f12626H;
            m7439e(this.f12665n, z);
            CharSequence charSequence = this.f12621C;
            if (!(charSequence == null || (staticLayout2 = this.f12643Y) == null)) {
                this.f12650c0 = TextUtils.ellipsize(charSequence, this.f12629K, staticLayout2.getWidth(), TextUtils.TruncateAt.END);
            }
            CharSequence charSequence2 = this.f12650c0;
            float f2 = 0.0f;
            float measureText = charSequence2 != null ? this.f12629K.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
            int absoluteGravity = Gravity.getAbsoluteGravity(this.f12663l, this.f12622D ? 1 : 0);
            int i = absoluteGravity & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
            if (i == 48) {
                this.f12669r = this.f12660i.top;
            } else if (i != 80) {
                this.f12669r = this.f12660i.centerY() - ((this.f12629K.descent() - this.f12629K.ascent()) / 2.0f);
            } else {
                this.f12669r = this.f12629K.ascent() + this.f12660i.bottom;
            }
            int i2 = absoluteGravity & 8388615;
            if (i2 == 1) {
                this.f12671t = this.f12660i.centerX() - (measureText / 2.0f);
            } else if (i2 != 5) {
                this.f12671t = this.f12660i.left;
            } else {
                this.f12671t = this.f12660i.right - measureText;
            }
            m7439e(this.f12664m, z);
            float height = this.f12643Y != null ? staticLayout.getHeight() : 0.0f;
            CharSequence charSequence3 = this.f12621C;
            float measureText2 = charSequence3 != null ? this.f12629K.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
            StaticLayout staticLayout3 = this.f12643Y;
            if (staticLayout3 != null && this.f12652d0 > 1) {
                measureText2 = staticLayout3.getWidth();
            }
            StaticLayout staticLayout4 = this.f12643Y;
            if (staticLayout4 != null) {
                f2 = this.f12652d0 > 1 ? staticLayout4.getLineStart(0) : staticLayout4.getLineLeft(0);
            }
            this.f12648b0 = f2;
            int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f12662k, this.f12622D ? 1 : 0);
            int i3 = absoluteGravity2 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
            if (i3 == 48) {
                this.f12668q = this.f12659h.top;
            } else if (i3 != 80) {
                this.f12668q = this.f12659h.centerY() - (height / 2.0f);
            } else {
                this.f12668q = this.f12629K.descent() + (this.f12659h.bottom - height);
            }
            int i4 = absoluteGravity2 & 8388615;
            if (i4 == 1) {
                this.f12670s = this.f12659h.centerX() - (measureText2 / 2.0f);
            } else if (i4 != 5) {
                this.f12670s = this.f12659h.left;
            } else {
                this.f12670s = this.f12659h.right - measureText2;
            }
            m7438f();
            m7420x(f);
            m7440d(this.f12649c);
        }
    }

    /* renamed from: o */
    public void m7429o(int i) {
        TextAppearance bVar = new TextAppearance(this.f12645a.getContext(), i);
        ColorStateList colorStateList = bVar.f16189a;
        if (colorStateList != null) {
            this.f12667p = colorStateList;
        }
        float f = bVar.f16199k;
        if (f != 0.0f) {
            this.f12665n = f;
        }
        ColorStateList colorStateList2 = bVar.f16190b;
        if (colorStateList2 != null) {
            this.f12636R = colorStateList2;
        }
        this.f12634P = bVar.f16194f;
        this.f12635Q = bVar.f16195g;
        this.f12633O = bVar.f16196h;
        this.f12641W = bVar.f16198j;
        CancelableFontCallback aVar = this.f12619A;
        if (aVar != null) {
            aVar.f16188c = true;
        }
        C2850a aVar2 = new C2850a();
        bVar.m5441a();
        this.f12619A = new CancelableFontCallback(aVar2, bVar.f16202n);
        bVar.m5439c(this.f12645a.getContext(), this.f12619A);
        m7431m(false);
    }

    /* renamed from: p */
    public void m7428p(ColorStateList colorStateList) {
        if (this.f12667p != colorStateList) {
            this.f12667p = colorStateList;
            m7431m(false);
        }
    }

    /* renamed from: q */
    public void m7427q(int i) {
        if (this.f12663l != i) {
            this.f12663l = i;
            m7431m(false);
        }
    }

    /* renamed from: r */
    public void m7426r(Typeface typeface) {
        CancelableFontCallback aVar = this.f12619A;
        boolean z = true;
        if (aVar != null) {
            aVar.f16188c = true;
        }
        if (this.f12674w != typeface) {
            this.f12674w = typeface;
        } else {
            z = false;
        }
        if (z) {
            m7431m(false);
        }
    }

    /* renamed from: s */
    public void m7425s(int i) {
        TextAppearance bVar = new TextAppearance(this.f12645a.getContext(), i);
        ColorStateList colorStateList = bVar.f16189a;
        if (colorStateList != null) {
            this.f12666o = colorStateList;
        }
        float f = bVar.f16199k;
        if (f != 0.0f) {
            this.f12664m = f;
        }
        ColorStateList colorStateList2 = bVar.f16190b;
        if (colorStateList2 != null) {
            this.f12640V = colorStateList2;
        }
        this.f12638T = bVar.f16194f;
        this.f12639U = bVar.f16195g;
        this.f12637S = bVar.f16196h;
        this.f12642X = bVar.f16198j;
        CancelableFontCallback aVar = this.f12677z;
        if (aVar != null) {
            aVar.f16188c = true;
        }
        C2851b bVar2 = new C2851b();
        bVar.m5441a();
        this.f12677z = new CancelableFontCallback(bVar2, bVar.f16202n);
        bVar.m5439c(this.f12645a.getContext(), this.f12677z);
        m7431m(false);
    }

    /* renamed from: t */
    public void m7424t(ColorStateList colorStateList) {
        if (this.f12666o != colorStateList) {
            this.f12666o = colorStateList;
            m7431m(false);
        }
    }

    /* renamed from: u */
    public void m7423u(int i) {
        if (this.f12662k != i) {
            this.f12662k = i;
            m7431m(false);
        }
    }

    /* renamed from: v */
    public void m7422v(Typeface typeface) {
        CancelableFontCallback aVar = this.f12677z;
        boolean z = true;
        if (aVar != null) {
            aVar.f16188c = true;
        }
        if (this.f12675x != typeface) {
            this.f12675x = typeface;
        } else {
            z = false;
        }
        if (z) {
            m7431m(false);
        }
    }

    /* renamed from: w */
    public void m7421w(float f) {
        float g = AppOpsManagerCompat.m9001g(f, 0.0f, 1.0f);
        if (g != this.f12649c) {
            this.f12649c = g;
            m7440d(g);
        }
    }

    /* renamed from: x */
    public final void m7420x(float f) {
        m7439e(f, false);
        View view = this.f12645a;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        view.postInvalidateOnAnimation();
    }

    /* renamed from: y */
    public final boolean m7419y(int[] iArr) {
        ColorStateList colorStateList;
        this.f12627I = iArr;
        ColorStateList colorStateList2 = this.f12667p;
        if (!((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f12666o) != null && colorStateList.isStateful()))) {
            return false;
        }
        m7431m(false);
        return true;
    }

    /* renamed from: z */
    public void m7418z(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f12620B, charSequence)) {
            this.f12620B = charSequence;
            this.f12621C = null;
            m7438f();
            m7431m(false);
        }
    }
}
