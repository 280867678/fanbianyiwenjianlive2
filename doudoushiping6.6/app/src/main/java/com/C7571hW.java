package com;

import android.util.Log;
import arm.e7;
import arm.j7;
import arm.p8;
import arm.q8;
import arm.t7;
import arm.xa;
import java.util.Collections;
import java.util.List;

/* compiled from: ۖۢۖۖۢۢۖۢۢۖۢۖۢۢۖۢۖۖۖۢۢۢۖۖۢۖۖۖۢۢ */
/* renamed from: com.hW */
/* loaded from: classes6.dex */
public class C7571hW implements AbstractC4566eT, AbstractC7570hV {

    /* renamed from: a */
    public final q8<?> f25308a;

    /* renamed from: b */
    public final AbstractC7570hV f25309b;

    /* renamed from: c */
    public int f25310c;

    /* renamed from: d */
    public C7968jr f25311d;

    /* renamed from: e */
    public Object f25312e;

    /* renamed from: f */
    public volatile xa.a<?> f25313f;

    /* renamed from: g */
    public C8011kh f25314g;

    public C7571hW(q8<?> q8Var, p8.a aVar) {
        this.f25308a = q8Var;
        this.f25309b = aVar;
    }

    @Override // com.AbstractC7570hV
    /* renamed from: a */
    public void mo44555a(j7 j7Var, Exception exc, t7<?> t7Var, e7 e7Var) {
        this.f25309b.mo44555a(j7Var, exc, t7Var, this.f25313f.f39161c.m68464d());
    }

    @Override // com.AbstractC7570hV
    /* renamed from: a */
    public void mo44554a(j7 j7Var, Object obj, t7<?> t7Var, e7 e7Var, j7 j7Var2) {
        this.f25309b.mo44554a(j7Var, obj, t7Var, this.f25313f.f39161c.m68464d(), j7Var);
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.AbstractC4566eT
    /* renamed from: a */
    public boolean mo44556a() {
        Object obj = this.f25312e;
        if (obj != null) {
            this.f25312e = null;
            long a = C11371qD.m33717a();
            try {
                AbstractC3940cG a2 = this.f25308a.f27458c.f26081b.f27521b.m43551a(obj.getClass());
                if (a2 != null) {
                    C7988kK kKVar = new C7988kK(a2, obj, this.f25308a.f27464i);
                    this.f25314g = new C8011kh(this.f25313f.f39159a, this.f25308a.f27469n);
                    this.f25308a.m42231b().mo24757a(this.f25314g, kKVar);
                    if (Log.isLoggable("SourceGenerator", 2)) {
                        String str = "Finished encoding source to cache, key: " + this.f25314g + ", data: " + obj + ", encoder: " + a2 + ", duration: " + C11371qD.m33716a(a);
                    }
                    this.f25313f.f39161c.m68466b();
                    this.f25311d = new C7968jr(Collections.singletonList(this.f25313f.f39159a), this.f25308a, this);
                } else {
                    throw new C8527nN(obj.getClass());
                }
            } catch (Throwable th) {
                this.f25313f.f39161c.m68466b();
                throw th;
            }
        }
        C7968jr jrVar = this.f25311d;
        if (jrVar != null && jrVar.m43686a()) {
            return true;
        }
        this.f25311d = null;
        this.f25313f = null;
        boolean z = false;
        while (!z) {
            if (!(this.f25310c < this.f25308a.m42229c().size())) {
                break;
            }
            List<xa.a<?>> c = this.f25308a.m42229c();
            int i = this.f25310c;
            this.f25310c = i + 1;
            this.f25313f = c.get(i);
            if (this.f25313f != null && (this.f25308a.f27471p.mo34262a(this.f25313f.f39161c.m68464d()) || this.f25308a.m42228c(this.f25313f.f39161c.m68468a()))) {
                this.f25313f.f39161c.m68467a(this.f25308a.f27470o, new C5193gX(this, this.f25313f));
                z = true;
            }
        }
        return z;
    }

    @Override // com.AbstractC7570hV
    /* renamed from: b */
    public void mo44553b() {
        throw new UnsupportedOperationException();
    }

    @Override // com.AbstractC4566eT
    /* renamed from: c */
    public void mo44552c() {
        xa.a<?> aVar = this.f25313f;
        if (aVar != null) {
            aVar.f39161c.m68465c();
        }
    }
}
