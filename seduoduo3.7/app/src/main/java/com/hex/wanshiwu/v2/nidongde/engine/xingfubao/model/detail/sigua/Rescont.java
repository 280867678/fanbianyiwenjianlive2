package com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.detail.sigua;

import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.VParceledListSlice;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Rescont.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.detail.sigua.Rescont */
/* loaded from: classes2.dex */
public final class Rescont {
    public final int artist;
    @NotNull
    public final String auther;
    @NotNull
    public final String auther_no;
    @NotNull
    public final String authername;
    @NotNull
    public final String cover;
    @NotNull
    public final String created_at;
    @NotNull
    public final String ext;

    /* renamed from: id */
    public final int f29691id;
    @NotNull
    public final String introduction;
    public final int is_like;
    public final int is_vip;
    @NotNull
    public final List<Labl> labls;
    public final int pageviews;
    @NotNull
    public final String playtimes;
    @NotNull
    public final String short_video_path;
    public final int sort_id;
    @NotNull
    public final String title;
    @NotNull
    public final String uuid;
    @NotNull
    public final String videopath;

    public Rescont(int i, @NotNull String auther, @NotNull String auther_no, @NotNull String authername, @NotNull String cover, @NotNull String created_at, @NotNull String ext, int i2, @NotNull String introduction, int i3, int i4, @NotNull List<Labl> labls, int i5, @NotNull String playtimes, @NotNull String short_video_path, int i6, @NotNull String title, @NotNull String uuid, @NotNull String videopath) {
        Intrinsics.m3923c(auther, "auther");
        Intrinsics.m3923c(auther_no, "auther_no");
        Intrinsics.m3923c(authername, "authername");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(created_at, "created_at");
        Intrinsics.m3923c(ext, "ext");
        Intrinsics.m3923c(introduction, "introduction");
        Intrinsics.m3923c(labls, "labls");
        Intrinsics.m3923c(playtimes, "playtimes");
        Intrinsics.m3923c(short_video_path, "short_video_path");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(uuid, "uuid");
        Intrinsics.m3923c(videopath, "videopath");
        this.artist = i;
        this.auther = auther;
        this.auther_no = auther_no;
        this.authername = authername;
        this.cover = cover;
        this.created_at = created_at;
        this.ext = ext;
        this.f29691id = i2;
        this.introduction = introduction;
        this.is_like = i3;
        this.is_vip = i4;
        this.labls = labls;
        this.pageviews = i5;
        this.playtimes = playtimes;
        this.short_video_path = short_video_path;
        this.sort_id = i6;
        this.title = title;
        this.uuid = uuid;
        this.videopath = videopath;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Rescont copy$default(Rescont rescont, int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7, int i3, int i4, List list, int i5, String str8, String str9, int i6, String str10, String str11, String str12, int i7, Object obj) {
        String str13;
        int i8;
        int i9;
        String str14;
        String str15;
        String str16;
        int i10 = (i7 & 1) != 0 ? rescont.artist : i;
        String str17 = (i7 & 2) != 0 ? rescont.auther : str;
        String str18 = (i7 & 4) != 0 ? rescont.auther_no : str2;
        String str19 = (i7 & 8) != 0 ? rescont.authername : str3;
        String str20 = (i7 & 16) != 0 ? rescont.cover : str4;
        String str21 = (i7 & 32) != 0 ? rescont.created_at : str5;
        String str22 = (i7 & 64) != 0 ? rescont.ext : str6;
        int i11 = (i7 & 128) != 0 ? rescont.f29691id : i2;
        String str23 = (i7 & 256) != 0 ? rescont.introduction : str7;
        int i12 = (i7 & 512) != 0 ? rescont.is_like : i3;
        int i13 = (i7 & 1024) != 0 ? rescont.is_vip : i4;
        List<Labl> list2 = (i7 & 2048) != 0 ? rescont.labls : list;
        int i14 = (i7 & 4096) != 0 ? rescont.pageviews : i5;
        String str24 = (i7 & 8192) != 0 ? rescont.playtimes : str8;
        String str25 = (i7 & SKWinNTUtils.MEM_DECOMMIT) != 0 ? rescont.short_video_path : str9;
        if ((i7 & SKWinNTUtils.MEM_RELEASE) != 0) {
            str13 = str25;
            i8 = rescont.sort_id;
        } else {
            str13 = str25;
            i8 = i6;
        }
        if ((i7 & 65536) != 0) {
            i9 = i8;
            str14 = rescont.title;
        } else {
            i9 = i8;
            str14 = str10;
        }
        if ((i7 & VParceledListSlice.MAX_FIRST_IPC_SIZE) != 0) {
            str15 = str14;
            str16 = rescont.uuid;
        } else {
            str15 = str14;
            str16 = str11;
        }
        return rescont.copy(i10, str17, str18, str19, str20, str21, str22, i11, str23, i12, i13, list2, i14, str24, str13, i9, str15, str16, (i7 & 262144) != 0 ? rescont.videopath : str12);
    }

    public final int component1() {
        return this.artist;
    }

    public final int component10() {
        return this.is_like;
    }

    public final int component11() {
        return this.is_vip;
    }

    @NotNull
    public final List<Labl> component12() {
        return this.labls;
    }

    public final int component13() {
        return this.pageviews;
    }

    @NotNull
    public final String component14() {
        return this.playtimes;
    }

    @NotNull
    public final String component15() {
        return this.short_video_path;
    }

    public final int component16() {
        return this.sort_id;
    }

    @NotNull
    public final String component17() {
        return this.title;
    }

    @NotNull
    public final String component18() {
        return this.uuid;
    }

    @NotNull
    public final String component19() {
        return this.videopath;
    }

    @NotNull
    public final String component2() {
        return this.auther;
    }

    @NotNull
    public final String component3() {
        return this.auther_no;
    }

    @NotNull
    public final String component4() {
        return this.authername;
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
        return this.ext;
    }

    public final int component8() {
        return this.f29691id;
    }

    @NotNull
    public final String component9() {
        return this.introduction;
    }

    @NotNull
    public final Rescont copy(int i, @NotNull String auther, @NotNull String auther_no, @NotNull String authername, @NotNull String cover, @NotNull String created_at, @NotNull String ext, int i2, @NotNull String introduction, int i3, int i4, @NotNull List<Labl> labls, int i5, @NotNull String playtimes, @NotNull String short_video_path, int i6, @NotNull String title, @NotNull String uuid, @NotNull String videopath) {
        Intrinsics.m3923c(auther, "auther");
        Intrinsics.m3923c(auther_no, "auther_no");
        Intrinsics.m3923c(authername, "authername");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(created_at, "created_at");
        Intrinsics.m3923c(ext, "ext");
        Intrinsics.m3923c(introduction, "introduction");
        Intrinsics.m3923c(labls, "labls");
        Intrinsics.m3923c(playtimes, "playtimes");
        Intrinsics.m3923c(short_video_path, "short_video_path");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(uuid, "uuid");
        Intrinsics.m3923c(videopath, "videopath");
        return new Rescont(i, auther, auther_no, authername, cover, created_at, ext, i2, introduction, i3, i4, labls, i5, playtimes, short_video_path, i6, title, uuid, videopath);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rescont)) {
            return false;
        }
        Rescont rescont = (Rescont) obj;
        return this.artist == rescont.artist && Intrinsics.m3933a((Object) this.auther, (Object) rescont.auther) && Intrinsics.m3933a((Object) this.auther_no, (Object) rescont.auther_no) && Intrinsics.m3933a((Object) this.authername, (Object) rescont.authername) && Intrinsics.m3933a((Object) this.cover, (Object) rescont.cover) && Intrinsics.m3933a((Object) this.created_at, (Object) rescont.created_at) && Intrinsics.m3933a((Object) this.ext, (Object) rescont.ext) && this.f29691id == rescont.f29691id && Intrinsics.m3933a((Object) this.introduction, (Object) rescont.introduction) && this.is_like == rescont.is_like && this.is_vip == rescont.is_vip && Intrinsics.m3933a(this.labls, rescont.labls) && this.pageviews == rescont.pageviews && Intrinsics.m3933a((Object) this.playtimes, (Object) rescont.playtimes) && Intrinsics.m3933a((Object) this.short_video_path, (Object) rescont.short_video_path) && this.sort_id == rescont.sort_id && Intrinsics.m3933a((Object) this.title, (Object) rescont.title) && Intrinsics.m3933a((Object) this.uuid, (Object) rescont.uuid) && Intrinsics.m3933a((Object) this.videopath, (Object) rescont.videopath);
    }

    public final int getArtist() {
        return this.artist;
    }

    @NotNull
    public final String getAuther() {
        return this.auther;
    }

    @NotNull
    public final String getAuther_no() {
        return this.auther_no;
    }

    @NotNull
    public final String getAuthername() {
        return this.authername;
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
    public final String getExt() {
        return this.ext;
    }

    public final int getId() {
        return this.f29691id;
    }

    @NotNull
    public final String getIntroduction() {
        return this.introduction;
    }

    @NotNull
    public final List<Labl> getLabls() {
        return this.labls;
    }

    public final int getPageviews() {
        return this.pageviews;
    }

    @NotNull
    public final String getPlaytimes() {
        return this.playtimes;
    }

    @NotNull
    public final String getShort_video_path() {
        return this.short_video_path;
    }

    public final int getSort_id() {
        return this.sort_id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    public final String getVideopath() {
        return this.videopath;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        hashCode = Integer.valueOf(this.artist).hashCode();
        hashCode2 = Integer.valueOf(this.f29691id).hashCode();
        hashCode3 = Integer.valueOf(this.is_like).hashCode();
        hashCode4 = Integer.valueOf(this.is_vip).hashCode();
        hashCode5 = Integer.valueOf(this.pageviews).hashCode();
        hashCode6 = Integer.valueOf(this.sort_id).hashCode();
        return (((((((((((((((((((((((((((((((((((hashCode * 31) + this.auther.hashCode()) * 31) + this.auther_no.hashCode()) * 31) + this.authername.hashCode()) * 31) + this.cover.hashCode()) * 31) + this.created_at.hashCode()) * 31) + this.ext.hashCode()) * 31) + hashCode2) * 31) + this.introduction.hashCode()) * 31) + hashCode3) * 31) + hashCode4) * 31) + this.labls.hashCode()) * 31) + hashCode5) * 31) + this.playtimes.hashCode()) * 31) + this.short_video_path.hashCode()) * 31) + hashCode6) * 31) + this.title.hashCode()) * 31) + this.uuid.hashCode()) * 31) + this.videopath.hashCode();
    }

    public final int is_like() {
        return this.is_like;
    }

    public final int is_vip() {
        return this.is_vip;
    }

    @NotNull
    public String toString() {
        return "Rescont(artist=" + this.artist + ", auther=" + this.auther + ", auther_no=" + this.auther_no + ", authername=" + this.authername + ", cover=" + this.cover + ", created_at=" + this.created_at + ", ext=" + this.ext + ", id=" + this.f29691id + ", introduction=" + this.introduction + ", is_like=" + this.is_like + ", is_vip=" + this.is_vip + ", labls=" + this.labls + ", pageviews=" + this.pageviews + ", playtimes=" + this.playtimes + ", short_video_path=" + this.short_video_path + ", sort_id=" + this.sort_id + ", title=" + this.title + ", uuid=" + this.uuid + ", videopath=" + this.videopath + ')';
    }
}
