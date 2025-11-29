package com.seven.movie.user.mvp.model.entity.data;

import android.app.Activity;
import android.content.res.Resources;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.user.C5753R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006J\u0006\u0010\u0013\u001a\u00020\u0014R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/user/mvp/model/entity/data/CreatorDataHelper;", "", "()V", "listData", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonres/entity/MyListBean;", "Lkotlin/collections/ArrayList;", "getListData", "()Ljava/util/ArrayList;", "setListData", "(Ljava/util/ArrayList;)V", "resIds", "", "", "getResIds", "()Ljava/util/List;", "setResIds", "(Ljava/util/List;)V", "getData", "initData", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CreatorDataHelper {
    @NotNull
    private ArrayList<MyListBean> listData = new ArrayList<>();
    @NotNull
    private List<Integer> resIds;

    public CreatorDataHelper() {
        List<Integer> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(C5753R.mipmap.create_rank_ic_1), Integer.valueOf(C5753R.mipmap.create_rank_ic_2), Integer.valueOf(C5753R.mipmap.create_rank_ic_3), Integer.valueOf(C5753R.mipmap.create_rank_ic_4)});
        this.resIds = listOf;
    }

    @NotNull
    public final List<Integer> getResIds() {
        return this.resIds;
    }

    public final void setResIds(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.resIds = list;
    }

    @NotNull
    public final ArrayList<MyListBean> getListData() {
        return this.listData;
    }

    public final void setListData(@NotNull ArrayList<MyListBean> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.listData = arrayList;
    }

    public final void initData() {
        Resources resources;
        Resources resources2;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        int[] intArray = (topActivity == null || (resources2 = topActivity.getResources()) == null) ? null : resources2.getIntArray(C5753R.array.creator_type);
        AppManager appManager2 = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
        Activity topActivity2 = appManager2.getTopActivity();
        String[] stringArray = (topActivity2 == null || (resources = topActivity2.getResources()) == null) ? null : resources.getStringArray(C5753R.array.creator_name);
        Intrinsics.checkNotNull(intArray);
        int length = intArray.length;
        for (int i = 0; i < length; i++) {
            MyListBean myListBean = new MyListBean();
            myListBean.setName(stringArray != null ? stringArray[i] : null);
            myListBean.setType((intArray != null ? Integer.valueOf(intArray[i]) : null).intValue());
            myListBean.setResId(this.resIds.get(i).intValue());
            this.listData.add(myListBean);
        }
    }

    @NotNull
    public final ArrayList<MyListBean> getData() {
        return this.listData;
    }
}
