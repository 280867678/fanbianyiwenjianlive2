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
import com.robinhood.ticker.TickerView;
import com.wasai.agora.rtcwithfu.activities.TiChatActivity;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorVerifyingActivity;
import com.wasai.apk.activity.ApplyUploadVideoActivity;
import com.wasai.apk.activity.ApplyVerifyHandActivity;
import com.wasai.apk.activity.ChargeActivity;
import com.wasai.apk.activity.HelpCenterActivity;
import com.wasai.apk.activity.InviteEarnActivity;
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
import com.wasai.apk.activity.VipCenterActivity;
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
public class MineFragment2 extends BaseFragment {
    private int actorVerifyState = -1;
    private boolean isGetState;
    private Unbinder unbinder;
    private UserCenterBean userCenterBean;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_mine;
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
        if (AppManager.m4489h().m4491f().isSexMan()) {
            getView().findViewById(R.id.verify_btn).setVisibility(8);
        }
        getView().findViewById(R.id.beauty_rl).setVisibility(8);
        refreshUser();
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (AppManager.m4489h().m4491f().t_role == 1) {
            findViewById(R.id.active_tv).setVisibility(0);
        } else {
            findViewById(R.id.active_tv).setVisibility(8);
        }
        getInfo();
        getVerifyStatus();
        receiveRedPacket();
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
            case R.id.charge_btn /* 2131296453 */:
                startActivity(new Intent(getContext(), ChargeActivity.class));
                return;
            case R.id.charge_vip_btn /* 2131296456 */:
                startActivity(new Intent(getContext(), VipCenterActivity.class));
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
            case R.id.with_draw_btn /* 2131297511 */:
                startActivity(new Intent(getContext(), WithDrawActivity.class));
                return;
            case R.id.young_mode_rl /* 2131297523 */:
                startActivity(new Intent(this.mContext, YoungModeActivity.class));
                return;
            default:
                return;
        }
    }

    private void refreshSwitch() {
        if (getView() != null) {
            View findViewById = getView().findViewById(R.id.video_chat_iv);
            View findViewById2 = getView().findViewById(R.id.audio_chat_iv);
            View findViewById3 = getView().findViewById(R.id.private_chat_iv);
            UserCenterBean userCenterBean = this.userCenterBean;
            if (userCenterBean != null) {
                boolean z = false;
                findViewById2.setSelected(userCenterBean.t_voice_switch == 1);
                findViewById3.setSelected(this.userCenterBean.t_text_switch == 1);
                if (this.userCenterBean.t_is_not_disturb == 1) {
                    z = true;
                }
                findViewById.setSelected(z);
            }
            findViewById.setTag(1);
            findViewById2.setTag(2);
            findViewById3.setTag(3);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.wasai.apk.fragment.MineFragment2.1
                @Override // android.view.View.OnClickListener
                public void onClick(final View view) {
                    MineFragment2.this.mContext.showLoadingDialog();
                    final int parseInt = Integer.parseInt(view.getTag().toString());
                    int i = 1;
                    final boolean z2 = !view.isSelected();
                    HashMap hashMap = new HashMap();
                    hashMap.put("userId", MineFragment2.this.mContext.getUserId());
                    hashMap.put("chatType", Integer.valueOf(parseInt));
                    if (!z2) {
                        i = 0;
                    }
                    hashMap.put("switchType", Integer.valueOf(i));
                    OkHttpUtils.m387e().m380a(ChatApi.f21928cr).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.fragment.MineFragment2.1.1
                        /* renamed from: a */
                        public void onResponse(BaseResponse baseResponse, int i2) {
                            if (MineFragment2.this.getActivity() != null && !MineFragment2.this.getActivity().isFinishing()) {
                                MineFragment2.this.mContext.dismissLoadingDialog();
                                if (baseResponse == null || baseResponse.m_istatus != 1) {
                                    ToastUtil.m3822a(MineFragment2.this.mContext, (int) R.string.system_error);
                                    return;
                                }
                                view.setSelected(z2);
                                if (!z2) {
                                    ToastUtil.m3822a(MineFragment2.this.mContext, new int[]{R.string.swtich_off_alert_video, R.string.swtich_off_alert_audio, R.string.swtich_off_alert_private}[parseInt - 1]);
                                }
                            }
                        }

                        @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                        public void onError(Call eVar, Exception exc, int i2) {
                            super.onError(eVar, exc, i2);
                            if (MineFragment2.this.getActivity() != null && !MineFragment2.this.getActivity().isFinishing()) {
                                MineFragment2.this.mContext.dismissLoadingDialog();
                            }
                        }
                    });
                }
            };
            findViewById.setOnClickListener(onClickListener);
            findViewById2.setOnClickListener(onClickListener);
            findViewById3.setOnClickListener(onClickListener);
        }
    }

    private void getVerifyStatus() {
        if (!AppManager.m4489h().m4491f().isSexMan()) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", this.mContext.getUserId());
            OkHttpUtils.m387e().m380a(ChatApi.f21760I).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<VerifyBean>>() { // from class: com.wasai.apk.fragment.MineFragment2.2
                /* renamed from: a */
                public void onResponse(BaseResponse<VerifyBean> baseResponse, int i) {
                    if (MineFragment2.this.getActivity() != null && !MineFragment2.this.getActivity().isFinishing() && MineFragment2.this.getView() != null) {
                        if (baseResponse != null) {
                            int i2 = -1;
                            if (baseResponse.m_object != null) {
                                i2 = baseResponse.m_object.t_certification_type;
                            }
                            if (i2 != MineFragment2.this.actorVerifyState) {
                                MineFragment2.this.actorVerifyState = i2;
                                ((TextView) MineFragment2.this.getView().findViewById(R.id.verify_btn)).setText(new int[]{R.string.apply_actor, R.string.actor_ing, R.string.set_money, R.string.apply_actor}[i2 + 1]);
                            }
                        }
                        MineFragment2.this.isGetState = true;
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
            getView().findViewById(R.id.vip_iv).setVisibility(AppManager.m4489h().m4491f().isVipOrSVip() ? 0 : 8);
            TextView textView = (TextView) getView().findViewById(R.id.age_tv);
            textView.setSelected(AppManager.m4489h().m4491f().isSexMan());
            Glide.m11477a((FragmentActivity) this.mContext).m11132a(AppManager.m4489h().m4491f().headUrl).m11406a((int) R.drawable.default_head).m11396a((Transformation<Bitmap>) new GlideCircleTransform(this.mContext)).m11167a((ImageView) getView().findViewById(R.id.head_iv));
            if (this.userCenterBean != null) {
                if (AppManager.m4489h().m4491f().t_role != this.userCenterBean.t_role) {
                    AppManager.m4489h().m4491f().t_role = this.userCenterBean.t_role;
                    SharedPreferenceHelper.m4345b(this.mContext, this.userCenterBean.t_role);
                }
                textView.setText(String.valueOf(this.userCenterBean.t_age));
                ((TextView) getView().findViewById(R.id.sign_tv)).setText(TextUtils.isEmpty(this.userCenterBean.t_autograph) ? getString(R.string.lazy) : this.userCenterBean.t_autograph);
                ((TextView) getView().findViewById(R.id.id_tv)).setText(String.format("ID: %s", Integer.valueOf(this.userCenterBean.t_idcard)));
                setVerifyState();
                setRedPoint((TextView) getView().findViewById(R.id.brown_me_btn), this.userCenterBean.browerCount);
                setRedPoint((TextView) getView().findViewById(R.id.like_me_btn), this.userCenterBean.likeMeCount);
                setRedPoint((TextView) getView().findViewById(R.id.i_like_btn), this.userCenterBean.myLikeCount);
                setRedPoint((TextView) getView().findViewById(R.id.each_like_btn), this.userCenterBean.eachLikeCount);
                setTicker((TickerView) getView().findViewById(R.id.gold_tv), this.userCenterBean.amount);
                setTicker((TickerView) getView().findViewById(R.id.gold_get_tv), this.userCenterBean.extractGold);
                TextView textView2 = (TextView) getView().findViewById(R.id.vip_time_tv);
                textView2.setText((CharSequence) null);
                textView2.setBackgroundResource(0);
                if (this.userCenterBean.t_is_svip == 0) {
                    textView2.setText(String.format("SVIP将于 %s 到期", this.userCenterBean.svipEndTime));
                } else if (this.userCenterBean.t_is_vip == 0) {
                    textView2.setText(String.format("VIP将于 %s 到期", this.userCenterBean.endTime));
                } else {
                    textView2.setBackgroundResource(R.drawable.mine_charge_vip2);
                }
                TextView textView3 = (TextView) getView().findViewById(R.id.company_tv);
                if (this.userCenterBean.isGuild == 0) {
                    textView3.setText(R.string.apply_company);
                } else if (this.userCenterBean.isGuild == 1) {
                    textView3.setText(R.string.apply_company_ing);
                } else {
                    textView3.setText(R.string.my_company);
                }
                IMHelper.m4417a(this.userCenterBean.nickName, this.userCenterBean.handImg);
            }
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
        OkHttpUtils.m387e().m380a(ChatApi.f21811ag).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<RedCountBean>>() { // from class: com.wasai.apk.fragment.MineFragment2.3
            /* renamed from: a */
            public void onResponse(BaseResponse<RedCountBean> baseResponse, int i) {
                if (MineFragment2.this.getActivity() != null && !MineFragment2.this.getActivity().isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && baseResponse.m_object != null && baseResponse.m_object.total > 0) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("userId", MineFragment2.this.mContext.getUserId());
                    OkHttpUtils.m387e().m380a(ChatApi.f21812ah).m377a("param", ParamUtil.m3839a(hashMap2)).m378a().m350b(new AjaxCallback<BaseResponse<ReceiveRedBean>>() { // from class: com.wasai.apk.fragment.MineFragment2.3.1
                        /* renamed from: a */
                        public void onResponse(BaseResponse<ReceiveRedBean> baseResponse2, int i2) {
                            if (MineFragment2.this.getActivity() != null && !MineFragment2.this.getActivity().isFinishing() && baseResponse2 != null && baseResponse2.m_istatus == 1) {
                                MineFragment2.this.getInfo();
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
        OkHttpUtils.m387e().m380a(ChatApi.f21943h).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UserCenterBean>>() { // from class: com.wasai.apk.fragment.MineFragment2.4
            /* renamed from: a */
            public void onResponse(BaseResponse<UserCenterBean> baseResponse, int i) {
                if (MineFragment2.this.getActivity() != null && !MineFragment2.this.getActivity().isFinishing() && MineFragment2.this.getView() != null && baseResponse != null && baseResponse.m_istatus == 1) {
                    UserCenterBean userCenterBean = baseResponse.m_object;
                    MineFragment2.this.userCenterBean = userCenterBean;
                    if (userCenterBean != null) {
                        SharedPreferenceHelper.m4353a(MineFragment2.this.mContext, userCenterBean.t_is_vip, userCenterBean.t_is_svip);
                        String str = SharedPreferenceHelper.m4355a(MineFragment2.this.mContext).headUrl;
                        if (TextUtils.isEmpty(str) || !str.equals(userCenterBean.handImg)) {
                            SharedPreferenceHelper.m4339c(MineFragment2.this.mContext, userCenterBean.handImg);
                            if (!TextUtils.isEmpty(userCenterBean.handImg)) {
                                AppManager.m4489h().m4491f().headUrl = userCenterBean.handImg;
                            }
                        }
                        String str2 = userCenterBean.nickName;
                        String str3 = SharedPreferenceHelper.m4355a(MineFragment2.this.mContext).nickName;
                        if (TextUtils.isEmpty(str3) || !str3.equals(str2)) {
                            SharedPreferenceHelper.m4335d(MineFragment2.this.mContext, str2);
                            AppManager.m4489h().m4491f().nickName = str2;
                        }
                        MineFragment2.this.getView().findViewById(R.id.company_iv).setVisibility(userCenterBean.isApplyGuild == 0 ? 8 : 0);
                        if (userCenterBean.isApplyGuild == 0) {
                            CompanyInviteDialog.m4258a(MineFragment2.this.getActivity());
                        }
                        MineFragment2.this.refreshUser();
                    }
                }
            }
        });
    }
}
