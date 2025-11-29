package com.slzhibo.library.utils.picker;

import com.slzhibo.library.model.HJProductContentEntity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class ImageSet implements Serializable {
    public static final String ID_ALL_MEDIA = "-1";
    public static final String ID_ALL_VIDEO = "-2";
    public int count;
    public HJProductContentEntity cover;
    public String coverPath;
    public String id;
    public ArrayList<HJProductContentEntity> imageItems;
    public boolean isSelected = false;
    public String name;

    public boolean equals(Object obj) {
        ImageSet imageSet = (ImageSet) obj;
        if (this == obj) {
            return true;
        }
        String str = this.id;
        if (!(str == null || imageSet == null)) {
            String str2 = imageSet.id;
            if (str2 != null) {
                return str.equals(str2);
            }
        }
        return super.equals(obj);
    }

    public ImageSet copy() {
        ImageSet imageSet = new ImageSet();
        imageSet.name = this.name;
        imageSet.coverPath = this.coverPath;
        imageSet.cover = this.cover;
        imageSet.isSelected = this.isSelected;
        imageSet.imageItems = new ArrayList();
        imageSet.imageItems.addAll(this.imageItems);
        return imageSet;
    }

    public ImageSet copy(boolean z) {
        ImageSet imageSet = new ImageSet();
        imageSet.name = this.name;
        imageSet.coverPath = this.coverPath;
        imageSet.cover = this.cover;
        imageSet.isSelected = this.isSelected;
        imageSet.imageItems = new ArrayList();
        ArrayList arrayList = this.imageItems;
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = this.imageItems.iterator();
            while (it.hasNext()) {
                HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) it.next();
                if (!z || !hJProductContentEntity.isVideo()) {
                    imageSet.imageItems.add(hJProductContentEntity.copy());
                }
            }
        }
        return imageSet;
    }

    public static ImageSet allImageSet(String str) {
        ImageSet imageSet = new ImageSet();
        imageSet.id = "-1";
        imageSet.name = str;
        return imageSet;
    }

    public boolean isAllMedia() {
        String str = this.id;
        if (str != null) {
            if (!str.equals("-1")) {
                return false;
            }
        }
        return true;
    }

    public boolean isAllVideo() {
        String str = this.id;
        return str != null && str.equals("-2");
    }
}
