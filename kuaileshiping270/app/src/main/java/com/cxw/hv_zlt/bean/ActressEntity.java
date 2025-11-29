package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class ActressEntity {
    public final int currentPage;
    public final int hasNextPage;
    public final List<C1035T> list;
    public final int totalPage;

    /* renamed from: com.cxw.hv_zlt.bean.ActressEntity$T */
    /* loaded from: classes6.dex */
    public static final class C1035T {
        public final String author_img;
        public final int author_img_height;
        public final int author_img_width;
        public final String author_name;
        public final String author_uuid;
        public final int follow_num;
        public final int is_follow;
        public final int long_video_num;
        public final int short_video_num;
        public final List<Video> video;

        /* renamed from: com.cxw.hv_zlt.bean.ActressEntity$T$Video */
        /* loaded from: classes6.dex */
        public static final class Video {
            public final String author_uuid;
            public final List<Img> img;
            public final int member_price;
            public final int payment_type;
            public final int price;
            public final String utime;
            public final String video_uuid;
            public final String webm;
            public final String webm_key;

            /* renamed from: com.cxw.hv_zlt.bean.ActressEntity$T$Video$Img */
            /* loaded from: classes6.dex */
            public static final class Img {
                public final String img;
                public final int img_height;
                public final int img_width;
                public final String video_uuid;

                public Img(String str, int i, int i2, String str2) {
                    C1907tw.OooO0o0(str, "img");
                    C1907tw.OooO0o0(str2, "video_uuid");
                    this.img = str;
                    this.img_height = i;
                    this.img_width = i2;
                    this.video_uuid = str2;
                }

                public static /* synthetic */ Img copy$default(Img img, String str, int i, int i2, String str2, int i3, Object obj) {
                    if ((i3 & 1) != 0) {
                        str = img.img;
                    }
                    if ((i3 & 2) != 0) {
                        i = img.img_height;
                    }
                    if ((i3 & 4) != 0) {
                        i2 = img.img_width;
                    }
                    if ((i3 & 8) != 0) {
                        str2 = img.video_uuid;
                    }
                    return img.copy(str, i, i2, str2);
                }

                public final String component1() {
                    return this.img;
                }

                public final int component2() {
                    return this.img_height;
                }

                public final int component3() {
                    return this.img_width;
                }

                public final String component4() {
                    return this.video_uuid;
                }

                public final Img copy(String str, int i, int i2, String str2) {
                    C1907tw.OooO0o0(str, "img");
                    C1907tw.OooO0o0(str2, "video_uuid");
                    return new Img(str, i, i2, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Img)) {
                        return false;
                    }
                    Img img = (Img) obj;
                    return C1907tw.OooO00o(this.img, img.img) && this.img_height == img.img_height && this.img_width == img.img_width && C1907tw.OooO00o(this.video_uuid, img.video_uuid);
                }

                public final String getImg() {
                    return this.img;
                }

                public final int getImg_height() {
                    return this.img_height;
                }

                public final int getImg_width() {
                    return this.img_width;
                }

                public final String getVideo_uuid() {
                    return this.video_uuid;
                }

                public int hashCode() {
                    String str = this.img;
                    int i = 0;
                    int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.img_height) * 31) + this.img_width) * 31;
                    String str2 = this.video_uuid;
                    if (str2 != null) {
                        i = str2.hashCode();
                    }
                    return hashCode + i;
                }

                public String toString() {
                    return "Img(img=" + this.img + ", img_height=" + this.img_height + ", img_width=" + this.img_width + ", video_uuid=" + this.video_uuid + ")";
                }
            }

            public Video(String str, List<Img> list, int i, int i2, int i3, String str2, String str3, String str4, String str5) {
                C1907tw.OooO0o0(str, "author_uuid");
                C1907tw.OooO0o0(list, "img");
                C1907tw.OooO0o0(str2, "utime");
                C1907tw.OooO0o0(str3, "video_uuid");
                C1907tw.OooO0o0(str4, MatroskaExtractor.DOC_TYPE_WEBM);
                C1907tw.OooO0o0(str5, "webm_key");
                this.author_uuid = str;
                this.img = list;
                this.member_price = i;
                this.payment_type = i2;
                this.price = i3;
                this.utime = str2;
                this.video_uuid = str3;
                this.webm = str4;
                this.webm_key = str5;
            }

            public final String component1() {
                return this.author_uuid;
            }

            public final List<Img> component2() {
                return this.img;
            }

            public final int component3() {
                return this.member_price;
            }

            public final int component4() {
                return this.payment_type;
            }

            public final int component5() {
                return this.price;
            }

            public final String component6() {
                return this.utime;
            }

            public final String component7() {
                return this.video_uuid;
            }

            public final String component8() {
                return this.webm;
            }

            public final String component9() {
                return this.webm_key;
            }

            public final Video copy(String str, List<Img> list, int i, int i2, int i3, String str2, String str3, String str4, String str5) {
                C1907tw.OooO0o0(str, "author_uuid");
                C1907tw.OooO0o0(list, "img");
                C1907tw.OooO0o0(str2, "utime");
                C1907tw.OooO0o0(str3, "video_uuid");
                C1907tw.OooO0o0(str4, MatroskaExtractor.DOC_TYPE_WEBM);
                C1907tw.OooO0o0(str5, "webm_key");
                return new Video(str, list, i, i2, i3, str2, str3, str4, str5);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Video)) {
                    return false;
                }
                Video video = (Video) obj;
                return C1907tw.OooO00o(this.author_uuid, video.author_uuid) && C1907tw.OooO00o(this.img, video.img) && this.member_price == video.member_price && this.payment_type == video.payment_type && this.price == video.price && C1907tw.OooO00o(this.utime, video.utime) && C1907tw.OooO00o(this.video_uuid, video.video_uuid) && C1907tw.OooO00o(this.webm, video.webm) && C1907tw.OooO00o(this.webm_key, video.webm_key);
            }

            public final String getAuthor_uuid() {
                return this.author_uuid;
            }

            public final List<Img> getImg() {
                return this.img;
            }

            public final int getMember_price() {
                return this.member_price;
            }

            public final int getPayment_type() {
                return this.payment_type;
            }

            public final int getPrice() {
                return this.price;
            }

            public final String getUtime() {
                return this.utime;
            }

            public final String getVideo_uuid() {
                return this.video_uuid;
            }

            public final String getWebm() {
                return this.webm;
            }

            public final String getWebm_key() {
                return this.webm_key;
            }

            public int hashCode() {
                String str = this.author_uuid;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                List<Img> list = this.img;
                int hashCode2 = (((((((hashCode + (list != null ? list.hashCode() : 0)) * 31) + this.member_price) * 31) + this.payment_type) * 31) + this.price) * 31;
                String str2 = this.utime;
                int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.video_uuid;
                int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.webm;
                int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
                String str5 = this.webm_key;
                if (str5 != null) {
                    i = str5.hashCode();
                }
                return hashCode5 + i;
            }

            public String toString() {
                return "Video(author_uuid=" + this.author_uuid + ", img=" + this.img + ", member_price=" + this.member_price + ", payment_type=" + this.payment_type + ", price=" + this.price + ", utime=" + this.utime + ", video_uuid=" + this.video_uuid + ", webm=" + this.webm + ", webm_key=" + this.webm_key + ")";
            }
        }

        public C1035T(String str, int i, int i2, String str2, String str3, int i3, int i4, int i5, int i6, List<Video> list) {
            C1907tw.OooO0o0(str, "author_img");
            C1907tw.OooO0o0(str2, "author_name");
            C1907tw.OooO0o0(str3, "author_uuid");
            C1907tw.OooO0o0(list, "video");
            this.author_img = str;
            this.author_img_height = i;
            this.author_img_width = i2;
            this.author_name = str2;
            this.author_uuid = str3;
            this.follow_num = i3;
            this.is_follow = i4;
            this.long_video_num = i5;
            this.short_video_num = i6;
            this.video = list;
        }

        public final String component1() {
            return this.author_img;
        }

        public final List<Video> component10() {
            return this.video;
        }

        public final int component2() {
            return this.author_img_height;
        }

        public final int component3() {
            return this.author_img_width;
        }

        public final String component4() {
            return this.author_name;
        }

        public final String component5() {
            return this.author_uuid;
        }

        public final int component6() {
            return this.follow_num;
        }

        public final int component7() {
            return this.is_follow;
        }

        public final int component8() {
            return this.long_video_num;
        }

        public final int component9() {
            return this.short_video_num;
        }

        public final C1035T copy(String str, int i, int i2, String str2, String str3, int i3, int i4, int i5, int i6, List<Video> list) {
            C1907tw.OooO0o0(str, "author_img");
            C1907tw.OooO0o0(str2, "author_name");
            C1907tw.OooO0o0(str3, "author_uuid");
            C1907tw.OooO0o0(list, "video");
            return new C1035T(str, i, i2, str2, str3, i3, i4, i5, i6, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1035T)) {
                return false;
            }
            C1035T t = (C1035T) obj;
            return C1907tw.OooO00o(this.author_img, t.author_img) && this.author_img_height == t.author_img_height && this.author_img_width == t.author_img_width && C1907tw.OooO00o(this.author_name, t.author_name) && C1907tw.OooO00o(this.author_uuid, t.author_uuid) && this.follow_num == t.follow_num && this.is_follow == t.is_follow && this.long_video_num == t.long_video_num && this.short_video_num == t.short_video_num && C1907tw.OooO00o(this.video, t.video);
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

        public final int getFollow_num() {
            return this.follow_num;
        }

        public final int getLong_video_num() {
            return this.long_video_num;
        }

        public final int getShort_video_num() {
            return this.short_video_num;
        }

        public final List<Video> getVideo() {
            return this.video;
        }

        public int hashCode() {
            String str = this.author_img;
            int i = 0;
            int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.author_img_height) * 31) + this.author_img_width) * 31;
            String str2 = this.author_name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.author_uuid;
            int hashCode3 = (((((((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.follow_num) * 31) + this.is_follow) * 31) + this.long_video_num) * 31) + this.short_video_num) * 31;
            List<Video> list = this.video;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode3 + i;
        }

        public final int is_follow() {
            return this.is_follow;
        }

        public String toString() {
            return "T(author_img=" + this.author_img + ", author_img_height=" + this.author_img_height + ", author_img_width=" + this.author_img_width + ", author_name=" + this.author_name + ", author_uuid=" + this.author_uuid + ", follow_num=" + this.follow_num + ", is_follow=" + this.is_follow + ", long_video_num=" + this.long_video_num + ", short_video_num=" + this.short_video_num + ", video=" + this.video + ")";
        }
    }

    public ActressEntity(int i, int i2, List<C1035T> list, int i3) {
        C1907tw.OooO0o0(list, "list");
        this.currentPage = i;
        this.hasNextPage = i2;
        this.list = list;
        this.totalPage = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActressEntity copy$default(ActressEntity actressEntity, int i, int i2, List list, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = actressEntity.currentPage;
        }
        if ((i4 & 2) != 0) {
            i2 = actressEntity.hasNextPage;
        }
        if ((i4 & 4) != 0) {
            list = actressEntity.list;
        }
        if ((i4 & 8) != 0) {
            i3 = actressEntity.totalPage;
        }
        return actressEntity.copy(i, i2, list, i3);
    }

    public final int component1() {
        return this.currentPage;
    }

    public final int component2() {
        return this.hasNextPage;
    }

    public final List<C1035T> component3() {
        return this.list;
    }

    public final int component4() {
        return this.totalPage;
    }

    public final ActressEntity copy(int i, int i2, List<C1035T> list, int i3) {
        C1907tw.OooO0o0(list, "list");
        return new ActressEntity(i, i2, list, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActressEntity)) {
            return false;
        }
        ActressEntity actressEntity = (ActressEntity) obj;
        return this.currentPage == actressEntity.currentPage && this.hasNextPage == actressEntity.hasNextPage && C1907tw.OooO00o(this.list, actressEntity.list) && this.totalPage == actressEntity.totalPage;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final int getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<C1035T> getList() {
        return this.list;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        int i = ((this.currentPage * 31) + this.hasNextPage) * 31;
        List<C1035T> list = this.list;
        return ((i + (list != null ? list.hashCode() : 0)) * 31) + this.totalPage;
    }

    public String toString() {
        return "ActressEntity(currentPage=" + this.currentPage + ", hasNextPage=" + this.hasNextPage + ", list=" + this.list + ", totalPage=" + this.totalPage + ")";
    }
}
