package com.wasai.apk.fragment;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.p025v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.DiskCacheStrategy;
import com.robinhood.ticker.TickerView;
import com.wasai.agora.rtcwithfu.activities.TiChatActivity;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorVerifyingActivity;
import com.wasai.apk.activity.ApplyUploadVideoActivity;
import com.wasai.apk.activity.ApplyVerifyHandActivity;
import com.wasai.apk.activity.ChargeActivity;
import com.wasai.apk.activity.HelpCenterActivity;
import com.wasai.apk.activity.InviteEarnActivity;
import com.wasai.apk.activity.KeFuWebViewActivity;
import com.wasai.apk.activity.ModifyUserInfoActivity;
import com.wasai.apk.activity.MyActorActivity;
import com.wasai.apk.activity.MyFollowActivity;
import com.wasai.apk.activity.PhoneNaviActivity;
import com.wasai.apk.activity.PhoneVerifyActivity;
import com.wasai.apk.activity.RankActivity;
import com.wasai.apk.activity.SetChargeActivity;
import com.wasai.apk.activity.SettingActivity;
import com.wasai.apk.activity.UserAlbumListActivity;
import com.wasai.apk.activity.UserSelfActiveActivity;
import com.wasai.apk.activity.VerifyIdentityActivity;
import com.wasai.apk.activity.ViolationActivity;
import com.wasai.apk.activity.WXPublicAccountsActivity;
import com.wasai.apk.activity.WhoSawTaActivity;
import com.wasai.apk.activity.WithDrawActivity;
import com.wasai.apk.activity.YoungModeActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ReceiveRedBean;
import com.wasai.apk.bean.RedCountBean;
import com.wasai.apk.bean.UserCenterBean;
import com.wasai.apk.bean.VerifyBean;
import com.wasai.apk.dialog.CompanyInviteDialog;
import com.wasai.apk.dialog.VerifyCompanyDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;

/* loaded from: classes2.dex */
public class MineFragment extends BaseFragment {
    private ImageView chargeVipBtn;
    private boolean isGetState;
    private Unbinder unbinder;
    private UserCenterBean userCenterBean;
    private TextView verify_tv;
    private int actorVerifyState = -1;
    String imgUrl = "https://wasa1-1306294050.file.myqcloud.com/images/ad_e6d9212345678.png";

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_mine2;
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.unbinder = ButterKnife.m21582a(this, onCreateView);
        return onCreateView;
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.unbinder.mo4074a();
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        refreshUser();
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        getInfo();
        getVerifyStatus();
        receiveRedPacket();
    }

    private void refreshSwitch() {
        if (getView() != null) {
            View findViewById = getView().findViewById(R.id.video_chat_iv);
            UserCenterBean userCenterBean = this.userCenterBean;
            if (userCenterBean != null) {
                findViewById.setSelected(userCenterBean.t_is_not_disturb == 1);
            }
            findViewById.setTag(1);
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.MineFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(final View view) {
                    MineFragment.this.mContext.showLoadingDialog();
                    int parseInt = Integer.parseInt(view.getTag().toString());
                    int i = 1;
                    final boolean z = !view.isSelected();
                    HashMap hashMap = new HashMap();
                    hashMap.put("userId", MineFragment.this.mContext.getUserId());
                    hashMap.put("chatType", Integer.valueOf(parseInt));
                    if (!z) {
                        i = 0;
                    }
                    hashMap.put("switchType", Integer.valueOf(i));
                    OkHttpUtils.m387e().m380a(ChatApi.f21928cr).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.fragment.MineFragment.1.1
                        /* renamed from: a */
                        public void onResponse(BaseResponse baseResponse, int i2) {
                            if (MineFragment.this.getActivity() != null && !MineFragment.this.getActivity().isFinishing()) {
                                MineFragment.this.mContext.dismissLoadingDialog();
                                if (baseResponse == null || baseResponse.m_istatus != 1) {
                                    ToastUtil.m3822a(MineFragment.this.mContext, (int) R.string.system_error);
                                    return;
                                }
                                view.setSelected(z);
                                if (!z) {
                                    ToastUtil.m3822a(MineFragment.this.mContext, (int) R.string.swtich_off_alert_video2);
                                }
                            }
                        }

                        @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                        public void onError(Call eVar, Exception exc, int i2) {
                            super.onError(eVar, exc, i2);
                            if (MineFragment.this.getActivity() != null && !MineFragment.this.getActivity().isFinishing()) {
                                MineFragment.this.mContext.dismissLoadingDialog();
                            }
                        }
                    });
                }
            });
        }
    }

    private void getVerifyStatus() {
        if (!AppManager.m4489h().m4491f().isSexMan()) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", this.mContext.getUserId());
            OkHttpUtils.m387e().m380a(ChatApi.f21760I).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<VerifyBean>>() { // from class: com.wasai.apk.fragment.MineFragment.2
                /* renamed from: a */
                public void onResponse(BaseResponse<VerifyBean> baseResponse, int i) {
                    if (MineFragment.this.getActivity() != null && !MineFragment.this.getActivity().isFinishing() && MineFragment.this.getView() != null) {
                        if (baseResponse != null) {
                            int i2 = -1;
                            if (baseResponse.m_object != null) {
                                i2 = baseResponse.m_object.t_certification_type;
                            }
                            if (i2 != MineFragment.this.actorVerifyState) {
                                MineFragment.this.actorVerifyState = i2;
                            }
                        }
                        MineFragment.this.isGetState = true;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshUser() {
        if (getView() != null) {
            refreshSwitch();
            ((TextView) getView().findViewById(R.id.nick_name_tv)).setText(AppManager.m4489h().m4491f().nickName);
            this.chargeVipBtn = (ImageView) getView().findViewById(R.id.charge_vip_btn);
            Glide.m11476a(this).m11132a(this.imgUrl).m11406a((int) R.drawable.default_back).m11402a(DiskCacheStrategy.f13961b).m11387b(true).m11167a(this.chargeVipBtn);
            this.verify_tv = (TextView) getView().findViewById(R.id.verify_tv);
            int i = this.actorVerifyState;
            if (i == -1 || i == 2) {
                this.verify_tv.setText("申请女神");
            } else if (i == 0) {
                this.verify_tv.setText("申请审核中");
            } else if (i == 1) {
                this.verify_tv.setText("收费设置");
            }
            getView().findViewById(R.id.vip_iv).setVisibility(AppManager.m4489h().m4491f().isVipOrSVip() ? 0 : 8);
            Glide.m11477a((FragmentActivity) this.mContext).m11133a(!TextUtils.isEmpty(AppManager.m4489h().m4491f().headUrl) ? AppManager.m4489h().m4491f().headUrl : Integer.valueOf((int) R.drawable.default_head)).m11406a((int) R.drawable.default_head).m11396a((Transformation<Bitmap>) new GlideCircleTransform(this.mContext)).m11167a((ImageView) getView().findViewById(R.id.head_iv));
            if (this.userCenterBean != null) {
                if (AppManager.m4489h().m4491f().t_role != this.userCenterBean.t_role) {
                    AppManager.m4489h().m4491f().t_role = this.userCenterBean.t_role;
                    SharedPreferenceHelper.m4345b(this.mContext, this.userCenterBean.t_role);
                }
                ((TextView) getView().findViewById(R.id.id_tv)).setText(String.format("哇塞 ID: %s", Integer.valueOf(this.userCenterBean.t_idcard)));
                ((TextView) getView().findViewById(R.id.tv_follow)).setText("" + this.userCenterBean.myLikeCount);
                ((TextView) getView().findViewById(R.id.tv_fans)).setText("" + this.userCenterBean.likeMeCount);
                ((TextView) getView().findViewById(R.id.tv_visitor)).setText("" + this.userCenterBean.browerCount);
                ((TextView) getView().findViewById(R.id.tv_footprint)).setText("" + this.userCenterBean.eachLikeCount);
                setTicker((TickerView) getView().findViewById(R.id.gold_tv), this.userCenterBean.amount);
                setTicker((TickerView) getView().findViewById(R.id.gold_get_tv), this.userCenterBean.extractGold);
                IMHelper.m4417a(this.userCenterBean.nickName, this.userCenterBean.handImg);
            }
        }
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.active_tv /* 2131296299 */:
                startActivity(new Intent(getContext(), UserSelfActiveActivity.class));
                return;
            case R.id.album_tv /* 2131296317 */:
                UserAlbumListActivity.start(getContext(), "相册", 0);
                return;
            case R.id.android_help /* 2131296331 */:
                startActivity(new Intent(getContext(), PhoneNaviActivity.class));
                return;
            case R.id.beauty_rl /* 2131296368 */:
                startActivity(new Intent(getContext(), TiChatActivity.class));
                return;
            case R.id.brown_me_btn /* 2131296389 */:
                if (!checkInvalidBean()) {
                    WhoSawTaActivity.start(getActivity());
                    return;
                }
                return;
            case R.id.btn_fans_ll /* 2131296402 */:
                MyFollowActivity.start(getActivity(), "粉丝", 0);
                return;
            case R.id.btn_follow_ll /* 2131296404 */:
                MyFollowActivity.start(getActivity(), "关注", 1);
                return;
            case R.id.btn_footprint_ll /* 2131296405 */:
                MyFollowActivity.start(getActivity(), "密友", 2);
                return;
            case R.id.btn_visitor_ll /* 2131296418 */:
                if (!checkInvalidBean()) {
                    WhoSawTaActivity.start(getActivity());
                    return;
                }
                return;
            case R.id.charge_btn /* 2131296453 */:
                startActivity(new Intent(getContext(), ChargeActivity.class));
                return;
            case R.id.charge_vip_btn /* 2131296456 */:
                startActivity(new Intent(getContext(), InviteEarnActivity.class));
                return;
            case R.id.company_iv /* 2131296514 */:
                if (!checkInvalidBean() && !TextUtils.isEmpty(this.userCenterBean.guildName)) {
                    ToastUtil.m3821a(getContext(), String.format(getString(R.string.belong_company), this.userCenterBean.guildName));
                    return;
                }
                return;
            case R.id.company_rl /* 2131296516 */:
                if (!checkInvalidBean()) {
                    if (this.userCenterBean.isGuild == 0) {
                        new VerifyCompanyDialog(getActivity()).show();
                        return;
                    } else if (this.userCenterBean.isGuild == 1) {
                        ToastUtil.m3822a(this.mContext, (int) R.string.apply_company_ing_des);
                        return;
                    } else if (this.userCenterBean.isGuild == 3) {
                        ToastUtil.m3822a(getContext(), (int) R.string.company_down);
                        return;
                    } else {
                        startActivity(new Intent(getContext(), MyActorActivity.class));
                        return;
                    }
                } else {
                    return;
                }
            case R.id.each_like_btn /* 2131296614 */:
                MyFollowActivity.start(getActivity(), "相互喜欢", 2);
                return;
            case R.id.gold_get_ll /* 2131296711 */:
                startActivity(new Intent(getActivity(), WithDrawActivity.class));
                return;
            case R.id.gold_ll /* 2131296714 */:
                startActivity(new Intent(getContext(), ChargeActivity.class));
                return;
            case R.id.i_like_btn /* 2131296782 */:
                MyFollowActivity.start(getActivity(), "我喜欢谁", 1);
                return;
            case R.id.kefu_rl /* 2131296850 */:
                startActivity(new Intent(getContext(), KeFuWebViewActivity.class));
                return;
            case R.id.like_me_btn /* 2131296869 */:
                MyFollowActivity.start(getActivity(), "谁喜欢我", 0);
                return;
            case R.id.modify_btn /* 2131296946 */:
                startActivity(new Intent(getActivity(), ModifyUserInfoActivity.class));
                return;
            case R.id.rank_tv /* 2131297090 */:
                startActivity(new Intent(getActivity(), RankActivity.class));
                return;
            case R.id.set_rl /* 2131297188 */:
                startActivity(new Intent(getContext(), SettingActivity.class));
                return;
            case R.id.share_rl /* 2131297201 */:
                startActivity(new Intent(getContext(), InviteEarnActivity.class));
                return;
            case R.id.user_help /* 2131297421 */:
                startActivity(new Intent(getContext(), HelpCenterActivity.class));
                return;
            case R.id.verify_btn /* 2131297431 */:
                if (AppManager.m4489h().m4491f().isSexMan()) {
                    ToastUtil.m3822a(getContext(), (int) R.string.male_not);
                    return;
                }
                if (!this.isGetState) {
                    ToastUtil.m3820a("获取数据中");
                    getVerifyStatus();
                }
                int i = this.actorVerifyState;
                if (i == -1 || i == 2) {
                    startActivity(new Intent(getContext(), ApplyVerifyHandActivity.class));
                    return;
                } else if (i == 0) {
                    startActivity(new Intent(getContext(), ActorVerifyingActivity.class));
                    return;
                } else if (i == 1) {
                    startActivity(new Intent(getContext(), SetChargeActivity.class));
                    return;
                } else {
                    return;
                }
            case R.id.verify_id_tv /* 2131297433 */:
                if (!checkInvalidBean()) {
                    startActivity(new Intent(getContext(), VerifyIdentityActivity.class));
                    return;
                }
                return;
            case R.id.verify_phone_tv /* 2131297436 */:
                if (!checkInvalidBean()) {
                    startActivity(new Intent(getActivity(), PhoneVerifyActivity.class));
                    return;
                }
                return;
            case R.id.verify_video_tv /* 2131297440 */:
                if (!checkInvalidBean()) {
                    startActivity(new Intent(getActivity(), ApplyUploadVideoActivity.class));
                    return;
                }
                return;
            case R.id.video_tv /* 2131297470 */:
                UserAlbumListActivity.start(getContext(), "视频", 1);
                return;
            case R.id.violation_cion_ll /* 2131297479 */:
                startActivity(new Intent(getActivity(), ViolationActivity.class));
                return;
            case R.id.with_draw_btn /* 2131297511 */:
                startActivity(new Intent(getContext(), WithDrawActivity.class));
                return;
            case R.id.wx_ll /* 2131297520 */:
                startActivity(new Intent(getContext(), WXPublicAccountsActivity.class));
                return;
            case R.id.young_mode_rl /* 2131297523 */:
                startActivity(new Intent(this.mContext, YoungModeActivity.class));
                return;
            default:
                return;
        }
    }

    private void setVerifyState() {
        if (!AppManager.m4489h().m4491f().isSexMan()) {
            int[] iArr = {-391131, -7960954, -391131};
            boolean z = false;
            boolean z2 = this.userCenterBean.phoneIdentity == 1;
            TextView textView = (TextView) getView().findViewById(R.id.verify_phone_tv);
            textView.setText(z2 ? "手机已认证" : "手机未认证");
            textView.setTextColor(iArr[this.userCenterBean.phoneIdentity]);
            textView.setClickable(this.userCenterBean.phoneIdentity == 0);
            TextView textView2 = (TextView) getView().findViewById(R.id.verify_id_tv);
            textView2.setText(new String[]{"身份未认证", "身份已认证", "身份认证中"}[this.userCenterBean.idcardIdentity]);
            textView2.setTextColor(iArr[this.userCenterBean.idcardIdentity]);
            textView2.setClickable(this.userCenterBean.idcardIdentity == 0);
            TextView textView3 = (TextView) getView().findViewById(R.id.verify_video_tv);
            textView3.setText(new String[]{"视频未认证", "视频已认证", "视频认证中"}[this.userCenterBean.videoIdentity]);
            textView3.setTextColor(iArr[this.userCenterBean.videoIdentity]);
            if (this.userCenterBean.videoIdentity == 0) {
                z = true;
            }
            textView3.setClickable(z);
        }
    }

    private void setRedPoint(TextView textView, int i) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(textView.getCompoundDrawables()[0], (Drawable) null, i > 0 ? getResources().getDrawable(R.drawable.point_mine) : null, (Drawable) null);
    }

    private void receiveRedPacket() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21811ag).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<RedCountBean>>() { // from class: com.wasai.apk.fragment.MineFragment.3
            /* renamed from: a */
            public void onResponse(BaseResponse<RedCountBean> baseResponse, int i) {
                if (MineFragment.this.getActivity() != null && !MineFragment.this.getActivity().isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && baseResponse.m_object != null && baseResponse.m_object.total > 0) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("userId", MineFragment.this.mContext.getUserId());
                    OkHttpUtils.m387e().m380a(ChatApi.f21812ah).m377a("param", ParamUtil.m3839a(hashMap2)).m378a().m350b(new AjaxCallback<BaseResponse<ReceiveRedBean>>() { // from class: com.wasai.apk.fragment.MineFragment.3.1
                        /* renamed from: a */
                        public void onResponse(BaseResponse<ReceiveRedBean> baseResponse2, int i2) {
                            if (MineFragment.this.getActivity() != null && !MineFragment.this.getActivity().isFinishing() && baseResponse2 != null && baseResponse2.m_istatus == 1) {
                                MineFragment.this.getInfo();
                            }
                        }
                    });
                }
            }
        });
    }

    private void setTicker(TickerView tickerView, int i) {
        int i2 = 0;
        try {
            if (!TextUtils.isEmpty(tickerView.getText())) {
                i2 = Integer.parseInt(tickerView.getText());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (i != i2) {
            if (i > i2) {
                tickerView.setPreferredScrollingDirection(TickerView.EnumC3763a.UP);
            } else {
                tickerView.setPreferredScrollingDirection(TickerView.EnumC3763a.DOWN);
            }
            tickerView.setText("" + i);
        }
    }

    private boolean checkInvalidBean() {
        boolean z = this.userCenterBean == null;
        if (z) {
            ToastUtil.m3820a("获取数据中");
            getInfo();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getInfo() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21943h).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UserCenterBean>>() { // from class: com.wasai.apk.fragment.MineFragment.4
            /* renamed from: a */
            public void onResponse(BaseResponse<UserCenterBean> baseResponse, int i) {
                if (MineFragment.this.getActivity() != null && !MineFragment.this.getActivity().isFinishing() && MineFragment.this.getView() != null && baseResponse != null && baseResponse.m_istatus == 1) {
                    UserCenterBean userCenterBean = baseResponse.m_object;
                    MineFragment.this.userCenterBean = userCenterBean;
                    if (userCenterBean != null) {
                        SharedPreferenceHelper.m4353a(MineFragment.this.mContext, userCenterBean.t_is_vip, userCenterBean.t_is_svip);
                        String str = SharedPreferenceHelper.m4355a(MineFragment.this.mContext).headUrl;
                        if (TextUtils.isEmpty(str) || !str.equals(userCenterBean.handImg)) {
                            SharedPreferenceHelper.m4339c(MineFragment.this.mContext, userCenterBean.handImg);
                            if (!TextUtils.isEmpty(userCenterBean.handImg)) {
                                AppManager.m4489h().m4491f().headUrl = userCenterBean.handImg;
                            }
                        }
                        String str2 = userCenterBean.nickName;
                        String str3 = SharedPreferenceHelper.m4355a(MineFragment.this.mContext).nickName;
                        if (TextUtils.isEmpty(str3) || !str3.equals(str2)) {
                            SharedPreferenceHelper.m4335d(MineFragment.this.mContext, str2);
                            AppManager.m4489h().m4491f().nickName = str2;
                        }
                        if (userCenterBean.isApplyGuild == 0) {
                            CompanyInviteDialog.m4258a(MineFragment.this.getActivity());
                        }
                        MineFragment.this.refreshUser();
                    }
                }
            }
        });
    }
}
