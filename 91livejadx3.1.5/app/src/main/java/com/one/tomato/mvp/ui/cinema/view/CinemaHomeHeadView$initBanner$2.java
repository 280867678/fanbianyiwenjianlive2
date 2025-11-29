package com.one.tomato.mvp.ui.cinema.view;

import com.one.tomato.widget.mzbanner.BannerViewHolder;
import com.one.tomato.widget.mzbanner.holder.MZHolderCreator;
import com.one.tomato.widget.mzbanner.holder.MZViewHolder;

/* compiled from: CinemaHomeHeadView.kt */
/* loaded from: classes3.dex */
final class CinemaHomeHeadView$initBanner$2<VH extends MZViewHolder<Object>> implements MZHolderCreator<MZViewHolder<?>> {
    public static final CinemaHomeHeadView$initBanner$2 INSTANCE = new CinemaHomeHeadView$initBanner$2();

    CinemaHomeHeadView$initBanner$2() {
    }

    @Override // com.one.tomato.widget.mzbanner.holder.MZHolderCreator
    /* renamed from: createViewHolder */
    public final MZViewHolder<?> createViewHolder2() {
        return new BannerViewHolder();
    }
}
