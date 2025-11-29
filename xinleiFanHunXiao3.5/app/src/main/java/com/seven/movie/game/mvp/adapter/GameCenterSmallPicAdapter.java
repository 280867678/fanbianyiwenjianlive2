package com.seven.movie.game.mvp.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.game.C4510R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/game/mvp/adapter/GameCenterSmallPicAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "viewHolder", "gamep", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class GameCenterSmallPicAdapter extends HLWBaseAdapter<Gamep, HLWBaseViewHolder> {
    public GameCenterSmallPicAdapter() {
        super(C4510R.C4517layout.item_game_small);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable Gamep gamep) {
        ImageView imageView;
        BaseViewHolder addOnClickListener;
        String str;
        Boolean bool = null;
        HImageConfig hImageConfig = hLWBaseViewHolder != null ? hLWBaseViewHolder.getmHImageConfig() : null;
        if (hLWBaseViewHolder != null) {
            imageView = (ImageView) hLWBaseViewHolder.getView(C4510R.C4515id.iv_icon);
        } else {
            imageView = null;
        }
        if (hImageConfig != null) {
            Intrinsics.checkNotNull(imageView);
            if (gamep == null || (str = gamep.getNewIconUrl()) == null) {
                str = "";
            }
            hImageConfig.loadImg(imageView, str, C4510R.C4514drawable.bg_avtar, true);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4510R.C4515id.tv_name, gamep != null ? gamep.getGameName() : null);
        }
        if (hLWBaseViewHolder != null) {
            int i = C4510R.C4515id.iv_like;
            if (gamep != null) {
                bool = gamep.getLikeFlag();
            }
            hLWBaseViewHolder.setImageResource(i, Intrinsics.areEqual((Object) bool, (Object) true) ? C4510R.mipmap.home_game_like_sel : C4510R.mipmap.home_game_like_nor);
        }
        if (hLWBaseViewHolder != null && (addOnClickListener = hLWBaseViewHolder.addOnClickListener(C4510R.C4515id.iv_like)) != null) {
            addOnClickListener.addOnClickListener(C4510R.C4515id.fl_layout);
        }
    }
}
