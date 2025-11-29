package com.qq.ssw.v2.nidongde.regou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ReGouGuoNeiTuiJianResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouGuoNeiTuiJianSection */
/* loaded from: classes.dex */
public final class ReGouGuoNeiTuiJianSection {

    /* renamed from: id */
    private final int f2925id;
    private final String name;
    private final List<ReGouDSPVideo> videoInfoVoList;

    public ReGouGuoNeiTuiJianSection(int i, String str, List<ReGouDSPVideo> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "videoInfoVoList");
        this.f2925id = i;
        this.name = str;
        this.videoInfoVoList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReGouGuoNeiTuiJianSection copy$default(ReGouGuoNeiTuiJianSection reGouGuoNeiTuiJianSection, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = reGouGuoNeiTuiJianSection.f2925id;
        }
        if ((i2 & 2) != 0) {
            str = reGouGuoNeiTuiJianSection.name;
        }
        if ((i2 & 4) != 0) {
            list = reGouGuoNeiTuiJianSection.videoInfoVoList;
        }
        return reGouGuoNeiTuiJianSection.copy(i, str, list);
    }

    public final int component1() {
        return this.f2925id;
    }

    public final String component2() {
        return this.name;
    }

    public final List<ReGouDSPVideo> component3() {
        return this.videoInfoVoList;
    }

    public final ReGouGuoNeiTuiJianSection copy(int i, String str, List<ReGouDSPVideo> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "videoInfoVoList");
        return new ReGouGuoNeiTuiJianSection(i, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReGouGuoNeiTuiJianSection)) {
            return false;
        }
        ReGouGuoNeiTuiJianSection reGouGuoNeiTuiJianSection = (ReGouGuoNeiTuiJianSection) obj;
        return this.f2925id == reGouGuoNeiTuiJianSection.f2925id && C5964j.m2157a(this.name, reGouGuoNeiTuiJianSection.name) && C5964j.m2157a(this.videoInfoVoList, reGouGuoNeiTuiJianSection.videoInfoVoList);
    }

    public final int getId() {
        return this.f2925id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<ReGouDSPVideo> getVideoInfoVoList() {
        return this.videoInfoVoList;
    }

    public int hashCode() {
        return this.videoInfoVoList.hashCode() + outline.m3647S(this.name, Integer.hashCode(this.f2925id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ReGouGuoNeiTuiJianSection(id=");
        T.append(this.f2925id);
        T.append(", name=");
        T.append(this.name);
        T.append(", videoInfoVoList=");
        return outline.m3651O(T, this.videoInfoVoList, ')');
    }
}
