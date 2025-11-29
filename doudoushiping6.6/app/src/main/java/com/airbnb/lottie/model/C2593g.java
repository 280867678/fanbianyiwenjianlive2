package com.airbnb.lottie.model;

import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;
import android.support.p019v4.util.Pair;
import com.alipay.sdk.util.C2794j;
import com.tomatolive.library.utils.ConstantUtils;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: com.airbnb.lottie.model.g */
/* loaded from: classes2.dex */
public class C2593g<T> {
    @AbstractC0209ag

    /* renamed from: a */
    T f5049a;
    @AbstractC0209ag

    /* renamed from: b */
    T f5050b;

    /* renamed from: a */
    public void m67261a(T t, T t2) {
        this.f5049a = t;
        this.f5050b = t2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return m67260b(pair.first, this.f5049a) && m67260b(pair.second, this.f5050b);
    }

    /* renamed from: b */
    private static boolean m67260b(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public int hashCode() {
        T t = this.f5049a;
        int i = 0;
        int hashCode = t == null ? 0 : t.hashCode();
        T t2 = this.f5050b;
        if (t2 != null) {
            i = t2.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f5049a) + ConstantUtils.PLACEHOLDER_STR_ONE + String.valueOf(this.f5050b) + C2794j.f5766d;
    }
}
