package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.d;
import com.google.android.gms.common.e;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private final SparseIntArray f6030a;

    /* renamed from: b  reason: collision with root package name */
    private e f6031b;

    public o() {
        this(d.a());
    }

    public int a(@NonNull Context context, @NonNull a.f fVar) {
        a0.a(context);
        a0.a(fVar);
        if (!fVar.g()) {
            return 0;
        }
        int h = fVar.h();
        int i = this.f6030a.get(h, -1);
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        while (true) {
            if (i2 < this.f6030a.size()) {
                int keyAt = this.f6030a.keyAt(i2);
                if (keyAt > h && this.f6030a.get(keyAt) == 0) {
                    i = 0;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        if (i == -1) {
            i = this.f6031b.a(context, h);
        }
        this.f6030a.put(h, i);
        return i;
    }

    public o(@NonNull e eVar) {
        this.f6030a = new SparseIntArray();
        a0.a(eVar);
        this.f6031b = eVar;
    }

    public void a() {
        this.f6030a.clear();
    }
}
