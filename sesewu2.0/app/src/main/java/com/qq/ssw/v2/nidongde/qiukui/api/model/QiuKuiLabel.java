package com.qq.ssw.v2.nidongde.qiukui.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiuKuiVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiLabel */
/* loaded from: classes.dex */
public final class QiuKuiLabel {
    private final String name;

    public QiuKuiLabel(String str) {
        C5964j.m2153e(str, "name");
        this.name = str;
    }

    public static /* synthetic */ QiuKuiLabel copy$default(QiuKuiLabel qiuKuiLabel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qiuKuiLabel.name;
        }
        return qiuKuiLabel.copy(str);
    }

    public final String component1() {
        return this.name;
    }

    public final QiuKuiLabel copy(String str) {
        C5964j.m2153e(str, "name");
        return new QiuKuiLabel(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiuKuiLabel) && C5964j.m2157a(this.name, ((QiuKuiLabel) obj).name);
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("QiuKuiLabel(name="), this.name, ')');
    }
}
