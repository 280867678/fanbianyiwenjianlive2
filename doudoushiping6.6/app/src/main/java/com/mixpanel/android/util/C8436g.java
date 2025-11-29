package com.mixpanel.android.util;

import android.os.Build;
import android.util.Pair;

/* renamed from: com.mixpanel.android.util.g */
/* loaded from: classes3.dex */
public class C8436g<F, S> extends Pair<F, S> {
    public C8436g(F f, S s) {
        super(f, s);
    }

    @Override // android.util.Pair
    public boolean equals(Object obj) {
        if (Build.VERSION.SDK_INT > 16) {
            return super.equals(obj);
        }
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        if (pair.first == this.first || (pair.first != null && pair.first.equals(this.first))) {
            return pair.second == this.second || (pair.second != null && pair.second.equals(this.second));
        }
        return false;
    }

    @Override // android.util.Pair
    public int hashCode() {
        if (Build.VERSION.SDK_INT > 16) {
            return super.hashCode();
        }
        int i = 0;
        int hashCode = this.first == null ? 0 : this.first.hashCode();
        if (this.second != null) {
            i = this.second.hashCode();
        }
        return hashCode ^ i;
    }
}
