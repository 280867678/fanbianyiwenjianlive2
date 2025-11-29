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
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0243q;
import android.support.annotation.AbstractC0250x;
import android.support.p019v4.content.ContextCompat;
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
import java.io.InputStream;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class SpanUtils {

    /* renamed from: a */
    public static final int f10704a = 0;

    /* renamed from: b */
    public static final int f10705b = 1;

    /* renamed from: c */
    public static final int f10706c = 2;

    /* renamed from: d */
    public static final int f10707d = 3;

    /* renamed from: e */
    private static final int f10708e = -16777217;

    /* renamed from: f */
    private static final String f10709f = System.getProperty("line.separator");

    /* renamed from: A */
    private boolean f10710A;

    /* renamed from: B */
    private boolean f10711B;

    /* renamed from: C */
    private boolean f10712C;

    /* renamed from: D */
    private boolean f10713D;

    /* renamed from: E */
    private boolean f10714E;

    /* renamed from: F */
    private boolean f10715F;

    /* renamed from: G */
    private String f10716G;

    /* renamed from: H */
    private Typeface f10717H;

    /* renamed from: I */
    private Layout.Alignment f10718I;

    /* renamed from: J */
    private int f10719J;

    /* renamed from: K */
    private ClickableSpan f10720K;

    /* renamed from: L */
    private String f10721L;

    /* renamed from: M */
    private float f10722M;

    /* renamed from: N */
    private BlurMaskFilter.Blur f10723N;

    /* renamed from: O */
    private Shader f10724O;

    /* renamed from: P */
    private float f10725P;

    /* renamed from: Q */
    private float f10726Q;

    /* renamed from: R */
    private float f10727R;

    /* renamed from: S */
    private int f10728S;

    /* renamed from: T */
    private Object[] f10729T;

    /* renamed from: U */
    private Bitmap f10730U;

    /* renamed from: V */
    private Drawable f10731V;

    /* renamed from: W */
    private Uri f10732W;

    /* renamed from: X */
    private int f10733X;

    /* renamed from: Y */
    private int f10734Y;

    /* renamed from: Z */
    private int f10735Z;

    /* renamed from: aa */
    private int f10736aa;

    /* renamed from: ab */
    private SerializableSpannableStringBuilder f10737ab;

    /* renamed from: ac */
    private int f10738ac;

    /* renamed from: ad */
    private final int f10739ad;

    /* renamed from: ae */
    private final int f10740ae;

    /* renamed from: af */
    private final int f10741af;

    /* renamed from: g */
    private TextView f10742g;

    /* renamed from: h */
    private CharSequence f10743h;

    /* renamed from: i */
    private int f10744i;

    /* renamed from: j */
    private int f10745j;

    /* renamed from: k */
    private int f10746k;

    /* renamed from: l */
    private int f10747l;

    /* renamed from: m */
    private int f10748m;

    /* renamed from: n */
    private int f10749n;

    /* renamed from: o */
    private int f10750o;

    /* renamed from: p */
    private int f10751p;

    /* renamed from: q */
    private int f10752q;

    /* renamed from: r */
    private int f10753r;

    /* renamed from: s */
    private int f10754s;

    /* renamed from: t */
    private int f10755t;

    /* renamed from: u */
    private int f10756u;

    /* renamed from: v */
    private int f10757v;

    /* renamed from: w */
    private boolean f10758w;

    /* renamed from: x */
    private float f10759x;

    /* renamed from: y */
    private float f10760y;

    /* renamed from: z */
    private boolean f10761z;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.blankj.utilcode.util.SpanUtils$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC3578a {
    }

    private SpanUtils(TextView textView) {
        this();
        this.f10742g = textView;
    }

    public SpanUtils() {
        this.f10739ad = 0;
        this.f10740ae = 1;
        this.f10741af = 2;
        this.f10737ab = new SerializableSpannableStringBuilder();
        this.f10743h = "";
        this.f10738ac = -1;
        m59881k();
    }

    /* renamed from: k */
    private void m59881k() {
        this.f10744i = 33;
        this.f10745j = f10708e;
        this.f10746k = f10708e;
        this.f10747l = -1;
        this.f10749n = f10708e;
        this.f10752q = -1;
        this.f10754s = f10708e;
        this.f10757v = -1;
        this.f10759x = -1.0f;
        this.f10760y = -1.0f;
        this.f10761z = false;
        this.f10710A = false;
        this.f10711B = false;
        this.f10712C = false;
        this.f10713D = false;
        this.f10714E = false;
        this.f10715F = false;
        this.f10716G = null;
        this.f10717H = null;
        this.f10718I = null;
        this.f10719J = -1;
        this.f10720K = null;
        this.f10721L = null;
        this.f10722M = -1.0f;
        this.f10724O = null;
        this.f10725P = -1.0f;
        this.f10729T = null;
        this.f10730U = null;
        this.f10731V = null;
        this.f10732W = null;
        this.f10733X = -1;
        this.f10735Z = -1;
    }

    /* renamed from: a */
    public SpanUtils m59924a(int i) {
        this.f10744i = i;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m59904b(@AbstractC0237k int i) {
        this.f10745j = i;
        return this;
    }

    /* renamed from: c */
    public SpanUtils m59898c(@AbstractC0237k int i) {
        this.f10746k = i;
        return this;
    }

    /* renamed from: d */
    public SpanUtils m59895d(@AbstractC0250x(m72204a = 0) int i) {
        return m59923a(i, 2);
    }

    /* renamed from: a */
    public SpanUtils m59923a(@AbstractC0250x(m72204a = 0) int i, int i2) {
        this.f10747l = i;
        this.f10748m = i2;
        return this;
    }

    /* renamed from: e */
    public SpanUtils m59892e(@AbstractC0237k int i) {
        return m59922a(i, 2, 2);
    }

    /* renamed from: a */
    public SpanUtils m59922a(@AbstractC0237k int i, @AbstractC0250x(m72204a = 1) int i2, @AbstractC0250x(m72204a = 0) int i3) {
        this.f10749n = i;
        this.f10750o = i2;
        this.f10751p = i3;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m59903b(@AbstractC0250x(m72204a = 0) int i, @AbstractC0250x(m72204a = 0) int i2) {
        this.f10752q = i;
        this.f10753r = i2;
        return this;
    }

    /* renamed from: f */
    public SpanUtils m59890f(@AbstractC0250x(m72204a = 0) int i) {
        return m59902b(0, 3, i);
    }

    /* renamed from: b */
    public SpanUtils m59902b(@AbstractC0237k int i, @AbstractC0250x(m72204a = 0) int i2, @AbstractC0250x(m72204a = 0) int i3) {
        this.f10754s = i;
        this.f10755t = i2;
        this.f10756u = i3;
        return this;
    }

    /* renamed from: g */
    public SpanUtils m59888g(@AbstractC0250x(m72204a = 0) int i) {
        return m59921a(i, false);
    }

    /* renamed from: a */
    public SpanUtils m59921a(@AbstractC0250x(m72204a = 0) int i, boolean z) {
        this.f10757v = i;
        this.f10758w = z;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m59927a(float f) {
        this.f10759x = f;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m59905b(float f) {
        this.f10760y = f;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m59928a() {
        this.f10761z = true;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m59906b() {
        this.f10710A = true;
        return this;
    }

    /* renamed from: c */
    public SpanUtils m59899c() {
        this.f10711B = true;
        return this;
    }

    /* renamed from: d */
    public SpanUtils m59896d() {
        this.f10712C = true;
        return this;
    }

    /* renamed from: e */
    public SpanUtils m59893e() {
        this.f10713D = true;
        return this;
    }

    /* renamed from: f */
    public SpanUtils m59891f() {
        this.f10714E = true;
        return this;
    }

    /* renamed from: g */
    public SpanUtils m59889g() {
        this.f10715F = true;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m59908a(@AbstractC0208af String str) {
        if (str != null) {
            this.f10716G = str;
            return this;
        }
        throw new NullPointerException("Argument 'fontFamily' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59917a(@AbstractC0208af Typeface typeface) {
        if (typeface != null) {
            this.f10717H = typeface;
            return this;
        }
        throw new NullPointerException("Argument 'typeface' of type Typeface (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59912a(@AbstractC0208af Layout.Alignment alignment) {
        if (alignment != null) {
            this.f10718I = alignment;
            return this;
        }
        throw new NullPointerException("Argument 'alignment' of type Alignment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public SpanUtils m59886h(int i) {
        this.f10719J = i;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m59911a(@AbstractC0208af ClickableSpan clickableSpan) {
        if (clickableSpan != null) {
            TextView textView = this.f10742g;
            if (textView != null && textView.getMovementMethod() == null) {
                this.f10742g.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.f10720K = clickableSpan;
            return this;
        }
        throw new NullPointerException("Argument 'clickSpan' of type ClickableSpan (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public SpanUtils m59900b(@AbstractC0208af String str) {
        if (str != null) {
            TextView textView = this.f10742g;
            if (textView != null && textView.getMovementMethod() == null) {
                this.f10742g.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.f10721L = str;
            return this;
        }
        throw new NullPointerException("Argument 'url' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59925a(@AbstractC0243q(m72211a = 0.0d, m72209c = false) float f, BlurMaskFilter.Blur blur) {
        this.f10722M = f;
        this.f10723N = blur;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m59918a(@AbstractC0208af Shader shader) {
        if (shader != null) {
            this.f10724O = shader;
            return this;
        }
        throw new NullPointerException("Argument 'shader' of type Shader (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59926a(@AbstractC0243q(m72211a = 0.0d, m72209c = false) float f, float f2, float f3, int i) {
        this.f10725P = f;
        this.f10726Q = f2;
        this.f10727R = f3;
        this.f10728S = i;
        return this;
    }

    /* renamed from: a */
    public SpanUtils m59907a(@AbstractC0208af Object... objArr) {
        if (objArr != null) {
            if (objArr.length > 0) {
                this.f10729T = objArr;
            }
            return this;
        }
        throw new NullPointerException("Argument 'spans' of type Object[] (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59909a(@AbstractC0208af CharSequence charSequence) {
        if (charSequence != null) {
            m59880k(0);
            this.f10743h = charSequence;
            return this;
        }
        throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public SpanUtils m59887h() {
        m59880k(0);
        this.f10743h = f10709f;
        return this;
    }

    /* renamed from: b */
    public SpanUtils m59901b(@AbstractC0208af CharSequence charSequence) {
        if (charSequence != null) {
            m59880k(0);
            this.f10743h = ((Object) charSequence) + f10709f;
            return this;
        }
        throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59920a(@AbstractC0208af Bitmap bitmap) {
        if (bitmap != null) {
            return m59919a(bitmap, 0);
        }
        throw new NullPointerException("Argument 'bitmap' of type Bitmap (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59919a(@AbstractC0208af Bitmap bitmap, int i) {
        if (bitmap != null) {
            m59880k(1);
            this.f10730U = bitmap;
            this.f10734Y = i;
            return this;
        }
        throw new NullPointerException("Argument 'bitmap' of type Bitmap (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59916a(@AbstractC0208af Drawable drawable) {
        if (drawable != null) {
            return m59915a(drawable, 0);
        }
        throw new NullPointerException("Argument 'drawable' of type Drawable (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59915a(@AbstractC0208af Drawable drawable, int i) {
        if (drawable != null) {
            m59880k(1);
            this.f10731V = drawable;
            this.f10734Y = i;
            return this;
        }
        throw new NullPointerException("Argument 'drawable' of type Drawable (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59914a(@AbstractC0208af Uri uri) {
        if (uri != null) {
            return m59913a(uri, 0);
        }
        throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SpanUtils m59913a(@AbstractC0208af Uri uri, int i) {
        if (uri != null) {
            m59880k(1);
            this.f10732W = uri;
            this.f10734Y = i;
            return this;
        }
        throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public SpanUtils m59884i(@AbstractC0242p int i) {
        return m59897c(i, 0);
    }

    /* renamed from: c */
    public SpanUtils m59897c(@AbstractC0242p int i, int i2) {
        m59880k(1);
        this.f10733X = i;
        this.f10734Y = i2;
        return this;
    }

    /* renamed from: j */
    public SpanUtils m59882j(@AbstractC0250x(m72204a = 0) int i) {
        return m59894d(i, 0);
    }

    /* renamed from: d */
    public SpanUtils m59894d(@AbstractC0250x(m72204a = 0) int i, @AbstractC0237k int i2) {
        m59880k(2);
        this.f10735Z = i;
        this.f10736aa = i2;
        return this;
    }

    /* renamed from: k */
    private void m59880k(int i) {
        m59879l();
        this.f10738ac = i;
    }

    /* renamed from: i */
    public SpannableStringBuilder m59885i() {
        return this.f10737ab;
    }

    /* renamed from: j */
    public SpannableStringBuilder m59883j() {
        m59879l();
        TextView textView = this.f10742g;
        if (textView != null) {
            textView.setText(this.f10737ab);
        }
        return this.f10737ab;
    }

    /* renamed from: l */
    private void m59879l() {
        int i = this.f10738ac;
        if (i == 0) {
            m59878m();
        } else if (i == 1) {
            m59877n();
        } else if (i == 2) {
            m59876o();
        }
        m59881k();
    }

    /* renamed from: m */
    private void m59878m() {
        if (this.f10743h.length() != 0) {
            int length = this.f10737ab.length();
            if (length == 0 && this.f10747l != -1) {
                this.f10737ab.append((CharSequence) Character.toString((char) 2)).append((CharSequence) "\n").setSpan(new AbsoluteSizeSpan(0), 0, 2, 33);
                length = 2;
            }
            this.f10737ab.append(this.f10743h);
            int length2 = this.f10737ab.length();
            int i = this.f10719J;
            if (i != -1) {
                this.f10737ab.setSpan(new C3587j(i), length, length2, this.f10744i);
            }
            int i2 = this.f10745j;
            if (i2 != f10708e) {
                this.f10737ab.setSpan(new ForegroundColorSpan(i2), length, length2, this.f10744i);
            }
            int i3 = this.f10746k;
            if (i3 != f10708e) {
                this.f10737ab.setSpan(new BackgroundColorSpan(i3), length, length2, this.f10744i);
            }
            int i4 = this.f10752q;
            if (i4 != -1) {
                this.f10737ab.setSpan(new LeadingMarginSpan.Standard(i4, this.f10753r), length, length2, this.f10744i);
            }
            int i5 = this.f10749n;
            if (i5 != f10708e) {
                this.f10737ab.setSpan(new C3583f(i5, this.f10750o, this.f10751p), length, length2, this.f10744i);
            }
            int i6 = this.f10754s;
            if (i6 != f10708e) {
                this.f10737ab.setSpan(new C3579b(i6, this.f10755t, this.f10756u), length, length2, this.f10744i);
            }
            int i7 = this.f10757v;
            if (i7 != -1) {
                this.f10737ab.setSpan(new AbsoluteSizeSpan(i7, this.f10758w), length, length2, this.f10744i);
            }
            float f = this.f10759x;
            if (f != -1.0f) {
                this.f10737ab.setSpan(new RelativeSizeSpan(f), length, length2, this.f10744i);
            }
            float f2 = this.f10760y;
            if (f2 != -1.0f) {
                this.f10737ab.setSpan(new ScaleXSpan(f2), length, length2, this.f10744i);
            }
            int i8 = this.f10747l;
            if (i8 != -1) {
                this.f10737ab.setSpan(new C3582e(i8, this.f10748m), length, length2, this.f10744i);
            }
            if (this.f10761z) {
                this.f10737ab.setSpan(new StrikethroughSpan(), length, length2, this.f10744i);
            }
            if (this.f10710A) {
                this.f10737ab.setSpan(new UnderlineSpan(), length, length2, this.f10744i);
            }
            if (this.f10711B) {
                this.f10737ab.setSpan(new SuperscriptSpan(), length, length2, this.f10744i);
            }
            if (this.f10712C) {
                this.f10737ab.setSpan(new SubscriptSpan(), length, length2, this.f10744i);
            }
            if (this.f10713D) {
                this.f10737ab.setSpan(new StyleSpan(1), length, length2, this.f10744i);
            }
            if (this.f10714E) {
                this.f10737ab.setSpan(new StyleSpan(2), length, length2, this.f10744i);
            }
            if (this.f10715F) {
                this.f10737ab.setSpan(new StyleSpan(3), length, length2, this.f10744i);
            }
            String str = this.f10716G;
            if (str != null) {
                this.f10737ab.setSpan(new TypefaceSpan(str), length, length2, this.f10744i);
            }
            Typeface typeface = this.f10717H;
            if (typeface != null) {
                this.f10737ab.setSpan(new CustomTypefaceSpan(typeface), length, length2, this.f10744i);
            }
            Layout.Alignment alignment = this.f10718I;
            if (alignment != null) {
                this.f10737ab.setSpan(new AlignmentSpan.Standard(alignment), length, length2, this.f10744i);
            }
            ClickableSpan clickableSpan = this.f10720K;
            if (clickableSpan != null) {
                this.f10737ab.setSpan(clickableSpan, length, length2, this.f10744i);
            }
            String str2 = this.f10721L;
            if (str2 != null) {
                this.f10737ab.setSpan(new URLSpan(str2), length, length2, this.f10744i);
            }
            float f3 = this.f10722M;
            if (f3 != -1.0f) {
                this.f10737ab.setSpan(new MaskFilterSpan(new BlurMaskFilter(f3, this.f10723N)), length, length2, this.f10744i);
            }
            Shader shader = this.f10724O;
            if (shader != null) {
                this.f10737ab.setSpan(new C3584g(shader), length, length2, this.f10744i);
            }
            float f4 = this.f10725P;
            if (f4 != -1.0f) {
                this.f10737ab.setSpan(new C3585h(f4, this.f10726Q, this.f10727R, this.f10728S), length, length2, this.f10744i);
            }
            Object[] objArr = this.f10729T;
            if (objArr != null) {
                for (Object obj : objArr) {
                    this.f10737ab.setSpan(obj, length, length2, this.f10744i);
                }
            }
        }
    }

    /* renamed from: n */
    private void m59877n() {
        int length = this.f10737ab.length();
        this.f10743h = "<img>";
        m59878m();
        int length2 = this.f10737ab.length();
        Bitmap bitmap = this.f10730U;
        if (bitmap != null) {
            this.f10737ab.setSpan(new C3581d(bitmap, this.f10734Y), length, length2, this.f10744i);
            return;
        }
        Drawable drawable = this.f10731V;
        if (drawable != null) {
            this.f10737ab.setSpan(new C3581d(drawable, this.f10734Y), length, length2, this.f10744i);
            return;
        }
        Uri uri = this.f10732W;
        if (uri != null) {
            this.f10737ab.setSpan(new C3581d(uri, this.f10734Y), length, length2, this.f10744i);
            return;
        }
        int i = this.f10733X;
        if (i != -1) {
            this.f10737ab.setSpan(new C3581d(i, this.f10734Y), length, length2, this.f10744i);
        }
    }

    /* renamed from: o */
    private void m59876o() {
        int length = this.f10737ab.length();
        this.f10743h = "< >";
        m59878m();
        this.f10737ab.setSpan(new C3586i(this.f10735Z, this.f10736aa), length, this.f10737ab.length(), this.f10744i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$j */
    /* loaded from: classes2.dex */
    public static class C3587j extends ReplacementSpan {

        /* renamed from: a */
        static final int f10791a = 2;

        /* renamed from: b */
        static final int f10792b = 3;

        /* renamed from: c */
        final int f10793c;

        C3587j(int i) {
            this.f10793c = i;
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@AbstractC0208af Paint paint, CharSequence charSequence, int i, int i2, @AbstractC0209ag Paint.FontMetricsInt fontMetricsInt) {
            if (paint != null) {
                return (int) paint.measureText(charSequence.subSequence(i, i2).toString());
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@AbstractC0208af Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @AbstractC0208af Paint paint) {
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
    /* renamed from: com.blankj.utilcode.util.SpanUtils$e */
    /* loaded from: classes2.dex */
    public static class C3582e implements LineHeightSpan {

        /* renamed from: a */
        static final int f10776a = 2;

        /* renamed from: b */
        static final int f10777b = 3;

        /* renamed from: d */
        static Paint.FontMetricsInt f10778d;

        /* renamed from: c */
        final int f10779c;

        /* renamed from: e */
        private final int f10780e;

        C3582e(int i, int i2) {
            this.f10780e = i;
            this.f10779c = i2;
        }

        @Override // android.text.style.LineHeightSpan
        public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
            C3616af.m59400e(fontMetricsInt, f10778d);
            Paint.FontMetricsInt fontMetricsInt2 = f10778d;
            if (fontMetricsInt2 == null) {
                f10778d = new Paint.FontMetricsInt();
                f10778d.top = fontMetricsInt.top;
                f10778d.ascent = fontMetricsInt.ascent;
                f10778d.descent = fontMetricsInt.descent;
                f10778d.bottom = fontMetricsInt.bottom;
                f10778d.leading = fontMetricsInt.leading;
            } else {
                fontMetricsInt.top = fontMetricsInt2.top;
                fontMetricsInt.ascent = f10778d.ascent;
                fontMetricsInt.descent = f10778d.descent;
                fontMetricsInt.bottom = f10778d.bottom;
                fontMetricsInt.leading = f10778d.leading;
            }
            int i5 = this.f10780e - (((fontMetricsInt.descent + i4) - fontMetricsInt.ascent) - i3);
            if (i5 > 0) {
                int i6 = this.f10779c;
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
            int i8 = this.f10780e - (((i4 + fontMetricsInt.bottom) - fontMetricsInt.top) - i3);
            if (i8 > 0) {
                int i9 = this.f10779c;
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
                f10778d = null;
            }
            C3616af.m59400e(fontMetricsInt, f10778d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$i */
    /* loaded from: classes2.dex */
    public static class C3586i extends ReplacementSpan {

        /* renamed from: a */
        private final int f10789a;

        /* renamed from: b */
        private final Paint f10790b;

        private C3586i(int i) {
            this(i, 0);
        }

        private C3586i(int i, int i2) {
            this.f10790b = new Paint();
            this.f10789a = i;
            this.f10790b.setColor(i2);
            this.f10790b.setStyle(Paint.Style.FILL);
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@AbstractC0208af Paint paint, CharSequence charSequence, @AbstractC0250x(m72204a = 0) int i, @AbstractC0250x(m72204a = 0) int i2, @AbstractC0209ag Paint.FontMetricsInt fontMetricsInt) {
            if (paint != null) {
                return this.f10789a;
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@AbstractC0208af Canvas canvas, CharSequence charSequence, @AbstractC0250x(m72204a = 0) int i, @AbstractC0250x(m72204a = 0) int i2, float f, int i3, int i4, int i5, @AbstractC0208af Paint paint) {
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (paint != null) {
                canvas.drawRect(f, i3, f + this.f10789a, i5, this.f10790b);
            } else {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$f */
    /* loaded from: classes2.dex */
    public static class C3583f implements LeadingMarginSpan {

        /* renamed from: a */
        private final int f10781a;

        /* renamed from: b */
        private final int f10782b;

        /* renamed from: c */
        private final int f10783c;

        private C3583f(int i, int i2, int i3) {
            this.f10781a = i;
            this.f10782b = i2;
            this.f10783c = i3;
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return this.f10782b + this.f10783c;
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
            Paint.Style style = paint.getStyle();
            int color = paint.getColor();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f10781a);
            canvas.drawRect(i, i3, i + (this.f10782b * i2), i5, paint);
            paint.setStyle(style);
            paint.setColor(color);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$b */
    /* loaded from: classes2.dex */
    public static class C3579b implements LeadingMarginSpan {

        /* renamed from: a */
        private final int f10763a;

        /* renamed from: b */
        private final int f10764b;

        /* renamed from: c */
        private final int f10765c;

        /* renamed from: d */
        private Path f10766d;

        private C3579b(int i, int i2, int i3) {
            this.f10766d = null;
            this.f10763a = i;
            this.f10764b = i2;
            this.f10765c = i3;
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return (this.f10764b * 2) + this.f10765c;
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
            if (((Spanned) charSequence).getSpanStart(this) == i6) {
                Paint.Style style = paint.getStyle();
                int color = paint.getColor();
                paint.setColor(this.f10763a);
                paint.setStyle(Paint.Style.FILL);
                if (canvas.isHardwareAccelerated()) {
                    if (this.f10766d == null) {
                        this.f10766d = new Path();
                        this.f10766d.addCircle(0.0f, 0.0f, this.f10764b, Path.Direction.CW);
                    }
                    canvas.save();
                    canvas.translate(i + (i2 * this.f10764b), (i3 + i5) / 2.0f);
                    canvas.drawPath(this.f10766d, paint);
                    canvas.restore();
                } else {
                    int i8 = this.f10764b;
                    canvas.drawCircle(i + (i2 * i8), (i3 + i5) / 2.0f, i8, paint);
                }
                paint.setColor(color);
                paint.setStyle(style);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ParcelCreator"})
    /* loaded from: classes2.dex */
    public static class CustomTypefaceSpan extends TypefaceSpan {

        /* renamed from: a */
        private final Typeface f10762a;

        private CustomTypefaceSpan(Typeface typeface) {
            super("");
            this.f10762a = typeface;
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            m59875a(textPaint, this.f10762a);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            m59875a(textPaint, this.f10762a);
        }

        /* renamed from: a */
        private void m59875a(Paint paint, Typeface typeface) {
            Typeface typeface2 = paint.getTypeface();
            int style = (typeface2 == null ? 0 : typeface2.getStyle()) & (typeface.getStyle() ^ (-1));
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
    /* renamed from: com.blankj.utilcode.util.SpanUtils$d */
    /* loaded from: classes2.dex */
    public static class C3581d extends AbstractC3580c {

        /* renamed from: f */
        private Drawable f10773f;

        /* renamed from: g */
        private Uri f10774g;

        /* renamed from: h */
        private int f10775h;

        private C3581d(Bitmap bitmap, int i) {
            super(i);
            this.f10773f = new BitmapDrawable(Utils.m59791a().getResources(), bitmap);
            Drawable drawable = this.f10773f;
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f10773f.getIntrinsicHeight());
        }

        private C3581d(Drawable drawable, int i) {
            super(i);
            this.f10773f = drawable;
            Drawable drawable2 = this.f10773f;
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.f10773f.getIntrinsicHeight());
        }

        private C3581d(Uri uri, int i) {
            super(i);
            this.f10774g = uri;
        }

        private C3581d(@AbstractC0242p int i, int i2) {
            super(i2);
            this.f10775h = i;
        }

        @Override // com.blankj.utilcode.util.SpanUtils.AbstractC3580c
        /* renamed from: a */
        public Drawable mo59873a() {
            Drawable drawable;
            Exception e;
            Drawable drawable2 = this.f10773f;
            if (drawable2 != null) {
                return drawable2;
            }
            BitmapDrawable bitmapDrawable = null;
            if (this.f10774g != null) {
                try {
                    InputStream openInputStream = Utils.m59791a().getContentResolver().openInputStream(this.f10774g);
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(Utils.m59791a().getResources(), BitmapFactory.decodeStream(openInputStream));
                    try {
                        bitmapDrawable2.setBounds(0, 0, bitmapDrawable2.getIntrinsicWidth(), bitmapDrawable2.getIntrinsicHeight());
                        if (openInputStream != null) {
                            openInputStream.close();
                        }
                        return bitmapDrawable2;
                    } catch (Exception e2) {
                        e = e2;
                        bitmapDrawable = bitmapDrawable2;
                        Log.e("sms", "Failed to loaded content " + this.f10774g, e);
                        return bitmapDrawable;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } else {
                try {
                    drawable = ContextCompat.getDrawable(Utils.m59791a(), this.f10775h);
                    try {
                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        return drawable;
                    } catch (Exception unused) {
                        Log.e("sms", "Unable to find resource: " + this.f10775h);
                        return drawable;
                    }
                } catch (Exception unused2) {
                    drawable = null;
                }
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.SpanUtils$c */
    /* loaded from: classes2.dex */
    static abstract class AbstractC3580c extends ReplacementSpan {

        /* renamed from: a */
        static final int f10767a = 0;

        /* renamed from: b */
        static final int f10768b = 1;

        /* renamed from: c */
        static final int f10769c = 2;

        /* renamed from: d */
        static final int f10770d = 3;

        /* renamed from: e */
        final int f10771e;

        /* renamed from: f */
        private WeakReference<Drawable> f10772f;

        /* renamed from: a */
        public abstract Drawable mo59873a();

        private AbstractC3580c() {
            this.f10771e = 0;
        }

        private AbstractC3580c(int i) {
            this.f10771e = i;
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@AbstractC0208af Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
            int i3;
            if (paint != null) {
                Rect bounds = m59874b().getBounds();
                if (fontMetricsInt != null && (i3 = fontMetricsInt.bottom - fontMetricsInt.top) < bounds.height()) {
                    int i4 = this.f10771e;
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
        public void draw(@AbstractC0208af Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @AbstractC0208af Paint paint) {
            float f2;
            int height;
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (paint != null) {
                Drawable b = m59874b();
                Rect bounds = b.getBounds();
                canvas.save();
                if (bounds.height() < i5 - i3) {
                    int i6 = this.f10771e;
                    if (i6 == 3) {
                        f2 = i3;
                    } else {
                        if (i6 == 2) {
                            height = ((i5 + i3) - bounds.height()) / 2;
                        } else if (i6 == 1) {
                            f2 = i4 - bounds.height();
                        } else {
                            height = i5 - bounds.height();
                        }
                        f2 = height;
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
        private Drawable m59874b() {
            WeakReference<Drawable> weakReference = this.f10772f;
            Drawable drawable = weakReference != null ? weakReference.get() : null;
            if (drawable != null) {
                return drawable;
            }
            Drawable a = mo59873a();
            this.f10772f = new WeakReference<>(a);
            return a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$g */
    /* loaded from: classes2.dex */
    public static class C3584g extends CharacterStyle implements UpdateAppearance {

        /* renamed from: a */
        private Shader f10784a;

        private C3584g(Shader shader) {
            this.f10784a = shader;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShader(this.f10784a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.SpanUtils$h */
    /* loaded from: classes2.dex */
    public static class C3585h extends CharacterStyle implements UpdateAppearance {

        /* renamed from: a */
        private float f10785a;

        /* renamed from: b */
        private float f10786b;

        /* renamed from: c */
        private float f10787c;

        /* renamed from: d */
        private int f10788d;

        private C3585h(float f, float f2, float f3, int i) {
            this.f10785a = f;
            this.f10786b = f2;
            this.f10787c = f3;
            this.f10788d = i;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShadowLayer(this.f10785a, this.f10786b, this.f10787c, this.f10788d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SerializableSpannableStringBuilder extends SpannableStringBuilder implements Serializable {
        private static final long serialVersionUID = 4909567650765875771L;

        private SerializableSpannableStringBuilder() {
        }
    }

    /* renamed from: a */
    public static SpanUtils m59910a(TextView textView) {
        return new SpanUtils(textView);
    }
}
