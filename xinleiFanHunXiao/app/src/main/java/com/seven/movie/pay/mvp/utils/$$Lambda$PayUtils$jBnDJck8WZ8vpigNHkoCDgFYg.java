package com.seven.movie.pay.mvp.utils;

import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: com.seven.movie.pay.mvp.utils.-$$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCD-gFY-g  reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class $$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCDgFYg implements Comparator {
    public static final /* synthetic */ $$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCDgFYg INSTANCE = new $$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCDgFYg();

    private /* synthetic */ $$Lambda$PayUtils$jBnDJck8WZ8vpigNHkoCDgFYg() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return PayUtils.lambda$handleWalletPayData$0((WalletPayNewp) obj, (WalletPayNewp) obj2);
    }
}
