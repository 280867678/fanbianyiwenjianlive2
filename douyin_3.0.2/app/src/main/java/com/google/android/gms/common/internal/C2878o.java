package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.C2752d;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.api.C2554a;

/* renamed from: com.google.android.gms.common.internal.o */
/* loaded from: classes.dex */
public class C2878o {

    /* renamed from: a */
    private final SparseIntArray f19585a;

    /* renamed from: b */
    private C2772e f19586b;

    public C2878o() {
        this(C2752d.m19299a());
    }

    public C2878o(@NonNull C2772e eVar) {
        this.f19585a = new SparseIntArray();
        C2793aa.m19050a(eVar);
        this.f19586b = eVar;
    }

    /* renamed from: a */
    public int m18838a(@NonNull Context context, @NonNull C2554a.AbstractC2566f fVar) {
        C2793aa.m19050a(context);
        C2793aa.m19050a(fVar);
        if (!fVar.m19844f()) {
            return 0;
        }
        int l = fVar.mo15637l();
        int i = this.f19585a.get(l, -1);
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        while (true) {
            if (i2 < this.f19585a.size()) {
                int keyAt = this.f19585a.keyAt(i2);
                if (keyAt > l && this.f19585a.get(keyAt) == 0) {
                    i = 0;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        if (i == -1) {
            i = this.f19586b.mo19190b(context, l);
        }
        this.f19585a.put(l, i);
        return i;
    }

    /* renamed from: a */
    public void m18839a() {
        this.f19585a.clear();
    }
}
