package com.seven.movie.home.mvp.p080ui.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.home.C4540R;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.seven.movie.home.mvp.ui.adapter.GameItemProvider */
/* loaded from: classes12.dex */
public class GameItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private List<Integer> icons;
    int itemType;

    public GameItemProvider(int i) {
        this.itemType = 11;
        this.icons = Arrays.asList(Integer.valueOf(C4540R.mipmap.game_tag_3), Integer.valueOf(C4540R.mipmap.game_tag_1), Integer.valueOf(C4540R.mipmap.game_tag_2), Integer.valueOf(C4540R.mipmap.game_tag_4));
        this.itemType = i;
    }

    public GameItemProvider() {
        this.itemType = 11;
        this.icons = Arrays.asList(Integer.valueOf(C4540R.mipmap.game_tag_3), Integer.valueOf(C4540R.mipmap.game_tag_1), Integer.valueOf(C4540R.mipmap.game_tag_2), Integer.valueOf(C4540R.mipmap.game_tag_4));
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return this.itemType;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4540R.C4547layout.item_home_game;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeItem multiTypeItem, int i) {
        hLWBaseViewHolder.itemView.setVisibility(multiTypeItem.getData() == null ? 4 : 0);
        if (multiTypeItem.getData() != null) {
            Gamep gamep = (Gamep) multiTypeItem.getData();
            HImageConfig hImageConfig = new HImageConfig(this.mContext);
            hImageConfig.providerPlaceholderPosterVertical();
            hImageConfig.loadRounderImage((ImageView) hLWBaseViewHolder.getView(C4540R.C4545id.iv_home_game_container), gamep.getNewIconUrl(), 8);
            hLWBaseViewHolder.setText(C4540R.C4545id.tv_home_game_container, gamep.getGameName());
            boolean z = true;
            hLWBaseViewHolder.addOnClickListener(C4540R.C4545id.cv_home_game_container);
            int tagsIcon = gamep.getTagsIcon();
            if (tagsIcon != -1) {
                hLWBaseViewHolder.setImageResource(C4540R.C4545id.iv_tags, this.icons.get(gamep.getTagsIcon()).intValue());
            }
            int i2 = C4540R.C4545id.iv_tags;
            if (tagsIcon == -1) {
                z = false;
            }
            hLWBaseViewHolder.setGone(i2, z);
        }
    }
}
