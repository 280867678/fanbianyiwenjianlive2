package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import android.text.style.MaskFilterSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ReplacementSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.text.style.UpdateAppearance;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class SpanUtils {

    /* renamed from: a */
    public static final int f12435a = 0;

    /* renamed from: b */
    public static final int f12436b = 1;

    /* renamed from: c */
    public static final int f12437c = 2;

    /* renamed from: d */
    public static final int f12438d = 3;

    /* renamed from: e */
    private static final int f12439e = -16777217;

    /* renamed from: f */
    private static final String f12440f = System.getProperty("line.separator");

    /* renamed from: A */
    private boolean f12441A;

    /* renamed from: B */
    private boolean f12442B;

    /* renamed from: C */
    private boolean f12443C;

    /* renamed from: D */
    private boolean f12444D;

    /* renamed from: E */
    private boolean f12445E;

    /* renamed from: F */
    private boolean f12446F;

    /* renamed from: G */
    private String f12447G;

    /* renamed from: H */
    private Typeface f12448H;

    /* renamed from: I */
    private Layout.Alignment f12449I;

    /* renamed from: J */
    private int f12450J;

    /* renamed from: K */
    private ClickableSpan f12451K;

    /* renamed from: L */
    private String f12452L;

    /* renamed from: M */
    private float f12453M;

    /* renamed from: N */
    private BlurMaskFilter.Blur f12454N;

    /* renamed from: O */
    private Shader f12455O;

    /* renamed from: P */
    private float f12456P;

    /* renamed from: Q */
    private float f12457Q;

    /* renamed from: R */
    private float f12458R;

    /* renamed from: S */
    private int f12459S;

    /* renamed from: T */
    private Object[] f12460T;

    /* renamed from: U */
    private Bitmap f12461U;

    /* renamed from: V */
    private Drawable f12462V;

    /* renamed from: W */
    private Uri f12463W;

    /* renamed from: X */
    private int f12464X;

    /* renamed from: Y */
    private int f12465Y;

    /* renamed from: Z */
    private int f12466Z;

    /* renamed from: aa */
    private int f12467aa;

    /* renamed from: ab */
    private C1902f f12468ab;

    /* renamed from: ac */
    private boolean f12469ac;

    /* renamed from: ad */
    private int f12470ad;

    /* renamed from: ae */
    private final int f12471ae;

    /* renamed from: af */
    private final int f12472af;

    /* renamed from: ag */
    private final int f12473ag;

    /* renamed from: g */
    private TextView f12474g;

    /* renamed from: h */
    private CharSequence f12475h;

    /* renamed from: i */
    private int f12476i;

    /* renamed from: j */
    private int f12477j;

    /* renamed from: k */
    private int f12478k;

    /* renamed from: l */
    private int f12479l;

    /* renamed from: m */
    private int f12480m;

    /* renamed from: n */
    private int f12481n;

    /* renamed from: o */
    private int f12482o;

    /* renamed from: p */
    private int f12483p;

    /* renamed from: q */
    private int f12484q;

    /* renamed from: r */
    private int f12485r;

    /* renamed from: s */
    private int f12486s;

    /* renamed from: t */
    private int f12487t;

    /* renamed from: u */
    private int f12488u;

    /* renamed from: v */
    private int f12489v;

    /* renamed from: w */
    private boolean f12490w;

    /* renamed from: x */
    private float f12491x;

    /* renamed from: y */
    private float f12492y;

    /* renamed from: z */
    private boolean f12493z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Align {
    }

    /* renamed from: a */
    public static SpanUtils m31161a(TextView textView) {
        return new SpanUtils(textView);
    }

    private SpanUtils(TextView textView) {
        this();
        this.f12474g = textView;
    }

    public SpanUtils() {
        this.f12471ae = 0;
        this.f12472af = 1;
        this.f12473ag = 2;
        this.f12468ab = new C1902f();
        this.f12475h = "";
        this.f12470ad = -1;
        m31132k();
    }

    /* renamed from: k */
    private void m31132k() {
        this.f12476i = 33;
        this.f12477j = f12439e;
        this.f12478k = f12439e;
        this.f12479l = -1;
        this.f12481n = f12439e;
        this.f12484q = -1;
        this.f12486s = f12439e;
        this.f12489v = -1;
        this.f12491x = -1.0f;
        this.f12492y = -1.0f;
        this.f12493z = false;
        this.f12441A = false;
        this.f12442B = false;
        this.f12443C = false;
        this.f12444D = false;
        this.f12445E = false;
        this.f12446F = false;
        this.f12447G = null;
        this.f12448H = null;
        this.f12449I = null;
        this.f12450J = -1;
        this.f12451K = null;
        this.f12452L = null;
        this.f12453M = -1.0f;
        this.f12455O = null;
        this.f12456P = -1.0f;
        this.f12460T = null;
        this.f12461U = null;
        this.f12462V = null;
        this.f12463W = null;
        this.f12464X = -1;
        this.f12466Z = -1;
    }

    /* renamed from: a */
    public SpanUtils m31176a(int i) {
        this.f12476i = i;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m31155b(@ColorInt int i) {
        this.f12477j = i;
        return this;
    }

    /* renamed from: c */
    public SpanUtils m31149c(@ColorInt int i) {
        this.f12478k = i;
        return this;
    }

    /* renamed from: d */
    public SpanUtils m31146d(@IntRange(from = 0) int i) {
        return m31175a(i, 2);
    }

    /* renamed from: a */
    public SpanUtils m31175a(@IntRange(from = 0) int i, int i2) {
        this.f12479l = i;
        this.f12480m = i2;
        return this;
    }

    /* renamed from: e */
    public SpanUtils m31143e(@ColorInt int i) {
        return m31174a(i, 2, 2);
    }

    /* renamed from: a */
    public SpanUtils m31174a(@ColorInt int i, @IntRange(from = 1) int i2, @IntRange(from = 0) int i3) {
        this.f12481n = i;
        this.f12482o = i2;
        this.f12483p = i3;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m31154b(@IntRange(from = 0) int i, @IntRange(from = 0) int i2) {
        this.f12484q = i;
        this.f12485r = i2;
        return this;
    }

    /* renamed from: f */
    public SpanUtils m31141f(@IntRange(from = 0) int i) {
        return m31153b(0, 3, i);
    }

    /* renamed from: b */
    public SpanUtils m31153b(@ColorInt int i, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3) {
        this.f12486s = i;
        this.f12487t = i2;
        this.f12488u = i3;
        return this;
    }

    /* renamed from: g */
    public SpanUtils m31139g(@IntRange(from = 0) int i) {
        return m31173a(i, false);
    }

    /* renamed from: a */
    public SpanUtils m31173a(@IntRange(from = 0) int i, boolean z) {
        this.f12489v = i;
        this.f12490w = z;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m31179a(float f) {
        this.f12491x = f;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m31156b(float f) {
        this.f12492y = f;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m31180a() {
        this.f12493z = true;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m31157b() {
        this.f12441A = true;
        return this;
    }

    /* renamed from: c */
    public SpanUtils m31150c() {
        this.f12442B = true;
        return this;
    }

    /* renamed from: d */
    public SpanUtils m31147d() {
        this.f12443C = true;
        return this;
    }

    /* renamed from: e */
    public SpanUtils m31144e() {
        this.f12444D = true;
        return this;
    }

    /* renamed from: f */
    public SpanUtils m31142f() {
        this.f12445E = true;
        return this;
    }

    /* renamed from: g */
    public SpanUtils m31140g() {
        this.f12446F = true;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m31159a(@NonNull String str) {
        if (str != null) {
            this.f12447G = str;
            return this;
        }
        throw new NullPointerException("Argument 'fontFamily' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31168a(@NonNull Typeface typeface) {
        if (typeface != null) {
            this.f12448H = typeface;
            return this;
        }
        throw new NullPointerException("Argument 'typeface' of type Typeface (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31163a(@NonNull Layout.Alignment alignment) {
        if (alignment != null) {
            this.f12449I = alignment;
            return this;
        }
        throw new NullPointerException("Argument 'alignment' of type Alignment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public SpanUtils m31137h(int i) {
        this.f12450J = i;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m31162a(@NonNull ClickableSpan clickableSpan) {
        if (clickableSpan != null) {
            TextView textView = this.f12474g;
            if (textView != null && textView.getMovementMethod() == null) {
                this.f12474g.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.f12451K = clickableSpan;
            return this;
        }
        throw new NullPointerException("Argument 'clickSpan' of type ClickableSpan (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31172a(@ColorInt final int i, final boolean z, final View.OnClickListener onClickListener) {
        TextView textView = this.f12474g;
        if (textView != null && textView.getMovementMethod() == null) {
            this.f12474g.setMovementMethod(LinkMovementMethod.getInstance());
        }
        this.f12451K = new ClickableSpan() { // from class: com.blankj.utilcode.util.SpanUtils.1
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NonNull TextPaint textPaint) {
                if (textPaint != null) {
                    textPaint.setColor(i);
                    textPaint.setUnderlineText(z);
                    return;
                }
                throw new NullPointerException("Argument 'paint' of type TextPaint (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(@NonNull View view) {
                if (view != null) {
                    View.OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(view);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("Argument 'widget' of type View (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        };
        return this;
    }

    /* renamed from: b */
    public SpanUtils m31151b(@NonNull String str) {
        if (str != null) {
            TextView textView = this.f12474g;
            if (textView != null && textView.getMovementMethod() == null) {
                this.f12474g.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.f12452L = str;
            return this;
        }
        throw new NullPointerException("Argument 'url' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31177a(@FloatRange(from = 0.0d, fromInclusive = false) float f, BlurMaskFilter.Blur blur) {
        this.f12453M = f;
        this.f12454N = blur;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m31169a(@NonNull Shader shader) {
        if (shader != null) {
            this.f12455O = shader;
            return this;
        }
        throw new NullPointerException("Argument 'shader' of type Shader (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31178a(@FloatRange(from = 0.0d, fromInclusive = false) float f, float f2, float f3, int i) {
        this.f12456P = f;
        this.f12457Q = f2;
        this.f12458R = f3;
        this.f12459S = i;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m31158a(@NonNull Object... objArr) {
        if (objArr != null) {
            if (objArr.length > 0) {
                this.f12460T = objArr;
            }
            return this;
        }
        throw new NullPointerException("Argument 'spans' of type Object[] (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31160a(@NonNull CharSequence charSequence) {
        if (charSequence != null) {
            m31131k(0);
            this.f12475h = charSequence;
            return this;
        }
        throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public SpanUtils m31138h() {
        m31131k(0);
        this.f12475h = f12440f;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m31152b(@NonNull CharSequence charSequence) {
        if (charSequence != null) {
            m31131k(0);
            this.f12475h = ((Object) charSequence) + f12440f;
            return this;
        }
        throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31171a(@NonNull Bitmap bitmap) {
        if (bitmap != null) {
            return m31170a(bitmap, 0);
        }
        throw new NullPointerException("Argument 'bitmap' of type Bitmap (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31170a(@NonNull Bitmap bitmap, int i) {
        if (bitmap != null) {
            m31131k(1);
            this.f12461U = bitmap;
            this.f12465Y = i;
            return this;
        }
        throw new NullPointerException("Argument 'bitmap' of type Bitmap (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31167a(@NonNull Drawable drawable) {
        if (drawable != null) {
            return m31166a(drawable, 0);
        }
        throw new NullPointerException("Argument 'drawable' of type Drawable (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31166a(@NonNull Drawable drawable, int i) {
        if (drawable != null) {
            m31131k(1);
            this.f12462V = drawable;
            this.f12465Y = i;
            return this;
        }
        throw new NullPointerException("Argument 'drawable' of type Drawable (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31165a(@NonNull Uri uri) {
        if (uri != null) {
            return m31164a(uri, 0);
        }
        throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m31164a(@NonNull Uri uri, int i) {
        if (uri != null) {
            m31131k(1);
            this.f12463W = uri;
            this.f12465Y = i;
            return this;
        }
        throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public SpanUtils m31135i(@DrawableRes int i) {
        return m31148c(i, 0);
    }

    /* renamed from: c */
    public SpanUtils m31148c(@DrawableRes int i, int i2) {
        m31131k(1);
        this.f12464X = i;
        this.f12465Y = i2;
        return this;
    }

    /* renamed from: j */
    public SpanUtils m31133j(@IntRange(from = 0) int i) {
        return m31145d(i, 0);
    }

    /* renamed from: d */
    public SpanUtils m31145d(@IntRange(from = 0) int i, @ColorInt int i2) {
        m31131k(2);
        this.f12466Z = i;
        this.f12467aa = i2;
        return this;
    }

    /* renamed from: k */
    private void m31131k(int i) {
        m31130l();
        this.f12470ad = i;
    }

    /* renamed from: i */
    public SpannableStringBuilder m31136i() {
        return this.f12468ab;
    }

    /* renamed from: j */
    public SpannableStringBuilder m31134j() {
        m31130l();
        TextView textView = this.f12474g;
        if (textView != null) {
            textView.setText(this.f12468ab);
        }
        this.f12469ac = true;
        return this.f12468ab;
    }

    /* renamed from: l */
    private void m31130l() {
        if (!this.f12469ac) {
            int i = this.f12470ad;
            if (i == 0) {
                m31129m();
            } else if (i == 1) {
                m31128n();
            } else if (i == 2) {
                m31127o();
            }
            m31132k();
        }
    }

    /* renamed from: m */
    private void m31129m() {
        if (this.f12475h.length() != 0) {
            int length = this.f12468ab.length();
            if (length == 0 && this.f12479l != -1) {
                this.f12468ab.append((CharSequence) Character.toString((char) 2)).append((CharSequence) "\n").setSpan(new AbsoluteSizeSpan(0), 0, 2, 33);
                length = 2;
            }
            this.f12468ab.append(this.f12475h);
            int length2 = this.f12468ab.length();
            int i = this.f12450J;
            if (i != -1) {
                this.f12468ab.setSpan(new C1906j(i), length, length2, this.f12476i);
            }
            int i2 = this.f12477j;
            if (i2 != f12439e) {
                this.f12468ab.setSpan(new ForegroundColorSpan(i2), length, length2, this.f12476i);
            }
            int i3 = this.f12478k;
            if (i3 != f12439e) {
                this.f12468ab.setSpan(new BackgroundColorSpan(i3), length, length2, this.f12476i);
            }
            int i4 = this.f12484q;
            if (i4 != -1) {
                this.f12468ab.setSpan(new LeadingMarginSpan.Standard(i4, this.f12485r), length, length2, this.f12476i);
            }
            int i5 = this.f12481n;
            if (i5 != f12439e) {
                this.f12468ab.setSpan(new C1901e(i5, this.f12482o, this.f12483p), length, length2, this.f12476i);
            }
            int i6 = this.f12486s;
            if (i6 != f12439e) {
                this.f12468ab.setSpan(new C1897a(i6, this.f12487t, this.f12488u), length, length2, this.f12476i);
            }
            int i7 = this.f12489v;
            if (i7 != -1) {
                this.f12468ab.setSpan(new AbsoluteSizeSpan(i7, this.f12490w), length, length2, this.f12476i);
            }
            float f = this.f12491x;
            if (f != -1.0f) {
                this.f12468ab.setSpan(new RelativeSizeSpan(f), length, length2, this.f12476i);
            }
            float f2 = this.f12492y;
            if (f2 != -1.0f) {
                this.f12468ab.setSpan(new ScaleXSpan(f2), length, length2, this.f12476i);
            }
            int i8 = this.f12479l;
            if (i8 != -1) {
                this.f12468ab.setSpan(new C1900d(i8, this.f12480m), length, length2, this.f12476i);
            }
            if (this.f12493z) {
                this.f12468ab.setSpan(new StrikethroughSpan(), length, length2, this.f12476i);
            }
            if (this.f12441A) {
                this.f12468ab.setSpan(new UnderlineSpan(), length, length2, this.f12476i);
            }
            if (this.f12442B) {
                this.f12468ab.setSpan(new SuperscriptSpan(), length, length2, this.f12476i);
            }
            if (this.f12443C) {
                this.f12468ab.setSpan(new SubscriptSpan(), length, length2, this.f12476i);
            }
            if (this.f12444D) {
                this.f12468ab.setSpan(new StyleSpan(1), length, length2, this.f12476i);
            }
            if (this.f12445E) {
                this.f12468ab.setSpan(new StyleSpan(2), length, length2, this.f12476i);
            }
            if (this.f12446F) {
                this.f12468ab.setSpan(new StyleSpan(3), length, length2, this.f12476i);
            }
            String str = this.f12447G;
            if (str != null) {
                this.f12468ab.setSpan(new TypefaceSpan(str), length, length2, this.f12476i);
            }
            Typeface typeface = this.f12448H;
            if (typeface != null) {
                this.f12468ab.setSpan(new CustomTypefaceSpan(typeface), length, length2, this.f12476i);
            }
            Layout.Alignment alignment = this.f12449I;
            if (alignment != null) {
                this.f12468ab.setSpan(new AlignmentSpan.Standard(alignment), length, length2, this.f12476i);
            }
            ClickableSpan clickableSpan = this.f12451K;
            if (clickableSpan != null) {
                this.f12468ab.setSpan(clickableSpan, length, length2, this.f12476i);
            }
            String str2 = this.f12452L;
            if (str2 != null) {
                this.f12468ab.setSpan(new URLSpan(str2), length, length2, this.f12476i);
            }
            float f3 = this.f12453M;
            if (f3 != -1.0f) {
                this.f12468ab.setSpan(new MaskFilterSpan(new BlurMaskFilter(f3, this.f12454N)), length, length2, this.f12476i);
            }
            Shader shader = this.f12455O;
            if (shader != null) {
                this.f12468ab.setSpan(new C1903g(shader), length, length2, this.f12476i);
            }
            float f4 = this.f12456P;
            if (f4 != -1.0f) {
                this.f12468ab.setSpan(new C1904h(f4, this.f12457Q, this.f12458R, this.f12459S), length, length2, this.f12476i);
            }
            Object[] objArr = this.f12460T;
            if (objArr != null) {
                for (Object obj : objArr) {
                    this.f12468ab.setSpan(obj, length, length2, this.f12476i);
                }
            }
        }
    }

    /* renamed from: n */
    private void m31128n() {
        int length = this.f12468ab.length();
        this.f12475h = "<img>";
        m31129m();
        int length2 = this.f12468ab.length();
        Bitmap bitmap = this.f12461U;
        if (bitmap != null) {
            this.f12468ab.setSpan(new C1899c(bitmap, this.f12465Y), length, length2, this.f12476i);
            return;
        }
        Drawable drawable = this.f12462V;
        if (drawable != null) {
            this.f12468ab.setSpan(new C1899c(drawable, this.f12465Y), length, length2, this.f12476i);
            return;
        }
        Uri uri = this.f12463W;
        if (uri != null) {
            this.f12468ab.setSpan(new C1899c(uri, this.f12465Y), length, length2, this.f12476i);
            return;
        }
        int i = this.f12464X;
        if (i != -1) {
            this.f12468ab.setSpan(new C1899c(i, this.f12465Y), length, length2, this.f12476i);
        }
    }

    /* renamed from: o */
    private void m31127o() {
        int length = this.f12468ab.length();
        this.f12475h = "< >";
        m31129m();
        this.f12468ab.setSpan(new C1905i(this.f12466Z, this.f12467aa), length, this.f12468ab.length(), this.f12476i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$j */
    /* loaded from: classes.dex */
    public static class C1906j extends ReplacementSpan {

        /* renamed from: a */
        static final int f12527a = 2;

        /* renamed from: b */
        static final int f12528b = 3;

        /* renamed from: c */
        final int f12529c;

        C1906j(int i) {
            this.f12529c = i;
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            if (paint != null) {
                return (int) paint.measureText(charSequence.subSequence(i, i2).toString());
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (paint != null) {
                CharSequence subSequence = charSequence.subSequence(i, i2);
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                canvas.drawText(subSequence.toString(), f, i4 - (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - ((i5 + i3) / 2)), paint);
            } else {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$d */
    /* loaded from: classes.dex */
    public static class C1900d implements LineHeightSpan {

        /* renamed from: a */
        static final int f12512a = 2;

        /* renamed from: b */
        static final int f12513b = 3;

        /* renamed from: d */
        static Paint.FontMetricsInt f12514d;

        /* renamed from: c */
        final int f12515c;

        /* renamed from: e */
        private final int f12516e;

        C1900d(int i, int i2) {
            this.f12516e = i;
            this.f12515c = i2;
        }

        @Override // android.text.style.LineHeightSpan
        public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
            Paint.FontMetricsInt fontMetricsInt2 = f12514d;
            if (fontMetricsInt2 == null) {
                f12514d = new Paint.FontMetricsInt();
                f12514d.top = fontMetricsInt.top;
                f12514d.ascent = fontMetricsInt.ascent;
                f12514d.descent = fontMetricsInt.descent;
                f12514d.bottom = fontMetricsInt.bottom;
                f12514d.leading = fontMetricsInt.leading;
            } else {
                fontMetricsInt.top = fontMetricsInt2.top;
                fontMetricsInt.ascent = f12514d.ascent;
                fontMetricsInt.descent = f12514d.descent;
                fontMetricsInt.bottom = f12514d.bottom;
                fontMetricsInt.leading = f12514d.leading;
            }
            int i5 = this.f12516e - (((fontMetricsInt.descent + i4) - fontMetricsInt.ascent) - i3);
            if (i5 > 0) {
                int i6 = this.f12515c;
                if (i6 == 3) {
                    fontMetricsInt.descent += i5;
                } else if (i6 == 2) {
                    int i7 = i5 / 2;
                    fontMetricsInt.descent += i7;
                    fontMetricsInt.ascent -= i7;
                } else {
                    fontMetricsInt.ascent -= i5;
                }
            }
            int i8 = this.f12516e - (((i4 + fontMetricsInt.bottom) - fontMetricsInt.top) - i3);
            if (i8 > 0) {
                int i9 = this.f12515c;
                if (i9 == 3) {
                    fontMetricsInt.bottom += i8;
                } else if (i9 == 2) {
                    int i10 = i8 / 2;
                    fontMetricsInt.bottom += i10;
                    fontMetricsInt.top -= i10;
                } else {
                    fontMetricsInt.top -= i8;
                }
            }
            if (i2 == ((Spanned) charSequence).getSpanEnd(this)) {
                f12514d = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$i */
    /* loaded from: classes.dex */
    public static class C1905i extends ReplacementSpan {

        /* renamed from: a */
        private final int f12525a;

        /* renamed from: b */
        private final Paint f12526b;

        private C1905i(int i) {
            this(i, 0);
        }

        private C1905i(int i, int i2) {
            this.f12526b = new Paint();
            this.f12525a = i;
            this.f12526b.setColor(i2);
            this.f12526b.setStyle(Paint.Style.FILL);
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            if (paint != null) {
                return this.f12525a;
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (paint != null) {
                canvas.drawRect(f, i3, f + this.f12525a, i5, this.f12526b);
            } else {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$e */
    /* loaded from: classes.dex */
    public static class C1901e implements LeadingMarginSpan {

        /* renamed from: a */
        private final int f12517a;

        /* renamed from: b */
        private final int f12518b;

        /* renamed from: c */
        private final int f12519c;

        private C1901e(int i, int i2, int i3) {
            this.f12517a = i;
            this.f12518b = i2;
            this.f12519c = i3;
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return this.f12518b + this.f12519c;
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
            Paint.Style style = paint.getStyle();
            int color = paint.getColor();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f12517a);
            canvas.drawRect(i, i3, i + (this.f12518b * i2), i5, paint);
            paint.setStyle(style);
            paint.setColor(color);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$a */
    /* loaded from: classes.dex */
    public static class C1897a implements LeadingMarginSpan {

        /* renamed from: a */
        private final int f12499a;

        /* renamed from: b */
        private final int f12500b;

        /* renamed from: c */
        private final int f12501c;

        /* renamed from: d */
        private Path f12502d;

        private C1897a(int i, int i2, int i3) {
            this.f12502d = null;
            this.f12499a = i;
            this.f12500b = i2;
            this.f12501c = i3;
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return (this.f12500b * 2) + this.f12501c;
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
            if (((Spanned) charSequence).getSpanStart(this) == i6) {
                Paint.Style style = paint.getStyle();
                int color = paint.getColor();
                paint.setColor(this.f12499a);
                paint.setStyle(Paint.Style.FILL);
                if (canvas.isHardwareAccelerated()) {
                    if (this.f12502d == null) {
                        this.f12502d = new Path();
                        this.f12502d.addCircle(0.0f, 0.0f, this.f12500b, Path.Direction.CW);
                    }
                    canvas.save();
                    canvas.translate(i + (i2 * this.f12500b), (i3 + i5) / 2.0f);
                    canvas.drawPath(this.f12502d, paint);
                    canvas.restore();
                } else {
                    int i8 = this.f12500b;
                    canvas.drawCircle(i + (i2 * i8), (i3 + i5) / 2.0f, i8, paint);
                }
                paint.setColor(color);
                paint.setStyle(style);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ParcelCreator"})
    /* loaded from: classes.dex */
    public static class CustomTypefaceSpan extends TypefaceSpan {

        /* renamed from: a */
        private final Typeface f12498a;

        private CustomTypefaceSpan(Typeface typeface) {
            super("");
            this.f12498a = typeface;
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            m31126a(textPaint, this.f12498a);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            m31126a(textPaint, this.f12498a);
        }

        /* renamed from: a */
        private void m31126a(Paint paint, Typeface typeface) {
            Typeface typeface2 = paint.getTypeface();
            int style = (typeface2 == null ? 0 : typeface2.getStyle()) & (~typeface.getStyle());
            if ((style & 1) != 0) {
                paint.setFakeBoldText(true);
            }
            if ((style & 2) != 0) {
                paint.setTextSkewX(-0.25f);
            }
            paint.getShader();
            paint.setTypeface(typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$c */
    /* loaded from: classes.dex */
    public static class C1899c extends AbstractC1898b {

        /* renamed from: f */
        private Drawable f12509f;

        /* renamed from: g */
        private Uri f12510g;

        /* renamed from: h */
        private int f12511h;

        private C1899c(Bitmap bitmap, int i) {
            super(i);
            this.f12509f = new BitmapDrawable(C1973bg.m29992a().getResources(), bitmap);
            Drawable drawable = this.f12509f;
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f12509f.getIntrinsicHeight());
        }

        private C1899c(Drawable drawable, int i) {
            super(i);
            this.f12509f = drawable;
            Drawable drawable2 = this.f12509f;
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.f12509f.getIntrinsicHeight());
        }

        private C1899c(Uri uri, int i) {
            super(i);
            this.f12510g = uri;
        }

        private C1899c(@DrawableRes int i, int i2) {
            super(i2);
            this.f12511h = i;
        }

        @Override // com.blankj.utilcode.util.SpanUtils.AbstractC1898b
        /* renamed from: a */
        public Drawable mo31124a() {
            Drawable drawable;
            Exception e;
            InputStream openInputStream;
            BitmapDrawable bitmapDrawable;
            Drawable drawable2 = this.f12509f;
            if (drawable2 != null) {
                return drawable2;
            }
            BitmapDrawable bitmapDrawable2 = null;
            if (this.f12510g != null) {
                try {
                    openInputStream = C1973bg.m29992a().getContentResolver().openInputStream(this.f12510g);
                    bitmapDrawable = new BitmapDrawable(C1973bg.m29992a().getResources(), BitmapFactory.decodeStream(openInputStream));
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
                    if (openInputStream != null) {
                        openInputStream.close();
                    }
                    return bitmapDrawable;
                } catch (Exception e3) {
                    e = e3;
                    bitmapDrawable2 = bitmapDrawable;
                    Log.e("sms", "Failed to loaded content " + this.f12510g, e);
                    return bitmapDrawable2;
                }
            } else {
                try {
                    drawable = ContextCompat.m39737a(C1973bg.m29992a(), this.f12511h);
                    try {
                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        return drawable;
                    } catch (Exception unused) {
                        Log.e("sms", "Unable to find resource: " + this.f12511h);
                        return drawable;
                    }
                } catch (Exception unused2) {
                    drawable = null;
                }
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.SpanUtils$b */
    /* loaded from: classes.dex */
    static abstract class AbstractC1898b extends ReplacementSpan {

        /* renamed from: a */
        static final int f12503a = 0;

        /* renamed from: b */
        static final int f12504b = 1;

        /* renamed from: c */
        static final int f12505c = 2;

        /* renamed from: d */
        static final int f12506d = 3;

        /* renamed from: e */
        final int f12507e;

        /* renamed from: f */
        private WeakReference<Drawable> f12508f;

        /* renamed from: a */
        public abstract Drawable mo31124a();

        private AbstractC1898b() {
            this.f12507e = 0;
        }

        private AbstractC1898b(int i) {
            this.f12507e = i;
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
            int i3;
            if (paint != null) {
                Rect bounds = m31125b().getBounds();
                if (fontMetricsInt != null && (i3 = fontMetricsInt.bottom - fontMetricsInt.top) < bounds.height()) {
                    int i4 = this.f12507e;
                    if (i4 == 3) {
                        fontMetricsInt.top = fontMetricsInt.top;
                        fontMetricsInt.bottom = bounds.height() + fontMetricsInt.top;
                    } else if (i4 == 2) {
                        int i5 = i3 / 4;
                        fontMetricsInt.top = ((-bounds.height()) / 2) - i5;
                        fontMetricsInt.bottom = (bounds.height() / 2) - i5;
                    } else {
                        fontMetricsInt.top = (-bounds.height()) + fontMetricsInt.bottom;
                        fontMetricsInt.bottom = fontMetricsInt.bottom;
                    }
                    fontMetricsInt.ascent = fontMetricsInt.top;
                    fontMetricsInt.descent = fontMetricsInt.bottom;
                }
                return bounds.right;
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
            float f2;
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (paint != null) {
                Drawable b = m31125b();
                Rect bounds = b.getBounds();
                canvas.save();
                if (bounds.height() < i5 - i3) {
                    int i6 = this.f12507e;
                    if (i6 == 3) {
                        f2 = i3;
                    } else if (i6 == 2) {
                        f2 = ((i5 + i3) - bounds.height()) / 2;
                    } else if (i6 == 1) {
                        f2 = i4 - bounds.height();
                    } else {
                        f2 = i5 - bounds.height();
                    }
                    canvas.translate(f, f2);
                } else {
                    canvas.translate(f, i3);
                }
                b.draw(canvas);
                canvas.restore();
            } else {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }

        /* renamed from: b */
        private Drawable m31125b() {
            WeakReference<Drawable> weakReference = this.f12508f;
            Drawable drawable = weakReference != null ? weakReference.get() : null;
            if (drawable != null) {
                return drawable;
            }
            Drawable a = mo31124a();
            this.f12508f = new WeakReference<>(a);
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$g */
    /* loaded from: classes.dex */
    public static class C1903g extends CharacterStyle implements UpdateAppearance {

        /* renamed from: a */
        private Shader f12520a;

        private C1903g(Shader shader) {
            this.f12520a = shader;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShader(this.f12520a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$h */
    /* loaded from: classes.dex */
    public static class C1904h extends CharacterStyle implements UpdateAppearance {

        /* renamed from: a */
        private float f12521a;

        /* renamed from: b */
        private float f12522b;

        /* renamed from: c */
        private float f12523c;

        /* renamed from: d */
        private int f12524d;

        private C1904h(float f, float f2, float f3, int i) {
            this.f12521a = f;
            this.f12522b = f2;
            this.f12523c = f3;
            this.f12524d = i;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShadowLayer(this.f12521a, this.f12522b, this.f12523c, this.f12524d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$f */
    /* loaded from: classes.dex */
    public static class C1902f extends SpannableStringBuilder implements Serializable {
        private static final long serialVersionUID = 4909567650765875771L;

        private C1902f() {
        }
    }
}
