package com.one.tomato.mvp.ui.circle.utils;

import com.one.tomato.entity.BaseResponse;
import com.one.tomato.entity.db.CircleDiscoverListBean;
import com.one.tomato.utils.LogUtil;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CircleAllUtils.kt */
/* loaded from: classes3.dex */
public final class CircleAllUtils$initPostInsertCircle$1<T> implements Consumer<BaseResponse<ArrayList<CircleDiscoverListBean>>> {
    public static final CircleAllUtils$initPostInsertCircle$1 INSTANCE = new CircleAllUtils$initPostInsertCircle$1();

    CircleAllUtils$initPostInsertCircle$1() {
    }

    public final void accept(BaseResponse<ArrayList<CircleDiscoverListBean>> baseResponse) {
        ArrayList arrayList;
        if (baseResponse instanceof BaseResponse) {
            ArrayList<CircleDiscoverListBean> data = baseResponse.getData();
            if (!(data == null || data.isEmpty())) {
                CircleAllUtils circleAllUtils = CircleAllUtils.INSTANCE;
                arrayList = CircleAllUtils.postInsertCircle;
                arrayList.addAll(baseResponse.getData());
            }
        } else if (baseResponse instanceof Throwable) {
            LogUtil.d("yan", "推荐的圈子错误 ++" + ((Throwable) baseResponse).getMessage());
        }
    }
}
