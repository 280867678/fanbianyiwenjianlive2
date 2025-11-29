package com.seven.movie.commonres.loading;

import android.view.View;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.loading.Gloading;

/* loaded from: classes10.dex */
public class GlobalViewAdapter implements Gloading.Adapter {
    @Override // com.seven.movie.commonres.loading.Gloading.Adapter
    public View getView(Gloading.C4088Holder holder, View view, int i) {
        GlobalLoadingView globalLoadingView = (view == null || !(view instanceof GlobalLoadingView)) ? null : (GlobalLoadingView) view;
        if (globalLoadingView == null) {
            globalLoadingView = new GlobalLoadingView(holder.getContext(), holder.getRetryTask());
        }
        globalLoadingView.setStatus(i);
        LoadEntity loadEntity = (LoadEntity) holder.getData();
        if (i == 4 && loadEntity != null) {
            if (StringUtils.isNotEmpty(loadEntity.emptyThemeStr)) {
                globalLoadingView.setEmptyThemeMsg(loadEntity.emptyThemeStr);
            }
            String str = loadEntity.emptyStr;
            if (str != null) {
                globalLoadingView.setEmptyMsg(str);
            } else {
                globalLoadingView.setEmptyMsg(loadEntity.mEmptyMsg);
                globalLoadingView.setEmptyImg(loadEntity.mEmptyRes);
                globalLoadingView.setBtnDesc(loadEntity.mBtnDesc);
                globalLoadingView.setHasButton(loadEntity.mBtnDesc != 0);
            }
        }
        if (loadEntity != null) {
            loadEntity.setStatus(i);
        }
        return globalLoadingView;
    }
}
