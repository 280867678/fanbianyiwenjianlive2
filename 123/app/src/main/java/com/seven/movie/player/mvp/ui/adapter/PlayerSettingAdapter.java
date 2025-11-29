package com.seven.movie.player.mvp.ui.adapter;

import android.widget.TextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import com.seven.movie.player.R;

/* loaded from: classes2.dex */
public class PlayerSettingAdapter extends HLWBaseAdapter<PlayerUserLine, HLWBaseViewHolder> {
    public PlayerSettingAdapter() {
        super(R.layout.item_player_resolution);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, PlayerUserLine playerUserLine) {
        super.convert((PlayerSettingAdapter) hLWBaseViewHolder, (HLWBaseViewHolder) playerUserLine);
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_player_resolution);
        textView.setText(playerUserLine.getItemName());
        if (playerUserLine.getItemSelect()) {
            textView.setSelected(true);
        } else {
            textView.setSelected(false);
        }
    }
}
