package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class AnchorVideoEntity {
    public final String currentPage;
    public final int hasNextPage;
    public final List<C1025T> list;
    public final int totalPage;

    /* renamed from: com.cxw.hv_sgp.bean.AnchorVideoEntity$T */
    /* loaded from: classes5.dex */
    public static final class C1025T {
        public final int anchors_id;
        public final String anchors_img;
        public final String anchors_name;
        public final String description;
        public final int library_count;

        public C1025T(int i, String str, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "anchors_img");
            C1907tw.OooO0o0(str2, "anchors_name");
            C1907tw.OooO0o0(str3, "description");
            this.anchors_id = i;
            this.anchors_img = str;
            this.anchors_name = str2;
            this.description = str3;
            this.library_count = i2;
        }

        public static /* synthetic */ C1025T copy$default(C1025T t, int i, String str, String str2, String str3, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = t.anchors_id;
            }
            if ((i3 & 2) != 0) {
                str = t.anchors_img;
            }
            String str4 = str;
            if ((i3 & 4) != 0) {
                str2 = t.anchors_name;
            }
            String str5 = str2;
            if ((i3 & 8) != 0) {
                str3 = t.description;
            }
            String str6 = str3;
            if ((i3 & 16) != 0) {
                i2 = t.library_count;
            }
            return t.copy(i, str4, str5, str6, i2);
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

        public final C1025T copy(int i, String str, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "anchors_img");
            C1907tw.OooO0o0(str2, "anchors_name");
            C1907tw.OooO0o0(str3, "description");
            return new C1025T(i, str, str2, str3, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1025T)) {
                return false;
            }
            C1025T t = (C1025T) obj;
            return this.anchors_id == t.anchors_id && C1907tw.OooO00o(this.anchors_img, t.anchors_img) && C1907tw.OooO00o(this.anchors_name, t.anchors_name) && C1907tw.OooO00o(this.description, t.description) && this.library_count == t.library_count;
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
            return "T(anchors_id=" + this.anchors_id + ", anchors_img=" + this.anchors_img + ", anchors_name=" + this.anchors_name + ", description=" + this.description + ", library_count=" + this.library_count + ")";
        }
    }

    public AnchorVideoEntity(String str, int i, List<C1025T> list, int i2) {
        C1907tw.OooO0o0(str, "currentPage");
        C1907tw.OooO0o0(list, "list");
        this.currentPage = str;
        this.hasNextPage = i;
        this.list = list;
        this.totalPage = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnchorVideoEntity copy$default(AnchorVideoEntity anchorVideoEntity, String str, int i, List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = anchorVideoEntity.currentPage;
        }
        if ((i3 & 2) != 0) {
            i = anchorVideoEntity.hasNextPage;
        }
        if ((i3 & 4) != 0) {
            list = anchorVideoEntity.list;
        }
        if ((i3 & 8) != 0) {
            i2 = anchorVideoEntity.totalPage;
        }
        return anchorVideoEntity.copy(str, i, list, i2);
    }

    public final String component1() {
        return this.currentPage;
    }

    public final int component2() {
        return this.hasNextPage;
    }

    public final List<C1025T> component3() {
        return this.list;
    }

    public final int component4() {
        return this.totalPage;
    }

    public final AnchorVideoEntity copy(String str, int i, List<C1025T> list, int i2) {
        C1907tw.OooO0o0(str, "currentPage");
        C1907tw.OooO0o0(list, "list");
        return new AnchorVideoEntity(str, i, list, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorVideoEntity)) {
            return false;
        }
        AnchorVideoEntity anchorVideoEntity = (AnchorVideoEntity) obj;
        return C1907tw.OooO00o(this.currentPage, anchorVideoEntity.currentPage) && this.hasNextPage == anchorVideoEntity.hasNextPage && C1907tw.OooO00o(this.list, anchorVideoEntity.list) && this.totalPage == anchorVideoEntity.totalPage;
    }

    public final String getCurrentPage() {
        return this.currentPage;
    }

    public final int getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<C1025T> getList() {
        return this.list;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        String str = this.currentPage;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.hasNextPage) * 31;
        List<C1025T> list = this.list;
        if (list != null) {
            i = list.hashCode();
        }
        return ((hashCode + i) * 31) + this.totalPage;
    }

    public String toString() {
        return "AnchorVideoEntity(currentPage=" + this.currentPage + ", hasNextPage=" + this.hasNextPage + ", list=" + this.list + ", totalPage=" + this.totalPage + ")";
    }
}
