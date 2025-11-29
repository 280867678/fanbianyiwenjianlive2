package com.seven.movie.player.mvp.p099ui.adapter;

import android.widget.TextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import com.seven.movie.player.C5255R;

/* renamed from: com.seven.movie.player.mvp.ui.adapter.PlayerSettingAdapter */
/* loaded from: classes3.dex */
public class PlayerSettingAdapter extends HLWBaseAdapter<PlayerUserLine, HLWBaseViewHolder> {
    public PlayerSettingAdapter() {
        super(C5255R.C5262layout.item_player_resolution);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, PlayerUserLine playerUserLine) {
        super.convert((PlayerSettingAdapter) hLWBaseViewHolder, (HLWBaseViewHolder) playerUserLine);
        TextView textView = (TextView) hLWBaseViewHolder.getView(C5255R.C5260id.tv_player_resolution);
        textView.setText(playerUserLine.getItemName());
        if (playerUserLine.getItemSelect()) {
            textView.setSelected(true);
        } else {
            textView.setSelected(false);
        }
    }
}
