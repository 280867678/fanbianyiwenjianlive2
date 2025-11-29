package com.bifan.txtreaderlib.main;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p707w1.DefaultLeftSlider;
import tencent.p707w1.DefaultRightSlider;
import tencent.p707w1.Page;
import tencent.p707w1.Slider;
import tencent.p707w1.TxtChar;
import tencent.p707w1.TxtLine;
import tencent.p707w1.TxtMsg;
import tencent.p738x1.ICenterAreaClickListener;
import tencent.p738x1.ILoadListener;
import tencent.p738x1.IPageChangeListener;
import tencent.p738x1.IPageEdgeListener;
import tencent.p738x1.ISliderListener;
import tencent.p738x1.ITxtLine;
import tencent.p738x1.ITxtTask;
import tencent.p769y1.BitmapData;
import tencent.p769y1.PageData;
import tencent.p769y1.PageParam;
import tencent.p769y1.TxtReaderContext;
import tencent.p800z1.BitmapProduceTask;
import tencent.p800z1.DestroyableTask;

/* loaded from: classes.dex */
public abstract class TxtReaderBaseView extends View implements GestureDetector.OnGestureListener {

    /* renamed from: A */
    public static int f1296A = 40;

    /* renamed from: z */
    public static int f1297z = 40;

    /* renamed from: b */
    public TxtReaderContext f1299b;

    /* renamed from: c */
    public Scroller f1300c;

    /* renamed from: d */
    public GestureDetector f1301d;

    /* renamed from: o */
    public IPageEdgeListener f1312o;

    /* renamed from: p */
    public IPageChangeListener f1313p;

    /* renamed from: q */
    public ISliderListener f1314q;

    /* renamed from: r */
    public ICenterAreaClickListener f1315r;

    /* renamed from: s */
    public DestroyableTask f1316s;

    /* renamed from: t */
    public DestroyableTask f1317t;

    /* renamed from: a */
    public String f1298a = "TxtReaderBaseView";

    /* renamed from: e */
    public PointF f1302e = new PointF();

    /* renamed from: f */
    public PointF f1303f = new PointF();

    /* renamed from: g */
    public TxtChar f1304g = null;

    /* renamed from: h */
    public TxtChar f1305h = null;

    /* renamed from: i */
    public Slider f1306i = null;

    /* renamed from: j */
    public Slider f1307j = null;

    /* renamed from: k */
    public Bitmap f1308k = null;

    /* renamed from: l */
    public Bitmap f1309l = null;

    /* renamed from: m */
    public EnumC0259b f1310m = EnumC0259b.Normal;

    /* renamed from: n */
    public boolean f1311n = false;

    /* renamed from: u */
    public Path f1318u = new Path();

    /* renamed from: v */
    public final List<ITxtLine> f1319v = new ArrayList();

    /* renamed from: w */
    public final ITxtTask f1320w = new C0260c(null);

    /* renamed from: x */
    public final ITxtTask f1321x = new C0263d(null);

    /* renamed from: y */
    public final BitmapProduceTask f1322y = new BitmapProduceTask();

    /* renamed from: com.bifan.txtreaderlib.main.TxtReaderBaseView$a */
    /* loaded from: classes.dex */
    public class C0257a implements ILoadListener {

        /* renamed from: a */
        public ILoadListener f1323a;

        /* renamed from: com.bifan.txtreaderlib.main.TxtReaderBaseView$a$a */
        /* loaded from: classes.dex */
        public class RunnableC0258a implements Runnable {
            public RunnableC0258a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TxtReaderBaseView txtReaderBaseView = TxtReaderBaseView.this;
                txtReaderBaseView.m12080r(txtReaderBaseView.f1299b.f26243k.m796c());
                ILoadListener cVar = C0257a.this.f1323a;
                if (cVar != null) {
                    cVar.mo1640b();
                }
            }
        }

        public C0257a(ILoadListener cVar) {
            this.f1323a = cVar;
        }

        @Override // tencent.p738x1.ILoadListener
        /* renamed from: a */
        public void mo802a(TxtMsg lVar) {
            ILoadListener cVar = this.f1323a;
            if (cVar != null) {
                cVar.mo802a(lVar);
            }
        }

        @Override // tencent.p738x1.ILoadListener
        /* renamed from: b */
        public void mo1640b() {
            TxtReaderBaseView.this.m12091c();
            TxtReaderBaseView.this.postInvalidate();
            TxtReaderBaseView.this.post(new RunnableC0258a());
        }

        @Override // tencent.p738x1.ILoadListener
        /* renamed from: c */
        public void mo801c(String str) {
            ILoadListener cVar = this.f1323a;
            if (cVar != null) {
                cVar.mo801c(str);
            }
        }
    }

    /* renamed from: com.bifan.txtreaderlib.main.TxtReaderBaseView$b */
    /* loaded from: classes.dex */
    public enum EnumC0259b {
        Normal,
        PagePreIng,
        PageNextIng,
        PressSelectText,
        PressUnSelectText,
        SelectMoveForward,
        SelectMoveBack
    }

    /* renamed from: com.bifan.txtreaderlib.main.TxtReaderBaseView$c */
    /* loaded from: classes.dex */
    public class C0260c implements ITxtTask {

        /* renamed from: com.bifan.txtreaderlib.main.TxtReaderBaseView$c$a */
        /* loaded from: classes.dex */
        public class C0261a implements ILoadListener {

            /* renamed from: a */
            public final /* synthetic */ TxtReaderContext f1332a;

            /* renamed from: com.bifan.txtreaderlib.main.TxtReaderBaseView$c$a$a */
            /* loaded from: classes.dex */
            public class RunnableC0262a implements Runnable {
                public RunnableC0262a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    TxtReaderBaseView.this.invalidate();
                    C0261a aVar = C0261a.this;
                    TxtReaderBaseView txtReaderBaseView = TxtReaderBaseView.this;
                    txtReaderBaseView.f1310m = EnumC0259b.Normal;
                    txtReaderBaseView.m12080r(aVar.f1332a.f26243k.m796c());
                }
            }

            public C0261a(TxtReaderContext sVar) {
                this.f1332a = sVar;
            }

            @Override // tencent.p738x1.ILoadListener
            /* renamed from: a */
            public void mo802a(TxtMsg lVar) {
                TxtReaderBaseView.this.f1310m = EnumC0259b.Normal;
                String M = outline.m3653M(new StringBuilder(), TxtReaderBaseView.this.f1298a, "PageNextTask");
                C5708a.m2888j0(M, "PageNextTask onFail" + lVar);
            }

            @Override // tencent.p738x1.ILoadListener
            /* renamed from: b */
            public void mo1640b() {
                TxtReaderBaseView.this.m12077w();
                TxtReaderBaseView.this.m12091c();
                TxtReaderBaseView.this.post(new RunnableC0262a());
            }

            @Override // tencent.p738x1.ILoadListener
            /* renamed from: c */
            public void mo801c(String str) {
                TxtReaderBaseView.this.f1310m = EnumC0259b.Normal;
                String M = outline.m3653M(new StringBuilder(), TxtReaderBaseView.this.f1298a, "PageNextTask");
                C5708a.m2888j0(M, "PageNextTask onMessage" + str);
            }
        }

        public C0260c(tencent.p769y1.TxtReaderBaseView qVar) {
        }

        @Override // tencent.p738x1.ITxtTask
        /* renamed from: a */
        public void mo437a(ILoadListener cVar, TxtReaderContext sVar) {
            TxtReaderBaseView txtReaderBaseView = TxtReaderBaseView.this;
            txtReaderBaseView.f1310m = EnumC0259b.PageNextIng;
            Page b = txtReaderBaseView.f1299b.f26243k.m797b();
            Page c = TxtReaderBaseView.this.f1299b.f26243k.m796c();
            Page gVar = (c == null || !c.m1941b().booleanValue() || !c.f23182c) ? null : c;
            Page b2 = (b == null || !b.f23182c) ? null : TxtReaderBaseView.this.f1299b.m766b().mo762b(b.m1937f().f23189b, b.m1937f().f23191d + 1);
            if (!(gVar == null || c == null)) {
                BitmapData dVar = TxtReaderBaseView.this.f1299b.f26242j;
                dVar.f26179a[0] = dVar.m807c();
                TxtReaderBaseView.this.f1299b.f26243k.f26187b[0] = 0;
            }
            if (b != null && b.m1941b().booleanValue()) {
                BitmapData dVar2 = TxtReaderBaseView.this.f1299b.f26242j;
                dVar2.f26179a[1] = dVar2.m808b();
                TxtReaderBaseView.this.f1299b.f26243k.f26187b[1] = 0;
            }
            TxtReaderContext sVar2 = TxtReaderBaseView.this.f1299b;
            sVar2.f26242j.f26179a[2] = null;
            PageData hVar = sVar2.f26243k;
            hVar.f26187b[2] = 1;
            hVar.m795d(gVar);
            TxtReaderBaseView.this.f1299b.f26243k.m793f(b);
            TxtReaderBaseView.this.f1299b.f26243k.m794e(b2);
            TxtReaderBaseView.this.f1322y.mo437a(new C0261a(sVar), sVar);
        }
    }

    /* renamed from: com.bifan.txtreaderlib.main.TxtReaderBaseView$d */
    /* loaded from: classes.dex */
    public class C0263d implements ITxtTask {

        /* renamed from: com.bifan.txtreaderlib.main.TxtReaderBaseView$d$a */
        /* loaded from: classes.dex */
        public class C0264a implements ILoadListener {

            /* renamed from: a */
            public final /* synthetic */ TxtReaderContext f1333a;

            /* renamed from: com.bifan.txtreaderlib.main.TxtReaderBaseView$d$a$a */
            /* loaded from: classes.dex */
            public class RunnableC0265a implements Runnable {
                public RunnableC0265a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    TxtReaderBaseView.this.invalidate();
                    C0264a aVar = C0264a.this;
                    TxtReaderBaseView txtReaderBaseView = TxtReaderBaseView.this;
                    txtReaderBaseView.f1310m = EnumC0259b.Normal;
                    txtReaderBaseView.m12080r(aVar.f1333a.f26243k.m796c());
                }
            }

            public C0264a(TxtReaderContext sVar) {
                this.f1333a = sVar;
            }

            @Override // tencent.p738x1.ILoadListener
            /* renamed from: a */
            public void mo802a(TxtMsg lVar) {
                TxtReaderBaseView.this.f1310m = EnumC0259b.Normal;
                String M = outline.m3653M(new StringBuilder(), TxtReaderBaseView.this.f1298a, "PagePreTask");
                C5708a.m2888j0(M, "PageNextTask onFail" + lVar);
            }

            @Override // tencent.p738x1.ILoadListener
            /* renamed from: b */
            public void mo1640b() {
                TxtReaderBaseView.this.m12077w();
                TxtReaderBaseView.this.m12091c();
                TxtReaderBaseView.this.post(new RunnableC0265a());
            }

            @Override // tencent.p738x1.ILoadListener
            /* renamed from: c */
            public void mo801c(String str) {
                TxtReaderBaseView.this.f1310m = EnumC0259b.Normal;
                String M = outline.m3653M(new StringBuilder(), TxtReaderBaseView.this.f1298a, "PagePreTask");
                C5708a.m2888j0(M, "PageNextTask onMessage" + str);
            }
        }

        public C0263d(tencent.p769y1.TxtReaderBaseView qVar) {
        }

        @Override // tencent.p738x1.ITxtTask
        /* renamed from: a */
        public void mo437a(ILoadListener cVar, TxtReaderContext sVar) {
            Page gVar;
            Page gVar2;
            Page gVar3;
            int i;
            int i2;
            TxtReaderBaseView txtReaderBaseView = TxtReaderBaseView.this;
            txtReaderBaseView.f1310m = EnumC0259b.PagePreIng;
            Page a = txtReaderBaseView.f1299b.f26243k.m798a();
            Page c = TxtReaderBaseView.this.f1299b.f26243k.m796c();
            if (a == null || !a.m1941b().booleanValue()) {
                gVar = null;
            } else {
                gVar = a.f23182c ? a : TxtReaderBaseView.this.f1299b.m766b().mo762b(0, 0);
            }
            if (gVar == null || !gVar.f23182c) {
                gVar3 = null;
                gVar2 = null;
            } else {
                gVar3 = (gVar.m1938e().f23189b == 0 && gVar.m1938e().f23191d == 0) ? null : TxtReaderBaseView.this.f1299b.m766b().mo763a(gVar.m1938e().f23189b, gVar.m1938e().f23191d);
                gVar2 = TxtReaderBaseView.this.f1299b.m766b().mo762b(gVar.m1937f().f23189b, gVar.m1937f().f23191d + 1);
            }
            if (TxtReaderBaseView.m12093a(TxtReaderBaseView.this, gVar2, c)) {
                BitmapData dVar = TxtReaderBaseView.this.f1299b.f26242j;
                dVar.f26179a[2] = dVar.m807c();
                i = 0;
            } else {
                c = gVar2;
                i = 1;
            }
            TxtReaderBaseView txtReaderBaseView2 = TxtReaderBaseView.this;
            txtReaderBaseView2.f1299b.f26243k.f26187b[2] = i;
            if (TxtReaderBaseView.m12093a(txtReaderBaseView2, gVar, a)) {
                BitmapData dVar2 = TxtReaderBaseView.this.f1299b.f26242j;
                dVar2.f26179a[1] = dVar2.m809a();
                i2 = 0;
            } else {
                a = gVar;
                i2 = 1;
            }
            TxtReaderContext sVar2 = TxtReaderBaseView.this.f1299b;
            PageData hVar = sVar2.f26243k;
            int[] iArr = hVar.f26187b;
            iArr[1] = i2;
            sVar2.f26242j.f26179a[0] = null;
            iArr[0] = 1;
            hVar.m795d(gVar3);
            TxtReaderBaseView.this.f1299b.f26243k.m793f(a);
            TxtReaderBaseView.this.f1299b.f26243k.m794e(c);
            TxtReaderBaseView.this.f1322y.mo437a(new C0264a(sVar), sVar);
        }
    }

    /* renamed from: com.bifan.txtreaderlib.main.TxtReaderBaseView$e */
    /* loaded from: classes.dex */
    public class C0266e extends Scroller {
        public C0266e(Context context) {
            super(context);
        }

        @Override // android.widget.Scroller
        public void abortAnimation() {
            super.abortAnimation();
            TxtReaderBaseView.this.m12077w();
        }
    }

    public TxtReaderBaseView(Context context) {
        super(context);
        mo12068k();
    }

    /* renamed from: a */
    public static boolean m12093a(TxtReaderBaseView txtReaderBaseView, Page gVar, Page gVar2) {
        Objects.requireNonNull(txtReaderBaseView);
        if (gVar == null || gVar2 == null || !gVar.m1941b().booleanValue() || !gVar2.m1941b().booleanValue()) {
            return false;
        }
        return gVar.m1938e().equals(gVar2.m1938e()) && gVar.m1937f().equals(gVar2.m1937f());
    }

    /* renamed from: b */
    public static void m12092b(TxtReaderBaseView txtReaderBaseView) {
        f1296A = txtReaderBaseView.getWidth() / 5;
        PageParam kVar = txtReaderBaseView.f1299b.f26235c;
        kVar.f26202j = txtReaderBaseView.getWidth();
        kVar.f26203k = txtReaderBaseView.getHeight();
    }

    private void setLeftSlider(TxtChar iVar) {
        Slider hVar = this.f1306i;
        int i = iVar.f23192e;
        int i2 = f1297z;
        hVar.f23183a = i - (i2 * 2);
        hVar.f23184b = i;
        int i3 = iVar.f23194g;
        hVar.f23185c = i3;
        hVar.f23186d = (i2 * 2) + i3;
    }

    private void setRightSlider(TxtChar iVar) {
        Slider hVar = this.f1307j;
        int i = iVar.f23193f;
        hVar.f23183a = i;
        int i2 = f1297z;
        hVar.f23184b = (i2 * 2) + i;
        int i3 = iVar.f23194g;
        hVar.f23185c = i3;
        hVar.f23186d = (i2 * 2) + i3;
    }

    /* renamed from: A */
    public void m12095A() {
        if (getMoveDistance() < (-f1296A) || getMoveDistance() > f1296A) {
            if (m12081o().booleanValue()) {
                if (!m12084l().booleanValue()) {
                    mo12062y();
                    return;
                }
                m12077w();
                invalidate();
            } else if (!m12082n().booleanValue()) {
            } else {
                if (!m12083m().booleanValue()) {
                    mo12063x();
                    return;
                }
                m12077w();
                invalidate();
            }
        } else if (getMoveDistance() > 0.0f && m12084l().booleanValue()) {
        } else {
            if (getMoveDistance() < 0.0f && m12083m().booleanValue()) {
                return;
            }
            if ((getMoveDistance() <= 0.0f || getMoveDistance() >= 5.0f) && (getMoveDistance() > 0.0f || getMoveDistance() <= -5.0f)) {
                mo12061z();
                return;
            }
            m12077w();
            invalidate();
        }
    }

    /* renamed from: B */
    public void m12094B() {
        this.f1309l = this.f1299b.f26242j.m808b();
    }

    /* renamed from: c */
    public void m12091c() {
        if (m12081o().booleanValue()) {
            this.f1309l = this.f1299b.f26242j.m809a();
        } else if (m12082n().booleanValue()) {
            m12094B();
        } else {
            this.f1308k = this.f1299b.f26242j.m807c();
            m12094B();
        }
    }

    /* renamed from: d */
    public synchronized void m12090d() {
        Boolean bool = Boolean.FALSE;
        this.f1319v.clear();
        Page c = this.f1299b.f26243k.m796c();
        if (!(c == null || !c.m1941b().booleanValue() || this.f1304g == null || this.f1305h == null)) {
            Boolean bool2 = bool;
            for (ITxtLine jVar : c.f23181b) {
                TxtLine kVar = new TxtLine();
                Iterator<TxtChar> it = jVar.mo1634c().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TxtChar next = it.next();
                    if (!bool.booleanValue()) {
                        int i = next.f23189b;
                        TxtChar iVar = this.f1304g;
                        if (i == iVar.f23189b && next.f23191d == iVar.f23191d) {
                            bool = Boolean.TRUE;
                            kVar.m1929h(next);
                            int i2 = next.f23189b;
                            TxtChar iVar2 = this.f1305h;
                            if (i2 == iVar2.f23189b && next.f23191d == iVar2.f23191d) {
                                bool2 = bool;
                                break;
                            }
                        }
                    } else {
                        int i3 = next.f23189b;
                        TxtChar iVar3 = this.f1305h;
                        if (i3 == iVar3.f23189b && next.f23191d == iVar3.f23191d) {
                            bool2 = Boolean.TRUE;
                            List<TxtChar> list = kVar.f23202b;
                            if (list == null || !list.contains(next)) {
                                kVar.m1929h(next);
                            }
                        } else {
                            kVar.m1929h(next);
                        }
                    }
                }
                if (kVar.mo1633d().booleanValue()) {
                    this.f1319v.add(kVar);
                }
                if (bool.booleanValue() && bool2.booleanValue()) {
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    public final Region m12089e(Path path) {
        Region region = new Region();
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        region.setPath(path, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
        return region;
    }

    /* renamed from: f */
    public void m12088f() {
        if (this.f1299b.f26243k.m797b() == null) {
            this.f1310m = EnumC0259b.Normal;
        } else {
            this.f1320w.mo437a(null, this.f1299b);
        }
    }

    /* renamed from: g */
    public void m12087g() {
        if (this.f1299b.f26243k.m798a() == null) {
            C5708a.m2888j0(this.f1298a, "没有上一页数据了");
            this.f1310m = EnumC0259b.Normal;
            return;
        }
        this.f1321x.mo437a(null, this.f1299b);
    }

    public Bitmap getBottomPage() {
        Bitmap bitmap = this.f1309l;
        if (bitmap != null && bitmap.isRecycled()) {
            this.f1309l = null;
        }
        return this.f1309l;
    }

    public TxtChar getCurrentFirstChar() {
        Page c = this.f1299b.f26243k.m796c();
        if (c == null || !c.m1941b().booleanValue()) {
            return null;
        }
        return c.m1938e();
    }

    public ITxtLine getCurrentFirstLines() {
        Page c = this.f1299b.f26243k.m796c();
        if (c == null || !c.m1941b().booleanValue()) {
            return null;
        }
        c.m1935h(0);
        return c.m1942a();
    }

    public synchronized List<ITxtLine> getCurrentSelectTextLine() {
        return this.f1319v;
    }

    public String getCurrentSelectedText() {
        String str = "";
        for (ITxtLine jVar : this.f1319v) {
            StringBuilder T = outline.m3646T(str);
            T.append(jVar.mo1632e());
            str = T.toString();
        }
        return str;
    }

    public Path getLeftSliderPath() {
        return this.f1306i.mo1934a(this.f1304g, this.f1318u);
    }

    public synchronized float getMoveDistance() {
        float f = this.f1302e.x;
        float f2 = this.f1303f.x;
        int i = (int) (f - f2);
        float f3 = f - f2;
        if (i >= f3) {
            return f3;
        }
        return i + 1;
    }

    public Path getRightSliderPath() {
        return this.f1307j.mo1934a(this.f1305h, this.f1318u);
    }

    public Bitmap getTopPage() {
        Bitmap bitmap = this.f1308k;
        if (bitmap != null && bitmap.isRecycled()) {
            this.f1308k = null;
        }
        return this.f1308k;
    }

    /* renamed from: h */
    public abstract void mo12069h(Canvas canvas);

    /* renamed from: i */
    public final TxtChar m12086i(float f, float f2) {
        Page c = this.f1299b.f26243k.m796c();
        int i = this.f1299b.f26235c.f26198f / 2;
        if (c == null || !c.m1941b().booleanValue()) {
            C5708a.m2888j0(this.f1298a, "page not null and page hasData()");
            return null;
        }
        for (ITxtLine jVar : c.f23181b) {
            List<TxtChar> c2 = jVar.mo1634c();
            if (c2 != null && c2.size() > 0) {
                for (TxtChar iVar : c2) {
                    if (f2 > iVar.f23195h - i && f2 < iVar.f23194g + i) {
                        if (f > iVar.f23192e && f < iVar.f23193f) {
                            return iVar;
                        }
                        TxtChar iVar2 = c2.get(0);
                        TxtChar iVar3 = c2.get(c2.size() - 1);
                        if (f < iVar2.f23192e) {
                            return iVar2;
                        }
                        if (f > iVar3.f23193f) {
                            return iVar3;
                        }
                    }
                }
                continue;
            }
        }
        return null;
    }

    /* renamed from: j */
    public float m12085j(int i, int i2) {
        int b = this.f1299b.f26234b.m785b();
        if (b > 0 && b > i) {
            int intValue = this.f1299b.f26234b.f26210c.get(i).intValue() + i2;
            int i3 = this.f1299b.f26234b.f26208a;
            if (i3 > 0) {
                if (intValue > i3) {
                    return 1.0f;
                }
                return intValue / i3;
            }
        }
        return 0.0f;
    }

    /* renamed from: k */
    public void mo12068k() {
        if (this.f1306i == null) {
            this.f1306i = new DefaultLeftSlider();
        }
        if (this.f1307j == null) {
            this.f1307j = new DefaultRightSlider();
        }
        int i = (int) ((getContext().getResources().getDisplayMetrics().density * 13.0f) + 0.5f);
        f1297z = i;
        this.f1306i.f23187e = i;
        this.f1307j.f23187e = i;
        setLayerType(2, null);
        this.f1299b = new TxtReaderContext(getContext());
        this.f1300c = new C0266e(getContext());
        this.f1301d = new GestureDetector(getContext(), this);
        f1296A = (int) ((getContext().getResources().getDisplayMetrics().density * 30.0f) + 0.5f);
        this.f1299b.f26235c = new PageParam();
        setClickable(true);
    }

    /* renamed from: l */
    public synchronized Boolean m12084l() {
        boolean z;
        if (!(this.f1299b.f26243k.m798a() == null || getTopPage() == null)) {
            z = false;
        }
        z = true;
        return Boolean.valueOf(z);
    }

    /* renamed from: m */
    public synchronized Boolean m12083m() {
        boolean z;
        if (!(this.f1299b.f26243k.m797b() == null || getBottomPage() == null)) {
            z = false;
        }
        z = true;
        return Boolean.valueOf(z);
    }

    /* renamed from: n */
    public Boolean m12082n() {
        return Boolean.valueOf(getMoveDistance() < -10.0f);
    }

    /* renamed from: o */
    public Boolean m12081o() {
        return Boolean.valueOf(getMoveDistance() > 10.0f);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TxtReaderContext sVar = this.f1299b;
        if (sVar != null) {
            sVar.m767a();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        EnumC0259b bVar = EnumC0259b.SelectMoveBack;
        EnumC0259b bVar2 = EnumC0259b.SelectMoveForward;
        this.f1303f.x = motionEvent.getX();
        this.f1303f.y = motionEvent.getY();
        this.f1302e.x = motionEvent.getX();
        this.f1302e.y = motionEvent.getY();
        this.f1311n = true;
        EnumC0259b bVar3 = this.f1310m;
        EnumC0259b bVar4 = EnumC0259b.PressSelectText;
        if (bVar3 == bVar4 || bVar3 == bVar2 || bVar3 == bVar) {
            this.f1310m = bVar4;
            Path leftSliderPath = getLeftSliderPath();
            Path rightSliderPath = getRightSliderPath();
            if (!(leftSliderPath == null || rightSliderPath == null)) {
                Region e = m12089e(getLeftSliderPath());
                PointF pointF = this.f1303f;
                Boolean valueOf = Boolean.valueOf(e.contains((int) pointF.x, (int) pointF.y));
                Region e2 = m12089e(getRightSliderPath());
                PointF pointF2 = this.f1303f;
                Boolean valueOf2 = Boolean.valueOf(e2.contains((int) pointF2.x, (int) pointF2.y));
                if (valueOf.booleanValue() || valueOf2.booleanValue()) {
                    if (valueOf.booleanValue()) {
                        this.f1310m = bVar2;
                        setLeftSlider(this.f1304g);
                    } else {
                        this.f1310m = bVar;
                        setRightSlider(this.f1305h);
                    }
                }
            }
            return true;
        }
        if (!(bVar3 == EnumC0259b.PagePreIng || bVar3 == EnumC0259b.PageNextIng)) {
            this.f1310m = EnumC0259b.Normal;
            invalidate();
        }
        return true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        TxtReaderContext sVar = this.f1299b;
        if (sVar != null) {
            canvas.drawColor(sVar.m764d().f26221d);
        }
        if (this.f1299b.f26241i.booleanValue()) {
            mo12069h(canvas);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.f1310m != EnumC0259b.Normal) {
            return false;
        }
        if (m12081o().booleanValue() && !m12084l().booleanValue() && f > 1000.0f) {
            mo12062y();
            return true;
        } else if (!m12082n().booleanValue() || m12083m().booleanValue() || f >= -1000.0f) {
            return false;
        } else {
            mo12063x();
            return true;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        String str = this.f1298a;
        StringBuilder T = outline.m3646T("onShowPress ,CurrentMode:");
        T.append(this.f1310m);
        C5708a.m2888j0(str, T.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1 A[RETURN] */
    @Override // android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSingleTapUp(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bifan.txtreaderlib.main.TxtReaderBaseView.onSingleTapUp(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        EnumC0259b bVar;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = false;
        if (this.f1300c.computeScrollOffset() || (bVar = this.f1310m) == EnumC0259b.PageNextIng || bVar == EnumC0259b.PagePreIng) {
            if (this.f1311n) {
                this.f1311n = false;
            }
            return true;
        } else if (Boolean.valueOf(this.f1301d.onTouchEvent(motionEvent)).booleanValue() || !this.f1311n) {
            return true;
        } else {
            int action = motionEvent.getAction();
            if (action == 1) {
                mo12067p(motionEvent);
            } else if (action == 2) {
                EnumC0259b bVar2 = this.f1310m;
                if (bVar2 == EnumC0259b.Normal) {
                    mo12066q(motionEvent);
                } else if (bVar2 == EnumC0259b.SelectMoveBack) {
                    float x = motionEvent.getX() - this.f1303f.x;
                    float y = motionEvent.getY() - this.f1303f.y;
                    float b = this.f1307j.mo1933b(x);
                    float c = this.f1307j.mo1932c(y);
                    if (this.f1304g != null) {
                        Path path = new Path();
                        TxtChar iVar = this.f1304g;
                        path.moveTo(iVar.f23193f, iVar.f23195h);
                        path.lineTo(getWidth(), this.f1304g.f23195h);
                        path.lineTo(getWidth(), getHeight());
                        path.lineTo(0.0f, getHeight());
                        path.lineTo(0.0f, this.f1304g.f23194g);
                        TxtChar iVar2 = this.f1304g;
                        path.lineTo(iVar2.f23193f, iVar2.f23194g);
                        TxtChar iVar3 = this.f1304g;
                        path.lineTo(iVar3.f23193f, iVar3.f23195h);
                        z = m12089e(path).contains((int) b, (int) c);
                    }
                    if (z) {
                        TxtChar i5 = m12086i(b, c);
                        TxtChar iVar4 = this.f1304g;
                        if (!(iVar4 == null || i5 == null || ((i3 = i5.f23195h) <= (i4 = iVar4.f23195h) && (i3 != i4 || i5.f23192e < iVar4.f23192e)))) {
                            this.f1305h = i5;
                            m12090d();
                            mo12065t(motionEvent);
                            invalidate();
                        }
                    }
                } else if (bVar2 == EnumC0259b.SelectMoveForward) {
                    float x2 = motionEvent.getX() - this.f1303f.x;
                    float y2 = motionEvent.getY() - this.f1303f.y;
                    float b2 = this.f1306i.mo1933b(x2);
                    float c2 = this.f1306i.mo1932c(y2);
                    if (this.f1305h != null) {
                        Path path2 = new Path();
                        TxtChar iVar5 = this.f1305h;
                        path2.moveTo(iVar5.f23192e, iVar5.f23195h);
                        path2.lineTo(getWidth(), this.f1305h.f23195h);
                        path2.lineTo(getWidth(), 0.0f);
                        path2.lineTo(0.0f, 0.0f);
                        path2.lineTo(0.0f, this.f1305h.f23194g);
                        TxtChar iVar6 = this.f1305h;
                        path2.lineTo(iVar6.f23192e, iVar6.f23194g);
                        TxtChar iVar7 = this.f1305h;
                        path2.lineTo(iVar7.f23192e, iVar7.f23195h);
                        z = m12089e(path2).contains((int) b2, (int) c2);
                    }
                    if (z) {
                        TxtChar i6 = m12086i(b2, c2);
                        TxtChar iVar8 = this.f1305h;
                        if (!(iVar8 == null || i6 == null || ((i = i6.f23194g) >= (i2 = iVar8.f23194g) && (i != i2 || i6.f23193f > iVar8.f23193f)))) {
                            this.f1304g = i6;
                            m12090d();
                            mo12064u(motionEvent);
                            invalidate();
                        }
                    }
                }
            }
            return true;
        }
    }

    /* renamed from: p */
    public void mo12067p(MotionEvent motionEvent) {
        if (this.f1310m == EnumC0259b.Normal) {
            m12095A();
        }
    }

    /* renamed from: q */
    public abstract void mo12066q(MotionEvent motionEvent);

    /* renamed from: r */
    public void m12080r(Page gVar) {
        if (gVar == null || !gVar.m1941b().booleanValue()) {
            C5708a.m2888j0(this.f1298a, "onPageProgress ,page data may be empty");
            return;
        }
        TxtChar f = gVar.m1937f();
        m12079s(m12085j(f.f23189b, f.f23191d));
    }

    /* renamed from: s */
    public void m12079s(float f) {
        IPageChangeListener dVar = this.f1313p;
        if (dVar != null) {
            dVar.mo1639a(f);
        }
        if (this.f1312o != null) {
            if (m12084l().booleanValue()) {
                this.f1312o.m1637b();
            }
            if (m12083m().booleanValue()) {
                this.f1312o.m1638a();
            }
        }
    }

    public void setOnCenterAreaClickListener(ICenterAreaClickListener aVar) {
        this.f1315r = aVar;
    }

    public void setOnPageEdgeListener(IPageEdgeListener fVar) {
        this.f1312o = fVar;
    }

    public void setOnSliderListener(ISliderListener hVar) {
        this.f1314q = hVar;
    }

    public void setPageChangeListener(IPageChangeListener dVar) {
        this.f1313p = dVar;
    }

    /* renamed from: t */
    public abstract void mo12065t(MotionEvent motionEvent);

    /* renamed from: u */
    public abstract void mo12064u(MotionEvent motionEvent);

    /* renamed from: v */
    public void m12078v(int i, int i2, int i3) {
        int[] iArr = this.f1299b.f26243k.f26187b;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = i3;
    }

    /* renamed from: w */
    public void m12077w() {
        this.f1302e.x = 0.0f;
        this.f1303f.x = 0.0f;
        this.f1311n = false;
    }

    /* renamed from: x */
    public abstract void mo12063x();

    /* renamed from: y */
    public abstract void mo12062y();

    /* renamed from: z */
    public abstract void mo12061z();

    public void setLeftSlider(Slider hVar) {
        this.f1306i = hVar;
        hVar.f23187e = f1297z;
    }

    public void setRightSlider(Slider hVar) {
        this.f1307j = hVar;
        hVar.f23187e = f1297z;
    }

    public TxtReaderBaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo12068k();
    }
}
