package com.seven.movie.commonres.loading;

import android.util.Log;
import android.view.View;
import com.seven.movie.commonres.loading.Gloading.Adapter;
import com.seven.movie.commonres.loading.Gloading.Holder;

public class LVLoadingAdapter implements Adapter {
    public View getView(Holder holder, View view, int i) {
        view = (view == null || !(view instanceof LVStateView)) ? null : (LVStateView) view;
        if (view == null) {
            view = new LVStateView(holder.getContext(), holder.getRetryTask());
        }
        if (holder.getData() instanceof String) {
            view.setEmptyMsg((String) holder.getData());
        }
        view.setStatus(i);
        holder = new StringBuilder();
        holder.append("status:");
        holder.append(i);
        Log.i("LVLA", holder.toString());
        return view;
    }
}
