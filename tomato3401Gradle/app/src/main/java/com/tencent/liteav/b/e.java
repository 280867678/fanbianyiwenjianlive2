package com.tencent.liteav.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.Log;
import com.tencent.liteav.i.a;
import com.tencent.liteav.l.a;
import java.util.List;

/* compiled from: TXCombineProcess.java */
@TargetApi(17)
/* loaded from: classes3.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private a f757a;

    /* renamed from: b  reason: collision with root package name */
    private List<a.C0083a> f758b;
    private int c;
    private int d;

    public e(Context context) {
        this.f757a = new com.tencent.liteav.l.a(context);
    }

    public void a(List<a.C0083a> list, int i, int i2) {
        this.f758b = list;
        this.c = i;
        this.d = i2;
    }

    public int a(int i, int i2, com.tencent.liteav.d.e eVar, com.tencent.liteav.d.e eVar2) {
        if (this.f758b.size() < 2) {
            Log.w("TXCombineProcess", "join picture must has two TXAbsoluteRect!!!");
            return -1;
        }
        a.C0083a aVar = this.f758b.get(0);
        com.tencent.liteav.basic.h.a aVar2 = new com.tencent.liteav.basic.h.a();
        aVar2.f856a = i;
        aVar2.f857b = 0;
        int i3 = aVar.c;
        aVar2.c = i3;
        int i4 = aVar.d;
        aVar2.d = i4;
        aVar2.f = new com.tencent.liteav.basic.e.a(0, 0, i3, i4);
        aVar2.g = new com.tencent.liteav.basic.e.a(aVar.f1201a, aVar.f1202b, aVar.c, aVar.d);
        a.C0083a aVar3 = this.f758b.get(1);
        com.tencent.liteav.basic.h.a aVar4 = new com.tencent.liteav.basic.h.a();
        aVar4.f856a = i2;
        aVar4.f857b = 0;
        int i5 = aVar3.c;
        aVar4.c = i5;
        int i6 = aVar3.d;
        aVar4.d = i6;
        aVar4.f = new com.tencent.liteav.basic.e.a(0, 0, i5, i6);
        aVar4.g = new com.tencent.liteav.basic.e.a(aVar3.f1201a, aVar3.f1202b, aVar3.c, aVar3.d);
        com.tencent.liteav.basic.h.a[] aVarArr = {aVar2, aVar4};
        this.f757a.a(this.c, this.d);
        this.f757a.b(this.c, this.d);
        return this.f757a.a(aVarArr, 0);
    }

    public void a() {
        com.tencent.liteav.l.a aVar = this.f757a;
        if (aVar != null) {
            aVar.a();
        }
    }
}
