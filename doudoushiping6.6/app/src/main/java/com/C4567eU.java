package com;

import arm.j7;
import arm.p8;
import arm.q8;
import arm.t7;
import arm.xa;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: ۢۖۢۢۖۖۖۖۢۢۖۢۖۢۢۖۢۢۢۢۢۖۢۢۢۢۢۖۖۢ */
/* renamed from: com.eU */
/* loaded from: classes6.dex */
public class C4567eU implements p8, t7.a<Object> {

    /* renamed from: a */
    public final AbstractC7570hV f13273a;

    /* renamed from: b */
    public final q8<?> f13274b;

    /* renamed from: c */
    public int f13275c;

    /* renamed from: d */
    public int f13276d = -1;

    /* renamed from: e */
    public AbstractC4545dz f13277e;

    /* renamed from: f */
    public List<xa<File, ?>> f13278f;

    /* renamed from: g */
    public int f13279g;

    /* renamed from: h */
    public volatile xa.a<?> f13280h;

    /* renamed from: i */
    public File f13281i;

    /* renamed from: j */
    public C5166fx f13282j;

    public C4567eU(q8<?> q8Var, p8.a aVar) {
        this.f13274b = q8Var;
        this.f13273a = aVar;
    }

    /* renamed from: a */
    public void m55403a(Exception exc) {
        this.f13273a.mo44555a(this.f13282j, exc, this.f13280h.f39161c, EnumC4534do.RESOURCE_DISK_CACHE);
    }

    /* renamed from: a */
    public void m55402a(Object obj) {
        this.f13273a.mo44554a(this.f13277e, obj, this.f13280h.f39161c, EnumC4534do.RESOURCE_DISK_CACHE, this.f13282j);
    }

    /* renamed from: a */
    public boolean m55404a() {
        List<j7> a = this.f13274b.m42233a();
        if (a.isEmpty()) {
            return false;
        }
        q8<?> q8Var = this.f13274b;
        C8528nO nOVar = q8Var.f27458c.f26081b;
        Class<?> cls = q8Var.f27459d.getClass();
        Class<?> cls2 = q8Var.f27462g;
        Class<Transcode> cls3 = q8Var.f27466k;
        List<Class<?>> a2 = nOVar.f27527h.m42188a(cls, cls2, cls3);
        List<Class<?>> list = a2;
        if (a2 == null) {
            ArrayList arrayList = new ArrayList();
            for (Class<?> cls4 : nOVar.f27520a.m31500a(cls)) {
                Iterator it2 = ((ArrayList) nOVar.f27522c.m42102b(cls4, cls2)).iterator();
                while (it2.hasNext()) {
                    Class cls5 = (Class) it2.next();
                    if (!((ArrayList) nOVar.f27525f.m42147b(cls5, cls3)).isEmpty() && !arrayList.contains(cls5)) {
                        arrayList.add(cls5);
                    }
                }
            }
            nOVar.f27527h.m42187a(cls, cls2, cls3, Collections.unmodifiableList(arrayList));
            list = arrayList;
        }
        if (!list.isEmpty()) {
            while (true) {
                List<xa<File, ?>> list2 = this.f13278f;
                if (list2 != null) {
                    if (this.f13279g < list2.size()) {
                        this.f13280h = null;
                        boolean z = false;
                        while (!z) {
                            if (!(this.f13279g < this.f13278f.size())) {
                                break;
                            }
                            List<xa<File, ?>> list3 = this.f13278f;
                            int i = this.f13279g;
                            this.f13279g = i + 1;
                            File file = this.f13281i;
                            q8<?> q8Var2 = this.f13274b;
                            this.f13280h = list3.get(i).m68452a(file, q8Var2.f27460e, q8Var2.f27461f, q8Var2.f27464i);
                            if (this.f13280h != null && this.f13274b.m42228c(this.f13280h.f39161c.m68468a())) {
                                this.f13280h.f39161c.m68467a(this.f13274b.f27470o, this);
                                z = true;
                            }
                        }
                        return z;
                    }
                }
                int i2 = this.f13276d + 1;
                this.f13276d = i2;
                if (i2 >= list.size()) {
                    int i3 = this.f13275c + 1;
                    this.f13275c = i3;
                    if (i3 >= a.size()) {
                        return false;
                    }
                    this.f13276d = 0;
                }
                AbstractC4545dz dzVar = a.get(this.f13275c);
                Class<?> cls6 = list.get(this.f13276d);
                AbstractC4361dA b = this.f13274b.m42230b(cls6);
                q8<?> q8Var3 = this.f13274b;
                this.f13282j = new C5166fx(q8Var3.f27458c.f26080a, dzVar, q8Var3.f27469n, q8Var3.f27460e, q8Var3.f27461f, b, cls6, q8Var3.f27464i);
                File a3 = this.f13274b.m42231b().mo24758a(this.f13282j);
                this.f13281i = a3;
                if (a3 != null) {
                    this.f13277e = dzVar;
                    this.f13278f = this.f13274b.f27458c.f26081b.m42197a(a3);
                    this.f13279g = 0;
                }
            }
        } else if (File.class.equals(this.f13274b.f27466k)) {
            return false;
        } else {
            StringBuilder a4 = C7565hQ.m44562a("Failed to find any load path from ");
            a4.append(this.f13274b.f27459d.getClass());
            a4.append(" to ");
            a4.append(this.f13274b.f27466k);
            throw new IllegalStateException(a4.toString());
        }
    }

    /* renamed from: c */
    public void m55401c() {
        xa.a<?> aVar = this.f13280h;
        if (aVar != null) {
            aVar.f39161c.m68465c();
        }
    }
}
