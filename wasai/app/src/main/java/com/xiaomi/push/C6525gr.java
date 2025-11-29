package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.C6307al;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.gr */
/* loaded from: classes2.dex */
public final class C6525gr extends C6307al.AbstractC6309b {

    /* renamed from: a */
    final /* synthetic */ Context f24798a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6525gr(Context context) {
        this.f24798a = context;
    }

    @Override // com.xiaomi.push.C6307al.AbstractC6309b
    /* renamed from: b */
    public void mo26296b() {
        Object obj;
        ArrayList arrayList;
        List list;
        List list2;
        obj = C6523gq.f24789a;
        synchronized (obj) {
            list = C6523gq.f24791a;
            arrayList = new ArrayList(list);
            list2 = C6523gq.f24791a;
            list2.clear();
        }
        C6523gq.m1706b(this.f24798a, arrayList);
    }
}
