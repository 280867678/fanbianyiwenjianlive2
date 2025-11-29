package com;

import arm.j7;
import arm.p8;
import arm.q8;
import arm.t7;
import arm.xa;
import java.io.File;
import java.util.List;

/* compiled from: ۖۖۖۢۖۢۢۖۢۢۖۖۢۖۖۖۖۖۖۖۢۢۢۖۢۖۖۖۖۢ */
/* renamed from: com.jr */
/* loaded from: classes6.dex */
public class C7968jr implements p8, t7.a<Object> {

    /* renamed from: a */
    public final List<j7> f26035a;

    /* renamed from: b */
    public final q8<?> f26036b;

    /* renamed from: c */
    public final AbstractC7570hV f26037c;

    /* renamed from: d */
    public int f26038d = -1;

    /* renamed from: e */
    public AbstractC4545dz f26039e;

    /* renamed from: f */
    public List<xa<File, ?>> f26040f;

    /* renamed from: g */
    public int f26041g;

    /* renamed from: h */
    public volatile xa.a<?> f26042h;

    /* renamed from: i */
    public File f26043i;

    public C7968jr(q8<?> q8Var, p8.a aVar) {
        List<j7> a = q8Var.m42233a();
        this.f26035a = a;
        this.f26036b = q8Var;
        this.f26037c = aVar;
    }

    public C7968jr(List<j7> list, q8<?> q8Var, p8.a aVar) {
        this.f26035a = list;
        this.f26036b = q8Var;
        this.f26037c = aVar;
    }

    /* renamed from: a */
    public void m43685a(Exception exc) {
        this.f26037c.mo44555a(this.f26039e, exc, this.f26042h.f39161c, EnumC4534do.DATA_DISK_CACHE);
    }

    /* renamed from: a */
    public void m43684a(Object obj) {
        this.f26037c.mo44554a(this.f26039e, obj, this.f26042h.f39161c, EnumC4534do.DATA_DISK_CACHE, this.f26039e);
    }

    /* renamed from: a */
    public boolean m43686a() {
        while (true) {
            List<xa<File, ?>> list = this.f26040f;
            if (list != null) {
                if (this.f26041g < list.size()) {
                    this.f26042h = null;
                    boolean z = false;
                    while (!z) {
                        if (!(this.f26041g < this.f26040f.size())) {
                            break;
                        }
                        List<xa<File, ?>> list2 = this.f26040f;
                        int i = this.f26041g;
                        this.f26041g = i + 1;
                        File file = this.f26043i;
                        q8<?> q8Var = this.f26036b;
                        this.f26042h = list2.get(i).m68452a(file, q8Var.f27460e, q8Var.f27461f, q8Var.f27464i);
                        if (this.f26042h != null && this.f26036b.m42228c(this.f26042h.f39161c.m68468a())) {
                            this.f26042h.f39161c.m68467a(this.f26036b.f27470o, this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
            int i2 = this.f26038d + 1;
            this.f26038d = i2;
            if (i2 >= this.f26035a.size()) {
                return false;
            }
            AbstractC4545dz dzVar = this.f26035a.get(this.f26038d);
            File a = this.f26036b.m42231b().mo24758a(new C8011kh(dzVar, this.f26036b.f27469n));
            this.f26043i = a;
            if (a != null) {
                this.f26039e = dzVar;
                this.f26040f = this.f26036b.f27458c.f26081b.m42197a(a);
                this.f26041g = 0;
            }
        }
    }

    /* renamed from: c */
    public void m43683c() {
        xa.a<?> aVar = this.f26042h;
        if (aVar != null) {
            aVar.f39161c.m68465c();
        }
    }
}
