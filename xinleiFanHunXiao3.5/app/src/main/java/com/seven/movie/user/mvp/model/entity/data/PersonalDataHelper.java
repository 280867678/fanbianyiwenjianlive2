package com.seven.movie.user.mvp.model.entity.data;

import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.user.C5753R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class PersonalDataHelper {
    private List<MyListBean> list;
    private int[] resIds = {C5753R.mipmap.my_widely_download, C5753R.mipmap.my_widely_record, C5753R.mipmap.my_widely_like, C5753R.mipmap.my_widely_buy, C5753R.mipmap.my_widely_works, C5753R.mipmap.my_widely_req, C5753R.mipmap.my_widely_create, C5753R.mipmap.my_widely_chat};

    public PersonalDataHelper() {
        initDefaultData();
    }

    public List<MyListBean> initDefaultData() {
        this.list = new ArrayList();
        int[] intArray = AppManager.getAppManager().getTopActivity().getResources().getIntArray(C5753R.array.person_type);
        String[] stringArray = AppManager.getAppManager().getTopActivity().getResources().getStringArray(C5753R.array.person_name);
        for (int i = 0; i < intArray.length; i++) {
            int i2 = intArray[i];
            String str = stringArray[i];
            MyListBean myListBean = new MyListBean();
            myListBean.setName(str);
            myListBean.setType(i2);
            myListBean.setResId(this.resIds[i]);
            this.list.add(myListBean);
        }
        return this.list;
    }

    public void showPersonalItem(int i, boolean z) {
        List<MyListBean> list = this.list;
        if (!(list == null || list.size() == 0)) {
            for (int i2 = 0; i2 < this.list.size(); i2++) {
                if (i == this.list.get(i2).getType()) {
                    this.list.get(i2).setShowItem(z);
                }
            }
        }
    }

    public List<MyListBean> getData() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.list.size(); i++) {
            if (this.list.get(i).isShowItem()) {
                arrayList.add(this.list.get(i));
            }
        }
        return arrayList;
    }
}
