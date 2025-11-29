package com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.glide.base64.Base64ImgUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiaoZhuChannelsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuChannel */
/* loaded from: classes2.dex */
public final class XiaoZhuChannel {
    @NotNull
    public final String avatarPath;
    @Nullable
    public final List<XiaoZhuImg> encodingThumbnails;

    /* renamed from: id */
    public final int f31840id;
    @NotNull
    public final String title;

    public XiaoZhuChannel(int i, @NotNull String title, @Nullable List<XiaoZhuImg> list, @NotNull String avatarPath) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(avatarPath, "avatarPath");
        this.f31840id = i;
        this.title = title;
        this.encodingThumbnails = list;
        this.avatarPath = avatarPath;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoZhuChannel copy$default(XiaoZhuChannel xiaoZhuChannel, int i, String str, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiaoZhuChannel.f31840id;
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
        return this.f31840id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @Nullable
    public final List<XiaoZhuImg> component3() {
        return this.encodingThumbnails;
    }

    @NotNull
    public final String component4() {
        return this.avatarPath;
    }

    @NotNull
    public final XiaoZhuChannel copy(int i, @NotNull String title, @Nullable List<XiaoZhuImg> list, @NotNull String avatarPath) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(avatarPath, "avatarPath");
        return new XiaoZhuChannel(i, title, list, avatarPath);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoZhuChannel)) {
            return false;
        }
        XiaoZhuChannel xiaoZhuChannel = (XiaoZhuChannel) obj;
        return this.f31840id == xiaoZhuChannel.f31840id && Intrinsics.m3933a((Object) this.title, (Object) xiaoZhuChannel.title) && Intrinsics.m3933a(this.encodingThumbnails, xiaoZhuChannel.encodingThumbnails) && Intrinsics.m3933a((Object) this.avatarPath, (Object) xiaoZhuChannel.avatarPath);
    }

    @NotNull
    public final String getAvatarPath() {
        return this.avatarPath;
    }

    @Nullable
    public final List<XiaoZhuImg> getEncodingThumbnails() {
        return this.encodingThumbnails;
    }

    public final int getId() {
        return this.f31840id;
    }

    @NotNull
    public final String getImgUrl() {
        List<XiaoZhuImg> list = this.encodingThumbnails;
        if (list == null || !(!list.isEmpty())) {
            return "";
        }
        String b = Base64ImgUtil.m14598b(Intrinsics.m3930a(AppConst.XiaoZhuConfig.f28949c, (Object) this.encodingThumbnails.get(0).getData_url()));
        Intrinsics.m3926b(b, "{\n                Base64ImgUtil.pack(AppConst.XiaoZhuConfig.PIC_BASE_URL + encodingThumbnails[0].data_url)\n            }");
        return b;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31840id).hashCode();
        int hashCode2 = ((hashCode * 31) + this.title.hashCode()) * 31;
        List<XiaoZhuImg> list = this.encodingThumbnails;
        return ((hashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.avatarPath.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiaoZhuChannel(id=" + this.f31840id + ", title=" + this.title + ", encodingThumbnails=" + this.encodingThumbnails + ", avatarPath=" + this.avatarPath + ')';
    }
}
