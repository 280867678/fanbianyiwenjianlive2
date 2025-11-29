package com.xiaomi.push;

import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6369cg;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.ch */
/* loaded from: classes2.dex */
public class C6375ch extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    final /* synthetic */ C6369cg f24167a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6375ch(C6369cg cgVar) {
        this.f24167a = cgVar;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return "100957";
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList<C6369cg.AbstractRunnableC6370a> arrayList6;
        arrayList = this.f24167a.f24145a;
        synchronized (arrayList) {
            arrayList2 = this.f24167a.f24145a;
            if (arrayList2.size() > 0) {
                arrayList3 = this.f24167a.f24145a;
                if (arrayList3.size() > 1) {
                    C6369cg cgVar = this.f24167a;
                    arrayList6 = this.f24167a.f24145a;
                    cgVar.m2414a(arrayList6);
                } else {
                    C6369cg cgVar2 = this.f24167a;
                    arrayList5 = this.f24167a.f24145a;
                    cgVar2.m2413b((C6369cg.AbstractRunnableC6370a) arrayList5.get(0));
                }
                arrayList4 = this.f24167a.f24145a;
                arrayList4.clear();
                System.gc();
            }
        }
    }
}
