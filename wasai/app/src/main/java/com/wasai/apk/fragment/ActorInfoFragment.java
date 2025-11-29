package com.wasai.apk.fragment;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMValueCallBack;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.activity.CloseRankActivity;
import com.wasai.apk.activity.GiftPackActivity;
import com.wasai.apk.activity.ReportActivity;
import com.wasai.apk.activity.ShareActivity;
import com.wasai.apk.activity.SlidePhotoActivity;
import com.wasai.apk.banner.MZBannerView;
import com.wasai.apk.banner.MZHolderCreator;
import com.wasai.apk.banner.MZViewHolder;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActorInfoBean;
import com.wasai.apk.bean.ChargeBean;
import com.wasai.apk.bean.CommentBean;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.bean.InfoRoomBean;
import com.wasai.apk.bean.IntimateBean;
import com.wasai.apk.bean.IntimateDetailBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.dialog.BottomListDialog;
import com.wasai.apk.dialog.ChatPriceDialog;
import com.wasai.apk.dialog.GiftDialog;
import com.wasai.apk.dialog.LookNumberDialog;
import com.wasai.apk.dialog.ProtectDialog;
import com.wasai.apk.p426a.CloseGiftRecyclerAdapter;
import com.wasai.apk.p426a.InfoCommentRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p429d.ShareUrlHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p432g.BlackRequester;
import com.wasai.apk.p432g.FocusRequester;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagAdapter;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class ActorInfoFragment extends BaseFragment {
    private ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> bean;
    private int otherId;
    Unbinder unbinder;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_actor_info;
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
        this.otherId = getActivity().getIntent().getIntExtra("actor_id", 0);
        getData();
        getIntimateGift();
        getComments();
        isSelf();
        ShareUrlHelper.m4358a(false);
    }

    private void isSelf() {
        if (this.otherId == AppManager.m4489h().m4491f().t_id) {
            findViewById(R.id.bottom_ll).setVisibility(8);
            findViewById(R.id.follow_tv).setVisibility(4);
            findViewById(R.id.dian_black_iv).setVisibility(8);
            findViewById(R.id.contact_ll).setEnabled(false);
            View findViewById = findViewById(R.id.ns_view);
            ((ViewGroup.MarginLayoutParams) findViewById.getLayoutParams()).bottomMargin = 0;
            findViewById.requestLayout();
        }
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.back_iv) {
            getActivity().finish();
        } else if (getBean() != null) {
            boolean z = true;
            switch (view.getId()) {
                case R.id.actor_greet /* 2131296301 */:
                    if (!AppManager.m4489h().m4491f().isSameSexToast(this.mContext, this.bean.t_sex)) {
                        if (this.bean.isGreet == 1) {
                            ToastUtil.m3820a("一天只能打一次招呼");
                            return;
                        } else {
                            greet();
                            return;
                        }
                    } else {
                        return;
                    }
                case R.id.actor_protect /* 2131296302 */:
                    if (!AppManager.m4489h().m4491f().isSameSexToast(this.mContext, this.bean.t_sex)) {
                        new ProtectDialog(this.mContext, this.otherId).show();
                        return;
                    }
                    return;
                case R.id.chat_audio /* 2131296458 */:
                case R.id.chat_video /* 2131296477 */:
                    if (!AppManager.m4489h().m4491f().isSameSexToast(this.mContext, this.bean.t_sex)) {
                        if (view.getId() != R.id.chat_video) {
                            z = false;
                        }
                        new ChatPriceDialog(this.mContext, this.otherId, z ? this.bean.anchorSetup.get(0).t_video_gold : this.bean.anchorSetup.get(0).t_voice_gold, z).show();
                        return;
                    }
                    return;
                case R.id.chat_gift /* 2131296459 */:
                    if (!AppManager.m4489h().m4491f().isSameSexToast(this.mContext, this.bean.t_sex)) {
                        new GiftDialog(this.mContext, this.otherId).show();
                        return;
                    }
                    return;
                case R.id.chat_im /* 2131296462 */:
                    if (!AppManager.m4489h().m4491f().isSameSexToast(this.mContext, this.bean.t_sex)) {
                        IMHelper.m4422a(getActivity(), this.bean.t_nickName, this.otherId);
                        return;
                    }
                    return;
                case R.id.dian_black_iv /* 2131296600 */:
                    new BottomListDialog.C5638b(getActivity()).m4275a(new String[]{"分享", "举报", "加入黑名单"}, new DialogInterface.OnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            switch (i) {
                                case 0:
                                    if (ActorInfoFragment.this.getBean() != null) {
                                        String a = ShareUrlHelper.m4358a(true);
                                        if (!TextUtils.isEmpty(a)) {
                                            ShareActivity.m4640a(ActorInfoFragment.this.mContext, new ShareActivity.ShareParams().typeTextImage().setImageUrl(ActorInfoFragment.this.bean.t_handImg).setTitle(String.format(ActorInfoFragment.this.getString(R.string.share_title), ActorInfoFragment.this.bean.t_nickName)).setSummary(ActorInfoFragment.this.getString(R.string.please_check)).setContentUrl(a));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                case 1:
                                    Intent intent = new Intent(ActorInfoFragment.this.getActivity(), ReportActivity.class);
                                    intent.putExtra("actor_id", ActorInfoFragment.this.otherId);
                                    ActorInfoFragment.this.startActivity(intent);
                                    return;
                                case 2:
                                    new AlertDialog.Builder(ActorInfoFragment.this.getActivity()).setMessage(String.format(ActorInfoFragment.this.getString(R.string.black_alert), ActorInfoFragment.this.bean.t_nickName)).setPositiveButton(R.string.confirm, new DialogInterface.OnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment.1.2
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public void onClick(final DialogInterface dialogInterface2, int i2) {
                                            new BlackRequester() { // from class: com.wasai.apk.fragment.ActorInfoFragment.1.2.1
                                                @Override // com.wasai.apk.p432g.BlackRequester
                                                /* renamed from: a */
                                                public void mo4039a(BaseResponse baseResponse, boolean z2) {
                                                    ToastUtil.m3823a((int) R.string.black_add_ok);
                                                    dialogInterface2.dismiss();
                                                }
                                            }.m4040a(ActorInfoFragment.this.otherId, true);
                                        }
                                    }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment.1.1
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public void onClick(DialogInterface dialogInterface2, int i2) {
                                            dialogInterface2.dismiss();
                                        }
                                    }).create().show();
                                    return;
                                default:
                                    return;
                            }
                        }
                    }).m4276a();
                    return;
                case R.id.follow_tv /* 2131296680 */:
                    follow(view.isSelected());
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadData(ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> actorInfoBean) {
        if (actorInfoBean != null) {
            this.bean = actorInfoBean;
            ((TextView) findViewById(R.id.title_nick_tv)).setText(actorInfoBean.t_nickName);
            if (actorInfoBean.lunbotu == null || actorInfoBean.lunbotu.size() == 0) {
                actorInfoBean.lunbotu = new ArrayList();
                CoverUrlBean coverUrlBean = new CoverUrlBean();
                coverUrlBean.t_img_url = actorInfoBean.t_handImg;
                actorInfoBean.lunbotu.add(coverUrlBean);
            }
            setBanner(actorInfoBean.lunbotu);
            TextView textView = (TextView) findViewById(R.id.nick_tv);
            textView.setText(actorInfoBean.t_nickName);
            boolean z = false;
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            if (actorInfoBean.t_is_svip == 0) {
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.svip_icon, 0);
            } else if (actorInfoBean.t_is_vip == 0) {
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.vip_icon, 0);
            }
            findViewById(R.id.verify_identity_tv).setSelected(actorInfoBean.idcardIdentity == 1);
            findViewById(R.id.verify_phone_tv).setSelected(actorInfoBean.phoneIdentity == 1);
            findViewById(R.id.verify_video_tv).setSelected(actorInfoBean.videoIdentity == 1);
            setOnLineState(actorInfoBean.t_onLine);
            refreshFollow(actorInfoBean.isFollow == 1);
            ((TextView) findViewById(R.id.sign_tv)).setText(!TextUtils.isEmpty(actorInfoBean.t_autograph) ? actorInfoBean.t_autograph : getString(R.string.lazy));
            ((TextView) findViewById(R.id.city_tv)).setText(!TextUtils.isEmpty(actorInfoBean.t_city) ? actorInfoBean.t_city : "暂无");
            ((TextView) findViewById(R.id.id_tv)).setText(String.format("ID: %s", Integer.valueOf(actorInfoBean.t_idcard)));
            setContact(actorInfoBean);
            setMaterial(actorInfoBean);
            View findViewById = findViewById(R.id.actor_greet);
            if (actorInfoBean.isGreet != 1) {
                z = true;
            }
            findViewById.setSelected(z);
        }
    }

    private void getData() {
        if (getActivity() instanceof ActorUserInfoActivity) {
            this.bean = ((ActorUserInfoActivity) getActivity()).getBean();
        }
        ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> actorInfoBean = this.bean;
        if (actorInfoBean == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
            hashMap.put("coverUserId", Integer.valueOf(this.otherId));
            OkHttpUtils.m387e().m380a(ChatApi.f21951p).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>>>() { // from class: com.wasai.apk.fragment.ActorInfoFragment.3
                /* renamed from: a */
                public void onResponse(BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>> baseResponse, int i) {
                    if (ActorInfoFragment.this.getActivity() != null && !ActorInfoFragment.this.getActivity().isFinishing() && baseResponse != null && baseResponse.m_istatus == 1) {
                        ActorInfoFragment.this.loadData(baseResponse.m_object);
                    }
                }
            });
            return;
        }
        loadData(actorInfoBean);
    }

    private void getIntimateGift() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(this.otherId));
        OkHttpUtils.m387e().m380a(ChatApi.f21862be).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<IntimateBean<IntimateDetailBean>>>() { // from class: com.wasai.apk.fragment.ActorInfoFragment.4
            /* renamed from: a */
            public void onResponse(BaseResponse<IntimateBean<IntimateDetailBean>> baseResponse, int i) {
                IntimateBean<IntimateDetailBean> intimateBean;
                if (!(ActorInfoFragment.this.getActivity() == null || ActorInfoFragment.this.getActivity().isFinishing() || baseResponse == null || baseResponse.m_istatus != 1 || (intimateBean = baseResponse.m_object) == null)) {
                    List<IntimateDetailBean> list = intimateBean.intimates;
                    List<IntimateDetailBean> list2 = intimateBean.gifts;
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < list2.size(); i2++) {
                            if (list2.get(i2).t_gift_still_url == null) {
                                arrayList.add(list2.get(i2));
                            }
                        }
                        list2.removeAll(arrayList);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    RecyclerView recyclerView = (RecyclerView) ActorInfoFragment.this.findViewById(R.id.close_rv);
                    recyclerView.setNestedScrollingEnabled(false);
                    if (list != null && list.size() > 0) {
                        ((View) recyclerView.getParent()).setVisibility(0);
                        ((View) recyclerView.getParent()).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment.4.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                Intent intent = new Intent(ActorInfoFragment.this.mContext, CloseRankActivity.class);
                                intent.putExtra("actor_id", ActorInfoFragment.this.otherId);
                                ActorInfoFragment.this.startActivity(intent);
                            }
                        });
                        ActorInfoFragment.this.setRecyclerView(recyclerView, list, 0);
                    }
                    RecyclerView recyclerView2 = (RecyclerView) ActorInfoFragment.this.findViewById(R.id.gift_rv);
                    recyclerView2.setNestedScrollingEnabled(false);
                    if (list2 != null && list2.size() > 0) {
                        ((View) recyclerView2.getParent()).setVisibility(0);
                        ((View) recyclerView2.getParent()).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment.4.2
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                Intent intent = new Intent(ActorInfoFragment.this.mContext, GiftPackActivity.class);
                                intent.putExtra("actor_id", ActorInfoFragment.this.otherId);
                                ActorInfoFragment.this.startActivity(intent);
                            }
                        });
                        ActorInfoFragment.this.setRecyclerView(recyclerView2, list2, 1);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecyclerView(RecyclerView recyclerView, List<IntimateDetailBean> list, int i) {
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 6));
        CloseGiftRecyclerAdapter kVar = new CloseGiftRecyclerAdapter(this.mContext, i);
        recyclerView.setAdapter(kVar);
        kVar.m4863a(list);
    }

    private void getComments() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(this.otherId));
        OkHttpUtils.m387e().m380a(ChatApi.f21954s).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<CommentBean>>() { // from class: com.wasai.apk.fragment.ActorInfoFragment.5
            /* renamed from: a */
            public void onResponse(BaseListResponse<CommentBean> baseListResponse, int i) {
                List<CommentBean> list;
                if (ActorInfoFragment.this.getActivity() != null && !ActorInfoFragment.this.getActivity().isFinishing() && baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    if (list.size() >= 10) {
                        list = list.subList(0, 10);
                    }
                    RecyclerView recyclerView = (RecyclerView) ActorInfoFragment.this.findViewById(R.id.comment_rv);
                    recyclerView.setNestedScrollingEnabled(false);
                    recyclerView.setVisibility(0);
                    recyclerView.setLayoutManager(new LinearLayoutManager(ActorInfoFragment.this.mContext));
                    InfoCommentRecyclerAdapter zVar = new InfoCommentRecyclerAdapter(ActorInfoFragment.this.mContext);
                    recyclerView.setAdapter(zVar);
                    zVar.m4797a(list);
                }
            }
        });
    }

    private void setOnLineState(int i) {
        if (i >= 0 && i <= 2) {
            int[] iArr = {R.drawable.state_point_online, R.drawable.state_point_busy, R.drawable.state_point_offline};
            int[] iArr2 = {R.drawable.state_online, R.drawable.state_busy, R.drawable.state_offline};
            int[] iArr3 = {Color.parseColor("#ffffff"), Color.parseColor("#fe2947"), Color.parseColor("#868686")};
            TextView textView = (TextView) findViewById(R.id.status_tv);
            textView.setVisibility(0);
            textView.setText(new String[]{"在线", "忙碌", "离线"}[i]);
            textView.setTextColor(iArr3[i]);
            textView.setBackgroundResource(iArr2[i]);
            textView.setCompoundDrawablesWithIntrinsicBounds(iArr[i], 0, 0, 0);
        }
    }

    private void setContact(final ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> actorInfoBean) {
        View findViewById = findViewById(R.id.contact_wx);
        View findViewById2 = findViewById(R.id.contact_qq);
        View findViewById3 = findViewById(R.id.contact_phone);
        findViewById.setTag(0);
        findViewById3.setTag(1);
        findViewById2.setTag(2);
        findViewById.setOnClickListener(null);
        findViewById3.setOnClickListener(null);
        findViewById2.setOnClickListener(null);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.wasai.apk.fragment.ActorInfoFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                new LookNumberDialog(ActorInfoFragment.this.mContext, actorInfoBean, ((Integer) view.getTag()).intValue(), ActorInfoFragment.this.otherId).show();
            }
        };
        if (actorInfoBean.anchorSetup != null && actorInfoBean.anchorSetup.size() > 0) {
            ChargeBean chargeBean = actorInfoBean.anchorSetup.get(0);
            if (chargeBean.t_weixin_gold != 0 && !TextUtils.isEmpty(actorInfoBean.t_weixin)) {
                findViewById.setAlpha(1.0f);
                findViewById.setOnClickListener(onClickListener);
            }
            if (chargeBean.t_qq_gold != 0 && !TextUtils.isEmpty(actorInfoBean.t_qq)) {
                findViewById2.setAlpha(1.0f);
                findViewById2.setOnClickListener(onClickListener);
            }
            if (chargeBean.t_phone_gold != 0 && !TextUtils.isEmpty(actorInfoBean.t_phone)) {
                findViewById3.setAlpha(1.0f);
                findViewById3.setOnClickListener(onClickListener);
            }
        }
    }

    private void setMaterial(ActorInfoBean actorInfoBean) {
        ArrayList arrayList = new ArrayList();
        if (actorInfoBean.t_age != 0) {
            arrayList.add("年龄: " + actorInfoBean.t_age);
        }
        if (actorInfoBean.t_height != 0) {
            arrayList.add("身高: " + actorInfoBean.t_height + "cm");
        }
        if (actorInfoBean.t_weight != 0) {
            arrayList.add("体重: " + actorInfoBean.t_weight + "kg");
        }
        if (!TextUtils.isEmpty(actorInfoBean.t_vocation)) {
            arrayList.add("职业: " + actorInfoBean.t_vocation);
        }
        if (!TextUtils.isEmpty(actorInfoBean.t_marriage)) {
            arrayList.add("婚姻: " + actorInfoBean.t_marriage);
        }
        if (arrayList.size() > 0) {
            TagFlowLayout tagFlowLayout = (TagFlowLayout) findViewById(R.id.flow_view);
            tagFlowLayout.setVisibility(0);
            tagFlowLayout.setAdapter(new TagAdapter<String>(arrayList) { // from class: com.wasai.apk.fragment.ActorInfoFragment.7
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public View mo328a(FlowLayout aVar, int i, String str) {
                    TextView textView = (TextView) LayoutInflater.from(aVar.getContext()).inflate(R.layout.item_actor_flow_label, (ViewGroup) aVar, false);
                    textView.setText(str);
                    return textView;
                }
            });
        }
    }

    private void setBanner(final List<CoverUrlBean> list) {
        if (list != null && list.size() != 0) {
            MZBannerView mZBannerView = (MZBannerView) findViewById(R.id.my_banner);
            if (mZBannerView.getTag() == null) {
                mZBannerView.m4540a(R.drawable.banner_indicator_point_unselected, R.drawable.banner_indicator_point_selected);
                mZBannerView.setBannerPageClickListener(new MZBannerView.AbstractC5571a() { // from class: com.wasai.apk.fragment.ActorInfoFragment.8
                    @Override // com.wasai.apk.banner.MZBannerView.AbstractC5571a
                    /* renamed from: a */
                    public void mo4086a(View view, int i) {
                        ArrayList arrayList = new ArrayList();
                        for (CoverUrlBean coverUrlBean : list) {
                            arrayList.add(coverUrlBean.t_img_url);
                        }
                        SlidePhotoActivity.start(ActorInfoFragment.this.getActivity(), arrayList, i);
                    }
                });
                mZBannerView.setIndicatorVisible(true);
                mZBannerView.setIndicatorAlign(MZBannerView.EnumC5572b.CENTER);
                mZBannerView.setTag("");
                mZBannerView.m4534a(list, new MZHolderCreator<C5708a>() { // from class: com.wasai.apk.fragment.ActorInfoFragment.9
                    /* renamed from: b */
                    public C5708a mo4085a() {
                        return new C5708a();
                    }
                });
                mZBannerView.setCanLoop(true);
                mZBannerView.m4542a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ActorInfoBean getBean() {
        if (this.bean == null) {
            getData();
            ToastUtil.m3821a(this.mContext, "获取数据中");
        }
        return this.bean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshFollow(boolean z) {
        TextView textView = (TextView) findViewById(R.id.follow_tv);
        textView.setSelected(z);
        textView.setCompoundDrawablesWithIntrinsicBounds(0, z ? R.drawable.icon_like2 : R.drawable.icon_like, 0, 0);
    }

    private void follow(boolean z) {
        final boolean z2 = !z;
        new FocusRequester() { // from class: com.wasai.apk.fragment.ActorInfoFragment.10
            @Override // com.wasai.apk.p432g.FocusRequester
            /* renamed from: a */
            public void mo3953a(BaseResponse baseResponse, boolean z3) {
                if (ActorInfoFragment.this.getActivity() != null && !ActorInfoFragment.this.getActivity().isFinishing()) {
                    ActorInfoFragment.this.refreshFollow(z2);
                }
            }
        }.m4032a(this.otherId, z2);
    }

    private void greet() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("anchorUserId", Integer.valueOf(this.otherId));
        OkHttpUtils.m387e().m380a(ChatApi.f21897cM).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.fragment.ActorInfoFragment.2
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i) {
                if (ActorInfoFragment.this.getActivity() != null && !ActorInfoFragment.this.getActivity().isFinishing() && baseResponse != null) {
                    boolean z = true;
                    if (baseResponse.m_istatus == 1) {
                        IMHelper.m4424a(ActorInfoFragment.this.otherId, "你好，看了你的资料，我很喜欢，方便聊一聊吗？", (TIMValueCallBack<TIMMessage>) null);
                        ActorInfoFragment.this.bean.isGreet = 1;
                        View findViewById = ActorInfoFragment.this.findViewById(R.id.actor_greet);
                        if (ActorInfoFragment.this.bean.isGreet == 1) {
                            z = false;
                        }
                        findViewById.setSelected(z);
                    }
                    ToastUtil.m3820a(baseResponse.m_strMessage);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                if (ActorInfoFragment.this.getActivity() != null && !ActorInfoFragment.this.getActivity().isFinishing()) {
                    ToastUtil.m3820a("打招呼失败");
                }
            }
        });
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        MZBannerView mZBannerView = (MZBannerView) findViewById(R.id.my_banner);
        if (!(mZBannerView == null || mZBannerView.getTag() == null)) {
            mZBannerView.m4533b();
        }
        super.onDestroyView();
        this.unbinder.mo4074a();
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.unbinder = ButterKnife.m21582a(this, onCreateView);
        return onCreateView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.fragment.ActorInfoFragment$a */
    /* loaded from: classes2.dex */
    public static class C5708a implements MZViewHolder<CoverUrlBean> {

        /* renamed from: a */
        private ImageView f22353a;

        C5708a() {
        }

        @Override // com.wasai.apk.banner.MZViewHolder
        /* renamed from: a */
        public View mo4082a(Context context) {
            View inflate = LayoutInflater.from(context).inflate(R.layout.item_info_image_vp_layout, (ViewGroup) null);
            this.f22353a = (ImageView) inflate.findViewById(R.id.content_iv);
            return inflate;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo4080a(Context context, int i, CoverUrlBean coverUrlBean) {
            if (coverUrlBean != null && !TextUtils.isEmpty(coverUrlBean.t_img_url)) {
                ImageLoadHelper.m4395a(context, coverUrlBean.t_img_url, this.f22353a, DevicesUtil.m3874a(AppManager.m4489h()), DevicesUtil.m3873a(AppManager.m4489h(), 360.0f));
            }
        }
    }
}
