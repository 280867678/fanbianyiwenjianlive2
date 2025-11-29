package com.qq.ssw.v2.nidongde.yabo.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YaBoVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.api.model.YaBoVideosResponse */
/* loaded from: classes.dex */
public final class YaBoVideosResponse {
    private final int current_page;
    private final List<YaBoVideo> data;

    public YaBoVideosResponse(int i, List<YaBoVideo> list) {
        C5964j.m2153e(list, "data");
        this.current_page = i;
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YaBoVideosResponse copy$default(YaBoVideosResponse yaBoVideosResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = yaBoVideosResponse.current_page;
        }
        if ((i2 & 2) != 0) {
            list = yaBoVideosResponse.data;
        }
        return yaBoVideosResponse.copy(i, list);
    }

    public final int component1() {
        return this.current_page;
    }

    public final List<YaBoVideo> component2() {
        return this.data;
    }

    public final YaBoVideosResponse copy(int i, List<YaBoVideo> list) {
        C5964j.m2153e(list, "data");
        return new YaBoVideosResponse(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoVideosResponse)) {
            return false;
        }
        YaBoVideosResponse yaBoVideosResponse = (YaBoVideosResponse) obj;
        return this.current_page == yaBoVideosResponse.current_page && C5964j.m2157a(this.data, yaBoVideosResponse.data);
    }

    public final int getCurrent_page() {
        return this.current_page;
    }

    public final List<YaBoVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode() + (Integer.hashCode(this.current_page) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YaBoVideosResponse(current_page=");
        T.append(this.current_page);
        T.append(", data=");
        return outline.m3651O(T, this.data, ')');
    }
}
