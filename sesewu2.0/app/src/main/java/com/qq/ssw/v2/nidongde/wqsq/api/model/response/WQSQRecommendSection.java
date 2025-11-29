package com.qq.ssw.v2.nidongde.wqsq.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WQSQRecommendResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQRecommendSection */
/* loaded from: classes.dex */
public final class WQSQRecommendSection {
    private final int category_id;
    private final List<WQSQVideo> list;
    private final String name;
    private final int type;

    public WQSQRecommendSection(List<WQSQVideo> list, String str, int i, int i2) {
        C5964j.m2153e(str, "name");
        this.list = list;
        this.name = str;
        this.type = i;
        this.category_id = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WQSQRecommendSection copy$default(WQSQRecommendSection wQSQRecommendSection, List list, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = wQSQRecommendSection.list;
        }
        if ((i3 & 2) != 0) {
            str = wQSQRecommendSection.name;
        }
        if ((i3 & 4) != 0) {
            i = wQSQRecommendSection.type;
        }
        if ((i3 & 8) != 0) {
            i2 = wQSQRecommendSection.category_id;
        }
        return wQSQRecommendSection.copy(list, str, i, i2);
    }

    public final List<WQSQVideo> component1() {
        return this.list;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.type;
    }

    public final int component4() {
        return this.category_id;
    }

    public final WQSQRecommendSection copy(List<WQSQVideo> list, String str, int i, int i2) {
        C5964j.m2153e(str, "name");
        return new WQSQRecommendSection(list, str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQRecommendSection)) {
            return false;
        }
        WQSQRecommendSection wQSQRecommendSection = (WQSQRecommendSection) obj;
        return C5964j.m2157a(this.list, wQSQRecommendSection.list) && C5964j.m2157a(this.name, wQSQRecommendSection.name) && this.type == wQSQRecommendSection.type && this.category_id == wQSQRecommendSection.category_id;
    }

    public final int getCategory_id() {
        return this.category_id;
    }

    public final List<WQSQVideo> getList() {
        return this.list;
    }

    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        List<WQSQVideo> list = this.list;
        return Integer.hashCode(this.category_id) + outline.m3637b(this.type, outline.m3647S(this.name, (list == null ? 0 : list.hashCode()) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WQSQRecommendSection(list=");
        T.append(this.list);
        T.append(", name=");
        T.append(this.name);
        T.append(", type=");
        T.append(this.type);
        T.append(", category_id=");
        return outline.m3658H(T, this.category_id, ')');
    }
}
