package cn.jiguang.p102bh;

import com.zhihu.matisse.filter.Filter;

/* renamed from: cn.jiguang.bh.a */
/* loaded from: classes.dex */
public class C1080a {

    /* renamed from: a */
    private C1082a[] f5740a = new C1082a[17];

    /* renamed from: cn.jiguang.bh.a$a */
    /* loaded from: classes.dex */
    private static class C1082a {

        /* renamed from: a */
        C1088g f5741a;

        /* renamed from: b */
        int f5742b;

        /* renamed from: c */
        C1082a f5743c;

        private C1082a() {
        }
    }

    /* renamed from: a */
    public int m20129a(C1088g gVar) {
        int i = -1;
        for (C1082a aVar = this.f5740a[(gVar.hashCode() & Filter.MAX) % 17]; aVar != null; aVar = aVar.f5743c) {
            if (aVar.f5741a.equals(gVar)) {
                i = aVar.f5742b;
            }
        }
        return i;
    }

    /* renamed from: a */
    public void m20130a(int i, C1088g gVar) {
        if (i <= 16383) {
            int hashCode = (gVar.hashCode() & Filter.MAX) % 17;
            C1082a aVar = new C1082a();
            aVar.f5741a = gVar;
            aVar.f5742b = i;
            C1082a[] aVarArr = this.f5740a;
            aVar.f5743c = aVarArr[hashCode];
            aVarArr[hashCode] = aVar;
        }
    }
}
