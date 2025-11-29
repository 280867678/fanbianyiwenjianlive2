package com.lljjcoder.style.citylist;

import com.lljjcoder.style.citylist.bean.CityInfoBean;

/* loaded from: classes6.dex */
public class CConfig {
    public static CityInfoBean sCityInfoBean;

    public static CityInfoBean getCitySelected() {
        return sCityInfoBean;
    }

    public static void setCity(CityInfoBean cityInfoBean) {
        sCityInfoBean = cityInfoBean;
    }
}
