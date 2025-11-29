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
import p006b.p020d.C0934a;
import p006b.p028g.p029d.C1027c;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.r.a.a.i */
/* loaded from: classes.dex */
public class C1362i extends AbstractC1361h {

    /* renamed from: b */
    static final PorterDuff.Mode f6337b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private C1370h f6338c;

    /* renamed from: d */
    private PorterDuffColorFilter f6339d;

    /* renamed from: e */
    private ColorFilter f6340e;

    /* renamed from: f */
    private boolean f6341f;

    /* renamed from: g */
    private boolean f6342g;

    /* renamed from: h */
    private Drawable.ConstantState f6343h;

    /* renamed from: i */
    private final float[] f6344i;

    /* renamed from: j */
    private final Matrix f6345j;

    /* renamed from: k */
    private final Rect f6346k;

    /* renamed from: b.r.a.a.i$b */
    /* loaded from: classes.dex */
    public static class C1364b extends AbstractC1368f {
        C1364b() {
        }

        C1364b(C1364b c1364b) {
            super(c1364b);
        }

        /* renamed from: f */
        private void m21940f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6373b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f6372a = C1027c.m23060d(string2);
            }
            this.f6374c = C0484g.m25611g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // p006b.p059r.p060a.p061a.C1362i.AbstractC1368f
        /* renamed from: c */
        public boolean mo21930c() {
            return true;
        }

        /* renamed from: e */
        public void m21941e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (!C0484g.m25608j(xmlPullParser, "pathData")) {
                return;
            }
            TypedArray m25607k = C0484g.m25607k(resources, theme, attributeSet, C1350a.f6310d);
            m21940f(m25607k, xmlPullParser);
            m25607k.recycle();
        }
    }

    /* renamed from: b.r.a.a.i$c */
    /* loaded from: classes.dex */
    public static class C1365c extends AbstractC1368f {

        /* renamed from: e */
        private int[] f6347e;

        /* renamed from: f */
        C0468b f6348f;

        /* renamed from: g */
        float f6349g;

        /* renamed from: h */
        C0468b f6350h;

        /* renamed from: i */
        float f6351i;

        /* renamed from: j */
        float f6352j;

        /* renamed from: k */
        float f6353k;

        /* renamed from: l */
        float f6354l;

        /* renamed from: m */
        float f6355m;

        /* renamed from: n */
        Paint.Cap f6356n;

        /* renamed from: o */
        Paint.Join f6357o;

        /* renamed from: p */
        float f6358p;

        C1365c() {
            this.f6349g = 0.0f;
            this.f6351i = 1.0f;
            this.f6352j = 1.0f;
            this.f6353k = 0.0f;
            this.f6354l = 1.0f;
            this.f6355m = 0.0f;
            this.f6356n = Paint.Cap.BUTT;
            this.f6357o = Paint.Join.MITER;
            this.f6358p = 4.0f;
        }

        C1365c(C1365c c1365c) {
            super(c1365c);
            this.f6349g = 0.0f;
            this.f6351i = 1.0f;
            this.f6352j = 1.0f;
            this.f6353k = 0.0f;
            this.f6354l = 1.0f;
            this.f6355m = 0.0f;
            this.f6356n = Paint.Cap.BUTT;
            this.f6357o = Paint.Join.MITER;
            this.f6358p = 4.0f;
            this.f6347e = c1365c.f6347e;
            this.f6348f = c1365c.f6348f;
            this.f6349g = c1365c.f6349g;
            this.f6351i = c1365c.f6351i;
            this.f6350h = c1365c.f6350h;
            this.f6374c = c1365c.f6374c;
            this.f6352j = c1365c.f6352j;
            this.f6353k = c1365c.f6353k;
            this.f6354l = c1365c.f6354l;
            this.f6355m = c1365c.f6355m;
            this.f6356n = c1365c.f6356n;
            this.f6357o = c1365c.f6357o;
            this.f6358p = c1365c.f6358p;
        }

        /* renamed from: e */
        private Paint.Cap m21939e(int i, Paint.Cap cap) {
            return i != 0 ? i != 1 ? i != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        /* renamed from: f */
        private Paint.Join m21938f(int i, Paint.Join join) {
            return i != 0 ? i != 1 ? i != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        /* renamed from: h */
        private void m21936h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f6347e = null;
            if (!C0484g.m25608j(xmlPullParser, "pathData")) {
                return;
            }
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6373b = string;
            }
            String string2 = typedArray.getString(2);
            if (string2 != null) {
                this.f6372a = C1027c.m23060d(string2);
            }
            this.f6350h = C0484g.m25613e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
            this.f6352j = C0484g.m25612f(typedArray, xmlPullParser, "fillAlpha", 12, this.f6352j);
            this.f6356n = m21939e(C0484g.m25611g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f6356n);
            this.f6357o = m21938f(C0484g.m25611g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f6357o);
            this.f6358p = C0484g.m25612f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f6358p);
            this.f6348f = C0484g.m25613e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
            this.f6351i = C0484g.m25612f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f6351i);
            this.f6349g = C0484g.m25612f(typedArray, xmlPullParser, "strokeWidth", 4, this.f6349g);
            this.f6354l = C0484g.m25612f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f6354l);
            this.f6355m = C0484g.m25612f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f6355m);
            this.f6353k = C0484g.m25612f(typedArray, xmlPullParser, "trimPathStart", 5, this.f6353k);
            this.f6374c = C0484g.m25611g(typedArray, xmlPullParser, "fillType", 13, this.f6374c);
        }

        @Override // p006b.p059r.p060a.p061a.C1362i.AbstractC1367e
        /* renamed from: a */
        public boolean mo21932a() {
            return this.f6350h.m25657i() || this.f6348f.m25657i();
        }

        @Override // p006b.p059r.p060a.p061a.C1362i.AbstractC1367e
        /* renamed from: b */
        public boolean mo21931b(int[] iArr) {
            return this.f6348f.m25656j(iArr) | this.f6350h.m25656j(iArr);
        }

        /* renamed from: g */
        public void m21937g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray m25607k = C0484g.m25607k(resources, theme, attributeSet, C1350a.f6309c);
            m21936h(m25607k, xmlPullParser, theme);
            m25607k.recycle();
        }

        float getFillAlpha() {
            return this.f6352j;
        }

        int getFillColor() {
            return this.f6350h.m25661e();
        }

        float getStrokeAlpha() {
            return this.f6351i;
        }

        int getStrokeColor() {
            return this.f6348f.m25661e();
        }

        float getStrokeWidth() {
            return this.f6349g;
        }

        float getTrimPathEnd() {
            return this.f6354l;
        }

        float getTrimPathOffset() {
            return this.f6355m;
        }

        float getTrimPathStart() {
            return this.f6353k;
        }

        void setFillAlpha(float f) {
            this.f6352j = f;
        }

        void setFillColor(int i) {
            this.f6350h.m25655k(i);
        }

        void setStrokeAlpha(float f) {
            this.f6351i = f;
        }

        void setStrokeColor(int i) {
            this.f6348f.m25655k(i);
        }

        void setStrokeWidth(float f) {
            this.f6349g = f;
        }

        void setTrimPathEnd(float f) {
            this.f6354l = f;
        }

        void setTrimPathOffset(float f) {
            this.f6355m = f;
        }

        void setTrimPathStart(float f) {
            this.f6353k = f;
        }
    }

    /* renamed from: b.r.a.a.i$d */
    /* loaded from: classes.dex */
    public static class C1366d extends AbstractC1367e {

        /* renamed from: a */
        final Matrix f6359a;

        /* renamed from: b */
        final ArrayList<AbstractC1367e> f6360b;

        /* renamed from: c */
        float f6361c;

        /* renamed from: d */
        private float f6362d;

        /* renamed from: e */
        private float f6363e;

        /* renamed from: f */
        private float f6364f;

        /* renamed from: g */
        private float f6365g;

        /* renamed from: h */
        private float f6366h;

        /* renamed from: i */
        private float f6367i;

        /* renamed from: j */
        final Matrix f6368j;

        /* renamed from: k */
        int f6369k;

        /* renamed from: l */
        private int[] f6370l;

        /* renamed from: m */
        private String f6371m;

        public C1366d() {
            super();
            this.f6359a = new Matrix();
            this.f6360b = new ArrayList<>();
            this.f6361c = 0.0f;
            this.f6362d = 0.0f;
            this.f6363e = 0.0f;
            this.f6364f = 1.0f;
            this.f6365g = 1.0f;
            this.f6366h = 0.0f;
            this.f6367i = 0.0f;
            this.f6368j = new Matrix();
            this.f6371m = null;
        }

        public C1366d(C1366d c1366d, C0934a<String, Object> c0934a) {
            super();
            AbstractC1368f c1364b;
            this.f6359a = new Matrix();
            this.f6360b = new ArrayList<>();
            this.f6361c = 0.0f;
            this.f6362d = 0.0f;
            this.f6363e = 0.0f;
            this.f6364f = 1.0f;
            this.f6365g = 1.0f;
            this.f6366h = 0.0f;
            this.f6367i = 0.0f;
            Matrix matrix = new Matrix();
            this.f6368j = matrix;
            this.f6371m = null;
            this.f6361c = c1366d.f6361c;
            this.f6362d = c1366d.f6362d;
            this.f6363e = c1366d.f6363e;
            this.f6364f = c1366d.f6364f;
            this.f6365g = c1366d.f6365g;
            this.f6366h = c1366d.f6366h;
            this.f6367i = c1366d.f6367i;
            this.f6370l = c1366d.f6370l;
            String str = c1366d.f6371m;
            this.f6371m = str;
            this.f6369k = c1366d.f6369k;
            if (str != null) {
                c0934a.put(str, this);
            }
            matrix.set(c1366d.f6368j);
            ArrayList<AbstractC1367e> arrayList = c1366d.f6360b;
            for (int i = 0; i < arrayList.size(); i++) {
                AbstractC1367e abstractC1367e = arrayList.get(i);
                if (abstractC1367e instanceof C1366d) {
                    this.f6360b.add(new C1366d((C1366d) abstractC1367e, c0934a));
                } else {
                    if (abstractC1367e instanceof C1365c) {
                        c1364b = new C1365c((C1365c) abstractC1367e);
                    } else if (!(abstractC1367e instanceof C1364b)) {
                        throw new IllegalStateException("Unknown object in the tree!");
                    } else {
                        c1364b = new C1364b((C1364b) abstractC1367e);
                    }
                    this.f6360b.add(c1364b);
                    String str2 = c1364b.f6373b;
                    if (str2 != null) {
                        c0934a.put(str2, c1364b);
                    }
                }
            }
        }

        /* renamed from: d */
        private void m21934d() {
            this.f6368j.reset();
            this.f6368j.postTranslate(-this.f6362d, -this.f6363e);
            this.f6368j.postScale(this.f6364f, this.f6365g);
            this.f6368j.postRotate(this.f6361c, 0.0f, 0.0f);
            this.f6368j.postTranslate(this.f6366h + this.f6362d, this.f6367i + this.f6363e);
        }

        /* renamed from: e */
        private void m21933e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f6370l = null;
            this.f6361c = C0484g.m25612f(typedArray, xmlPullParser, "rotation", 5, this.f6361c);
            this.f6362d = typedArray.getFloat(1, this.f6362d);
            this.f6363e = typedArray.getFloat(2, this.f6363e);
            this.f6364f = C0484g.m25612f(typedArray, xmlPullParser, "scaleX", 3, this.f6364f);
            this.f6365g = C0484g.m25612f(typedArray, xmlPullParser, "scaleY", 4, this.f6365g);
            this.f6366h = C0484g.m25612f(typedArray, xmlPullParser, "translateX", 6, this.f6366h);
            this.f6367i = C0484g.m25612f(typedArray, xmlPullParser, "translateY", 7, this.f6367i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f6371m = string;
            }
            m21934d();
        }

        @Override // p006b.p059r.p060a.p061a.C1362i.AbstractC1367e
        /* renamed from: a */
        public boolean mo21932a() {
            for (int i = 0; i < this.f6360b.size(); i++) {
                if (this.f6360b.get(i).mo21932a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // p006b.p059r.p060a.p061a.C1362i.AbstractC1367e
        /* renamed from: b */
        public boolean mo21931b(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f6360b.size(); i++) {
                z |= this.f6360b.get(i).mo21931b(iArr);
            }
            return z;
        }

        /* renamed from: c */
        public void m21935c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray m25607k = C0484g.m25607k(resources, theme, attributeSet, C1350a.f6308b);
            m21933e(m25607k, xmlPullParser);
            m25607k.recycle();
        }

        public String getGroupName() {
            return this.f6371m;
        }

        public Matrix getLocalMatrix() {
            return this.f6368j;
        }

        public float getPivotX() {
            return this.f6362d;
        }

        public float getPivotY() {
            return this.f6363e;
        }

        public float getRotation() {
            return this.f6361c;
        }

        public float getScaleX() {
            return this.f6364f;
        }

        public float getScaleY() {
            return this.f6365g;
        }

        public float getTranslateX() {
            return this.f6366h;
        }

        public float getTranslateY() {
            return this.f6367i;
        }

        public void setPivotX(float f) {
            if (f != this.f6362d) {
                this.f6362d = f;
                m21934d();
            }
        }

        public void setPivotY(float f) {
            if (f != this.f6363e) {
                this.f6363e = f;
                m21934d();
            }
        }

        public void setRotation(float f) {
            if (f != this.f6361c) {
                this.f6361c = f;
                m21934d();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f6364f) {
                this.f6364f = f;
                m21934d();
            }
        }

        public void setScaleY(float f) {
            if (f != this.f6365g) {
                this.f6365g = f;
                m21934d();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.f6366h) {
                this.f6366h = f;
                m21934d();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.f6367i) {
                this.f6367i = f;
                m21934d();
            }
        }
    }

    /* renamed from: b.r.a.a.i$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1367e {
        private AbstractC1367e() {
        }

        /* renamed from: a */
        public boolean mo21932a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo21931b(int[] iArr) {
            return false;
        }
    }

    /* renamed from: b.r.a.a.i$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1368f extends AbstractC1367e {

        /* renamed from: a */
        protected C1027c.C1029b[] f6372a;

        /* renamed from: b */
        String f6373b;

        /* renamed from: c */
        int f6374c;

        /* renamed from: d */
        int f6375d;

        public AbstractC1368f() {
            super();
            this.f6372a = null;
            this.f6374c = 0;
        }

        public AbstractC1368f(AbstractC1368f abstractC1368f) {
            super();
            this.f6372a = null;
            this.f6374c = 0;
            this.f6373b = abstractC1368f.f6373b;
            this.f6375d = abstractC1368f.f6375d;
            this.f6372a = C1027c.m23058f(abstractC1368f.f6372a);
        }

        /* renamed from: c */
        public boolean mo21930c() {
            return false;
        }

        /* renamed from: d */
        public void m21929d(Path path) {
            path.reset();
            C1027c.C1029b[] c1029bArr = this.f6372a;
            if (c1029bArr != null) {
                C1027c.C1029b.m23049e(c1029bArr, path);
            }
        }

        public C1027c.C1029b[] getPathData() {
            return this.f6372a;
        }

        public String getPathName() {
            return this.f6373b;
        }

        public void setPathData(C1027c.C1029b[] c1029bArr) {
            if (!C1027c.m23062b(this.f6372a, c1029bArr)) {
                this.f6372a = C1027c.m23058f(c1029bArr);
            } else {
                C1027c.m23054j(this.f6372a, c1029bArr);
            }
        }
    }

    /* renamed from: b.r.a.a.i$g */
    /* loaded from: classes.dex */
    public static class C1369g {

        /* renamed from: a */
        private static final Matrix f6376a = new Matrix();

        /* renamed from: b */
        private final Path f6377b;

        /* renamed from: c */
        private final Path f6378c;

        /* renamed from: d */
        private final Matrix f6379d;

        /* renamed from: e */
        Paint f6380e;

        /* renamed from: f */
        Paint f6381f;

        /* renamed from: g */
        private PathMeasure f6382g;

        /* renamed from: h */
        private int f6383h;

        /* renamed from: i */
        final C1366d f6384i;

        /* renamed from: j */
        float f6385j;

        /* renamed from: k */
        float f6386k;

        /* renamed from: l */
        float f6387l;

        /* renamed from: m */
        float f6388m;

        /* renamed from: n */
        int f6389n;

        /* renamed from: o */
        String f6390o;

        /* renamed from: p */
        Boolean f6391p;

        /* renamed from: q */
        final C0934a<String, Object> f6392q;

        public C1369g() {
            this.f6379d = new Matrix();
            this.f6385j = 0.0f;
            this.f6386k = 0.0f;
            this.f6387l = 0.0f;
            this.f6388m = 0.0f;
            this.f6389n = 255;
            this.f6390o = null;
            this.f6391p = null;
            this.f6392q = new C0934a<>();
            this.f6384i = new C1366d();
            this.f6377b = new Path();
            this.f6378c = new Path();
        }

        public C1369g(C1369g c1369g) {
            this.f6379d = new Matrix();
            this.f6385j = 0.0f;
            this.f6386k = 0.0f;
            this.f6387l = 0.0f;
            this.f6388m = 0.0f;
            this.f6389n = 255;
            this.f6390o = null;
            this.f6391p = null;
            C0934a<String, Object> c0934a = new C0934a<>();
            this.f6392q = c0934a;
            this.f6384i = new C1366d(c1369g.f6384i, c0934a);
            this.f6377b = new Path(c1369g.f6377b);
            this.f6378c = new Path(c1369g.f6378c);
            this.f6385j = c1369g.f6385j;
            this.f6386k = c1369g.f6386k;
            this.f6387l = c1369g.f6387l;
            this.f6388m = c1369g.f6388m;
            this.f6383h = c1369g.f6383h;
            this.f6389n = c1369g.f6389n;
            this.f6390o = c1369g.f6390o;
            String str = c1369g.f6390o;
            if (str != null) {
                c0934a.put(str, this);
            }
            this.f6391p = c1369g.f6391p;
        }

        /* renamed from: a */
        private static float m21928a(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        /* renamed from: c */
        private void m21926c(C1366d c1366d, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            c1366d.f6359a.set(matrix);
            c1366d.f6359a.preConcat(c1366d.f6368j);
            canvas.save();
            for (int i3 = 0; i3 < c1366d.f6360b.size(); i3++) {
                AbstractC1367e abstractC1367e = c1366d.f6360b.get(i3);
                if (abstractC1367e instanceof C1366d) {
                    m21926c((C1366d) abstractC1367e, c1366d.f6359a, canvas, i, i2, colorFilter);
                } else if (abstractC1367e instanceof AbstractC1368f) {
                    m21925d(c1366d, (AbstractC1368f) abstractC1367e, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        /* renamed from: d */
        private void m21925d(C1366d c1366d, AbstractC1368f abstractC1368f, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.f6387l;
            float f2 = i2 / this.f6388m;
            float min = Math.min(f, f2);
            Matrix matrix = c1366d.f6359a;
            this.f6379d.set(matrix);
            this.f6379d.postScale(f, f2);
            float m21924e = m21924e(matrix);
            if (m21924e == 0.0f) {
                return;
            }
            abstractC1368f.m21929d(this.f6377b);
            Path path = this.f6377b;
            this.f6378c.reset();
            if (abstractC1368f.mo21930c()) {
                this.f6378c.setFillType(abstractC1368f.f6374c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f6378c.addPath(path, this.f6379d);
                canvas.clipPath(this.f6378c);
                return;
            }
            C1365c c1365c = (C1365c) abstractC1368f;
            float f3 = c1365c.f6353k;
            if (f3 != 0.0f || c1365c.f6354l != 1.0f) {
                float f4 = c1365c.f6355m;
                float f5 = (f3 + f4) % 1.0f;
                float f6 = (c1365c.f6354l + f4) % 1.0f;
                if (this.f6382g == null) {
                    this.f6382g = new PathMeasure();
                }
                this.f6382g.setPath(this.f6377b, false);
                float length = this.f6382g.getLength();
                float f7 = f5 * length;
                float f8 = f6 * length;
                path.reset();
                if (f7 > f8) {
                    this.f6382g.getSegment(f7, length, path, true);
                    this.f6382g.getSegment(0.0f, f8, path, true);
                } else {
                    this.f6382g.getSegment(f7, f8, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f6378c.addPath(path, this.f6379d);
            if (c1365c.f6350h.m25654l()) {
                C0468b c0468b = c1365c.f6350h;
                if (this.f6381f == null) {
                    Paint paint = new Paint(1);
                    this.f6381f = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f6381f;
                if (c0468b.m25658h()) {
                    Shader m25660f = c0468b.m25660f();
                    m25660f.setLocalMatrix(this.f6379d);
                    paint2.setShader(m25660f);
                    paint2.setAlpha(Math.round(c1365c.f6352j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(C1362i.m21951a(c0468b.m25661e(), c1365c.f6352j));
                }
                paint2.setColorFilter(colorFilter);
                this.f6378c.setFillType(c1365c.f6374c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f6378c, paint2);
            }
            if (!c1365c.f6348f.m25654l()) {
                return;
            }
            C0468b c0468b2 = c1365c.f6348f;
            if (this.f6380e == null) {
                Paint paint3 = new Paint(1);
                this.f6380e = paint3;
                paint3.setStyle(Paint.Style.STROKE);
            }
            Paint paint4 = this.f6380e;
            Paint.Join join = c1365c.f6357o;
            if (join != null) {
                paint4.setStrokeJoin(join);
            }
            Paint.Cap cap = c1365c.f6356n;
            if (cap != null) {
                paint4.setStrokeCap(cap);
            }
            paint4.setStrokeMiter(c1365c.f6358p);
            if (c0468b2.m25658h()) {
                Shader m25660f2 = c0468b2.m25660f();
                m25660f2.setLocalMatrix(this.f6379d);
                paint4.setShader(m25660f2);
                paint4.setAlpha(Math.round(c1365c.f6351i * 255.0f));
            } else {
                paint4.setShader(null);
                paint4.setAlpha(255);
                paint4.setColor(C1362i.m21951a(c0468b2.m25661e(), c1365c.f6351i));
            }
            paint4.setColorFilter(colorFilter);
            paint4.setStrokeWidth(c1365c.f6349g * min * m21924e);
            canvas.drawPath(this.f6378c, paint4);
        }

        /* renamed from: e */
        private float m21924e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float m21928a = m21928a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(m21928a) / max;
            }
            return 0.0f;
        }

        /* renamed from: b */
        public void m21927b(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            m21926c(this.f6384i, f6376a, canvas, i, i2, colorFilter);
        }

        /* renamed from: f */
        public boolean m21923f() {
            if (this.f6391p == null) {
                this.f6391p = Boolean.valueOf(this.f6384i.mo21932a());
            }
            return this.f6391p.booleanValue();
        }

        /* renamed from: g */
        public boolean m21922g(int[] iArr) {
            return this.f6384i.mo21931b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f6389n;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.f6389n = i;
        }
    }

    /* renamed from: b.r.a.a.i$h */
    /* loaded from: classes.dex */
    public static class C1370h extends Drawable.ConstantState {

        /* renamed from: a */
        int f6393a;

        /* renamed from: b */
        C1369g f6394b;

        /* renamed from: c */
        ColorStateList f6395c;

        /* renamed from: d */
        PorterDuff.Mode f6396d;

        /* renamed from: e */
        boolean f6397e;

        /* renamed from: f */
        Bitmap f6398f;

        /* renamed from: g */
        ColorStateList f6399g;

        /* renamed from: h */
        PorterDuff.Mode f6400h;

        /* renamed from: i */
        int f6401i;

        /* renamed from: j */
        boolean f6402j;

        /* renamed from: k */
        boolean f6403k;

        /* renamed from: l */
        Paint f6404l;

        public C1370h() {
            this.f6395c = null;
            this.f6396d = C1362i.f6337b;
            this.f6394b = new C1369g();
        }

        public C1370h(C1370h c1370h) {
            this.f6395c = null;
            this.f6396d = C1362i.f6337b;
            if (c1370h != null) {
                this.f6393a = c1370h.f6393a;
                C1369g c1369g = new C1369g(c1370h.f6394b);
                this.f6394b = c1369g;
                if (c1370h.f6394b.f6381f != null) {
                    c1369g.f6381f = new Paint(c1370h.f6394b.f6381f);
                }
                if (c1370h.f6394b.f6380e != null) {
                    this.f6394b.f6380e = new Paint(c1370h.f6394b.f6380e);
                }
                this.f6395c = c1370h.f6395c;
                this.f6396d = c1370h.f6396d;
                this.f6397e = c1370h.f6397e;
            }
        }

        /* renamed from: a */
        public boolean m21921a(int i, int i2) {
            return i == this.f6398f.getWidth() && i2 == this.f6398f.getHeight();
        }

        /* renamed from: b */
        public boolean m21920b() {
            return !this.f6403k && this.f6399g == this.f6395c && this.f6400h == this.f6396d && this.f6402j == this.f6397e && this.f6401i == this.f6394b.getRootAlpha();
        }

        /* renamed from: c */
        public void m21919c(int i, int i2) {
            if (this.f6398f == null || !m21921a(i, i2)) {
                this.f6398f = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.f6403k = true;
            }
        }

        /* renamed from: d */
        public void m21918d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f6398f, (Rect) null, rect, m21917e(colorFilter));
        }

        /* renamed from: e */
        public Paint m21917e(ColorFilter colorFilter) {
            if (m21916f() || colorFilter != null) {
                if (this.f6404l == null) {
                    Paint paint = new Paint();
                    this.f6404l = paint;
                    paint.setFilterBitmap(true);
                }
                this.f6404l.setAlpha(this.f6394b.getRootAlpha());
                this.f6404l.setColorFilter(colorFilter);
                return this.f6404l;
            }
            return null;
        }

        /* renamed from: f */
        public boolean m21916f() {
            return this.f6394b.getRootAlpha() < 255;
        }

        /* renamed from: g */
        public boolean m21915g() {
            return this.f6394b.m21923f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6393a;
        }

        /* renamed from: h */
        public boolean m21914h(int[] iArr) {
            boolean m21922g = this.f6394b.m21922g(iArr);
            this.f6403k |= m21922g;
            return m21922g;
        }

        /* renamed from: i */
        public void m21913i() {
            this.f6399g = this.f6395c;
            this.f6400h = this.f6396d;
            this.f6401i = this.f6394b.getRootAlpha();
            this.f6402j = this.f6397e;
            this.f6403k = false;
        }

        /* renamed from: j */
        public void m21912j(int i, int i2) {
            this.f6398f.eraseColor(0);
            this.f6394b.m21927b(new Canvas(this.f6398f), i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C1362i(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C1362i(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.r.a.a.i$i */
    /* loaded from: classes.dex */
    public static class C1371i extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f6405a;

        public C1371i(Drawable.ConstantState constantState) {
            this.f6405a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f6405a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6405a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1362i c1362i = new C1362i();
            c1362i.f6336a = (VectorDrawable) this.f6405a.newDrawable();
            return c1362i;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C1362i c1362i = new C1362i();
            c1362i.f6336a = (VectorDrawable) this.f6405a.newDrawable(resources);
            return c1362i;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C1362i c1362i = new C1362i();
            c1362i.f6336a = (VectorDrawable) this.f6405a.newDrawable(resources, theme);
            return c1362i;
        }
    }

    C1362i() {
        this.f6342g = true;
        this.f6344i = new float[9];
        this.f6345j = new Matrix();
        this.f6346k = new Rect();
        this.f6338c = new C1370h();
    }

    C1362i(C1370h c1370h) {
        this.f6342g = true;
        this.f6344i = new float[9];
        this.f6345j = new Matrix();
        this.f6346k = new Rect();
        this.f6338c = c1370h;
        this.f6339d = m21942j(this.f6339d, c1370h.f6395c, c1370h.f6396d);
    }

    /* renamed from: a */
    static int m21951a(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    /* renamed from: b */
    public static C1362i m21950b(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C1362i c1362i = new C1362i();
            c1362i.f6336a = C0477f.m25628a(resources, i, theme);
            c1362i.f6343h = new C1371i(c1362i.f6336a.getConstantState());
            return c1362i;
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
            return m21949c(resources, xml, asAttributeSet, theme);
        } catch (IOException | XmlPullParserException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        }
    }

    /* renamed from: c */
    public static C1362i m21949c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C1362i c1362i = new C1362i();
        c1362i.inflate(resources, xmlPullParser, attributeSet, theme);
        return c1362i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private void m21947e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        C1364b c1364b;
        C1370h c1370h = this.f6338c;
        C1369g c1369g = c1370h.f6394b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c1369g.f6384i);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C1366d c1366d = (C1366d) arrayDeque.peek();
                if ("path".equals(name)) {
                    C1365c c1365c = new C1365c();
                    c1365c.m21937g(resources, attributeSet, theme, xmlPullParser);
                    c1366d.f6360b.add(c1365c);
                    if (c1365c.getPathName() != null) {
                        c1369g.f6392q.put(c1365c.getPathName(), c1365c);
                    }
                    z = false;
                    c1364b = c1365c;
                } else if ("clip-path".equals(name)) {
                    C1364b c1364b2 = new C1364b();
                    c1364b2.m21941e(resources, attributeSet, theme, xmlPullParser);
                    c1366d.f6360b.add(c1364b2);
                    String pathName = c1364b2.getPathName();
                    c1364b = c1364b2;
                    if (pathName != null) {
                        c1369g.f6392q.put(c1364b2.getPathName(), c1364b2);
                        c1364b = c1364b2;
                    }
                } else if ("group".equals(name)) {
                    C1366d c1366d2 = new C1366d();
                    c1366d2.m21935c(resources, attributeSet, theme, xmlPullParser);
                    c1366d.f6360b.add(c1366d2);
                    arrayDeque.push(c1366d2);
                    if (c1366d2.getGroupName() != null) {
                        c1369g.f6392q.put(c1366d2.getGroupName(), c1366d2);
                    }
                    i = c1370h.f6393a;
                    i2 = c1366d2.f6369k;
                    c1370h.f6393a = i2 | i;
                }
                i = c1370h.f6393a;
                i2 = c1364b.f6375d;
                c1370h.f6393a = i2 | i;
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
    private boolean m21946f() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && C0485a.m25584f(this) == 1;
    }

    /* renamed from: g */
    private static PorterDuff.Mode m21945g(int i, PorterDuff.Mode mode) {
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
    private void m21943i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        C1370h c1370h = this.f6338c;
        C1369g c1369g = c1370h.f6394b;
        c1370h.f6396d = m21945g(C0484g.m25611g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList m25615c = C0484g.m25615c(typedArray, xmlPullParser, theme, "tint", 1);
        if (m25615c != null) {
            c1370h.f6395c = m25615c;
        }
        c1370h.f6397e = C0484g.m25617a(typedArray, xmlPullParser, "autoMirrored", 5, c1370h.f6397e);
        c1369g.f6387l = C0484g.m25612f(typedArray, xmlPullParser, "viewportWidth", 7, c1369g.f6387l);
        float m25612f = C0484g.m25612f(typedArray, xmlPullParser, "viewportHeight", 8, c1369g.f6388m);
        c1369g.f6388m = m25612f;
        if (c1369g.f6387l <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (m25612f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        } else {
            c1369g.f6385j = typedArray.getDimension(3, c1369g.f6385j);
            float dimension = typedArray.getDimension(2, c1369g.f6386k);
            c1369g.f6386k = dimension;
            if (c1369g.f6385j <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            } else {
                c1369g.setAlpha(C0484g.m25612f(typedArray, xmlPullParser, "alpha", 4, c1369g.getAlpha()));
                String string = typedArray.getString(0);
                if (string == null) {
                    return;
                }
                c1369g.f6390o = string;
                c1369g.f6392q.put(string, c1369g);
            }
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25588b(drawable);
            return false;
        }
        return false;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* renamed from: d */
    public Object m21948d(String str) {
        return this.f6338c.f6394b.f6392q.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f6346k);
        if (this.f6346k.width() <= 0 || this.f6346k.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f6340e;
        if (colorFilter == null) {
            colorFilter = this.f6339d;
        }
        canvas.getMatrix(this.f6345j);
        this.f6345j.getValues(this.f6344i);
        float abs = Math.abs(this.f6344i[0]);
        float abs2 = Math.abs(this.f6344i[4]);
        float abs3 = Math.abs(this.f6344i[1]);
        float abs4 = Math.abs(this.f6344i[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int min = Math.min((int) IjkMediaMeta.FF_PROFILE_H264_INTRA, (int) (this.f6346k.width() * abs));
        int min2 = Math.min((int) IjkMediaMeta.FF_PROFILE_H264_INTRA, (int) (this.f6346k.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        Rect rect = this.f6346k;
        canvas.translate(rect.left, rect.top);
        if (m21946f()) {
            canvas.translate(this.f6346k.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f6346k.offsetTo(0, 0);
        this.f6338c.m21919c(min, min2);
        if (!this.f6342g) {
            this.f6338c.m21912j(min, min2);
        } else if (!this.f6338c.m21920b()) {
            this.f6338c.m21912j(min, min2);
            this.f6338c.m21913i();
        }
        this.f6338c.m21918d(canvas, colorFilter, this.f6346k);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f6336a;
        return drawable != null ? C0485a.m25586d(drawable) : this.f6338c.f6394b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f6338c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f6336a;
        return drawable != null ? C0485a.m25585e(drawable) : this.f6340e;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f6336a == null || Build.VERSION.SDK_INT < 24) {
            this.f6338c.f6393a = getChangingConfigurations();
            return this.f6338c;
        }
        return new C1371i(this.f6336a.getConstantState());
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f6338c.f6394b.f6386k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f6338c.f6394b.f6385j;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* renamed from: h */
    public void m21944h(boolean z) {
        this.f6342g = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25583g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C1370h c1370h = this.f6338c;
        c1370h.f6394b = new C1369g();
        TypedArray m25607k = C0484g.m25607k(resources, theme, attributeSet, C1350a.f6307a);
        m21943i(m25607k, xmlPullParser, theme);
        m25607k.recycle();
        c1370h.f6393a = getChangingConfigurations();
        c1370h.f6403k = true;
        m21947e(resources, xmlPullParser, attributeSet, theme);
        this.f6339d = m21942j(this.f6339d, c1370h.f6395c, c1370h.f6396d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f6336a;
        return drawable != null ? C0485a.m25582h(drawable) : this.f6338c.f6397e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C1370h c1370h;
        ColorStateList colorStateList;
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((c1370h = this.f6338c) != null && (c1370h.m21915g() || ((colorStateList = this.f6338c.f6395c) != null && colorStateList.isStateful())));
    }

    /* renamed from: j */
    PorterDuffColorFilter m21942j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f6341f && super.mutate() == this) {
            this.f6338c = new C1370h(this.f6338c);
            this.f6341f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        C1370h c1370h = this.f6338c;
        ColorStateList colorStateList = c1370h.f6395c;
        if (colorStateList != null && (mode = c1370h.f6396d) != null) {
            this.f6339d = m21942j(this.f6339d, colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!c1370h.m21915g() || !c1370h.m21914h(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f6338c.f6394b.getRootAlpha() == i) {
        } else {
            this.f6338c.f6394b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25580j(drawable, z);
        } else {
            this.f6338c.f6397e = z;
        }
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f6340e = colorFilter;
        invalidateSelf();
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // p006b.p059r.p060a.p061a.AbstractC1361h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTint(int i) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25576n(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25575o(drawable, colorStateList);
            return;
        }
        C1370h c1370h = this.f6338c;
        if (c1370h.f6395c == colorStateList) {
            return;
        }
        c1370h.f6395c = colorStateList;
        this.f6339d = m21942j(this.f6339d, colorStateList, c1370h.f6396d);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            C0485a.m25574p(drawable, mode);
            return;
        }
        C1370h c1370h = this.f6338c;
        if (c1370h.f6396d == mode) {
            return;
        }
        c1370h.f6396d = mode;
        this.f6339d = m21942j(this.f6339d, c1370h.f6395c, mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f6336a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f6336a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
