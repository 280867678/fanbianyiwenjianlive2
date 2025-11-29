package android.support.p019v4.util;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.alipay.sdk.util.C2794j;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: android.support.v4.util.Pair */
/* loaded from: classes3.dex */
public class Pair<F, S> {
    @AbstractC0209ag
    public final F first;
    @AbstractC0209ag
    public final S second;

    public Pair(@AbstractC0209ag F f, @AbstractC0209ag S s) {
        this.first = f;
        this.second = s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return ObjectsCompat.equals(pair.first, this.first) && ObjectsCompat.equals(pair.second, this.second);
    }

    public int hashCode() {
        F f = this.first;
        int i = 0;
        int hashCode = f == null ? 0 : f.hashCode();
        S s = this.second;
        if (s != null) {
            i = s.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.first) + ConstantUtils.PLACEHOLDER_STR_ONE + String.valueOf(this.second) + C2794j.f5766d;
    }

    @AbstractC0208af
    public static <A, B> Pair<A, B> create(@AbstractC0209ag A a, @AbstractC0209ag B b) {
        return new Pair<>(a, b);
    }
}
