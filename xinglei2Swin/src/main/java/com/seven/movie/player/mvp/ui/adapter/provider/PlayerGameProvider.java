package com.seven.movie.player.mvp.ui.adapter.provider;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.player.bean.MultiTypeBaseData;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.adapter.PlayerGameAdapter.GameListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/seven/movie/player/mvp/ui/adapter/provider/PlayerGameProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonservice/player/bean/MultiTypeBaseData;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "gameListener", "Lcom/seven/movie/player/mvp/ui/adapter/PlayerGameAdapter$GameListener;", "(Lcom/seven/movie/player/mvp/ui/adapter/PlayerGameAdapter$GameListener;)V", "convert", "", "holder", "data", "position", "", "layout", "viewType", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PlayerGameProvider extends BaseItemProvider<MultiTypeBaseData, HLWBaseViewHolder> {
    private GameListener gameListener;

    public int viewType() {
        return 1;
    }

    public PlayerGameProvider(@NotNull GameListener gameListener) {
        Intrinsics.checkNotNullParameter(gameListener, "gameListener");
        this.gameListener = gameListener;
    }

    public int layout() {
        return R.layout.item_player_game;
    }

    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeBaseData multiTypeBaseData, int i) {
        Boolean bool = null;
        if ((multiTypeBaseData != null ? multiTypeBaseData.getData() : null) instanceof Gamep) {
            ObjectRef objectRef = new ObjectRef();
            multiTypeBaseData = multiTypeBaseData != null ? multiTypeBaseData.getData() : null;
            if (multiTypeBaseData != null) {
                objectRef.element = (Gamep) multiTypeBaseData;
                multiTypeBaseData = hLWBaseViewHolder != null ? hLWBaseViewHolder.getmHImageConfig() : null;
                if (multiTypeBaseData != null) {
                    multiTypeBaseData.providerGameAvatar();
                }
                ImageView imageView = hLWBaseViewHolder != null ? (ImageView) hLWBaseViewHolder.getView(R.id.cv_game_icon) : null;
                if (multiTypeBaseData != null) {
                    Intrinsics.checkNotNull(imageView);
                    Gamep gamep = (Gamep) objectRef.element;
                    multiTypeBaseData.loadGifImg(imageView, gamep != null ? gamep.getNewIconUrl() : null);
                }
                if (imageView != null) {
                    imageView.setOnClickListener(new PlayerGameProvider$convert$1(this, objectRef, i));
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(R.id.iv_select, ((Gamep) objectRef.element).isSelect());
                }
                hLWBaseViewHolder = hLWBaseViewHolder != null ? (RelativeLayout) hLWBaseViewHolder.getView(R.id.rl_item) : null;
                Gamep gamep2 = (Gamep) objectRef.element;
                if (gamep2 != null) {
                    bool = Boolean.valueOf(gamep2.isSelect());
                }
                if (bool.booleanValue() != null) {
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder.setScaleX(1.1f);
                    }
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder.setScaleY(1.1f);
                        return;
                    }
                    return;
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setScaleX(1.0f);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setScaleY(1.0f);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
        }
    }
}
