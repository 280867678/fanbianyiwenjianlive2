package com.qq.ssw.v2.nidongde.p010kh.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHZQLabelsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHZQLabelsResponse */
/* loaded from: classes.dex */
public final class KHZQLabelsResponse {
    private final int current;
    private final int pages;
    private final List<KHZQLabel> records;
    private final int total;

    public KHZQLabelsResponse(int i, int i2, int i3, List<KHZQLabel> list) {
        C5964j.m2153e(list, "records");
        this.current = i;
        this.pages = i2;
        this.total = i3;
        this.records = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KHZQLabelsResponse copy$default(KHZQLabelsResponse kHZQLabelsResponse, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = kHZQLabelsResponse.current;
        }
        if ((i4 & 2) != 0) {
            i2 = kHZQLabelsResponse.pages;
        }
        if ((i4 & 4) != 0) {
            i3 = kHZQLabelsResponse.total;
        }
        if ((i4 & 8) != 0) {
            list = kHZQLabelsResponse.records;
        }
        return kHZQLabelsResponse.copy(i, i2, i3, list);
    }

    public final int component1() {
        return this.current;
    }

    public final int component2() {
        return this.pages;
    }

    public final int component3() {
        return this.total;
    }

    public final List<KHZQLabel> component4() {
        return this.records;
    }

    public final KHZQLabelsResponse copy(int i, int i2, int i3, List<KHZQLabel> list) {
        C5964j.m2153e(list, "records");
        return new KHZQLabelsResponse(i, i2, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHZQLabelsResponse)) {
            return false;
        }
        KHZQLabelsResponse kHZQLabelsResponse = (KHZQLabelsResponse) obj;
        return this.current == kHZQLabelsResponse.current && this.pages == kHZQLabelsResponse.pages && this.total == kHZQLabelsResponse.total && C5964j.m2157a(this.records, kHZQLabelsResponse.records);
    }

    public final int getCurrent() {
        return this.current;
    }

    public final int getPages() {
        return this.pages;
    }

    public final List<KHZQLabel> getRecords() {
        return this.records;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return this.records.hashCode() + outline.m3637b(this.total, outline.m3637b(this.pages, Integer.hashCode(this.current) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHZQLabelsResponse(current=");
        T.append(this.current);
        T.append(", pages=");
        T.append(this.pages);
        T.append(", total=");
        T.append(this.total);
        T.append(", records=");
        return outline.m3651O(T, this.records, ')');
    }
}
