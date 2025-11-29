package com.qq.ssw.v2.nidongde.qiyou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiYouShouYeContentResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentResponse */
/* loaded from: classes.dex */
public final class QiYouShouYeContentResponse {
    private final QiYouShouYeContentHeader header;

    /* renamed from: id */
    private final int f2918id;
    private final List<QiYouVideo> items;
    private final String type;

    public QiYouShouYeContentResponse(int i, String str, QiYouShouYeContentHeader qiYouShouYeContentHeader, List<QiYouVideo> list) {
        C5964j.m2153e(str, "type");
        C5964j.m2153e(list, "items");
        this.f2918id = i;
        this.type = str;
        this.header = qiYouShouYeContentHeader;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiYouShouYeContentResponse copy$default(QiYouShouYeContentResponse qiYouShouYeContentResponse, int i, String str, QiYouShouYeContentHeader qiYouShouYeContentHeader, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = qiYouShouYeContentResponse.f2918id;
        }
        if ((i2 & 2) != 0) {
            str = qiYouShouYeContentResponse.type;
        }
        if ((i2 & 4) != 0) {
            qiYouShouYeContentHeader = qiYouShouYeContentResponse.header;
        }
        if ((i2 & 8) != 0) {
            list = qiYouShouYeContentResponse.items;
        }
        return qiYouShouYeContentResponse.copy(i, str, qiYouShouYeContentHeader, list);
    }

    public final int component1() {
        return this.f2918id;
    }

    public final String component2() {
        return this.type;
    }

    public final QiYouShouYeContentHeader component3() {
        return this.header;
    }

    public final List<QiYouVideo> component4() {
        return this.items;
    }

    public final QiYouShouYeContentResponse copy(int i, String str, QiYouShouYeContentHeader qiYouShouYeContentHeader, List<QiYouVideo> list) {
        C5964j.m2153e(str, "type");
        C5964j.m2153e(list, "items");
        return new QiYouShouYeContentResponse(i, str, qiYouShouYeContentHeader, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiYouShouYeContentResponse)) {
            return false;
        }
        QiYouShouYeContentResponse qiYouShouYeContentResponse = (QiYouShouYeContentResponse) obj;
        return this.f2918id == qiYouShouYeContentResponse.f2918id && C5964j.m2157a(this.type, qiYouShouYeContentResponse.type) && C5964j.m2157a(this.header, qiYouShouYeContentResponse.header) && C5964j.m2157a(this.items, qiYouShouYeContentResponse.items);
    }

    public final QiYouShouYeContentHeader getHeader() {
        return this.header;
    }

    public final int getId() {
        return this.f2918id;
    }

    public final List<QiYouVideo> getItems() {
        return this.items;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int S = outline.m3647S(this.type, Integer.hashCode(this.f2918id) * 31, 31);
        QiYouShouYeContentHeader qiYouShouYeContentHeader = this.header;
        return this.items.hashCode() + ((S + (qiYouShouYeContentHeader == null ? 0 : qiYouShouYeContentHeader.hashCode())) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QiYouShouYeContentResponse(id=");
        T.append(this.f2918id);
        T.append(", type=");
        T.append(this.type);
        T.append(", header=");
        T.append(this.header);
        T.append(", items=");
        return outline.m3651O(T, this.items, ')');
    }
}
