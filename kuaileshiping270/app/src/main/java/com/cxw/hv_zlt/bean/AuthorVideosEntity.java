package com.cxw.hv_zlt.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class AuthorVideosEntity {
    public final Author author;
    public final PageVideosEntity videoData;

    /* loaded from: classes6.dex */
    public static final class Author {
        public final String author_bgimg;
        public final int author_bgimg_height;
        public final int author_bgimg_width;
        public final String author_img;
        public final int author_img_height;
        public final int author_img_width;
        public final String author_name;
        public final String author_uuid;
        public final String description;
        public final int follow_num;
        public final int is_follow;
        public final int long_video_num;
        public final int play_num;
        public final int short_video_num;
        public final int video_num;

        public Author(String str, int i, int i2, String str2, int i3, int i4, String str3, String str4, String str5, int i5, int i6, int i7, int i8, int i9, int i10) {
            C1907tw.OooO0o0(str, "author_bgimg");
            C1907tw.OooO0o0(str2, "author_img");
            C1907tw.OooO0o0(str3, "author_name");
            C1907tw.OooO0o0(str4, "author_uuid");
            C1907tw.OooO0o0(str5, "description");
            this.author_bgimg = str;
            this.author_bgimg_height = i;
            this.author_bgimg_width = i2;
            this.author_img = str2;
            this.author_img_height = i3;
            this.author_img_width = i4;
            this.author_name = str3;
            this.author_uuid = str4;
            this.description = str5;
            this.follow_num = i5;
            this.is_follow = i6;
            this.long_video_num = i7;
            this.play_num = i8;
            this.short_video_num = i9;
            this.video_num = i10;
        }

        public final String component1() {
            return this.author_bgimg;
        }

        public final int component10() {
            return this.follow_num;
        }

        public final int component11() {
            return this.is_follow;
        }

        public final int component12() {
            return this.long_video_num;
        }

        public final int component13() {
            return this.play_num;
        }

        public final int component14() {
            return this.short_video_num;
        }

        public final int component15() {
            return this.video_num;
        }

        public final int component2() {
            return this.author_bgimg_height;
        }

        public final int component3() {
            return this.author_bgimg_width;
        }

        public final String component4() {
            return this.author_img;
        }

        public final int component5() {
            return this.author_img_height;
        }

        public final int component6() {
            return this.author_img_width;
        }

        public final String component7() {
            return this.author_name;
        }

        public final String component8() {
            return this.author_uuid;
        }

        public final String component9() {
            return this.description;
        }

        public final Author copy(String str, int i, int i2, String str2, int i3, int i4, String str3, String str4, String str5, int i5, int i6, int i7, int i8, int i9, int i10) {
            C1907tw.OooO0o0(str, "author_bgimg");
            C1907tw.OooO0o0(str2, "author_img");
            C1907tw.OooO0o0(str3, "author_name");
            C1907tw.OooO0o0(str4, "author_uuid");
            C1907tw.OooO0o0(str5, "description");
            return new Author(str, i, i2, str2, i3, i4, str3, str4, str5, i5, i6, i7, i8, i9, i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Author)) {
                return false;
            }
            Author author = (Author) obj;
            return C1907tw.OooO00o(this.author_bgimg, author.author_bgimg) && this.author_bgimg_height == author.author_bgimg_height && this.author_bgimg_width == author.author_bgimg_width && C1907tw.OooO00o(this.author_img, author.author_img) && this.author_img_height == author.author_img_height && this.author_img_width == author.author_img_width && C1907tw.OooO00o(this.author_name, author.author_name) && C1907tw.OooO00o(this.author_uuid, author.author_uuid) && C1907tw.OooO00o(this.description, author.description) && this.follow_num == author.follow_num && this.is_follow == author.is_follow && this.long_video_num == author.long_video_num && this.play_num == author.play_num && this.short_video_num == author.short_video_num && this.video_num == author.video_num;
        }

        public final String getAuthor_bgimg() {
            return this.author_bgimg;
        }

        public final int getAuthor_bgimg_height() {
            return this.author_bgimg_height;
        }

        public final int getAuthor_bgimg_width() {
            return this.author_bgimg_width;
        }

        public final String getAuthor_img() {
            return this.author_img;
        }

        public final int getAuthor_img_height() {
            return this.author_img_height;
        }

        public final int getAuthor_img_width() {
            return this.author_img_width;
        }

        public final String getAuthor_name() {
            return this.author_name;
        }

        public final String getAuthor_uuid() {
            return this.author_uuid;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getFollow_num() {
            return this.follow_num;
        }

        public final int getLong_video_num() {
            return this.long_video_num;
        }

        public final int getPlay_num() {
            return this.play_num;
        }

        public final int getShort_video_num() {
            return this.short_video_num;
        }

        public final int getVideo_num() {
            return this.video_num;
        }

        public int hashCode() {
            String str = this.author_bgimg;
            int i = 0;
            int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.author_bgimg_height) * 31) + this.author_bgimg_width) * 31;
            String str2 = this.author_img;
            int hashCode2 = (((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.author_img_height) * 31) + this.author_img_width) * 31;
            String str3 = this.author_name;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.author_uuid;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.description;
            if (str5 != null) {
                i = str5.hashCode();
            }
            return ((((((((((((hashCode4 + i) * 31) + this.follow_num) * 31) + this.is_follow) * 31) + this.long_video_num) * 31) + this.play_num) * 31) + this.short_video_num) * 31) + this.video_num;
        }

        public final int is_follow() {
            return this.is_follow;
        }

        public String toString() {
            return "Author(author_bgimg=" + this.author_bgimg + ", author_bgimg_height=" + this.author_bgimg_height + ", author_bgimg_width=" + this.author_bgimg_width + ", author_img=" + this.author_img + ", author_img_height=" + this.author_img_height + ", author_img_width=" + this.author_img_width + ", author_name=" + this.author_name + ", author_uuid=" + this.author_uuid + ", description=" + this.description + ", follow_num=" + this.follow_num + ", is_follow=" + this.is_follow + ", long_video_num=" + this.long_video_num + ", play_num=" + this.play_num + ", short_video_num=" + this.short_video_num + ", video_num=" + this.video_num + ")";
        }
    }

    public AuthorVideosEntity(Author author, PageVideosEntity pageVideosEntity) {
        C1907tw.OooO0o0(author, NotificationCompat.CarExtender.KEY_AUTHOR);
        C1907tw.OooO0o0(pageVideosEntity, "videoData");
        this.author = author;
        this.videoData = pageVideosEntity;
    }

    public static /* synthetic */ AuthorVideosEntity copy$default(AuthorVideosEntity authorVideosEntity, Author author, PageVideosEntity pageVideosEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            author = authorVideosEntity.author;
        }
        if ((i & 2) != 0) {
            pageVideosEntity = authorVideosEntity.videoData;
        }
        return authorVideosEntity.copy(author, pageVideosEntity);
    }

    public final Author component1() {
        return this.author;
    }

    public final PageVideosEntity component2() {
        return this.videoData;
    }

    public final AuthorVideosEntity copy(Author author, PageVideosEntity pageVideosEntity) {
        C1907tw.OooO0o0(author, NotificationCompat.CarExtender.KEY_AUTHOR);
        C1907tw.OooO0o0(pageVideosEntity, "videoData");
        return new AuthorVideosEntity(author, pageVideosEntity);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthorVideosEntity)) {
            return false;
        }
        AuthorVideosEntity authorVideosEntity = (AuthorVideosEntity) obj;
        return C1907tw.OooO00o(this.author, authorVideosEntity.author) && C1907tw.OooO00o(this.videoData, authorVideosEntity.videoData);
    }

    public final Author getAuthor() {
        return this.author;
    }

    public final PageVideosEntity getVideoData() {
        return this.videoData;
    }

    public int hashCode() {
        Author author = this.author;
        int i = 0;
        int hashCode = (author != null ? author.hashCode() : 0) * 31;
        PageVideosEntity pageVideosEntity = this.videoData;
        if (pageVideosEntity != null) {
            i = pageVideosEntity.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "AuthorVideosEntity(author=" + this.author + ", videoData=" + this.videoData + ")";
    }
}
