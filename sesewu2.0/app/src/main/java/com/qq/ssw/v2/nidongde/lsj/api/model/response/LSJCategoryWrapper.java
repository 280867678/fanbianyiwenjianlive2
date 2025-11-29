package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJCategoryWrapper.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCategoryWrapper */
/* loaded from: classes.dex */
public final class LSJCategoryWrapper {
    private final String requestParam;
    private final String title;

    public LSJCategoryWrapper(String str, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "requestParam");
        this.title = str;
        this.requestParam = str2;
    }

    public static /* synthetic */ LSJCategoryWrapper copy$default(LSJCategoryWrapper lSJCategoryWrapper, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJCategoryWrapper.title;
        }
        if ((i & 2) != 0) {
            str2 = lSJCategoryWrapper.requestParam;
        }
        return lSJCategoryWrapper.copy(str, str2);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.requestParam;
    }

    public final LSJCategoryWrapper copy(String str, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "requestParam");
        return new LSJCategoryWrapper(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJCategoryWrapper)) {
            return false;
        }
        LSJCategoryWrapper lSJCategoryWrapper = (LSJCategoryWrapper) obj;
        return C5964j.m2157a(this.title, lSJCategoryWrapper.title) && C5964j.m2157a(this.requestParam, lSJCategoryWrapper.requestParam);
    }

    public final String getRequestParam() {
        return this.requestParam;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.requestParam.hashCode() + (this.title.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJCategoryWrapper(title=");
        T.append(this.title);
        T.append(", requestParam=");
        return outline.m3654L(T, this.requestParam, ')');
    }
}
