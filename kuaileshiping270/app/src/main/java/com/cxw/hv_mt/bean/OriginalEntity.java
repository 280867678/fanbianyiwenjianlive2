package com.cxw.hv_mt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class OriginalEntity {
    public final List<Data> data;
    public final String domain;
    public final int total;

    /* loaded from: classes5.dex */
    public static final class Data {
        public final int contentId;
        public final String contentName;
        public final String coverImg;
        public final String headImg;
        public final String info;
        public final int mark;
        public final int sortNum;
        public final int type;
        public final List<CoverTitleEntity> videoList;
        public final int videoNum;

        public Data(int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, List<CoverTitleEntity> list, int i5) {
            C1907tw.OooO0o0(str, "contentName");
            C1907tw.OooO0o0(str2, "coverImg");
            C1907tw.OooO0o0(str3, "headImg");
            C1907tw.OooO0o0(str4, "info");
            C1907tw.OooO0o0(list, "videoList");
            this.contentId = i;
            this.contentName = str;
            this.coverImg = str2;
            this.headImg = str3;
            this.info = str4;
            this.mark = i2;
            this.sortNum = i3;
            this.type = i4;
            this.videoList = list;
            this.videoNum = i5;
        }

        public final int component1() {
            return this.contentId;
        }

        public final int component10() {
            return this.videoNum;
        }

        public final String component2() {
            return this.contentName;
        }

        public final String component3() {
            return this.coverImg;
        }

        public final String component4() {
            return this.headImg;
        }

        public final String component5() {
            return this.info;
        }

        public final int component6() {
            return this.mark;
        }

        public final int component7() {
            return this.sortNum;
        }

        public final int component8() {
            return this.type;
        }

        public final List<CoverTitleEntity> component9() {
            return this.videoList;
        }

        public final Data copy(int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, List<CoverTitleEntity> list, int i5) {
            C1907tw.OooO0o0(str, "contentName");
            C1907tw.OooO0o0(str2, "coverImg");
            C1907tw.OooO0o0(str3, "headImg");
            C1907tw.OooO0o0(str4, "info");
            C1907tw.OooO0o0(list, "videoList");
            return new Data(i, str, str2, str3, str4, i2, i3, i4, list, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return this.contentId == data.contentId && C1907tw.OooO00o(this.contentName, data.contentName) && C1907tw.OooO00o(this.coverImg, data.coverImg) && C1907tw.OooO00o(this.headImg, data.headImg) && C1907tw.OooO00o(this.info, data.info) && this.mark == data.mark && this.sortNum == data.sortNum && this.type == data.type && C1907tw.OooO00o(this.videoList, data.videoList) && this.videoNum == data.videoNum;
        }

        public final int getContentId() {
            return this.contentId;
        }

        public final String getContentName() {
            return this.contentName;
        }

        public final String getCoverImg() {
            return this.coverImg;
        }

        public final String getHeadImg() {
            return this.headImg;
        }

        public final String getInfo() {
            return this.info;
        }

        public final int getMark() {
            return this.mark;
        }

        public final int getSortNum() {
            return this.sortNum;
        }

        public final int getType() {
            return this.type;
        }

        public final List<CoverTitleEntity> getVideoList() {
            return this.videoList;
        }

        public final int getVideoNum() {
            return this.videoNum;
        }

        public int hashCode() {
            int i = this.contentId * 31;
            String str = this.contentName;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.coverImg;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.headImg;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.info;
            int hashCode4 = (((((((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.mark) * 31) + this.sortNum) * 31) + this.type) * 31;
            List<CoverTitleEntity> list = this.videoList;
            if (list != null) {
                i2 = list.hashCode();
            }
            return ((hashCode4 + i2) * 31) + this.videoNum;
        }

        public String toString() {
            return "Data(contentId=" + this.contentId + ", contentName=" + this.contentName + ", coverImg=" + this.coverImg + ", headImg=" + this.headImg + ", info=" + this.info + ", mark=" + this.mark + ", sortNum=" + this.sortNum + ", type=" + this.type + ", videoList=" + this.videoList + ", videoNum=" + this.videoNum + ")";
        }
    }

    public OriginalEntity(List<Data> list, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
        this.total = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OriginalEntity copy$default(OriginalEntity originalEntity, List list, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = originalEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = originalEntity.domain;
        }
        if ((i2 & 4) != 0) {
            i = originalEntity.total;
        }
        return originalEntity.copy(list, str, i);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final int component3() {
        return this.total;
    }

    public final OriginalEntity copy(List<Data> list, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new OriginalEntity(list, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OriginalEntity)) {
            return false;
        }
        OriginalEntity originalEntity = (OriginalEntity) obj;
        return C1907tw.OooO00o(this.data, originalEntity.data) && C1907tw.OooO00o(this.domain, originalEntity.domain) && this.total == originalEntity.total;
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        List<Data> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return ((hashCode + i) * 31) + this.total;
    }

    public String toString() {
        return "OriginalEntity(data=" + this.data + ", domain=" + this.domain + ", total=" + this.total + ")";
    }
}
