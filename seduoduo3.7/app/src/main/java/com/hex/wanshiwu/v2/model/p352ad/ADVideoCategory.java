package com.hex.wanshiwu.v2.model.p352ad;

import com.fanchen.imovie.entity.VideoCategory;
import com.hex.wanshiwu.v2.util.ImgPathUtils;

/* renamed from: com.hex.wanshiwu.v2.model.ad.ADVideoCategory */
/* loaded from: classes2.dex */
public class ADVideoCategory extends VideoCategory {
    public static final int TYPE_AD = -329;
    public String pkgName;

    public ADVideoCategory() {
    }

    @Override // com.fanchen.imovie.entity.VideoCategory
    public String getJxUrl() {
        return ImgPathUtils.m8924a(this.jxUrl);
    }

    @Override // com.fanchen.imovie.entity.VideoCategory
    public String getTitle() {
        return this.title;
    }

    @Override // com.fanchen.imovie.entity.VideoCategory
    public int getType() {
        return TYPE_AD;
    }

    @Override // com.fanchen.imovie.entity.VideoCategory
    public String getUrl() {
        return this.url;
    }

    public ADVideoCategory(String str, String str2, String str3, String str4) {
        this.title = str;
        this.url = str2;
        this.jxUrl = str3;
        this.pkgName = str4;
    }
}
