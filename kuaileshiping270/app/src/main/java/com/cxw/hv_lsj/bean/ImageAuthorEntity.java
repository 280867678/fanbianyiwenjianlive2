package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ImageAuthorEntity {
    public final List<Data> data2;
    public final String domain;
    public final int total;

    /* loaded from: classes4.dex */
    public static final class Data {
        public final boolean isAttention;
        public final String logo;
        public final String nickName;
        public final int userId;

        public Data(boolean z, String str, String str2, int i) {
            C1907tw.OooO0o0(str, "logo");
            C1907tw.OooO0o0(str2, "nickName");
            this.isAttention = z;
            this.logo = str;
            this.nickName = str2;
            this.userId = i;
        }

        public static /* synthetic */ Data copy$default(Data data, boolean z, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = data.isAttention;
            }
            if ((i2 & 2) != 0) {
                str = data.logo;
            }
            if ((i2 & 4) != 0) {
                str2 = data.nickName;
            }
            if ((i2 & 8) != 0) {
                i = data.userId;
            }
            return data.copy(z, str, str2, i);
        }

        public final boolean component1() {
            return this.isAttention;
        }

        public final String component2() {
            return this.logo;
        }

        public final String component3() {
            return this.nickName;
        }

        public final int component4() {
            return this.userId;
        }

        public final Data copy(boolean z, String str, String str2, int i) {
            C1907tw.OooO0o0(str, "logo");
            C1907tw.OooO0o0(str2, "nickName");
            return new Data(z, str, str2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return this.isAttention == data.isAttention && C1907tw.OooO00o(this.logo, data.logo) && C1907tw.OooO00o(this.nickName, data.nickName) && this.userId == data.userId;
        }

        public final String getLogo() {
            return this.logo;
        }

        public final String getNickName() {
            return this.nickName;
        }

        public final int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            boolean z = this.isAttention;
            if (z) {
                z = true;
            }
            int i = z ? 1 : 0;
            int i2 = z ? 1 : 0;
            int i3 = i * 31;
            String str = this.logo;
            int i4 = 0;
            int hashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.nickName;
            if (str2 != null) {
                i4 = str2.hashCode();
            }
            return ((hashCode + i4) * 31) + this.userId;
        }

        public final boolean isAttention() {
            return this.isAttention;
        }

        public String toString() {
            return "Data(isAttention=" + this.isAttention + ", logo=" + this.logo + ", nickName=" + this.nickName + ", userId=" + this.userId + ")";
        }
    }

    public ImageAuthorEntity(List<Data> list, String str, int i) {
        C1907tw.OooO0o0(list, "data2");
        C1907tw.OooO0o0(str, "domain");
        this.data2 = list;
        this.domain = str;
        this.total = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageAuthorEntity copy$default(ImageAuthorEntity imageAuthorEntity, List list, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = imageAuthorEntity.data2;
        }
        if ((i2 & 2) != 0) {
            str = imageAuthorEntity.domain;
        }
        if ((i2 & 4) != 0) {
            i = imageAuthorEntity.total;
        }
        return imageAuthorEntity.copy(list, str, i);
    }

    public final List<Data> component1() {
        return this.data2;
    }

    public final String component2() {
        return this.domain;
    }

    public final int component3() {
        return this.total;
    }

    public final ImageAuthorEntity copy(List<Data> list, String str, int i) {
        C1907tw.OooO0o0(list, "data2");
        C1907tw.OooO0o0(str, "domain");
        return new ImageAuthorEntity(list, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageAuthorEntity)) {
            return false;
        }
        ImageAuthorEntity imageAuthorEntity = (ImageAuthorEntity) obj;
        return C1907tw.OooO00o(this.data2, imageAuthorEntity.data2) && C1907tw.OooO00o(this.domain, imageAuthorEntity.domain) && this.total == imageAuthorEntity.total;
    }

    public final List<Data> getData2() {
        return this.data2;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        List<Data> list = this.data2;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return ((hashCode + i) * 31) + this.total;
    }

    public String toString() {
        return "ImageAuthorEntity(data2=" + this.data2 + ", domain=" + this.domain + ", total=" + this.total + ")";
    }
}
