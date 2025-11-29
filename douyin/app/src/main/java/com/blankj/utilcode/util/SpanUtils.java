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
import java.io.InputStream;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class SpanUtils {
    private static final int b0 = -16777217;
    public static final int c0 = 0;
    public static final int d0 = 1;
    public static final int e0 = 2;
    public static final int f0 = 3;
    private static final String g0 = System.getProperty("line.separator");
    private String A;
    private Typeface B;
    private Layout.Alignment C;
    private int D;
    private ClickableSpan E;
    private String F;
    private float G;
    private BlurMaskFilter.Blur H;
    private Shader I;
    private float J;
    private float K;
    private float L;
    private int M;
    private Object[] N;
    private Bitmap O;
    private Drawable P;
    private Uri Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private g V;
    private boolean W;
    private int X;
    private final int Y;
    private final int Z;

    /* renamed from: a  reason: collision with root package name */
    private TextView f3511a;
    private final int a0;

    /* renamed from: b  reason: collision with root package name */
    private CharSequence f3512b;

    /* renamed from: c  reason: collision with root package name */
    private int f3513c;

    /* renamed from: d  reason: collision with root package name */
    private int f3514d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private boolean q;
    private float r;
    private float s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Align {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ParcelCreator"})
    /* loaded from: classes.dex */
    public static class CustomTypefaceSpan extends TypefaceSpan {
        private final Typeface o0;

        /* synthetic */ CustomTypefaceSpan(Typeface typeface, a aVar) {
            this(typeface);
        }

        private void a(Paint paint, Typeface typeface) {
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

        @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            a(textPaint, this.o0);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            a(textPaint, this.o0);
        }

        private CustomTypefaceSpan(Typeface typeface) {
            super("");
            this.o0 = typeface;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends ClickableSpan {
        final /* synthetic */ int o0;
        final /* synthetic */ boolean p0;
        final /* synthetic */ View.OnClickListener q0;

        a(int i, boolean z, View.OnClickListener onClickListener) {
            this.o0 = i;
            this.p0 = z;
            this.q0 = onClickListener;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            if (view != null) {
                View.OnClickListener onClickListener = this.q0;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            }
            throw new NullPointerException("Argument 'widget' of type View (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            if (textPaint != null) {
                textPaint.setColor(this.o0);
                textPaint.setUnderlineText(this.p0);
                return;
            }
            throw new NullPointerException("Argument 'paint' of type TextPaint (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b implements LeadingMarginSpan {
        private final int o0;
        private final int p0;
        private final int q0;
        private Path r0;

        /* synthetic */ b(int i, int i2, int i3, a aVar) {
            this(i, i2, i3);
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
            if (((Spanned) charSequence).getSpanStart(this) == i6) {
                Paint.Style style = paint.getStyle();
                int color = paint.getColor();
                paint.setColor(this.o0);
                paint.setStyle(Paint.Style.FILL);
                if (canvas.isHardwareAccelerated()) {
                    if (this.r0 == null) {
                        this.r0 = new Path();
                        this.r0.addCircle(0.0f, 0.0f, this.p0, Path.Direction.CW);
                    }
                    canvas.save();
                    canvas.translate(i + (i2 * this.p0), (i3 + i5) / 2.0f);
                    canvas.drawPath(this.r0, paint);
                    canvas.restore();
                } else {
                    int i8 = this.p0;
                    canvas.drawCircle(i + (i2 * i8), (i3 + i5) / 2.0f, i8, paint);
                }
                paint.setColor(color);
                paint.setStyle(style);
            }
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return (this.p0 * 2) + this.q0;
        }

        private b(int i, int i2, int i3) {
            this.r0 = null;
            this.o0 = i;
            this.p0 = i2;
            this.q0 = i3;
        }
    }

    /* loaded from: classes.dex */
    static abstract class c extends ReplacementSpan {
        static final int q0 = 0;
        static final int r0 = 1;
        static final int s0 = 2;
        static final int t0 = 3;
        final int o0;
        private WeakReference<Drawable> p0;

        /* synthetic */ c(int i, a aVar) {
            this(i);
        }

        private Drawable b() {
            WeakReference<Drawable> weakReference = this.p0;
            Drawable drawable = weakReference != null ? weakReference.get() : null;
            if (drawable != null) {
                return drawable;
            }
            Drawable a2 = a();
            this.p0 = new WeakReference<>(a2);
            return a2;
        }

        public abstract Drawable a();

        @Override // android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
            float f2;
            int height;
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            } else if (paint != null) {
                Drawable b2 = b();
                Rect bounds = b2.getBounds();
                canvas.save();
                if (bounds.height() < i5 - i3) {
                    int i6 = this.o0;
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
                b2.draw(canvas);
                canvas.restore();
            } else {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
            int i3;
            if (paint != null) {
                Rect bounds = b().getBounds();
                if (fontMetricsInt != null && (i3 = fontMetricsInt.bottom - fontMetricsInt.top) < bounds.height()) {
                    int i4 = this.o0;
                    if (i4 == 3) {
                        fontMetricsInt.top = fontMetricsInt.top;
                        fontMetricsInt.bottom = bounds.height() + fontMetricsInt.top;
                    } else if (i4 == 2) {
                        int i5 = i3 / 4;
                        fontMetricsInt.top = ((-bounds.height()) / 2) - i5;
                        fontMetricsInt.bottom = (bounds.height() / 2) - i5;
                    } else {
                        int i6 = fontMetricsInt.bottom;
                        fontMetricsInt.top = (-bounds.height()) + i6;
                        fontMetricsInt.bottom = i6;
                    }
                    fontMetricsInt.ascent = fontMetricsInt.top;
                    fontMetricsInt.descent = fontMetricsInt.bottom;
                }
                return bounds.right;
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        private c() {
            this.o0 = 0;
        }

        private c(int i) {
            this.o0 = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d extends c {
        private Drawable u0;
        private Uri v0;
        private int w0;

        /* synthetic */ d(int i, int i2, a aVar) {
            this(i, i2);
        }

        @Override // com.blankj.utilcode.util.SpanUtils.c
        public Drawable a() {
            Drawable drawable;
            Exception e;
            Drawable drawable2 = this.u0;
            if (drawable2 != null) {
                return drawable2;
            }
            BitmapDrawable bitmapDrawable = null;
            if (this.v0 != null) {
                try {
                    InputStream openInputStream = g1.a().getContentResolver().openInputStream(this.v0);
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(g1.a().getResources(), BitmapFactory.decodeStream(openInputStream));
                    try {
                        bitmapDrawable2.setBounds(0, 0, bitmapDrawable2.getIntrinsicWidth(), bitmapDrawable2.getIntrinsicHeight());
                        if (openInputStream != null) {
                            openInputStream.close();
                        }
                        return bitmapDrawable2;
                    } catch (Exception e2) {
                        e = e2;
                        bitmapDrawable = bitmapDrawable2;
                        Log.e("sms", "Failed to loaded content " + this.v0, e);
                        return bitmapDrawable;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } else {
                try {
                    drawable = androidx.core.content.c.c(g1.a(), this.w0);
                    try {
                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        return drawable;
                    } catch (Exception unused) {
                        Log.e("sms", "Unable to find resource: " + this.w0);
                        return drawable;
                    }
                } catch (Exception unused2) {
                    drawable = null;
                }
            }
        }

        /* synthetic */ d(Bitmap bitmap, int i, a aVar) {
            this(bitmap, i);
        }

        /* synthetic */ d(Drawable drawable, int i, a aVar) {
            this(drawable, i);
        }

        /* synthetic */ d(Uri uri, int i, a aVar) {
            this(uri, i);
        }

        private d(Bitmap bitmap, int i) {
            super(i, null);
            this.u0 = new BitmapDrawable(g1.a().getResources(), bitmap);
            Drawable drawable = this.u0;
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.u0.getIntrinsicHeight());
        }

        private d(Drawable drawable, int i) {
            super(i, null);
            this.u0 = drawable;
            Drawable drawable2 = this.u0;
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.u0.getIntrinsicHeight());
        }

        private d(Uri uri, int i) {
            super(i, null);
            this.v0 = uri;
        }

        private d(@DrawableRes int i, int i2) {
            super(i2, null);
            this.w0 = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e implements LineHeightSpan {
        static final int q0 = 2;
        static final int r0 = 3;
        static Paint.FontMetricsInt s0;
        private final int o0;
        final int p0;

        e(int i, int i2) {
            this.o0 = i;
            this.p0 = i2;
        }

        @Override // android.text.style.LineHeightSpan
        public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
            Paint.FontMetricsInt fontMetricsInt2 = s0;
            if (fontMetricsInt2 == null) {
                s0 = new Paint.FontMetricsInt();
                Paint.FontMetricsInt fontMetricsInt3 = s0;
                fontMetricsInt3.top = fontMetricsInt.top;
                fontMetricsInt3.ascent = fontMetricsInt.ascent;
                fontMetricsInt3.descent = fontMetricsInt.descent;
                fontMetricsInt3.bottom = fontMetricsInt.bottom;
                fontMetricsInt3.leading = fontMetricsInt.leading;
            } else {
                fontMetricsInt.top = fontMetricsInt2.top;
                fontMetricsInt.ascent = fontMetricsInt2.ascent;
                fontMetricsInt.descent = fontMetricsInt2.descent;
                fontMetricsInt.bottom = fontMetricsInt2.bottom;
                fontMetricsInt.leading = fontMetricsInt2.leading;
            }
            int i5 = this.o0;
            int i6 = fontMetricsInt.descent;
            int i7 = fontMetricsInt.ascent;
            int i8 = i5 - (((i4 + i6) - i7) - i3);
            if (i8 > 0) {
                int i9 = this.p0;
                if (i9 == 3) {
                    fontMetricsInt.descent = i6 + i8;
                } else if (i9 == 2) {
                    int i10 = i8 / 2;
                    fontMetricsInt.descent = i6 + i10;
                    fontMetricsInt.ascent = i7 - i10;
                } else {
                    fontMetricsInt.ascent = i7 - i8;
                }
            }
            int i11 = this.o0;
            int i12 = fontMetricsInt.bottom;
            int i13 = fontMetricsInt.top;
            int i14 = i11 - (((i4 + i12) - i13) - i3);
            if (i14 > 0) {
                int i15 = this.p0;
                if (i15 == 3) {
                    fontMetricsInt.bottom = i12 + i14;
                } else if (i15 == 2) {
                    int i16 = i14 / 2;
                    fontMetricsInt.bottom = i12 + i16;
                    fontMetricsInt.top = i13 - i16;
                } else {
                    fontMetricsInt.top = i13 - i14;
                }
            }
            if (i2 == ((Spanned) charSequence).getSpanEnd(this)) {
                s0 = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f implements LeadingMarginSpan {
        private final int o0;
        private final int p0;
        private final int q0;

        /* synthetic */ f(int i, int i2, int i3, a aVar) {
            this(i, i2, i3);
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
            Paint.Style style = paint.getStyle();
            int color = paint.getColor();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.o0);
            canvas.drawRect(i, i3, i + (this.p0 * i2), i5, paint);
            paint.setStyle(style);
            paint.setColor(color);
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return this.p0 + this.q0;
        }

        private f(int i, int i2, int i3) {
            this.o0 = i;
            this.p0 = i2;
            this.q0 = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g extends SpannableStringBuilder implements Serializable {
        private static final long serialVersionUID = 4909567650765875771L;

        private g() {
        }

        /* synthetic */ g(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h extends CharacterStyle implements UpdateAppearance {
        private Shader o0;

        /* synthetic */ h(Shader shader, a aVar) {
            this(shader);
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShader(this.o0);
        }

        private h(Shader shader) {
            this.o0 = shader;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class i extends CharacterStyle implements UpdateAppearance {
        private float o0;
        private float p0;
        private float q0;
        private int r0;

        /* synthetic */ i(float f, float f2, float f3, int i, a aVar) {
            this(f, f2, f3, i);
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShadowLayer(this.o0, this.p0, this.q0, this.r0);
        }

        private i(float f, float f2, float f3, int i) {
            this.o0 = f;
            this.p0 = f2;
            this.q0 = f3;
            this.r0 = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class j extends ReplacementSpan {
        private final int o0;
        private final Paint p0;

        /* synthetic */ j(int i, int i2, a aVar) {
            this(i, i2);
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            } else if (paint != null) {
                canvas.drawRect(f, i3, f + this.o0, i5, this.p0);
            } else {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            if (paint != null) {
                return this.o0;
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        private j(int i) {
            this(i, 0);
        }

        private j(int i, int i2) {
            this.p0 = new Paint();
            this.o0 = i;
            this.p0.setColor(i2);
            this.p0.setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k extends ReplacementSpan {
        static final int p0 = 2;
        static final int q0 = 3;
        final int o0;

        k(int i) {
            this.o0 = i;
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            } else if (paint != null) {
                CharSequence subSequence = charSequence.subSequence(i, i2);
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                canvas.drawText(subSequence.toString(), f, i4 - (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - ((i5 + i3) / 2)), paint);
            } else {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            if (paint != null) {
                return (int) paint.measureText(charSequence.subSequence(i, i2).toString());
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    private SpanUtils(TextView textView) {
        this();
        this.f3511a = textView;
    }

    public static SpanUtils a(TextView textView) {
        return new SpanUtils(textView);
    }

    private void k(int i2) {
        k();
        this.X = i2;
    }

    private void l() {
        this.f3513c = 33;
        this.f3514d = b0;
        this.e = b0;
        this.f = -1;
        this.h = b0;
        this.k = -1;
        this.m = b0;
        this.p = -1;
        this.r = -1.0f;
        this.s = -1.0f;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = -1;
        this.E = null;
        this.F = null;
        this.G = -1.0f;
        this.I = null;
        this.J = -1.0f;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = -1;
        this.T = -1;
    }

    private void m() {
        TextView textView = this.f3511a;
        if (textView != null && textView.getMovementMethod() == null) {
            this.f3511a.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    private void n() {
        if (this.f3512b.length() != 0) {
            int length = this.V.length();
            if (length == 0 && this.f != -1) {
                this.V.append((CharSequence) Character.toString((char) 2)).append((CharSequence) "\n").setSpan(new AbsoluteSizeSpan(0), 0, 2, 33);
                length = 2;
            }
            this.V.append(this.f3512b);
            int length2 = this.V.length();
            int i2 = this.D;
            if (i2 != -1) {
                this.V.setSpan(new k(i2), length, length2, this.f3513c);
            }
            int i3 = this.f3514d;
            if (i3 != b0) {
                this.V.setSpan(new ForegroundColorSpan(i3), length, length2, this.f3513c);
            }
            int i4 = this.e;
            if (i4 != b0) {
                this.V.setSpan(new BackgroundColorSpan(i4), length, length2, this.f3513c);
            }
            int i5 = this.k;
            if (i5 != -1) {
                this.V.setSpan(new LeadingMarginSpan.Standard(i5, this.l), length, length2, this.f3513c);
            }
            int i6 = this.h;
            if (i6 != b0) {
                this.V.setSpan(new f(i6, this.i, this.j, null), length, length2, this.f3513c);
            }
            int i7 = this.m;
            if (i7 != b0) {
                this.V.setSpan(new b(i7, this.n, this.o, null), length, length2, this.f3513c);
            }
            int i8 = this.p;
            if (i8 != -1) {
                this.V.setSpan(new AbsoluteSizeSpan(i8, this.q), length, length2, this.f3513c);
            }
            float f2 = this.r;
            if (f2 != -1.0f) {
                this.V.setSpan(new RelativeSizeSpan(f2), length, length2, this.f3513c);
            }
            float f3 = this.s;
            if (f3 != -1.0f) {
                this.V.setSpan(new ScaleXSpan(f3), length, length2, this.f3513c);
            }
            int i9 = this.f;
            if (i9 != -1) {
                this.V.setSpan(new e(i9, this.g), length, length2, this.f3513c);
            }
            if (this.t) {
                this.V.setSpan(new StrikethroughSpan(), length, length2, this.f3513c);
            }
            if (this.u) {
                this.V.setSpan(new UnderlineSpan(), length, length2, this.f3513c);
            }
            if (this.v) {
                this.V.setSpan(new SuperscriptSpan(), length, length2, this.f3513c);
            }
            if (this.w) {
                this.V.setSpan(new SubscriptSpan(), length, length2, this.f3513c);
            }
            if (this.x) {
                this.V.setSpan(new StyleSpan(1), length, length2, this.f3513c);
            }
            if (this.y) {
                this.V.setSpan(new StyleSpan(2), length, length2, this.f3513c);
            }
            if (this.z) {
                this.V.setSpan(new StyleSpan(3), length, length2, this.f3513c);
            }
            String str = this.A;
            if (str != null) {
                this.V.setSpan(new TypefaceSpan(str), length, length2, this.f3513c);
            }
            Typeface typeface = this.B;
            if (typeface != null) {
                this.V.setSpan(new CustomTypefaceSpan(typeface, null), length, length2, this.f3513c);
            }
            Layout.Alignment alignment = this.C;
            if (alignment != null) {
                this.V.setSpan(new AlignmentSpan.Standard(alignment), length, length2, this.f3513c);
            }
            ClickableSpan clickableSpan = this.E;
            if (clickableSpan != null) {
                this.V.setSpan(clickableSpan, length, length2, this.f3513c);
            }
            String str2 = this.F;
            if (str2 != null) {
                this.V.setSpan(new URLSpan(str2), length, length2, this.f3513c);
            }
            float f4 = this.G;
            if (f4 != -1.0f) {
                this.V.setSpan(new MaskFilterSpan(new BlurMaskFilter(f4, this.H)), length, length2, this.f3513c);
            }
            Shader shader = this.I;
            if (shader != null) {
                this.V.setSpan(new h(shader, null), length, length2, this.f3513c);
            }
            float f5 = this.J;
            if (f5 != -1.0f) {
                this.V.setSpan(new i(f5, this.K, this.L, this.M, null), length, length2, this.f3513c);
            }
            Object[] objArr = this.N;
            if (objArr != null) {
                for (Object obj : objArr) {
                    this.V.setSpan(obj, length, length2, this.f3513c);
                }
            }
        }
    }

    private void o() {
        int length = this.V.length();
        this.f3512b = "<img>";
        n();
        int length2 = this.V.length();
        Bitmap bitmap = this.O;
        if (bitmap != null) {
            this.V.setSpan(new d(bitmap, this.S, (a) null), length, length2, this.f3513c);
            return;
        }
        Drawable drawable = this.P;
        if (drawable != null) {
            this.V.setSpan(new d(drawable, this.S, (a) null), length, length2, this.f3513c);
            return;
        }
        Uri uri = this.Q;
        if (uri != null) {
            this.V.setSpan(new d(uri, this.S, (a) null), length, length2, this.f3513c);
            return;
        }
        int i2 = this.R;
        if (i2 != -1) {
            this.V.setSpan(new d(i2, this.S, (a) null), length, length2, this.f3513c);
        }
    }

    private void p() {
        int length = this.V.length();
        this.f3512b = "< >";
        n();
        this.V.setSpan(new j(this.T, this.U, null), length, this.V.length(), this.f3513c);
    }

    public SpanUtils b(@ColorInt int i2, @IntRange(from = 1) int i3, @IntRange(from = 0) int i4) {
        this.h = i2;
        this.i = i3;
        this.j = i4;
        return this;
    }

    public SpanUtils c(@ColorInt int i2) {
        this.e = i2;
        return this;
    }

    public SpanUtils d(@IntRange(from = 0) int i2, int i3) {
        this.f = i2;
        this.g = i3;
        return this;
    }

    public SpanUtils e(int i2) {
        this.f3513c = i2;
        return this;
    }

    public SpanUtils f(@IntRange(from = 0) int i2) {
        return a(i2, false);
    }

    public SpanUtils g(@ColorInt int i2) {
        this.f3514d = i2;
        return this;
    }

    public SpanUtils h(@IntRange(from = 0) int i2) {
        return d(i2, 2);
    }

    public SpanUtils i(@ColorInt int i2) {
        return b(i2, 2, 2);
    }

    public SpanUtils j() {
        this.u = true;
        return this;
    }

    public SpanUtils a(@ColorInt int i2, @IntRange(from = 0) int i3, @IntRange(from = 0) int i4) {
        this.m = i2;
        this.n = i3;
        this.o = i4;
        return this;
    }

    public SpanUtils c(@IntRange(from = 0) int i2, @IntRange(from = 0) int i3) {
        this.k = i2;
        this.l = i3;
        return this;
    }

    public SpanUtils e() {
        this.z = true;
        return this;
    }

    public SpanUtils f() {
        this.y = true;
        return this;
    }

    public SpanUtils g() {
        this.t = true;
        return this;
    }

    public SpanUtils h() {
        this.w = true;
        return this;
    }

    public SpanUtils i() {
        this.v = true;
        return this;
    }

    public SpanUtils j(int i2) {
        this.D = i2;
        return this;
    }

    public SpanUtils() {
        this.Y = 0;
        this.Z = 1;
        this.a0 = 2;
        this.V = new g(null);
        this.f3512b = "";
        this.X = -1;
        l();
    }

    private void k() {
        if (!this.W) {
            int i2 = this.X;
            if (i2 == 0) {
                n();
            } else if (i2 == 1) {
                o();
            } else if (i2 == 2) {
                p();
            }
            l();
        }
    }

    public SpanUtils d(@IntRange(from = 0) int i2) {
        return a(0, 3, i2);
    }

    public SpanUtils b(float f2) {
        this.s = f2;
        return this;
    }

    public SpannableStringBuilder c() {
        return this.V;
    }

    public SpanUtils d() {
        this.x = true;
        return this;
    }

    public SpanUtils a(@IntRange(from = 0) int i2, boolean z) {
        this.p = i2;
        this.q = z;
        return this;
    }

    public SpanUtils b(@NonNull String str) {
        if (str != null) {
            m();
            this.F = str;
            return this;
        }
        throw new NullPointerException("Argument 'url' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a(float f2) {
        this.r = f2;
        return this;
    }

    public SpanUtils a(@NonNull String str) {
        if (str != null) {
            this.A = str;
            return this;
        }
        throw new NullPointerException("Argument 'fontFamily' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils b(@NonNull CharSequence charSequence) {
        if (charSequence != null) {
            k(0);
            this.f3512b = ((Object) charSequence) + g0;
            return this;
        }
        throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a(@NonNull Typeface typeface) {
        if (typeface != null) {
            this.B = typeface;
            return this;
        }
        throw new NullPointerException("Argument 'typeface' of type Typeface (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils b(@IntRange(from = 0) int i2) {
        return b(i2, 0);
    }

    public SpanUtils a(@NonNull Layout.Alignment alignment) {
        if (alignment != null) {
            this.C = alignment;
            return this;
        }
        throw new NullPointerException("Argument 'alignment' of type Alignment (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils b(@IntRange(from = 0) int i2, @ColorInt int i3) {
        k(2);
        this.T = i2;
        this.U = i3;
        return this;
    }

    public SpanUtils a(@NonNull ClickableSpan clickableSpan) {
        if (clickableSpan != null) {
            m();
            this.E = clickableSpan;
            return this;
        }
        throw new NullPointerException("Argument 'clickSpan' of type ClickableSpan (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpannableStringBuilder b() {
        k();
        TextView textView = this.f3511a;
        if (textView != null) {
            textView.setText(this.V);
        }
        this.W = true;
        return this.V;
    }

    public SpanUtils a(@ColorInt int i2, boolean z, View.OnClickListener onClickListener) {
        m();
        this.E = new a(i2, z, onClickListener);
        return this;
    }

    public SpanUtils a(@FloatRange(from = 0.0d, fromInclusive = false) float f2, BlurMaskFilter.Blur blur) {
        this.G = f2;
        this.H = blur;
        return this;
    }

    public SpanUtils a(@NonNull Shader shader) {
        if (shader != null) {
            this.I = shader;
            return this;
        }
        throw new NullPointerException("Argument 'shader' of type Shader (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a(@FloatRange(from = 0.0d, fromInclusive = false) float f2, float f3, float f4, int i2) {
        this.J = f2;
        this.K = f3;
        this.L = f4;
        this.M = i2;
        return this;
    }

    public SpanUtils a(@NonNull Object... objArr) {
        if (objArr != null) {
            if (objArr.length > 0) {
                this.N = objArr;
            }
            return this;
        }
        throw new NullPointerException("Argument 'spans' of type Object[] (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a(@NonNull CharSequence charSequence) {
        if (charSequence != null) {
            k(0);
            this.f3512b = charSequence;
            return this;
        }
        throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a() {
        k(0);
        this.f3512b = g0;
        return this;
    }

    public SpanUtils a(@NonNull Bitmap bitmap) {
        if (bitmap != null) {
            return a(bitmap, 0);
        }
        throw new NullPointerException("Argument 'bitmap' of type Bitmap (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a(@NonNull Bitmap bitmap, int i2) {
        if (bitmap != null) {
            k(1);
            this.O = bitmap;
            this.S = i2;
            return this;
        }
        throw new NullPointerException("Argument 'bitmap' of type Bitmap (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a(@NonNull Drawable drawable) {
        if (drawable != null) {
            return a(drawable, 0);
        }
        throw new NullPointerException("Argument 'drawable' of type Drawable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a(@NonNull Drawable drawable, int i2) {
        if (drawable != null) {
            k(1);
            this.P = drawable;
            this.S = i2;
            return this;
        }
        throw new NullPointerException("Argument 'drawable' of type Drawable (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a(@NonNull Uri uri) {
        if (uri != null) {
            return a(uri, 0);
        }
        throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a(@NonNull Uri uri, int i2) {
        if (uri != null) {
            k(1);
            this.Q = uri;
            this.S = i2;
            return this;
        }
        throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils a(@DrawableRes int i2) {
        return a(i2, 0);
    }

    public SpanUtils a(@DrawableRes int i2, int i3) {
        k(1);
        this.R = i2;
        this.S = i3;
        return this;
    }
}
