package com.google.android.gms.internal;

import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.analytics.zzh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class zzapj extends zzh<zzapj> {
    private ProductAction zzdpc;
    private final Map<String, List<Product>> zzdpd = new HashMap();
    private final List<Promotion> zzdpe = new ArrayList();
    private final List<Product> zzdpf = new ArrayList();

    public final String toString() {
        HashMap hashMap = new HashMap();
        if (!this.zzdpf.isEmpty()) {
            hashMap.put("products", this.zzdpf);
        }
        if (!this.zzdpe.isEmpty()) {
            hashMap.put("promotions", this.zzdpe);
        }
        if (!this.zzdpd.isEmpty()) {
            hashMap.put("impressions", this.zzdpd);
        }
        hashMap.put("productAction", this.zzdpc);
        return zzl(hashMap);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.analytics.zzh] */
    @Override // com.google.android.gms.analytics.zzh
    public final /* synthetic */ void zzb(zzapj zzapj) {
        zzapj zzapj2 = zzapj;
        zzapj2.zzdpf.addAll(this.zzdpf);
        zzapj2.zzdpe.addAll(this.zzdpe);
        for (Map.Entry<String, List<Product>> entry : this.zzdpd.entrySet()) {
            String key = entry.getKey();
            for (Product product : entry.getValue()) {
                if (product != null) {
                    String str = key == null ? "" : key;
                    if (!zzapj2.zzdpd.containsKey(str)) {
                        zzapj2.zzdpd.put(str, new ArrayList());
                    }
                    zzapj2.zzdpd.get(str).add(product);
                }
            }
        }
        ProductAction productAction = this.zzdpc;
        if (productAction != null) {
            zzapj2.zzdpc = productAction;
        }
    }

    public final ProductAction zzvu() {
        return this.zzdpc;
    }

    public final List<Product> zzvv() {
        return Collections.unmodifiableList(this.zzdpf);
    }

    public final Map<String, List<Product>> zzvw() {
        return this.zzdpd;
    }

    public final List<Promotion> zzvx() {
        return Collections.unmodifiableList(this.zzdpe);
    }
}
