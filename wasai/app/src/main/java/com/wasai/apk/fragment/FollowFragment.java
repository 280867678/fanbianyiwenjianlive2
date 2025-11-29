package com.wasai.apk.fragment;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.p025v4.app.FragmentActivity;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.FocusBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.FocusRequester;
import com.wasai.apk.p432g.PageRequester;
import com.wasai.apk.p432g.RefreshHandler;
import com.wasai.apk.p432g.RefreshPageListener;
import com.wasai.apk.p436j.BeanParamUtil;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.recycle.AbsRecycleAdapter;
import com.wasai.apk.view.recycle.OnItemClickListener;
import com.wasai.apk.view.recycle.ViewHolder;
import java.util.List;

/* loaded from: classes2.dex */
public class FollowFragment extends BaseFragment {
    private AbsRecycleAdapter mAdapter;
    private SmartRefreshLayout mRefreshLayout;
    private PageRequester<FocusBean> requester;
    final int smallOverWidth = DevicesUtil.m3873a(AppManager.m4489h(), 50.0f);

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_follow;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        this.mRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.requester = new PageRequester<FocusBean>() { // from class: com.wasai.apk.fragment.FollowFragment.1
            @Override // com.wasai.apk.p432g.PageRequester
            /* renamed from: a */
            public void mo4020a(List<FocusBean> list, boolean z) {
                if (FollowFragment.this.getActivity() != null && !FollowFragment.this.getActivity().isFinishing()) {
                    FollowFragment.this.mAdapter.m3499a(list, z);
                }
            }
        };
        this.requester.m4016b(ChatApi.f21898cN);
        this.requester.m4024a(new RefreshPageListener(this.mRefreshLayout));
        this.mRefreshLayout.m6564a((OnRefreshListener) new RefreshHandler(this.requester));
        this.mRefreshLayout.m6565a((OnLoadMoreListener) new RefreshHandler(this.requester));
        recyclerView.getItemAnimator().m22758a(0L);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.mAdapter = new AbsRecycleAdapter(new AbsRecycleAdapter.C6129a(R.layout.item_follow, FocusBean.class)) { // from class: com.wasai.apk.fragment.FollowFragment.2
            @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
            /* renamed from: a */
            public void mo3501a(ViewHolder hVar, Object obj) {
                FocusBean focusBean = (FocusBean) obj;
                ((TextView) hVar.m3470a(R.id.nick_tv)).setText(focusBean.t_nickName);
                ImageView imageView = (ImageView) hVar.m3470a(R.id.head_iv);
                if (!TextUtils.isEmpty(focusBean.t_handImg)) {
                    ImageLoadHelper.m4391b(FollowFragment.this.mContext, focusBean.t_handImg, imageView, FollowFragment.this.smallOverWidth, FollowFragment.this.smallOverWidth);
                } else {
                    Glide.m11477a((FragmentActivity) FollowFragment.this.mContext).m11134a(Integer.valueOf((int) R.drawable.default_head)).m11406a((int) R.drawable.default_head).m11385c(imageView.getWidth(), imageView.getHeight()).m11396a((Transformation<Bitmap>) new GlideCircleTransform(FollowFragment.this.mContext)).m11167a(imageView);
                }
                TextView textView = (TextView) hVar.m3470a(R.id.age_tv);
                textView.setText(BeanParamUtil.m3923a(focusBean.t_age));
                boolean z = false;
                textView.setSelected(focusBean.t_sex == 0);
                TextView textView2 = (TextView) hVar.m3470a(R.id.attention_tv);
                if (focusBean.isFollow == 1) {
                    z = true;
                }
                textView2.setSelected(z);
                textView2.setText(BeanParamUtil.m3922a(focusBean.isFollow, focusBean.isCoverFollow));
            }

            @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
            /* renamed from: a */
            public void mo3503a(final ViewHolder hVar) {
                hVar.m3470a(R.id.attention_tv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.FollowFragment.2.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        final FocusBean focusBean = (FocusBean) m3507a().get(hVar.m3471a());
                        new FocusRequester() { // from class: com.wasai.apk.fragment.FollowFragment.2.1.1
                            @Override // com.wasai.apk.p432g.FocusRequester
                            /* renamed from: a */
                            public void mo3953a(BaseResponse baseResponse, boolean z) {
                                ToastUtil.m3820a(baseResponse.m_strMessage);
                                focusBean.isFollow = z ? 1 : 0;
                                notifyItemChanged(hVar.m3471a());
                            }
                        }.m4032a(focusBean.t_id, !(focusBean.isFollow != 0));
                    }
                });
            }
        };
        this.mAdapter.m3504a(new OnItemClickListener() { // from class: com.wasai.apk.fragment.FollowFragment.3
            @Override // com.wasai.apk.view.recycle.OnItemClickListener
            /* renamed from: a */
            public void mo3475a(View view2, Object obj, int i) {
                ActorUserInfoActivity.start(FollowFragment.this.mContext, ((FocusBean) FollowFragment.this.mAdapter.m3507a().get(i)).t_id);
            }
        });
        this.mAdapter.registerAdapterDataObserver(new RecyclerView.AbstractC0649c() { // from class: com.wasai.apk.fragment.FollowFragment.4
            @Override // android.support.p036v7.widget.RecyclerView.AbstractC0649c
            /* renamed from: a */
            public void mo4156a() {
                FollowFragment.this.getView().findViewById(R.id.empty_tv).setVisibility(FollowFragment.this.mAdapter.getItemCount() > 0 ? 8 : 0);
            }
        });
        recyclerView.setAdapter(this.mAdapter);
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.requester.m4021a("type", Integer.valueOf(getActivity().getIntent().getIntExtra("type", 0)));
        this.requester.m4030a();
    }
}
