package com.seven.movie.commondata.entity.model;

import com.common.use.util.TimeUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes10.dex */
public class NewerHome {
    @SerializedName("hotVods")
    List<VodItem> hotVodList;
    @SerializedName("newVods")
    List<VodItem> newVodList;
    List<PlateItem> plates;

    public boolean isEmpty() {
        List<VodItem> list = this.hotVodList;
        boolean z = list == null && list.size() == 0;
        List<VodItem> list2 = this.newVodList;
        return z && (list2 == null && list2.size() == 0) && (this.plates == null && this.hotVodList.size() == 0);
    }

    public List<VodItem> getHotVodList() {
        return this.hotVodList;
    }

    public void setHotVodList(List<VodItem> list) {
        this.hotVodList = list;
    }

    public List<VodItem> getNewVodList() {
        return this.newVodList;
    }

    public void setNewVodList(List<VodItem> list) {
        this.newVodList = list;
    }

    public List<PlateItem> getPlates() {
        return this.plates;
    }

    public void setPlates(List<PlateItem> list) {
        this.plates = list;
    }

    /* loaded from: classes10.dex */
    public static class VodItem {
        int duration;

        /* renamed from: id */
        long f1820id;
        String name;
        VodImgResource vodImgRs;

        public String getDurationData() {
            return TimeUtils.stringForTime(this.duration * 1000);
        }

        public int getDuration() {
            return this.duration;
        }

        public void setDuration(int i) {
            this.duration = i;
        }

        public long getId() {
            return this.f1820id;
        }

        public void setId(long j) {
            this.f1820id = j;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public VodImgResource getVodImgRs() {
            return this.vodImgRs;
        }

        public void setVodImgRs(VodImgResource vodImgResource) {
            this.vodImgRs = vodImgResource;
        }
    }

    /* loaded from: classes10.dex */
    public static class VodImgResource {
        String cycleLarge;
        String horizontalLarge;
        String horizontalPath;
        String verticalLarge;
        String verticallyPath;

        public String getHorizontalPath() {
            return this.horizontalPath;
        }

        public void setHorizontalPath(String str) {
            this.horizontalPath = str;
        }

        public String getVerticallyPath() {
            return this.verticallyPath;
        }

        public void setVerticallyPath(String str) {
            this.verticallyPath = str;
        }

        public String getCycleLarge() {
            return this.cycleLarge;
        }

        public void setCycleLarge(String str) {
            this.cycleLarge = str;
        }

        public String getHorizontalLarge() {
            return this.horizontalLarge;
        }

        public void setHorizontalLarge(String str) {
            this.horizontalLarge = str;
        }

        public String getVerticalLarge() {
            return this.verticalLarge;
        }

        public void setVerticalLarge(String str) {
            this.verticalLarge = str;
        }
    }

    /* loaded from: classes10.dex */
    public static class PlateItem {

        /* renamed from: id */
        long f1819id;
        String recommendCover;

        public long getId() {
            return this.f1819id;
        }

        public void setId(long j) {
            this.f1819id = j;
        }

        public String getRecommendCover() {
            return this.recommendCover;
        }

        public void setRecommendCover(String str) {
            this.recommendCover = str;
        }
    }
}
