package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class JCSkuPrice implements Serializable {

    /* renamed from: id */
    long f3971id;
    long max;
    long min;
    long price;

    public long getId() {
        return this.f3971id;
    }

    public void setId(long j) {
        this.f3971id = j;
    }

    public long getMin() {
        return this.min;
    }

    public void setMin(long j) {
        this.min = j;
    }

    public long getMax() {
        return this.max;
    }

    public void setMax(long j) {
        this.max = j;
    }

    public long getPrice() {
        return this.price;
    }

    public void setPrice(long j) {
        this.price = j;
    }
}
