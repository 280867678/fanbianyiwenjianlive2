package com.tomatolive.library.model;

import com.blankj.utilcode.util.e;
import com.tomatolive.library.utils.GlideUtils;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class CarDownloadEntity implements Serializable {
    public String animLocalPath;
    public String id;
    public String imgUrl;
    public String name;
    public String onlineUrl;
    public String versionCode = "0";
    public String zipUrl;

    public String getCarFileName() {
        return e.d(this.zipUrl);
    }

    public String getOnlineUrl() {
        return GlideUtils.formatDownUrl(this.onlineUrl);
    }

    public String toString() {
        return "CarDownloadEntity{name='" + this.name + "', animLocalPath='" + this.animLocalPath + "'}";
    }
}
