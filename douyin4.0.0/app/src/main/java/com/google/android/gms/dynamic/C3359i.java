package com.google.android.gms.dynamic;

import com.google.android.gms.dynamic.AbstractC3346a;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.google.android.gms.dynamic.i */
/* loaded from: classes.dex */
final class C3359i implements AbstractC3357g<T> {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3346a f21844a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3359i(AbstractC3346a aVar) {
        this.f21844a = aVar;
    }

    /* JADX WARN: Incorrect types in method signature: (TT;)V */
    @Override // com.google.android.gms.dynamic.AbstractC3357g
    /* renamed from: a */
    public final void mo20894a(AbstractC3355e eVar) {
        LinkedList linkedList;
        LinkedList linkedList2;
        AbstractC3355e eVar2;
        this.f21844a.f21837a = eVar;
        linkedList = this.f21844a.f21839c;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            eVar2 = this.f21844a.f21837a;
            ((AbstractC3346a.AbstractC3347a) it.next()).mo20892a(eVar2);
        }
        linkedList2 = this.f21844a.f21839c;
        linkedList2.clear();
        this.f21844a.f21838b = null;
    }
}
