package com.slzhibo.library.model;

import com.blankj.utilcode.util.FileUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.io.Serializable;

/* loaded from: classes6.dex */
public class CarDownloadEntity implements Serializable {
    public String animLocalPath;
    public String animalUrl;

    /* renamed from: id */
    public String f3088id;
    public String imgUrl;
    public String name;
    public String versionCode = "0";

    public String getCarFileName() {
        return FileUtils.getFileNameNoExtension(this.animalUrl);
    }

    public String getAnimalUrl() {
        return GlideUtils.formatDownUrl(this.animalUrl);
    }

    public String toString() {
        return "CarDownloadEntity{id='" + this.f3088id + "', name='" + this.name + "', animLocalPath='" + this.animLocalPath + "'}";
    }
}
