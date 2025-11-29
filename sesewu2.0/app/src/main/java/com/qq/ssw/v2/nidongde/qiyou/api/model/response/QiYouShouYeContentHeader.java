package com.qq.ssw.v2.nidongde.qiyou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiYouShouYeContentResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentHeader */
/* loaded from: classes.dex */
public final class QiYouShouYeContentHeader {
    private final String title;
    private final int type;

    public QiYouShouYeContentHeader(String str, int i) {
        C5964j.m2153e(str, "title");
        this.title = str;
        this.type = i;
    }

    public static /* synthetic */ QiYouShouYeContentHeader copy$default(QiYouShouYeContentHeader qiYouShouYeContentHeader, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = qiYouShouYeContentHeader.title;
        }
        if ((i2 & 2) != 0) {
            i = qiYouShouYeContentHeader.type;
        }
        return qiYouShouYeContentHeader.copy(str, i);
    }

    public final String component1() {
        return this.title;
    }

    public final int component2() {
        return this.type;
    }

    public final QiYouShouYeContentHeader copy(String str, int i) {
        C5964j.m2153e(str, "title");
        return new QiYouShouYeContentHeader(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiYouShouYeContentHeader)) {
            return false;
        }
        QiYouShouYeContentHeader qiYouShouYeContentHeader = (QiYouShouYeContentHeader) obj;
        return C5964j.m2157a(this.title, qiYouShouYeContentHeader.title) && this.type == qiYouShouYeContentHeader.type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.type) + (this.title.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QiYouShouYeContentHeader(title=");
        T.append(this.title);
        T.append(", type=");
        return outline.m3658H(T, this.type, ')');
    }
}
