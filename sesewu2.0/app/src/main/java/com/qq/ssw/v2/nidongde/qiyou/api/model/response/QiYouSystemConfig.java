package com.qq.ssw.v2.nidongde.qiyou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiYouSystemConfig.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouSystemConfig */
/* loaded from: classes.dex */
public final class QiYouSystemConfig {
    private final List<QiYouNavInfo> nav_list;

    public QiYouSystemConfig(List<QiYouNavInfo> list) {
        C5964j.m2153e(list, "nav_list");
        this.nav_list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiYouSystemConfig copy$default(QiYouSystemConfig qiYouSystemConfig, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = qiYouSystemConfig.nav_list;
        }
        return qiYouSystemConfig.copy(list);
    }

    public final List<QiYouNavInfo> component1() {
        return this.nav_list;
    }

    public final QiYouSystemConfig copy(List<QiYouNavInfo> list) {
        C5964j.m2153e(list, "nav_list");
        return new QiYouSystemConfig(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiYouSystemConfig) && C5964j.m2157a(this.nav_list, ((QiYouSystemConfig) obj).nav_list);
    }

    public final List<QiYouNavInfo> getNav_list() {
        return this.nav_list;
    }

    public int hashCode() {
        return this.nav_list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("QiYouSystemConfig(nav_list="), this.nav_list, ')');
    }
}
