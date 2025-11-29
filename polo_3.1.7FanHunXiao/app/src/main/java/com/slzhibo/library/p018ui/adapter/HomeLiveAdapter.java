package com.slzhibo.library.p018ui.adapter;

import android.support.p001v4.app.Fragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.p304t.p305a.p432i.p437k0.HomeLiveAdapterUtils;

/* renamed from: com.slzhibo.library.ui.adapter.HomeLiveAdapter */
/* loaded from: classes2.dex */
public class HomeLiveAdapter extends BaseQuickAdapter<LiveEntity, BaseViewHolder> {
    public HomeLiveAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LiveEntity liveEntity) {
        HomeLiveAdapterUtils.m1334a(this.mContext, baseViewHolder, liveEntity);
    }

    public HomeLiveAdapter(Fragment fragment, int i) {
        super(i);
    }
}
