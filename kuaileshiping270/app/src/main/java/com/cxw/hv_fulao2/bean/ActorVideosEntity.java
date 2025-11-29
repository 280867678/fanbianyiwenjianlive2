package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ActorVideosEntity {
    public final int actor_collects;
    public final String actor_cup;
    public final int actor_id;
    public final boolean actor_like;
    public final String actor_name;
    public final String actor_url;
    public final boolean actor_vip;
    public final int page;
    public final int total_results;
    public final int type;
    public final List<Video> videos;

    public ActorVideosEntity(int i, String str, int i2, boolean z, String str2, String str3, boolean z2, int i3, int i4, int i5, List<Video> list) {
        C1907tw.OooO0o0(str, "actor_cup");
        C1907tw.OooO0o0(str2, "actor_name");
        C1907tw.OooO0o0(str3, "actor_url");
        C1907tw.OooO0o0(list, "videos");
        this.actor_collects = i;
        this.actor_cup = str;
        this.actor_id = i2;
        this.actor_like = z;
        this.actor_name = str2;
        this.actor_url = str3;
        this.actor_vip = z2;
        this.page = i3;
        this.total_results = i4;
        this.type = i5;
        this.videos = list;
    }

    public final int component1() {
        return this.actor_collects;
    }

    public final int component10() {
        return this.type;
    }

    public final List<Video> component11() {
        return this.videos;
    }

    public final String component2() {
        return this.actor_cup;
    }

    public final int component3() {
        return this.actor_id;
    }

    public final boolean component4() {
        return this.actor_like;
    }

    public final String component5() {
        return this.actor_name;
    }

    public final String component6() {
        return this.actor_url;
    }

    public final boolean component7() {
        return this.actor_vip;
    }

    public final int component8() {
        return this.page;
    }

    public final int component9() {
        return this.total_results;
    }

    public final ActorVideosEntity copy(int i, String str, int i2, boolean z, String str2, String str3, boolean z2, int i3, int i4, int i5, List<Video> list) {
        C1907tw.OooO0o0(str, "actor_cup");
        C1907tw.OooO0o0(str2, "actor_name");
        C1907tw.OooO0o0(str3, "actor_url");
        C1907tw.OooO0o0(list, "videos");
        return new ActorVideosEntity(i, str, i2, z, str2, str3, z2, i3, i4, i5, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActorVideosEntity)) {
            return false;
        }
        ActorVideosEntity actorVideosEntity = (ActorVideosEntity) obj;
        return this.actor_collects == actorVideosEntity.actor_collects && C1907tw.OooO00o(this.actor_cup, actorVideosEntity.actor_cup) && this.actor_id == actorVideosEntity.actor_id && this.actor_like == actorVideosEntity.actor_like && C1907tw.OooO00o(this.actor_name, actorVideosEntity.actor_name) && C1907tw.OooO00o(this.actor_url, actorVideosEntity.actor_url) && this.actor_vip == actorVideosEntity.actor_vip && this.page == actorVideosEntity.page && this.total_results == actorVideosEntity.total_results && this.type == actorVideosEntity.type && C1907tw.OooO00o(this.videos, actorVideosEntity.videos);
    }

    public final int getActor_collects() {
        return this.actor_collects;
    }

    public final String getActor_cup() {
        return this.actor_cup;
    }

    public final int getActor_id() {
        return this.actor_id;
    }

    public final boolean getActor_like() {
        return this.actor_like;
    }

    public final String getActor_name() {
        return this.actor_name;
    }

    public final String getActor_url() {
        return this.actor_url;
    }

    public final boolean getActor_vip() {
        return this.actor_vip;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getTotal_results() {
        return this.total_results;
    }

    public final int getType() {
        return this.type;
    }

    public final List<Video> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int i = this.actor_collects * 31;
        String str = this.actor_cup;
        int i2 = 0;
        int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.actor_id) * 31;
        boolean z = this.actor_like;
        int i3 = 1;
        if (z) {
            z = true;
        }
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        int i6 = (hashCode + i4) * 31;
        String str2 = this.actor_name;
        int hashCode2 = (i6 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.actor_url;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        boolean z2 = this.actor_vip;
        if (!z2) {
            i3 = z2 ? 1 : 0;
        }
        int i7 = (((((((hashCode3 + i3) * 31) + this.page) * 31) + this.total_results) * 31) + this.type) * 31;
        List<Video> list = this.videos;
        if (list != null) {
            i2 = list.hashCode();
        }
        return i7 + i2;
    }

    public String toString() {
        return "ActorVideosEntity(actor_collects=" + this.actor_collects + ", actor_cup=" + this.actor_cup + ", actor_id=" + this.actor_id + ", actor_like=" + this.actor_like + ", actor_name=" + this.actor_name + ", actor_url=" + this.actor_url + ", actor_vip=" + this.actor_vip + ", page=" + this.page + ", total_results=" + this.total_results + ", type=" + this.type + ", videos=" + this.videos + ")";
    }
}
