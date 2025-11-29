package a.b.i.g;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.o0;
import a.b.a.r;
import a.b.a.s0;
import a.b.a.w0;
import a.b.i.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Handler;
import android.support.v4.content.m.g;
import android.text.TextPaint;
import android.util.Log;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: TextAppearance.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b {
    private static final String p = "TextAppearance";
    private static final int q = 1;
    private static final int r = 2;
    private static final int s = 3;

    /* renamed from: a  reason: collision with root package name */
    public final float f130a;
    @h0

    /* renamed from: b  reason: collision with root package name */
    public final ColorStateList f131b;
    @h0

    /* renamed from: c  reason: collision with root package name */
    public final ColorStateList f132c;
    @h0

    /* renamed from: d  reason: collision with root package name */
    public final ColorStateList f133d;

    /* renamed from: e  reason: collision with root package name */
    public final int f134e;

    /* renamed from: f  reason: collision with root package name */
    public final int f135f;
    @h0

    /* renamed from: g  reason: collision with root package name */
    public final String f136g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f137h;
    @h0

    /* renamed from: i  reason: collision with root package name */
    public final ColorStateList f138i;

    /* renamed from: j  reason: collision with root package name */
    public final float f139j;

    /* renamed from: k  reason: collision with root package name */
    public final float f140k;
    public final float l;
    @r
    private final int m;
    private boolean n = false;
    @h0
    private Typeface o;

    public b(Context context, @s0 int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, a.n.TextAppearance);
        this.f130a = obtainStyledAttributes.getDimension(a.n.TextAppearance_android_textSize, CropImageView.DEFAULT_ASPECT_RATIO);
        this.f131b = a.b.i.g.a.a(context, obtainStyledAttributes, a.n.TextAppearance_android_textColor);
        this.f132c = a.b.i.g.a.a(context, obtainStyledAttributes, a.n.TextAppearance_android_textColorHint);
        this.f133d = a.b.i.g.a.a(context, obtainStyledAttributes, a.n.TextAppearance_android_textColorLink);
        this.f134e = obtainStyledAttributes.getInt(a.n.TextAppearance_android_textStyle, 0);
        this.f135f = obtainStyledAttributes.getInt(a.n.TextAppearance_android_typeface, 1);
        int a2 = a.b.i.g.a.a(obtainStyledAttributes, a.n.TextAppearance_fontFamily, a.n.TextAppearance_android_fontFamily);
        this.m = obtainStyledAttributes.getResourceId(a2, 0);
        this.f136g = obtainStyledAttributes.getString(a2);
        this.f137h = obtainStyledAttributes.getBoolean(a.n.TextAppearance_textAllCaps, false);
        this.f138i = a.b.i.g.a.a(context, obtainStyledAttributes, a.n.TextAppearance_android_shadowColor);
        this.f139j = obtainStyledAttributes.getFloat(a.n.TextAppearance_android_shadowDx, CropImageView.DEFAULT_ASPECT_RATIO);
        this.f140k = obtainStyledAttributes.getFloat(a.n.TextAppearance_android_shadowDy, CropImageView.DEFAULT_ASPECT_RATIO);
        this.l = obtainStyledAttributes.getFloat(a.n.TextAppearance_android_shadowRadius, CropImageView.DEFAULT_ASPECT_RATIO);
        obtainStyledAttributes.recycle();
    }

    public void b(Context context, TextPaint textPaint, g.a aVar) {
        c(context, textPaint, aVar);
        ColorStateList colorStateList = this.f131b;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f2 = this.l;
        float f3 = this.f139j;
        float f4 = this.f140k;
        ColorStateList colorStateList2 = this.f138i;
        textPaint.setShadowLayer(f2, f3, f4, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void c(Context context, TextPaint textPaint, @h0 g.a aVar) {
        if (c.a()) {
            a(textPaint, a(context));
            return;
        }
        a(context, textPaint, aVar);
        if (!this.n) {
            a(textPaint, this.o);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TextAppearance.java */
    /* loaded from: classes.dex */
    public class a extends g.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextPaint f141a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g.a f142b;

        a(TextPaint textPaint, g.a aVar) {
            this.f141a = textPaint;
            this.f142b = aVar;
        }

        public void a(@g0 Typeface typeface) {
            b bVar = b.this;
            bVar.o = Typeface.create(typeface, bVar.f134e);
            b.this.a(this.f141a, typeface);
            b.this.n = true;
            this.f142b.a(typeface);
        }

        public void a(int i2) {
            b.this.a();
            b.this.n = true;
            this.f142b.a(i2);
        }
    }

    @g0
    @w0
    public Typeface a(Context context) {
        if (this.n) {
            return this.o;
        }
        if (!context.isRestricted()) {
            try {
                this.o = g.a(context, this.m);
                if (this.o != null) {
                    this.o = Typeface.create(this.o, this.f134e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e2) {
                Log.d(p, "Error loading font " + this.f136g, e2);
            }
        }
        a();
        this.n = true;
        return this.o;
    }

    public void a(Context context, TextPaint textPaint, @g0 g.a aVar) {
        if (this.n) {
            a(textPaint, this.o);
            return;
        }
        a();
        if (context.isRestricted()) {
            this.n = true;
            a(textPaint, this.o);
            return;
        }
        try {
            g.a(context, this.m, new a(textPaint, aVar), (Handler) null);
        } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
        } catch (Exception e2) {
            Log.d(p, "Error loading font " + this.f136g, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.o == null) {
            this.o = Typeface.create(this.f136g, this.f134e);
        }
        if (this.o == null) {
            int i2 = this.f135f;
            if (i2 == 1) {
                this.o = Typeface.SANS_SERIF;
            } else if (i2 == 2) {
                this.o = Typeface.SERIF;
            } else if (i2 != 3) {
                this.o = Typeface.DEFAULT;
            } else {
                this.o = Typeface.MONOSPACE;
            }
            Typeface typeface = this.o;
            if (typeface != null) {
                this.o = Typeface.create(typeface, this.f134e);
            }
        }
    }

    public void a(@g0 TextPaint textPaint, @g0 Typeface typeface) {
        textPaint.setTypeface(typeface);
        int style = (typeface.getStyle() ^ (-1)) & this.f134e;
        textPaint.setFakeBoldText((style & 1) != 0);
        textPaint.setTextSkewX((style & 2) != 0 ? -0.25f : CropImageView.DEFAULT_ASPECT_RATIO);
        textPaint.setTextSize(this.f130a);
    }
}
