package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.C3115d;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.api.C2917a;

/* renamed from: com.google.android.gms.common.internal.o */
/* loaded from: classes.dex */
public class C3241o {

    /* renamed from: a */
    private final SparseIntArray f21611a;

    /* renamed from: b */
    private C3135e f21612b;

    public C3241o() {
        this(C3115d.m21884a());
    }

    public C3241o(@NonNull C3135e eVar) {
        this.f21611a = new SparseIntArray();
        C3156aa.m21635a(eVar);
        this.f21612b = eVar;
    }

    /* renamed from: a */
    public int m21423a(@NonNull Context context, @NonNull C2917a.AbstractC2929f fVar) {
        C3156aa.m21635a(context);
        C3156aa.m21635a(fVar);
        if (!fVar.m22429f()) {
            return 0;
        }
        int l = fVar.mo18222l();
        int i = this.f21611a.get(l, -1);
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        while (true) {
            if (i2 < this.f21611a.size()) {
                int keyAt = this.f21611a.keyAt(i2);
                if (keyAt > l && this.f21611a.get(keyAt) == 0) {
                    i = 0;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        if (i == -1) {
            i = this.f21612b.mo21775b(context, l);
        }
        this.f21611a.put(l, i);
        return i;
    }

    /* renamed from: a */
    public void m21424a() {
        this.f21611a.clear();
    }
}
