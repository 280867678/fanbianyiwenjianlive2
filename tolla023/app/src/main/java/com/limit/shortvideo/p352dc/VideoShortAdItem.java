package com.limit.shortvideo.p352dc;

import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.shortvideo.dc.VideoShortAdItem */
/* loaded from: classes.dex */
public final class VideoShortAdItem {

    /* renamed from: id */
    private final String f25389id;
    private final String img_url;
    private final String link;
    private final String place;
    private final String restriction;

    public VideoShortAdItem(String str, String str2, String str3, String str4, String str5) {
        this.place = str;
        this.img_url = str2;
        this.link = str3;
        this.restriction = str4;
        this.f25389id = str5;
    }

    public static /* synthetic */ VideoShortAdItem copy$default(VideoShortAdItem videoShortAdItem, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoShortAdItem.place;
        }
        if ((i & 2) != 0) {
            str2 = videoShortAdItem.img_url;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = videoShortAdItem.link;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = videoShortAdItem.restriction;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = videoShortAdItem.f25389id;
        }
        return videoShortAdItem.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.place;
    }

    public final String component2() {
        return this.img_url;
    }

    public final String component3() {
        return this.link;
    }

    public final String component4() {
        return this.restriction;
    }

    public final String component5() {
        return this.f25389id;
    }

    public final VideoShortAdItem copy(String str, String str2, String str3, String str4, String str5) {
        return new VideoShortAdItem(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoShortAdItem)) {
            return false;
        }
        VideoShortAdItem videoShortAdItem = (VideoShortAdItem) obj;
        return C7603l.m1984a(this.place, videoShortAdItem.place) && C7603l.m1984a(this.img_url, videoShortAdItem.img_url) && C7603l.m1984a(this.link, videoShortAdItem.link) && C7603l.m1984a(this.restriction, videoShortAdItem.restriction) && C7603l.m1984a(this.f25389id, videoShortAdItem.f25389id);
    }

    public final String getId() {
        return this.f25389id;
    }

    public final String getImg_url() {
        return this.img_url;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getPlace() {
        return this.place;
    }

    public final String getRestriction() {
        return this.restriction;
    }

    public int hashCode() {
        String str = this.place;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.img_url;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.link;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.restriction;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f25389id;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }

    public String toString() {
        return "VideoShortAdItem(place=" + ((Object) this.place) + ", img_url=" + ((Object) this.img_url) + ", link=" + ((Object) this.link) + ", restriction=" + ((Object) this.restriction) + ", id=" + ((Object) this.f25389id) + ')';
    }
}
