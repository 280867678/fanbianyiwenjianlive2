package com.seven.movie.commonres.loading;

import android.view.View;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.loading.Gloading.Adapter;
import com.seven.movie.commonres.loading.Gloading.Holder;

public class GlobalViewAdapter implements Adapter {
    public View getView(Holder holder, View view, int i) {
        view = (view == null || !(view instanceof GlobalLoadingView)) ? null : (GlobalLoadingView) view;
        if (view == null) {
            view = new GlobalLoadingView(holder.getContext(), holder.getRetryTask());
        }
        view.setStatus(i);
        LoadEntity loadEntity = (LoadEntity) holder.getData();
        if (i == 4 && loadEntity != null) {
            if (StringUtils.isNotEmpty(loadEntity.emptyThemeStr)) {
                view.setEmptyThemeMsg(loadEntity.emptyThemeStr);
            }
            String str = loadEntity.emptyStr;
            if (str != null) {
                view.setEmptyMsg(str);
            } else {
                view.setEmptyMsg(loadEntity.mEmptyMsg);
                view.setEmptyImg(loadEntity.mEmptyRes);
                view.setBtnDesc(loadEntity.mBtnDesc);
                view.setHasButton(loadEntity.mBtnDesc != 0);
            }
        }
        if (loadEntity != null) {
            loadEntity.setStatus(i);
        }
        return view;
    }
}
