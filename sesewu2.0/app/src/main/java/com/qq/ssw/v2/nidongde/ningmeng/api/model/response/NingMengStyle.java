package com.qq.ssw.v2.nidongde.ningmeng.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NingMengStyle.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengStyle */
/* loaded from: classes.dex */
public final class NingMengStyle {
    private final List<NingMengLabel> vlList;
    private final int vltId;
    private final String vltName;

    public NingMengStyle(List<NingMengLabel> list, int i, String str) {
        C5964j.m2153e(list, "vlList");
        C5964j.m2153e(str, "vltName");
        this.vlList = list;
        this.vltId = i;
        this.vltName = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NingMengStyle copy$default(NingMengStyle ningMengStyle, List list, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = ningMengStyle.vlList;
        }
        if ((i2 & 2) != 0) {
            i = ningMengStyle.vltId;
        }
        if ((i2 & 4) != 0) {
            str = ningMengStyle.vltName;
        }
        return ningMengStyle.copy(list, i, str);
    }

    public final List<NingMengLabel> component1() {
        return this.vlList;
    }

    public final int component2() {
        return this.vltId;
    }

    public final String component3() {
        return this.vltName;
    }

    public final NingMengStyle copy(List<NingMengLabel> list, int i, String str) {
        C5964j.m2153e(list, "vlList");
        C5964j.m2153e(str, "vltName");
        return new NingMengStyle(list, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NingMengStyle)) {
            return false;
        }
        NingMengStyle ningMengStyle = (NingMengStyle) obj;
        return C5964j.m2157a(this.vlList, ningMengStyle.vlList) && this.vltId == ningMengStyle.vltId && C5964j.m2157a(this.vltName, ningMengStyle.vltName);
    }

    public final List<NingMengLabel> getVlList() {
        return this.vlList;
    }

    public final int getVltId() {
        return this.vltId;
    }

    public final String getVltName() {
        return this.vltName;
    }

    public int hashCode() {
        return this.vltName.hashCode() + outline.m3637b(this.vltId, this.vlList.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NingMengStyle(vlList=");
        T.append(this.vlList);
        T.append(", vltId=");
        T.append(this.vltId);
        T.append(", vltName=");
        return outline.m3654L(T, this.vltName, ')');
    }
}
