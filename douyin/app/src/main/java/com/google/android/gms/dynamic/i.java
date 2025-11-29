package com.google.android.gms.dynamic;

import com.google.android.gms.dynamic.a;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
final class i implements g<T> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ a f6131a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(a aVar) {
        this.f6131a = aVar;
    }

    /* JADX WARN: Incorrect types in method signature: (TT;)V */
    @Override // com.google.android.gms.dynamic.g
    public final void a(e eVar) {
        LinkedList linkedList;
        LinkedList linkedList2;
        e eVar2;
        this.f6131a.f6124a = eVar;
        linkedList = this.f6131a.f6126c;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            eVar2 = this.f6131a.f6124a;
            ((a.AbstractC0225a) it.next()).a(eVar2);
        }
        linkedList2 = this.f6131a.f6126c;
        linkedList2.clear();
        this.f6131a.f6125b = null;
    }
}
