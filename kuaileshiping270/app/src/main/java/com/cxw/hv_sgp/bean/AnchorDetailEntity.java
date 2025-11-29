package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class AnchorDetailEntity {
    public final Anchors anchors;
    public final String currentPage;
    public final int hasNextPage;
    public final List<C1027T> list;
    public final int total;
    public final int totalPage;

    /* loaded from: classes5.dex */
    public static final class Anchors {
        public final int anchors_id;
        public final String anchors_img;
        public final String anchors_name;
        public final String description;
        public final int library_count;

        public Anchors(int i, String str, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "anchors_img");
            C1907tw.OooO0o0(str2, "anchors_name");
            C1907tw.OooO0o0(str3, "description");
            this.anchors_id = i;
            this.anchors_img = str;
            this.anchors_name = str2;
            this.description = str3;
            this.library_count = i2;
        }

        public static /* synthetic */ Anchors copy$default(Anchors anchors, int i, String str, String str2, String str3, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = anchors.anchors_id;
            }
            if ((i3 & 2) != 0) {
                str = anchors.anchors_img;
            }
            String str4 = str;
            if ((i3 & 4) != 0) {
                str2 = anchors.anchors_name;
            }
            String str5 = str2;
            if ((i3 & 8) != 0) {
                str3 = anchors.description;
            }
            String str6 = str3;
            if ((i3 & 16) != 0) {
                i2 = anchors.library_count;
            }
            return anchors.copy(i, str4, str5, str6, i2);
        }

        public final int component1() {
            return this.anchors_id;
        }

        public final String component2() {
            return this.anchors_img;
        }

        public final String component3() {
            return this.anchors_name;
        }

        public final String component4() {
            return this.description;
        }

        public final int component5() {
            return this.library_count;
        }

        public final Anchors copy(int i, String str, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "anchors_img");
            C1907tw.OooO0o0(str2, "anchors_name");
            C1907tw.OooO0o0(str3, "description");
            return new Anchors(i, str, str2, str3, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Anchors)) {
                return false;
            }
            Anchors anchors = (Anchors) obj;
            return this.anchors_id == anchors.anchors_id && C1907tw.OooO00o(this.anchors_img, anchors.anchors_img) && C1907tw.OooO00o(this.anchors_name, anchors.anchors_name) && C1907tw.OooO00o(this.description, anchors.description) && this.library_count == anchors.library_count;
        }

        public final int getAnchors_id() {
            return this.anchors_id;
        }

        public final String getAnchors_img() {
            return this.anchors_img;
        }

        public final String getAnchors_name() {
            return this.anchors_name;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getLibrary_count() {
            return this.library_count;
        }

        public int hashCode() {
            int i = this.anchors_id * 31;
            String str = this.anchors_img;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.anchors_name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.description;
            if (str3 != null) {
                i2 = str3.hashCode();
            }
            return ((hashCode2 + i2) * 31) + this.library_count;
        }

        public String toString() {
            return "Anchors(anchors_id=" + this.anchors_id + ", anchors_img=" + this.anchors_img + ", anchors_name=" + this.anchors_name + ", description=" + this.description + ", library_count=" + this.library_count + ")";
        }
    }

    public AnchorDetailEntity(Anchors anchors, String str, int i, List<C1027T> list, int i2, int i3) {
        C1907tw.OooO0o0(anchors, "anchors");
        C1907tw.OooO0o0(str, "currentPage");
        C1907tw.OooO0o0(list, "list");
        this.anchors = anchors;
        this.currentPage = str;
        this.hasNextPage = i;
        this.list = list;
        this.total = i2;
        this.totalPage = i3;
    }

    public static /* synthetic */ AnchorDetailEntity copy$default(AnchorDetailEntity anchorDetailEntity, Anchors anchors, String str, int i, List list, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            anchors = anchorDetailEntity.anchors;
        }
        if ((i4 & 2) != 0) {
            str = anchorDetailEntity.currentPage;
        }
        String str2 = str;
        if ((i4 & 4) != 0) {
            i = anchorDetailEntity.hasNextPage;
        }
        int i5 = i;
        List<C1027T> list2 = list;
        if ((i4 & 8) != 0) {
            list2 = anchorDetailEntity.list;
        }
        List list3 = list2;
        if ((i4 & 16) != 0) {
            i2 = anchorDetailEntity.total;
        }
        int i6 = i2;
        if ((i4 & 32) != 0) {
            i3 = anchorDetailEntity.totalPage;
        }
        return anchorDetailEntity.copy(anchors, str2, i5, list3, i6, i3);
    }

    public final Anchors component1() {
        return this.anchors;
    }

    public final String component2() {
        return this.currentPage;
    }

    public final int component3() {
        return this.hasNextPage;
    }

    public final List<C1027T> component4() {
        return this.list;
    }

    public final int component5() {
        return this.total;
    }

    public final int component6() {
        return this.totalPage;
    }

    public final AnchorDetailEntity copy(Anchors anchors, String str, int i, List<C1027T> list, int i2, int i3) {
        C1907tw.OooO0o0(anchors, "anchors");
        C1907tw.OooO0o0(str, "currentPage");
        C1907tw.OooO0o0(list, "list");
        return new AnchorDetailEntity(anchors, str, i, list, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorDetailEntity)) {
            return false;
        }
        AnchorDetailEntity anchorDetailEntity = (AnchorDetailEntity) obj;
        return C1907tw.OooO00o(this.anchors, anchorDetailEntity.anchors) && C1907tw.OooO00o(this.currentPage, anchorDetailEntity.currentPage) && this.hasNextPage == anchorDetailEntity.hasNextPage && C1907tw.OooO00o(this.list, anchorDetailEntity.list) && this.total == anchorDetailEntity.total && this.totalPage == anchorDetailEntity.totalPage;
    }

    public final Anchors getAnchors() {
        return this.anchors;
    }

    public final String getCurrentPage() {
        return this.currentPage;
    }

    public final int getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<C1027T> getList() {
        return this.list;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        Anchors anchors = this.anchors;
        int i = 0;
        int hashCode = (anchors != null ? anchors.hashCode() : 0) * 31;
        String str = this.currentPage;
        int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.hasNextPage) * 31;
        List<C1027T> list = this.list;
        if (list != null) {
            i = list.hashCode();
        }
        return ((((hashCode2 + i) * 31) + this.total) * 31) + this.totalPage;
    }

    public String toString() {
        return "AnchorDetailEntity(anchors=" + this.anchors + ", currentPage=" + this.currentPage + ", hasNextPage=" + this.hasNextPage + ", list=" + this.list + ", total=" + this.total + ", totalPage=" + this.totalPage + ")";
    }
}
