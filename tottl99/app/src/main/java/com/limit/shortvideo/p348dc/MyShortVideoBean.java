package com.limit.shortvideo.p348dc;

import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.MyShortVideoBean */
/* loaded from: classes.dex */
public final class MyShortVideoBean {
    private final String cover_picture;
    private final String lives;
    private final String totcount;
    private final List<MyShortVideoData> video;

    public MyShortVideoBean(String str, String str2, String str3, List<MyShortVideoData> list) {
        C7234l.m30617e(list, "video");
        this.cover_picture = str;
        this.totcount = str2;
        this.lives = str3;
        this.video = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyShortVideoBean copy$default(MyShortVideoBean myShortVideoBean, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myShortVideoBean.cover_picture;
        }
        if ((i & 2) != 0) {
            str2 = myShortVideoBean.totcount;
        }
        if ((i & 4) != 0) {
            str3 = myShortVideoBean.lives;
        }
        if ((i & 8) != 0) {
            list = myShortVideoBean.video;
        }
        return myShortVideoBean.copy(str, str2, str3, list);
    }

    public final String component1() {
        return this.cover_picture;
    }

    public final String component2() {
        return this.totcount;
    }

    public final String component3() {
        return this.lives;
    }

    public final List<MyShortVideoData> component4() {
        return this.video;
    }

    public final MyShortVideoBean copy(String str, String str2, String str3, List<MyShortVideoData> list) {
        C7234l.m30617e(list, "video");
        return new MyShortVideoBean(str, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MyShortVideoBean)) {
            return false;
        }
        MyShortVideoBean myShortVideoBean = (MyShortVideoBean) obj;
        return C7234l.m30613a(this.cover_picture, myShortVideoBean.cover_picture) && C7234l.m30613a(this.totcount, myShortVideoBean.totcount) && C7234l.m30613a(this.lives, myShortVideoBean.lives) && C7234l.m30613a(this.video, myShortVideoBean.video);
    }

    public final String getCover_picture() {
        return this.cover_picture;
    }

    public final String getLives() {
        return this.lives;
    }

    public final String getTotcount() {
        return this.totcount;
    }

    public final List<MyShortVideoData> getVideo() {
        return this.video;
    }

    public int hashCode() {
        String str = this.cover_picture;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.totcount;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lives;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode2 + i) * 31) + this.video.hashCode();
    }

    public String toString() {
        return "MyShortVideoBean(cover_picture=" + ((Object) this.cover_picture) + ", totcount=" + ((Object) this.totcount) + ", lives=" + ((Object) this.lives) + ", video=" + this.video + ')';
    }
}
