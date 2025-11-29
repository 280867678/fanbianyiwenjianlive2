package com.qq.ssw.v2.nidongde.qiukui.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiuKuiHotWordResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiHotWordResponse */
/* loaded from: classes.dex */
public final class QiuKuiHotWordResponse {
    private final List<String> lists;
    private final String title;

    public QiuKuiHotWordResponse(String str, List<String> list) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(list, "lists");
        this.title = str;
        this.lists = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiuKuiHotWordResponse copy$default(QiuKuiHotWordResponse qiuKuiHotWordResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qiuKuiHotWordResponse.title;
        }
        if ((i & 2) != 0) {
            list = qiuKuiHotWordResponse.lists;
        }
        return qiuKuiHotWordResponse.copy(str, list);
    }

    public final String component1() {
        return this.title;
    }

    public final List<String> component2() {
        return this.lists;
    }

    public final QiuKuiHotWordResponse copy(String str, List<String> list) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(list, "lists");
        return new QiuKuiHotWordResponse(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiuKuiHotWordResponse)) {
            return false;
        }
        QiuKuiHotWordResponse qiuKuiHotWordResponse = (QiuKuiHotWordResponse) obj;
        return C5964j.m2157a(this.title, qiuKuiHotWordResponse.title) && C5964j.m2157a(this.lists, qiuKuiHotWordResponse.lists);
    }

    public final List<String> getLists() {
        return this.lists;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.lists.hashCode() + (this.title.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QiuKuiHotWordResponse(title=");
        T.append(this.title);
        T.append(", lists=");
        return outline.m3651O(T, this.lists, ')');
    }
}
