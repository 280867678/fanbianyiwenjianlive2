package com.google.android.gms.internal;

import java.util.Arrays;
import java.util.Stack;

public final class zzfhs {
    private final Stack<zzfes> zzpjm;

    private zzfhs() {
        this.zzpjm = new Stack<>();
    }

    private final void zzba(zzfes zzfes) {
        while (!zzfes.zzcvo()) {
            if (zzfes instanceof zzfhq) {
                zzfhq zzfhq = (zzfhq) zzfes;
                zzba(zzfhq.zzpji);
                zzfes = zzfhq.zzpjj;
            } else {
                String valueOf = String.valueOf(zzfes.getClass());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 49);
                sb.append("Has a new type of ByteString been created? Found ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        int zzlz = zzlz(zzfes.size());
        int i = zzfhq.zzpjg[zzlz + 1];
        if (this.zzpjm.isEmpty() || this.zzpjm.peek().size() >= i) {
            this.zzpjm.push(zzfes);
            return;
        }
        int i2 = zzfhq.zzpjg[zzlz];
        zzfes pop = this.zzpjm.pop();
        while (!this.zzpjm.isEmpty() && this.zzpjm.peek().size() < i2) {
            pop = new zzfhq(this.zzpjm.pop(), pop);
        }
        zzfhq zzfhq2 = new zzfhq(pop, zzfes);
        while (!this.zzpjm.isEmpty()) {
            if (this.zzpjm.peek().size() >= zzfhq.zzpjg[zzlz(zzfhq2.size()) + 1]) {
                break;
            }
            zzfhq2 = new zzfhq(this.zzpjm.pop(), zzfhq2);
        }
        this.zzpjm.push(zzfhq2);
    }

    /* access modifiers changed from: public */
    private final zzfes zzc(zzfes zzfes, zzfes zzfes2) {
        zzba(zzfes);
        zzba(zzfes2);
        zzfes pop = this.zzpjm.pop();
        while (!this.zzpjm.isEmpty()) {
            pop = new zzfhq(this.zzpjm.pop(), pop);
        }
        return pop;
    }

    private static int zzlz(int i) {
        int binarySearch = Arrays.binarySearch(zzfhq.zzpjg, i);
        return binarySearch < 0 ? (-(binarySearch + 1)) - 1 : binarySearch;
    }
}
