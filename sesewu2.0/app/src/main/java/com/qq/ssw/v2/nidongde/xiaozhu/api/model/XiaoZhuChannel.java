package com.qq.ssw.v2.nidongde.xiaozhu.api.model;

import java.util.List;
import tencent.p127dc.C1558u0;
import tencent.p315jc.Base64ImgUtil;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoZhuChannelsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuChannel */
/* loaded from: classes.dex */
public final class XiaoZhuChannel {
    private final String avatarPath;
    private final List<XiaoZhuImg> encodingThumbnails;

    /* renamed from: id */
    private final int f3053id;
    private final String title;

    public XiaoZhuChannel(int i, String str, List<XiaoZhuImg> list, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "avatarPath");
        this.f3053id = i;
        this.title = str;
        this.encodingThumbnails = list;
        this.avatarPath = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoZhuChannel copy$default(XiaoZhuChannel xiaoZhuChannel, int i, String str, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiaoZhuChannel.f3053id;
        }
        if ((i2 & 2) != 0) {
            str = xiaoZhuChannel.title;
        }
        if ((i2 & 4) != 0) {
            list = xiaoZhuChannel.encodingThumbnails;
        }
        if ((i2 & 8) != 0) {
            str2 = xiaoZhuChannel.avatarPath;
        }
        return xiaoZhuChannel.copy(i, str, list, str2);
    }

    public final int component1() {
        return this.f3053id;
    }

    public final String component2() {
        return this.title;
    }

    public final List<XiaoZhuImg> component3() {
        return this.encodingThumbnails;
    }

    public final String component4() {
        return this.avatarPath;
    }

    public final XiaoZhuChannel copy(int i, String str, List<XiaoZhuImg> list, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "avatarPath");
        return new XiaoZhuChannel(i, str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoZhuChannel)) {
            return false;
        }
        XiaoZhuChannel xiaoZhuChannel = (XiaoZhuChannel) obj;
        return this.f3053id == xiaoZhuChannel.f3053id && C5964j.m2157a(this.title, xiaoZhuChannel.title) && C5964j.m2157a(this.encodingThumbnails, xiaoZhuChannel.encodingThumbnails) && C5964j.m2157a(this.avatarPath, xiaoZhuChannel.avatarPath);
    }

    public final String getAvatarPath() {
        return this.avatarPath;
    }

    public final List<XiaoZhuImg> getEncodingThumbnails() {
        return this.encodingThumbnails;
    }

    public final int getId() {
        return this.f3053id;
    }

    public final String getImgUrl() {
        List<XiaoZhuImg> list = this.encodingThumbnails;
        if (list == null || !(!list.isEmpty())) {
            return "";
        }
        String a = Base64ImgUtil.m7723a(C5964j.m2149i(C1558u0.f7742d, this.encodingThumbnails.get(0).getData_url()));
        C5964j.m2154d(a, "{\n                Base64…].data_url)\n            }");
        return a;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int S = outline.m3647S(this.title, Integer.hashCode(this.f3053id) * 31, 31);
        List<XiaoZhuImg> list = this.encodingThumbnails;
        return this.avatarPath.hashCode() + ((S + (list == null ? 0 : list.hashCode())) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiaoZhuChannel(id=");
        T.append(this.f3053id);
        T.append(", title=");
        T.append(this.title);
        T.append(", encodingThumbnails=");
        T.append(this.encodingThumbnails);
        T.append(", avatarPath=");
        return outline.m3654L(T, this.avatarPath, ')');
    }
}
