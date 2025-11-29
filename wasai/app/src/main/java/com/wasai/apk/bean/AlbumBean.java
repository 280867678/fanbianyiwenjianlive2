package com.wasai.apk.bean;

import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseBean;

/* loaded from: classes2.dex */
public class AlbumBean extends BaseBean {
    public int is_see;
    public int laudtotal;
    public String t_addres_url;
    public int t_auditing_type = 3;
    public int t_file_type;
    public String t_handImg;
    public int t_id;
    public int t_is_first;
    public int t_is_private;
    public int t_money;
    public String t_nickName;
    public String t_title;
    public int t_user_id;
    public String t_video_img;

    public boolean isLock() {
        return this.t_is_private == 1;
    }

    public boolean canSee() {
        return this.t_is_private != 1 || this.is_see != 0 || AppManager.m4489h().m4491f().t_id == this.t_user_id || AppManager.m4489h().m4491f().isVipOrSVip();
    }
}
