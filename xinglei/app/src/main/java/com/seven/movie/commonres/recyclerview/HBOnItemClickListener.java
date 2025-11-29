package com.seven.movie.commonres.recyclerview;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.AntiShake;

/* loaded from: classes10.dex */
public abstract class HBOnItemClickListener implements BaseQuickAdapter.OnItemClickListener {
    public abstract void onMultiItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (!AntiShake.check(Integer.valueOf(view.getId()))) {
            onMultiItemClick(baseQuickAdapter, view, i);
        }
    }
}
