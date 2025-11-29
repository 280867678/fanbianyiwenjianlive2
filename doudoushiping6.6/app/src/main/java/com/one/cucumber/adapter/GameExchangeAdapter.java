package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.GameExchangeListBean;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.C10724x;

/* loaded from: classes4.dex */
public class GameExchangeAdapter extends QuickListRecyclerAdapter<GameExchangeListBean> {
    public GameExchangeAdapter() {
        super(C8607R.C8611layout.item_game_exchange);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, GameExchangeListBean gameExchangeListBean) {
        ImageView imageView = (ImageView) recyclerViewHolder.m40604d(C8607R.C8610id.iv_game_logo);
        TextView textView = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_game_balance);
        ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_game_name)).setText(gameExchangeListBean.getGameName());
        textView.setText(textView.getResources().getString(C8607R.string.f_balance, C10724x.m35990c(gameExchangeListBean.getBalance())));
        int gameCorp = gameExchangeListBean.getGameCorp();
        if (gameCorp == 1) {
            imageView.setImageResource(C8607R.C8609drawable.ic_game_bingbing);
        } else if (gameCorp == 2) {
            imageView.setImageResource(C8607R.C8609drawable.ic_game_bg);
        } else if (gameCorp == 3) {
            imageView.setImageResource(C8607R.C8609drawable.ic_game_ag);
        } else if (gameCorp != 6) {
            imageView.setImageResource(C8607R.mipmap.ic_launcher);
        } else {
            imageView.setImageResource(C8607R.C8609drawable.ic_game_wali);
        }
        m40621a((GameExchangeAdapter) recyclerViewHolder, i, C8607R.C8610id.btn_transfer_in, C8607R.C8610id.btn_transfer_out);
    }
}
