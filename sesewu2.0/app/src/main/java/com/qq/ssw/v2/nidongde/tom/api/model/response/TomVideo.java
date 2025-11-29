package com.qq.ssw.v2.nidongde.tom.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TomVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideo */
/* loaded from: classes.dex */
public final class TomVideo {

    /* renamed from: id */
    private final int f2982id;
    private final String onlinepath;
    private final String title;
    private final String titlepic;

    public TomVideo(int i, String str, String str2, String str3) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "titlepic");
        this.f2982id = i;
        this.title = str;
        this.titlepic = str2;
        this.onlinepath = str3;
    }

    public static /* synthetic */ TomVideo copy$default(TomVideo tomVideo, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tomVideo.f2982id;
        }
        if ((i2 & 2) != 0) {
            str = tomVideo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = tomVideo.titlepic;
        }
        if ((i2 & 8) != 0) {
            str3 = tomVideo.onlinepath;
        }
        return tomVideo.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.f2982id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.titlepic;
    }

    public final String component4() {
        return this.onlinepath;
    }

    public final TomVideo copy(int i, String str, String str2, String str3) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "titlepic");
        return new TomVideo(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TomVideo)) {
            return false;
        }
        TomVideo tomVideo = (TomVideo) obj;
        return this.f2982id == tomVideo.f2982id && C5964j.m2157a(this.title, tomVideo.title) && C5964j.m2157a(this.titlepic, tomVideo.titlepic) && C5964j.m2157a(this.onlinepath, tomVideo.onlinepath);
    }

    public final int getId() {
        return this.f2982id;
    }

    public final String getOnlinepath() {
        return this.onlinepath;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitlepic() {
        return this.titlepic;
    }

    public int hashCode() {
        int S = outline.m3647S(this.titlepic, outline.m3647S(this.title, Integer.hashCode(this.f2982id) * 31, 31), 31);
        String str = this.onlinepath;
        return S + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TomVideo(id=");
        T.append(this.f2982id);
        T.append(", title=");
        T.append(this.title);
        T.append(", titlepic=");
        T.append(this.titlepic);
        T.append(", onlinepath=");
        T.append((Object) this.onlinepath);
        T.append(')');
        return T.toString();
    }
}
