package com.cxw.hv_yxfm.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class RadioDetailEntity implements Parcelable {
    public static final Parcelable.Creator<RadioDetailEntity> CREATOR = new Creator();
    public final C1033T data;
    public final int is_collect;
    public final String msg;
    public final int status;

    /* loaded from: classes7.dex */
    public static class Creator implements Parcelable.Creator<RadioDetailEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RadioDetailEntity createFromParcel(Parcel parcel) {
            C1907tw.OooO0o0(parcel, "in");
            return new RadioDetailEntity(C1033T.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readString(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RadioDetailEntity[] newArray(int i) {
            return new RadioDetailEntity[i];
        }
    }

    /* renamed from: com.cxw.hv_yxfm.bean.RadioDetailEntity$T */
    /* loaded from: classes7.dex */
    public static final class C1033T implements Parcelable {
        public static final Parcelable.Creator<C1033T> CREATOR = new Creator();
        public final String cover_img;
        public final String desc;
        public final Host host;
        public final String host_id;
        public final String hot_number;
        public final int isPay;
        public final String is_best;
        public final String is_finished;
        public final String is_share;
        public final String name;
        public final int price;
        public final String radio_album_id;
        public final String radio_count;
        public final ArrayList<Radio> radio_list;
        public final String status;
        public final String views;

        /* renamed from: com.cxw.hv_yxfm.bean.RadioDetailEntity$T$Creator */
        /* loaded from: classes7.dex */
        public static class Creator implements Parcelable.Creator<C1033T> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final C1033T createFromParcel(Parcel parcel) {
                C1907tw.OooO0o0(parcel, "in");
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Host createFromParcel = Host.CREATOR.createFromParcel(parcel);
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                int readInt = parcel.readInt();
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                int readInt2 = parcel.readInt();
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                int readInt3 = parcel.readInt();
                ArrayList arrayList = new ArrayList(readInt3);
                while (true) {
                    readString9 = readString9;
                    if (readInt3 == 0) {
                        return new C1033T(readString, readString2, createFromParcel, readString3, readString4, readInt, readString5, readString6, readString7, readString8, readInt2, readString9, readString10, arrayList, parcel.readString(), parcel.readString());
                    }
                    arrayList.add(Radio.CREATOR.createFromParcel(parcel));
                    readInt3--;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final C1033T[] newArray(int i) {
                return new C1033T[i];
            }
        }

        /* renamed from: com.cxw.hv_yxfm.bean.RadioDetailEntity$T$Host */
        /* loaded from: classes7.dex */
        public static final class Host implements Parcelable {
            public static final Parcelable.Creator<Host> CREATOR = new Creator();
            public final String desc;
            public final String dml_flag;
            public final String dml_time;
            public final String hits_count;
            public final String host_id;
            public final String img;
            public final String init_time;
            public final String name;
            public final String pos;
            public final String radio_count;
            public final String sale_number;
            public final String views;
            public final String works_count;

            /* renamed from: com.cxw.hv_yxfm.bean.RadioDetailEntity$T$Host$Creator */
            /* loaded from: classes7.dex */
            public static class Creator implements Parcelable.Creator<Host> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Host createFromParcel(Parcel parcel) {
                    C1907tw.OooO0o0(parcel, "in");
                    return new Host(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Host[] newArray(int i) {
                    return new Host[i];
                }
            }

            public Host(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
                C1907tw.OooO0o0(str, "desc");
                C1907tw.OooO0o0(str2, "dml_flag");
                C1907tw.OooO0o0(str3, "dml_time");
                C1907tw.OooO0o0(str4, "hits_count");
                C1907tw.OooO0o0(str5, "host_id");
                C1907tw.OooO0o0(str6, "img");
                C1907tw.OooO0o0(str7, "init_time");
                C1907tw.OooO0o0(str8, "name");
                C1907tw.OooO0o0(str9, "pos");
                C1907tw.OooO0o0(str10, "radio_count");
                C1907tw.OooO0o0(str11, "sale_number");
                C1907tw.OooO0o0(str12, "views");
                C1907tw.OooO0o0(str13, "works_count");
                this.desc = str;
                this.dml_flag = str2;
                this.dml_time = str3;
                this.hits_count = str4;
                this.host_id = str5;
                this.img = str6;
                this.init_time = str7;
                this.name = str8;
                this.pos = str9;
                this.radio_count = str10;
                this.sale_number = str11;
                this.views = str12;
                this.works_count = str13;
            }

            public final String component1() {
                return this.desc;
            }

            public final String component10() {
                return this.radio_count;
            }

            public final String component11() {
                return this.sale_number;
            }

            public final String component12() {
                return this.views;
            }

            public final String component13() {
                return this.works_count;
            }

            public final String component2() {
                return this.dml_flag;
            }

            public final String component3() {
                return this.dml_time;
            }

            public final String component4() {
                return this.hits_count;
            }

            public final String component5() {
                return this.host_id;
            }

            public final String component6() {
                return this.img;
            }

            public final String component7() {
                return this.init_time;
            }

            public final String component8() {
                return this.name;
            }

            public final String component9() {
                return this.pos;
            }

            public final Host copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
                C1907tw.OooO0o0(str, "desc");
                C1907tw.OooO0o0(str2, "dml_flag");
                C1907tw.OooO0o0(str3, "dml_time");
                C1907tw.OooO0o0(str4, "hits_count");
                C1907tw.OooO0o0(str5, "host_id");
                C1907tw.OooO0o0(str6, "img");
                C1907tw.OooO0o0(str7, "init_time");
                C1907tw.OooO0o0(str8, "name");
                C1907tw.OooO0o0(str9, "pos");
                C1907tw.OooO0o0(str10, "radio_count");
                C1907tw.OooO0o0(str11, "sale_number");
                C1907tw.OooO0o0(str12, "views");
                C1907tw.OooO0o0(str13, "works_count");
                return new Host(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13);
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Host)) {
                    return false;
                }
                Host host = (Host) obj;
                return C1907tw.OooO00o(this.desc, host.desc) && C1907tw.OooO00o(this.dml_flag, host.dml_flag) && C1907tw.OooO00o(this.dml_time, host.dml_time) && C1907tw.OooO00o(this.hits_count, host.hits_count) && C1907tw.OooO00o(this.host_id, host.host_id) && C1907tw.OooO00o(this.img, host.img) && C1907tw.OooO00o(this.init_time, host.init_time) && C1907tw.OooO00o(this.name, host.name) && C1907tw.OooO00o(this.pos, host.pos) && C1907tw.OooO00o(this.radio_count, host.radio_count) && C1907tw.OooO00o(this.sale_number, host.sale_number) && C1907tw.OooO00o(this.views, host.views) && C1907tw.OooO00o(this.works_count, host.works_count);
            }

            public final String getDesc() {
                return this.desc;
            }

            public final String getDml_flag() {
                return this.dml_flag;
            }

            public final String getDml_time() {
                return this.dml_time;
            }

            public final String getHits_count() {
                return this.hits_count;
            }

            public final String getHost_id() {
                return this.host_id;
            }

            public final String getImg() {
                return this.img;
            }

            public final String getInit_time() {
                return this.init_time;
            }

            public final String getName() {
                return this.name;
            }

            public final String getPos() {
                return this.pos;
            }

            public final String getRadio_count() {
                return this.radio_count;
            }

            public final String getSale_number() {
                return this.sale_number;
            }

            public final String getViews() {
                return this.views;
            }

            public final String getWorks_count() {
                return this.works_count;
            }

            public int hashCode() {
                String str = this.desc;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.dml_flag;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.dml_time;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.hits_count;
                int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                String str5 = this.host_id;
                int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
                String str6 = this.img;
                int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
                String str7 = this.init_time;
                int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
                String str8 = this.name;
                int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
                String str9 = this.pos;
                int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
                String str10 = this.radio_count;
                int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
                String str11 = this.sale_number;
                int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
                String str12 = this.views;
                int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
                String str13 = this.works_count;
                if (str13 != null) {
                    i = str13.hashCode();
                }
                return hashCode12 + i;
            }

            public String toString() {
                return "Host(desc=" + this.desc + ", dml_flag=" + this.dml_flag + ", dml_time=" + this.dml_time + ", hits_count=" + this.hits_count + ", host_id=" + this.host_id + ", img=" + this.img + ", init_time=" + this.init_time + ", name=" + this.name + ", pos=" + this.pos + ", radio_count=" + this.radio_count + ", sale_number=" + this.sale_number + ", views=" + this.views + ", works_count=" + this.works_count + ")";
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                C1907tw.OooO0o0(parcel, "parcel");
                parcel.writeString(this.desc);
                parcel.writeString(this.dml_flag);
                parcel.writeString(this.dml_time);
                parcel.writeString(this.hits_count);
                parcel.writeString(this.host_id);
                parcel.writeString(this.img);
                parcel.writeString(this.init_time);
                parcel.writeString(this.name);
                parcel.writeString(this.pos);
                parcel.writeString(this.radio_count);
                parcel.writeString(this.sale_number);
                parcel.writeString(this.views);
                parcel.writeString(this.works_count);
            }
        }

        /* renamed from: com.cxw.hv_yxfm.bean.RadioDetailEntity$T$Radio */
        /* loaded from: classes7.dex */
        public static final class Radio implements Parcelable {
            public static final Parcelable.Creator<Radio> CREATOR = new Creator();
            public final String album_price;
            public final String default_play_times;
            public final String default_view_times;
            public final String down_url;
            public final String duration;
            public final String hits;
            public final String img;
            public final int isPay;
            public final String is_free;
            public final String is_share;
            public final String name;
            public final String play_times;
            public final String price;
            public final String radio_album_list_id;
            public final String radio_id;
            public final String single_price;
            public final String url;
            public final double views;

            /* renamed from: com.cxw.hv_yxfm.bean.RadioDetailEntity$T$Radio$Creator */
            /* loaded from: classes7.dex */
            public static class Creator implements Parcelable.Creator<Radio> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Radio createFromParcel(Parcel parcel) {
                    C1907tw.OooO0o0(parcel, "in");
                    return new Radio(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readDouble());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Radio[] newArray(int i) {
                    return new Radio[i];
                }
            }

            public Radio(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, double d) {
                C1907tw.OooO0o0(str, "album_price");
                C1907tw.OooO0o0(str2, "default_play_times");
                C1907tw.OooO0o0(str3, "default_view_times");
                C1907tw.OooO0o0(str4, "down_url");
                C1907tw.OooO0o0(str5, ScriptTagPayloadReader.KEY_DURATION);
                C1907tw.OooO0o0(str6, "hits");
                C1907tw.OooO0o0(str7, "img");
                C1907tw.OooO0o0(str8, "is_free");
                C1907tw.OooO0o0(str9, "is_share");
                C1907tw.OooO0o0(str10, "name");
                C1907tw.OooO0o0(str11, "play_times");
                C1907tw.OooO0o0(str12, "price");
                C1907tw.OooO0o0(str13, "radio_album_list_id");
                C1907tw.OooO0o0(str14, "radio_id");
                C1907tw.OooO0o0(str15, "single_price");
                C1907tw.OooO0o0(str16, "url");
                this.album_price = str;
                this.default_play_times = str2;
                this.default_view_times = str3;
                this.down_url = str4;
                this.duration = str5;
                this.hits = str6;
                this.img = str7;
                this.isPay = i;
                this.is_free = str8;
                this.is_share = str9;
                this.name = str10;
                this.play_times = str11;
                this.price = str12;
                this.radio_album_list_id = str13;
                this.radio_id = str14;
                this.single_price = str15;
                this.url = str16;
                this.views = d;
            }

            public final String component1() {
                return this.album_price;
            }

            public final String component10() {
                return this.is_share;
            }

            public final String component11() {
                return this.name;
            }

            public final String component12() {
                return this.play_times;
            }

            public final String component13() {
                return this.price;
            }

            public final String component14() {
                return this.radio_album_list_id;
            }

            public final String component15() {
                return this.radio_id;
            }

            public final String component16() {
                return this.single_price;
            }

            public final String component17() {
                return this.url;
            }

            public final double component18() {
                return this.views;
            }

            public final String component2() {
                return this.default_play_times;
            }

            public final String component3() {
                return this.default_view_times;
            }

            public final String component4() {
                return this.down_url;
            }

            public final String component5() {
                return this.duration;
            }

            public final String component6() {
                return this.hits;
            }

            public final String component7() {
                return this.img;
            }

            public final int component8() {
                return this.isPay;
            }

            public final String component9() {
                return this.is_free;
            }

            public final Radio copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, double d) {
                C1907tw.OooO0o0(str, "album_price");
                C1907tw.OooO0o0(str2, "default_play_times");
                C1907tw.OooO0o0(str3, "default_view_times");
                C1907tw.OooO0o0(str4, "down_url");
                C1907tw.OooO0o0(str5, ScriptTagPayloadReader.KEY_DURATION);
                C1907tw.OooO0o0(str6, "hits");
                C1907tw.OooO0o0(str7, "img");
                C1907tw.OooO0o0(str8, "is_free");
                C1907tw.OooO0o0(str9, "is_share");
                C1907tw.OooO0o0(str10, "name");
                C1907tw.OooO0o0(str11, "play_times");
                C1907tw.OooO0o0(str12, "price");
                C1907tw.OooO0o0(str13, "radio_album_list_id");
                C1907tw.OooO0o0(str14, "radio_id");
                C1907tw.OooO0o0(str15, "single_price");
                C1907tw.OooO0o0(str16, "url");
                return new Radio(str, str2, str3, str4, str5, str6, str7, i, str8, str9, str10, str11, str12, str13, str14, str15, str16, d);
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Radio)) {
                    return false;
                }
                Radio radio = (Radio) obj;
                return C1907tw.OooO00o(this.album_price, radio.album_price) && C1907tw.OooO00o(this.default_play_times, radio.default_play_times) && C1907tw.OooO00o(this.default_view_times, radio.default_view_times) && C1907tw.OooO00o(this.down_url, radio.down_url) && C1907tw.OooO00o(this.duration, radio.duration) && C1907tw.OooO00o(this.hits, radio.hits) && C1907tw.OooO00o(this.img, radio.img) && this.isPay == radio.isPay && C1907tw.OooO00o(this.is_free, radio.is_free) && C1907tw.OooO00o(this.is_share, radio.is_share) && C1907tw.OooO00o(this.name, radio.name) && C1907tw.OooO00o(this.play_times, radio.play_times) && C1907tw.OooO00o(this.price, radio.price) && C1907tw.OooO00o(this.radio_album_list_id, radio.radio_album_list_id) && C1907tw.OooO00o(this.radio_id, radio.radio_id) && C1907tw.OooO00o(this.single_price, radio.single_price) && C1907tw.OooO00o(this.url, radio.url) && Double.compare(this.views, radio.views) == 0;
            }

            public final String getAlbum_price() {
                return this.album_price;
            }

            public final String getDefault_play_times() {
                return this.default_play_times;
            }

            public final String getDefault_view_times() {
                return this.default_view_times;
            }

            public final String getDown_url() {
                return this.down_url;
            }

            public final String getDuration() {
                return this.duration;
            }

            public final String getHits() {
                return this.hits;
            }

            public final String getImg() {
                return this.img;
            }

            public final String getName() {
                return this.name;
            }

            public final String getPlay_times() {
                return this.play_times;
            }

            public final String getPrice() {
                return this.price;
            }

            public final String getRadio_album_list_id() {
                return this.radio_album_list_id;
            }

            public final String getRadio_id() {
                return this.radio_id;
            }

            public final String getSingle_price() {
                return this.single_price;
            }

            public final String getUrl() {
                return this.url;
            }

            public final double getViews() {
                return this.views;
            }

            public int hashCode() {
                String str = this.album_price;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.default_play_times;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.default_view_times;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.down_url;
                int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                String str5 = this.duration;
                int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
                String str6 = this.hits;
                int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
                String str7 = this.img;
                int hashCode7 = (((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.isPay) * 31;
                String str8 = this.is_free;
                int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
                String str9 = this.is_share;
                int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
                String str10 = this.name;
                int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
                String str11 = this.play_times;
                int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
                String str12 = this.price;
                int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
                String str13 = this.radio_album_list_id;
                int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
                String str14 = this.radio_id;
                int hashCode14 = (hashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31;
                String str15 = this.single_price;
                int hashCode15 = (hashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31;
                String str16 = this.url;
                if (str16 != null) {
                    i = str16.hashCode();
                }
                return ((hashCode15 + i) * 31) + Double.doubleToLongBits(this.views);
            }

            public final int isPay() {
                return this.isPay;
            }

            public final String is_free() {
                return this.is_free;
            }

            public final String is_share() {
                return this.is_share;
            }

            public String toString() {
                return "Radio(album_price=" + this.album_price + ", default_play_times=" + this.default_play_times + ", default_view_times=" + this.default_view_times + ", down_url=" + this.down_url + ", duration=" + this.duration + ", hits=" + this.hits + ", img=" + this.img + ", isPay=" + this.isPay + ", is_free=" + this.is_free + ", is_share=" + this.is_share + ", name=" + this.name + ", play_times=" + this.play_times + ", price=" + this.price + ", radio_album_list_id=" + this.radio_album_list_id + ", radio_id=" + this.radio_id + ", single_price=" + this.single_price + ", url=" + this.url + ", views=" + this.views + ")";
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                C1907tw.OooO0o0(parcel, "parcel");
                parcel.writeString(this.album_price);
                parcel.writeString(this.default_play_times);
                parcel.writeString(this.default_view_times);
                parcel.writeString(this.down_url);
                parcel.writeString(this.duration);
                parcel.writeString(this.hits);
                parcel.writeString(this.img);
                parcel.writeInt(this.isPay);
                parcel.writeString(this.is_free);
                parcel.writeString(this.is_share);
                parcel.writeString(this.name);
                parcel.writeString(this.play_times);
                parcel.writeString(this.price);
                parcel.writeString(this.radio_album_list_id);
                parcel.writeString(this.radio_id);
                parcel.writeString(this.single_price);
                parcel.writeString(this.url);
                parcel.writeDouble(this.views);
            }
        }

        public C1033T(String str, String str2, Host host, String str3, String str4, int i, String str5, String str6, String str7, String str8, int i2, String str9, String str10, ArrayList<Radio> arrayList, String str11, String str12) {
            C1907tw.OooO0o0(str, "cover_img");
            C1907tw.OooO0o0(str2, "desc");
            C1907tw.OooO0o0(host, "host");
            C1907tw.OooO0o0(str3, "host_id");
            C1907tw.OooO0o0(str4, "hot_number");
            C1907tw.OooO0o0(str5, "is_best");
            C1907tw.OooO0o0(str6, "is_finished");
            C1907tw.OooO0o0(str7, "is_share");
            C1907tw.OooO0o0(str8, "name");
            C1907tw.OooO0o0(str9, "radio_album_id");
            C1907tw.OooO0o0(str10, "radio_count");
            C1907tw.OooO0o0(arrayList, "radio_list");
            C1907tw.OooO0o0(str11, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str12, "views");
            this.cover_img = str;
            this.desc = str2;
            this.host = host;
            this.host_id = str3;
            this.hot_number = str4;
            this.isPay = i;
            this.is_best = str5;
            this.is_finished = str6;
            this.is_share = str7;
            this.name = str8;
            this.price = i2;
            this.radio_album_id = str9;
            this.radio_count = str10;
            this.radio_list = arrayList;
            this.status = str11;
            this.views = str12;
        }

        public final String component1() {
            return this.cover_img;
        }

        public final String component10() {
            return this.name;
        }

        public final int component11() {
            return this.price;
        }

        public final String component12() {
            return this.radio_album_id;
        }

        public final String component13() {
            return this.radio_count;
        }

        public final ArrayList<Radio> component14() {
            return this.radio_list;
        }

        public final String component15() {
            return this.status;
        }

        public final String component16() {
            return this.views;
        }

        public final String component2() {
            return this.desc;
        }

        public final Host component3() {
            return this.host;
        }

        public final String component4() {
            return this.host_id;
        }

        public final String component5() {
            return this.hot_number;
        }

        public final int component6() {
            return this.isPay;
        }

        public final String component7() {
            return this.is_best;
        }

        public final String component8() {
            return this.is_finished;
        }

        public final String component9() {
            return this.is_share;
        }

        public final C1033T copy(String str, String str2, Host host, String str3, String str4, int i, String str5, String str6, String str7, String str8, int i2, String str9, String str10, ArrayList<Radio> arrayList, String str11, String str12) {
            C1907tw.OooO0o0(str, "cover_img");
            C1907tw.OooO0o0(str2, "desc");
            C1907tw.OooO0o0(host, "host");
            C1907tw.OooO0o0(str3, "host_id");
            C1907tw.OooO0o0(str4, "hot_number");
            C1907tw.OooO0o0(str5, "is_best");
            C1907tw.OooO0o0(str6, "is_finished");
            C1907tw.OooO0o0(str7, "is_share");
            C1907tw.OooO0o0(str8, "name");
            C1907tw.OooO0o0(str9, "radio_album_id");
            C1907tw.OooO0o0(str10, "radio_count");
            C1907tw.OooO0o0(arrayList, "radio_list");
            C1907tw.OooO0o0(str11, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str12, "views");
            return new C1033T(str, str2, host, str3, str4, i, str5, str6, str7, str8, i2, str9, str10, arrayList, str11, str12);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1033T)) {
                return false;
            }
            C1033T t = (C1033T) obj;
            return C1907tw.OooO00o(this.cover_img, t.cover_img) && C1907tw.OooO00o(this.desc, t.desc) && C1907tw.OooO00o(this.host, t.host) && C1907tw.OooO00o(this.host_id, t.host_id) && C1907tw.OooO00o(this.hot_number, t.hot_number) && this.isPay == t.isPay && C1907tw.OooO00o(this.is_best, t.is_best) && C1907tw.OooO00o(this.is_finished, t.is_finished) && C1907tw.OooO00o(this.is_share, t.is_share) && C1907tw.OooO00o(this.name, t.name) && this.price == t.price && C1907tw.OooO00o(this.radio_album_id, t.radio_album_id) && C1907tw.OooO00o(this.radio_count, t.radio_count) && C1907tw.OooO00o(this.radio_list, t.radio_list) && C1907tw.OooO00o(this.status, t.status) && C1907tw.OooO00o(this.views, t.views);
        }

        public final String getCover_img() {
            return this.cover_img;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final Host getHost() {
            return this.host;
        }

        public final String getHost_id() {
            return this.host_id;
        }

        public final String getHot_number() {
            return this.hot_number;
        }

        public final String getName() {
            return this.name;
        }

        public final int getPrice() {
            return this.price;
        }

        public final String getRadio_album_id() {
            return this.radio_album_id;
        }

        public final String getRadio_count() {
            return this.radio_count;
        }

        public final ArrayList<Radio> getRadio_list() {
            return this.radio_list;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getViews() {
            return this.views;
        }

        public int hashCode() {
            String str = this.cover_img;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.desc;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            Host host = this.host;
            int hashCode3 = (hashCode2 + (host != null ? host.hashCode() : 0)) * 31;
            String str3 = this.host_id;
            int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.hot_number;
            int hashCode5 = (((hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.isPay) * 31;
            String str5 = this.is_best;
            int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.is_finished;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.is_share;
            int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.name;
            int hashCode9 = (((hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.price) * 31;
            String str9 = this.radio_album_id;
            int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.radio_count;
            int hashCode11 = (hashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
            ArrayList<Radio> arrayList = this.radio_list;
            int hashCode12 = (hashCode11 + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
            String str11 = this.status;
            int hashCode13 = (hashCode12 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.views;
            if (str12 != null) {
                i = str12.hashCode();
            }
            return hashCode13 + i;
        }

        public final int isPay() {
            return this.isPay;
        }

        public final String is_best() {
            return this.is_best;
        }

        public final String is_finished() {
            return this.is_finished;
        }

        public final String is_share() {
            return this.is_share;
        }

        public String toString() {
            return "T(cover_img=" + this.cover_img + ", desc=" + this.desc + ", host=" + this.host + ", host_id=" + this.host_id + ", hot_number=" + this.hot_number + ", isPay=" + this.isPay + ", is_best=" + this.is_best + ", is_finished=" + this.is_finished + ", is_share=" + this.is_share + ", name=" + this.name + ", price=" + this.price + ", radio_album_id=" + this.radio_album_id + ", radio_count=" + this.radio_count + ", radio_list=" + this.radio_list + ", status=" + this.status + ", views=" + this.views + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C1907tw.OooO0o0(parcel, "parcel");
            parcel.writeString(this.cover_img);
            parcel.writeString(this.desc);
            this.host.writeToParcel(parcel, 0);
            parcel.writeString(this.host_id);
            parcel.writeString(this.hot_number);
            parcel.writeInt(this.isPay);
            parcel.writeString(this.is_best);
            parcel.writeString(this.is_finished);
            parcel.writeString(this.is_share);
            parcel.writeString(this.name);
            parcel.writeInt(this.price);
            parcel.writeString(this.radio_album_id);
            parcel.writeString(this.radio_count);
            ArrayList<Radio> arrayList = this.radio_list;
            parcel.writeInt(arrayList.size());
            for (Radio radio : arrayList) {
                radio.writeToParcel(parcel, 0);
            }
            parcel.writeString(this.status);
            parcel.writeString(this.views);
        }
    }

    public RadioDetailEntity(C1033T t, int i, String str, int i2) {
        C1907tw.OooO0o0(t, "data");
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        this.data = t;
        this.is_collect = i;
        this.msg = str;
        this.status = i2;
    }

    public static /* synthetic */ RadioDetailEntity copy$default(RadioDetailEntity radioDetailEntity, C1033T t, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            t = radioDetailEntity.data;
        }
        if ((i3 & 2) != 0) {
            i = radioDetailEntity.is_collect;
        }
        if ((i3 & 4) != 0) {
            str = radioDetailEntity.msg;
        }
        if ((i3 & 8) != 0) {
            i2 = radioDetailEntity.status;
        }
        return radioDetailEntity.copy(t, i, str, i2);
    }

    public final C1033T component1() {
        return this.data;
    }

    public final int component2() {
        return this.is_collect;
    }

    public final String component3() {
        return this.msg;
    }

    public final int component4() {
        return this.status;
    }

    public final RadioDetailEntity copy(C1033T t, int i, String str, int i2) {
        C1907tw.OooO0o0(t, "data");
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        return new RadioDetailEntity(t, i, str, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadioDetailEntity)) {
            return false;
        }
        RadioDetailEntity radioDetailEntity = (RadioDetailEntity) obj;
        return C1907tw.OooO00o(this.data, radioDetailEntity.data) && this.is_collect == radioDetailEntity.is_collect && C1907tw.OooO00o(this.msg, radioDetailEntity.msg) && this.status == radioDetailEntity.status;
    }

    public final C1033T getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        C1033T t = this.data;
        int i = 0;
        int hashCode = (((t != null ? t.hashCode() : 0) * 31) + this.is_collect) * 31;
        String str = this.msg;
        if (str != null) {
            i = str.hashCode();
        }
        return ((hashCode + i) * 31) + this.status;
    }

    public final int is_collect() {
        return this.is_collect;
    }

    public String toString() {
        return "RadioDetailEntity(data=" + this.data + ", is_collect=" + this.is_collect + ", msg=" + this.msg + ", status=" + this.status + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C1907tw.OooO0o0(parcel, "parcel");
        this.data.writeToParcel(parcel, 0);
        parcel.writeInt(this.is_collect);
        parcel.writeString(this.msg);
        parcel.writeInt(this.status);
    }
}
