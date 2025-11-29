package com.tencent.liteav.p358b;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.Log;
import com.tencent.liteav.basic.p363e.C12416a;
import com.tencent.liteav.basic.p366h.C12457a;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p381l.C12820a;
import java.util.List;

@TargetApi(17)
/* renamed from: com.tencent.liteav.b.e */
/* loaded from: classes5.dex */
public class C12384e {

    /* renamed from: a */
    private C12820a f42235a;

    /* renamed from: b */
    private List<C12757a.C12758a> f42236b;

    /* renamed from: c */
    private int f42237c;

    /* renamed from: d */
    private int f42238d;

    public C12384e(Context context) {
        this.f42235a = new C12820a(context);
    }

    /* renamed from: a */
    public void m30251a(List<C12757a.C12758a> list, int i, int i2) {
        this.f42236b = list;
        this.f42237c = i;
        this.f42238d = i2;
    }

    /* renamed from: a */
    public int m30252a(int i, int i2, C12586e eVar, C12586e eVar2) {
        if (this.f42236b.size() < 2) {
            Log.w("TXCombineProcess", "join picture must has two TXAbsoluteRect!!!");
            return -1;
        }
        C12757a.C12758a aVar = this.f42236b.get(0);
        C12457a aVar2 = new C12457a();
        aVar2.f42713a = i;
        aVar2.f42714b = 0;
        aVar2.f42715c = aVar.f44351c;
        aVar2.f42716d = aVar.f44352d;
        aVar2.f42718f = new C12416a(0, 0, aVar.f44351c, aVar.f44352d);
        aVar2.f42719g = new C12416a(aVar.f44349a, aVar.f44350b, aVar.f44351c, aVar.f44352d);
        C12757a.C12758a aVar3 = this.f42236b.get(1);
        C12457a aVar4 = new C12457a();
        aVar4.f42713a = i2;
        aVar4.f42714b = 0;
        aVar4.f42715c = aVar3.f44351c;
        aVar4.f42716d = aVar3.f44352d;
        aVar4.f42718f = new C12416a(0, 0, aVar3.f44351c, aVar3.f44352d);
        aVar4.f42719g = new C12416a(aVar3.f44349a, aVar3.f44350b, aVar3.f44351c, aVar3.f44352d);
        C12457a[] aVarArr = {aVar2, aVar4};
        this.f42235a.m28287a(this.f42237c, this.f42238d);
        this.f42235a.m28279b(this.f42237c, this.f42238d);
        return this.f42235a.m28281a(aVarArr, 0);
    }

    /* renamed from: a */
    public void m30253a() {
        C12820a aVar = this.f42235a;
        if (aVar != null) {
            aVar.m28288a();
        }
    }
}
