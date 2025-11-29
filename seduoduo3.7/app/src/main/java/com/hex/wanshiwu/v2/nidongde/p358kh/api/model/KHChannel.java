package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHChannel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHChannel */
/* loaded from: classes2.dex */
public final class KHChannel {
    @NotNull
    public final String channelId;
    @NotNull
    public final String flag;
    @NotNull

    /* renamed from: id */
    public final String f30009id;
    @NotNull
    public final String moduleId;
    @NotNull
    public final String name;
    @NotNull
    public final List<KHVideo> pList;

    public KHChannel(@NotNull String channelId, @NotNull String moduleId, @NotNull String id, @NotNull String name, @NotNull String flag, @NotNull List<KHVideo> pList) {
        Intrinsics.m3923c(channelId, "channelId");
        Intrinsics.m3923c(moduleId, "moduleId");
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(flag, "flag");
        Intrinsics.m3923c(pList, "pList");
        this.channelId = channelId;
        this.moduleId = moduleId;
        this.f30009id = id;
        this.name = name;
        this.flag = flag;
        this.pList = pList;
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
            str3 = kHChannel.f30009id;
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

    @NotNull
    public final String component1() {
        return this.channelId;
    }

    @NotNull
    public final String component2() {
        return this.moduleId;
    }

    @NotNull
    public final String component3() {
        return this.f30009id;
    }

    @NotNull
    public final String component4() {
        return this.name;
    }

    @NotNull
    public final String component5() {
        return this.flag;
    }

    @NotNull
    public final List<KHVideo> component6() {
        return this.pList;
    }

    @NotNull
    public final KHChannel copy(@NotNull String channelId, @NotNull String moduleId, @NotNull String id, @NotNull String name, @NotNull String flag, @NotNull List<KHVideo> pList) {
        Intrinsics.m3923c(channelId, "channelId");
        Intrinsics.m3923c(moduleId, "moduleId");
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(flag, "flag");
        Intrinsics.m3923c(pList, "pList");
        return new KHChannel(channelId, moduleId, id, name, flag, pList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHChannel)) {
            return false;
        }
        KHChannel kHChannel = (KHChannel) obj;
        return Intrinsics.m3933a((Object) this.channelId, (Object) kHChannel.channelId) && Intrinsics.m3933a((Object) this.moduleId, (Object) kHChannel.moduleId) && Intrinsics.m3933a((Object) this.f30009id, (Object) kHChannel.f30009id) && Intrinsics.m3933a((Object) this.name, (Object) kHChannel.name) && Intrinsics.m3933a((Object) this.flag, (Object) kHChannel.flag) && Intrinsics.m3933a(this.pList, kHChannel.pList);
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    public final String getFlag() {
        return this.flag;
    }

    @NotNull
    public final String getId() {
        return this.f30009id;
    }

    @NotNull
    public final String getModuleId() {
        return this.moduleId;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<KHVideo> getPList() {
        return this.pList;
    }

    public int hashCode() {
        return (((((((((this.channelId.hashCode() * 31) + this.moduleId.hashCode()) * 31) + this.f30009id.hashCode()) * 31) + this.name.hashCode()) * 31) + this.flag.hashCode()) * 31) + this.pList.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHChannel(channelId=" + this.channelId + ", moduleId=" + this.moduleId + ", id=" + this.f30009id + ", name=" + this.name + ", flag=" + this.flag + ", pList=" + this.pList + ')';
    }
}
