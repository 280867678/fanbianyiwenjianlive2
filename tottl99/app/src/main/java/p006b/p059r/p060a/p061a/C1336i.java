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
import androidx.core.content.p005d.C0457b;
import androidx.core.content.p005d.C0466f;
import androidx.core.content.p005d.C0473g;
import androidx.core.graphics.drawable.C0474a;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p020d.C0908a;
import p006b.p028g.p029d.C1001c;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.r.a.a.i */
/* loaded from: classes.dex */
public class C1336i extends AbstractC1335h {

    /* renamed from: b */
    static final PorterDuff.Mode f6344b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private C1344h f6345c;

    /* renamed from: d */
    private PorterDuffColorFilter f6346d;

    /* renamed from: e */
    private ColorFilter f6347e;

    /* renamed from: f */
    private boolean f6348f;

    /* renamed from: g */
    private boolean f6349g;

    /* renamed from: h */
    private Drawable.ConstantState f6350h;

    /* renamed from: i */
    private final float[] f6351i;

    /* renamed from: j */
    private final Matrix f6352j;

    /* renamed from: k */
    private final Rect f6353k;

    /* renamed from: b.r.a.a.i$b */
    /* loaded from: classes.dex */
    public static class C1338b extends AbstractC1342f {
        C1338b() {
        }

        C1338b(C1338b c1338b) {
            super(c1338b);
        }

        /* renamed from: f */
        private void m7129f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6380b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f6379a = C1001c.m5770d(string2);
            }
            this.f6381c = C0473g.m2539g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // p006b.p059r.p060a.p061a.C1336i.AbstractC1342f
        /* renamed from: c */
        public boolean mo6604c() {
            return true;
        }

        /* renamed from: e */
        public void mo6605e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (!C0473g.m2542j(xmlPullParser, "pathData")) {
                return;
            }
            TypedArray m2543k = C0473g.m2543k(resources, theme, attributeSet, C1324a.f6317d);
            m7129f(m2543k, xmlPullParser);
            m2543k.recycle();
        }
    }

    /* renamed from: b.r.a.a.i$c */
    /* loaded from: classes.dex */
    public static class C1339c extends AbstractC1342f {

        /* renamed from: e */
        private int[] f6354e;

        /* renamed from: f */
        C0457b f6355f;

        /* renamed from: g */
        float f6356g;

        /* renamed from: h */
        C0457b f6357h;

        /* renamed from: i */
        float f6358i;

        /* renamed from: j */
        float f6359j;

        /* renamed from: k */
        float f6360k;

        /* renamed from: l */
        float f6361l;

        /* renamed from: m */
        float f6362m;

        /* renamed from: n */
        Paint.Cap f6363n;

        /* renamed from: o */
        Paint.Join f6364o;

        /* renamed from: p */
        float f6365p;

        C1339c() {
            this.f6356g = 0.0f;
            this.f6358i = 1.0f;
            this.f6359j = 1.0f;
            this.f6360k = 0.0f;
            this.f6361l = 1.0f;
            this.f6362m = 0.0f;
            this.f6363n = Paint.Cap.BUTT;
            this.f6364o = Paint.Join.MITER;
            this.f6365p = 4.0f;
        }

        C1339c(C1339c c1339c) {
            super(c1339c);
            this.f6356g = 0.0f;
            this.f6358i = 1.0f;
            this.f6359j = 1.0f;
            this.f6360k = 0.0f;
            this.f6361l = 1.0f;
            this.f6362m = 0.0f;
            this.f6363n = Paint.Cap.BUTT;
            this.f6364o = Paint.Join.MITER;
            this.f6365p = 4.0f;
            this.f6354e = c1339c.f6354e;
            this.f6355f = c1339c.f6355f;
            this.f6356g = c1339c.f6356g;
            this.f6358i = c1339c.f6358i;
            this.f6357h = c1339c.f6357h;
            this.f6381c = c1339c.f6381c;
            this.f6359j = c1339c.f6359j;
            this.f6360k = c1339c.f6360k;
            this.f6361l = c1339c.f6361l;
            this.f6362m = c1339c.f6362m;
            this.f6363n = c1339c.f6363n;
            this.f6364o = c1339c.f6364o;
            this.f6365p = c1339c.f6365p;
        }

        /* renamed from: e */
        private Paint.Cap m7132e(int i, Paint.Cap cap) {
            return i != 0 ? i != 1 ? i != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        /* renamed from: f */
        private Paint.Join m7133f(int i, Paint.Join join) {
            return i != 0 ? i != 1 ? i != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        /* renamed from: h */
        private void m7134h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f6354e = null;
            if (!C0473g.m2542j(xmlPullParser, "pathData")) {
                return;
            }
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6380b = string;
            }
            String string2 = typedArray.getString(2);
            if (string2 != null) {
                this.f6379a = C1001c.m5770d(string2);
            }
            this.f6357h = C0473g.m2537e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
            this.f6359j = C0473g.m2538f(typedArray, xmlPullParser, "fillAlpha", 12, this.f6359j);
            this.f6363n = m7132e(C0473g.m2539g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f6363n);
            this.f6364o = m7133f(C0473g.m2539g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f6364o);
            this.f6365p = C0473g.m2538f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f6365p);
            this.f6355f = C0473g.m2537e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
            this.f6358i = C0473g.m2538f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f6358i);
            this.f6356g = C0473g.m2538f(typedArray, xmlPullParser, "strokeWidth", 4, this.f6356g);
            this.f6361l = C0473g.m2538f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f6361l);
            this.f6362m = C0473g.m2538f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f6362m);
            this.f6360k = C0473g.m2538f(typedArray, xmlPullParser, "trimPathStart", 5, this.f6360k);
            this.f6381c = C0473g.m2539g(typedArray, xmlPullParser, "fillType", 13, this.f6381c);
        }

        @Override // p006b.p059r.p060a.p061a.C1336i.AbstractC1341e
        /* renamed from: a */
        public boolean mo6606a() {
            return this.f6357h.mo2682i() || this.f6355f.mo2682i();
        }

        @Override // p006b.p059r.p060a.p061a.C1336i.AbstractC1341e
        /* renamed from: b */
        public boolean mo6607b(int[] iArr) {
            return this.f6355f.mo2683j(iArr) | this.f6357h.mo2683j(iArr);
        }

        /* renamed from: g */
        public void mo6608g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray m2543k = C0473g.m2543k(resources, theme, attributeSet, C1324a.f6316c);
            m7134h(m2543k, xmlPullParser, theme);
            m2543k.recycle();
        }

        float getFillAlpha() {
            return this.f6359j;
        }

        int getFillColor() {
            return this.f6357h.mo2679e();
        }

        float getStrokeAlpha() {
            return this.f6358i;
        }

        int getStrokeColor() {
            return this.f6355f.mo2679e();
        }

        float getStrokeWidth() {
            return this.f6356g;
        }

        float getTrimPathEnd() {
            return this.f6361l;
        }

        float getTrimPathOffset() {
            return this.f6362m;
        }

        float getTrimPathStart() {
            return this.f6360k;
        }

        void setFillAlpha(float f) {
            this.f6359j = f;
        }

        void setFillColor(int i) {
            this.f6357h.mo2684k(i);
        }

        void setStrokeAlpha(float f) {
            this.f6358i = f;
        }

        void setStrokeColor(int i) {
            this.f6355f.mo2684k(i);
        }

        void setStrokeWidth(float f) {
            this.f6356g = f;
        }

        void setTrimPathEnd(float f) {
            this.f6361l = f;
        }

        void setTrimPathOffset(float f) {
            this.f6362m = f;
        }

        void setTrimPathStart(float f) {
            this.f6360k = f;
        }
    }

    /* renamed from: b.r.a.a.i$d */
    /* loaded from: classes.dex */
    public static class C1340d extends AbstractC1341e {

        /* renamed from: a */
        final Matrix f6366a;

        /* renamed from: b */
        final ArrayList<AbstractC1341e> f6367b;

        /* renamed from: c */
        float f6368c;

        /* renamed from: d */
        private float f6369d;

        /* renamed from: e */
        private float f6370e;

        /* renamed from: f */
        private float f6371f;

        /* renamed from: g */
        private float f6372g;

        /* renamed from: h */
        private float f6373h;

        /* renamed from: i */
        private float f6374i;

        /* renamed from: j */
        final Matrix f6375j;

        /* renamed from: k */
        int f6376k;

        /* renamed from: l */
        private int[] f6377l;

        /* renamed from: m */
        private String f6378m;

        public C1340d() {
            super();
            this.f6366a = new Matrix();
            this.f6367b = new ArrayList<>();
            this.f6368c = 0.0f;
            this.f6369d = 0.0f;
            this.f6370e = 0.0f;
            this.f6371f = 1.0f;
            this.f6372g = 1.0f;
            this.f6373h = 0.0f;
            this.f6374i = 0.0f;
            this.f6375j = new Matrix();
            this.f6378m = null;
        }

        public C1340d(C1340d c1340d, C0908a<String, Object> c0908a) {
            super();
            AbstractC1342f c1338b;
            this.f6366a = new Matrix();
            this.f6367b = new ArrayList<>();
            this.f6368c = 0.0f;
            this.f6369d = 0.0f;
            this.f6370e = 0.0f;
            this.f6371f = 1.0f;
            this.f6372g = 1.0f;
            this.f6373h = 0.0f;
            this.f6374i = 0.0f;
            Matrix matrix = new Matrix();
            this.f6375j = matrix;
            this.f6378m = null;
            this.f6368c = c1340d.f6368c;
            this.f6369d = c1340d.f6369d;
            this.f6370e = c1340d.f6370e;
            this.f6371f = c1340d.f6371f;
            this.f6372g = c1340d.f6372g;
            this.f6373h = c1340d.f6373h;
            this.f6374i = c1340d.f6374i;
            this.f6377l = c1340d.f6377l;
            String str = c1340d.f6378m;
            this.f6378m = str;
            this.f6376k = c1340d.f6376k;
            if (str != null) {
                c0908a.put(str, this);
            }
            matrix.set(c1340d.f6375j);
            ArrayList<AbstractC1341e> arrayList = c1340d.f6367b;
            for (int i = 0; i < arrayList.size(); i++) {
                AbstractC1341e abstractC1341e = arrayList.get(i);
                if (abstractC1341e instanceof C1340d) {
                    this.f6367b.add(new C1340d((C1340d) abstractC1341e, c0908a));
                } else {
                    if (abstractC1341e instanceof C1339c) {
                        c1338b = new C1339c((C1339c) abstractC1341e);
                    } else if (!(abstractC1341e instanceof C1338b)) {
                        throw new IllegalStateException("Unknown object in the tree!");
                    } else {
                        c1338b = new C1338b((C1338b) abstractC1341e);
                    }
                    this.f6367b.add(c1338b);
                    String str2 = c1338b.f6380b;
                    if (str2 != null) {
                        c0908a.put(str2, c1338b);
                    }
                }
            }
        }

        /* renamed from: d */
        private void m7138d() {
            this.f6375j.reset();
            this.f6375j.postTranslate(-this.f6369d, -this.f6370e);
            this.f6375j.postScale(this.f6371f, this.f6372g);
            this.f6375j.postRotate(this.f6368c, 0.0f, 0.0f);
            this.f6375j.postTranslate(this.f6373h + this.f6369d, this.f6374i + this.f6370e);
        }

        /* renamed from: e */
        private void m7139e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f6377l = null;
            this.f6368c = C0473g.m2538f(typedArray, xmlPullParser, "rotation", 5, this.f6368c);
            this.f6369d = typedArray.getFloat(1, this.f6369d);
            this.f6370e = typedArray.getFloat(2, this.f6370e);
            this.f6371f = C0473g.m2538f(typedArray, xmlPullParser, "scaleX", 3, this.f6371f);
            this.f6372g = C0473g.m2538f(typedArray, xmlPullParser, "scaleY", 4, this.f6372g);
            this.f6373h = C0473g.m2538f(typedArray, xmlPullParser, "translateX", 6, this.f6373h);
            this.f6374i = C0473g.m2538f(typedArray, xmlPullParser, "translateY", 7, this.f6374i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6378m = string;
            }
            m7138d();
        }

        @Override // p006b.p059r.p060a.p061a.C1336i.AbstractC1341e
        /* renamed from: a */
        public boolean mo6606a() {
            for (int i = 0; i < this.f6367b.size(); i++) {
                if (this.f6367b.get(i).mo6606a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // p006b.p059r.p060a.p061a.C1336i.AbstractC1341e
        /* renamed from: b */
        public boolean mo6607b(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f6367b.size(); i++) {
                z |= this.f6367b.get(i).mo6607b(iArr);
            }
            return z;
        }

        /* renamed from: c */
        public void mo6625c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray m2543k = C0473g.m2543k(resources, theme, attributeSet, C1324a.f6315b);
            m7139e(m2543k, xmlPullParser);
            m2543k.recycle();
        }

        public String getGroupName() {
            return this.f6378m;
        }

        public Matrix getLocalMatrix() {
            return this.f6375j;
        }

        public float getPivotX() {
            return this.f6369d;
        }

        public float getPivotY() {
            return this.f6370e;
        }

        public float getRotation() {
            return this.f6368c;
        }

        public float getScaleX() {
            return this.f6371f;
        }

        public float getScaleY() {
            return this.f6372g;
        }

        public float getTranslateX() {
            return this.f6373h;
        }

        public float getTranslateY() {
            return this.f6374i;
        }

        public void setPivotX(float f) {
            if (f != this.f6369d) {
                this.f6369d = f;
                m7138d();
            }
        }

        public void setPivotY(float f) {
            if (f != this.f6370e) {
                this.f6370e = f;
                m7138d();
            }
        }

        public void setRotation(float f) {
            if (f != this.f6368c) {
                this.f6368c = f;
                m7138d();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f6371f) {
                this.f6371f = f;
                m7138d();
            }
        }

        public void setScaleY(float f) {
            if (f != this.f6372g) {
                this.f6372g = f;
                m7138d();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.f6373h) {
                this.f6373h = f;
                m7138d();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.f6374i) {
                this.f6374i = f;
                m7138d();
            }
        }
    }

    /* renamed from: b.r.a.a.i$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1341e {
        private AbstractC1341e() {
        }

        /* renamed from: a */
        public boolean mo6606a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo6607b(int[] iArr) {
            return false;
        }
    }

    /* renamed from: b.r.a.a.i$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1342f extends AbstractC1341e {

        /* renamed from: a */
        protected C1001c.C1003b[] f6379a;

        /* renamed from: b */
        String f6380b;

        /* renamed from: c */
        int f6381c;

        /* renamed from: d */
        int f6382d;

        public AbstractC1342f() {
            super();
            this.f6379a = null;
            this.f6381c = 0;
        }

        public AbstractC1342f(AbstractC1342f abstractC1342f) {
            super();
            this.f6379a = null;
            this.f6381c = 0;
            this.f6380b = abstractC1342f.f6380b;
            this.f6382d = abstractC1342f.f6382d;
            this.f6379a = C1001c.m5772f(abstractC1342f.f6379a);
        }

        /* renamed from: c */
        public boolean mo6604c() {
            return false;
        }

        /* renamed from: d */
        public void mo6642d(Path path) {
            path.reset();
            C1001c.C1003b[] c1003bArr = this.f6379a;
            if (c1003bArr != null) {
                C1001c.C1003b.m5780e(c1003bArr, path);
            }
        }

        public C1001c.C1003b[] getPathData() {
            return this.f6379a;
        }

        public String getPathName() {
            return this.f6380b;
        }

        public void setPathData(C1001c.C1003b[] c1003bArr) {
            if (!C1001c.m5768b(this.f6379a, c1003bArr)) {
                this.f6379a = C1001c.m5772f(c1003bArr);
            } else {
                C1001c.m5776j(this.f6379a, c1003bArr);
            }
        }
    }

    /* renamed from: b.r.a.a.i$g */
    /* loaded from: classes.dex */
    public static class C1343g {

        /* renamed from: a */
        private static final Matrix f6383a = new Matrix();

        /* renamed from: b */
        private final Path f6384b;

        /* renamed from: c */
        private final Path f6385c;

        /* renamed from: d */
        private final Matrix f6386d;

        /* renamed from: e */
        Paint f6387e;

        /* renamed from: f */
        Paint f6388f;

        /* renamed from: g */
        private PathMeasure f6389g;

        /* renamed from: h */
        private int f6390h;

        /* renamed from: i */
        final C1340d f6391i;

        /* renamed from: j */
        float f6392j;

        /* renamed from: k */
        float f6393k;

        /* renamed from: l */
        float f6394l;

        /* renamed from: m */
        float f6395m;

        /* renamed from: n */
        int f6396n;

        /* renamed from: o */
        String f6397o;

        /* renamed from: p */
        Boolean f6398p;

        /* renamed from: q */
        final C0908a<String, Object> f6399q;

        public C1343g() {
            this.f6386d = new Matrix();
            this.f6392j = 0.0f;
            this.f6393k = 0.0f;
            this.f6394l = 0.0f;
            this.f6395m = 0.0f;
            this.f6396n = 255;
            this.f6397o = null;
            this.f6398p = null;
            this.f6399q = new C0908a<>();
            this.f6391i = new C1340d();
            this.f6384b = new Path();
            this.f6385c = new Path();
        }

        public C1343g(C1343g c1343g) {
            this.f6386d = new Matrix();
            this.f6392j = 0.0f;
            this.f6393k = 0.0f;
            this.f6394l = 0.0f;
            this.f6395m = 0.0f;
            this.f6396n = 255;
            this.f6397o = null;
            this.f6398p = null;
            C0908a<String, Object> c0908a = new C0908a<>();
            this.f6399q = c0908a;
            this.f6391i = new C1340d(c1343g.f6391i, c0908a);
            this.f6384b = new Path(c1343g.f6384b);
            this.f6385c = new Path(c1343g.f6385c);
            this.f6392j = c1343g.f6392j;
            this.f6393k = c1343g.f6393k;
            this.f6394l = c1343g.f6394l;
            this.f6395m = c1343g.f6395m;
            this.f6390h = c1343g.f6390h;
            this.f6396n = c1343g.f6396n;
            this.f6397o = c1343g.f6397o;
            String str = c1343g.f6397o;
            if (str != null) {
                c0908a.put(str, this);
            }
            this.f6398p = c1343g.f6398p;
        }

        /* renamed from: a */
        private static float m7147a(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        /* renamed from: c */
        private void m7148c(C1340d c1340d, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            c1340d.f6366a.set(matrix);
            c1340d.f6366a.preConcat(c1340d.f6375j);
            canvas.save();
            for (int i3 = 0; i3 < c1340d.f6367b.size(); i3++) {
                AbstractC1341e abstractC1341e = c1340d.f6367b.get(i3);
                if (abstractC1341e instanceof C1340d) {
                    m7148c((C1340d) abstractC1341e, c1340d.f6366a, canvas, i, i2, colorFilter);
                } else if (abstractC1341e instanceof AbstractC1342f) {
                    m7149d(c1340d, (AbstractC1342f) abstractC1341e, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        /* renamed from: d */
        private void m7149d(C1340d c1340d, AbstractC1342f abstractC1342f, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.f6394l;
            float f2 = i2 / this.f6395m;
            float min = Math.min(f, f2);
            Matrix matrix = c1340d.f6366a;
            this.f6386d.set(matrix);
            this.f6386d.postScale(f, f2);
            float m7150e = m7150e(matrix);
            if (m7150e == 0.0f) {
                return;
            }
            abstractC1342f.mo6642d(this.f6384b);
            Path path = this.f6384b;
            this.f6385c.reset();
            if (abstractC1342f.mo6604c()) {
                this.f6385c.setFillType(abstractC1342f.f6381c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f6385c.addPath(path, this.f6386d);
                canvas.clipPath(this.f6385c);
                return;
            }
            C1339c c1339c = (C1339c) abstractC1342f;
            float f3 = c1339c.f6360k;
            if (f3 != 0.0f || c1339c.f6361l != 1.0f) {
                float f4 = c1339c.f6362m;
                float f5 = (f3 + f4) % 1.0f;
                float f6 = (c1339c.f6361l + f4) % 1.0f;
                if (this.f6389g == null) {
                    this.f6389g = new PathMeasure();
                }
                this.f6389g.setPath(this.f6384b, false);
                float length = this.f6389g.getLength();
                float f7 = f5 * length;
                float f8 = f6 * length;
                path.reset();
                if (f7 > f8) {
                    this.f6389g.getSegment(f7, length, path, true);
                    this.f6389g.getSegment(0.0f, f8, path, true);
                } else {
                    this.f6389g.getSegment(f7, f8, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f6385c.addPath(path, this.f6386d);
            if (c1339c.f6357h.mo2685l()) {
                C0457b c0457b = c1339c.f6357h;
                if (this.f6388f == null) {
                    Paint paint = new Paint(1);
                    this.f6388f = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f6388f;
                if (c0457b.mo2681h()) {
                    Shader mo2680f = c0457b.mo2680f();
                    mo2680f.setLocalMatrix(this.f6386d);
                    paint2.setShader(mo2680f);
                    paint2.setAlpha(Math.round(c1339c.f6359j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(C1336i.m7119a(c0457b.mo2679e(), c1339c.f6359j));
                }
                paint2.setColorFilter(colorFilter);
                this.f6385c.setFillType(c1339c.f6381c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f6385c, paint2);
            }
            if (!c1339c.f6355f.mo2685l()) {
                return;
            }
            C0457b c0457b2 = c1339c.f6355f;
            if (this.f6387e == null) {
                Paint paint3 = new Paint(1);
                this.f6387e = paint3;
                paint3.setStyle(Paint.Style.STROKE);
            }
            Paint paint4 = this.f6387e;
            Paint.Join join = c1339c.f6364o;
            if (join != null) {
                paint4.setStrokeJoin(join);
            }
            Paint.Cap cap = c1339c.f6363n;
            if (cap != null) {
                paint4.setStrokeCap(cap);
            }
            paint4.setStrokeMiter(c1339c.f6365p);
            if (c0457b2.mo2681h()) {
                Shader mo2680f2 = c0457b2.mo2680f();
                mo2680f2.setLocalMatrix(this.f6386d);
                paint4.setShader(mo2680f2);
                paint4.setAlpha(Math.round(c1339c.f6358i * 255.0f));
            } else {
                paint4.setShader(null);
                paint4.setAlpha(255);
                paint4.setColor(C1336i.m7119a(c0457b2.mo2679e(), c1339c.f6358i));
            }
            paint4.setColorFilter(colorFilter);
            paint4.setStrokeWidth(c1339c.f6356g * min * m7150e);
            canvas.drawPath(this.f6385c, paint4);
        }

        /* renamed from: e */
        private float m7150e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float m7147a = m7147a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(m7147a) / max;
            }
            return 0.0f;
        }

        /* renamed from: b */
        public void mo6646b(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            m7148c(this.f6391i, f6383a, canvas, i, i2, colorFilter);
        }

        /* renamed from: f */
        public boolean mo6647f() {
            if (this.f6398p == null) {
                this.f6398p = Boolean.valueOf(this.f6391i.mo6606a());
            }
            return this.f6398p.booleanValue();
        }

        /* renamed from: g */
        public boolean mo6648g(int[] iArr) {
            return this.f6391i.mo6607b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f6396n;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.f6396n = i;
        }
    }

    /* renamed from: b.r.a.a.i$h */
    /* loaded from: classes.dex */
    public static class C1344h extends Drawable.ConstantState {

        /* renamed from: a */
        int f6400a;

        /* renamed from: b */
        C1343g f6401b;

        /* renamed from: c */
        ColorStateList f6402c;

        /* renamed from: d */
        PorterDuff.Mode f6403d;

        /* renamed from: e */
        boolean f6404e;

        /* renamed from: f */
        Bitmap f6405f;

        /* renamed from: g */
        ColorStateList f6406g;

        /* renamed from: h */
        PorterDuff.Mode f6407h;

        /* renamed from: i */
        int f6408i;

        /* renamed from: j */
        boolean f6409j;

        /* renamed from: k */
        boolean f6410k;

        /* renamed from: l */
        Paint f6411l;

        public C1344h() {
            this.f6402c = null;
            this.f6403d = C1336i.f6344b;
            this.f6401b = new C1343g();
        }

        public C1344h(C1344h c1344h) {
            this.f6402c = null;
            this.f6403d = C1336i.f6344b;
            if (c1344h != null) {
                this.f6400a = c1344h.f6400a;
                C1343g c1343g = new C1343g(c1344h.f6401b);
                this.f6401b = c1343g;
                if (c1344h.f6401b.f6388f != null) {
                    c1343g.f6388f = new Paint(c1344h.f6401b.f6388f);
                }
                if (c1344h.f6401b.f6387e != null) {
                    this.f6401b.f6387e = new Paint(c1344h.f6401b.f6387e);
                }
                this.f6402c = c1344h.f6402c;
                this.f6403d = c1344h.f6403d;
                this.f6404e = c1344h.f6404e;
            }
        }

        /* renamed from: a */
        public boolean mo6653a(int i, int i2) {
            return i == this.f6405f.getWidth() && i2 == this.f6405f.getHeight();
        }

        /* renamed from: b */
        public boolean mo6654b() {
            return !this.f6410k && this.f6406g == this.f6402c && this.f6407h == this.f6403d && this.f6409j == this.f6404e && this.f6408i == this.f6401b.getRootAlpha();
        }

        /* renamed from: c */
        public void mo6655c(int i, int i2) {
            if (this.f6405f == null || !mo6653a(i, i2)) {
                this.f6405f = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.f6410k = true;
            }
        }

        /* renamed from: d */
        public void mo6656d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f6405f, (Rect) null, rect, mo6657e(colorFilter));
        }

        /* renamed from: e */
        public Paint mo6657e(ColorFilter colorFilter) {
            if (mo6658f() || colorFilter != null) {
                if (this.f6411l == null) {
                    Paint paint = new Paint();
                    this.f6411l = paint;
                    paint.setFilterBitmap(true);
                }
                this.f6411l.setAlpha(this.f6401b.getRootAlpha());
                this.f6411l.setColorFilter(colorFilter);
                return this.f6411l;
            }
            return null;
        }

        /* renamed from: f */
        public boolean mo6658f() {
            return this.f6401b.getRootAlpha() < 255;
        }

        /* renamed from: g */
        public boolean mo6659g() {
            return this.f6401b.mo6647f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6400a;
        }

        /* renamed from: h */
        public boolean mo6661h(int[] iArr) {
            boolean mo6648g = this.f6401b.mo6648g(iArr);
            this.f6410k |= mo6648g;
            return mo6648g;
        }

        /* renamed from: i */
        public void mo6662i() {
            this.f6406g = this.f6402c;
            this.f6407h = this.f6403d;
            this.f6408i = this.f6401b.getRootAlpha();
            this.f6409j = this.f6404e;
            this.f6410k = false;
        }

        /* renamed from: j */
        public void mo6663j(int i, int i2) {
            this.f6405f.eraseColor(0);
            this.f6401b.mo6646b(new Canvas(this.f6405f), i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C1336i(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C1336i(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.r.a.a.i$i */
    /* loaded from: classes.dex */
    public static class C1345i extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f6412a;

        public C1345i(Drawable.ConstantState constantState) {
            this.f6412a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f6412a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6412a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1336i c1336i = new C1336i();
            c1336i.f6343a = (VectorDrawable) this.f6412a.newDrawable();
            return c1336i;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C1336i c1336i = new C1336i();
            c1336i.f6343a = (VectorDrawable) this.f6412a.newDrawable(resources);
            return c1336i;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C1336i c1336i = new C1336i();
            c1336i.f6343a = (VectorDrawable) this.f6412a.newDrawable(resources, theme);
            return c1336i;
        }
    }

    C1336i() {
        this.f6349g = true;
        this.f6351i = new float[9];
        this.f6352j = new Matrix();
        this.f6353k = new Rect();
        this.f6345c = new C1344h();
    }

    C1336i(C1344h c1344h) {
        this.f6349g = true;
        this.f6351i = new float[9];
        this.f6352j = new Matrix();
        this.f6353k = new Rect();
        this.f6345c = c1344h;
        this.f6346d = mo6594j(this.f6346d, c1344h.f6402c, c1344h.f6403d);
    }

    /* renamed from: a */
    static int m7119a(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    /* renamed from: b */
    public static C1336i m7120b(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C1336i c1336i = new C1336i();
            c1336i.f6343a = C0466f.m2520a(resources, i, theme);
            c1336i.f6350h = new C1345i(c1336i.f6343a.getConstantState());
            return c1336i;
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
            return m7121c(resources, xml, asAttributeSet, theme);
        } catch (IOException | XmlPullParserException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        }
    }

    /* renamed from: c */
    public static C1336i m7121c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C1336i c1336i = new C1336i();
        c1336i.inflate(resources, xmlPullParser, attributeSet, theme);
        return c1336i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private void m7122e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        C1338b c1338b;
        C1344h c1344h = this.f6345c;
        C1343g c1343g = c1344h.f6401b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c1343g.f6391i);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C1340d c1340d = (C1340d) arrayDeque.peek();
                if ("path".equals(name)) {
                    C1339c c1339c = new C1339c();
                    c1339c.mo6608g(resources, attributeSet, theme, xmlPullParser);
                    c1340d.f6367b.add(c1339c);
                    if (c1339c.getPathName() != null) {
                        c1343g.f6399q.put(c1339c.getPathName(), c1339c);
                    }
                    z = false;
                    c1338b = c1339c;
                } else if ("clip-path".equals(name)) {
                    C1338b c1338b2 = new C1338b();
                    c1338b2.mo6605e(resources, attributeSet, theme, xmlPullParser);
                    c1340d.f6367b.add(c1338b2);
                    String pathName = c1338b2.getPathName();
                    c1338b = c1338b2;
                    if (pathName != null) {
                        c1343g.f6399q.put(c1338b2.getPathName(), c1338b2);
                        c1338b = c1338b2;
                    }
                } else if ("group".equals(name)) {
                    C1340d c1340d2 = new C1340d();
                    c1340d2.mo6625c(resources, attributeSet, theme, xmlPullParser);
                    c1340d.f6367b.add(c1340d2);
                    arrayDeque.push(c1340d2);
                    if (c1340d2.getGroupName() != null) {
                        c1343g.f6399q.put(c1340d2.getGroupName(), c1340d2);
                    }
                    i = c1344h.f6400a;
                    i2 = c1340d2.f6376k;
                    c1344h.f6400a = i2 | i;
                }
                i = c1344h.f6400a;
                i2 = c1338b.f6382d;
                c1344h.f6400a = i2 | i;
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
    private boolean m7123f() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && C0474a.m2566f(this) == 1;
    }

    /* renamed from: g */
    private static PorterDuff.Mode m7124g(int i, PorterDuff.Mode mode) {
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
    private void m7125i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        C1344h c1344h = this.f6345c;
        C1343g c1343g = c1344h.f6401b;
        c1344h.f6403d = m7124g(C0473g.m2539g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList m2535c = C0473g.m2535c(typedArray, xmlPullParser, theme, "tint", 1);
        if (m2535c != null) {
            c1344h.f6402c = m2535c;
        }
        c1344h.f6404e = C0473g.m2533a(typedArray, xmlPullParser, "autoMirrored", 5, c1344h.f6404e);
        c1343g.f6394l = C0473g.m2538f(typedArray, xmlPullParser, "viewportWidth", 7, c1343g.f6394l);
        float m2538f = C0473g.m2538f(typedArray, xmlPullParser, "viewportHeight", 8, c1343g.f6395m);
        c1343g.f6395m = m2538f;
        if (c1343g.f6394l <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (m2538f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        } else {
            c1343g.f6392j = typedArray.getDimension(3, c1343g.f6392j);
            float dimension = typedArray.getDimension(2, c1343g.f6393k);
            c1343g.f6393k = dimension;
            if (c1343g.f6392j <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            } else {
                c1343g.setAlpha(C0473g.m2538f(typedArray, xmlPullParser, "alpha", 4, c1343g.getAlpha()));
                String string = typedArray.getString(0);
                if (string == null) {
                    return;
                }
                c1343g.f6397o = string;
                c1343g.f6399q.put(string, c1343g);
            }
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2562b(drawable);
            return false;
        }
        return false;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* renamed from: d */
    public Object mo6579d(String str) {
        return this.f6345c.f6401b.f6399q.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f6353k);
        if (this.f6353k.width() <= 0 || this.f6353k.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f6347e;
        if (colorFilter == null) {
            colorFilter = this.f6346d;
        }
        canvas.getMatrix(this.f6352j);
        this.f6352j.getValues(this.f6351i);
        float abs = Math.abs(this.f6351i[0]);
        float abs2 = Math.abs(this.f6351i[4]);
        float abs3 = Math.abs(this.f6351i[1]);
        float abs4 = Math.abs(this.f6351i[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int min = Math.min((int) IjkMediaMeta.FF_PROFILE_H264_INTRA, (int) (this.f6353k.width() * abs));
        int min2 = Math.min((int) IjkMediaMeta.FF_PROFILE_H264_INTRA, (int) (this.f6353k.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        Rect rect = this.f6353k;
        canvas.translate(rect.left, rect.top);
        if (m7123f()) {
            canvas.translate(this.f6353k.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f6353k.offsetTo(0, 0);
        this.f6345c.mo6655c(min, min2);
        if (!this.f6349g) {
            this.f6345c.mo6663j(min, min2);
        } else if (!this.f6345c.mo6654b()) {
            this.f6345c.mo6663j(min, min2);
            this.f6345c.mo6662i();
        }
        this.f6345c.mo6656d(canvas, colorFilter, this.f6353k);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f6343a;
        return drawable != null ? C0474a.m2564d(drawable) : this.f6345c.f6401b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f6345c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f6343a;
        return drawable != null ? C0474a.m2565e(drawable) : this.f6347e;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f6343a == null || Build.VERSION.SDK_INT < 24) {
            this.f6345c.f6400a = getChangingConfigurations();
            return this.f6345c;
        }
        return new C1345i(this.f6343a.getConstantState());
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f6345c.f6401b.f6393k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f6345c.f6401b.f6392j;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* renamed from: h */
    public void mo6588h(boolean z) {
        this.f6349g = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2567g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C1344h c1344h = this.f6345c;
        c1344h.f6401b = new C1343g();
        TypedArray m2543k = C0473g.m2543k(resources, theme, attributeSet, C1324a.f6314a);
        m7125i(m2543k, xmlPullParser, theme);
        m2543k.recycle();
        c1344h.f6400a = getChangingConfigurations();
        c1344h.f6410k = true;
        m7122e(resources, xmlPullParser, attributeSet, theme);
        this.f6346d = mo6594j(this.f6346d, c1344h.f6402c, c1344h.f6403d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f6343a;
        return drawable != null ? C0474a.m2568h(drawable) : this.f6345c.f6404e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C1344h c1344h;
        ColorStateList colorStateList;
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((c1344h = this.f6345c) != null && (c1344h.mo6659g() || ((colorStateList = this.f6345c.f6402c) != null && colorStateList.isStateful())));
    }

    /* renamed from: j */
    PorterDuffColorFilter mo6594j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f6348f && super.mutate() == this) {
            this.f6345c = new C1344h(this.f6345c);
            this.f6348f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        C1344h c1344h = this.f6345c;
        ColorStateList colorStateList = c1344h.f6402c;
        if (colorStateList != null && (mode = c1344h.f6403d) != null) {
            this.f6346d = mo6594j(this.f6346d, colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!c1344h.mo6659g() || !c1344h.mo6661h(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f6345c.f6401b.getRootAlpha() == i) {
        } else {
            this.f6345c.f6401b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2570j(drawable, z);
        } else {
            this.f6345c.f6404e = z;
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f6347e = colorFilter;
        invalidateSelf();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1335h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTint(int i) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2574n(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2575o(drawable, colorStateList);
            return;
        }
        C1344h c1344h = this.f6345c;
        if (c1344h.f6402c == colorStateList) {
            return;
        }
        c1344h.f6402c = colorStateList;
        this.f6346d = mo6594j(this.f6346d, colorStateList, c1344h.f6403d);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            C0474a.m2576p(drawable, mode);
            return;
        }
        C1344h c1344h = this.f6345c;
        if (c1344h.f6403d == mode) {
            return;
        }
        c1344h.f6403d = mode;
        this.f6346d = mo6594j(this.f6346d, c1344h.f6402c, mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f6343a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f6343a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
