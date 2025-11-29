package com.one.cucumber.utils.p298a;

import android.content.Context;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0242p;
import android.text.TextUtils;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.UserInfoBean;

/* renamed from: com.one.cucumber.utils.a.a */
/* loaded from: classes4.dex */
public class C10611a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
        if (r9.equals("开通1个月会员") != false) goto L73;
     */
    @android.support.annotation.AbstractC0242p
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m36708a(java.lang.String r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.utils.p298a.C10611a.m36708a(java.lang.String, java.lang.String):int");
    }

    @AbstractC0239m
    /* renamed from: a */
    public static int m36709a(String str) {
        int i = C8607R.color.dd_title;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1768456698:
                if (str.equals("创建订单失败")) {
                    c = 5;
                    break;
                }
                break;
            case 693362:
                if (str.equals("取消")) {
                    c = '\b';
                    break;
                }
                break;
            case 1149201:
                if (str.equals("超时")) {
                    c = 4;
                    break;
                }
                break;
            case 22840043:
                if (str.equals("处理中")) {
                    c = 6;
                    break;
                }
                break;
            case 23863670:
                if (str.equals("已完成")) {
                    c = 1;
                    break;
                }
                break;
            case 24227234:
                if (str.equals("已解决")) {
                    c = 0;
                    break;
                }
                break;
            case 640284651:
                if (str.equals("充值失败")) {
                    c = 3;
                    break;
                }
                break;
            case 640318797:
                if (str.equals("充值异常")) {
                    c = 2;
                    break;
                }
                break;
            case 802570435:
                if (str.equals("无效反馈")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                return C8607R.color.color_57C476;
            case 2:
            case 3:
            case 4:
            case 5:
                return C8607R.color.remind;
            case 6:
                return C8607R.color.save_success;
            case 7:
            case '\b':
                return C8607R.color.dd_desc;
            default:
                return i;
        }
    }

    @AbstractC0242p
    /* renamed from: b */
    public static int m36707b(String str) {
        int i = C8607R.C8609drawable.icon_agent_state_invalid;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1768456698:
                if (str.equals("创建订单失败")) {
                    c = 5;
                    break;
                }
                break;
            case 693362:
                if (str.equals("取消")) {
                    c = '\b';
                    break;
                }
                break;
            case 1149201:
                if (str.equals("超时")) {
                    c = 4;
                    break;
                }
                break;
            case 22840043:
                if (str.equals("处理中")) {
                    c = 6;
                    break;
                }
                break;
            case 23863670:
                if (str.equals("已完成")) {
                    c = 1;
                    break;
                }
                break;
            case 24227234:
                if (str.equals("已解决")) {
                    c = 0;
                    break;
                }
                break;
            case 640284651:
                if (str.equals("充值失败")) {
                    c = 3;
                    break;
                }
                break;
            case 640318797:
                if (str.equals("充值异常")) {
                    c = 2;
                    break;
                }
                break;
            case 802570435:
                if (str.equals("无效反馈")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                return C8607R.C8609drawable.icon_agent_state_succeed;
            case 2:
            case 3:
            case 4:
            case 5:
                return C8607R.C8609drawable.icon_agent_state_processing;
            case 6:
                return C8607R.C8609drawable.icon_agent_state_invalid;
            case 7:
            case '\b':
                return C8607R.C8609drawable.icon_agent_state_invalid;
            default:
                return i;
        }
    }

    /* renamed from: a */
    public static boolean m36710a(UserInfoBean userInfoBean) {
        return userInfoBean != null && userInfoBean.getIsExpired() == 1 && userInfoBean.getIsPaid() == 1;
    }

    /* renamed from: a */
    public static String m36711a(Context context, UserInfoBean userInfoBean) {
        if (context == null) {
            return "";
        }
        context.getString(C8607R.string.open_vip_tip);
        int rechargeVipState = userInfoBean.getRechargeVipState();
        if (rechargeVipState == 1) {
            return context.getString(C8607R.string.free_cash_for_first_purchase);
        }
        if (rechargeVipState == 2) {
            return context.getString(C8607R.string.free_cash_for_purchase);
        }
        if (userInfoBean.getExpiredDays() > 0) {
            return userInfoBean.getExpiredDays() > 7 ? !TextUtils.isEmpty(userInfoBean.getForeverVipTitle()) ? userInfoBean.getForeverVipTitle() : context.getString(C8607R.string.f_expired_time, userInfoBean.getVipEndDate()) : context.getString(C8607R.string.f_left_days_expired, Integer.valueOf(userInfoBean.getExpiredDays()));
        }
        int vipLogo = userInfoBean.getVipLogo();
        if ((vipLogo < 5 || vipLogo > 8) && vipLogo != 14) {
            return context.getString(C8607R.string.open_vip_tip);
        }
        return context.getString(C8607R.string.vip_expired);
    }
}
