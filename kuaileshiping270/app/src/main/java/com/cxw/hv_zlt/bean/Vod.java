package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class Vod {
    public final String actor_name;
    public final String author_img;
    public final int author_img_height;
    public final int author_img_width;
    public final String author_name;
    public final String author_uuid;
    public final String duration;
    public final String encryption_video_url;

    /* renamed from: id */
    public final int f1106id;
    public final List<Img> img;
    public final String key_value;
    public final String title;
    public final String video_uuid;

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

    public Vod(int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, List<Img> list, String str8, String str9) {
        C1907tw.OooO0o0(str, "video_uuid");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "actor_name");
        C1907tw.OooO0o0(str4, "author_uuid");
        C1907tw.OooO0o0(str5, "author_img");
        C1907tw.OooO0o0(str6, "author_name");
        C1907tw.OooO0o0(str7, ScriptTagPayloadReader.KEY_DURATION);
        C1907tw.OooO0o0(list, "img");
        C1907tw.OooO0o0(str8, "encryption_video_url");
        C1907tw.OooO0o0(str9, "key_value");
        this.f1106id = i;
        this.video_uuid = str;
        this.title = str2;
        this.actor_name = str3;
        this.author_uuid = str4;
        this.author_img = str5;
        this.author_img_height = i2;
        this.author_img_width = i3;
        this.author_name = str6;
        this.duration = str7;
        this.img = list;
        this.encryption_video_url = str8;
        this.key_value = str9;
    }

    public final int component1() {
        return this.f1106id;
    }

    public final String component10() {
        return this.duration;
    }

    public final List<Img> component11() {
        return this.img;
    }

    public final String component12() {
        return this.encryption_video_url;
    }

    public final String component13() {
        return this.key_value;
    }

    public final String component2() {
        return this.video_uuid;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.actor_name;
    }

    public final String component5() {
        return this.author_uuid;
    }

    public final String component6() {
        return this.author_img;
    }

    public final int component7() {
        return this.author_img_height;
    }

    public final int component8() {
        return this.author_img_width;
    }

    public final String component9() {
        return this.author_name;
    }

    public final Vod copy(int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, List<Img> list, String str8, String str9) {
        C1907tw.OooO0o0(str, "video_uuid");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "actor_name");
        C1907tw.OooO0o0(str4, "author_uuid");
        C1907tw.OooO0o0(str5, "author_img");
        C1907tw.OooO0o0(str6, "author_name");
        C1907tw.OooO0o0(str7, ScriptTagPayloadReader.KEY_DURATION);
        C1907tw.OooO0o0(list, "img");
        C1907tw.OooO0o0(str8, "encryption_video_url");
        C1907tw.OooO0o0(str9, "key_value");
        return new Vod(i, str, str2, str3, str4, str5, i2, i3, str6, str7, list, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vod)) {
            return false;
        }
        Vod vod = (Vod) obj;
        return this.f1106id == vod.f1106id && C1907tw.OooO00o(this.video_uuid, vod.video_uuid) && C1907tw.OooO00o(this.title, vod.title) && C1907tw.OooO00o(this.actor_name, vod.actor_name) && C1907tw.OooO00o(this.author_uuid, vod.author_uuid) && C1907tw.OooO00o(this.author_img, vod.author_img) && this.author_img_height == vod.author_img_height && this.author_img_width == vod.author_img_width && C1907tw.OooO00o(this.author_name, vod.author_name) && C1907tw.OooO00o(this.duration, vod.duration) && C1907tw.OooO00o(this.img, vod.img) && C1907tw.OooO00o(this.encryption_video_url, vod.encryption_video_url) && C1907tw.OooO00o(this.key_value, vod.key_value);
    }

    public final String getActor_name() {
        return this.actor_name;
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

    public final String getDuration() {
        return this.duration;
    }

    public final String getEncryption_video_url() {
        return this.encryption_video_url;
    }

    public final int getId() {
        return this.f1106id;
    }

    public final List<Img> getImg() {
        return this.img;
    }

    public final String getKey_value() {
        return this.key_value;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideo_uuid() {
        return this.video_uuid;
    }

    public int hashCode() {
        int i = this.f1106id * 31;
        String str = this.video_uuid;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.title;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.actor_name;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.author_uuid;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.author_img;
        int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.author_img_height) * 31) + this.author_img_width) * 31;
        String str6 = this.author_name;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.duration;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        List<Img> list = this.img;
        int hashCode8 = (hashCode7 + (list != null ? list.hashCode() : 0)) * 31;
        String str8 = this.encryption_video_url;
        int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.key_value;
        if (str9 != null) {
            i2 = str9.hashCode();
        }
        return hashCode9 + i2;
    }

    public String toString() {
        return "Vod(id=" + this.f1106id + ", video_uuid=" + this.video_uuid + ", title=" + this.title + ", actor_name=" + this.actor_name + ", author_uuid=" + this.author_uuid + ", author_img=" + this.author_img + ", author_img_height=" + this.author_img_height + ", author_img_width=" + this.author_img_width + ", author_name=" + this.author_name + ", duration=" + this.duration + ", img=" + this.img + ", encryption_video_url=" + this.encryption_video_url + ", key_value=" + this.key_value + ")";
    }
}
