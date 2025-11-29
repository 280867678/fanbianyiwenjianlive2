package com.asha.vrlib.plugins.hotspot;

import android.content.Context;
import android.graphics.RectF;
import android.opengl.GLES20;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.C3328d;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.common.C3323b;
import com.asha.vrlib.common.C3327f;
import com.asha.vrlib.p099b.AbstractC3300k;
import com.asha.vrlib.p099b.C3292e;
import com.asha.vrlib.p099b.C3293f;
import com.asha.vrlib.p099b.C3299j;
import com.asha.vrlib.p099b.C3304m;
import com.asha.vrlib.p099b.C3305n;
import com.asha.vrlib.p101c.AbstractC3312a;
import com.asha.vrlib.p101c.C3316e;
import com.asha.vrlib.p101c.C3319f;
import com.asha.vrlib.plugins.AbstractC3430b;
import java.nio.FloatBuffer;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.asha.vrlib.plugins.hotspot.b */
/* loaded from: classes2.dex */
public abstract class AbstractC3441b extends AbstractC3430b implements AbstractC3440a {

    /* renamed from: a */
    C3328d f10278a;

    /* renamed from: b */
    private RectF f10279b;

    /* renamed from: c */
    private AbstractC3312a f10280c;

    /* renamed from: d */
    private String f10281d;

    /* renamed from: e */
    private String f10282e;

    /* renamed from: f */
    private C3408l.AbstractC3426n f10283f;

    /* renamed from: g */
    private C3293f f10284g = new C3293f() { // from class: com.asha.vrlib.plugins.hotspot.b.1
        @Override // com.asha.vrlib.p099b.C3293f
        /* renamed from: d */
        public float mo60436d() {
            return 1.0f - super.mo60436d();
        }
    };

    /* renamed from: h */
    private C3293f f10285h = new C3293f() { // from class: com.asha.vrlib.plugins.hotspot.b.2
        @Override // com.asha.vrlib.p099b.C3293f
        /* renamed from: c */
        public float mo60435c() {
            return 1.0f - super.mo60435c();
        }
    };

    /* renamed from: i */
    private AtomicBoolean f10286i = new AtomicBoolean(false);

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60447a() {
    }

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60446a(int i, int i2) {
    }

    /* renamed from: a */
    public void mo60421a(long j) {
    }

    /* renamed from: a */
    public void mo60420a(C3292e eVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: c */
    public boolean mo60440c() {
        return true;
    }

    public AbstractC3441b(C3299j jVar) {
        m60441b(jVar.f9876c);
        m60443a(jVar.f9877d);
        this.f10283f = jVar.f9878e;
        this.f10279b = new RectF(0.0f, 0.0f, jVar.f9874a, jVar.f9875b);
        m60471a(jVar.f9879f == null ? AbstractC3300k.m60967a() : jVar.f9879f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: b */
    public void mo60431b(Context context) {
        this.f10278a = new C3328d(1);
        this.f10278a.m60851a(context);
        this.f10280c = new C3319f(this.f10279b);
        C3316e.m60897a(context, this.f10280c);
    }

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60433a(int i, int i2, int i3, C3285b bVar) {
        bVar.m61104a(i2, i3);
        this.f10278a.m60852a();
        C3323b.m60876a("MDSimplePlugin mProgram use");
        this.f10280c.mo60893a(this.f10278a, i);
        this.f10280c.mo60899b(this.f10278a, i);
        bVar.m61099c();
        m60444a(bVar);
        bVar.m61103a(this.f10278a, mo60453b());
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        this.f10280c.m60902c();
        GLES20.glDisable(3042);
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3440a
    /* renamed from: k_ */
    public String mo60437k_() {
        return this.f10281d;
    }

    /* renamed from: a */
    public void m60443a(String str) {
        this.f10281d = str;
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3440a
    /* renamed from: e */
    public String mo60439e() {
        return this.f10282e;
    }

    /* renamed from: b */
    public void m60441b(String str) {
        this.f10282e = str;
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3440a
    /* renamed from: a */
    public C3293f mo60445a(C3304m mVar) {
        AbstractC3312a aVar = this.f10280c;
        if (aVar == null || aVar.m60904b(0) == null) {
            return C3293f.m61010e();
        }
        float[] c = mo60453b().mo60964c();
        LinkedList linkedList = new LinkedList();
        FloatBuffer b = this.f10280c.m60904b(0);
        int capacity = b.capacity() / 3;
        for (int i = 0; i < capacity; i++) {
            C3305n nVar = new C3305n();
            int i2 = i * 3;
            nVar.m60927a(b.get(i2)).m60923b(b.get(i2 + 1)).m60921c(b.get(i2 + 2));
            nVar.m60925a(c);
            linkedList.add(nVar);
        }
        C3293f fVar = this.f10284g;
        C3293f fVar2 = this.f10285h;
        if (linkedList.size() == 4) {
            C3327f.m60865a(mVar, (C3305n) linkedList.get(0), (C3305n) linkedList.get(1), (C3305n) linkedList.get(2), this.f10284g);
            C3327f.m60865a(mVar, (C3305n) linkedList.get(3), (C3305n) linkedList.get(2), (C3305n) linkedList.get(1), this.f10285h);
        }
        return C3293f.m61012a(fVar, fVar2);
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3440a
    /* renamed from: b */
    public void mo60442b(C3304m mVar) {
        C3408l.AbstractC3426n nVar = this.f10283f;
        if (nVar != null) {
            nVar.m60476a(this, mVar);
        }
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3440a
    /* renamed from: f */
    public void mo60438f() {
        this.f10286i.set(true);
    }

    /* renamed from: a */
    private void m60444a(C3285b bVar) {
        if (this.f10286i.get()) {
            mo60453b().mo60965a(bVar.m61088n());
            this.f10286i.set(false);
        }
    }
}
