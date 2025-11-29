package com.tomatolive.library.model;

import com.blankj.utilcode.util.C3706w;
import com.tomatolive.library.utils.GlideUtils;
import java.io.Serializable;

/* loaded from: classes5.dex */
public class CarDownloadEntity implements Serializable {
    public String animLocalPath;
    public String animalUrl;

    /* renamed from: id */
    public String f48988id;
    public String imgUrl;
    public String name;
    public String versionCode = "0";

    public String getCarFileName() {
        return C3706w.m58009y(this.animalUrl);
    }

    public String getAnimalUrl() {
        return GlideUtils.formatDownUrl(this.animalUrl);
    }

    public String toString() {
        return "CarDownloadEntity{id='" + this.f48988id + "', name='" + this.name + "', animLocalPath='" + this.animLocalPath + "'}";
    }
}
