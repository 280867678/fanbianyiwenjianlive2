package com;

import android.util.Log;
import arm.f9;
import arm.l7;
import arm.n7;
import arm.q8;
import arm.qd;
import arm.r8;
import arm.s8;
import arm.u7;
import arm.xa;
import arm.y;
import com.alipay.sdk.util.C2794j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ۢۖۖۖۖۢۖۖۢۢۖۖۢۢۖۖۢۢۖۖۢۢۖۖۖۢۢۖۖۖ */
/* renamed from: com.nQ */
/* loaded from: classes6.dex */
public class C8530nQ<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    public final Class<DataType> f27534a;

    /* renamed from: b */
    public final List<? extends n7<DataType, ResourceType>> f27535b;

    /* renamed from: c */
    public final qd<ResourceType, Transcode> f27536c;

    /* renamed from: d */
    public final y<List<Throwable>> f27537d;

    /* renamed from: e */
    public final String f27538e;

    public C8530nQ(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends n7<DataType, ResourceType>> list, qd<ResourceType, Transcode> qdVar, y<List<Throwable>> yVar) {
        this.f27534a = cls;
        this.f27535b = list;
        this.f27536c = qdVar;
        this.f27537d = yVar;
        StringBuilder a = C7565hQ.m44562a("Failed DecodePath{");
        a.append(cls.getSimpleName());
        a.append("->");
        a.append(cls2.getSimpleName());
        a.append("->");
        a.append(cls3.getSimpleName());
        a.append(C2794j.f5766d);
        this.f27538e = a.toString();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public f9<Transcode> m42196a(u7<DataType> u7Var, int i, int i2, l7 l7Var, s8.a<ResourceType> aVar) {
        AbstractC4361dA dAVar;
        AbstractC2394aN aNVar;
        EnumC4561eO eOVar;
        AbstractC4545dz dzVar;
        Object a = this.f27537d.m44028a();
        C11458rl.m33503a(a, "Argument must not be null");
        List<Throwable> list = (List) a;
        try {
            C4537dr a2 = m42195a((AbstractC16659x) u7Var, i, i2, l7Var, list);
            this.f27537d.m44027a(list);
            C8104mU mUVar = (C8104mU) aVar;
            RunnableC8540na naVar = mUVar.f26344b;
            EnumC4534do doVar = mUVar.f26343a;
            AbstractC4601es esVar = null;
            if (naVar != null) {
                Class<?> cls = a2.mo67801d().getClass();
                if (doVar != EnumC4534do.RESOURCE_DISK_CACHE) {
                    AbstractC4361dA b = naVar.f27553a.m42230b(cls);
                    dAVar = b;
                    aNVar = b.m56009a(naVar.f27560h, a2, naVar.f27564l, naVar.f27565m);
                } else {
                    aNVar = a2;
                    dAVar = null;
                }
                if (!a2.equals(aNVar)) {
                    a2.mo67800e();
                }
                boolean z = false;
                if (naVar.f27553a.f27458c.f26081b.f27523d.m34224a(aNVar.mo67802c()) != null) {
                    esVar = naVar.f27553a.f27458c.f26081b.f27523d.m34224a(aNVar.mo67802c());
                    if (esVar != null) {
                        eOVar = esVar.m55346a(naVar.f27567o);
                    } else {
                        throw new C8526nM(aNVar.mo67802c());
                    }
                } else {
                    eOVar = EnumC4561eO.NONE;
                }
                q8<R> q8Var = naVar.f27553a;
                AbstractC4545dz dzVar2 = naVar.f27576x;
                List<xa.a<?>> c = q8Var.m42229c();
                int size = c.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    } else if (((C11437rQ) c.get(i3)).f39159a.equals(dzVar2)) {
                        z = true;
                        break;
                    } else {
                        i3++;
                    }
                }
                C4537dr drVar = aNVar;
                if (naVar.f27566n.mo34261a(!z, doVar, eOVar)) {
                    if (esVar != null) {
                        int ordinal = eOVar.ordinal();
                        if (ordinal == 0) {
                            dzVar = new C8011kh(naVar.f27576x, naVar.f27561i);
                        } else if (ordinal == 1) {
                            dzVar = new C5166fx(naVar.f27553a.f27458c.f26080a, naVar.f27576x, naVar.f27561i, naVar.f27564l, naVar.f27565m, dAVar, cls, naVar.f27567o);
                        } else {
                            throw new IllegalArgumentException("Unknown strategy: " + eOVar);
                        }
                        C4537dr a3 = C4537dr.m55455a(aNVar);
                        r8.c<?> cVar = naVar.f27558f;
                        cVar.f26345a = dzVar;
                        cVar.f26346b = esVar;
                        cVar.f26347c = a3;
                        drVar = a3;
                    } else {
                        throw new C8526nM(aNVar.mo67801d().getClass());
                    }
                }
                return this.f27536c.m44022a(drVar, l7Var);
            }
            throw null;
        } catch (Throwable th) {
            this.f27537d.m44027a(list);
            throw th;
        }
    }

    /* renamed from: a */
    public final f9<ResourceType> m42195a(u7<DataType> u7Var, int i, int i2, l7 l7Var, List<Throwable> list) {
        int size = this.f27535b.size();
        AbstractC2394aN aNVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC2029Q q = this.f27535b.get(i3);
            try {
                if (q.m68441a(u7Var.m22033a(), l7Var)) {
                    aNVar = q.m68442a(u7Var.m22033a(), i, i2, l7Var);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    String str = "Failed to decode data for " + q;
                }
                list.add(e);
            }
            if (aNVar != null) {
                break;
            }
        }
        if (aNVar != null) {
            return aNVar;
        }
        throw new C2013A(this.f27538e, new ArrayList(list));
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("DecodePath{ dataClass=");
        a.append(this.f27534a);
        a.append(", decoders=");
        a.append(this.f27535b);
        a.append(", transcoder=");
        a.append(this.f27536c);
        a.append('}');
        return a.toString();
    }
}
