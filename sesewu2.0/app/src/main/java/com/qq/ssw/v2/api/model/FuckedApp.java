package com.qq.ssw.v2.api.model;

import tencent.p523q3.NiDongDeApp;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: FuckedApp.kt */
/* renamed from: com.qq.ssw.v2.api.model.FuckedApp */
/* loaded from: classes.dex */
public final class FuckedApp {
    private final int hot;
    private final String icon;
    private final int isFree;
    private final int linkId;
    private final int playRight;
    private final String title;
    private final int type;
    private final String url;

    public FuckedApp(int i, int i2, String str, int i3, String str2, String str3, int i4, int i5) {
        outline.m3612n0(str, "icon", str2, "title", str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.hot = i;
        this.isFree = i2;
        this.icon = str;
        this.type = i3;
        this.title = str2;
        this.url = str3;
        this.playRight = i4;
        this.linkId = i5;
    }

    public final NiDongDeApp buildPlatform() {
        NiDongDeApp aVar = new NiDongDeApp();
        boolean z = false;
        aVar.isHot = this.hot == 1;
        aVar.title = this.title;
        aVar.type = this.type;
        aVar.url = this.url;
        if (this.isFree == 1) {
            z = true;
        }
        aVar.isFree = z;
        aVar.isSuccess = true;
        aVar.icon = this.icon;
        aVar.playRight = this.playRight;
        return aVar;
    }

    public final int component1() {
        return this.hot;
    }

    public final int component2() {
        return this.isFree;
    }

    public final String component3() {
        return this.icon;
    }

    public final int component4() {
        return this.type;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.url;
    }

    public final int component7() {
        return this.playRight;
    }

    public final int component8() {
        return this.linkId;
    }

    public final FuckedApp copy(int i, int i2, String str, int i3, String str2, String str3, int i4, int i5) {
        C5964j.m2153e(str, "icon");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new FuckedApp(i, i2, str, i3, str2, str3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FuckedApp)) {
            return false;
        }
        FuckedApp fuckedApp = (FuckedApp) obj;
        return this.hot == fuckedApp.hot && this.isFree == fuckedApp.isFree && C5964j.m2157a(this.icon, fuckedApp.icon) && this.type == fuckedApp.type && C5964j.m2157a(this.title, fuckedApp.title) && C5964j.m2157a(this.url, fuckedApp.url) && this.playRight == fuckedApp.playRight && this.linkId == fuckedApp.linkId;
    }

    public final int getHot() {
        return this.hot;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final int getLinkId() {
        return this.linkId;
    }

    public final int getPlayRight() {
        return this.playRight;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Integer.hashCode(this.linkId) + outline.m3637b(this.playRight, outline.m3647S(this.url, outline.m3647S(this.title, outline.m3637b(this.type, outline.m3647S(this.icon, outline.m3637b(this.isFree, Integer.hashCode(this.hot) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final int isFree() {
        return this.isFree;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FuckedApp(hot=");
        T.append(this.hot);
        T.append(", isFree=");
        T.append(this.isFree);
        T.append(", icon=");
        T.append(this.icon);
        T.append(", type=");
        T.append(this.type);
        T.append(", title=");
        T.append(this.title);
        T.append(", url=");
        T.append(this.url);
        T.append(", playRight=");
        T.append(this.playRight);
        T.append(", linkId=");
        return outline.m3658H(T, this.linkId, ')');
    }
}
