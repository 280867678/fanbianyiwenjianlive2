package com.wasai.apk.bean;

import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseBean;

/* loaded from: classes2.dex */
public class ActiveFileBean extends BaseBean {
    public int isConsume;
    public String t_cover_img_url;
    public int t_file_type;
    public String t_file_url;
    public int t_gold;
    public int t_id;
    public int t_is_private;
    public String t_video_time;

    public boolean judgePrivate(int i) {
        return this.t_gold > 0 && this.isConsume == 0 && !AppManager.m4489h().m4491f().isVipOrSVipMan() && AppManager.m4489h().m4491f().t_id != i;
    }
}
