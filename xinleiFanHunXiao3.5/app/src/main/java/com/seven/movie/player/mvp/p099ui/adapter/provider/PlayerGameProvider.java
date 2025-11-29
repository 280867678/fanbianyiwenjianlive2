package com.seven.movie.player.mvp.p099ui.adapter.provider;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.player.bean.MultiTypeBaseData;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.adapter.PlayerGameAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/adapter/provider/PlayerGameProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonservice/player/bean/MultiTypeBaseData;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "gameListener", "Lcom/seven/movie/player/mvp/ui/adapter/PlayerGameAdapter$GameListener;", "(Lcom/seven/movie/player/mvp/ui/adapter/PlayerGameAdapter$GameListener;)V", "convert", "", "holder", "data", "position", "", TtmlNode.TAG_LAYOUT, "viewType", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.adapter.provider.PlayerGameProvider */
/* loaded from: classes3.dex */
public final class PlayerGameProvider extends BaseItemProvider<MultiTypeBaseData, HLWBaseViewHolder> {
    private PlayerGameAdapter.GameListener gameListener;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }

    public PlayerGameProvider(@NotNull PlayerGameAdapter.GameListener gameListener) {
        Intrinsics.checkNotNullParameter(gameListener, "gameListener");
        this.gameListener = gameListener;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C5255R.C5262layout.item_player_game;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [com.seven.movie.commonservice.wallet.bean.Gamep, T] */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeBaseData multiTypeBaseData, final int i) {
        HImageConfig hImageConfig;
        ImageView imageView;
        RelativeLayout relativeLayout;
        Boolean bool = null;
        if ((multiTypeBaseData != null ? multiTypeBaseData.getData() : null) instanceof Gamep) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object data = multiTypeBaseData != null ? multiTypeBaseData.getData() : null;
            if (data != null) {
                objectRef.element = (Gamep) data;
                if (hLWBaseViewHolder != null) {
                    hImageConfig = hLWBaseViewHolder.getmHImageConfig();
                } else {
                    hImageConfig = null;
                }
                if (hImageConfig != null) {
                    hImageConfig.providerGameAvatar();
                }
                if (hLWBaseViewHolder != null) {
                    imageView = (ImageView) hLWBaseViewHolder.getView(C5255R.C5260id.cv_game_icon);
                } else {
                    imageView = null;
                }
                if (hImageConfig != null) {
                    Intrinsics.checkNotNull(imageView);
                    Gamep gamep = (Gamep) objectRef.element;
                    hImageConfig.loadGifImg(imageView, gamep != null ? gamep.getNewIconUrl() : null);
                }
                if (imageView != null) {
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.adapter.provider.PlayerGameProvider$convert$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            PlayerGameAdapter.GameListener gameListener;
                            gameListener = PlayerGameProvider.this.gameListener;
                            if (gameListener != null) {
                                gameListener.getGameData((Gamep) objectRef.element, i);
                            }
                        }
                    });
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(C5255R.C5260id.iv_select, ((Gamep) objectRef.element).isSelect());
                }
                if (hLWBaseViewHolder != null) {
                    relativeLayout = (RelativeLayout) hLWBaseViewHolder.getView(C5255R.C5260id.rl_item);
                } else {
                    relativeLayout = null;
                }
                Gamep gamep2 = (Gamep) objectRef.element;
                if (gamep2 != null) {
                    bool = Boolean.valueOf(gamep2.isSelect());
                }
                if (bool.booleanValue()) {
                    if (relativeLayout != null) {
                        relativeLayout.setScaleX(1.1f);
                    }
                    if (relativeLayout != null) {
                        relativeLayout.setScaleY(1.1f);
                        return;
                    }
                    return;
                }
                if (relativeLayout != null) {
                    relativeLayout.setScaleX(1.0f);
                }
                if (relativeLayout != null) {
                    relativeLayout.setScaleY(1.0f);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
        }
    }
}
