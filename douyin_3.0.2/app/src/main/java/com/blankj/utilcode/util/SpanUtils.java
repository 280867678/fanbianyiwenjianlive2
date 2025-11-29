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
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class SpanUtils {

    /* renamed from: a */
    public static final int f10857a = 0;

    /* renamed from: b */
    public static final int f10858b = 1;

    /* renamed from: c */
    public static final int f10859c = 2;

    /* renamed from: d */
    public static final int f10860d = 3;

    /* renamed from: e */
    private static final int f10861e = -16777217;

    /* renamed from: f */
    private static final String f10862f = System.getProperty("line.separator");

    /* renamed from: A */
    private boolean f10863A;

    /* renamed from: B */
    private boolean f10864B;

    /* renamed from: C */
    private boolean f10865C;

    /* renamed from: D */
    private boolean f10866D;

    /* renamed from: E */
    private boolean f10867E;

    /* renamed from: F */
    private boolean f10868F;

    /* renamed from: G */
    private String f10869G;

    /* renamed from: H */
    private Typeface f10870H;

    /* renamed from: I */
    private Layout.Alignment f10871I;

    /* renamed from: J */
    private int f10872J;

    /* renamed from: K */
    private ClickableSpan f10873K;

    /* renamed from: L */
    private String f10874L;

    /* renamed from: M */
    private float f10875M;

    /* renamed from: N */
    private BlurMaskFilter.Blur f10876N;

    /* renamed from: O */
    private Shader f10877O;

    /* renamed from: P */
    private float f10878P;

    /* renamed from: Q */
    private float f10879Q;

    /* renamed from: R */
    private float f10880R;

    /* renamed from: S */
    private int f10881S;

    /* renamed from: T */
    private Object[] f10882T;

    /* renamed from: U */
    private Bitmap f10883U;

    /* renamed from: V */
    private Drawable f10884V;

    /* renamed from: W */
    private Uri f10885W;

    /* renamed from: X */
    private int f10886X;

    /* renamed from: Y */
    private int f10887Y;

    /* renamed from: Z */
    private int f10888Z;

    /* renamed from: aa */
    private int f10889aa;

    /* renamed from: ab */
    private SpannableStringBuilder f10890ab;

    /* renamed from: ac */
    private int f10891ac;

    /* renamed from: ad */
    private final int f10892ad;

    /* renamed from: ae */
    private final int f10893ae;

    /* renamed from: af */
    private final int f10894af;

    /* renamed from: g */
    private TextView f10895g;

    /* renamed from: h */
    private CharSequence f10896h;

    /* renamed from: i */
    private int f10897i;

    /* renamed from: j */
    private int f10898j;

    /* renamed from: k */
    private int f10899k;

    /* renamed from: l */
    private int f10900l;

    /* renamed from: m */
    private int f10901m;

    /* renamed from: n */
    private int f10902n;

    /* renamed from: o */
    private int f10903o;

    /* renamed from: p */
    private int f10904p;

    /* renamed from: q */
    private int f10905q;

    /* renamed from: r */
    private int f10906r;

    /* renamed from: s */
    private int f10907s;

    /* renamed from: t */
    private int f10908t;

    /* renamed from: u */
    private int f10909u;

    /* renamed from: v */
    private int f10910v;

    /* renamed from: w */
    private boolean f10911w;

    /* renamed from: x */
    private float f10912x;

    /* renamed from: y */
    private float f10913y;

    /* renamed from: z */
    private boolean f10914z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Align {
    }

    private SpanUtils(TextView textView) {
        this();
        this.f10895g = textView;
    }

    public SpanUtils() {
        this.f10892ad = 0;
        this.f10893ae = 1;
        this.f10894af = 2;
        this.f10890ab = new SpannableStringBuilder();
        this.f10896h = "";
        this.f10891ac = -1;
        m27434j();
    }

    /* renamed from: j */
    private void m27434j() {
        this.f10897i = 33;
        this.f10898j = f10861e;
        this.f10899k = f10861e;
        this.f10900l = -1;
        this.f10902n = f10861e;
        this.f10905q = -1;
        this.f10907s = f10861e;
        this.f10910v = -1;
        this.f10912x = -1.0f;
        this.f10913y = -1.0f;
        this.f10914z = false;
        this.f10863A = false;
        this.f10864B = false;
        this.f10865C = false;
        this.f10866D = false;
        this.f10867E = false;
        this.f10868F = false;
        this.f10869G = null;
        this.f10870H = null;
        this.f10871I = null;
        this.f10872J = -1;
        this.f10873K = null;
        this.f10874L = null;
        this.f10875M = -1.0f;
        this.f10877O = null;
        this.f10878P = -1.0f;
        this.f10882T = null;
        this.f10883U = null;
        this.f10884V = null;
        this.f10885W = null;
        this.f10886X = -1;
        this.f10888Z = -1;
    }

    /* renamed from: a */
    public SpanUtils m27475a(int i) {
        this.f10897i = i;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m27455b(@ColorInt int i) {
        this.f10898j = i;
        return this;
    }

    /* renamed from: c */
    public SpanUtils m27449c(@ColorInt int i) {
        this.f10899k = i;
        return this;
    }

    /* renamed from: d */
    public SpanUtils m27446d(@IntRange(from = 0) int i) {
        return m27474a(i, 2);
    }

    /* renamed from: a */
    public SpanUtils m27474a(@IntRange(from = 0) int i, int i2) {
        this.f10900l = i;
        this.f10901m = i2;
        return this;
    }

    /* renamed from: e */
    public SpanUtils m27443e(@ColorInt int i) {
        return m27473a(i, 2, 2);
    }

    /* renamed from: a */
    public SpanUtils m27473a(@ColorInt int i, @IntRange(from = 1) int i2, @IntRange(from = 0) int i3) {
        this.f10902n = i;
        this.f10903o = i2;
        this.f10904p = i3;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m27454b(@IntRange(from = 0) int i, @IntRange(from = 0) int i2) {
        this.f10905q = i;
        this.f10906r = i2;
        return this;
    }

    /* renamed from: f */
    public SpanUtils m27441f(@IntRange(from = 0) int i) {
        return m27453b(0, 3, i);
    }

    /* renamed from: b */
    public SpanUtils m27453b(@ColorInt int i, @IntRange(from = 0) int i2, @IntRange(from = 0) int i3) {
        this.f10907s = i;
        this.f10908t = i2;
        this.f10909u = i3;
        return this;
    }

    /* renamed from: g */
    public SpanUtils m27439g(@IntRange(from = 0) int i) {
        return m27472a(i, false);
    }

    /* renamed from: a */
    public SpanUtils m27472a(@IntRange(from = 0) int i, boolean z) {
        this.f10910v = i;
        this.f10911w = z;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m27478a(float f) {
        this.f10912x = f;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m27456b(float f) {
        this.f10913y = f;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m27479a() {
        this.f10914z = true;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m27457b() {
        this.f10863A = true;
        return this;
    }

    /* renamed from: c */
    public SpanUtils m27450c() {
        this.f10864B = true;
        return this;
    }

    /* renamed from: d */
    public SpanUtils m27447d() {
        this.f10865C = true;
        return this;
    }

    /* renamed from: e */
    public SpanUtils m27444e() {
        this.f10866D = true;
        return this;
    }

    /* renamed from: f */
    public SpanUtils m27442f() {
        this.f10867E = true;
        return this;
    }

    /* renamed from: g */
    public SpanUtils m27440g() {
        this.f10868F = true;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m27459a(@NonNull String str) {
        if (str != null) {
            this.f10869G = str;
            return this;
        }
        throw new NullPointerException("Argument 'fontFamily' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27468a(@NonNull Typeface typeface) {
        if (typeface != null) {
            this.f10870H = typeface;
            return this;
        }
        throw new NullPointerException("Argument 'typeface' of type Typeface (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27463a(@NonNull Layout.Alignment alignment) {
        if (alignment != null) {
            this.f10871I = alignment;
            return this;
        }
        throw new NullPointerException("Argument 'alignment' of type Alignment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public SpanUtils m27437h(int i) {
        this.f10872J = i;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m27462a(@NonNull ClickableSpan clickableSpan) {
        if (clickableSpan != null) {
            TextView textView = this.f10895g;
            if (textView != null && textView.getMovementMethod() == null) {
                this.f10895g.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.f10873K = clickableSpan;
            return this;
        }
        throw new NullPointerException("Argument 'clickSpan' of type ClickableSpan (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public SpanUtils m27451b(@NonNull String str) {
        if (str != null) {
            TextView textView = this.f10895g;
            if (textView != null && textView.getMovementMethod() == null) {
                this.f10895g.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.f10874L = str;
            return this;
        }
        throw new NullPointerException("Argument 'url' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27476a(@FloatRange(from = 0.0d, fromInclusive = false) float f, BlurMaskFilter.Blur blur) {
        this.f10875M = f;
        this.f10876N = blur;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m27469a(@NonNull Shader shader) {
        if (shader != null) {
            this.f10877O = shader;
            return this;
        }
        throw new NullPointerException("Argument 'shader' of type Shader (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27477a(@FloatRange(from = 0.0d, fromInclusive = false) float f, float f2, float f3, int i) {
        this.f10878P = f;
        this.f10879Q = f2;
        this.f10880R = f3;
        this.f10881S = i;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m27458a(@NonNull Object... objArr) {
        if (objArr != null) {
            if (objArr.length > 0) {
                this.f10882T = objArr;
            }
            return this;
        }
        throw new NullPointerException("Argument 'spans' of type Object[] (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27460a(@NonNull CharSequence charSequence) {
        if (charSequence != null) {
            m27431k(0);
            this.f10896h = charSequence;
            return this;
        }
        throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public SpanUtils m27438h() {
        m27431k(0);
        this.f10896h = f10862f;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m27452b(@NonNull CharSequence charSequence) {
        if (charSequence != null) {
            m27431k(0);
            this.f10896h = ((Object) charSequence) + f10862f;
            return this;
        }
        throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27471a(@NonNull Bitmap bitmap) {
        if (bitmap != null) {
            return m27470a(bitmap, 0);
        }
        throw new NullPointerException("Argument 'bitmap' of type Bitmap (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27470a(@NonNull Bitmap bitmap, int i) {
        if (bitmap != null) {
            m27431k(1);
            this.f10883U = bitmap;
            this.f10887Y = i;
            return this;
        }
        throw new NullPointerException("Argument 'bitmap' of type Bitmap (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27467a(@NonNull Drawable drawable) {
        if (drawable != null) {
            return m27466a(drawable, 0);
        }
        throw new NullPointerException("Argument 'drawable' of type Drawable (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27466a(@NonNull Drawable drawable, int i) {
        if (drawable != null) {
            m27431k(1);
            this.f10884V = drawable;
            this.f10887Y = i;
            return this;
        }
        throw new NullPointerException("Argument 'drawable' of type Drawable (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27465a(@NonNull Uri uri) {
        if (uri != null) {
            return m27464a(uri, 0);
        }
        throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m27464a(@NonNull Uri uri, int i) {
        if (uri != null) {
            m27431k(1);
            this.f10885W = uri;
            this.f10887Y = i;
            return this;
        }
        throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public SpanUtils m27435i(@DrawableRes int i) {
        return m27448c(i, 0);
    }

    /* renamed from: c */
    public SpanUtils m27448c(@DrawableRes int i, int i2) {
        m27431k(1);
        this.f10886X = i;
        this.f10887Y = i2;
        return this;
    }

    /* renamed from: j */
    public SpanUtils m27433j(@IntRange(from = 0) int i) {
        return m27445d(i, 0);
    }

    /* renamed from: d */
    public SpanUtils m27445d(@IntRange(from = 0) int i, @ColorInt int i2) {
        m27431k(2);
        this.f10888Z = i;
        this.f10889aa = i2;
        return this;
    }

    /* renamed from: k */
    private void m27431k(int i) {
        m27432k();
        this.f10891ac = i;
    }

    /* renamed from: i */
    public SpannableStringBuilder m27436i() {
        m27432k();
        TextView textView = this.f10895g;
        if (textView != null) {
            textView.setText(this.f10890ab);
        }
        return this.f10890ab;
    }

    /* renamed from: k */
    private void m27432k() {
        int i = this.f10891ac;
        if (i == 0) {
            m27430l();
        } else if (i == 1) {
            m27429m();
        } else if (i == 2) {
            m27428n();
        }
        m27434j();
    }

    /* renamed from: l */
    private void m27430l() {
        if (this.f10896h.length() != 0) {
            int length = this.f10890ab.length();
            if (length == 0 && this.f10900l != -1) {
                this.f10890ab.append((CharSequence) Character.toString((char) 2)).append((CharSequence) "\n").setSpan(new AbsoluteSizeSpan(0), 0, 2, 33);
                length = 2;
            }
            this.f10890ab.append(this.f10896h);
            int length2 = this.f10890ab.length();
            int i = this.f10872J;
            if (i != -1) {
                this.f10890ab.setSpan(new C1674i(i), length, length2, this.f10897i);
            }
            int i2 = this.f10898j;
            if (i2 != f10861e) {
                this.f10890ab.setSpan(new ForegroundColorSpan(i2), length, length2, this.f10897i);
            }
            int i3 = this.f10899k;
            if (i3 != f10861e) {
                this.f10890ab.setSpan(new BackgroundColorSpan(i3), length, length2, this.f10897i);
            }
            int i4 = this.f10905q;
            if (i4 != -1) {
                this.f10890ab.setSpan(new LeadingMarginSpan.Standard(i4, this.f10906r), length, length2, this.f10897i);
            }
            int i5 = this.f10902n;
            if (i5 != f10861e) {
                this.f10890ab.setSpan(new C1670e(i5, this.f10903o, this.f10904p), length, length2, this.f10897i);
            }
            int i6 = this.f10907s;
            if (i6 != f10861e) {
                this.f10890ab.setSpan(new C1666a(i6, this.f10908t, this.f10909u), length, length2, this.f10897i);
            }
            int i7 = this.f10910v;
            if (i7 != -1) {
                this.f10890ab.setSpan(new AbsoluteSizeSpan(i7, this.f10911w), length, length2, this.f10897i);
            }
            float f = this.f10912x;
            if (f != -1.0f) {
                this.f10890ab.setSpan(new RelativeSizeSpan(f), length, length2, this.f10897i);
            }
            float f2 = this.f10913y;
            if (f2 != -1.0f) {
                this.f10890ab.setSpan(new ScaleXSpan(f2), length, length2, this.f10897i);
            }
            int i8 = this.f10900l;
            if (i8 != -1) {
                this.f10890ab.setSpan(new C1669d(i8, this.f10901m), length, length2, this.f10897i);
            }
            if (this.f10914z) {
                this.f10890ab.setSpan(new StrikethroughSpan(), length, length2, this.f10897i);
            }
            if (this.f10863A) {
                this.f10890ab.setSpan(new UnderlineSpan(), length, length2, this.f10897i);
            }
            if (this.f10864B) {
                this.f10890ab.setSpan(new SuperscriptSpan(), length, length2, this.f10897i);
            }
            if (this.f10865C) {
                this.f10890ab.setSpan(new SubscriptSpan(), length, length2, this.f10897i);
            }
            if (this.f10866D) {
                this.f10890ab.setSpan(new StyleSpan(1), length, length2, this.f10897i);
            }
            if (this.f10867E) {
                this.f10890ab.setSpan(new StyleSpan(2), length, length2, this.f10897i);
            }
            if (this.f10868F) {
                this.f10890ab.setSpan(new StyleSpan(3), length, length2, this.f10897i);
            }
            String str = this.f10869G;
            if (str != null) {
                this.f10890ab.setSpan(new TypefaceSpan(str), length, length2, this.f10897i);
            }
            Typeface typeface = this.f10870H;
            if (typeface != null) {
                this.f10890ab.setSpan(new CustomTypefaceSpan(typeface), length, length2, this.f10897i);
            }
            Layout.Alignment alignment = this.f10871I;
            if (alignment != null) {
                this.f10890ab.setSpan(new AlignmentSpan.Standard(alignment), length, length2, this.f10897i);
            }
            ClickableSpan clickableSpan = this.f10873K;
            if (clickableSpan != null) {
                this.f10890ab.setSpan(clickableSpan, length, length2, this.f10897i);
            }
            String str2 = this.f10874L;
            if (str2 != null) {
                this.f10890ab.setSpan(new URLSpan(str2), length, length2, this.f10897i);
            }
            float f3 = this.f10875M;
            if (f3 != -1.0f) {
                this.f10890ab.setSpan(new MaskFilterSpan(new BlurMaskFilter(f3, this.f10876N)), length, length2, this.f10897i);
            }
            Shader shader = this.f10877O;
            if (shader != null) {
                this.f10890ab.setSpan(new C1671f(shader), length, length2, this.f10897i);
            }
            float f4 = this.f10878P;
            if (f4 != -1.0f) {
                this.f10890ab.setSpan(new C1672g(f4, this.f10879Q, this.f10880R, this.f10881S), length, length2, this.f10897i);
            }
            Object[] objArr = this.f10882T;
            if (objArr != null) {
                for (Object obj : objArr) {
                    this.f10890ab.setSpan(obj, length, length2, this.f10897i);
                }
            }
        }
    }

    /* renamed from: m */
    private void m27429m() {
        int length = this.f10890ab.length();
        if (length == 0) {
            this.f10890ab.append((CharSequence) Character.toString((char) 2));
            length = 1;
        }
        this.f10890ab.append((CharSequence) "<img>");
        int i = length + 5;
        Bitmap bitmap = this.f10883U;
        if (bitmap != null) {
            this.f10890ab.setSpan(new C1668c(bitmap, this.f10887Y), length, i, this.f10897i);
            return;
        }
        Drawable drawable = this.f10884V;
        if (drawable != null) {
            this.f10890ab.setSpan(new C1668c(drawable, this.f10887Y), length, i, this.f10897i);
            return;
        }
        Uri uri = this.f10885W;
        if (uri != null) {
            this.f10890ab.setSpan(new C1668c(uri, this.f10887Y), length, i, this.f10897i);
            return;
        }
        int i2 = this.f10886X;
        if (i2 != -1) {
            this.f10890ab.setSpan(new C1668c(i2, this.f10887Y), length, i, this.f10897i);
        }
    }

    /* renamed from: n */
    private void m27428n() {
        int length = this.f10890ab.length();
        this.f10890ab.append((CharSequence) "< >");
        this.f10890ab.setSpan(new C1673h(this.f10888Z, this.f10889aa), length, length + 3, this.f10897i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$i */
    /* loaded from: classes.dex */
    public static class C1674i extends ReplacementSpan {

        /* renamed from: a */
        static final int f10944a = 2;

        /* renamed from: b */
        static final int f10945b = 3;

        /* renamed from: c */
        final int f10946c;

        C1674i(int i) {
            this.f10946c = i;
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
    public static class C1669d implements LineHeightSpan {

        /* renamed from: a */
        static final int f10929a = 2;

        /* renamed from: b */
        static final int f10930b = 3;

        /* renamed from: d */
        static Paint.FontMetricsInt f10931d;

        /* renamed from: c */
        final int f10932c;

        /* renamed from: e */
        private final int f10933e;

        C1669d(int i, int i2) {
            this.f10933e = i;
            this.f10932c = i2;
        }

        @Override // android.text.style.LineHeightSpan
        public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
            LogUtils.m27652e(fontMetricsInt, f10931d);
            Paint.FontMetricsInt fontMetricsInt2 = f10931d;
            if (fontMetricsInt2 == null) {
                f10931d = new Paint.FontMetricsInt();
                f10931d.top = fontMetricsInt.top;
                f10931d.ascent = fontMetricsInt.ascent;
                f10931d.descent = fontMetricsInt.descent;
                f10931d.bottom = fontMetricsInt.bottom;
                f10931d.leading = fontMetricsInt.leading;
            } else {
                fontMetricsInt.top = fontMetricsInt2.top;
                fontMetricsInt.ascent = f10931d.ascent;
                fontMetricsInt.descent = f10931d.descent;
                fontMetricsInt.bottom = f10931d.bottom;
                fontMetricsInt.leading = f10931d.leading;
            }
            int i5 = this.f10933e - (((fontMetricsInt.descent + i4) - fontMetricsInt.ascent) - i3);
            if (i5 > 0) {
                int i6 = this.f10932c;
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
            int i8 = this.f10933e - (((i4 + fontMetricsInt.bottom) - fontMetricsInt.top) - i3);
            if (i8 > 0) {
                int i9 = this.f10932c;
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
                f10931d = null;
            }
            LogUtils.m27652e(fontMetricsInt, f10931d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$h */
    /* loaded from: classes.dex */
    public static class C1673h extends ReplacementSpan {

        /* renamed from: a */
        private final int f10942a;

        /* renamed from: b */
        private final int f10943b;

        private C1673h(int i) {
            this(i, 0);
        }

        private C1673h(int i, int i2) {
            this.f10942a = i;
            this.f10943b = i2;
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            if (paint != null) {
                return this.f10942a;
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (paint != null) {
                Paint.Style style = paint.getStyle();
                int color = paint.getColor();
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(this.f10943b);
                canvas.drawRect(f, i3, f + this.f10942a, i5, paint);
                paint.setStyle(style);
                paint.setColor(color);
            } else {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$e */
    /* loaded from: classes.dex */
    public static class C1670e implements LeadingMarginSpan {

        /* renamed from: a */
        private final int f10934a;

        /* renamed from: b */
        private final int f10935b;

        /* renamed from: c */
        private final int f10936c;

        private C1670e(int i, int i2, int i3) {
            this.f10934a = i;
            this.f10935b = i2;
            this.f10936c = i3;
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return this.f10935b + this.f10936c;
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
            Paint.Style style = paint.getStyle();
            int color = paint.getColor();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f10934a);
            canvas.drawRect(i, i3, i + (this.f10935b * i2), i5, paint);
            paint.setStyle(style);
            paint.setColor(color);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$a */
    /* loaded from: classes.dex */
    public static class C1666a implements LeadingMarginSpan {

        /* renamed from: a */
        private final int f10916a;

        /* renamed from: b */
        private final int f10917b;

        /* renamed from: c */
        private final int f10918c;

        /* renamed from: d */
        private Path f10919d;

        private C1666a(int i, int i2, int i3) {
            this.f10919d = null;
            this.f10916a = i;
            this.f10917b = i2;
            this.f10918c = i3;
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return (this.f10917b * 2) + this.f10918c;
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
            if (((Spanned) charSequence).getSpanStart(this) == i6) {
                Paint.Style style = paint.getStyle();
                int color = paint.getColor();
                paint.setColor(this.f10916a);
                paint.setStyle(Paint.Style.FILL);
                if (canvas.isHardwareAccelerated()) {
                    if (this.f10919d == null) {
                        this.f10919d = new Path();
                        this.f10919d.addCircle(0.0f, 0.0f, this.f10917b, Path.Direction.CW);
                    }
                    canvas.save();
                    canvas.translate(i + (i2 * this.f10917b), (i3 + i5) / 2.0f);
                    canvas.drawPath(this.f10919d, paint);
                    canvas.restore();
                } else {
                    int i8 = this.f10917b;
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
        private final Typeface f10915a;

        private CustomTypefaceSpan(Typeface typeface) {
            super("");
            this.f10915a = typeface;
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            m27427a(textPaint, this.f10915a);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            m27427a(textPaint, this.f10915a);
        }

        /* renamed from: a */
        private void m27427a(Paint paint, Typeface typeface) {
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
    public static class C1668c extends AbstractC1667b {

        /* renamed from: f */
        private Drawable f10926f;

        /* renamed from: g */
        private Uri f10927g;

        /* renamed from: h */
        private int f10928h;

        private C1668c(Bitmap bitmap, int i) {
            super(i);
            this.f10926f = new BitmapDrawable(Utils.m27424a().getResources(), bitmap);
            Drawable drawable = this.f10926f;
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f10926f.getIntrinsicHeight());
        }

        private C1668c(Drawable drawable, int i) {
            super(i);
            this.f10926f = drawable;
            Drawable drawable2 = this.f10926f;
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.f10926f.getIntrinsicHeight());
        }

        private C1668c(Uri uri, int i) {
            super(i);
            this.f10927g = uri;
        }

        private C1668c(@DrawableRes int i, int i2) {
            super(i2);
            this.f10928h = i;
        }

        @Override // com.blankj.utilcode.util.SpanUtils.AbstractC1667b
        /* renamed from: a */
        public Drawable mo27425a() {
            Drawable drawable;
            Exception e;
            InputStream openInputStream;
            BitmapDrawable bitmapDrawable;
            Drawable drawable2 = this.f10926f;
            if (drawable2 != null) {
                return drawable2;
            }
            BitmapDrawable bitmapDrawable2 = null;
            if (this.f10927g != null) {
                try {
                    openInputStream = Utils.m27424a().getContentResolver().openInputStream(this.f10927g);
                    bitmapDrawable = new BitmapDrawable(Utils.m27424a().getResources(), BitmapFactory.decodeStream(openInputStream));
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
                    Log.e("sms", "Failed to loaded content " + this.f10927g, e);
                    return bitmapDrawable2;
                }
            } else {
                try {
                    drawable = ContextCompat.m35941a(Utils.m27424a(), this.f10928h);
                    try {
                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        return drawable;
                    } catch (Exception unused) {
                        Log.e("sms", "Unable to find resource: " + this.f10928h);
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
    static abstract class AbstractC1667b extends ReplacementSpan {

        /* renamed from: a */
        static final int f10920a = 0;

        /* renamed from: b */
        static final int f10921b = 1;

        /* renamed from: c */
        static final int f10922c = 2;

        /* renamed from: d */
        static final int f10923d = 3;

        /* renamed from: e */
        final int f10924e;

        /* renamed from: f */
        private WeakReference<Drawable> f10925f;

        /* renamed from: a */
        public abstract Drawable mo27425a();

        private AbstractC1667b() {
            this.f10924e = 0;
        }

        private AbstractC1667b(int i) {
            this.f10924e = i;
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
            int i3;
            if (paint != null) {
                Rect bounds = m27426b().getBounds();
                if (fontMetricsInt != null && (i3 = fontMetricsInt.bottom - fontMetricsInt.top) < bounds.height()) {
                    int i4 = this.f10924e;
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
                Drawable b = m27426b();
                Rect bounds = b.getBounds();
                canvas.save();
                if (bounds.height() < i5 - i3) {
                    int i6 = this.f10924e;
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
        private Drawable m27426b() {
            WeakReference<Drawable> weakReference = this.f10925f;
            Drawable drawable = weakReference != null ? weakReference.get() : null;
            if (drawable != null) {
                return drawable;
            }
            Drawable a = mo27425a();
            this.f10925f = new WeakReference<>(a);
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$f */
    /* loaded from: classes.dex */
    public static class C1671f extends CharacterStyle implements UpdateAppearance {

        /* renamed from: a */
        private Shader f10937a;

        private C1671f(Shader shader) {
            this.f10937a = shader;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShader(this.f10937a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$g */
    /* loaded from: classes.dex */
    public static class C1672g extends CharacterStyle implements UpdateAppearance {

        /* renamed from: a */
        private float f10938a;

        /* renamed from: b */
        private float f10939b;

        /* renamed from: c */
        private float f10940c;

        /* renamed from: d */
        private int f10941d;

        private C1672g(float f, float f2, float f3, int i) {
            this.f10938a = f;
            this.f10939b = f2;
            this.f10940c = f3;
            this.f10941d = i;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShadowLayer(this.f10938a, this.f10939b, this.f10940c, this.f10941d);
        }
    }

    /* renamed from: a */
    public static SpanUtils m27461a(TextView textView) {
        return new SpanUtils(textView);
    }
}
