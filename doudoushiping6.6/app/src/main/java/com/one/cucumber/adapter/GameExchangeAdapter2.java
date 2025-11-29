package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.RecyclerView;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.GameExchangeListBean;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.C10724x;
import java.util.Collection;
import java.util.List;

/* loaded from: classes4.dex */
public class GameExchangeAdapter2 extends QuickListRecyclerAdapter<GameExchangeListBean> {

    /* renamed from: a */
    private static final String f28160a = "selection_change";

    /* renamed from: b */
    private int f28161b = -1;

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(@AbstractC0208af RecyclerView.ViewHolder viewHolder, int i, @AbstractC0208af List list) {
        m41871a((RecyclerViewHolder) viewHolder, i, (List<Object>) list);
    }

    public GameExchangeAdapter2() {
        super(C8607R.C8611layout.item_wallet_exchange_game);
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
    }

    /* renamed from: a */
    public void m41871a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, @AbstractC0208af List<Object> list) {
        CheckBox checkBox = (CheckBox) recyclerViewHolder.m40604d(C8607R.C8610id.cb_selected);
        ImageView imageView = (ImageView) recyclerViewHolder.m40604d(C8607R.C8610id.iv_selected);
        int i2 = 0;
        boolean z = i == this.f28161b;
        checkBox.setChecked(z);
        if (!z) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        if (list.isEmpty()) {
            super.onBindViewHolder(recyclerViewHolder, i, list);
        }
    }

    @Override // com.one.cucumber.recycler.ListRecyclerAdapter
    /* renamed from: a */
    public void mo40618a(@AbstractC0209ag Collection<GameExchangeListBean> collection) {
        if (m40611d() || collection == null || this.f28161b >= collection.size()) {
            this.f28161b = 0;
        }
        super.mo40618a((Collection) collection);
    }

    /* renamed from: a */
    public void m41873a(int i) {
        int i2 = this.f28161b;
        if (i2 != i) {
            this.f28161b = i;
            notifyItemChanged(i2, f28160a);
            notifyItemChanged(i, f28160a);
        }
    }

    /* renamed from: a */
    public GameExchangeListBean m41874a() {
        return mo40616b(this.f28161b);
    }
}
