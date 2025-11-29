package com.cxw.hv_zy.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class VideosEntity {
    public final List<Video> data;
    public final String domain;
    public final List<Video> list;

    public VideosEntity(List<Video> list, List<Video> list2, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(list2, "list");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.list = list2;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideosEntity copy$default(VideosEntity videosEntity, List list, List list2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = videosEntity.data;
        }
        if ((i & 2) != 0) {
            list2 = videosEntity.list;
        }
        if ((i & 4) != 0) {
            str = videosEntity.domain;
        }
        return videosEntity.copy(list, list2, str);
    }

    public final List<Video> component1() {
        return this.data;
    }

    public final List<Video> component2() {
        return this.list;
    }

    public final String component3() {
        return this.domain;
    }

    public final VideosEntity copy(List<Video> list, List<Video> list2, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(list2, "list");
        C1907tw.OooO0o0(str, "domain");
        return new VideosEntity(list, list2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideosEntity)) {
            return false;
        }
        VideosEntity videosEntity = (VideosEntity) obj;
        return C1907tw.OooO00o(this.data, videosEntity.data) && C1907tw.OooO00o(this.list, videosEntity.list) && C1907tw.OooO00o(this.domain, videosEntity.domain);
    }

    public final List<Video> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final List<Video> getList() {
        return this.list;
    }

    public int hashCode() {
        List<Video> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<Video> list2 = this.list;
        int hashCode2 = (hashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "VideosEntity(data=" + this.data + ", list=" + this.list + ", domain=" + this.domain + ")";
    }
}
