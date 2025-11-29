package com.qq.ssw.v2.nidongde.qiukui.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiuKuiResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiResponse */
/* loaded from: classes.dex */
public final class QiuKuiResponse<T> {
    private final int code;
    private final String msg;
    private final T rescont;

    public QiuKuiResponse(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        this.code = i;
        this.msg = str;
        this.rescont = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiuKuiResponse copy$default(QiuKuiResponse qiuKuiResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = qiuKuiResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = qiuKuiResponse.msg;
        }
        if ((i2 & 4) != 0) {
            obj = qiuKuiResponse.rescont;
        }
        return qiuKuiResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.msg;
    }

    public final T component3() {
        return this.rescont;
    }

    public final QiuKuiResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        return new QiuKuiResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiuKuiResponse)) {
            return false;
        }
        QiuKuiResponse qiuKuiResponse = (QiuKuiResponse) obj;
        return this.code == qiuKuiResponse.code && C5964j.m2157a(this.msg, qiuKuiResponse.msg) && C5964j.m2157a(this.rescont, qiuKuiResponse.rescont);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final T getRescont() {
        return this.rescont;
    }

    public int hashCode() {
        int S = outline.m3647S(this.msg, Integer.hashCode(this.code) * 31, 31);
        T t = this.rescont;
        return S + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QiuKuiResponse(code=");
        T.append(this.code);
        T.append(", msg=");
        T.append(this.msg);
        T.append(", rescont=");
        return outline.m3655K(T, this.rescont, ')');
    }
}
