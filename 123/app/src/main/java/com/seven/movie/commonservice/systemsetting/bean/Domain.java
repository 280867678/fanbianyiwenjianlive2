package com.seven.movie.commonservice.systemsetting.bean;

import com.common.use.util.ArrayUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class Domain {
    private List<String> img_addr;
    private List<String> video_addr;

    public List<String> getVideo_addr() {
        ArrayList arrayList = new ArrayList();
        if (ArrayUtils.isNotEmpty(this.video_addr)) {
            arrayList.addAll(this.video_addr);
        }
        return arrayList;
    }

    public void setVideo_addr(List<String> list) {
        this.video_addr = list;
    }

    public List<String> getImg_addr() {
        ArrayList arrayList = new ArrayList();
        if (ArrayUtils.isNotEmpty(this.img_addr)) {
            arrayList.addAll(this.img_addr);
        }
        return arrayList;
    }

    public void setImg_addr(List<String> list) {
        this.img_addr = list;
    }
}
