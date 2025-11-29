package com.wasai.apk.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.bean.GirlListBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideRoundTransform;
import com.wasai.apk.p432g.PageRequester;
import com.wasai.apk.p432g.RefreshHandler;
import com.wasai.apk.p432g.RefreshPageListener;
import com.wasai.apk.view.recycle.ListTypeAdapter;
import com.wasai.apk.view.recycle.OnItemClickListener;
import com.wasai.apk.view.recycle.RecycleGridDivider;
import com.wasai.apk.view.recycle.ViewHolder;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeContentFragment extends BaseFragment {
    protected ListTypeAdapter adapter;
    protected ListTypeAdapter.C6134a content;
    protected ListTypeAdapter.C6134a header;
    protected SmartRefreshLayout mRefreshLayout;
    protected PageRequester<GirlListBean> requester;

    protected void beforeGetData() {
    }

    protected ListTypeAdapter.C6134a createHeader() {
        return null;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_home_content;
    }

    public void refresh() {
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.mRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.content_rv);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.addItemDecoration(new RecycleGridDivider((int) getActivity().getResources().getDimension(R.dimen.item_space)));
        this.header = createHeader();
        this.content = new ListTypeAdapter.C6134a(R.layout.item_girl_recycler_grid_layout, true) { // from class: com.wasai.apk.fragment.HomeContentFragment.1
            @Override // com.wasai.apk.view.recycle.ListTypeAdapter.C6134a
            /* renamed from: a */
            public ViewHolder mo3480a(ViewGroup viewGroup, int i) {
                ViewHolder hVar = new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false)) { // from class: com.wasai.apk.fragment.HomeContentFragment.1.1
                    @Override // com.wasai.apk.view.recycle.ViewHolder
                    /* renamed from: a */
                    public void mo3466a(ViewHolder hVar2, Object obj) {
                        if (HomeContentFragment.this.getActivity() != null) {
                            GirlListBean girlListBean = (GirlListBean) obj;
                            ((TextView) hVar2.m3470a(R.id.name_tv)).setText(girlListBean.t_nickName);
                            ((TextView) hVar2.m3470a(R.id.address_tv)).setText(girlListBean.t_city);
                            Glide.m11477a(HomeContentFragment.this.getActivity()).m11132a(girlListBean.t_cover_img).m11406a((int) R.drawable.default_head_img).m11391a(new CenterCrop(), new GlideRoundTransform(8)).m11167a((ImageView) hVar2.m3470a(R.id.head_iv));
                        }
                    }
                };
                hVar.m3468a(new OnItemClickListener() { // from class: com.wasai.apk.fragment.HomeContentFragment.1.2
                    @Override // com.wasai.apk.view.recycle.OnItemClickListener
                    /* renamed from: a */
                    public void mo3475a(View view, Object obj, int i2) {
                        ActorUserInfoActivity.start(HomeContentFragment.this.mContext, ((GirlListBean) obj).t_id);
                    }
                });
                return hVar;
            }
        };
        this.adapter = new ListTypeAdapter(this.header, this.content);
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 2);
        gridLayoutManager.m22807a(new GridLayoutManager.AbstractC0635c() { // from class: com.wasai.apk.fragment.HomeContentFragment.2
            @Override // android.support.p036v7.widget.GridLayoutManager.AbstractC0635c
            /* renamed from: a */
            public int mo4150a(int i) {
                if (i != 0 || HomeContentFragment.this.header == null) {
                    return 1;
                }
                return gridLayoutManager.m22800b();
            }
        });
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(this.adapter);
        this.requester = new PageRequester<GirlListBean>() { // from class: com.wasai.apk.fragment.HomeContentFragment.3
            @Override // com.wasai.apk.p432g.PageRequester
            /* renamed from: a */
            public void mo4020a(List<GirlListBean> list, boolean z) {
                HomeContentFragment.this.content.m3477a(list, z);
            }
        };
        this.requester.m4016b(ChatApi.f21940e);
        if (getArguments() != null) {
            this.requester.m4021a("queryType", getArguments().getString("queryType"));
        }
        this.requester.m4024a(new RefreshPageListener(this.mRefreshLayout));
        this.mRefreshLayout.m6564a((OnRefreshListener) new RefreshHandler(this.requester) { // from class: com.wasai.apk.fragment.HomeContentFragment.4
            @Override // com.wasai.apk.p432g.RefreshHandler, com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                super.mo4010b(iVar);
                HomeContentFragment.this.refresh();
            }
        });
        this.mRefreshLayout.m6565a((OnLoadMoreListener) new RefreshHandler(this.requester));
        beforeGetData();
        getData();
    }

    protected void getData() {
        this.requester.m4030a();
    }
}
