package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p686vb.GsonUtil;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: XiongMaoVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo */
/* loaded from: classes.dex */
public final class XiongMaoVideo {
    private final String content;

    /* renamed from: id */
    private final int f3061id;
    private final String img;
    private final String tag;
    private final String title;
    private final String url;
    private final XiongMaoUser user_detail;
    private final String user_id;
    private int videoPage;

    public XiongMaoVideo(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, XiongMaoUser xiongMaoUser) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "content");
        C5964j.m2153e(str3, "img");
        C5964j.m2153e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C5964j.m2153e(xiongMaoUser, "user_detail");
        this.f3061id = i;
        this.title = str;
        this.content = str2;
        this.img = str3;
        this.url = str4;
        this.user_id = str5;
        this.tag = str6;
        this.videoPage = i2;
        this.user_detail = xiongMaoUser;
    }

    public final int component1() {
        return this.f3061id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.content;
    }

    public final String component4() {
        return this.img;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.user_id;
    }

    public final String component7() {
        return this.tag;
    }

    public final int component8() {
        return this.videoPage;
    }

    public final XiongMaoUser component9() {
        return this.user_detail;
    }

    public final XiongMaoVideo copy(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, XiongMaoUser xiongMaoUser) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "content");
        C5964j.m2153e(str3, "img");
        C5964j.m2153e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C5964j.m2153e(xiongMaoUser, "user_detail");
        return new XiongMaoVideo(i, str, str2, str3, str4, str5, str6, i2, xiongMaoUser);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoVideo)) {
            return false;
        }
        XiongMaoVideo xiongMaoVideo = (XiongMaoVideo) obj;
        return this.f3061id == xiongMaoVideo.f3061id && C5964j.m2157a(this.title, xiongMaoVideo.title) && C5964j.m2157a(this.content, xiongMaoVideo.content) && C5964j.m2157a(this.img, xiongMaoVideo.img) && C5964j.m2157a(this.url, xiongMaoVideo.url) && C5964j.m2157a(this.user_id, xiongMaoVideo.user_id) && C5964j.m2157a(this.tag, xiongMaoVideo.tag) && this.videoPage == xiongMaoVideo.videoPage && C5964j.m2157a(this.user_detail, xiongMaoVideo.user_detail);
    }

    public final boolean getCanPlay() {
        return this.url.length() > 0;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getId() {
        return this.f3061id;
    }

    public final String getImg() {
        return this.img;
    }

    public final String getTag() {
        return this.tag;
    }

    public final List<XiongMaoTag> getTags() {
        ArrayList arrayList = new ArrayList();
        try {
            Object b = GsonUtil.m2230b(this.tag, new XiongMaoTagsType().getType());
            C5964j.m2154d(b, "fromJson(tag, XiongMaoTagsType().type)");
            arrayList.addAll((Collection) b);
        } catch (Exception e) {
            Log.e("XiongMaoVideo", "xiong mao tag exception ", e);
        }
        return arrayList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final XiongMaoUser getUser_detail() {
        return this.user_detail;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public int hashCode() {
        int S = outline.m3647S(this.url, outline.m3647S(this.img, outline.m3647S(this.content, outline.m3647S(this.title, Integer.hashCode(this.f3061id) * 31, 31), 31), 31), 31);
        String str = this.user_id;
        int i = 0;
        int hashCode = (S + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tag;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return this.user_detail.hashCode() + outline.m3637b(this.videoPage, (hashCode + i) * 31, 31);
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiongMaoVideo(id=");
        T.append(this.f3061id);
        T.append(", title=");
        T.append(this.title);
        T.append(", content=");
        T.append(this.content);
        T.append(", img=");
        T.append(this.img);
        T.append(", url=");
        T.append(this.url);
        T.append(", user_id=");
        T.append((Object) this.user_id);
        T.append(", tag=");
        T.append((Object) this.tag);
        T.append(", videoPage=");
        T.append(this.videoPage);
        T.append(", user_detail=");
        T.append(this.user_detail);
        T.append(')');
        return T.toString();
    }

    public /* synthetic */ XiongMaoVideo(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, XiongMaoUser xiongMaoUser, int i3, DefaultConstructorMarker fVar) {
        this(i, str, str2, str3, str4, str5, str6, (i3 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0 ? -1 : i2, xiongMaoUser);
    }
}
