package com.amap.api.p215b.p222g;

import android.content.Context;
import com.amap.api.p215b.p216a.C2245ar;
import com.amap.api.p215b.p216a.C2324cn;
import com.amap.api.p215b.p216a.C2343i;
import com.amap.api.p215b.p216a.InputtipsSearchCore;
import com.amap.api.p215b.p223h.IInputtipsSearch;
import java.util.List;

/* renamed from: com.amap.api.b.g.a */
/* loaded from: classes.dex */
public final class Inputtips {

    /* renamed from: a */
    private IInputtipsSearch f11537a;

    /* compiled from: Inputtips.java */
    /* renamed from: com.amap.api.b.g.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2392a {
        /* renamed from: a */
        void mo4653a(List<Tip> list, int i);
    }

    public Inputtips(Context context, InputtipsQuery bVar) {
        this.f11537a = null;
        try {
            this.f11537a = (IInputtipsSearch) C2245ar.m13579a(context, C2324cn.m13322a(true), "com.amap.api.services.dynamic.InputtipsSearchWrapper", InputtipsSearchCore.class, new Class[]{Context.class, InputtipsQuery.class}, new Object[]{context, bVar});
        } catch (C2343i e) {
            e.printStackTrace();
        }
        if (this.f11537a == null) {
            try {
                this.f11537a = new InputtipsSearchCore(context, bVar);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m12984a(AbstractC2392a aVar) {
        IInputtipsSearch aVar2 = this.f11537a;
        if (aVar2 != null) {
            aVar2.mo12965a(aVar);
        }
    }

    /* renamed from: a */
    public void m12985a() {
        IInputtipsSearch aVar = this.f11537a;
        if (aVar != null) {
            aVar.mo12966a();
        }
    }
}
