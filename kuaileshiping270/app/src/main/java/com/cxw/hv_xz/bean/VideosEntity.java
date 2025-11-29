package com.cxw.hv_xz.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class VideosEntity {
    public final int lower;
    public final int total;
    public final int upper;
    public final List<Video> videos;

    /* loaded from: classes5.dex */
    public static final class Video {
        public final int baseFavorites;
        public final int baseViews;
        public final String createdAt;
        public final String description;
        public final int duration;
        public final int favorites;
        public final String grade;

        /* renamed from: id */
        public final int f1032id;
        public final int likes;
        public final String size;
        public final String status;
        public final List<Tag> tags;
        public final String thumbnailPath;
        public final String title;
        public final String updatedAt;
        public final String uploadedPath;
        public final String uploadedUrl;
        public final int views;
        public final int viewsOrder;
        public final int vipOrder;

        /* loaded from: classes5.dex */
        public static final class Tag {
            public final String createdAt;

            /* renamed from: id */
            public final int f1033id;
            public final String name;
            public final String type;
            public final String updatedAt;

            public Tag(String str, int i, String str2, String str3, String str4) {
                C1907tw.OooO0o0(str, "createdAt");
                C1907tw.OooO0o0(str2, "name");
                C1907tw.OooO0o0(str3, "type");
                C1907tw.OooO0o0(str4, "updatedAt");
                this.createdAt = str;
                this.f1033id = i;
                this.name = str2;
                this.type = str3;
                this.updatedAt = str4;
            }

            public static /* synthetic */ Tag copy$default(Tag tag, String str, int i, String str2, String str3, String str4, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = tag.createdAt;
                }
                if ((i2 & 2) != 0) {
                    i = tag.f1033id;
                }
                int i3 = i;
                if ((i2 & 4) != 0) {
                    str2 = tag.name;
                }
                String str5 = str2;
                if ((i2 & 8) != 0) {
                    str3 = tag.type;
                }
                String str6 = str3;
                if ((i2 & 16) != 0) {
                    str4 = tag.updatedAt;
                }
                return tag.copy(str, i3, str5, str6, str4);
            }

            public final String component1() {
                return this.createdAt;
            }

            public final int component2() {
                return this.f1033id;
            }

            public final String component3() {
                return this.name;
            }

            public final String component4() {
                return this.type;
            }

            public final String component5() {
                return this.updatedAt;
            }

            public final Tag copy(String str, int i, String str2, String str3, String str4) {
                C1907tw.OooO0o0(str, "createdAt");
                C1907tw.OooO0o0(str2, "name");
                C1907tw.OooO0o0(str3, "type");
                C1907tw.OooO0o0(str4, "updatedAt");
                return new Tag(str, i, str2, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Tag)) {
                    return false;
                }
                Tag tag = (Tag) obj;
                return C1907tw.OooO00o(this.createdAt, tag.createdAt) && this.f1033id == tag.f1033id && C1907tw.OooO00o(this.name, tag.name) && C1907tw.OooO00o(this.type, tag.type) && C1907tw.OooO00o(this.updatedAt, tag.updatedAt);
            }

            public final String getCreatedAt() {
                return this.createdAt;
            }

            public final int getId() {
                return this.f1033id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getType() {
                return this.type;
            }

            public final String getUpdatedAt() {
                return this.updatedAt;
            }

            public int hashCode() {
                String str = this.createdAt;
                int i = 0;
                int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f1033id) * 31;
                String str2 = this.name;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.type;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.updatedAt;
                if (str4 != null) {
                    i = str4.hashCode();
                }
                return hashCode3 + i;
            }

            public String toString() {
                return "Tag(createdAt=" + this.createdAt + ", id=" + this.f1033id + ", name=" + this.name + ", type=" + this.type + ", updatedAt=" + this.updatedAt + ")";
            }
        }

        public Video(int i, int i2, String str, String str2, int i3, int i4, String str3, int i5, int i6, String str4, String str5, List<Tag> list, String str6, String str7, String str8, String str9, String str10, int i7, int i8, int i9) {
            C1907tw.OooO0o0(str, "createdAt");
            C1907tw.OooO0o0(str2, "description");
            C1907tw.OooO0o0(str3, "grade");
            C1907tw.OooO0o0(str4, "size");
            C1907tw.OooO0o0(str5, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(list, "tags");
            C1907tw.OooO0o0(str6, "thumbnailPath");
            C1907tw.OooO0o0(str7, "title");
            C1907tw.OooO0o0(str8, "updatedAt");
            C1907tw.OooO0o0(str9, "uploadedPath");
            C1907tw.OooO0o0(str10, "uploadedUrl");
            this.baseFavorites = i;
            this.baseViews = i2;
            this.createdAt = str;
            this.description = str2;
            this.duration = i3;
            this.favorites = i4;
            this.grade = str3;
            this.f1032id = i5;
            this.likes = i6;
            this.size = str4;
            this.status = str5;
            this.tags = list;
            this.thumbnailPath = str6;
            this.title = str7;
            this.updatedAt = str8;
            this.uploadedPath = str9;
            this.uploadedUrl = str10;
            this.views = i7;
            this.viewsOrder = i8;
            this.vipOrder = i9;
        }

        public final int component1() {
            return this.baseFavorites;
        }

        public final String component10() {
            return this.size;
        }

        public final String component11() {
            return this.status;
        }

        public final List<Tag> component12() {
            return this.tags;
        }

        public final String component13() {
            return this.thumbnailPath;
        }

        public final String component14() {
            return this.title;
        }

        public final String component15() {
            return this.updatedAt;
        }

        public final String component16() {
            return this.uploadedPath;
        }

        public final String component17() {
            return this.uploadedUrl;
        }

        public final int component18() {
            return this.views;
        }

        public final int component19() {
            return this.viewsOrder;
        }

        public final int component2() {
            return this.baseViews;
        }

        public final int component20() {
            return this.vipOrder;
        }

        public final String component3() {
            return this.createdAt;
        }

        public final String component4() {
            return this.description;
        }

        public final int component5() {
            return this.duration;
        }

        public final int component6() {
            return this.favorites;
        }

        public final String component7() {
            return this.grade;
        }

        public final int component8() {
            return this.f1032id;
        }

        public final int component9() {
            return this.likes;
        }

        public final Video copy(int i, int i2, String str, String str2, int i3, int i4, String str3, int i5, int i6, String str4, String str5, List<Tag> list, String str6, String str7, String str8, String str9, String str10, int i7, int i8, int i9) {
            C1907tw.OooO0o0(str, "createdAt");
            C1907tw.OooO0o0(str2, "description");
            C1907tw.OooO0o0(str3, "grade");
            C1907tw.OooO0o0(str4, "size");
            C1907tw.OooO0o0(str5, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(list, "tags");
            C1907tw.OooO0o0(str6, "thumbnailPath");
            C1907tw.OooO0o0(str7, "title");
            C1907tw.OooO0o0(str8, "updatedAt");
            C1907tw.OooO0o0(str9, "uploadedPath");
            C1907tw.OooO0o0(str10, "uploadedUrl");
            return new Video(i, i2, str, str2, i3, i4, str3, i5, i6, str4, str5, list, str6, str7, str8, str9, str10, i7, i8, i9);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Video)) {
                return false;
            }
            Video video = (Video) obj;
            return this.baseFavorites == video.baseFavorites && this.baseViews == video.baseViews && C1907tw.OooO00o(this.createdAt, video.createdAt) && C1907tw.OooO00o(this.description, video.description) && this.duration == video.duration && this.favorites == video.favorites && C1907tw.OooO00o(this.grade, video.grade) && this.f1032id == video.f1032id && this.likes == video.likes && C1907tw.OooO00o(this.size, video.size) && C1907tw.OooO00o(this.status, video.status) && C1907tw.OooO00o(this.tags, video.tags) && C1907tw.OooO00o(this.thumbnailPath, video.thumbnailPath) && C1907tw.OooO00o(this.title, video.title) && C1907tw.OooO00o(this.updatedAt, video.updatedAt) && C1907tw.OooO00o(this.uploadedPath, video.uploadedPath) && C1907tw.OooO00o(this.uploadedUrl, video.uploadedUrl) && this.views == video.views && this.viewsOrder == video.viewsOrder && this.vipOrder == video.vipOrder;
        }

        public final int getBaseFavorites() {
            return this.baseFavorites;
        }

        public final int getBaseViews() {
            return this.baseViews;
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getDuration() {
            return this.duration;
        }

        public final int getFavorites() {
            return this.favorites;
        }

        public final String getGrade() {
            return this.grade;
        }

        public final int getId() {
            return this.f1032id;
        }

        public final int getLikes() {
            return this.likes;
        }

        public final String getSize() {
            return this.size;
        }

        public final String getStatus() {
            return this.status;
        }

        public final List<Tag> getTags() {
            return this.tags;
        }

        public final String getThumbnailPath() {
            return this.thumbnailPath;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final String getUploadedPath() {
            return this.uploadedPath;
        }

        public final String getUploadedUrl() {
            return this.uploadedUrl;
        }

        public final int getViews() {
            return this.views;
        }

        public final int getViewsOrder() {
            return this.viewsOrder;
        }

        public final int getVipOrder() {
            return this.vipOrder;
        }

        public int hashCode() {
            int i = ((this.baseFavorites * 31) + this.baseViews) * 31;
            String str = this.createdAt;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.description;
            int hashCode2 = (((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.duration) * 31) + this.favorites) * 31;
            String str3 = this.grade;
            int hashCode3 = (((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f1032id) * 31) + this.likes) * 31;
            String str4 = this.size;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.status;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            List<Tag> list = this.tags;
            int hashCode6 = (hashCode5 + (list != null ? list.hashCode() : 0)) * 31;
            String str6 = this.thumbnailPath;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.title;
            int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.updatedAt;
            int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.uploadedPath;
            int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.uploadedUrl;
            if (str10 != null) {
                i2 = str10.hashCode();
            }
            return ((((((hashCode10 + i2) * 31) + this.views) * 31) + this.viewsOrder) * 31) + this.vipOrder;
        }

        public String toString() {
            return "Video(baseFavorites=" + this.baseFavorites + ", baseViews=" + this.baseViews + ", createdAt=" + this.createdAt + ", description=" + this.description + ", duration=" + this.duration + ", favorites=" + this.favorites + ", grade=" + this.grade + ", id=" + this.f1032id + ", likes=" + this.likes + ", size=" + this.size + ", status=" + this.status + ", tags=" + this.tags + ", thumbnailPath=" + this.thumbnailPath + ", title=" + this.title + ", updatedAt=" + this.updatedAt + ", uploadedPath=" + this.uploadedPath + ", uploadedUrl=" + this.uploadedUrl + ", views=" + this.views + ", viewsOrder=" + this.viewsOrder + ", vipOrder=" + this.vipOrder + ")";
        }
    }

    public VideosEntity(int i, int i2, int i3, List<Video> list) {
        C1907tw.OooO0o0(list, "videos");
        this.lower = i;
        this.total = i2;
        this.upper = i3;
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideosEntity copy$default(VideosEntity videosEntity, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = videosEntity.lower;
        }
        if ((i4 & 2) != 0) {
            i2 = videosEntity.total;
        }
        if ((i4 & 4) != 0) {
            i3 = videosEntity.upper;
        }
        if ((i4 & 8) != 0) {
            list = videosEntity.videos;
        }
        return videosEntity.copy(i, i2, i3, list);
    }

    public final int component1() {
        return this.lower;
    }

    public final int component2() {
        return this.total;
    }

    public final int component3() {
        return this.upper;
    }

    public final List<Video> component4() {
        return this.videos;
    }

    public final VideosEntity copy(int i, int i2, int i3, List<Video> list) {
        C1907tw.OooO0o0(list, "videos");
        return new VideosEntity(i, i2, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideosEntity)) {
            return false;
        }
        VideosEntity videosEntity = (VideosEntity) obj;
        return this.lower == videosEntity.lower && this.total == videosEntity.total && this.upper == videosEntity.upper && C1907tw.OooO00o(this.videos, videosEntity.videos);
    }

    public final int getLower() {
        return this.lower;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getUpper() {
        return this.upper;
    }

    public final List<Video> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int i = ((((this.lower * 31) + this.total) * 31) + this.upper) * 31;
        List<Video> list = this.videos;
        return i + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "VideosEntity(lower=" + this.lower + ", total=" + this.total + ", upper=" + this.upper + ", videos=" + this.videos + ")";
    }
}
