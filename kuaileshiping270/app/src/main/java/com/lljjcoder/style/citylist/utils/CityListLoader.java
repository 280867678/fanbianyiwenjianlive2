package com.lljjcoder.style.citylist.utils;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lljjcoder.Constant;
import com.lljjcoder.style.citylist.bean.CityInfoBean;
import com.lljjcoder.utils.C2513utils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class CityListLoader {
    public static final String BUNDATA = "bundata";
    public static volatile CityListLoader instance;
    public static List<CityInfoBean> mCityListData = new ArrayList();
    public static List<CityInfoBean> mProListData = new ArrayList();

    public static CityListLoader getInstance() {
        if (instance == null) {
            synchronized (CityListLoader.class) {
                if (instance == null) {
                    instance = new CityListLoader();
                }
            }
        }
        return instance;
    }

    public List<CityInfoBean> getCityListData() {
        return mCityListData;
    }

    public List<CityInfoBean> getProListData() {
        return mProListData;
    }

    public void loadCityData(Context context) {
        ArrayList arrayList = (ArrayList) new Gson().fromJson(C2513utils.getJson(context, Constant.CITY_DATA), new TypeToken<ArrayList<CityInfoBean>>() { // from class: com.lljjcoder.style.citylist.utils.CityListLoader.1
        }.getType());
        if (!(arrayList == null || arrayList.isEmpty())) {
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList<CityInfoBean> cityList = ((CityInfoBean) arrayList.get(i)).getCityList();
                for (int i2 = 0; i2 < cityList.size(); i2++) {
                    mCityListData.add(cityList.get(i2));
                }
            }
        }
    }

    public void loadProData(Context context) {
        mProListData = (List) new Gson().fromJson(C2513utils.getJson(context, Constant.CITY_DATA), new TypeToken<ArrayList<CityInfoBean>>() { // from class: com.lljjcoder.style.citylist.utils.CityListLoader.2
        }.getType());
    }
}
