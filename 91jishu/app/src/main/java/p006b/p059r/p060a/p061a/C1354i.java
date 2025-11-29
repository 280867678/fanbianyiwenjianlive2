package p006b.p059r.p060a.p061a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.core.content.p005d.C0468b;
import androidx.core.content.p005d.C0477f;
import androidx.core.content.p005d.C0484g;
import androidx.core.graphics.drawable.C0485a;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p020d.C0926a;
import p006b.p028g.p029d.C1019c;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.r.a.a.i */
/* loaded from: classes.dex */
public class C1354i extends AbstractC1353h {

    /* renamed from: b */
    static final PorterDuff.Mode f6350b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private C1362h f6351c;

    /* renamed from: d */
    private PorterDuffColorFilter f6352d;

    /* renamed from: e */
    private ColorFilter f6353e;

    /* renamed from: f */
    private boolean f6354f;

    /* renamed from: g */
    private boolean f6355g;

    /* renamed from: h */
    private Drawable.ConstantState f6356h;

    /* renamed from: i */
    private final float[] f6357i;

    /* renamed from: j */
    private final Matrix f6358j;

    /* renamed from: k */
    private final Rect f6359k;

    /* renamed from: b.r.a.a.i$b */
    /* loaded from: classes.dex */
    public static class C1356b extends AbstractC1360f {
        C1356b() {
        }

        C1356b(C1356b c1356b) {
            super(c1356b);
        }

        /* renamed from: f */
        private void m20895f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6386b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f6385a = C1019c.m22015d(string2);
            }
            this.f6387c = C0484g.m24576g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // p006b.p059r.p060a.p061a.C1354i.AbstractC1360f
        /* renamed from: c */
        public boolean mo20885c() {
            return true;
        }

        /* renamed from: e */
        public void m20896e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (!C0484g.m24573j(xmlPullParser, "pathData")) {
                return;
            }
            TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6323d);
            m20895f(m24572k, xmlPullParser);
            m24572k.recycle();
        }
    }

    /* renamed from: b.r.a.a.i$c */
    /* loaded from: classes.dex */
    public static class C1357c extends AbstractC1360f {

        /* renamed from: e */
        private int[] f6360e;

        /* renamed from: f */
        C0468b f6361f;

        /* renamed from: g */
        float f6362g;

        /* renamed from: h */
        C0468b f6363h;

        /* renamed from: i */
        float f6364i;

        /* renamed from: j */
        float f6365j;

        /* renamed from: k */
        float f6366k;

        /* renamed from: l */
        float f6367l;

        /* renamed from: m */
        float f6368m;

        /* renamed from: n */
        Paint.Cap f6369n;

        /* renamed from: o */
        Paint.Join f6370o;

        /* renamed from: p */
        float f6371p;

        C1357c() {
            this.f6362g = 0.0f;
            this.f6364i = 1.0f;
            this.f6365j = 1.0f;
            this.f6366k = 0.0f;
            this.f6367l = 1.0f;
            this.f6368m = 0.0f;
            this.f6369n = Paint.Cap.BUTT;
            this.f6370o = Paint.Join.MITER;
            this.f6371p = 4.0f;
        }

        C1357c(C1357c c1357c) {
            super(c1357c);
            this.f6362g = 0.0f;
            this.f6364i = 1.0f;
            this.f6365j = 1.0f;
            this.f6366k = 0.0f;
            this.f6367l = 1.0f;
            this.f6368m = 0.0f;
            this.f6369n = Paint.Cap.BUTT;
            this.f6370o = Paint.Join.MITER;
            this.f6371p = 4.0f;
            this.f6360e = c1357c.f6360e;
            this.f6361f = c1357c.f6361f;
            this.f6362g = c1357c.f6362g;
            this.f6364i = c1357c.f6364i;
            this.f6363h = c1357c.f6363h;
            this.f6387c = c1357c.f6387c;
            this.f6365j = c1357c.f6365j;
            this.f6366k = c1357c.f6366k;
            this.f6367l = c1357c.f6367l;
            this.f6368m = c1357c.f6368m;
            this.f6369n = c1357c.f6369n;
            this.f6370o = c1357c.f6370o;
            this.f6371p = c1357c.f6371p;
        }

        /* renamed from: e */
        private Paint.Cap m20894e(int i, Paint.Cap cap) {
            return i != 0 ? i != 1 ? i != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        /* renamed from: f */
        private Paint.Join m20893f(int i, Paint.Join join) {
            return i != 0 ? i != 1 ? i != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        /* renamed from: h */
        private void m20891h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f6360e = null;
            if (!C0484g.m24573j(xmlPullParser, "pathData")) {
                return;
            }
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6386b = string;
            }
            String string2 = typedArray.getString(2);
            if (string2 != null) {
                this.f6385a = C1019c.m22015d(string2);
            }
            this.f6363h = C0484g.m24578e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
            this.f6365j = C0484g.m24577f(typedArray, xmlPullParser, "fillAlpha", 12, this.f6365j);
            this.f6369n = m20894e(C0484g.m24576g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f6369n);
            this.f6370o = m20893f(C0484g.m24576g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f6370o);
            this.f6371p = C0484g.m24577f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f6371p);
            this.f6361f = C0484g.m24578e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
            this.f6364i = C0484g.m24577f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f6364i);
            this.f6362g = C0484g.m24577f(typedArray, xmlPullParser, "strokeWidth", 4, this.f6362g);
            this.f6367l = C0484g.m24577f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f6367l);
            this.f6368m = C0484g.m24577f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f6368m);
            this.f6366k = C0484g.m24577f(typedArray, xmlPullParser, "trimPathStart", 5, this.f6366k);
            this.f6387c = C0484g.m24576g(typedArray, xmlPullParser, "fillType", 13, this.f6387c);
        }

        @Override // p006b.p059r.p060a.p061a.C1354i.AbstractC1359e
        /* renamed from: a */
        public boolean mo20887a() {
            return this.f6363h.m24622i() || this.f6361f.m24622i();
        }

        @Override // p006b.p059r.p060a.p061a.C1354i.AbstractC1359e
        /* renamed from: b */
        public boolean mo20886b(int[] iArr) {
            return this.f6361f.m24621j(iArr) | this.f6363h.m24621j(iArr);
        }

        /* renamed from: g */
        public void m20892g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6322c);
            m20891h(m24572k, xmlPullParser, theme);
            m24572k.recycle();
        }

        float getFillAlpha() {
            return this.f6365j;
        }

        int getFillColor() {
            return this.f6363h.m24626e();
        }

        float getStrokeAlpha() {
            return this.f6364i;
        }

        int getStrokeColor() {
            return this.f6361f.m24626e();
        }

        float getStrokeWidth() {
            return this.f6362g;
        }

        float getTrimPathEnd() {
            return this.f6367l;
        }

        float getTrimPathOffset() {
            return this.f6368m;
        }

        float getTrimPathStart() {
            return this.f6366k;
        }

        void setFillAlpha(float f) {
            this.f6365j = f;
        }

        void setFillColor(int i) {
            this.f6363h.m24620k(i);
        }

        void setStrokeAlpha(float f) {
            this.f6364i = f;
        }

        void setStrokeColor(int i) {
            this.f6361f.m24620k(i);
        }

        void setStrokeWidth(float f) {
            this.f6362g = f;
        }

        void setTrimPathEnd(float f) {
            this.f6367l = f;
        }

        void setTrimPathOffset(float f) {
            this.f6368m = f;
        }

        void setTrimPathStart(float f) {
            this.f6366k = f;
        }
    }

    /* renamed from: b.r.a.a.i$d */
    /* loaded from: classes.dex */
    public static class C1358d extends AbstractC1359e {

        /* renamed from: a */
        final Matrix f6372a;

        /* renamed from: b */
        final ArrayList<AbstractC1359e> f6373b;

        /* renamed from: c */
        float f6374c;

        /* renamed from: d */
        private float f6375d;

        /* renamed from: e */
        private float f6376e;

        /* renamed from: f */
        private float f6377f;

        /* renamed from: g */
        private float f6378g;

        /* renamed from: h */
        private float f6379h;

        /* renamed from: i */
        private float f6380i;

        /* renamed from: j */
        final Matrix f6381j;

        /* renamed from: k */
        int f6382k;

        /* renamed from: l */
        private int[] f6383l;

        /* renamed from: m */
        private String f6384m;

        public C1358d() {
            super();
            this.f6372a = new Matrix();
            this.f6373b = new ArrayList<>();
            this.f6374c = 0.0f;
            this.f6375d = 0.0f;
            this.f6376e = 0.0f;
            this.f6377f = 1.0f;
            this.f6378g = 1.0f;
            this.f6379h = 0.0f;
            this.f6380i = 0.0f;
            this.f6381j = new Matrix();
            this.f6384m = null;
        }

        public C1358d(C1358d c1358d, C0926a<String, Object> c0926a) {
            super();
            AbstractC1360f c1356b;
            this.f6372a = new Matrix();
            this.f6373b = new ArrayList<>();
            this.f6374c = 0.0f;
            this.f6375d = 0.0f;
            this.f6376e = 0.0f;
            this.f6377f = 1.0f;
            this.f6378g = 1.0f;
            this.f6379h = 0.0f;
            this.f6380i = 0.0f;
            Matrix matrix = new Matrix();
            this.f6381j = matrix;
            this.f6384m = null;
            this.f6374c = c1358d.f6374c;
            this.f6375d = c1358d.f6375d;
            this.f6376e = c1358d.f6376e;
            this.f6377f = c1358d.f6377f;
            this.f6378g = c1358d.f6378g;
            this.f6379h = c1358d.f6379h;
            this.f6380i = c1358d.f6380i;
            this.f6383l = c1358d.f6383l;
            String str = c1358d.f6384m;
            this.f6384m = str;
            this.f6382k = c1358d.f6382k;
            if (str != null) {
                c0926a.put(str, this);
            }
            matrix.set(c1358d.f6381j);
            ArrayList<AbstractC1359e> arrayList = c1358d.f6373b;
            for (int i = 0; i < arrayList.size(); i++) {
                AbstractC1359e abstractC1359e = arrayList.get(i);
                if (abstractC1359e instanceof C1358d) {
                    this.f6373b.add(new C1358d((C1358d) abstractC1359e, c0926a));
                } else {
                    if (abstractC1359e instanceof C1357c) {
                        c1356b = new C1357c((C1357c) abstractC1359e);
                    } else if (!(abstractC1359e instanceof C1356b)) {
                        throw new IllegalStateException("Unknown object in the tree!");
                    } else {
                        c1356b = new C1356b((C1356b) abstractC1359e);
                    }
                    this.f6373b.add(c1356b);
                    String str2 = c1356b.f6386b;
                    if (str2 != null) {
                        c0926a.put(str2, c1356b);
                    }
                }
            }
        }

        /* renamed from: d */
        private void m20889d() {
            this.f6381j.reset();
            this.f6381j.postTranslate(-this.f6375d, -this.f6376e);
            this.f6381j.postScale(this.f6377f, this.f6378g);
            this.f6381j.postRotate(this.f6374c, 0.0f, 0.0f);
            this.f6381j.postTranslate(this.f6379h + this.f6375d, this.f6380i + this.f6376e);
        }

        /* renamed from: e */
        private void m20888e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f6383l = null;
            this.f6374c = C0484g.m24577f(typedArray, xmlPullParser, "rotation", 5, this.f6374c);
            this.f6375d = typedArray.getFloat(1, this.f6375d);
            this.f6376e = typedArray.getFloat(2, this.f6376e);
            this.f6377f = C0484g.m24577f(typedArray, xmlPullParser, "scaleX", 3, this.f6377f);
            this.f6378g = C0484g.m24577f(typedArray, xmlPullParser, "scaleY", 4, this.f6378g);
            this.f6379h = C0484g.m24577f(typedArray, xmlPullParser, "translateX", 6, this.f6379h);
            this.f6380i = C0484g.m24577f(typedArray, xmlPullParser, "translateY", 7, this.f6380i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6384m = string;
            }
            m20889d();
        }

        @Override // p006b.p059r.p060a.p061a.C1354i.AbstractC1359e
        /* renamed from: a */
        public boolean mo20887a() {
            for (int i = 0; i < this.f6373b.size(); i++) {
                if (this.f6373b.get(i).mo20887a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // p006b.p059r.p060a.p061a.C1354i.AbstractC1359e
        /* renamed from: b */
        public boolean mo20886b(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f6373b.size(); i++) {
                z |= this.f6373b.get(i).mo20886b(iArr);
            }
            return z;
        }

        /* renamed from: c */
        public void m20890c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6321b);
            m20888e(m24572k, xmlPullParser);
            m24572k.recycle();
        }

        public String getGroupName() {
            return this.f6384m;
        }

        public Matrix getLocalMatrix() {
            return this.f6381j;
        }

        public float getPivotX() {
            return this.f6375d;
        }

        public float getPivotY() {
            return this.f6376e;
        }

        public float getRotation() {
            return this.f6374c;
        }

        public float getScaleX() {
            return this.f6377f;
        }

        public float getScaleY() {
            return this.f6378g;
        }

        public float getTranslateX() {
            return this.f6379h;
        }

        public float getTranslateY() {
            return this.f6380i;
        }

        public void setPivotX(float f) {
            if (f != this.f6375d) {
                this.f6375d = f;
                m20889d();
            }
        }

        public void setPivotY(float f) {
            if (f != this.f6376e) {
                this.f6376e = f;
                m20889d();
            }
        }

        public void setRotation(float f) {
            if (f != this.f6374c) {
                this.f6374c = f;
                m20889d();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f6377f) {
                this.f6377f = f;
                m20889d();
            }
        }

        public void setScaleY(float f) {
            if (f != this.f6378g) {
                this.f6378g = f;
                m20889d();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.f6379h) {
                this.f6379h = f;
                m20889d();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.f6380i) {
                this.f6380i = f;
                m20889d();
            }
        }
    }

    /* renamed from: b.r.a.a.i$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1359e {
        private AbstractC1359e() {
        }

        /* renamed from: a */
        public boolean mo20887a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo20886b(int[] iArr) {
            return false;
        }
    }

    /* renamed from: b.r.a.a.i$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1360f extends AbstractC1359e {

        /* renamed from: a */
        protected C1019c.C1021b[] f6385a;

        /* renamed from: b */
        String f6386b;

        /* renamed from: c */
        int f6387c;

        /* renamed from: d */
        int f6388d;

        public AbstractC1360f() {
            super();
            this.f6385a = null;
            this.f6387c = 0;
        }

        public AbstractC1360f(AbstractC1360f abstractC1360f) {
            super();
            this.f6385a = null;
            this.f6387c = 0;
            this.f6386b = abstractC1360f.f6386b;
            this.f6388d = abstractC1360f.f6388d;
            this.f6385a = C1019c.m22013f(abstractC1360f.f6385a);
        }

        /* renamed from: c */
        public boolean mo20885c() {
            return false;
        }

        /* renamed from: d */
        public void m20884d(Path path) {
            path.reset();
            C1019c.C1021b[] c1021bArr = this.f6385a;
            if (c1021bArr != null) {
                C1019c.C1021b.m22004e(c1021bArr, path);
            }
        }

        public C1019c.C1021b[] getPathData() {
            return this.f6385a;
        }

        public String getPathName() {
            return this.f6386b;
        }

        public void setPathData(C1019c.C1021b[] c1021bArr) {
            if (!C1019c.m22017b(this.f6385a, c1021bArr)) {
                this.f6385a = C1019c.m22013f(c1021bArr);
            } else {
                C1019c.m22009j(this.f6385a, c1021bArr);
            }
        }
    }

    /* renamed from: b.r.a.a.i$g */
    /* loaded from: classes.dex */
    public static class C1361g {

        /* renamed from: a */
        private static final Matrix f6389a = new Matrix();

        /* renamed from: b */
        private final Path f6390b;

        /* renamed from: c */
        private final Path f6391c;

        /* renamed from: d */
        private final Matrix f6392d;

        /* renamed from: e */
        Paint f6393e;

        /* renamed from: f */
        Paint f6394f;

        /* renamed from: g */
        private PathMeasure f6395g;

        /* renamed from: h */
        private int f6396h;

        /* renamed from: i */
        final C1358d f6397i;

        /* renamed from: j */
        float f6398j;

        /* renamed from: k */
        float f6399k;

        /* renamed from: l */
        float f6400l;

        /* renamed from: m */
        float f6401m;

        /* renamed from: n */
        int f6402n;

        /* renamed from: o */
        String f6403o;

        /* renamed from: p */
        Boolean f6404p;

        /* renamed from: q */
        final C0926a<String, Object> f6405q;

        public C1361g() {
            this.f6392d = new Matrix();
            this.f6398j = 0.0f;
            this.f6399k = 0.0f;
            this.f6400l = 0.0f;
            this.f6401m = 0.0f;
            this.f6402n = 255;
            this.f6403o = null;
            this.f6404p = null;
            this.f6405q = new C0926a<>();
            this.f6397i = new C1358d();
            this.f6390b = new Path();
            this.f6391c = new Path();
        }

        public C1361g(C1361g c1361g) {
            this.f6392d = new Matrix();
            this.f6398j = 0.0f;
            this.f6399k = 0.0f;
            this.f6400l = 0.0f;
            this.f6401m = 0.0f;
            this.f6402n = 255;
            this.f6403o = null;
            this.f6404p = null;
            C0926a<String, Object> c0926a = new C0926a<>();
            this.f6405q = c0926a;
            this.f6397i = new C1358d(c1361g.f6397i, c0926a);
            this.f6390b = new Path(c1361g.f6390b);
            this.f6391c = new Path(c1361g.f6391c);
            this.f6398j = c1361g.f6398j;
            this.f6399k = c1361g.f6399k;
            this.f6400l = c1361g.f6400l;
            this.f6401m = c1361g.f6401m;
            this.f6396h = c1361g.f6396h;
            this.f6402n = c1361g.f6402n;
            this.f6403o = c1361g.f6403o;
            String str = c1361g.f6403o;
            if (str != null) {
                c0926a.put(str, this);
            }
            this.f6404p = c1361g.f6404p;
        }

        /* renamed from: a */
        private static float m20883a(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        /* renamed from: c */
        private void m20881c(C1358d c1358d, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            c1358d.f6372a.set(matrix);
            c1358d.f6372a.preConcat(c1358d.f6381j);
            canvas.save();
            for (int i3 = 0; i3 < c1358d.f6373b.size(); i3++) {
                AbstractC1359e abstractC1359e = c1358d.f6373b.get(i3);
                if (abstractC1359e instanceof C1358d) {
                    m20881c((C1358d) abstractC1359e, c1358d.f6372a, canvas, i, i2, colorFilter);
                } else if (abstractC1359e instanceof AbstractC1360f) {
                    m20880d(c1358d, (AbstractC1360f) abstractC1359e, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        /* renamed from: d */
        private void m20880d(C1358d c1358d, AbstractC1360f abstractC1360f, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.f6400l;
            float f2 = i2 / this.f6401m;
            float min = Math.min(f, f2);
            Matrix matrix = c1358d.f6372a;
            this.f6392d.set(matrix);
            this.f6392d.postScale(f, f2);
            float m20879e = m20879e(matrix);
            if (m20879e == 0.0f) {
                return;
            }
            abstractC1360f.m20884d(this.f6390b);
            Path path = this.f6390b;
            this.f6391c.reset();
            if (abstractC1360f.mo20885c()) {
                this.f6391c.setFillType(abstractC1360f.f6387c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f6391c.addPath(path, this.f6392d);
                canvas.clipPath(this.f6391c);
                return;
            }
            C1357c c1357c = (C1357c) abstractC1360f;
            float f3 = c1357c.f6366k;
            if (f3 != 0.0f || c1357c.f6367l != 1.0f) {
                float f4 = c1357c.f6368m;
                float f5 = (f3 + f4) % 1.0f;
                float f6 = (c1357c.f6367l + f4) % 1.0f;
                if (this.f6395g == null) {
                    this.f6395g = new PathMeasure();
                }
                this.f6395g.setPath(this.f6390b, false);
                float length = this.f6395g.getLength();
                float f7 = f5 * length;
                float f8 = f6 * length;
                path.reset();
                if (f7 > f8) {
                    this.f6395g.getSegment(f7, length, path, true);
                    this.f6395g.getSegment(0.0f, f8, path, true);
                } else {
                    this.f6395g.getSegment(f7, f8, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f6391c.addPath(path, this.f6392d);
            if (c1357c.f6363h.m24619l()) {
                C0468b c0468b = c1357c.f6363h;
                if (this.f6394f == null) {
                    Paint paint = new Paint(1);
                    this.f6394f = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f6394f;
                if (c0468b.m24623h()) {
                    Shader m24625f = c0468b.m24625f();
                    m24625f.setLocalMatrix(this.f6392d);
                    paint2.setShader(m24625f);
                    paint2.setAlpha(Math.round(c1357c.f6365j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(C1354i.m20906a(c0468b.m24626e(), c1357c.f6365j));
                }
                paint2.setColorFilter(colorFilter);
                this.f6391c.setFillType(c1357c.f6387c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f6391c, paint2);
            }
            if (!c1357c.f6361f.m24619l()) {
                return;
            }
            C0468b c0468b2 = c1357c.f6361f;
            if (this.f6393e == null) {
                Paint paint3 = new Paint(1);
                this.f6393e = paint3;
                paint3.setStyle(Paint.Style.STROKE);
            }
            Paint paint4 = this.f6393e;
            Paint.Join join = c1357c.f6370o;
            if (join != null) {
                paint4.setStrokeJoin(join);
            }
            Paint.Cap cap = c1357c.f6369n;
            if (cap != null) {
                paint4.setStrokeCap(cap);
            }
            paint4.setStrokeMiter(c1357c.f6371p);
            if (c0468b2.m24623h()) {
                Shader m24625f2 = c0468b2.m24625f();
                m24625f2.setLocalMatrix(this.f6392d);
                paint4.setShader(m24625f2);
                paint4.setAlpha(Math.round(c1357c.f6364i * 255.0f));
            } else {
                paint4.setShader(null);
                paint4.setAlpha(255);
                paint4.setColor(C1354i.m20906a(c0468b2.m24626e(), c1357c.f6364i));
            }
            paint4.setColorFilter(colorFilter);
            paint4.setStrokeWidth(c1357c.f6362g * min * m20879e);
            canvas.drawPath(this.f6391c, paint4);
        }

        /* renamed from: e */
        private float m20879e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float m20883a = m20883a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(m20883a) / max;
            }
            return 0.0f;
        }

        /* renamed from: b */
        public void m20882b(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            m20881c(this.f6397i, f6389a, canvas, i, i2, colorFilter);
        }

        /* renamed from: f */
        public boolean m20878f() {
            if (this.f6404p == null) {
                this.f6404p = Boolean.valueOf(this.f6397i.mo20887a());
            }
            return this.f6404p.booleanValue();
        }

        /* renamed from: g */
        public boolean m20877g(int[] iArr) {
            return this.f6397i.mo20886b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f6402n;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.f6402n = i;
        }
    }

    /* renamed from: b.r.a.a.i$h */
    /* loaded from: classes.dex */
    public static class C1362h extends Drawable.ConstantState {

        /* renamed from: a */
        int f6406a;

        /* renamed from: b */
        C1361g f6407b;

        /* renamed from: c */
        ColorStateList f6408c;

        /* renamed from: d */
        PorterDuff.Mode f6409d;

        /* renamed from: e */
        boolean f6410e;

        /* renamed from: f */
        Bitmap f6411f;

        /* renamed from: g */
        ColorStateList f6412g;

        /* renamed from: h */
        PorterDuff.Mode f6413h;

        /* renamed from: i */
        int f6414i;

        /* renamed from: j */
        boolean f6415j;

        /* renamed from: k */
        boolean f6416k;

        /* renamed from: l */
        Paint f6417l;

        public C1362h() {
            this.f6408c = null;
            this.f6409d = C1354i.f6350b;
            this.f6407b = new C1361g();
        }

        public C1362h(C1362h c1362h) {
            this.f6408c = null;
            this.f6409d = C1354i.f6350b;
            if (c1362h != null) {
                this.f6406a = c1362h.f6406a;
                C1361g c1361g = new C1361g(c1362h.f6407b);
                this.f6407b = c1361g;
                if (c1362h.f6407b.f6394f != null) {
                    c1361g.f6394f = new Paint(c1362h.f6407b.f6394f);
                }
                if (c1362h.f6407b.f6393e != null) {
                    this.f6407b.f6393e = new Paint(c1362h.f6407b.f6393e);
                }
                this.f6408c = c1362h.f6408c;
                this.f6409d = c1362h.f6409d;
                this.f6410e = c1362h.f6410e;
            }
        }

        /* renamed from: a */
        public boolean m20876a(int i, int i2) {
            return i == this.f6411f.getWidth() && i2 == this.f6411f.getHeight();
        }

        /* renamed from: b */
        public boolean m20875b() {
            return !this.f6416k && this.f6412g == this.f6408c && this.f6413h == this.f6409d && this.f6415j == this.f6410e && this.f6414i == this.f6407b.getRootAlpha();
        }

        /* renamed from: c */
        public void m20874c(int i, int i2) {
            if (this.f6411f == null || !m20876a(i, i2)) {
                this.f6411f = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.f6416k = true;
            }
        }

        /* renamed from: d */
        public void m20873d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f6411f, (Rect) null, rect, m20872e(colorFilter));
        }

        /* renamed from: e */
        public Paint m20872e(ColorFilter colorFilter) {
            if (m20871f() || colorFilter != null) {
                if (this.f6417l == null) {
                    Paint paint = new Paint();
                    this.f6417l = paint;
                    paint.setFilterBitmap(true);
                }
                this.f6417l.setAlpha(this.f6407b.getRootAlpha());
                this.f6417l.setColorFilter(colorFilter);
                return this.f6417l;
            }
            return null;
        }

        /* renamed from: f */
        public boolean m20871f() {
            return this.f6407b.getRootAlpha() < 255;
        }

        /* renamed from: g */
        public boolean m20870g() {
            return this.f6407b.m20878f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6406a;
        }

        /* renamed from: h */
        public boolean m20869h(int[] iArr) {
            boolean m20877g = this.f6407b.m20877g(iArr);
            this.f6416k |= m20877g;
            return m20877g;
        }

        /* renamed from: i */
        public void m20868i() {
            this.f6412g = this.f6408c;
            this.f6413h = this.f6409d;
            this.f6414i = this.f6407b.getRootAlpha();
            this.f6415j = this.f6410e;
            this.f6416k = false;
        }

        /* renamed from: j */
        public void m20867j(int i, int i2) {
            this.f6411f.eraseColor(0);
            this.f6407b.m20882b(new Canvas(this.f6411f), i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C1354i(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C1354i(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.r.a.a.i$i */
    /* loaded from: classes.dex */
    public static class C1363i extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f6418a;

        public C1363i(Drawable.ConstantState constantState) {
            this.f6418a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f6418a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6418a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1354i c1354i = new C1354i();
            c1354i.f6349a = (VectorDrawable) this.f6418a.newDrawable();
            return c1354i;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C1354i c1354i = new C1354i();
            c1354i.f6349a = (VectorDrawable) this.f6418a.newDrawable(resources);
            return c1354i;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C1354i c1354i = new C1354i();
            c1354i.f6349a = (VectorDrawable) this.f6418a.newDrawable(resources, theme);
            return c1354i;
        }
    }

    C1354i() {
        this.f6355g = true;
        this.f6357i = new float[9];
        this.f6358j = new Matrix();
        this.f6359k = new Rect();
        this.f6351c = new C1362h();
    }

    C1354i(C1362h c1362h) {
        this.f6355g = true;
        this.f6357i = new float[9];
        this.f6358j = new Matrix();
        this.f6359k = new Rect();
        this.f6351c = c1362h;
        this.f6352d = m20897j(this.f6352d, c1362h.f6408c, c1362h.f6409d);
    }

    /* renamed from: a */
    static int m20906a(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    /* renamed from: b */
    public static C1354i m20905b(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C1354i c1354i = new C1354i();
            c1354i.f6349a = C0477f.m24593a(resources, i, theme);
            c1354i.f6356h = new C1363i(c1354i.f6349a.getConstantState());
            return c1354i;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                next = xml.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            return m20904c(resources, xml, asAttributeSet, theme);
        } catch (IOException | XmlPullParserException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        }
    }

    /* renamed from: c */
    public static C1354i m20904c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C1354i c1354i = new C1354i();
        c1354i.inflate(resources, xmlPullParser, attributeSet, theme);
        return c1354i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private void m20902e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        C1356b c1356b;
        C1362h c1362h = this.f6351c;
        C1361g c1361g = c1362h.f6407b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c1361g.f6397i);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C1358d c1358d = (C1358d) arrayDeque.peek();
                if ("path".equals(name)) {
                    C1357c c1357c = new C1357c();
                    c1357c.m20892g(resources, attributeSet, theme, xmlPullParser);
                    c1358d.f6373b.add(c1357c);
                    if (c1357c.getPathName() != null) {
                        c1361g.f6405q.put(c1357c.getPathName(), c1357c);
                    }
                    z = false;
                    c1356b = c1357c;
                } else if ("clip-path".equals(name)) {
                    C1356b c1356b2 = new C1356b();
                    c1356b2.m20896e(resources, attributeSet, theme, xmlPullParser);
                    c1358d.f6373b.add(c1356b2);
                    String pathName = c1356b2.getPathName();
                    c1356b = c1356b2;
                    if (pathName != null) {
                        c1361g.f6405q.put(c1356b2.getPathName(), c1356b2);
                        c1356b = c1356b2;
                    }
                } else if ("group".equals(name)) {
                    C1358d c1358d2 = new C1358d();
                    c1358d2.m20890c(resources, attributeSet, theme, xmlPullParser);
                    c1358d.f6373b.add(c1358d2);
                    arrayDeque.push(c1358d2);
                    if (c1358d2.getGroupName() != null) {
                        c1361g.f6405q.put(c1358d2.getGroupName(), c1358d2);
                    }
                    i = c1362h.f6406a;
                    i2 = c1358d2.f6382k;
                    c1362h.f6406a = i2 | i;
                }
                i = c1362h.f6406a;
                i2 = c1356b.f6388d;
                c1362h.f6406a = i2 | i;
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (!z) {
            return;
        }
        throw new XmlPullParserException("no path defined");
    }

    /* renamed from: f */
    private boolean m20901f() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && C0485a.m24549f(this) == 1;
    }

    /* renamed from: g */
    private static PorterDuff.Mode m20900g(int i, PorterDuff.Mode mode) {
        if (i != 3) {
            if (i == 5) {
                return PorterDuff.Mode.SRC_IN;
            }
            if (i == 9) {
                return PorterDuff.Mode.SRC_ATOP;
            }
            switch (i) {
                case 14:
                    return PorterDuff.Mode.MULTIPLY;
                case 15:
                    return PorterDuff.Mode.SCREEN;
                case 16:
                    return PorterDuff.Mode.ADD;
                default:
                    return mode;
            }
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    /* renamed from: i */
    private void m20898i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        C1362h c1362h = this.f6351c;
        C1361g c1361g = c1362h.f6407b;
        c1362h.f6409d = m20900g(C0484g.m24576g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList m24580c = C0484g.m24580c(typedArray, xmlPullParser, theme, "tint", 1);
        if (m24580c != null) {
            c1362h.f6408c = m24580c;
        }
        c1362h.f6410e = C0484g.m24582a(typedArray, xmlPullParser, "autoMirrored", 5, c1362h.f6410e);
        c1361g.f6400l = C0484g.m24577f(typedArray, xmlPullParser, "viewportWidth", 7, c1361g.f6400l);
        float m24577f = C0484g.m24577f(typedArray, xmlPullParser, "viewportHeight", 8, c1361g.f6401m);
        c1361g.f6401m = m24577f;
        if (c1361g.f6400l <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (m24577f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        } else {
            c1361g.f6398j = typedArray.getDimension(3, c1361g.f6398j);
            float dimension = typedArray.getDimension(2, c1361g.f6399k);
            c1361g.f6399k = dimension;
            if (c1361g.f6398j <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            } else {
                c1361g.setAlpha(C0484g.m24577f(typedArray, xmlPullParser, "alpha", 4, c1361g.getAlpha()));
                String string = typedArray.getString(0);
                if (string == null) {
                    return;
                }
                c1361g.f6403o = string;
                c1361g.f6405q.put(string, c1361g);
            }
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24553b(drawable);
            return false;
        }
        return false;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* renamed from: d */
    public Object m20903d(String str) {
        return this.f6351c.f6407b.f6405q.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f6359k);
        if (this.f6359k.width() <= 0 || this.f6359k.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f6353e;
        if (colorFilter == null) {
            colorFilter = this.f6352d;
        }
        canvas.getMatrix(this.f6358j);
        this.f6358j.getValues(this.f6357i);
        float abs = Math.abs(this.f6357i[0]);
        float abs2 = Math.abs(this.f6357i[4]);
        float abs3 = Math.abs(this.f6357i[1]);
        float abs4 = Math.abs(this.f6357i[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int min = Math.min((int) IjkMediaMeta.FF_PROFILE_H264_INTRA, (int) (this.f6359k.width() * abs));
        int min2 = Math.min((int) IjkMediaMeta.FF_PROFILE_H264_INTRA, (int) (this.f6359k.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        Rect rect = this.f6359k;
        canvas.translate(rect.left, rect.top);
        if (m20901f()) {
            canvas.translate(this.f6359k.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f6359k.offsetTo(0, 0);
        this.f6351c.m20874c(min, min2);
        if (!this.f6355g) {
            this.f6351c.m20867j(min, min2);
        } else if (!this.f6351c.m20875b()) {
            this.f6351c.m20867j(min, min2);
            this.f6351c.m20868i();
        }
        this.f6351c.m20873d(canvas, colorFilter, this.f6359k);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f6349a;
        return drawable != null ? C0485a.m24551d(drawable) : this.f6351c.f6407b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f6351c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f6349a;
        return drawable != null ? C0485a.m24550e(drawable) : this.f6353e;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f6349a == null || Build.VERSION.SDK_INT < 24) {
            this.f6351c.f6406a = getChangingConfigurations();
            return this.f6351c;
        }
        return new C1363i(this.f6349a.getConstantState());
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f6351c.f6407b.f6399k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f6351c.f6407b.f6398j;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* renamed from: h */
    public void m20899h(boolean z) {
        this.f6355g = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24548g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C1362h c1362h = this.f6351c;
        c1362h.f6407b = new C1361g();
        TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6320a);
        m20898i(m24572k, xmlPullParser, theme);
        m24572k.recycle();
        c1362h.f6406a = getChangingConfigurations();
        c1362h.f6416k = true;
        m20902e(resources, xmlPullParser, attributeSet, theme);
        this.f6352d = m20897j(this.f6352d, c1362h.f6408c, c1362h.f6409d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f6349a;
        return drawable != null ? C0485a.m24547h(drawable) : this.f6351c.f6410e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C1362h c1362h;
        ColorStateList colorStateList;
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((c1362h = this.f6351c) != null && (c1362h.m20870g() || ((colorStateList = this.f6351c.f6408c) != null && colorStateList.isStateful())));
    }

    /* renamed from: j */
    PorterDuffColorFilter m20897j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f6354f && super.mutate() == this) {
            this.f6351c = new C1362h(this.f6351c);
            this.f6354f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        C1362h c1362h = this.f6351c;
        ColorStateList colorStateList = c1362h.f6408c;
        if (colorStateList != null && (mode = c1362h.f6409d) != null) {
            this.f6352d = m20897j(this.f6352d, colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!c1362h.m20870g() || !c1362h.m20869h(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f6351c.f6407b.getRootAlpha() == i) {
        } else {
            this.f6351c.f6407b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24545j(drawable, z);
        } else {
            this.f6351c.f6410e = z;
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f6353e = colorFilter;
        invalidateSelf();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1353h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTint(int i) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24541n(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24540o(drawable, colorStateList);
            return;
        }
        C1362h c1362h = this.f6351c;
        if (c1362h.f6408c == colorStateList) {
            return;
        }
        c1362h.f6408c = colorStateList;
        this.f6352d = m20897j(this.f6352d, colorStateList, c1362h.f6409d);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            C0485a.m24539p(drawable, mode);
            return;
        }
        C1362h c1362h = this.f6351c;
        if (c1362h.f6409d == mode) {
            return;
        }
        c1362h.f6409d = mode;
        this.f6352d = m20897j(this.f6352d, c1362h.f6408c, mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f6349a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f6349a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
