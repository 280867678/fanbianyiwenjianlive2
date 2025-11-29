package com.slzhibo.library.model;

import com.blankj.utilcode.util.FileUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.io.Serializable;

public class CarDownloadEntity implements Serializable {
    public String animLocalPath;
    public String animalUrl;

    /* renamed from: id */
    public String f1876id;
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
        return "CarDownloadEntity{id='" + this.f1876id + '\'' + ", name='" + this.name + '\'' + ", animLocalPath='" + this.animLocalPath + '\'' + '}';
    }
}
