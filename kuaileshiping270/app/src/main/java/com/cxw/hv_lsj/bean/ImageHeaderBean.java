package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ImageHeaderBean {
    public final List<Data> data;
    public final String domain;

    /* loaded from: classes4.dex */
    public static final class Data {
        public final int showType;
        public final int stationId;
        public final String stationName;
        public final List<StationPortray> stationPortrayList;

        /* loaded from: classes4.dex */
        public static final class StationPortray {
            public final String coverImg;
            public final int imgNums;
            public final int portrayId;
            public final String title;
            public final int userId;

            public StationPortray(String str, int i, int i2, String str2, int i3) {
                C1907tw.OooO0o0(str, "coverImg");
                C1907tw.OooO0o0(str2, "title");
                this.coverImg = str;
                this.imgNums = i;
                this.portrayId = i2;
                this.title = str2;
                this.userId = i3;
            }

            public static /* synthetic */ StationPortray copy$default(StationPortray stationPortray, String str, int i, int i2, String str2, int i3, int i4, Object obj) {
                if ((i4 & 1) != 0) {
                    str = stationPortray.coverImg;
                }
                if ((i4 & 2) != 0) {
                    i = stationPortray.imgNums;
                }
                int i5 = i;
                if ((i4 & 4) != 0) {
                    i2 = stationPortray.portrayId;
                }
                int i6 = i2;
                if ((i4 & 8) != 0) {
                    str2 = stationPortray.title;
                }
                String str3 = str2;
                if ((i4 & 16) != 0) {
                    i3 = stationPortray.userId;
                }
                return stationPortray.copy(str, i5, i6, str3, i3);
            }

            public final String component1() {
                return this.coverImg;
            }

            public final int component2() {
                return this.imgNums;
            }

            public final int component3() {
                return this.portrayId;
            }

            public final String component4() {
                return this.title;
            }

            public final int component5() {
                return this.userId;
            }

            public final StationPortray copy(String str, int i, int i2, String str2, int i3) {
                C1907tw.OooO0o0(str, "coverImg");
                C1907tw.OooO0o0(str2, "title");
                return new StationPortray(str, i, i2, str2, i3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StationPortray)) {
                    return false;
                }
                StationPortray stationPortray = (StationPortray) obj;
                return C1907tw.OooO00o(this.coverImg, stationPortray.coverImg) && this.imgNums == stationPortray.imgNums && this.portrayId == stationPortray.portrayId && C1907tw.OooO00o(this.title, stationPortray.title) && this.userId == stationPortray.userId;
            }

            public final String getCoverImg() {
                return this.coverImg;
            }

            public final int getImgNums() {
                return this.imgNums;
            }

            public final int getPortrayId() {
                return this.portrayId;
            }

            public final String getTitle() {
                return this.title;
            }

            public final int getUserId() {
                return this.userId;
            }

            public int hashCode() {
                String str = this.coverImg;
                int i = 0;
                int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.imgNums) * 31) + this.portrayId) * 31;
                String str2 = this.title;
                if (str2 != null) {
                    i = str2.hashCode();
                }
                return ((hashCode + i) * 31) + this.userId;
            }

            public String toString() {
                return "StationPortray(coverImg=" + this.coverImg + ", imgNums=" + this.imgNums + ", portrayId=" + this.portrayId + ", title=" + this.title + ", userId=" + this.userId + ")";
            }
        }

        public Data(int i, int i2, String str, List<StationPortray> list) {
            C1907tw.OooO0o0(str, "stationName");
            C1907tw.OooO0o0(list, "stationPortrayList");
            this.showType = i;
            this.stationId = i2;
            this.stationName = str;
            this.stationPortrayList = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data copy$default(Data data, int i, int i2, String str, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = data.showType;
            }
            if ((i3 & 2) != 0) {
                i2 = data.stationId;
            }
            if ((i3 & 4) != 0) {
                str = data.stationName;
            }
            if ((i3 & 8) != 0) {
                list = data.stationPortrayList;
            }
            return data.copy(i, i2, str, list);
        }

        public final int component1() {
            return this.showType;
        }

        public final int component2() {
            return this.stationId;
        }

        public final String component3() {
            return this.stationName;
        }

        public final List<StationPortray> component4() {
            return this.stationPortrayList;
        }

        public final Data copy(int i, int i2, String str, List<StationPortray> list) {
            C1907tw.OooO0o0(str, "stationName");
            C1907tw.OooO0o0(list, "stationPortrayList");
            return new Data(i, i2, str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return this.showType == data.showType && this.stationId == data.stationId && C1907tw.OooO00o(this.stationName, data.stationName) && C1907tw.OooO00o(this.stationPortrayList, data.stationPortrayList);
        }

        public final int getShowType() {
            return this.showType;
        }

        public final int getStationId() {
            return this.stationId;
        }

        public final String getStationName() {
            return this.stationName;
        }

        public final List<StationPortray> getStationPortrayList() {
            return this.stationPortrayList;
        }

        public int hashCode() {
            int i = ((this.showType * 31) + this.stationId) * 31;
            String str = this.stationName;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            List<StationPortray> list = this.stationPortrayList;
            if (list != null) {
                i2 = list.hashCode();
            }
            return hashCode + i2;
        }

        public String toString() {
            return "Data(showType=" + this.showType + ", stationId=" + this.stationId + ", stationName=" + this.stationName + ", stationPortrayList=" + this.stationPortrayList + ")";
        }
    }

    public ImageHeaderBean(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageHeaderBean copy$default(ImageHeaderBean imageHeaderBean, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = imageHeaderBean.data;
        }
        if ((i & 2) != 0) {
            str = imageHeaderBean.domain;
        }
        return imageHeaderBean.copy(list, str);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final ImageHeaderBean copy(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new ImageHeaderBean(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageHeaderBean)) {
            return false;
        }
        ImageHeaderBean imageHeaderBean = (ImageHeaderBean) obj;
        return C1907tw.OooO00o(this.data, imageHeaderBean.data) && C1907tw.OooO00o(this.domain, imageHeaderBean.domain);
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public int hashCode() {
        List<Data> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ImageHeaderBean(data=" + this.data + ", domain=" + this.domain + ")";
    }
}
