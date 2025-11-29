package com.seven.movie.user.mvp.model.entity.data;

import android.app.Activity;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.user.C5753R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tJ\u0010\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tH\u0002R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/user/mvp/model/entity/data/FeedBackHelper;", "", "()V", "list", "", "Lcom/seven/movie/commonres/entity/MyListBean;", "resIds", "", "getData", "", "initDefaultData", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackHelper {
    private List<MyListBean> list;
    private final int[] resIds = {C5753R.mipmap.fb_type_rchg, C5753R.mipmap.fb_type_film, C5753R.mipmap.fb_type_upload, C5753R.mipmap.fb_type_agent, C5753R.mipmap.fb_type_wd, C5753R.mipmap.fb_type_live, C5753R.mipmap.fb_type_game, C5753R.mipmap.fb_type_other};

    public FeedBackHelper() {
        initDefaultData();
    }

    private final List<MyListBean> initDefaultData() {
        this.list = new ArrayList();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        Intrinsics.checkNotNull(topActivity);
        Intrinsics.checkNotNullExpressionValue(topActivity, "AppManager.getAppManager().topActivity!!");
        int[] intArray = topActivity.getResources().getIntArray(C5753R.array.feedback_type);
        Intrinsics.checkNotNullExpressionValue(intArray, "AppManager.getAppManager…ay(R.array.feedback_type)");
        AppManager appManager2 = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
        Activity topActivity2 = appManager2.getTopActivity();
        Intrinsics.checkNotNull(topActivity2);
        Intrinsics.checkNotNullExpressionValue(topActivity2, "AppManager.getAppManager().topActivity!!");
        String[] stringArray = topActivity2.getResources().getStringArray(C5753R.array.feedback_name);
        Intrinsics.checkNotNullExpressionValue(stringArray, "AppManager.getAppManager…ay(R.array.feedback_name)");
        int length = intArray.length;
        for (int i = 0; i < length; i++) {
            MyListBean myListBean = new MyListBean();
            myListBean.setName(stringArray[i]);
            myListBean.setType(intArray[i]);
            myListBean.setResId(this.resIds[i]);
            List<MyListBean> list = this.list;
            if (list != null) {
                list.add(myListBean);
            }
        }
        return this.list;
    }

    @Nullable
    public final List<MyListBean> getData() {
        if (this.list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        List<MyListBean> list = this.list;
        Intrinsics.checkNotNull(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            List<MyListBean> list2 = this.list;
            Intrinsics.checkNotNull(list2);
            if (list2.get(i).isShowItem()) {
                List<MyListBean> list3 = this.list;
                Intrinsics.checkNotNull(list3);
                arrayList.add(list3.get(i));
            }
        }
        return arrayList;
    }
}
