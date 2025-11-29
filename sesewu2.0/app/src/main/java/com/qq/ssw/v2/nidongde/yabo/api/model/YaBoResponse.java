package com.qq.ssw.v2.nidongde.yabo.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YaBoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.api.model.YaBoResponse */
/* loaded from: classes.dex */
public final class YaBoResponse<T> {
    private final T result;
    private final int status;

    public YaBoResponse(int i, T t) {
        this.status = i;
        this.result = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YaBoResponse copy$default(YaBoResponse yaBoResponse, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = yaBoResponse.status;
        }
        if ((i2 & 2) != 0) {
            obj = yaBoResponse.result;
        }
        return yaBoResponse.copy(i, obj);
    }

    public final int component1() {
        return this.status;
    }

    public final T component2() {
        return this.result;
    }

    public final YaBoResponse<T> copy(int i, T t) {
        return new YaBoResponse<>(i, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoResponse)) {
            return false;
        }
        YaBoResponse yaBoResponse = (YaBoResponse) obj;
        return this.status == yaBoResponse.status && C5964j.m2157a(this.result, yaBoResponse.result);
    }

    public final T getResult() {
        return this.result;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.status) * 31;
        T t = this.result;
        return hashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YaBoResponse(status=");
        T.append(this.status);
        T.append(", result=");
        return outline.m3655K(T, this.result, ')');
    }
}
