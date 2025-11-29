package com.qq.ssw.v2.nidongde.maomi.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiHomeRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MaoMiHomeRequest */
/* loaded from: classes.dex */
public final class MaoMiHomeRequest {
    private final int page;
    private final String special_id;

    public MaoMiHomeRequest(String str, int i) {
        C5964j.m2153e(str, "special_id");
        this.special_id = str;
        this.page = i;
    }

    public static /* synthetic */ MaoMiHomeRequest copy$default(MaoMiHomeRequest maoMiHomeRequest, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = maoMiHomeRequest.special_id;
        }
        if ((i2 & 2) != 0) {
            i = maoMiHomeRequest.page;
        }
        return maoMiHomeRequest.copy(str, i);
    }

    public final String component1() {
        return this.special_id;
    }

    public final int component2() {
        return this.page;
    }

    public final MaoMiHomeRequest copy(String str, int i) {
        C5964j.m2153e(str, "special_id");
        return new MaoMiHomeRequest(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiHomeRequest)) {
            return false;
        }
        MaoMiHomeRequest maoMiHomeRequest = (MaoMiHomeRequest) obj;
        return C5964j.m2157a(this.special_id, maoMiHomeRequest.special_id) && this.page == maoMiHomeRequest.page;
    }

    public final int getPage() {
        return this.page;
    }

    public final String getSpecial_id() {
        return this.special_id;
    }

    public int hashCode() {
        return Integer.hashCode(this.page) + (this.special_id.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MaoMiHomeRequest(special_id=");
        T.append(this.special_id);
        T.append(", page=");
        return outline.m3658H(T, this.page, ')');
    }
}
