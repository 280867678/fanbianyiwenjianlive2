package com.seven.movie.pay.mvp.utils;

import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import java.util.Comparator;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCD-gFY-g implements Comparator {
    public static final /* synthetic */ -$$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCD-gFY-g INSTANCE = new -$$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCD-gFY-g();

    private /* synthetic */ -$$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCD-gFY-g() {
    }

    public final int compare(Object obj, Object obj2) {
        return (((WalletPayNewp) obj).getPrices().intValue() - ((WalletPayNewp) obj2).getPrices().intValue());
    }
}
