package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.cu */
/* loaded from: classes2.dex */
public class C6390cu extends C6382co {

    /* renamed from: a */
    C6382co f24211a;

    /* renamed from: a */
    final /* synthetic */ C6386cs f24212a;

    /* renamed from: b */
    final /* synthetic */ C6382co f24213b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6390cu(C6386cs csVar, String str, C6382co coVar) {
        super(str);
        this.f24212a = csVar;
        this.f24213b = coVar;
        this.f24211a = this.f24213b;
        this.f24182b = this.f24182b;
        C6382co coVar2 = this.f24213b;
        if (coVar2 != null) {
            this.f24186f = coVar2.f24186f;
        }
    }

    @Override // com.xiaomi.push.C6382co
    /* renamed from: a */
    public synchronized ArrayList<String> mo2332a(boolean z) {
        ArrayList<String> arrayList;
        arrayList = new ArrayList<>();
        if (this.f24211a != null) {
            arrayList.addAll(this.f24211a.mo2332a(true));
        }
        synchronized (C6386cs.f24199b) {
            C6382co coVar = C6386cs.f24199b.get(this.f24182b);
            if (coVar != null) {
                Iterator<String> it2 = coVar.mo2332a(true).iterator();
                while (it2.hasNext()) {
                    String next = it2.next();
                    if (arrayList.indexOf(next) == -1) {
                        arrayList.add(next);
                    }
                }
                arrayList.remove(this.f24182b);
                arrayList.add(this.f24182b);
            }
        }
        return arrayList;
    }

    @Override // com.xiaomi.push.C6382co
    /* renamed from: a */
    public synchronized void mo2333a(String str, C6381cn cnVar) {
        if (this.f24211a != null) {
            this.f24211a.mo2333a(str, cnVar);
        }
    }

    @Override // com.xiaomi.push.C6382co
    /* renamed from: b */
    public boolean mo2331b() {
        return false;
    }
}
