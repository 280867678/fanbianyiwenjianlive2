package com.xiaomi.push;

import com.xiaomi.push.C16821bm;
import com.xiaomi.push.C17088m;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.bn */
/* loaded from: classes3.dex */
public class C16827bn extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    final /* synthetic */ C16821bm f52824a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16827bn(C16821bm bmVar) {
        this.f52824a = bmVar;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "100957";
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList<C16821bm.AbstractRunnableC16822a> arrayList6;
        arrayList = this.f52824a.f52804f;
        synchronized (arrayList) {
            arrayList2 = this.f52824a.f52804f;
            if (arrayList2.size() > 0) {
                arrayList3 = this.f52824a.f52804f;
                if (arrayList3.size() > 1) {
                    C16821bm bmVar = this.f52824a;
                    arrayList6 = this.f52824a.f52804f;
                    bmVar.m21291a(arrayList6);
                } else {
                    C16821bm bmVar2 = this.f52824a;
                    arrayList5 = this.f52824a.f52804f;
                    bmVar2.m21290b((C16821bm.AbstractRunnableC16822a) arrayList5.get(0));
                }
                arrayList4 = this.f52824a.f52804f;
                arrayList4.clear();
                System.gc();
            }
        }
    }
}
