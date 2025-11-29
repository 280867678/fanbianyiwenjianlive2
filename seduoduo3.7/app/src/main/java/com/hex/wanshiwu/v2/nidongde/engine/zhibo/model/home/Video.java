package com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home;

import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.VParceledListSlice;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: .kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home.Video */
/* loaded from: classes2.dex */
public final class Video {
    @NotNull
    public final String anyway;
    @NotNull
    public final String avatar;
    @NotNull
    public final String avatar_thumb;
    @NotNull
    public final String city;
    @NotNull
    public final String game;
    @NotNull
    public final String game_action;
    @NotNull
    public final String goodnum;
    @NotNull
    public final String hotpostion;
    @NotNull
    public final String isvideo;
    @NotNull
    public final String level_anchor;
    @NotNull
    public final String nums;
    @NotNull
    public final String pull;
    @NotNull
    public final String stream;
    @NotNull
    public final String thumb;
    @NotNull
    public final String title;
    @NotNull
    public final String type_money;
    @NotNull
    public final String type_money_val;
    @NotNull
    public final String type_pass;
    @NotNull
    public final String type_pass_val;
    @NotNull
    public final String type_super_vip;
    @NotNull
    public final String uid;
    @NotNull
    public final String user_nicename;
    @NotNull
    public final String votestotal;

    public Video(@NotNull String anyway, @NotNull String avatar, @NotNull String avatar_thumb, @NotNull String city, @NotNull String game, @NotNull String game_action, @NotNull String goodnum, @NotNull String hotpostion, @NotNull String isvideo, @NotNull String level_anchor, @NotNull String nums, @NotNull String pull, @NotNull String stream, @NotNull String thumb, @NotNull String title, @NotNull String type_money, @NotNull String type_money_val, @NotNull String type_pass, @NotNull String type_pass_val, @NotNull String type_super_vip, @NotNull String uid, @NotNull String user_nicename, @NotNull String votestotal) {
        Intrinsics.m3923c(anyway, "anyway");
        Intrinsics.m3923c(avatar, "avatar");
        Intrinsics.m3923c(avatar_thumb, "avatar_thumb");
        Intrinsics.m3923c(city, "city");
        Intrinsics.m3923c(game, "game");
        Intrinsics.m3923c(game_action, "game_action");
        Intrinsics.m3923c(goodnum, "goodnum");
        Intrinsics.m3923c(hotpostion, "hotpostion");
        Intrinsics.m3923c(isvideo, "isvideo");
        Intrinsics.m3923c(level_anchor, "level_anchor");
        Intrinsics.m3923c(nums, "nums");
        Intrinsics.m3923c(pull, "pull");
        Intrinsics.m3923c(stream, "stream");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(type_money, "type_money");
        Intrinsics.m3923c(type_money_val, "type_money_val");
        Intrinsics.m3923c(type_pass, "type_pass");
        Intrinsics.m3923c(type_pass_val, "type_pass_val");
        Intrinsics.m3923c(type_super_vip, "type_super_vip");
        Intrinsics.m3923c(uid, "uid");
        Intrinsics.m3923c(user_nicename, "user_nicename");
        Intrinsics.m3923c(votestotal, "votestotal");
        this.anyway = anyway;
        this.avatar = avatar;
        this.avatar_thumb = avatar_thumb;
        this.city = city;
        this.game = game;
        this.game_action = game_action;
        this.goodnum = goodnum;
        this.hotpostion = hotpostion;
        this.isvideo = isvideo;
        this.level_anchor = level_anchor;
        this.nums = nums;
        this.pull = pull;
        this.stream = stream;
        this.thumb = thumb;
        this.title = title;
        this.type_money = type_money;
        this.type_money_val = type_money_val;
        this.type_pass = type_pass;
        this.type_pass_val = type_pass_val;
        this.type_super_vip = type_super_vip;
        this.uid = uid;
        this.user_nicename = user_nicename;
        this.votestotal = votestotal;
    }

    public static /* synthetic */ Video copy$default(Video video, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, int i, Object obj) {
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38 = (i & 1) != 0 ? video.anyway : str;
        String str39 = (i & 2) != 0 ? video.avatar : str2;
        String str40 = (i & 4) != 0 ? video.avatar_thumb : str3;
        String str41 = (i & 8) != 0 ? video.city : str4;
        String str42 = (i & 16) != 0 ? video.game : str5;
        String str43 = (i & 32) != 0 ? video.game_action : str6;
        String str44 = (i & 64) != 0 ? video.goodnum : str7;
        String str45 = (i & 128) != 0 ? video.hotpostion : str8;
        String str46 = (i & 256) != 0 ? video.isvideo : str9;
        String str47 = (i & 512) != 0 ? video.level_anchor : str10;
        String str48 = (i & 1024) != 0 ? video.nums : str11;
        String str49 = (i & 2048) != 0 ? video.pull : str12;
        String str50 = (i & 4096) != 0 ? video.stream : str13;
        String str51 = (i & 8192) != 0 ? video.thumb : str14;
        String str52 = (i & SKWinNTUtils.MEM_DECOMMIT) != 0 ? video.title : str15;
        if ((i & SKWinNTUtils.MEM_RELEASE) != 0) {
            str24 = str52;
            str25 = video.type_money;
        } else {
            str24 = str52;
            str25 = str16;
        }
        if ((i & 65536) != 0) {
            str26 = str25;
            str27 = video.type_money_val;
        } else {
            str26 = str25;
            str27 = str17;
        }
        if ((i & VParceledListSlice.MAX_FIRST_IPC_SIZE) != 0) {
            str28 = str27;
            str29 = video.type_pass;
        } else {
            str28 = str27;
            str29 = str18;
        }
        if ((i & 262144) != 0) {
            str30 = str29;
            str31 = video.type_pass_val;
        } else {
            str30 = str29;
            str31 = str19;
        }
        if ((i & SKWinNTUtils.MEM_RESET) != 0) {
            str32 = str31;
            str33 = video.type_super_vip;
        } else {
            str32 = str31;
            str33 = str20;
        }
        if ((i & SKWinNTUtils.MEM_TOP_DOWN) != 0) {
            str34 = str33;
            str35 = video.uid;
        } else {
            str34 = str33;
            str35 = str21;
        }
        if ((i & 2097152) != 0) {
            str36 = str35;
            str37 = video.user_nicename;
        } else {
            str36 = str35;
            str37 = str22;
        }
        return video.copy(str38, str39, str40, str41, str42, str43, str44, str45, str46, str47, str48, str49, str50, str51, str24, str26, str28, str30, str32, str34, str36, str37, (i & SKWinNTUtils.MEM_PHYSICAL) != 0 ? video.votestotal : str23);
    }

    @NotNull
    public final String component1() {
        return this.anyway;
    }

    @NotNull
    public final String component10() {
        return this.level_anchor;
    }

    @NotNull
    public final String component11() {
        return this.nums;
    }

    @NotNull
    public final String component12() {
        return this.pull;
    }

    @NotNull
    public final String component13() {
        return this.stream;
    }

    @NotNull
    public final String component14() {
        return this.thumb;
    }

    @NotNull
    public final String component15() {
        return this.title;
    }

    @NotNull
    public final String component16() {
        return this.type_money;
    }

    @NotNull
    public final String component17() {
        return this.type_money_val;
    }

    @NotNull
    public final String component18() {
        return this.type_pass;
    }

    @NotNull
    public final String component19() {
        return this.type_pass_val;
    }

    @NotNull
    public final String component2() {
        return this.avatar;
    }

    @NotNull
    public final String component20() {
        return this.type_super_vip;
    }

    @NotNull
    public final String component21() {
        return this.uid;
    }

    @NotNull
    public final String component22() {
        return this.user_nicename;
    }

    @NotNull
    public final String component23() {
        return this.votestotal;
    }

    @NotNull
    public final String component3() {
        return this.avatar_thumb;
    }

    @NotNull
    public final String component4() {
        return this.city;
    }

    @NotNull
    public final String component5() {
        return this.game;
    }

    @NotNull
    public final String component6() {
        return this.game_action;
    }

    @NotNull
    public final String component7() {
        return this.goodnum;
    }

    @NotNull
    public final String component8() {
        return this.hotpostion;
    }

    @NotNull
    public final String component9() {
        return this.isvideo;
    }

    @NotNull
    public final Video copy(@NotNull String anyway, @NotNull String avatar, @NotNull String avatar_thumb, @NotNull String city, @NotNull String game, @NotNull String game_action, @NotNull String goodnum, @NotNull String hotpostion, @NotNull String isvideo, @NotNull String level_anchor, @NotNull String nums, @NotNull String pull, @NotNull String stream, @NotNull String thumb, @NotNull String title, @NotNull String type_money, @NotNull String type_money_val, @NotNull String type_pass, @NotNull String type_pass_val, @NotNull String type_super_vip, @NotNull String uid, @NotNull String user_nicename, @NotNull String votestotal) {
        Intrinsics.m3923c(anyway, "anyway");
        Intrinsics.m3923c(avatar, "avatar");
        Intrinsics.m3923c(avatar_thumb, "avatar_thumb");
        Intrinsics.m3923c(city, "city");
        Intrinsics.m3923c(game, "game");
        Intrinsics.m3923c(game_action, "game_action");
        Intrinsics.m3923c(goodnum, "goodnum");
        Intrinsics.m3923c(hotpostion, "hotpostion");
        Intrinsics.m3923c(isvideo, "isvideo");
        Intrinsics.m3923c(level_anchor, "level_anchor");
        Intrinsics.m3923c(nums, "nums");
        Intrinsics.m3923c(pull, "pull");
        Intrinsics.m3923c(stream, "stream");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(type_money, "type_money");
        Intrinsics.m3923c(type_money_val, "type_money_val");
        Intrinsics.m3923c(type_pass, "type_pass");
        Intrinsics.m3923c(type_pass_val, "type_pass_val");
        Intrinsics.m3923c(type_super_vip, "type_super_vip");
        Intrinsics.m3923c(uid, "uid");
        Intrinsics.m3923c(user_nicename, "user_nicename");
        Intrinsics.m3923c(votestotal, "votestotal");
        return new Video(anyway, avatar, avatar_thumb, city, game, game_action, goodnum, hotpostion, isvideo, level_anchor, nums, pull, stream, thumb, title, type_money, type_money_val, type_pass, type_pass_val, type_super_vip, uid, user_nicename, votestotal);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        return Intrinsics.m3933a((Object) this.anyway, (Object) video.anyway) && Intrinsics.m3933a((Object) this.avatar, (Object) video.avatar) && Intrinsics.m3933a((Object) this.avatar_thumb, (Object) video.avatar_thumb) && Intrinsics.m3933a((Object) this.city, (Object) video.city) && Intrinsics.m3933a((Object) this.game, (Object) video.game) && Intrinsics.m3933a((Object) this.game_action, (Object) video.game_action) && Intrinsics.m3933a((Object) this.goodnum, (Object) video.goodnum) && Intrinsics.m3933a((Object) this.hotpostion, (Object) video.hotpostion) && Intrinsics.m3933a((Object) this.isvideo, (Object) video.isvideo) && Intrinsics.m3933a((Object) this.level_anchor, (Object) video.level_anchor) && Intrinsics.m3933a((Object) this.nums, (Object) video.nums) && Intrinsics.m3933a((Object) this.pull, (Object) video.pull) && Intrinsics.m3933a((Object) this.stream, (Object) video.stream) && Intrinsics.m3933a((Object) this.thumb, (Object) video.thumb) && Intrinsics.m3933a((Object) this.title, (Object) video.title) && Intrinsics.m3933a((Object) this.type_money, (Object) video.type_money) && Intrinsics.m3933a((Object) this.type_money_val, (Object) video.type_money_val) && Intrinsics.m3933a((Object) this.type_pass, (Object) video.type_pass) && Intrinsics.m3933a((Object) this.type_pass_val, (Object) video.type_pass_val) && Intrinsics.m3933a((Object) this.type_super_vip, (Object) video.type_super_vip) && Intrinsics.m3933a((Object) this.uid, (Object) video.uid) && Intrinsics.m3933a((Object) this.user_nicename, (Object) video.user_nicename) && Intrinsics.m3933a((Object) this.votestotal, (Object) video.votestotal);
    }

    @NotNull
    public final String getAnyway() {
        return this.anyway;
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getAvatar_thumb() {
        return this.avatar_thumb;
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getGame() {
        return this.game;
    }

    @NotNull
    public final String getGame_action() {
        return this.game_action;
    }

    @NotNull
    public final String getGoodnum() {
        return this.goodnum;
    }

    @NotNull
    public final String getHotpostion() {
        return this.hotpostion;
    }

    @NotNull
    public final String getIsvideo() {
        return this.isvideo;
    }

    @NotNull
    public final String getLevel_anchor() {
        return this.level_anchor;
    }

    @NotNull
    public final String getNums() {
        return this.nums;
    }

    @NotNull
    public final String getPull() {
        return this.pull;
    }

    @NotNull
    public final String getStream() {
        return this.stream;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType_money() {
        return this.type_money;
    }

    @NotNull
    public final String getType_money_val() {
        return this.type_money_val;
    }

    @NotNull
    public final String getType_pass() {
        return this.type_pass;
    }

    @NotNull
    public final String getType_pass_val() {
        return this.type_pass_val;
    }

    @NotNull
    public final String getType_super_vip() {
        return this.type_super_vip;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    public final String getUser_nicename() {
        return this.user_nicename;
    }

    @NotNull
    public final String getVotestotal() {
        return this.votestotal;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((this.anyway.hashCode() * 31) + this.avatar.hashCode()) * 31) + this.avatar_thumb.hashCode()) * 31) + this.city.hashCode()) * 31) + this.game.hashCode()) * 31) + this.game_action.hashCode()) * 31) + this.goodnum.hashCode()) * 31) + this.hotpostion.hashCode()) * 31) + this.isvideo.hashCode()) * 31) + this.level_anchor.hashCode()) * 31) + this.nums.hashCode()) * 31) + this.pull.hashCode()) * 31) + this.stream.hashCode()) * 31) + this.thumb.hashCode()) * 31) + this.title.hashCode()) * 31) + this.type_money.hashCode()) * 31) + this.type_money_val.hashCode()) * 31) + this.type_pass.hashCode()) * 31) + this.type_pass_val.hashCode()) * 31) + this.type_super_vip.hashCode()) * 31) + this.uid.hashCode()) * 31) + this.user_nicename.hashCode()) * 31) + this.votestotal.hashCode();
    }

    @NotNull
    public String toString() {
        return "Video(anyway=" + this.anyway + ", avatar=" + this.avatar + ", avatar_thumb=" + this.avatar_thumb + ", city=" + this.city + ", game=" + this.game + ", game_action=" + this.game_action + ", goodnum=" + this.goodnum + ", hotpostion=" + this.hotpostion + ", isvideo=" + this.isvideo + ", level_anchor=" + this.level_anchor + ", nums=" + this.nums + ", pull=" + this.pull + ", stream=" + this.stream + ", thumb=" + this.thumb + ", title=" + this.title + ", type_money=" + this.type_money + ", type_money_val=" + this.type_money_val + ", type_pass=" + this.type_pass + ", type_pass_val=" + this.type_pass_val + ", type_super_vip=" + this.type_super_vip + ", uid=" + this.uid + ", user_nicename=" + this.user_nicename + ", votestotal=" + this.votestotal + ')';
    }
}
