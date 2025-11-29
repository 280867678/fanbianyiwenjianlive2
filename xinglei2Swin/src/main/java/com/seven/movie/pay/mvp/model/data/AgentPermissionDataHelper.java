package com.seven.movie.pay.mvp.model.data;

import android.app.Activity;
import android.content.res.Resources;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.pay.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006J\u0006\u0010\u000f\u001a\u00020\u0010R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/seven/movie/pay/mvp/model/data/AgentPermissionDataHelper;", "", "()V", "listData", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonres/entity/MyListBean;", "Lkotlin/collections/ArrayList;", "resIds", "", "", "getResIds", "()Ljava/util/List;", "setResIds", "(Ljava/util/List;)V", "getData", "initData", "", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class AgentPermissionDataHelper {
    private ArrayList<MyListBean> listData = new ArrayList();
    @NotNull
    private List<Integer> resIds = CollectionsKt.listOf(Integer.valueOf(R.mipmap.agent_prefor_advan_1), Integer.valueOf(R.mipmap.agent_prefor_advan_2), Integer.valueOf(R.mipmap.agent_prefor_advan_3), Integer.valueOf(R.mipmap.agent_prefor_advan_4), Integer.valueOf(R.mipmap.agent_prefor_advan_5));

    @NotNull
    public final List<Integer> getResIds() {
        return this.resIds;
    }

    public final void setResIds(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.resIds = list;
    }

    public final void initData() {
        Object stringArray;
        int i;
        int length;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        if (topActivity != null) {
            Resources resources = topActivity.getResources();
            if (resources != null) {
                stringArray = resources.getStringArray(R.array.agent_permission_name);
                i = 0;
                Intrinsics.checkNotNull(stringArray);
                length = stringArray.length;
                while (i < length) {
                    MyListBean myListBean = new MyListBean();
                    myListBean.setName(stringArray == null ? stringArray[i] : null);
                    myListBean.setResId(((Number) this.resIds.get(i)).intValue());
                    this.listData.add(myListBean);
                    i++;
                }
            }
        }
        stringArray = null;
        i = 0;
        Intrinsics.checkNotNull(stringArray);
        length = stringArray.length;
        while (i < length) {
            MyListBean myListBean2 = new MyListBean();
            if (stringArray == null) {
            }
            myListBean2.setName(stringArray == null ? stringArray[i] : null);
            myListBean2.setResId(((Number) this.resIds.get(i)).intValue());
            this.listData.add(myListBean2);
            i++;
        }
    }

    @NotNull
    public final ArrayList<MyListBean> getData() {
        return this.listData;
    }
}
