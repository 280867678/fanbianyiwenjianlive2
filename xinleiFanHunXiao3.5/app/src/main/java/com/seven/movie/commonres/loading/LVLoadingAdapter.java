package com.seven.movie.commonres.loading;

import android.util.Log;
import android.view.View;
import com.seven.movie.commonres.loading.Gloading;

/* loaded from: classes10.dex */
public class LVLoadingAdapter implements Gloading.Adapter {
    @Override // com.seven.movie.commonres.loading.Gloading.Adapter
    public View getView(Gloading.C4088Holder holder, View view, int i) {
        LVStateView lVStateView = (view == null || !(view instanceof LVStateView)) ? null : (LVStateView) view;
        if (lVStateView == null) {
            lVStateView = new LVStateView(holder.getContext(), holder.getRetryTask());
        }
        if (holder.getData() instanceof String) {
            lVStateView.setEmptyMsg((String) holder.getData());
        }
        lVStateView.setStatus(i);
        Log.i("LVLA", "status:" + i);
        return lVStateView;
    }
}
