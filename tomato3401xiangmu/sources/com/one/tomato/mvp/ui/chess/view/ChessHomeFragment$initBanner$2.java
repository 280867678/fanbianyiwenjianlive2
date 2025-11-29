package com.one.tomato.mvp.ui.chess.view;

import com.one.tomato.mvp.ui.papa.adapter.BannerViewHolder;
import com.one.tomato.widget.mzbanner.holder.MZHolderCreator;
import com.one.tomato.widget.mzbanner.holder.MZViewHolder;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ChessHomeFragment.kt */
/* loaded from: classes3.dex */
public final class ChessHomeFragment$initBanner$2<VH extends MZViewHolder<Object>> implements MZHolderCreator<MZViewHolder<?>> {
    public static final ChessHomeFragment$initBanner$2 INSTANCE = new ChessHomeFragment$initBanner$2();

    ChessHomeFragment$initBanner$2() {
    }

    @Override // com.one.tomato.widget.mzbanner.holder.MZHolderCreator
    /* renamed from: createViewHolder */
    public final MZViewHolder<?> createViewHolder2() {
        return new BannerViewHolder(true);
    }
}
