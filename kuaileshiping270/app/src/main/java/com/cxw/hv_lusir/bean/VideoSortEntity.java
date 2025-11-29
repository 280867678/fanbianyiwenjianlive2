package com.cxw.hv_lusir.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class VideoSortEntity {
    public final C1011T data;
    public final int status;

    /* renamed from: com.cxw.hv_lusir.bean.VideoSortEntity$T */
    /* loaded from: classes4.dex */
    public static final class C1011T {
        public final List<Category> category;
        public final List<String> tags;

        /* renamed from: com.cxw.hv_lusir.bean.VideoSortEntity$T$Category */
        /* loaded from: classes4.dex */
        public static final class Category {
            public final String ico;

            /* renamed from: id */
            public final int f628id;
            public final String name;
            public final String tags;

            public Category(String str, int i, String str2, String str3) {
                C1907tw.OooO0o0(str, "ico");
                C1907tw.OooO0o0(str2, "name");
                C1907tw.OooO0o0(str3, "tags");
                this.ico = str;
                this.f628id = i;
                this.name = str2;
                this.tags = str3;
            }

            public static /* synthetic */ Category copy$default(Category category, String str, int i, String str2, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = category.ico;
                }
                if ((i2 & 2) != 0) {
                    i = category.f628id;
                }
                if ((i2 & 4) != 0) {
                    str2 = category.name;
                }
                if ((i2 & 8) != 0) {
                    str3 = category.tags;
                }
                return category.copy(str, i, str2, str3);
            }

            public final String component1() {
                return this.ico;
            }

            public final int component2() {
                return this.f628id;
            }

            public final String component3() {
                return this.name;
            }

            public final String component4() {
                return this.tags;
            }

            public final Category copy(String str, int i, String str2, String str3) {
                C1907tw.OooO0o0(str, "ico");
                C1907tw.OooO0o0(str2, "name");
                C1907tw.OooO0o0(str3, "tags");
                return new Category(str, i, str2, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Category)) {
                    return false;
                }
                Category category = (Category) obj;
                return C1907tw.OooO00o(this.ico, category.ico) && this.f628id == category.f628id && C1907tw.OooO00o(this.name, category.name) && C1907tw.OooO00o(this.tags, category.tags);
            }

            public final String getIco() {
                return this.ico;
            }

            public final int getId() {
                return this.f628id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getTags() {
                return this.tags;
            }

            public int hashCode() {
                String str = this.ico;
                int i = 0;
                int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f628id) * 31;
                String str2 = this.name;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.tags;
                if (str3 != null) {
                    i = str3.hashCode();
                }
                return hashCode2 + i;
            }

            public String toString() {
                return "Category(ico=" + this.ico + ", id=" + this.f628id + ", name=" + this.name + ", tags=" + this.tags + ")";
            }
        }

        public C1011T(List<Category> list, List<String> list2) {
            C1907tw.OooO0o0(list, "category");
            C1907tw.OooO0o0(list2, "tags");
            this.category = list;
            this.tags = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ C1011T copy$default(C1011T t, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = t.category;
            }
            if ((i & 2) != 0) {
                list2 = t.tags;
            }
            return t.copy(list, list2);
        }

        public final List<Category> component1() {
            return this.category;
        }

        public final List<String> component2() {
            return this.tags;
        }

        public final C1011T copy(List<Category> list, List<String> list2) {
            C1907tw.OooO0o0(list, "category");
            C1907tw.OooO0o0(list2, "tags");
            return new C1011T(list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1011T)) {
                return false;
            }
            C1011T t = (C1011T) obj;
            return C1907tw.OooO00o(this.category, t.category) && C1907tw.OooO00o(this.tags, t.tags);
        }

        public final List<Category> getCategory() {
            return this.category;
        }

        public final List<String> getTags() {
            return this.tags;
        }

        public int hashCode() {
            List<Category> list = this.category;
            int i = 0;
            int hashCode = (list != null ? list.hashCode() : 0) * 31;
            List<String> list2 = this.tags;
            if (list2 != null) {
                i = list2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "T(category=" + this.category + ", tags=" + this.tags + ")";
        }
    }

    public VideoSortEntity(C1011T t, int i) {
        C1907tw.OooO0o0(t, "data");
        this.data = t;
        this.status = i;
    }

    public static /* synthetic */ VideoSortEntity copy$default(VideoSortEntity videoSortEntity, C1011T t, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            t = videoSortEntity.data;
        }
        if ((i2 & 2) != 0) {
            i = videoSortEntity.status;
        }
        return videoSortEntity.copy(t, i);
    }

    public final C1011T component1() {
        return this.data;
    }

    public final int component2() {
        return this.status;
    }

    public final VideoSortEntity copy(C1011T t, int i) {
        C1907tw.OooO0o0(t, "data");
        return new VideoSortEntity(t, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSortEntity)) {
            return false;
        }
        VideoSortEntity videoSortEntity = (VideoSortEntity) obj;
        return C1907tw.OooO00o(this.data, videoSortEntity.data) && this.status == videoSortEntity.status;
    }

    public final C1011T getData() {
        return this.data;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        C1011T t = this.data;
        return ((t != null ? t.hashCode() : 0) * 31) + this.status;
    }

    public String toString() {
        return "VideoSortEntity(data=" + this.data + ", status=" + this.status + ")";
    }
}
