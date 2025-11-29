package com.seven.movie.home.mvp.ui.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.home.R;
import java.util.Arrays;
import java.util.List;

public class GameItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private List<Integer> icons;
    int itemType;

    public GameItemProvider(int i) {
        this.itemType = 11;
        this.icons = Arrays.asList(new Integer[]{Integer.valueOf(R.mipmap.game_tag_3), Integer.valueOf(R.mipmap.game_tag_1), Integer.valueOf(R.mipmap.game_tag_2), Integer.valueOf(R.mipmap.game_tag_4)});
        this.itemType = i;
    }

    public GameItemProvider() {
        this.itemType = 11;
        this.icons = Arrays.asList(new Integer[]{Integer.valueOf(R.mipmap.game_tag_3), Integer.valueOf(R.mipmap.game_tag_1), Integer.valueOf(R.mipmap.game_tag_2), Integer.valueOf(R.mipmap.game_tag_4)});
    }

    public int viewType() {
        return this.itemType;
    }

    public int layout() {
        return R.layout.item_home_game;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeItem multiTypeItem, int i) {
        hLWBaseViewHolder.itemView.setVisibility(multiTypeItem.getData() == null ? 4 : 0);
        if (multiTypeItem.getData() != 0) {
            Gamep gamep = (Gamep) multiTypeItem.getData();
            ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_home_game_container);
            HImageConfig hImageConfig = new HImageConfig(this.mContext);
            hImageConfig.providerPlaceholderPosterVertical();
            hImageConfig.loadRounderImage(imageView, gamep.getNewIconUrl(), 8);
            hLWBaseViewHolder.setText(R.id.tv_home_game_container, gamep.getGameName());
            i = 1;
            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.cv_home_game_container});
            int tagsIcon = gamep.getTagsIcon();
            if (tagsIcon != -1) {
                hLWBaseViewHolder.setImageResource(R.id.iv_tags, ((Integer) this.icons.get(gamep.getTagsIcon())).intValue());
            }
            multiTypeItem = R.id.iv_tags;
            if (tagsIcon == -1) {
                i = 0;
            }
            hLWBaseViewHolder.setGone(multiTypeItem, i);
        }
    }
}
