package com.one.tomato.mvp.ui.game.view;

import com.one.tomato.mvp.ui.papa.adapter.BannerViewHolder;
import com.one.tomato.widget.mzbanner.holder.MZHolderCreator;
import com.one.tomato.widget.mzbanner.holder.MZViewHolder;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GameTypeScrollTabFragment.kt */
/* loaded from: classes3.dex */
public final class GameTypeScrollTabFragment$initBanner$2<VH extends MZViewHolder<Object>> implements MZHolderCreator<MZViewHolder<?>> {
    public static final GameTypeScrollTabFragment$initBanner$2 INSTANCE = new GameTypeScrollTabFragment$initBanner$2();

    GameTypeScrollTabFragment$initBanner$2() {
    }

    @Override // com.one.tomato.widget.mzbanner.holder.MZHolderCreator
    /* renamed from: createViewHolder */
    public final MZViewHolder<?> createViewHolder2() {
        return new BannerViewHolder();
    }
}
