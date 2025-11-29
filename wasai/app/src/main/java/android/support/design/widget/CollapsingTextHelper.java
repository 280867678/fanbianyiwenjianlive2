package android.support.design.widget;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.support.design.p015a.AnimationUtils;
import android.support.p025v4.p028b.C0300a;
import android.support.p025v4.p032e.TextDirectionHeuristicsCompat;
import android.support.p025v4.view.GravityCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.widget.TintTypedArray;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;

/* renamed from: android.support.design.widget.c */
/* loaded from: classes.dex */
public final class CollapsingTextHelper {

    /* renamed from: a */
    private static final boolean f1358a;

    /* renamed from: b */
    private static final Paint f1359b;

    /* renamed from: A */
    private boolean f1360A;

    /* renamed from: B */
    private Bitmap f1361B;

    /* renamed from: C */
    private Paint f1362C;

    /* renamed from: D */
    private float f1363D;

    /* renamed from: E */
    private float f1364E;

    /* renamed from: F */
    private float f1365F;

    /* renamed from: G */
    private float f1366G;

    /* renamed from: H */
    private int[] f1367H;

    /* renamed from: I */
    private boolean f1368I;

    /* renamed from: L */
    private TimeInterpolator f1371L;

    /* renamed from: M */
    private TimeInterpolator f1372M;

    /* renamed from: N */
    private float f1373N;

    /* renamed from: O */
    private float f1374O;

    /* renamed from: P */
    private float f1375P;

    /* renamed from: Q */
    private int f1376Q;

    /* renamed from: R */
    private float f1377R;

    /* renamed from: S */
    private float f1378S;

    /* renamed from: T */
    private float f1379T;

    /* renamed from: U */
    private int f1380U;

    /* renamed from: c */
    private final View f1381c;

    /* renamed from: d */
    private boolean f1382d;

    /* renamed from: e */
    private float f1383e;

    /* renamed from: m */
    private ColorStateList f1391m;

    /* renamed from: n */
    private ColorStateList f1392n;

    /* renamed from: o */
    private float f1393o;

    /* renamed from: p */
    private float f1394p;

    /* renamed from: q */
    private float f1395q;

    /* renamed from: r */
    private float f1396r;

    /* renamed from: s */
    private float f1397s;

    /* renamed from: t */
    private float f1398t;

    /* renamed from: u */
    private Typeface f1399u;

    /* renamed from: v */
    private Typeface f1400v;

    /* renamed from: w */
    private Typeface f1401w;

    /* renamed from: x */
    private CharSequence f1402x;

    /* renamed from: y */
    private CharSequence f1403y;

    /* renamed from: z */
    private boolean f1404z;

    /* renamed from: i */
    private int f1387i = 16;

    /* renamed from: j */
    private int f1388j = 16;

    /* renamed from: k */
    private float f1389k = 15.0f;

    /* renamed from: l */
    private float f1390l = 15.0f;

    /* renamed from: J */
    private final TextPaint f1369J = new TextPaint(129);

    /* renamed from: K */
    private final TextPaint f1370K = new TextPaint(this.f1369J);

    /* renamed from: g */
    private final Rect f1385g = new Rect();

    /* renamed from: f */
    private final Rect f1384f = new Rect();

    /* renamed from: h */
    private final RectF f1386h = new RectF();

    static {
        f1358a = Build.VERSION.SDK_INT < 18;
        f1359b = null;
        Paint paint = f1359b;
        if (paint != null) {
            paint.setAntiAlias(true);
            f1359b.setColor(-65281);
        }
    }

    public CollapsingTextHelper(View view) {
        this.f1381c = view;
    }

    /* renamed from: a */
    public void m25087a(TimeInterpolator timeInterpolator) {
        this.f1372M = timeInterpolator;
        m25062h();
    }

    /* renamed from: a */
    public void m25086a(ColorStateList colorStateList) {
        if (this.f1392n != colorStateList) {
            this.f1392n = colorStateList;
            m25062h();
        }
    }

    /* renamed from: b */
    public void m25076b(ColorStateList colorStateList) {
        if (this.f1391m != colorStateList) {
            this.f1391m = colorStateList;
            m25062h();
        }
    }

    /* renamed from: a */
    public void m25088a(int i, int i2, int i3, int i4) {
        if (!m25084a(this.f1384f, i, i2, i3, i4)) {
            this.f1384f.set(i, i2, i3, i4);
            this.f1368I = true;
            m25094a();
        }
    }

    /* renamed from: b */
    public void m25077b(int i, int i2, int i3, int i4) {
        if (!m25084a(this.f1385g, i, i2, i3, i4)) {
            this.f1385g.set(i, i2, i3, i4);
            this.f1368I = true;
            m25094a();
        }
    }

    /* renamed from: a */
    void m25094a() {
        this.f1382d = this.f1385g.width() > 0 && this.f1385g.height() > 0 && this.f1384f.width() > 0 && this.f1384f.height() > 0;
    }

    /* renamed from: a */
    public void m25090a(int i) {
        if (this.f1387i != i) {
            this.f1387i = i;
            m25062h();
        }
    }

    /* renamed from: b */
    public int m25080b() {
        return this.f1387i;
    }

    /* renamed from: b */
    public void m25078b(int i) {
        if (this.f1388j != i) {
            this.f1388j = i;
            m25062h();
        }
    }

    /* renamed from: c */
    public int m25073c() {
        return this.f1388j;
    }

    /* renamed from: c */
    public void m25071c(int i) {
        TintTypedArray a = TintTypedArray.m22007a(this.f1381c.getContext(), i, C0512a.C0522j.TextAppearance);
        if (a.m21994g(C0512a.C0522j.TextAppearance_android_textColor)) {
            this.f1392n = a.m21998e(C0512a.C0522j.TextAppearance_android_textColor);
        }
        if (a.m21994g(C0512a.C0522j.TextAppearance_android_textSize)) {
            this.f1390l = a.m21997e(C0512a.C0522j.TextAppearance_android_textSize, (int) this.f1390l);
        }
        this.f1376Q = a.m22010a(C0512a.C0522j.TextAppearance_android_shadowColor, 0);
        this.f1374O = a.m22011a(C0512a.C0522j.TextAppearance_android_shadowDx, 0.0f);
        this.f1375P = a.m22011a(C0512a.C0522j.TextAppearance_android_shadowDy, 0.0f);
        this.f1373N = a.m22011a(C0512a.C0522j.TextAppearance_android_shadowRadius, 0.0f);
        a.m22013a();
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1399u = m25065e(i);
        }
        m25062h();
    }

    /* renamed from: d */
    public void m25068d(int i) {
        TintTypedArray a = TintTypedArray.m22007a(this.f1381c.getContext(), i, C0512a.C0522j.TextAppearance);
        if (a.m21994g(C0512a.C0522j.TextAppearance_android_textColor)) {
            this.f1391m = a.m21998e(C0512a.C0522j.TextAppearance_android_textColor);
        }
        if (a.m21994g(C0512a.C0522j.TextAppearance_android_textSize)) {
            this.f1389k = a.m21997e(C0512a.C0522j.TextAppearance_android_textSize, (int) this.f1389k);
        }
        this.f1380U = a.m22010a(C0512a.C0522j.TextAppearance_android_shadowColor, 0);
        this.f1378S = a.m22011a(C0512a.C0522j.TextAppearance_android_shadowDx, 0.0f);
        this.f1379T = a.m22011a(C0512a.C0522j.TextAppearance_android_shadowDy, 0.0f);
        this.f1377R = a.m22011a(C0512a.C0522j.TextAppearance_android_shadowRadius, 0.0f);
        a.m22013a();
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1400v = m25065e(i);
        }
        m25062h();
    }

    /* renamed from: e */
    private Typeface m25065e(int i) {
        TypedArray obtainStyledAttributes = this.f1381c.getContext().obtainStyledAttributes(i, new int[]{16843692});
        try {
            String string = obtainStyledAttributes.getString(0);
            if (string != null) {
                return Typeface.create(string, 0);
            }
            obtainStyledAttributes.recycle();
            return null;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public void m25083a(Typeface typeface) {
        if (this.f1399u != typeface) {
            this.f1399u = typeface;
            m25062h();
        }
    }

    /* renamed from: b */
    public void m25075b(Typeface typeface) {
        if (this.f1400v != typeface) {
            this.f1400v = typeface;
            m25062h();
        }
    }

    /* renamed from: d */
    public Typeface m25070d() {
        Typeface typeface = this.f1399u;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: e */
    public Typeface m25067e() {
        Typeface typeface = this.f1400v;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: a */
    public void m25093a(float f) {
        float a = C0300a.m24486a(f, 0.0f, 1.0f);
        if (a != this.f1383e) {
            this.f1383e = a;
            m25060j();
        }
    }

    /* renamed from: a */
    public final boolean m25081a(int[] iArr) {
        this.f1367H = iArr;
        if (!m25064f()) {
            return false;
        }
        m25062h();
        return true;
    }

    /* renamed from: f */
    public final boolean m25064f() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f1392n;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f1391m) != null && colorStateList.isStateful());
    }

    /* renamed from: j */
    private void m25060j() {
        m25079b(this.f1383e);
    }

    /* renamed from: b */
    private void m25079b(float f) {
        m25072c(f);
        this.f1397s = m25091a(this.f1395q, this.f1396r, f, this.f1371L);
        this.f1398t = m25091a(this.f1393o, this.f1394p, f, this.f1371L);
        m25069d(m25091a(this.f1389k, this.f1390l, f, this.f1372M));
        if (this.f1392n != this.f1391m) {
            this.f1369J.setColor(m25089a(m25059k(), m25063g(), f));
        } else {
            this.f1369J.setColor(m25063g());
        }
        this.f1369J.setShadowLayer(m25091a(this.f1377R, this.f1373N, f, (TimeInterpolator) null), m25091a(this.f1378S, this.f1374O, f, (TimeInterpolator) null), m25091a(this.f1379T, this.f1375P, f, (TimeInterpolator) null), m25089a(this.f1380U, this.f1376Q, f));
        ViewCompat.m23675d(this.f1381c);
    }

    /* renamed from: k */
    private int m25059k() {
        int[] iArr = this.f1367H;
        if (iArr != null) {
            return this.f1391m.getColorForState(iArr, 0);
        }
        return this.f1391m.getDefaultColor();
    }

    /* renamed from: g */
    public int m25063g() {
        int[] iArr = this.f1367H;
        if (iArr != null) {
            return this.f1392n.getColorForState(iArr, 0);
        }
        return this.f1392n.getDefaultColor();
    }

    /* renamed from: l */
    private void m25058l() {
        float f = this.f1366G;
        m25066e(this.f1390l);
        CharSequence charSequence = this.f1403y;
        float f2 = 0.0f;
        float measureText = charSequence != null ? this.f1369J.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        int a = GravityCompat.m23753a(this.f1388j, this.f1404z ? 1 : 0);
        int i = a & 112;
        if (i == 48) {
            this.f1394p = this.f1385g.top - this.f1369J.ascent();
        } else if (i != 80) {
            this.f1394p = this.f1385g.centerY() + (((this.f1369J.descent() - this.f1369J.ascent()) / 2.0f) - this.f1369J.descent());
        } else {
            this.f1394p = this.f1385g.bottom;
        }
        int i2 = a & 8388615;
        if (i2 == 1) {
            this.f1396r = this.f1385g.centerX() - (measureText / 2.0f);
        } else if (i2 != 5) {
            this.f1396r = this.f1385g.left;
        } else {
            this.f1396r = this.f1385g.right - measureText;
        }
        m25066e(this.f1389k);
        CharSequence charSequence2 = this.f1403y;
        if (charSequence2 != null) {
            f2 = this.f1369J.measureText(charSequence2, 0, charSequence2.length());
        }
        int a2 = GravityCompat.m23753a(this.f1387i, this.f1404z ? 1 : 0);
        int i3 = a2 & 112;
        if (i3 == 48) {
            this.f1393o = this.f1384f.top - this.f1369J.ascent();
        } else if (i3 != 80) {
            this.f1393o = this.f1384f.centerY() + (((this.f1369J.descent() - this.f1369J.ascent()) / 2.0f) - this.f1369J.descent());
        } else {
            this.f1393o = this.f1384f.bottom;
        }
        int i4 = a2 & 8388615;
        if (i4 == 1) {
            this.f1395q = this.f1384f.centerX() - (f2 / 2.0f);
        } else if (i4 != 5) {
            this.f1395q = this.f1384f.left;
        } else {
            this.f1395q = this.f1384f.right - f2;
        }
        m25056n();
        m25069d(f);
    }

    /* renamed from: c */
    private void m25072c(float f) {
        this.f1386h.left = m25091a(this.f1384f.left, this.f1385g.left, f, this.f1371L);
        this.f1386h.top = m25091a(this.f1393o, this.f1394p, f, this.f1371L);
        this.f1386h.right = m25091a(this.f1384f.right, this.f1385g.right, f, this.f1371L);
        this.f1386h.bottom = m25091a(this.f1384f.bottom, this.f1385g.bottom, f, this.f1371L);
    }

    /* renamed from: a */
    public void m25085a(Canvas canvas) {
        float f;
        int save = canvas.save();
        if (this.f1403y != null && this.f1382d) {
            float f2 = this.f1397s;
            float f3 = this.f1398t;
            boolean z = this.f1360A && this.f1361B != null;
            if (z) {
                f = this.f1363D * this.f1365F;
                float f4 = this.f1364E;
            } else {
                f = this.f1369J.ascent() * this.f1365F;
                this.f1369J.descent();
                float f5 = this.f1365F;
            }
            float f6 = z ? f3 + f : f3;
            float f7 = this.f1365F;
            if (f7 != 1.0f) {
                canvas.scale(f7, f7, f2, f6);
            }
            if (z) {
                canvas.drawBitmap(this.f1361B, f2, f6, this.f1362C);
            } else {
                CharSequence charSequence = this.f1403y;
                canvas.drawText(charSequence, 0, charSequence.length(), f2, f6, this.f1369J);
            }
        }
        canvas.restoreToCount(save);
    }

    /* renamed from: b */
    private boolean m25074b(CharSequence charSequence) {
        boolean z = true;
        if (ViewCompat.m23671f(this.f1381c) != 1) {
            z = false;
        }
        return (z ? TextDirectionHeuristicsCompat.f2021d : TextDirectionHeuristicsCompat.f2020c).mo24333a(charSequence, 0, charSequence.length());
    }

    /* renamed from: d */
    private void m25069d(float f) {
        m25066e(f);
        this.f1360A = f1358a && this.f1365F != 1.0f;
        if (this.f1360A) {
            m25057m();
        }
        ViewCompat.m23675d(this.f1381c);
    }

    /* renamed from: e */
    private void m25066e(float f) {
        boolean z;
        float f2;
        if (this.f1402x != null) {
            float width = this.f1385g.width();
            float width2 = this.f1384f.width();
            boolean z2 = true;
            if (m25092a(f, this.f1390l)) {
                float f3 = this.f1390l;
                this.f1365F = 1.0f;
                Typeface typeface = this.f1401w;
                Typeface typeface2 = this.f1399u;
                if (typeface != typeface2) {
                    this.f1401w = typeface2;
                    z = true;
                } else {
                    z = false;
                }
                f2 = f3;
            } else {
                f2 = this.f1389k;
                Typeface typeface3 = this.f1401w;
                Typeface typeface4 = this.f1400v;
                if (typeface3 != typeface4) {
                    this.f1401w = typeface4;
                    z = true;
                } else {
                    z = false;
                }
                if (m25092a(f, this.f1389k)) {
                    this.f1365F = 1.0f;
                } else {
                    this.f1365F = f / this.f1389k;
                }
                float f4 = this.f1390l / this.f1389k;
                width = width2 * f4 > width ? Math.min(width / f4, width2) : width2;
            }
            if (width > 0.0f) {
                z = this.f1366G != f2 || this.f1368I || z;
                this.f1366G = f2;
                this.f1368I = false;
            }
            if (this.f1403y == null || z) {
                this.f1369J.setTextSize(this.f1366G);
                this.f1369J.setTypeface(this.f1401w);
                TextPaint textPaint = this.f1369J;
                if (this.f1365F == 1.0f) {
                    z2 = false;
                }
                textPaint.setLinearText(z2);
                CharSequence ellipsize = TextUtils.ellipsize(this.f1402x, this.f1369J, width, TextUtils.TruncateAt.END);
                if (!TextUtils.equals(ellipsize, this.f1403y)) {
                    this.f1403y = ellipsize;
                    this.f1404z = m25074b(this.f1403y);
                }
            }
        }
    }

    /* renamed from: m */
    private void m25057m() {
        if (this.f1361B == null && !this.f1384f.isEmpty() && !TextUtils.isEmpty(this.f1403y)) {
            m25079b(0.0f);
            this.f1363D = this.f1369J.ascent();
            this.f1364E = this.f1369J.descent();
            TextPaint textPaint = this.f1369J;
            CharSequence charSequence = this.f1403y;
            int round = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
            int round2 = Math.round(this.f1364E - this.f1363D);
            if (round > 0 && round2 > 0) {
                this.f1361B = Bitmap.createBitmap(round, round2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.f1361B);
                CharSequence charSequence2 = this.f1403y;
                canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, round2 - this.f1369J.descent(), this.f1369J);
                if (this.f1362C == null) {
                    this.f1362C = new Paint(3);
                }
            }
        }
    }

    /* renamed from: h */
    public void m25062h() {
        if (this.f1381c.getHeight() > 0 && this.f1381c.getWidth() > 0) {
            m25058l();
            m25060j();
        }
    }

    /* renamed from: a */
    public void m25082a(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.f1402x)) {
            this.f1402x = charSequence;
            this.f1403y = null;
            m25056n();
            m25062h();
        }
    }

    /* renamed from: i */
    public CharSequence m25061i() {
        return this.f1402x;
    }

    /* renamed from: n */
    private void m25056n() {
        Bitmap bitmap = this.f1361B;
        if (bitmap != null) {
            bitmap.recycle();
            this.f1361B = null;
        }
    }

    /* renamed from: a */
    private static boolean m25092a(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    /* renamed from: a */
    private static int m25089a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* renamed from: a */
    private static float m25091a(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return AnimationUtils.m25652a(f, f2, f3);
    }

    /* renamed from: a */
    private static boolean m25084a(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }
}
