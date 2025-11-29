package com.seven.movie.commonres.utils;

/* loaded from: classes10.dex */
public class RegisterUtils {
    public static String getRegisterInfo(int i, int i2) {
        if (i == 1) {
            return "恭喜您获得了VIP会员" + i2 + "天";
        } else if (i == 2) {
            return "恭喜您获得了当天观影次数+" + i2;
        } else if (i != 3) {
            return "";
        } else {
            return "恭喜您获得了每日观影次数+" + i2;
        }
    }

    public static String getPaomianRegisterInfo(int i, int i2) {
        if (i == 1) {
            return "VIP会员" + i2 + "天";
        } else if (i == 2) {
            return "当天观影次数+" + i2;
        } else if (i != 3) {
            return "收藏功能";
        } else {
            return "每日观影次数+" + i2;
        }
    }

    public static String getShareTips(int i, int i2) {
        if (i == 1) {
            return "好友注册后，他将获得VIP会员" + i2 + "天";
        } else if (i == 2) {
            return "好友注册后，他将获得当天观影次数+" + i2;
        } else if (i != 3) {
            return "";
        } else {
            return "好友注册后，他将获得每日观影次数+" + i2;
        }
    }

    public static String getRegCodeTips(int i, int i2) {
        if (i == 1) {
            return "，填写成功，VIP会员天数+" + i2;
        } else if (i == 2) {
            return "，填写成功，当天观影次数+" + i2;
        } else if (i != 3) {
            return "";
        } else {
            return "，填写成功，每日观影次数+" + i2;
        }
    }

    public static String getRewardDesc(int i, int i2) {
        if (i == 1) {
            return "立送" + i2 + "天VIP";
        } else if (i == 2) {
            return "当日观影+" + i2 + "次";
        } else if (i != 3) {
            return "推广有好礼";
        } else {
            return "每日观影+" + i2 + "次";
        }
    }
}
