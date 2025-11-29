package com.one.cucumber.p292ui.common;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.ChannelAvStarNewBean;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.avstar.AvClassifyActivity;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.widget.adapter.AvStarAdapter;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.common.ContentRecyclerViewFragment */
/* loaded from: classes4.dex */
public class ContentRecyclerViewFragment extends BaseFragment {

    /* renamed from: a */
    RecyclerView f31681a;

    /* renamed from: b */
    private TextView f31682b;

    /* renamed from: c */
    private TextView f31683c;

    /* renamed from: d */
    private ImageView f31684d;

    /* renamed from: e */
    private ArrayList<ChannelAvStarNewBean> f31685e;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f31683c.setText(getResources().getString(C8607R.string.txt_more_av, Integer.valueOf(this.f31685e.get(0).getTuijianCnt())));
        this.f31683c.setVisibility(0);
        this.f31681a.setLayoutManager(new LinearLayoutManager(getActivity()));
        AvStarAdapter avStarAdapter = new AvStarAdapter(this.f31685e.get(0).getActors());
        this.f31681a.setAdapter(avStarAdapter);
        avStarAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.common.ContentRecyclerViewFragment.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ChannelAvStarNewBean.ActorsBean actorsBean = ((ChannelAvStarNewBean) ContentRecyclerViewFragment.this.f31685e.get(0)).getActors().get(i);
                UserSpaceActivity.m38662a(ContentRecyclerViewFragment.this.mContext, actorsBean.getMyInviteCode());
                C8932e.m41311a("发现", C9025c.C9066f.C9069c.f29937a, "演员推荐列表", actorsBean.getNameCn());
            }
        });
        this.f31683c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.common.ContentRecyclerViewFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GridItem gridItem = new GridItem();
                gridItem.setFilter(1);
                gridItem.setNavid(0);
                gridItem.setMovid(0);
                gridItem.setNavCls(0);
                gridItem.setClassId(0);
                AvClassifyActivity.m40205a(ContentRecyclerViewFragment.this.mContext, gridItem);
                C8932e.m41311a("发现", C9025c.C9066f.C9069c.f29937a, "演员更多");
            }
        });
        this.f31684d.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.common.ContentRecyclerViewFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GridItem gridItem = new GridItem();
                gridItem.setFilter(1);
                gridItem.setNavid(0);
                gridItem.setMovid(0);
                gridItem.setNavCls(0);
                gridItem.setClassId(0);
                AvClassifyActivity.m40205a(ContentRecyclerViewFragment.this.mContext, gridItem);
                C8932e.m41311a("发现", C9025c.C9066f.C9069c.f29937a, "演员更多");
            }
        });
        return onCreateView;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f31685e = (ArrayList) getArguments().getSerializable("datas");
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_content_recycler_view;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31682b = (TextView) findViewById(C8607R.C8610id.content_name);
        this.f31683c = (TextView) findViewById(C8607R.C8610id.more_type);
        this.f31684d = (ImageView) findViewById(C8607R.C8610id.more);
        this.f31681a = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
    }
}
