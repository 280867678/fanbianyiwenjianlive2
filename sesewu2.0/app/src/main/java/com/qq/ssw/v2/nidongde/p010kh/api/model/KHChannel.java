package com.qq.ssw.v2.nidongde.p010kh.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHChannel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHChannel */
/* loaded from: classes.dex */
public final class KHChannel {
    private final String channelId;
    private final String flag;

    /* renamed from: id */
    private final String f2768id;
    private final String moduleId;
    private final String name;
    private final List<KHVideo> pList;

    public KHChannel(String str, String str2, String str3, String str4, String str5, List<KHVideo> list) {
        C5964j.m2153e(str, "channelId");
        C5964j.m2153e(str2, "moduleId");
        C5964j.m2153e(str3, "id");
        C5964j.m2153e(str4, "name");
        C5964j.m2153e(str5, "flag");
        C5964j.m2153e(list, "pList");
        this.channelId = str;
        this.moduleId = str2;
        this.f2768id = str3;
        this.name = str4;
        this.flag = str5;
        this.pList = list;
    }

    public static /* synthetic */ KHChannel copy$default(KHChannel kHChannel, String str, String str2, String str3, String str4, String str5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHChannel.channelId;
        }
        if ((i & 2) != 0) {
            str2 = kHChannel.moduleId;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = kHChannel.f2768id;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = kHChannel.name;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = kHChannel.flag;
        }
        String str9 = str5;
        List<KHVideo> list2 = list;
        if ((i & 32) != 0) {
            list2 = kHChannel.pList;
        }
        return kHChannel.copy(str, str6, str7, str8, str9, list2);
    }

    public final String component1() {
        return this.channelId;
    }

    public final String component2() {
        return this.moduleId;
    }

    public final String component3() {
        return this.f2768id;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.flag;
    }

    public final List<KHVideo> component6() {
        return this.pList;
    }

    public final KHChannel copy(String str, String str2, String str3, String str4, String str5, List<KHVideo> list) {
        C5964j.m2153e(str, "channelId");
        C5964j.m2153e(str2, "moduleId");
        C5964j.m2153e(str3, "id");
        C5964j.m2153e(str4, "name");
        C5964j.m2153e(str5, "flag");
        C5964j.m2153e(list, "pList");
        return new KHChannel(str, str2, str3, str4, str5, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHChannel)) {
            return false;
        }
        KHChannel kHChannel = (KHChannel) obj;
        return C5964j.m2157a(this.channelId, kHChannel.channelId) && C5964j.m2157a(this.moduleId, kHChannel.moduleId) && C5964j.m2157a(this.f2768id, kHChannel.f2768id) && C5964j.m2157a(this.name, kHChannel.name) && C5964j.m2157a(this.flag, kHChannel.flag) && C5964j.m2157a(this.pList, kHChannel.pList);
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getFlag() {
        return this.flag;
    }

    public final String getId() {
        return this.f2768id;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final String getName() {
        return this.name;
    }

    public final List<KHVideo> getPList() {
        return this.pList;
    }

    public int hashCode() {
        return this.pList.hashCode() + outline.m3647S(this.flag, outline.m3647S(this.name, outline.m3647S(this.f2768id, outline.m3647S(this.moduleId, this.channelId.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHChannel(channelId=");
        T.append(this.channelId);
        T.append(", moduleId=");
        T.append(this.moduleId);
        T.append(", id=");
        T.append(this.f2768id);
        T.append(", name=");
        T.append(this.name);
        T.append(", flag=");
        T.append(this.flag);
        T.append(", pList=");
        return outline.m3651O(T, this.pList, ')');
    }
}
