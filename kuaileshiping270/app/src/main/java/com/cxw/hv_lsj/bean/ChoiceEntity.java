package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ChoiceEntity {
    public final String domain;
    public final List<Data> list;

    /* loaded from: classes4.dex */
    public static final class Data {
        public final int choiceId;
        public final String choiceTitle;
        public final int choiceType;
        public final String coverImg;
        public final String createdAt;

        /* renamed from: id */
        public final String f584id;
        public final int newVideoNum;
        public final int sortNum;
        public final boolean status;
        public final String updatedAt;
        public final int videoNum;

        public Data(int i, String str, int i2, String str2, String str3, String str4, int i3, int i4, boolean z, String str5, int i5) {
            C1907tw.OooO0o0(str, "choiceTitle");
            C1907tw.OooO0o0(str2, "coverImg");
            C1907tw.OooO0o0(str3, "createdAt");
            C1907tw.OooO0o0(str4, "id");
            C1907tw.OooO0o0(str5, "updatedAt");
            this.choiceId = i;
            this.choiceTitle = str;
            this.choiceType = i2;
            this.coverImg = str2;
            this.createdAt = str3;
            this.f584id = str4;
            this.newVideoNum = i3;
            this.sortNum = i4;
            this.status = z;
            this.updatedAt = str5;
            this.videoNum = i5;
        }

        public final int component1() {
            return this.choiceId;
        }

        public final String component10() {
            return this.updatedAt;
        }

        public final int component11() {
            return this.videoNum;
        }

        public final String component2() {
            return this.choiceTitle;
        }

        public final int component3() {
            return this.choiceType;
        }

        public final String component4() {
            return this.coverImg;
        }

        public final String component5() {
            return this.createdAt;
        }

        public final String component6() {
            return this.f584id;
        }

        public final int component7() {
            return this.newVideoNum;
        }

        public final int component8() {
            return this.sortNum;
        }

        public final boolean component9() {
            return this.status;
        }

        public final Data copy(int i, String str, int i2, String str2, String str3, String str4, int i3, int i4, boolean z, String str5, int i5) {
            C1907tw.OooO0o0(str, "choiceTitle");
            C1907tw.OooO0o0(str2, "coverImg");
            C1907tw.OooO0o0(str3, "createdAt");
            C1907tw.OooO0o0(str4, "id");
            C1907tw.OooO0o0(str5, "updatedAt");
            return new Data(i, str, i2, str2, str3, str4, i3, i4, z, str5, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return this.choiceId == data.choiceId && C1907tw.OooO00o(this.choiceTitle, data.choiceTitle) && this.choiceType == data.choiceType && C1907tw.OooO00o(this.coverImg, data.coverImg) && C1907tw.OooO00o(this.createdAt, data.createdAt) && C1907tw.OooO00o(this.f584id, data.f584id) && this.newVideoNum == data.newVideoNum && this.sortNum == data.sortNum && this.status == data.status && C1907tw.OooO00o(this.updatedAt, data.updatedAt) && this.videoNum == data.videoNum;
        }

        public final int getChoiceId() {
            return this.choiceId;
        }

        public final String getChoiceTitle() {
            return this.choiceTitle;
        }

        public final int getChoiceType() {
            return this.choiceType;
        }

        public final String getCoverImg() {
            return this.coverImg;
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final String getId() {
            return this.f584id;
        }

        public final int getNewVideoNum() {
            return this.newVideoNum;
        }

        public final int getSortNum() {
            return this.sortNum;
        }

        public final boolean getStatus() {
            return this.status;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final int getVideoNum() {
            return this.videoNum;
        }

        public int hashCode() {
            int i = this.choiceId * 31;
            String str = this.choiceTitle;
            int i2 = 0;
            int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.choiceType) * 31;
            String str2 = this.coverImg;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.createdAt;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f584id;
            int hashCode4 = (((((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.newVideoNum) * 31) + this.sortNum) * 31;
            boolean z = this.status;
            if (z) {
                z = true;
            }
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            int i5 = (hashCode4 + i3) * 31;
            String str5 = this.updatedAt;
            if (str5 != null) {
                i2 = str5.hashCode();
            }
            return ((i5 + i2) * 31) + this.videoNum;
        }

        public String toString() {
            return "Data(choiceId=" + this.choiceId + ", choiceTitle=" + this.choiceTitle + ", choiceType=" + this.choiceType + ", coverImg=" + this.coverImg + ", createdAt=" + this.createdAt + ", id=" + this.f584id + ", newVideoNum=" + this.newVideoNum + ", sortNum=" + this.sortNum + ", status=" + this.status + ", updatedAt=" + this.updatedAt + ", videoNum=" + this.videoNum + ")";
        }
    }

    public ChoiceEntity(String str, List<Data> list) {
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list, "list");
        this.domain = str;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChoiceEntity copy$default(ChoiceEntity choiceEntity, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = choiceEntity.domain;
        }
        if ((i & 2) != 0) {
            list = choiceEntity.list;
        }
        return choiceEntity.copy(str, list);
    }

    public final String component1() {
        return this.domain;
    }

    public final List<Data> component2() {
        return this.list;
    }

    public final ChoiceEntity copy(String str, List<Data> list) {
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list, "list");
        return new ChoiceEntity(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChoiceEntity)) {
            return false;
        }
        ChoiceEntity choiceEntity = (ChoiceEntity) obj;
        return C1907tw.OooO00o(this.domain, choiceEntity.domain) && C1907tw.OooO00o(this.list, choiceEntity.list);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final List<Data> getList() {
        return this.list;
    }

    public int hashCode() {
        String str = this.domain;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<Data> list = this.list;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ChoiceEntity(domain=" + this.domain + ", list=" + this.list + ")";
    }
}
