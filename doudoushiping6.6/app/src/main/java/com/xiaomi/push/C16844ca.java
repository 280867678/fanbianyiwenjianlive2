package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.xiaomi.push.ca */
/* loaded from: classes5.dex */
class C16844ca extends C16834bu {

    /* renamed from: i */
    C16834bu f52872i;

    /* renamed from: j */
    final /* synthetic */ C16834bu f52873j;

    /* renamed from: k */
    final /* synthetic */ C16838by f52874k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16844ca(C16838by byVar, String str, C16834bu buVar) {
        super(str);
        this.f52874k = byVar;
        this.f52873j = buVar;
        this.f52872i = this.f52873j;
        this.f52835b = this.f52835b;
        C16834bu buVar2 = this.f52873j;
        if (buVar2 != null) {
            this.f52839f = buVar2.f52839f;
        }
    }

    @Override // com.xiaomi.push.C16834bu
    /* renamed from: a */
    public synchronized ArrayList<String> mo21159a(boolean z) {
        ArrayList<String> arrayList;
        arrayList = new ArrayList<>();
        if (this.f52872i != null) {
            arrayList.addAll(this.f52872i.mo21159a(true));
        }
        synchronized (C16838by.f52852b) {
            C16834bu buVar = C16838by.f52852b.get(this.f52835b);
            if (buVar != null) {
                Iterator<String> it2 = buVar.mo21159a(true).iterator();
                while (it2.hasNext()) {
                    String next = it2.next();
                    if (arrayList.indexOf(next) == -1) {
                        arrayList.add(next);
                    }
                }
                arrayList.remove(this.f52835b);
                arrayList.add(this.f52835b);
            }
        }
        return arrayList;
    }

    @Override // com.xiaomi.push.C16834bu
    /* renamed from: a */
    public synchronized void mo21160a(String str, C16833bt btVar) {
        if (this.f52872i != null) {
            this.f52872i.mo21160a(str, btVar);
        }
    }

    @Override // com.xiaomi.push.C16834bu
    /* renamed from: b */
    public boolean mo21158b() {
        return false;
    }
}
