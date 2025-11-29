package com.seven.movie.commonres.utils;

public class RegisterUtils {
    public static String getRegisterInfo(int i, int i2) {
        if (i == 1) {
            i = new StringBuilder();
            i.append("恭喜您获得了VIP会员");
            i.append(i2);
            i.append("天");
            return i.toString();
        } else if (i == 2) {
            i = new StringBuilder();
            i.append("恭喜您获得了当天观影次数+");
            i.append(i2);
            return i.toString();
        } else if (i != 3) {
            return "";
        } else {
            i = new StringBuilder();
            i.append("恭喜您获得了每日观影次数+");
            i.append(i2);
            return i.toString();
        }
    }

    public static String getPaomianRegisterInfo(int i, int i2) {
        if (i == 1) {
            i = new StringBuilder();
            i.append("VIP会员");
            i.append(i2);
            i.append("天");
            return i.toString();
        } else if (i == 2) {
            i = new StringBuilder();
            i.append("当天观影次数+");
            i.append(i2);
            return i.toString();
        } else if (i != 3) {
            return "收藏功能";
        } else {
            i = new StringBuilder();
            i.append("每日观影次数+");
            i.append(i2);
            return i.toString();
        }
    }

    public static String getShareTips(int i, int i2) {
        if (i == 1) {
            i = new StringBuilder();
            i.append("好友注册后，他将获得VIP会员");
            i.append(i2);
            i.append("天");
            return i.toString();
        } else if (i == 2) {
            i = new StringBuilder();
            i.append("好友注册后，他将获得当天观影次数+");
            i.append(i2);
            return i.toString();
        } else if (i != 3) {
            return "";
        } else {
            i = new StringBuilder();
            i.append("好友注册后，他将获得每日观影次数+");
            i.append(i2);
            return i.toString();
        }
    }

    public static String getRegCodeTips(int i, int i2) {
        if (i == 1) {
            i = new StringBuilder();
            i.append("，填写成功，VIP会员天数+");
            i.append(i2);
            return i.toString();
        } else if (i == 2) {
            i = new StringBuilder();
            i.append("，填写成功，当天观影次数+");
            i.append(i2);
            return i.toString();
        } else if (i != 3) {
            return "";
        } else {
            i = new StringBuilder();
            i.append("，填写成功，每日观影次数+");
            i.append(i2);
            return i.toString();
        }
    }

    public static String getRewardDesc(int i, int i2) {
        if (i == 1) {
            i = new StringBuilder();
            i.append("立送");
            i.append(i2);
            i.append("天VIP");
            return i.toString();
        }
        String str = "次";
        if (i == 2) {
            i = new StringBuilder();
            i.append("当日观影+");
            i.append(i2);
            i.append(str);
            return i.toString();
        } else if (i != 3) {
            return "推广有好礼";
        } else {
            i = new StringBuilder();
            i.append("每日观影+");
            i.append(i2);
            i.append(str);
            return i.toString();
        }
    }
}
