package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ImageMoreBean {
    public final List<Data> data;
    public final String domain;

    /* loaded from: classes4.dex */
    public static final class Data {
        public final String coverImg;
        public final int imgNums;
        public final int portrayId;
        public final String title;
        public final int userId;

        public Data(String str, int i, int i2, String str2, int i3) {
            C1907tw.OooO0o0(str, "coverImg");
            C1907tw.OooO0o0(str2, "title");
            this.coverImg = str;
            this.imgNums = i;
            this.portrayId = i2;
            this.title = str2;
            this.userId = i3;
        }

        public static /* synthetic */ Data copy$default(Data data, String str, int i, int i2, String str2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = data.coverImg;
            }
            if ((i4 & 2) != 0) {
                i = data.imgNums;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                i2 = data.portrayId;
            }
            int i6 = i2;
            if ((i4 & 8) != 0) {
                str2 = data.title;
            }
            String str3 = str2;
            if ((i4 & 16) != 0) {
                i3 = data.userId;
            }
            return data.copy(str, i5, i6, str3, i3);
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

        public final Data copy(String str, int i, int i2, String str2, int i3) {
            C1907tw.OooO0o0(str, "coverImg");
            C1907tw.OooO0o0(str2, "title");
            return new Data(str, i, i2, str2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.coverImg, data.coverImg) && this.imgNums == data.imgNums && this.portrayId == data.portrayId && C1907tw.OooO00o(this.title, data.title) && this.userId == data.userId;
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
            return "Data(coverImg=" + this.coverImg + ", imgNums=" + this.imgNums + ", portrayId=" + this.portrayId + ", title=" + this.title + ", userId=" + this.userId + ")";
        }
    }

    public ImageMoreBean(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageMoreBean copy$default(ImageMoreBean imageMoreBean, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = imageMoreBean.data;
        }
        if ((i & 2) != 0) {
            str = imageMoreBean.domain;
        }
        return imageMoreBean.copy(list, str);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final ImageMoreBean copy(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new ImageMoreBean(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageMoreBean)) {
            return false;
        }
        ImageMoreBean imageMoreBean = (ImageMoreBean) obj;
        return C1907tw.OooO00o(this.data, imageMoreBean.data) && C1907tw.OooO00o(this.domain, imageMoreBean.domain);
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
        return "ImageMoreBean(data=" + this.data + ", domain=" + this.domain + ")";
    }
}
