package com.asha.vrlib;

import android.content.Context;
import android.graphics.RectF;
import android.hardware.SensorEventListener;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.Toast;
import com.asha.vrlib.AbstractC3307c;
import com.asha.vrlib.common.C3323b;
import com.asha.vrlib.common.C3324c;
import com.asha.vrlib.common.C3325d;
import com.asha.vrlib.common.C3327f;
import com.asha.vrlib.p098a.C3283a;
import com.asha.vrlib.p098a.C3284b;
import com.asha.vrlib.p099b.C3287a;
import com.asha.vrlib.p099b.C3289b;
import com.asha.vrlib.p099b.C3291d;
import com.asha.vrlib.p099b.C3292e;
import com.asha.vrlib.p099b.C3297h;
import com.asha.vrlib.p099b.C3298i;
import com.asha.vrlib.p099b.C3304m;
import com.asha.vrlib.p102d.p103a.C3332b;
import com.asha.vrlib.p102d.p104b.C3346e;
import com.asha.vrlib.p102d.p105c.AbstractC3358d;
import com.asha.vrlib.p102d.p105c.C3366h;
import com.asha.vrlib.p106e.AbstractC3386c;
import com.asha.vrlib.p106e.C3377a;
import com.asha.vrlib.p106e.C3381b;
import com.asha.vrlib.p106e.C3387d;
import com.asha.vrlib.plugins.AbstractC3430b;
import com.asha.vrlib.plugins.C3448i;
import com.asha.vrlib.plugins.hotspot.AbstractC3440a;
import com.asha.vrlib.plugins.hotspot.MDAbsView;
import com.google.android.apps.muzei.render.GLTextureView;

/* renamed from: com.asha.vrlib.l */
/* loaded from: classes2.dex */
public class C3408l {

    /* renamed from: a */
    public static final int f10162a = 2;

    /* renamed from: b */
    public static final int f10163b = 1;

    /* renamed from: c */
    public static final int f10164c = 2;

    /* renamed from: d */
    public static final int f10165d = 3;

    /* renamed from: e */
    public static final int f10166e = 4;

    /* renamed from: f */
    public static final int f10167f = 5;

    /* renamed from: g */
    public static final int f10168g = 101;

    /* renamed from: h */
    public static final int f10169h = 102;

    /* renamed from: i */
    public static final int f10170i = 201;

    /* renamed from: j */
    public static final int f10171j = 202;

    /* renamed from: k */
    public static final int f10172k = 203;

    /* renamed from: l */
    public static final int f10173l = 204;

    /* renamed from: m */
    public static final int f10174m = 205;
    @Deprecated

    /* renamed from: n */
    public static final int f10175n = 206;

    /* renamed from: o */
    public static final int f10176o = 207;

    /* renamed from: p */
    public static final int f10177p = 208;

    /* renamed from: q */
    public static final int f10178q = 209;

    /* renamed from: r */
    public static final int f10179r = 210;

    /* renamed from: s */
    public static final int f10180s = 211;

    /* renamed from: t */
    public static final int f10181t = 212;

    /* renamed from: u */
    public static final int f10182u = 213;

    /* renamed from: v */
    public static final int f10183v = 214;

    /* renamed from: w */
    private static final String f10184w = "MDVRLibrary";

    /* renamed from: A */
    private C3366h f10185A;

    /* renamed from: B */
    private C3448i f10186B;

    /* renamed from: C */
    private C3395j f10187C;

    /* renamed from: D */
    private AbstractC3391i f10188D;

    /* renamed from: E */
    private C3404k f10189E;

    /* renamed from: F */
    private AbstractC3386c f10190F;

    /* renamed from: G */
    private C3324c f10191G;

    /* renamed from: H */
    private C3388f f10192H;

    /* renamed from: I */
    private C3390h f10193I;

    /* renamed from: x */
    private RectF f10194x;

    /* renamed from: y */
    private C3346e f10195y;

    /* renamed from: z */
    private C3332b f10196z;

    /* renamed from: com.asha.vrlib.l$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3414b {

        /* renamed from: a */
        public static final int f10225a = 0;

        /* renamed from: b */
        public static final int f10226b = 1;

        /* renamed from: c */
        public static final int f10227c = 2;

        /* renamed from: d */
        public static final int f10228d = 3;

        /* renamed from: e */
        public static final int f10229e = 0;
    }

    /* renamed from: com.asha.vrlib.l$c */
    /* loaded from: classes2.dex */
    public static class C3415c implements AbstractC3419g {
        @Override // com.asha.vrlib.C3408l.AbstractC3419g
        /* renamed from: a */
        public float mo60483a(float f) {
            return f;
        }

        @Override // com.asha.vrlib.C3408l.AbstractC3419g
        /* renamed from: b */
        public float mo60482b(float f) {
            return f;
        }

        @Override // com.asha.vrlib.C3408l.AbstractC3419g
        /* renamed from: c */
        public float mo60481c(float f) {
            return f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.asha.vrlib.l$d */
    /* loaded from: classes2.dex */
    public interface AbstractC3416d {
        /* renamed from: a */
        void mo60487a(float f);

        /* renamed from: a */
        void mo60486a(float f, float f2);
    }

    /* renamed from: com.asha.vrlib.l$e */
    /* loaded from: classes2.dex */
    public interface AbstractC3417e {
        /* renamed from: a */
        void mo60428a(C3377a.AbstractC3380b bVar);
    }

    /* renamed from: com.asha.vrlib.l$f */
    /* loaded from: classes2.dex */
    public interface AbstractC3418f {
        /* renamed from: a */
        void m60485a();

        /* renamed from: a */
        void m60484a(C3381b.AbstractC3385b bVar, int i);
    }

    /* renamed from: com.asha.vrlib.l$g */
    /* loaded from: classes2.dex */
    public interface AbstractC3419g {
        /* renamed from: a */
        float mo60483a(float f);

        /* renamed from: b */
        float mo60482b(float f);

        /* renamed from: c */
        float mo60481c(float f);
    }

    @Deprecated
    /* renamed from: com.asha.vrlib.l$h */
    /* loaded from: classes2.dex */
    public interface AbstractC3420h {
        /* renamed from: a */
        void m60480a(AbstractC3440a aVar, long j);
    }

    /* renamed from: com.asha.vrlib.l$i */
    /* loaded from: classes2.dex */
    public interface AbstractC3421i {
        /* renamed from: a */
        void mo60479a(C3292e eVar);
    }

    /* renamed from: com.asha.vrlib.l$j */
    /* loaded from: classes2.dex */
    public interface AbstractC3422j {
        /* renamed from: a */
        void mo60478a(MotionEvent motionEvent);
    }

    /* renamed from: com.asha.vrlib.l$k */
    /* loaded from: classes2.dex */
    public interface AbstractC3423k {
        /* renamed from: a */
        void m60477a(Uri uri, C3377a.AbstractC3380b bVar);
    }

    /* renamed from: com.asha.vrlib.l$l */
    /* loaded from: classes2.dex */
    public interface AbstractC3424l {
        /* renamed from: a */
        void mo36970a(int i);
    }

    /* renamed from: com.asha.vrlib.l$m */
    /* loaded from: classes2.dex */
    public interface AbstractC3425m {
        /* renamed from: a */
        void mo36969a(Surface surface);
    }

    @Deprecated
    /* renamed from: com.asha.vrlib.l$n */
    /* loaded from: classes2.dex */
    public interface AbstractC3426n {
        /* renamed from: a */
        void m60476a(AbstractC3440a aVar, C3304m mVar);
    }

    /* renamed from: com.asha.vrlib.l$o */
    /* loaded from: classes2.dex */
    public interface AbstractC3427o {
        /* renamed from: a */
        void mo60475a(C3292e eVar);
    }

    private C3408l(C3413a aVar) {
        this.f10194x = new RectF(0.0f, 0.0f, 1024.0f, 1024.0f);
        C3325d.m60872a();
        this.f10191G = new C3324c();
        m60569b(aVar);
        m60561c(aVar);
        m60586a(aVar.f10205d, aVar.f10218q);
        this.f10190F = aVar.f10207f;
        this.f10189E = new C3404k(aVar.f10205d);
        m60582a(aVar);
        m60556d(aVar);
        m60539p();
    }

    /* renamed from: a */
    private void m60582a(C3413a aVar) {
        this.f10189E = new C3404k(aVar.f10205d);
        this.f10189E.m60615a(aVar.f10209h);
        final RunnableC3428p pVar = new RunnableC3428p();
        this.f10189E.m60616a(new AbstractC3416d() { // from class: com.asha.vrlib.l.1
            @Override // com.asha.vrlib.C3408l.AbstractC3416d
            /* renamed from: a */
            public void mo60486a(float f, float f2) {
                C3408l.this.f10195y.mo60801a((int) f, (int) f2);
            }

            @Override // com.asha.vrlib.C3408l.AbstractC3416d
            /* renamed from: a */
            public void mo60487a(float f) {
                pVar.m60474a(f);
                C3408l.this.f10191G.m60874a(pVar);
            }
        });
        this.f10189E.m60614a(aVar.f10210i);
        this.f10189E.m60620a(aVar.f10220s);
        this.f10189E.m60609b(aVar.f10222u);
        this.f10189E.m60621a(aVar.f10223v);
        this.f10189E.m60612b(aVar.f10224w);
        this.f10188D.mo60666a().setOnTouchListener(new View.OnTouchListener() { // from class: com.asha.vrlib.l.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return C3408l.this.f10189E.m60622a(motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.l$p */
    /* loaded from: classes2.dex */
    public class RunnableC3428p implements Runnable {

        /* renamed from: b */
        private float f10231b;

        private RunnableC3428p() {
        }

        /* renamed from: a */
        public void m60474a(float f) {
            this.f10231b = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (C3285b bVar : C3408l.this.f10185A.m60776f()) {
                bVar.m61098c(this.f10231b);
            }
        }
    }

    /* renamed from: b */
    private void m60569b(C3413a aVar) {
        this.f10192H = new C3388f();
        this.f10193I = new C3390h();
        this.f10193I.m60669a(aVar.f10221t);
        C3366h.C3368a aVar2 = new C3366h.C3368a();
        aVar2.f10026a = this.f10194x;
        aVar2.f10027b = aVar.f10215n;
        aVar2.f10029d = aVar.f10219r;
        aVar2.f10028c = new C3297h().m60986a(this.f10192H).m60985a(this.f10193I).m60989a(aVar.f10206e).m60987a(aVar.f10207f);
        this.f10185A = new C3366h(aVar.f10204c, this.f10191G, aVar2);
        this.f10185A.m60832a(aVar.f10205d, aVar.f10208g);
        this.f10196z = new C3332b(aVar.f10202a, this.f10191G);
        this.f10196z.m60839a(aVar.f10212k);
        this.f10196z.m60838a(aVar.f10212k.m61065e());
        this.f10196z.m60832a(aVar.f10205d, aVar.f10208g);
        C3346e.C3348a aVar3 = new C3346e.C3348a();
        aVar3.f9973c = this.f10185A;
        aVar3.f9971a = aVar.f10216o;
        aVar3.f9972b = aVar.f10217p;
        this.f10195y = new C3346e(aVar.f10203b, this.f10191G, aVar3);
        this.f10195y.m60832a(aVar.f10205d, aVar.f10208g);
    }

    /* renamed from: c */
    private void m60561c(C3413a aVar) {
        this.f10186B = new C3448i();
    }

    /* renamed from: d */
    private void m60556d(C3413a aVar) {
        this.f10187C = C3395j.m60646d().m60636a(this.f10186B).m60639a(this.f10196z).m60638a(this.f10185A).m60640a();
        m60565b(aVar.f10211j);
        this.f10187C.m60654a(aVar.f10213l);
        this.f10187C.m60653a(aVar.f10214m);
        this.f10189E.m60615a(this.f10187C.m60651b());
    }

    /* renamed from: a */
    private void m60586a(Context context, AbstractC3391i iVar) {
        if (C3323b.m60879a(context)) {
            iVar.mo60665a(context);
            iVar.mo60664a(C3374e.m60766a(context).m60763a(this.f10191G).m60757a(this.f10186B).m60761a(this.f10185A).m60762a(this.f10196z).m60765a());
            this.f10188D = iVar;
            return;
        }
        this.f10188D.mo60666a().setVisibility(8);
        Toast.makeText(context, "OpenGLES2 not supported.", 0).show();
    }

    /* renamed from: p */
    private void m60539p() {
        m60575a(this.f10185A.m60774h());
        m60575a(this.f10187C.m60648c());
    }

    /* renamed from: a */
    public C3388f m60591a() {
        return this.f10192H;
    }

    /* renamed from: b */
    public C3289b m60572b() {
        return this.f10185A.m60775g();
    }

    /* renamed from: a */
    public void m60588a(Context context) {
        this.f10195y.m60833a(context);
    }

    /* renamed from: a */
    public void m60587a(Context context, int i) {
        this.f10195y.mo60782a(context, i);
    }

    /* renamed from: b */
    public void m60571b(Context context) {
        this.f10196z.m60833a(context);
    }

    /* renamed from: b */
    public void m60570b(Context context, int i) {
        this.f10196z.mo60782a(context, i);
    }

    /* renamed from: c */
    public void m60562c(Context context, int i) {
        this.f10185A.mo60782a(context, i);
    }

    /* renamed from: c */
    public void m60564c() {
        this.f10191G.m60874a(new Runnable() { // from class: com.asha.vrlib.l.3
            @Override // java.lang.Runnable
            public void run() {
                for (C3285b bVar : C3408l.this.f10185A.m60776f()) {
                    bVar.m61090l();
                }
            }
        });
    }

    /* renamed from: d */
    public void m60558d() {
        this.f10189E.m60626a();
    }

    /* renamed from: e */
    public void m60553e() {
        this.f10187C.m60644e();
    }

    /* renamed from: a */
    public void m60573a(boolean z) {
        this.f10196z.m60838a(z);
    }

    /* renamed from: f */
    public boolean m60550f() {
        return this.f10196z.m60836f();
    }

    /* renamed from: g */
    public boolean m60548g() {
        return this.f10187C.m60661a();
    }

    /* renamed from: b */
    public void m60565b(boolean z) {
        this.f10187C.m60652a(z);
    }

    @Deprecated
    /* renamed from: a */
    public void m60580a(AbstractC3420h hVar) {
        this.f10187C.m60654a(new C3283a(hVar));
    }

    @Deprecated
    /* renamed from: a */
    public void m60578a(AbstractC3426n nVar) {
        this.f10187C.m60653a(new C3284b(nVar));
    }

    /* renamed from: a */
    public void m60579a(AbstractC3421i iVar) {
        this.f10187C.m60654a(iVar);
    }

    /* renamed from: a */
    public void m60577a(AbstractC3427o oVar) {
        this.f10187C.m60653a(oVar);
    }

    /* renamed from: a */
    public void m60590a(float f) {
        this.f10189E.m60625a(f);
    }

    /* renamed from: h */
    public boolean m60547h() {
        return this.f10189E.m60613b();
    }

    /* renamed from: c */
    public void m60559c(boolean z) {
        this.f10189E.m60614a(z);
    }

    /* renamed from: a */
    public void m60583a(C3298i iVar) {
        this.f10189E.m60620a(iVar);
    }

    /* renamed from: i */
    public boolean m60546i() {
        return this.f10189E.m60608c();
    }

    /* renamed from: d */
    public void m60554d(boolean z) {
        this.f10189E.m60609b(z);
    }

    /* renamed from: a */
    public void m60584a(C3291d dVar) {
        this.f10189E.m60621a(dVar);
    }

    /* renamed from: a */
    public void m60581a(AbstractC3419g gVar) {
        this.f10193I.m60669a(gVar);
    }

    /* renamed from: a */
    public void m60575a(AbstractC3430b bVar) {
        this.f10186B.m60426a(bVar);
    }

    /* renamed from: b */
    public void m60567b(AbstractC3430b bVar) {
        this.f10186B.m60423b(bVar);
    }

    /* renamed from: j */
    public void m60545j() {
        this.f10186B.m60424b();
    }

    /* renamed from: a */
    public AbstractC3440a m60574a(String str) {
        return this.f10186B.m60425a(str);
    }

    /* renamed from: b */
    public MDAbsView m60566b(String str) {
        return this.f10186B.m60422b(str);
    }

    /* renamed from: a */
    public void m60589a(float f, float f2) {
        this.f10194x.set(0.0f, 0.0f, f, f2);
    }

    /* renamed from: c */
    public void m60563c(Context context) {
        this.f10195y.mo60800f(context);
    }

    /* renamed from: d */
    public void m60557d(Context context) {
        this.f10195y.mo60811d(context);
        AbstractC3391i iVar = this.f10188D;
        if (iVar != null) {
            iVar.mo60663b();
        }
    }

    /* renamed from: e */
    public void m60552e(Context context) {
        this.f10195y.mo60810e(context);
        AbstractC3391i iVar = this.f10188D;
        if (iVar != null) {
            iVar.mo60662c();
        }
    }

    /* renamed from: k */
    public void m60544k() {
        this.f10191G.m60874a(new Runnable() { // from class: com.asha.vrlib.l.4
            @Override // java.lang.Runnable
            public void run() {
                C3408l.this.m60538q();
            }
        });
        this.f10191G.m60873b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m60538q() {
        for (AbstractC3430b bVar : this.f10186B.m60427a()) {
            bVar.mo60447a();
        }
        AbstractC3430b e = this.f10185A.m60777e();
        if (e != null) {
            e.mo60447a();
        }
        AbstractC3386c cVar = this.f10190F;
        if (cVar != null) {
            cVar.mo60728d();
            this.f10190F.mo60727e();
            this.f10190F = null;
        }
    }

    /* renamed from: a */
    public boolean m60585a(MotionEvent motionEvent) {
        Log.e(f10184w, "please remove the handleTouchEvent in context!");
        return false;
    }

    /* renamed from: l */
    public int m60543l() {
        return this.f10195y.m60829c();
    }

    /* renamed from: m */
    public int m60542m() {
        return this.f10196z.m60829c();
    }

    /* renamed from: n */
    public int m60541n() {
        return this.f10185A.m60829c();
    }

    /* renamed from: o */
    public void m60540o() {
        AbstractC3386c cVar = this.f10190F;
        if (cVar != null) {
            cVar.mo60731b();
        }
    }

    /* renamed from: f */
    public static C3413a m60549f(Context context) {
        return new C3413a(context);
    }

    /* renamed from: com.asha.vrlib.l$a */
    /* loaded from: classes2.dex */
    public static class C3413a {

        /* renamed from: a */
        private int f10202a;

        /* renamed from: b */
        private int f10203b;

        /* renamed from: c */
        private int f10204c;

        /* renamed from: d */
        private Context f10205d;

        /* renamed from: e */
        private int f10206e;

        /* renamed from: f */
        private AbstractC3386c f10207f;

        /* renamed from: g */
        private AbstractC3424l f10208g;

        /* renamed from: h */
        private AbstractC3422j f10209h;

        /* renamed from: i */
        private boolean f10210i;

        /* renamed from: j */
        private boolean f10211j;

        /* renamed from: k */
        private C3287a f10212k;

        /* renamed from: l */
        private AbstractC3421i f10213l;

        /* renamed from: m */
        private AbstractC3427o f10214m;

        /* renamed from: n */
        private AbstractC3307c f10215n;

        /* renamed from: o */
        private int f10216o;

        /* renamed from: p */
        private SensorEventListener f10217p;

        /* renamed from: q */
        private AbstractC3391i f10218q;

        /* renamed from: r */
        private AbstractC3358d f10219r;

        /* renamed from: s */
        private C3298i f10220s;

        /* renamed from: t */
        private AbstractC3419g f10221t;

        /* renamed from: u */
        private boolean f10222u;

        /* renamed from: v */
        private C3291d f10223v;

        /* renamed from: w */
        private float f10224w;

        private C3413a(Context context) {
            this.f10202a = 101;
            this.f10203b = 1;
            this.f10204c = 201;
            this.f10206e = 0;
            this.f10211j = true;
            this.f10216o = 1;
            this.f10222u = true;
            this.f10224w = 1.0f;
            this.f10205d = context;
        }

        /* renamed from: a */
        public C3413a m60536a(int i) {
            this.f10202a = i;
            return this;
        }

        /* renamed from: b */
        public C3413a m60515b(int i) {
            this.f10203b = i;
            return this;
        }

        /* renamed from: c */
        public C3413a m60511c(int i) {
            this.f10204c = i;
            return this;
        }

        /* renamed from: a */
        public C3413a m60520a(AbstractC3424l lVar) {
            this.f10208g = lVar;
            return this;
        }

        /* renamed from: a */
        public C3413a m60519a(AbstractC3425m mVar) {
            this.f10207f = new C3387d(mVar);
            this.f10206e = 0;
            return this;
        }

        /* renamed from: a */
        public C3413a m60525a(AbstractC3417e eVar) {
            C3327f.m60862a(eVar, "bitmap Provider can't be null!");
            this.f10207f = new C3377a(eVar);
            this.f10206e = 1;
            return this;
        }

        /* renamed from: a */
        public C3413a m60524a(AbstractC3418f fVar) {
            C3327f.m60862a(fVar, "cubemap Provider can't be null!");
            this.f10207f = new C3381b(fVar);
            this.f10206e = 3;
            return this;
        }

        @Deprecated
        /* renamed from: a */
        public C3413a m60521a(AbstractC3422j jVar) {
            this.f10209h = jVar;
            return this;
        }

        /* renamed from: a */
        public C3413a m60516a(boolean z) {
            this.f10210i = z;
            return this;
        }

        /* renamed from: b */
        public C3413a m60512b(boolean z) {
            this.f10211j = z;
            return this;
        }

        /* renamed from: b */
        public C3413a m60513b(AbstractC3422j jVar) {
            this.f10209h = jVar;
            return this;
        }

        @Deprecated
        /* renamed from: a */
        public C3413a m60522a(AbstractC3420h hVar) {
            this.f10213l = new C3283a(hVar);
            return this;
        }

        @Deprecated
        /* renamed from: a */
        public C3413a m60518a(AbstractC3426n nVar) {
            this.f10214m = new C3284b(nVar);
            return this;
        }

        /* renamed from: d */
        public C3413a m60508d(int i) {
            this.f10216o = i;
            return this;
        }

        /* renamed from: a */
        public C3413a m60535a(SensorEventListener sensorEventListener) {
            this.f10217p = sensorEventListener;
            return this;
        }

        /* renamed from: a */
        public C3413a m60529a(AbstractC3307c cVar) {
            this.f10215n = cVar;
            return this;
        }

        /* renamed from: a */
        public C3413a m60528a(AbstractC3358d dVar) {
            this.f10219r = dVar;
            return this;
        }

        /* renamed from: a */
        public C3413a m60532a(C3287a aVar) {
            this.f10212k = aVar;
            return this;
        }

        /* renamed from: a */
        public C3413a m60530a(C3298i iVar) {
            this.f10220s = iVar;
            return this;
        }

        /* renamed from: a */
        public C3413a m60523a(AbstractC3419g gVar) {
            this.f10221t = gVar;
            return this;
        }

        /* renamed from: c */
        public C3413a m60509c(boolean z) {
            this.f10222u = z;
            return this;
        }

        /* renamed from: a */
        public C3413a m60531a(C3291d dVar) {
            this.f10223v = dVar;
            return this;
        }

        /* renamed from: a */
        public C3413a m60537a(float f) {
            this.f10224w = f;
            return this;
        }

        /* renamed from: a */
        public C3408l m60533a(View view) {
            if (view instanceof GLSurfaceView) {
                return m60534a((GLSurfaceView) view);
            }
            if (view instanceof GLTextureView) {
                return m60517a((GLTextureView) view);
            }
            throw new RuntimeException("Please ensure the glViewId is instance of GLSurfaceView or GLTextureView");
        }

        /* renamed from: a */
        public C3408l m60534a(GLSurfaceView gLSurfaceView) {
            return m60527a(AbstractC3391i.m60668a(gLSurfaceView));
        }

        /* renamed from: a */
        public C3408l m60517a(GLTextureView gLTextureView) {
            return m60527a(AbstractC3391i.m60667a(gLTextureView));
        }

        /* renamed from: a */
        private C3408l m60527a(AbstractC3391i iVar) {
            C3327f.m60862a(this.f10207f, "You must call video/bitmap function before build");
            if (this.f10215n == null) {
                this.f10215n = new AbstractC3307c.C3309a();
            }
            if (this.f10212k == null) {
                this.f10212k = new C3287a();
            }
            if (this.f10220s == null) {
                this.f10220s = new C3298i();
            }
            if (this.f10223v == null) {
                this.f10223v = new C3291d();
            }
            this.f10218q = iVar;
            return new C3408l(this);
        }
    }
}
