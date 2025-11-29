package com.google.android.gms.dynamic;

import com.google.android.gms.dynamic.AbstractC2983a;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.google.android.gms.dynamic.i */
/* loaded from: classes.dex */
final class C2996i implements AbstractC2994g<T> {

    /* renamed from: a */
    private final /* synthetic */ AbstractC2983a f19818a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2996i(AbstractC2983a aVar) {
        this.f19818a = aVar;
    }

    /* JADX WARN: Incorrect types in method signature: (TT;)V */
    @Override // com.google.android.gms.dynamic.AbstractC2994g
    /* renamed from: a */
    public final void mo18309a(AbstractC2992e eVar) {
        LinkedList linkedList;
        LinkedList linkedList2;
        AbstractC2992e eVar2;
        this.f19818a.f19811a = eVar;
        linkedList = this.f19818a.f19813c;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            eVar2 = this.f19818a.f19811a;
            ((AbstractC2983a.AbstractC2984a) it.next()).mo18307a(eVar2);
        }
        linkedList2 = this.f19818a.f19813c;
        linkedList2.clear();
        this.f19818a.f19812b = null;
    }
}
