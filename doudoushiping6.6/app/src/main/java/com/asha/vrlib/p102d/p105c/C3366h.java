package com.asha.vrlib.p102d.p105c;

import android.content.Context;
import android.graphics.RectF;
import com.asha.vrlib.AbstractC3307c;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.common.C3324c;
import com.asha.vrlib.common.C3327f;
import com.asha.vrlib.common.MDDirection;
import com.asha.vrlib.p099b.AbstractC3300k;
import com.asha.vrlib.p099b.C3289b;
import com.asha.vrlib.p099b.C3297h;
import com.asha.vrlib.p101c.AbstractC3312a;
import com.asha.vrlib.p102d.AbstractC3336b;
import com.asha.vrlib.plugins.AbstractC3430b;
import com.asha.vrlib.plugins.C3438h;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.asha.vrlib.d.c.h */
/* loaded from: classes2.dex */
public class C3366h extends AbstractC3336b<AbstractC3355a> implements AbstractC3359e {

    /* renamed from: a */
    public static int[] f10016a = {201, 202, 203};

    /* renamed from: b */
    private RectF f10017b;

    /* renamed from: c */
    private AbstractC3307c f10018c;

    /* renamed from: d */
    private AbstractC3430b f10019d;

    /* renamed from: e */
    private C3297h f10020e;

    /* renamed from: f */
    private AbstractC3358d f10021f;

    /* renamed from: g */
    private final List<C3285b> f10022g = new LinkedList();

    /* renamed from: h */
    private final C3289b f10023h = new C3289b();

    /* renamed from: i */
    private final AbstractC3430b f10024i = new C3438h() { // from class: com.asha.vrlib.d.c.h.1
        @Override // com.asha.vrlib.plugins.C3438h, com.asha.vrlib.plugins.AbstractC3430b
        /* renamed from: a */
        public void mo60446a(int i, int i2) {
            if (C3366h.this.f10022g.size() > 0) {
                C3366h.this.f10023h.m61038a(((C3285b) C3366h.this.f10022g.get(0)).m61091k());
            }
        }
    };

    /* renamed from: com.asha.vrlib.d.c.h$a */
    /* loaded from: classes2.dex */
    public static class C3368a {

        /* renamed from: a */
        public RectF f10026a;

        /* renamed from: b */
        public AbstractC3307c f10027b;

        /* renamed from: c */
        public C3297h f10028c;

        /* renamed from: d */
        public AbstractC3358d f10029d;
    }

    public C3366h(int i, C3324c cVar, C3368a aVar) {
        super(i, cVar);
        this.f10017b = aVar.f10026a;
        this.f10018c = aVar.f10027b;
        this.f10021f = aVar.f10029d;
        this.f10020e = aVar.f10028c;
        this.f10020e.m60988a(this);
    }

    /* renamed from: e */
    public AbstractC3430b m60777e() {
        if (this.f10019d == null) {
            this.f10019d = m60826m_().mo60771a(this.f10020e);
        }
        return this.f10019d;
    }

    @Override // com.asha.vrlib.p102d.AbstractC3336b
    /* renamed from: a */
    public void mo60782a(Context context, int i) {
        super.mo60782a(context, i);
    }

    @Override // com.asha.vrlib.p102d.AbstractC3336b
    /* renamed from: b */
    public void mo60779b(Context context) {
        super.mo60779b(context);
        if (this.f10019d != null) {
            m60827d().m60874a(new RunnableC3369b(this.f10019d));
            this.f10019d = null;
        }
        this.f10022g.clear();
        AbstractC3307c a = m60826m_().mo60773a();
        if (a == null) {
            a = this.f10018c;
        }
        for (int i = 0; i < 2; i++) {
            this.f10022g.add(a.mo36971a(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public AbstractC3355a mo60783a(int i) {
        AbstractC3355a a;
        AbstractC3358d dVar = this.f10021f;
        if (dVar != null && (a = dVar.mo36897a(i)) != null) {
            return a;
        }
        switch (i) {
            case 202:
                return new C3357c(this.f10017b, 180.0f, false);
            case 203:
                return new C3357c(this.f10017b, 230.0f, false);
            case 204:
                return new C3357c(this.f10017b, 180.0f, true);
            case 205:
                return new C3357c(this.f10017b, 230.0f, true);
            case 206:
            case 213:
                return new C3371j(MDDirection.VERTICAL);
            case 207:
            case 208:
            case 209:
                return C3361g.m60797a(i, this.f10017b);
            case 210:
                return new C3360f(1.0f, MDDirection.HORIZONTAL);
            case 211:
                return new C3360f(1.0f, MDDirection.VERTICAL);
            case 212:
                return new C3371j(MDDirection.HORIZONTAL);
            case 214:
                return new C3356b();
            default:
                return new C3370i();
        }
    }

    @Override // com.asha.vrlib.p102d.AbstractC3336b
    /* renamed from: a */
    protected int[] mo60784a() {
        return f10016a;
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3359e
    /* renamed from: l_ */
    public AbstractC3300k mo60767l_() {
        return m60826m_().mo60767l_();
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3359e
    /* renamed from: b */
    public AbstractC3312a mo60770b() {
        return m60826m_().mo60770b();
    }

    /* renamed from: f */
    public List<C3285b> m60776f() {
        return this.f10022g;
    }

    /* renamed from: g */
    public C3289b m60775g() {
        return this.f10023h;
    }

    /* renamed from: h */
    public AbstractC3430b m60774h() {
        return this.f10024i;
    }

    /* renamed from: com.asha.vrlib.d.c.h$b */
    /* loaded from: classes2.dex */
    private static class RunnableC3369b implements Runnable {

        /* renamed from: a */
        private AbstractC3430b f10030a;

        public RunnableC3369b(AbstractC3430b bVar) {
            this.f10030a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3327f.m60856b("must call in gl thread");
            this.f10030a.mo60447a();
            this.f10030a = null;
        }
    }
}
