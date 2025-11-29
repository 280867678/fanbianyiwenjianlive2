package com.slzhibo.library.model;

import com.blankj.utilcode.util.FileUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.io.Serializable;

public class CarDownloadEntity implements Serializable {
    public String animLocalPath;
    public String animalUrl;
    public String id;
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CarDownloadEntity{id='");
        stringBuilder.append(this.id);
        stringBuilder.append('\'');
        stringBuilder.append(", name='");
        stringBuilder.append(this.name);
        stringBuilder.append('\'');
        stringBuilder.append(", animLocalPath='");
        stringBuilder.append(this.animLocalPath);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
