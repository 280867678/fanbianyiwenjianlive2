package com.wasai.apk.fragment;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.p025v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.GirlListBean;
import com.wasai.apk.dialog.VipDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p432g.AudioVideoRequester;
import com.wasai.apk.p432g.PageRequester;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class RandomChatFragment extends BaseFragment {
    @BindView
    ImageView headIv;
    private boolean isGetting;
    PageRequester<GirlListBean> requester;
    Unbinder unbinder;
    @BindView
    LinearLayout videoLl;
    private List<C5887a> viewHolders = new ArrayList(3);

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_random_chat;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.requester = new PageRequester<GirlListBean>() { // from class: com.wasai.apk.fragment.RandomChatFragment.1
            @Override // com.wasai.apk.p432g.PageRequester
            /* renamed from: a */
            public void mo4020a(List<GirlListBean> list, boolean z) {
                RandomChatFragment.this.refreshVideo(list);
            }
        };
        this.requester.m4016b(ChatApi.f21940e);
        this.requester.m4021a("queryType", (Object) 4);
        this.requester.m4018b(3);
        this.requester.m4030a();
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        Glide.m11477a((FragmentActivity) this.mContext).m11132a(AppManager.m4489h().m4491f().headUrl).m11406a((int) R.drawable.default_head).m11396a((Transformation<Bitmap>) new GlideCircleTransform(this.mContext)).m11167a(this.headIv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVideo(List<GirlListBean> list) {
        if (this.viewHolders.size() == 0) {
            for (int i = 0; i < 3; i++) {
                View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.item_random_chat, (ViewGroup) this.videoLl, false);
                this.viewHolders.add(new C5887a(inflate));
                this.videoLl.addView(inflate);
            }
        }
        for (int i2 = 0; i2 < this.viewHolders.size(); i2++) {
            C5887a aVar = this.viewHolders.get(i2);
            GirlListBean girlListBean = null;
            if (list != null && i2 < list.size()) {
                girlListBean = list.get(i2);
            }
            aVar.m4106a(girlListBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changActor(final C5887a aVar) {
        if (aVar != null && aVar.f22726c != null) {
            if (this.isGetting || this.requester.m4013d()) {
                ToastUtil.m3820a("您的手速太快啦");
                return;
            }
            this.isGetting = true;
            HashMap hashMap = new HashMap();
            hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
            hashMap.put("anotherId", Integer.valueOf(aVar.f22726c.t_id));
            OkHttpUtils.m387e().m380a(ChatApi.f21932cv).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<GirlListBean>>() { // from class: com.wasai.apk.fragment.RandomChatFragment.2
                /* renamed from: a */
                public void onResponse(BaseResponse<GirlListBean> baseResponse, int i) {
                    if (RandomChatFragment.this.getActivity() != null && !RandomChatFragment.this.getActivity().isFinishing()) {
                        RandomChatFragment.this.isGetting = false;
                        if (baseResponse.m_object == null) {
                            ToastUtil.m3820a("没有更多女神了");
                        } else {
                            aVar.m4106a(baseResponse.m_object);
                        }
                    }
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i) {
                    super.onError(eVar, exc, i);
                    RandomChatFragment.this.isGetting = false;
                }
            });
        }
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void showChanged(boolean z) {
        if (z) {
            resumeAll();
        } else {
            pauseAll();
        }
    }

    private void pauseAll() {
        for (C5887a aVar : this.viewHolders) {
            aVar.m4103b();
        }
    }

    private void resumeAll() {
        for (C5887a aVar : this.viewHolders) {
            aVar.m4107a();
        }
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.unbinder = ButterKnife.m21582a(this, onCreateView);
        return onCreateView;
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        super.onDestroy();
        for (C5887a aVar : this.viewHolders) {
            aVar.m4103b();
        }
        super.onDestroyView();
        this.unbinder.mo4074a();
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @OnClick
    public void onClick(View view) {
        if (this.isGetting || this.requester.m4013d()) {
            ToastUtil.m3820a("您的手速太快啦");
        } else {
            this.requester.m4030a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.wasai.apk.fragment.RandomChatFragment$a */
    /* loaded from: classes2.dex */
    public class C5887a {

        /* renamed from: a */
        ImageView f22724a;

        /* renamed from: b */
        View f22725b;

        /* renamed from: c */
        GirlListBean f22726c;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m4107a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m4103b() {
        }

        C5887a(View view) {
            this.f22724a = (ImageView) view.findViewById(R.id.img_iv);
            this.f22725b = view;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.RandomChatFragment.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (C5887a.this.f22726c != null) {
                        if (AppManager.m4489h().m4491f().t_is_vip != 0) {
                            new VipDialog(RandomChatFragment.this.getActivity(), "选聊功能只有VIP用户才能使用").show();
                        } else {
                            new AudioVideoRequester(RandomChatFragment.this.getActivity(), true, C5887a.this.f22726c.t_id, C5887a.this.f22726c.t_nickName, C5887a.this.f22726c.t_handImg).m4060a();
                        }
                    }
                }
            });
            view.findViewById(R.id.del_iv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.RandomChatFragment.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    RandomChatFragment.this.changActor(C5887a.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m4106a(GirlListBean girlListBean) {
            this.f22726c = girlListBean;
            this.f22725b.setVisibility(girlListBean == null ? 4 : 0);
            this.f22724a.setVisibility(0);
            this.f22724a.setImageResource(0);
        }
    }
}
