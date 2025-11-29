package com.qq.ssw.v2.nidongde.ningmeng.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: NMAutoRegisterModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMAutoRegisterModel */
/* loaded from: classes.dex */
public final class NMAutoRegisterModel {
    private final int lastLoginOutTime;
    private final String macAddr;

    public NMAutoRegisterModel(int i, String str) {
        C5964j.m2153e(str, "macAddr");
        this.lastLoginOutTime = i;
        this.macAddr = str;
    }

    public static /* synthetic */ NMAutoRegisterModel copy$default(NMAutoRegisterModel nMAutoRegisterModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = nMAutoRegisterModel.lastLoginOutTime;
        }
        if ((i2 & 2) != 0) {
            str = nMAutoRegisterModel.macAddr;
        }
        return nMAutoRegisterModel.copy(i, str);
    }

    public final int component1() {
        return this.lastLoginOutTime;
    }

    public final String component2() {
        return this.macAddr;
    }

    public final NMAutoRegisterModel copy(int i, String str) {
        C5964j.m2153e(str, "macAddr");
        return new NMAutoRegisterModel(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMAutoRegisterModel)) {
            return false;
        }
        NMAutoRegisterModel nMAutoRegisterModel = (NMAutoRegisterModel) obj;
        return this.lastLoginOutTime == nMAutoRegisterModel.lastLoginOutTime && C5964j.m2157a(this.macAddr, nMAutoRegisterModel.macAddr);
    }

    public final int getLastLoginOutTime() {
        return this.lastLoginOutTime;
    }

    public final String getMacAddr() {
        return this.macAddr;
    }

    public int hashCode() {
        return this.macAddr.hashCode() + (Integer.hashCode(this.lastLoginOutTime) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NMAutoRegisterModel(lastLoginOutTime=");
        T.append(this.lastLoginOutTime);
        T.append(", macAddr=");
        return outline.m3654L(T, this.macAddr, ')');
    }

    public /* synthetic */ NMAutoRegisterModel(int i, String str, int i2, DefaultConstructorMarker fVar) {
        this((i2 & 1) != 0 ? 0 : i, str);
    }
}
