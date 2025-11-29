package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.widget.mzbanner.BannerViewHolder;
import com.one.tomato.widget.mzbanner.holder.MZHolderCreator;
import com.one.tomato.widget.mzbanner.holder.MZViewHolder;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHomeHeadView$initBanner$2 */
/* compiled from: CinemaHomeHeadView.kt */
final class CinemaHomeHeadView$initBanner$2<VH extends MZViewHolder<Object>> implements MZHolderCreator<MZViewHolder<?>> {
    public static final CinemaHomeHeadView$initBanner$2 INSTANCE = new CinemaHomeHeadView$initBanner$2();

    CinemaHomeHeadView$initBanner$2() {
    }

    /* Return type fixed from 'com.one.tomato.widget.mzbanner.BannerViewHolder' to match base method */
    @Override // com.one.tomato.widget.mzbanner.holder.MZHolderCreator
    public final MZViewHolder<?> createViewHolder() {
        return new BannerViewHolder();
    }
}
