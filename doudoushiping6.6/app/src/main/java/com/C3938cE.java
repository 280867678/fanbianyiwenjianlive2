package com;

import arm.a9;
import arm.f9;
import arm.l7;
import arm.s8;
import arm.u7;
import arm.y;
import com.alipay.sdk.util.C2794j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: ۖۢۖۖۖۖۖۢۖۖۖۖۢۖۖۖۖۢۖۖۖۖۖۢۖۢۢۢۖۖ */
/* renamed from: com.cE */
/* loaded from: classes6.dex */
public class C3938cE<Data, ResourceType, Transcode> {

    /* renamed from: a */
    public final y<List<Throwable>> f11615a;

    /* renamed from: b */
    public final List<? extends s8<Data, ResourceType, Transcode>> f11616b;

    /* renamed from: c */
    public final String f11617c;

    public C3938cE(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<s8<Data, ResourceType, Transcode>> list, y<List<Throwable>> yVar) {
        this.f11615a = yVar;
        if (!list.isEmpty()) {
            this.f11616b = list;
            StringBuilder a = C7565hQ.m44562a("Failed LoadPath{");
            a.append(cls.getSimpleName());
            a.append("->");
            a.append(cls2.getSimpleName());
            a.append("->");
            a.append(cls3.getSimpleName());
            a.append(C2794j.f5766d);
            this.f11617c = a.toString();
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    /* renamed from: a */
    public f9<Transcode> m57224a(u7<Data> u7Var, l7 l7Var, int i, int i2, s8.a<ResourceType> aVar) {
        Object a = this.f11615a.m44028a();
        C11458rl.m33503a(a, "Argument must not be null");
        List list = (List) a;
        try {
            int size = this.f11616b.size();
            AbstractC2394aN aNVar = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    aNVar = this.f11616b.get(i3).m42196a((AbstractC16659x) u7Var, i, i2, l7Var, (AbstractC8103mT) aVar);
                } catch (a9 e) {
                    list.add(e);
                }
                if (aNVar != null) {
                    break;
                }
            }
            if (aNVar != null) {
                return aNVar;
            }
            throw new C2013A(this.f11617c, new ArrayList(list));
        } finally {
            this.f11615a.m44027a(list);
        }
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("LoadPath{decodePaths=");
        a.append(Arrays.toString(this.f11616b.toArray()));
        a.append('}');
        return a.toString();
    }
}
