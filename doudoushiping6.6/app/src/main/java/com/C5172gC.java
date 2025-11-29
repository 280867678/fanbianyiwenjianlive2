package com;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import arm.id;
import arm.m6;
import arm.p7;
import arm.t6;
import arm.ve;
import arm.z6;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ۢۖۢۢۖۖۢۢۖۢۢۢۖۖۢۖۖۢۖۢۢۢۢۖۖۖۢۢۖۢ */
/* renamed from: com.gC */
/* loaded from: classes6.dex */
public class C5172gC {

    /* renamed from: a */
    public final AbstractC3934cA f15385a;

    /* renamed from: b */
    public final Handler f15386b;

    /* renamed from: c */
    public final List<id.b> f15387c;

    /* renamed from: d */
    public final ComponentCallbacks2C11272po f15388d;

    /* renamed from: e */
    public final AbstractC3942cI f15389e;

    /* renamed from: f */
    public boolean f15390f;

    /* renamed from: g */
    public boolean f15391g;

    /* renamed from: h */
    public boolean f15392h;

    /* renamed from: i */
    public t6<Bitmap> f15393i;

    /* renamed from: j */
    public C5170gA f15394j;

    /* renamed from: k */
    public boolean f15395k;

    /* renamed from: l */
    public C5170gA f15396l;

    /* renamed from: m */
    public Bitmap f15397m;

    /* renamed from: n */
    public C5170gA f15398n;

    /* renamed from: o */
    public int f15399o;

    /* renamed from: p */
    public int f15400p;

    /* renamed from: q */
    public int f15401q;

    public C5172gC(m6 m6Var, z6 z6Var, int i, int i2, p7<Bitmap> p7Var, Bitmap bitmap) {
        AbstractC3942cI cIVar = m6Var.f26026a;
        Context baseContext = m6Var.f26028c.getBaseContext();
        C11458rl.m33503a(baseContext, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        ComponentCallbacks2C11272po a = ComponentCallbacks2C7966jp.m43692a(baseContext).f26031f.m55999a(baseContext);
        Context baseContext2 = m6Var.f26028c.getBaseContext();
        C11458rl.m33503a(baseContext2, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        ComponentCallbacks2C11272po a2 = ComponentCallbacks2C7966jp.m43692a(baseContext2).f26031f.m55999a(baseContext2);
        if (a2 != null) {
            C11197ou a3 = new C11197ou(a2.f38564a, a2, Bitmap.class, a2.f38565b).m34267a((ve<?>) ComponentCallbacks2C11272po.f38562l).m34267a((ve<?>) ((C12063tF) ((C12063tF) C12063tF.m31493b(AbstractC11198ov.f38335a).m34272b(true)).m34276a(true)).m34286a(i, i2));
            this.f15387c = new ArrayList();
            this.f15388d = a;
            Handler handler = new Handler(Looper.getMainLooper(), new C5171gB(this));
            this.f15389e = cIVar;
            this.f15386b = handler;
            this.f15393i = a3;
            this.f15385a = z6Var;
            m52389a(p7Var, bitmap);
            return;
        }
        throw null;
    }

    /* renamed from: a */
    public final void m52390a() {
        if (this.f15390f && !this.f15391g) {
            if (this.f15392h) {
                C11458rl.m33497a(this.f15398n == null, "Pending target must be null when starting from the first frame");
                this.f15385a.mo57235h();
                this.f15392h = false;
            }
            C5170gA gAVar = this.f15398n;
            if (gAVar != null) {
                this.f15398n = null;
                m52388a(gAVar);
                return;
            }
            this.f15391g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.f15385a.mo57239d();
            this.f15385a.mo57236g();
            this.f15396l = new C5170gA(this.f15386b, this.f15385a.mo57245a(), uptimeMillis);
            ve<?> a = this.f15393i.m34267a((C12063tF) new C12063tF().m34283a(new C8045lO(Double.valueOf(Math.random()))));
            a.m34266a(this.f15385a);
            a.m34269a(this.f15396l, null, a, C11216pM.f38360a);
        }
    }

    /* renamed from: a */
    public void m52388a(C5170gA gAVar) {
        this.f15391g = false;
        if (this.f15395k) {
            this.f15386b.obtainMessage(2, gAVar).sendToTarget();
        } else if (!this.f15390f) {
            this.f15398n = gAVar;
        } else {
            if (gAVar.f15383g != null) {
                Bitmap bitmap = this.f15397m;
                if (bitmap != null) {
                    this.f15389e.mo34249a(bitmap);
                    this.f15397m = null;
                }
                C5170gA gAVar2 = this.f15394j;
                this.f15394j = gAVar;
                int size = this.f15387c.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    this.f15387c.get(size).mo56006a();
                }
                if (gAVar2 != null) {
                    this.f15386b.obtainMessage(2, gAVar2).sendToTarget();
                }
            }
            m52390a();
        }
    }

    /* renamed from: a */
    public void m52389a(p7<Bitmap> p7Var, Bitmap bitmap) {
        C11458rl.m33503a(p7Var, "Argument must not be null");
        C11458rl.m33503a(bitmap, "Argument must not be null");
        this.f15397m = bitmap;
        this.f15393i = this.f15393i.m34267a(new C12063tF().m34284a(p7Var, true));
        this.f15399o = C12065tH.m31487a(bitmap);
        this.f15400p = bitmap.getWidth();
        this.f15401q = bitmap.getHeight();
    }
}
