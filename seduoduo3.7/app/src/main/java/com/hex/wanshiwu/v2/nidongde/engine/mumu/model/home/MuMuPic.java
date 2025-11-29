package com.hex.wanshiwu.v2.nidongde.engine.mumu.model.home;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MuMuPic.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.mumu.model.home.MuMuPic */
/* loaded from: classes2.dex */
public final class MuMuPic {
    @NotNull
    public final String mc_id;
    @NotNull
    public final List<String> mp_content;
    @NotNull
    public final String mp_created;
    @NotNull
    public final String mp_id;
    @NotNull
    public final String mp_title;
    @NotNull
    public final String mp_updated;

    public MuMuPic(@NotNull String mc_id, @NotNull List<String> mp_content, @NotNull String mp_created, @NotNull String mp_id, @NotNull String mp_title, @NotNull String mp_updated) {
        Intrinsics.m3923c(mc_id, "mc_id");
        Intrinsics.m3923c(mp_content, "mp_content");
        Intrinsics.m3923c(mp_created, "mp_created");
        Intrinsics.m3923c(mp_id, "mp_id");
        Intrinsics.m3923c(mp_title, "mp_title");
        Intrinsics.m3923c(mp_updated, "mp_updated");
        this.mc_id = mc_id;
        this.mp_content = mp_content;
        this.mp_created = mp_created;
        this.mp_id = mp_id;
        this.mp_title = mp_title;
        this.mp_updated = mp_updated;
    }

    public static /* synthetic */ MuMuPic copy$default(MuMuPic muMuPic, String str, List list, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = muMuPic.mc_id;
        }
        List<String> list2 = list;
        if ((i & 2) != 0) {
            list2 = muMuPic.mp_content;
        }
        List list3 = list2;
        if ((i & 4) != 0) {
            str2 = muMuPic.mp_created;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = muMuPic.mp_id;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = muMuPic.mp_title;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            str5 = muMuPic.mp_updated;
        }
        return muMuPic.copy(str, list3, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.mc_id;
    }

    @NotNull
    public final List<String> component2() {
        return this.mp_content;
    }

    @NotNull
    public final String component3() {
        return this.mp_created;
    }

    @NotNull
    public final String component4() {
        return this.mp_id;
    }

    @NotNull
    public final String component5() {
        return this.mp_title;
    }

    @NotNull
    public final String component6() {
        return this.mp_updated;
    }

    @NotNull
    public final MuMuPic copy(@NotNull String mc_id, @NotNull List<String> mp_content, @NotNull String mp_created, @NotNull String mp_id, @NotNull String mp_title, @NotNull String mp_updated) {
        Intrinsics.m3923c(mc_id, "mc_id");
        Intrinsics.m3923c(mp_content, "mp_content");
        Intrinsics.m3923c(mp_created, "mp_created");
        Intrinsics.m3923c(mp_id, "mp_id");
        Intrinsics.m3923c(mp_title, "mp_title");
        Intrinsics.m3923c(mp_updated, "mp_updated");
        return new MuMuPic(mc_id, mp_content, mp_created, mp_id, mp_title, mp_updated);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MuMuPic)) {
            return false;
        }
        MuMuPic muMuPic = (MuMuPic) obj;
        return Intrinsics.m3933a((Object) this.mc_id, (Object) muMuPic.mc_id) && Intrinsics.m3933a(this.mp_content, muMuPic.mp_content) && Intrinsics.m3933a((Object) this.mp_created, (Object) muMuPic.mp_created) && Intrinsics.m3933a((Object) this.mp_id, (Object) muMuPic.mp_id) && Intrinsics.m3933a((Object) this.mp_title, (Object) muMuPic.mp_title) && Intrinsics.m3933a((Object) this.mp_updated, (Object) muMuPic.mp_updated);
    }

    @NotNull
    public final String getMc_id() {
        return this.mc_id;
    }

    @NotNull
    public final List<String> getMp_content() {
        return this.mp_content;
    }

    @NotNull
    public final String getMp_created() {
        return this.mp_created;
    }

    @NotNull
    public final String getMp_id() {
        return this.mp_id;
    }

    @NotNull
    public final String getMp_title() {
        return this.mp_title;
    }

    @NotNull
    public final String getMp_updated() {
        return this.mp_updated;
    }

    public int hashCode() {
        return (((((((((this.mc_id.hashCode() * 31) + this.mp_content.hashCode()) * 31) + this.mp_created.hashCode()) * 31) + this.mp_id.hashCode()) * 31) + this.mp_title.hashCode()) * 31) + this.mp_updated.hashCode();
    }

    @NotNull
    public String toString() {
        return "MuMuPic(mc_id=" + this.mc_id + ", mp_content=" + this.mp_content + ", mp_created=" + this.mp_created + ", mp_id=" + this.mp_id + ", mp_title=" + this.mp_title + ", mp_updated=" + this.mp_updated + ')';
    }
}
