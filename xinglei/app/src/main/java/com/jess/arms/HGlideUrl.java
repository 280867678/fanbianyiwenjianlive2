package com.jess.arms;

import android.text.TextUtils;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.Headers;
import java.net.URL;

/* loaded from: classes7.dex */
public class HGlideUrl extends GlideUrl {
    private boolean ignoreParam;
    private String imgUrl;

    public HGlideUrl(String str) {
        super(str);
        this.imgUrl = str;
    }

    public HGlideUrl(String str, boolean z) {
        super(str);
        this.imgUrl = str;
        this.ignoreParam = z;
    }

    public HGlideUrl(String str, Headers headers) {
        super(str, headers);
        this.imgUrl = str;
    }

    @Override // com.bumptech.glide.load.model.GlideUrl
    public String getCacheKey() {
        if (TextUtils.isEmpty(this.imgUrl)) {
            return super.getCacheKey();
        }
        return fetchHImgPath();
    }

    public String fetchHImgPath() {
        try {
            if (this.imgUrl.contains("?") || this.ignoreParam) {
                return new URL(this.imgUrl).getPath().substring(1);
            }
            return this.imgUrl;
        } catch (Exception e) {
            e.printStackTrace();
            return this.imgUrl;
        }
    }
}
