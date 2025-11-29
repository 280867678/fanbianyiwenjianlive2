package a.u.a.a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class g extends a.u.a.a.f {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;

    /* renamed from: c  reason: collision with root package name */
    public h f1496c;

    /* renamed from: d  reason: collision with root package name */
    public PorterDuffColorFilter f1497d;

    /* renamed from: e  reason: collision with root package name */
    public ColorFilter f1498e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1499f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1500g;
    public final float[] h;
    public final Matrix i;
    public final Rect j;

    /* loaded from: classes.dex */
    public static class b extends f {
        public b() {
        }

        public b(b bVar) {
            super(bVar);
        }

        @Override // a.u.a.a.g.f
        public boolean c() {
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class c extends f {

        /* renamed from: e  reason: collision with root package name */
        public int[] f1501e;

        /* renamed from: f  reason: collision with root package name */
        public a.h.c.b.a f1502f;

        /* renamed from: g  reason: collision with root package name */
        public float f1503g;
        public a.h.c.b.a h;
        public float i;
        public float j;
        public float k;
        public float l;
        public float m;
        public Paint.Cap n;
        public Paint.Join o;
        public float p;

        public c() {
            this.f1503g = 0.0f;
            this.i = 1.0f;
            this.j = 1.0f;
            this.k = 0.0f;
            this.l = 1.0f;
            this.m = 0.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
        }

        public c(c cVar) {
            super(cVar);
            this.f1503g = 0.0f;
            this.i = 1.0f;
            this.j = 1.0f;
            this.k = 0.0f;
            this.l = 1.0f;
            this.m = 0.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
            this.f1501e = cVar.f1501e;
            this.f1502f = cVar.f1502f;
            this.f1503g = cVar.f1503g;
            this.i = cVar.i;
            this.h = cVar.h;
            this.f1513c = cVar.f1513c;
            this.j = cVar.j;
            this.k = cVar.k;
            this.l = cVar.l;
            this.m = cVar.m;
            this.n = cVar.n;
            this.o = cVar.o;
            this.p = cVar.p;
        }

        @Override // a.u.a.a.g.e
        public boolean a() {
            return this.h.c() || this.f1502f.c();
        }

        @Override // a.u.a.a.g.e
        public boolean b(int[] iArr) {
            return this.f1502f.d(iArr) | this.h.d(iArr);
        }

        public float getFillAlpha() {
            return this.j;
        }

        public int getFillColor() {
            return this.h.f773c;
        }

        public float getStrokeAlpha() {
            return this.i;
        }

        public int getStrokeColor() {
            return this.f1502f.f773c;
        }

        public float getStrokeWidth() {
            return this.f1503g;
        }

        public float getTrimPathEnd() {
            return this.l;
        }

        public float getTrimPathOffset() {
            return this.m;
        }

        public float getTrimPathStart() {
            return this.k;
        }

        public void setFillAlpha(float f2) {
            this.j = f2;
        }

        public void setFillColor(int i) {
            this.h.f773c = i;
        }

        public void setStrokeAlpha(float f2) {
            this.i = f2;
        }

        public void setStrokeColor(int i) {
            this.f1502f.f773c = i;
        }

        public void setStrokeWidth(float f2) {
            this.f1503g = f2;
        }

        public void setTrimPathEnd(float f2) {
            this.l = f2;
        }

        public void setTrimPathOffset(float f2) {
            this.m = f2;
        }

        public void setTrimPathStart(float f2) {
            this.k = f2;
        }
    }

    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        public final Matrix f1504a;

        /* renamed from: b  reason: collision with root package name */
        public final ArrayList<e> f1505b;

        /* renamed from: c  reason: collision with root package name */
        public float f1506c;

        /* renamed from: d  reason: collision with root package name */
        public float f1507d;

        /* renamed from: e  reason: collision with root package name */
        public float f1508e;

        /* renamed from: f  reason: collision with root package name */
        public float f1509f;

        /* renamed from: g  reason: collision with root package name */
        public float f1510g;
        public float h;
        public float i;
        public final Matrix j;
        public int k;
        public int[] l;
        public String m;

        public d() {
            super(null);
            this.f1504a = new Matrix();
            this.f1505b = new ArrayList<>();
            this.f1506c = 0.0f;
            this.f1507d = 0.0f;
            this.f1508e = 0.0f;
            this.f1509f = 1.0f;
            this.f1510g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = new Matrix();
            this.m = null;
        }

        public d(d dVar, a.e.a<String, Object> aVar) {
            super(null);
            f fVar;
            this.f1504a = new Matrix();
            this.f1505b = new ArrayList<>();
            this.f1506c = 0.0f;
            this.f1507d = 0.0f;
            this.f1508e = 0.0f;
            this.f1509f = 1.0f;
            this.f1510g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            Matrix matrix = new Matrix();
            this.j = matrix;
            this.m = null;
            this.f1506c = dVar.f1506c;
            this.f1507d = dVar.f1507d;
            this.f1508e = dVar.f1508e;
            this.f1509f = dVar.f1509f;
            this.f1510g = dVar.f1510g;
            this.h = dVar.h;
            this.i = dVar.i;
            this.l = dVar.l;
            String str = dVar.m;
            this.m = str;
            this.k = dVar.k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.j);
            ArrayList<e> arrayList = dVar.f1505b;
            for (int i = 0; i < arrayList.size(); i++) {
                e eVar = arrayList.get(i);
                if (eVar instanceof d) {
                    this.f1505b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        fVar = new c((c) eVar);
                    } else if (eVar instanceof b) {
                        fVar = new b((b) eVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f1505b.add(fVar);
                    String str2 = fVar.f1512b;
                    if (str2 != null) {
                        aVar.put(str2, fVar);
                    }
                }
            }
        }

        @Override // a.u.a.a.g.e
        public boolean a() {
            for (int i = 0; i < this.f1505b.size(); i++) {
                if (this.f1505b.get(i).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // a.u.a.a.g.e
        public boolean b(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f1505b.size(); i++) {
                z |= this.f1505b.get(i).b(iArr);
            }
            return z;
        }

        public final void c() {
            this.j.reset();
            this.j.postTranslate(-this.f1507d, -this.f1508e);
            this.j.postScale(this.f1509f, this.f1510g);
            this.j.postRotate(this.f1506c, 0.0f, 0.0f);
            this.j.postTranslate(this.h + this.f1507d, this.i + this.f1508e);
        }

        public String getGroupName() {
            return this.m;
        }

        public Matrix getLocalMatrix() {
            return this.j;
        }

        public float getPivotX() {
            return this.f1507d;
        }

        public float getPivotY() {
            return this.f1508e;
        }

        public float getRotation() {
            return this.f1506c;
        }

        public float getScaleX() {
            return this.f1509f;
        }

        public float getScaleY() {
            return this.f1510g;
        }

        public float getTranslateX() {
            return this.h;
        }

        public float getTranslateY() {
            return this.i;
        }

        public void setPivotX(float f2) {
            if (f2 != this.f1507d) {
                this.f1507d = f2;
                c();
            }
        }

        public void setPivotY(float f2) {
            if (f2 != this.f1508e) {
                this.f1508e = f2;
                c();
            }
        }

        public void setRotation(float f2) {
            if (f2 != this.f1506c) {
                this.f1506c = f2;
                c();
            }
        }

        public void setScaleX(float f2) {
            if (f2 != this.f1509f) {
                this.f1509f = f2;
                c();
            }
        }

        public void setScaleY(float f2) {
            if (f2 != this.f1510g) {
                this.f1510g = f2;
                c();
            }
        }

        public void setTranslateX(float f2) {
            if (f2 != this.h) {
                this.h = f2;
                c();
            }
        }

        public void setTranslateY(float f2) {
            if (f2 != this.i) {
                this.i = f2;
                c();
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e {
        public e() {
        }

        public e(a aVar) {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f extends e {

        /* renamed from: a  reason: collision with root package name */
        public a.h.d.c[] f1511a;

        /* renamed from: b  reason: collision with root package name */
        public String f1512b;

        /* renamed from: c  reason: collision with root package name */
        public int f1513c;

        /* renamed from: d  reason: collision with root package name */
        public int f1514d;

        public f() {
            super(null);
            this.f1511a = null;
            this.f1513c = 0;
        }

        public f(f fVar) {
            super(null);
            this.f1511a = null;
            this.f1513c = 0;
            this.f1512b = fVar.f1512b;
            this.f1514d = fVar.f1514d;
            this.f1511a = a.h.b.g.q(fVar.f1511a);
        }

        public boolean c() {
            return false;
        }

        public a.h.d.c[] getPathData() {
            return this.f1511a;
        }

        public String getPathName() {
            return this.f1512b;
        }

        public void setPathData(a.h.d.c[] cVarArr) {
            if (!a.h.b.g.d(this.f1511a, cVarArr)) {
                this.f1511a = a.h.b.g.q(cVarArr);
                return;
            }
            a.h.d.c[] cVarArr2 = this.f1511a;
            for (int i = 0; i < cVarArr.length; i++) {
                cVarArr2[i].f795a = cVarArr[i].f795a;
                for (int i2 = 0; i2 < cVarArr[i].f796b.length; i2++) {
                    cVarArr2[i].f796b[i2] = cVarArr[i].f796b[i2];
                }
            }
        }
    }

    /* renamed from: a.u.a.a.g$g  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0033g {
        public static final Matrix q = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        public final Path f1515a;

        /* renamed from: b  reason: collision with root package name */
        public final Path f1516b;

        /* renamed from: c  reason: collision with root package name */
        public final Matrix f1517c;

        /* renamed from: d  reason: collision with root package name */
        public Paint f1518d;

        /* renamed from: e  reason: collision with root package name */
        public Paint f1519e;

        /* renamed from: f  reason: collision with root package name */
        public PathMeasure f1520f;

        /* renamed from: g  reason: collision with root package name */
        public int f1521g;
        public final d h;
        public float i;
        public float j;
        public float k;
        public float l;
        public int m;
        public String n;
        public Boolean o;
        public final a.e.a<String, Object> p;

        public C0033g() {
            this.f1517c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            this.p = new a.e.a<>();
            this.h = new d();
            this.f1515a = new Path();
            this.f1516b = new Path();
        }

        public C0033g(C0033g gVar) {
            this.f1517c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            a.e.a<String, Object> aVar = new a.e.a<>();
            this.p = aVar;
            this.h = new d(gVar.h, aVar);
            this.f1515a = new Path(gVar.f1515a);
            this.f1516b = new Path(gVar.f1516b);
            this.i = gVar.i;
            this.j = gVar.j;
            this.k = gVar.k;
            this.l = gVar.l;
            this.f1521g = gVar.f1521g;
            this.m = gVar.m;
            this.n = gVar.n;
            String str = gVar.n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.o = gVar.o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Unknown variable types count: 1 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a(a.u.a.a.g.d r18, android.graphics.Matrix r19, android.graphics.Canvas r20, int r21, int r22, android.graphics.ColorFilter r23) {
            /*
                Method dump skipped, instructions count: 606
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: a.u.a.a.g.C0033g.a(a.u.a.a.g$d, android.graphics.Matrix, android.graphics.Canvas, int, int, android.graphics.ColorFilter):void");
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.m;
        }

        public void setAlpha(float f2) {
            setRootAlpha((int) (f2 * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.m = i;
        }
    }

    /* loaded from: classes.dex */
    public static class h extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        public int f1522a;

        /* renamed from: b  reason: collision with root package name */
        public C0033g f1523b;

        /* renamed from: c  reason: collision with root package name */
        public ColorStateList f1524c;

        /* renamed from: d  reason: collision with root package name */
        public PorterDuff.Mode f1525d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f1526e;

        /* renamed from: f  reason: collision with root package name */
        public Bitmap f1527f;

        /* renamed from: g  reason: collision with root package name */
        public ColorStateList f1528g;
        public PorterDuff.Mode h;
        public int i;
        public boolean j;
        public boolean k;
        public Paint l;

        public h() {
            this.f1524c = null;
            this.f1525d = g.k;
            this.f1523b = new C0033g();
        }

        public h(h hVar) {
            this.f1524c = null;
            this.f1525d = g.k;
            if (hVar != null) {
                this.f1522a = hVar.f1522a;
                C0033g gVar = new C0033g(hVar.f1523b);
                this.f1523b = gVar;
                if (hVar.f1523b.f1519e != null) {
                    gVar.f1519e = new Paint(hVar.f1523b.f1519e);
                }
                if (hVar.f1523b.f1518d != null) {
                    this.f1523b.f1518d = new Paint(hVar.f1523b.f1518d);
                }
                this.f1524c = hVar.f1524c;
                this.f1525d = hVar.f1525d;
                this.f1526e = hVar.f1526e;
            }
        }

        public boolean a() {
            C0033g gVar = this.f1523b;
            if (gVar.o == null) {
                gVar.o = Boolean.valueOf(gVar.h.a());
            }
            return gVar.o.booleanValue();
        }

        public void b(int i, int i2) {
            this.f1527f.eraseColor(0);
            Canvas canvas = new Canvas(this.f1527f);
            C0033g gVar = this.f1523b;
            gVar.a(gVar.h, C0033g.q, canvas, i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f1522a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new g(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new g(this);
        }
    }

    /* loaded from: classes.dex */
    public static class i extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        public final Drawable.ConstantState f1529a;

        public i(Drawable.ConstantState constantState) {
            this.f1529a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f1529a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f1529a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g();
            gVar.f1495b = (VectorDrawable) this.f1529a.newDrawable();
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            g gVar = new g();
            gVar.f1495b = (VectorDrawable) this.f1529a.newDrawable(resources);
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            g gVar = new g();
            gVar.f1495b = (VectorDrawable) this.f1529a.newDrawable(resources, theme);
            return gVar;
        }
    }

    public g() {
        this.f1500g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.f1496c = new h();
    }

    public g(h hVar) {
        this.f1500g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.f1496c = hVar;
        this.f1497d = b(hVar.f1524c, hVar.f1525d);
    }

    public static g a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        g gVar = new g();
        gVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return gVar;
    }

    public PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f1495b;
        if (drawable == null || Build.VERSION.SDK_INT < 21) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d3, code lost:
        if ((r1 == r7.getWidth() && r3 == r6.f1527f.getHeight()) == false) goto L_0x00d5;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r11) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.u.a.a.g.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f1495b;
        if (drawable == null) {
            return this.f1496c.f1523b.getRootAlpha();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.getAlpha();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f1496c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f1495b;
        if (drawable == null) {
            return this.f1498e;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f1495b != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f1495b.getConstantState());
        }
        this.f1496c.f1522a = getChangingConfigurations();
        return this.f1496c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f1496c.f1523b.j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f1496c.f1523b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0101  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void inflate(android.content.res.Resources r28, org.xmlpull.v1.XmlPullParser r29, android.util.AttributeSet r30, android.content.res.Resources.Theme r31) {
        /*
            Method dump skipped, instructions count: 1290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.u.a.a.g.inflate(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f1495b;
        return drawable != null ? a.h.b.g.D(drawable) : this.f1496c.f1526e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((hVar = this.f1496c) != null && (hVar.a() || ((colorStateList = this.f1496c.f1524c) != null && colorStateList.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f1499f && super.mutate() == this) {
            this.f1496c = new h(this.f1496c);
            this.f1499f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        h hVar = this.f1496c;
        ColorStateList colorStateList = hVar.f1524c;
        if (!(colorStateList == null || (mode = hVar.f1525d) == null)) {
            this.f1497d = b(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (hVar.a()) {
            boolean b2 = hVar.f1523b.h.b(iArr);
            hVar.k |= b2;
            if (b2) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else if (this.f1496c.f1523b.getRootAlpha() != i2) {
            this.f1496c.f1523b.setRootAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            a.h.b.g.L(drawable, z);
        } else {
            this.f1496c.f1526e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f1498e = colorFilter;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTint(int i2) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            a.h.b.g.Y(drawable, i2);
        } else {
            setTintList(ColorStateList.valueOf(i2));
        }
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            a.h.b.g.Z(drawable, colorStateList);
            return;
        }
        h hVar = this.f1496c;
        if (hVar.f1524c != colorStateList) {
            hVar.f1524c = colorStateList;
            this.f1497d = b(colorStateList, hVar.f1525d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            a.h.b.g.a0(drawable, mode);
            return;
        }
        h hVar = this.f1496c;
        if (hVar.f1525d != mode) {
            hVar.f1525d = mode;
            this.f1497d = b(hVar.f1524c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f1495b;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f1495b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
