package com.seven.movie.agent.mvp.adapter;

import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.agent.C3715R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes9.dex */
public class GameAdapter extends HLWBaseAdapter<Gamep, HLWBaseViewHolder> {
    private int bookMarkType;
    private List<Integer> icons = Arrays.asList(Integer.valueOf(C3715R.mipmap.game_tag_3), Integer.valueOf(C3715R.mipmap.game_tag_1), Integer.valueOf(C3715R.mipmap.game_tag_2), Integer.valueOf(C3715R.mipmap.game_tag_4));

    public GameAdapter() {
        super(C3715R.C3722layout.item_item_game);
    }

    public void onBindViewHolder(HLWBaseViewHolder hLWBaseViewHolder, int i) {
        super.onBindViewHolder((GameAdapter) hLWBaseViewHolder, i);
    }

    public void setBookMarkType(int i) {
        this.bookMarkType = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, Gamep gamep) {
        HImageConfig hImageConfig = hLWBaseViewHolder.getmHImageConfig();
        hImageConfig.providerDeepBg();
        ((CardView) hLWBaseViewHolder.getView(C3715R.C3720id.cv_icon)).getLayoutParams().height = getImageViewHeight();
        boolean z = false;
        hImageConfig.loadImg((ImageView) hLWBaseViewHolder.getView(C3715R.C3720id.cv_game_icon), gamep.getThreeIconUrl(), C3715R.C3719drawable.iv_my_grey_bg, false);
        hLWBaseViewHolder.setText(C3715R.C3720id.tv_name, StringUtils.emptyString(gamep.getGameName()));
        int tagsIcon = gamep.getTagsIcon();
        if (tagsIcon != -1) {
            hLWBaseViewHolder.setImageResource(C3715R.C3720id.iv_tags, this.icons.get(gamep.getTagsIcon()).intValue());
        }
        int i = C3715R.C3720id.iv_tags;
        if (tagsIcon != -1) {
            z = true;
        }
        hLWBaseViewHolder.setGone(i, z);
    }

    public int getImageViewHeight() {
        return ((((int) (DeviceUtils.getScreenWidth(this.mContext) - DeviceUtils.dpToPixel(this.mContext, 132.0f))) / 2) * 92) / 122;
    }
}
