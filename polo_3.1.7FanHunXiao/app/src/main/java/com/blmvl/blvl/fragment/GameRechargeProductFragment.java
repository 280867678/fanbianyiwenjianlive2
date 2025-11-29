package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.blmvl.blvl.adapter.GameProductAdapter;
import com.blmvl.blvl.bean.GameProductBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.util.GridSpacingItemDecoration;
import java.util.ArrayList;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p135d.DpUtil;

/* loaded from: classes.dex */
public class GameRechargeProductFragment extends AbsLazyFragment {

    /* renamed from: e */
    public RecyclerView f1185e;

    /* renamed from: f */
    public GameProductAdapter f1186f;

    /* renamed from: g */
    public ArrayList<GameProductBean> f1187g;

    /* renamed from: a */
    public static GameRechargeProductFragment m20454a(ArrayList<GameProductBean> arrayList) {
        GameRechargeProductFragment gameRechargeProductFragment = new GameRechargeProductFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("key_pay_list", arrayList);
        gameRechargeProductFragment.setArguments(bundle);
        return gameRechargeProductFragment;
    }

    /* renamed from: b */
    public final void m20453b(View view) {
        this.f1185e = (RecyclerView) view.findViewById(R.id.productRecyclerView);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.f1187g = getArguments().getParcelableArrayList("key_pay_list");
            ArrayList<GameProductBean> arrayList = this.f1187g;
            if (arrayList != null && !arrayList.isEmpty()) {
                m20453b(view);
                this.f1185e.setNestedScrollingEnabled(false);
                this.f1185e.setLayoutManager(new GridLayoutManager(getContext(), 3));
                this.f1185e.addItemDecoration(new GridSpacingItemDecoration(3, DpUtil.m9101a((Context) Objects.requireNonNull(getContext()), 12), true, true, true));
                this.f1186f = new GameProductAdapter();
                this.f1185e.setAdapter(this.f1186f);
                this.f1186f.refreshAddItems(this.f1187g);
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_game_recharge_product;
    }
}
