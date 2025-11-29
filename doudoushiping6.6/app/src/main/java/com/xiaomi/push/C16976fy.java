package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.C17095q;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.fy */
/* loaded from: classes3.dex */
public final class C16976fy extends C17095q.AbstractC17097b {

    /* renamed from: a */
    final /* synthetic */ Context f53444a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16976fy(Context context) {
        this.f53444a = context;
    }

    @Override // com.xiaomi.push.C17095q.AbstractC17097b
    /* renamed from: b */
    public void mo19434b() {
        Object obj;
        ArrayList arrayList;
        List list;
        List list2;
        obj = C16974fx.f53434d;
        synchronized (obj) {
            list = C16974fx.f53435e;
            arrayList = new ArrayList(list);
            list2 = C16974fx.f53435e;
            list2.clear();
        }
        C16974fx.m20469b(this.f53444a, arrayList);
    }
}
