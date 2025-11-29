package com.wasai.apk.bean;

import android.content.Context;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseBean;
import com.wasai.apk.p436j.ToastUtil;

/* loaded from: classes2.dex */
public class ChatUserInfo extends BaseBean {
    public int gold;
    public String headUrl;
    public String nickName;
    public String phone;
    public int t_id;
    public int t_role;
    public String t_token;
    public int t_sex = 2;
    public int t_is_vip = 1;
    public int t_is_svip = 1;

    public int getVipState() {
        return this.t_is_vip;
    }

    public int getIdCard() {
        return this.t_id + 10000;
    }

    public final boolean isSameSex(int i) {
        return this.t_sex == i;
    }

    public final boolean isWomenActor() {
        return this.t_sex == 0 && this.t_role == 1;
    }

    public final boolean isSexMan() {
        return this.t_sex == 1;
    }

    public final boolean isNotVipSVipUser() {
        return !isVipOrSVip() && isSexMan();
    }

    public final boolean isVipOrSVip() {
        return isVip() || isSVip();
    }

    public final boolean isVipOrSVipMan() {
        return isVipOrSVip() && isSexMan();
    }

    public final boolean isVip() {
        return this.t_is_vip == 0;
    }

    public final boolean isSVip() {
        return this.t_is_svip == 0;
    }

    public final boolean isSameSexToast(Context context, int i) {
        boolean z = this.t_sex == i;
        if (z) {
            ToastUtil.m3822a(context, (int) R.string.sex_can_not_communicate);
        }
        return z;
    }
}
