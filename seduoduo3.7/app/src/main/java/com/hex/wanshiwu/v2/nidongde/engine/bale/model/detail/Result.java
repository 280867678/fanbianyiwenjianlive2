package com.hex.wanshiwu.v2.nidongde.engine.bale.model.detail;

import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.VParceledListSlice;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Result.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.bale.model.detail.Result */
/* loaded from: classes2.dex */
public final class Result {
    @NotNull
    public final String artist;
    public final int barrage;
    @NotNull
    public final Object code;
    public final int comments;
    @NotNull
    public final String cover;
    @NotNull
    public final String created_at;
    @NotNull
    public final String desc;
    public final int downloads;

    /* renamed from: id */
    public final int f29596id;
    @NotNull
    public final String image;
    public final boolean is_like;
    public final int is_recommend;
    @NotNull
    public final String operator;
    @NotNull
    public final String short_video_path;
    public final int sort;
    public final int status;
    public final int sync_status;
    @NotNull
    public final String tag;
    @NotNull
    public final String title;
    public final int ts_time;
    @NotNull
    public final String updated_at;
    @NotNull
    public final String url;
    @NotNull
    public final String uuid;
    public final int views;
    public final int vip_only;
    public final int zans;

    public Result(@NotNull String artist, int i, @NotNull Object code, int i2, @NotNull String cover, @NotNull String created_at, @NotNull String desc, int i3, int i4, @NotNull String image, boolean z, int i5, @NotNull String operator, @NotNull String short_video_path, int i6, int i7, int i8, @NotNull String tag, @NotNull String title, int i9, @NotNull String updated_at, @NotNull String url, @NotNull String uuid, int i10, int i11, int i12) {
        Intrinsics.m3923c(artist, "artist");
        Intrinsics.m3923c(code, "code");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(created_at, "created_at");
        Intrinsics.m3923c(desc, "desc");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(operator, "operator");
        Intrinsics.m3923c(short_video_path, "short_video_path");
        Intrinsics.m3923c(tag, "tag");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(updated_at, "updated_at");
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(uuid, "uuid");
        this.artist = artist;
        this.barrage = i;
        this.code = code;
        this.comments = i2;
        this.cover = cover;
        this.created_at = created_at;
        this.desc = desc;
        this.downloads = i3;
        this.f29596id = i4;
        this.image = image;
        this.is_like = z;
        this.is_recommend = i5;
        this.operator = operator;
        this.short_video_path = short_video_path;
        this.sort = i6;
        this.status = i7;
        this.sync_status = i8;
        this.tag = tag;
        this.title = title;
        this.ts_time = i9;
        this.updated_at = updated_at;
        this.url = url;
        this.uuid = uuid;
        this.views = i10;
        this.vip_only = i11;
        this.zans = i12;
    }

    public static /* synthetic */ Result copy$default(Result result, String str, int i, Object obj, int i2, String str2, String str3, String str4, int i3, int i4, String str5, boolean z, int i5, String str6, String str7, int i6, int i7, int i8, String str8, String str9, int i9, String str10, String str11, String str12, int i10, int i11, int i12, int i13, Object obj2) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String str13;
        String str14;
        String str15;
        String str16;
        int i19;
        int i20;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        int i21;
        int i22;
        int i23;
        String str23 = (i13 & 1) != 0 ? result.artist : str;
        int i24 = (i13 & 2) != 0 ? result.barrage : i;
        Object obj3 = (i13 & 4) != 0 ? result.code : obj;
        int i25 = (i13 & 8) != 0 ? result.comments : i2;
        String str24 = (i13 & 16) != 0 ? result.cover : str2;
        String str25 = (i13 & 32) != 0 ? result.created_at : str3;
        String str26 = (i13 & 64) != 0 ? result.desc : str4;
        int i26 = (i13 & 128) != 0 ? result.downloads : i3;
        int i27 = (i13 & 256) != 0 ? result.f29596id : i4;
        String str27 = (i13 & 512) != 0 ? result.image : str5;
        boolean z2 = (i13 & 1024) != 0 ? result.is_like : z;
        int i28 = (i13 & 2048) != 0 ? result.is_recommend : i5;
        String str28 = (i13 & 4096) != 0 ? result.operator : str6;
        String str29 = (i13 & 8192) != 0 ? result.short_video_path : str7;
        int i29 = (i13 & SKWinNTUtils.MEM_DECOMMIT) != 0 ? result.sort : i6;
        if ((i13 & SKWinNTUtils.MEM_RELEASE) != 0) {
            i14 = i29;
            i15 = result.status;
        } else {
            i14 = i29;
            i15 = i7;
        }
        if ((i13 & 65536) != 0) {
            i16 = i15;
            i17 = result.sync_status;
        } else {
            i16 = i15;
            i17 = i8;
        }
        if ((i13 & VParceledListSlice.MAX_FIRST_IPC_SIZE) != 0) {
            i18 = i17;
            str13 = result.tag;
        } else {
            i18 = i17;
            str13 = str8;
        }
        if ((i13 & 262144) != 0) {
            str14 = str13;
            str15 = result.title;
        } else {
            str14 = str13;
            str15 = str9;
        }
        if ((i13 & SKWinNTUtils.MEM_RESET) != 0) {
            str16 = str15;
            i19 = result.ts_time;
        } else {
            str16 = str15;
            i19 = i9;
        }
        if ((i13 & SKWinNTUtils.MEM_TOP_DOWN) != 0) {
            i20 = i19;
            str17 = result.updated_at;
        } else {
            i20 = i19;
            str17 = str10;
        }
        if ((i13 & 2097152) != 0) {
            str18 = str17;
            str19 = result.url;
        } else {
            str18 = str17;
            str19 = str11;
        }
        if ((i13 & SKWinNTUtils.MEM_PHYSICAL) != 0) {
            str20 = str19;
            str21 = result.uuid;
        } else {
            str20 = str19;
            str21 = str12;
        }
        if ((i13 & 8388608) != 0) {
            str22 = str21;
            i21 = result.views;
        } else {
            str22 = str21;
            i21 = i10;
        }
        if ((i13 & SKWinNTUtils.MEM_RESET_UNDO) != 0) {
            i22 = i21;
            i23 = result.vip_only;
        } else {
            i22 = i21;
            i23 = i11;
        }
        return result.copy(str23, i24, obj3, i25, str24, str25, str26, i26, i27, str27, z2, i28, str28, str29, i14, i16, i18, str14, str16, i20, str18, str20, str22, i22, i23, (i13 & 33554432) != 0 ? result.zans : i12);
    }

    @NotNull
    public final String component1() {
        return this.artist;
    }

    @NotNull
    public final String component10() {
        return this.image;
    }

    public final boolean component11() {
        return this.is_like;
    }

    public final int component12() {
        return this.is_recommend;
    }

    @NotNull
    public final String component13() {
        return this.operator;
    }

    @NotNull
    public final String component14() {
        return this.short_video_path;
    }

    public final int component15() {
        return this.sort;
    }

    public final int component16() {
        return this.status;
    }

    public final int component17() {
        return this.sync_status;
    }

    @NotNull
    public final String component18() {
        return this.tag;
    }

    @NotNull
    public final String component19() {
        return this.title;
    }

    public final int component2() {
        return this.barrage;
    }

    public final int component20() {
        return this.ts_time;
    }

    @NotNull
    public final String component21() {
        return this.updated_at;
    }

    @NotNull
    public final String component22() {
        return this.url;
    }

    @NotNull
    public final String component23() {
        return this.uuid;
    }

    public final int component24() {
        return this.views;
    }

    public final int component25() {
        return this.vip_only;
    }

    public final int component26() {
        return this.zans;
    }

    @NotNull
    public final Object component3() {
        return this.code;
    }

    public final int component4() {
        return this.comments;
    }

    @NotNull
    public final String component5() {
        return this.cover;
    }

    @NotNull
    public final String component6() {
        return this.created_at;
    }

    @NotNull
    public final String component7() {
        return this.desc;
    }

    public final int component8() {
        return this.downloads;
    }

    public final int component9() {
        return this.f29596id;
    }

    @NotNull
    public final Result copy(@NotNull String artist, int i, @NotNull Object code, int i2, @NotNull String cover, @NotNull String created_at, @NotNull String desc, int i3, int i4, @NotNull String image, boolean z, int i5, @NotNull String operator, @NotNull String short_video_path, int i6, int i7, int i8, @NotNull String tag, @NotNull String title, int i9, @NotNull String updated_at, @NotNull String url, @NotNull String uuid, int i10, int i11, int i12) {
        Intrinsics.m3923c(artist, "artist");
        Intrinsics.m3923c(code, "code");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(created_at, "created_at");
        Intrinsics.m3923c(desc, "desc");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(operator, "operator");
        Intrinsics.m3923c(short_video_path, "short_video_path");
        Intrinsics.m3923c(tag, "tag");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(updated_at, "updated_at");
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(uuid, "uuid");
        return new Result(artist, i, code, i2, cover, created_at, desc, i3, i4, image, z, i5, operator, short_video_path, i6, i7, i8, tag, title, i9, updated_at, url, uuid, i10, i11, i12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Result)) {
            return false;
        }
        Result result = (Result) obj;
        return Intrinsics.m3933a((Object) this.artist, (Object) result.artist) && this.barrage == result.barrage && Intrinsics.m3933a(this.code, result.code) && this.comments == result.comments && Intrinsics.m3933a((Object) this.cover, (Object) result.cover) && Intrinsics.m3933a((Object) this.created_at, (Object) result.created_at) && Intrinsics.m3933a((Object) this.desc, (Object) result.desc) && this.downloads == result.downloads && this.f29596id == result.f29596id && Intrinsics.m3933a((Object) this.image, (Object) result.image) && this.is_like == result.is_like && this.is_recommend == result.is_recommend && Intrinsics.m3933a((Object) this.operator, (Object) result.operator) && Intrinsics.m3933a((Object) this.short_video_path, (Object) result.short_video_path) && this.sort == result.sort && this.status == result.status && this.sync_status == result.sync_status && Intrinsics.m3933a((Object) this.tag, (Object) result.tag) && Intrinsics.m3933a((Object) this.title, (Object) result.title) && this.ts_time == result.ts_time && Intrinsics.m3933a((Object) this.updated_at, (Object) result.updated_at) && Intrinsics.m3933a((Object) this.url, (Object) result.url) && Intrinsics.m3933a((Object) this.uuid, (Object) result.uuid) && this.views == result.views && this.vip_only == result.vip_only && this.zans == result.zans;
    }

    @NotNull
    public final String getArtist() {
        return this.artist;
    }

    public final int getBarrage() {
        return this.barrage;
    }

    @NotNull
    public final Object getCode() {
        return this.code;
    }

    public final int getComments() {
        return this.comments;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    @NotNull
    public final String getCreated_at() {
        return this.created_at;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    public final int getDownloads() {
        return this.downloads;
    }

    public final int getId() {
        return this.f29596id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getOperator() {
        return this.operator;
    }

    @NotNull
    public final String getShort_video_path() {
        return this.short_video_path;
    }

    public final int getSort() {
        return this.sort;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getSync_status() {
        return this.sync_status;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getTs_time() {
        return this.ts_time;
    }

    @NotNull
    public final String getUpdated_at() {
        return this.updated_at;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public final int getViews() {
        return this.views;
    }

    public final int getVip_only() {
        return this.vip_only;
    }

    public final int getZans() {
        return this.zans;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        hashCode = Integer.valueOf(this.barrage).hashCode();
        hashCode2 = Integer.valueOf(this.comments).hashCode();
        hashCode3 = Integer.valueOf(this.downloads).hashCode();
        hashCode4 = Integer.valueOf(this.f29596id).hashCode();
        int hashCode13 = ((((((((((((((((((this.artist.hashCode() * 31) + hashCode) * 31) + this.code.hashCode()) * 31) + hashCode2) * 31) + this.cover.hashCode()) * 31) + this.created_at.hashCode()) * 31) + this.desc.hashCode()) * 31) + hashCode3) * 31) + hashCode4) * 31) + this.image.hashCode()) * 31;
        boolean z = this.is_like;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        hashCode5 = Integer.valueOf(this.is_recommend).hashCode();
        hashCode6 = Integer.valueOf(this.sort).hashCode();
        hashCode7 = Integer.valueOf(this.status).hashCode();
        hashCode8 = Integer.valueOf(this.sync_status).hashCode();
        hashCode9 = Integer.valueOf(this.ts_time).hashCode();
        hashCode10 = Integer.valueOf(this.views).hashCode();
        hashCode11 = Integer.valueOf(this.vip_only).hashCode();
        hashCode12 = Integer.valueOf(this.zans).hashCode();
        return ((((((((((((((((((((((((((((((hashCode13 + i) * 31) + hashCode5) * 31) + this.operator.hashCode()) * 31) + this.short_video_path.hashCode()) * 31) + hashCode6) * 31) + hashCode7) * 31) + hashCode8) * 31) + this.tag.hashCode()) * 31) + this.title.hashCode()) * 31) + hashCode9) * 31) + this.updated_at.hashCode()) * 31) + this.url.hashCode()) * 31) + this.uuid.hashCode()) * 31) + hashCode10) * 31) + hashCode11) * 31) + hashCode12;
    }

    public final boolean is_like() {
        return this.is_like;
    }

    public final int is_recommend() {
        return this.is_recommend;
    }

    @NotNull
    public String toString() {
        return "Result(artist=" + this.artist + ", barrage=" + this.barrage + ", code=" + this.code + ", comments=" + this.comments + ", cover=" + this.cover + ", created_at=" + this.created_at + ", desc=" + this.desc + ", downloads=" + this.downloads + ", id=" + this.f29596id + ", image=" + this.image + ", is_like=" + this.is_like + ", is_recommend=" + this.is_recommend + ", operator=" + this.operator + ", short_video_path=" + this.short_video_path + ", sort=" + this.sort + ", status=" + this.status + ", sync_status=" + this.sync_status + ", tag=" + this.tag + ", title=" + this.title + ", ts_time=" + this.ts_time + ", updated_at=" + this.updated_at + ", url=" + this.url + ", uuid=" + this.uuid + ", views=" + this.views + ", vip_only=" + this.vip_only + ", zans=" + this.zans + ')';
    }
}
