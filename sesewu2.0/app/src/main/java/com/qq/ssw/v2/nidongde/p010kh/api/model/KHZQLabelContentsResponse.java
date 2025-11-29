package com.qq.ssw.v2.nidongde.p010kh.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHZQLabelContentsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHZQLabelContentsResponse */
/* loaded from: classes.dex */
public final class KHZQLabelContentsResponse {
    private final int current;
    private final int pages;
    private final List<KHZQLabelContent> records;
    private final int total;

    public KHZQLabelContentsResponse(int i, int i2, int i3, List<KHZQLabelContent> list) {
        C5964j.m2153e(list, "records");
        this.current = i;
        this.pages = i2;
        this.total = i3;
        this.records = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KHZQLabelContentsResponse copy$default(KHZQLabelContentsResponse kHZQLabelContentsResponse, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = kHZQLabelContentsResponse.current;
        }
        if ((i4 & 2) != 0) {
            i2 = kHZQLabelContentsResponse.pages;
        }
        if ((i4 & 4) != 0) {
            i3 = kHZQLabelContentsResponse.total;
        }
        if ((i4 & 8) != 0) {
            list = kHZQLabelContentsResponse.records;
        }
        return kHZQLabelContentsResponse.copy(i, i2, i3, list);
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

    public final List<KHZQLabelContent> component4() {
        return this.records;
    }

    public final KHZQLabelContentsResponse copy(int i, int i2, int i3, List<KHZQLabelContent> list) {
        C5964j.m2153e(list, "records");
        return new KHZQLabelContentsResponse(i, i2, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHZQLabelContentsResponse)) {
            return false;
        }
        KHZQLabelContentsResponse kHZQLabelContentsResponse = (KHZQLabelContentsResponse) obj;
        return this.current == kHZQLabelContentsResponse.current && this.pages == kHZQLabelContentsResponse.pages && this.total == kHZQLabelContentsResponse.total && C5964j.m2157a(this.records, kHZQLabelContentsResponse.records);
    }

    public final int getCurrent() {
        return this.current;
    }

    public final int getPages() {
        return this.pages;
    }

    public final List<KHZQLabelContent> getRecords() {
        return this.records;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return this.records.hashCode() + outline.m3637b(this.total, outline.m3637b(this.pages, Integer.hashCode(this.current) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHZQLabelContentsResponse(current=");
        T.append(this.current);
        T.append(", pages=");
        T.append(this.pages);
        T.append(", total=");
        T.append(this.total);
        T.append(", records=");
        return outline.m3651O(T, this.records, ')');
    }
}
