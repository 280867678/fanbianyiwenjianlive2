package com.wasai.apk.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.CloseRankActivity;
import com.wasai.apk.activity.GiftPackActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.base.LazyFragment;
import com.wasai.apk.bean.ActorInfoBean;
import com.wasai.apk.bean.ChargeBean;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.bean.CommentBean;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.bean.InfoRoomBean;
import com.wasai.apk.bean.IntimateBean;
import com.wasai.apk.bean.IntimateDetailBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.p426a.CloseGiftRecyclerAdapter;
import com.wasai.apk.p426a.InfoCommentRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ChargeHelper;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import p054c.Call;

/* loaded from: classes2.dex */
public class PersonInfoOneFragment extends LazyFragment implements View.OnClickListener {
    protected Activity mActivity;
    private int mActorId;
    private ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> mActorInfoBean;
    private TextView mCityTv;
    private ImageView mCloseIv;
    private RelativeLayout mCloseRl;
    private RecyclerView mCloseRv;
    private TextView mCloseTv;
    private RecyclerView mCommentRv;
    private ImageView mGiftIv;
    private RelativeLayout mGiftRl;
    private RecyclerView mGiftRv;
    private TextView mGiftTv;
    private TextView mHighTv;
    private TextView mIdCardTv;
    private TextView mLastTimeTv;
    private TextView mNoCommentTv;
    private TextView mRateTv;
    private LinearLayout mSelfTagLl;
    private TextView mStarTv;
    private TextView mWeightTv;

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mActivity = getActivity();
        View inflate = LayoutInflater.from(this.mActivity).inflate(R.layout.fragment_person_info_one_layout, viewGroup, false);
        initView(inflate);
        return inflate;
    }

    protected void initView(View view) {
        this.mCityTv = (TextView) view.findViewById(R.id.city_tv);
        this.mRateTv = (TextView) view.findViewById(R.id.rate_tv);
        this.mStarTv = (TextView) view.findViewById(R.id.star_tv);
        this.mWeightTv = (TextView) view.findViewById(R.id.weight_tv);
        this.mHighTv = (TextView) view.findViewById(R.id.high_tv);
        this.mIdCardTv = (TextView) view.findViewById(R.id.id_card_tv);
        this.mLastTimeTv = (TextView) view.findViewById(R.id.last_time_tv);
        this.mCloseRl = (RelativeLayout) view.findViewById(R.id.close_rl);
        this.mCloseIv = (ImageView) view.findViewById(R.id.close_iv);
        this.mCloseTv = (TextView) view.findViewById(R.id.close_tv);
        this.mCloseRv = (RecyclerView) view.findViewById(R.id.close_rv);
        this.mGiftRl = (RelativeLayout) view.findViewById(R.id.gift_rl);
        this.mGiftIv = (ImageView) view.findViewById(R.id.gift_iv);
        this.mGiftTv = (TextView) view.findViewById(R.id.gift_tv);
        this.mGiftRv = (RecyclerView) view.findViewById(R.id.gift_rv);
        this.mSelfTagLl = (LinearLayout) view.findViewById(R.id.self_tag_ll);
        this.mNoCommentTv = (TextView) view.findViewById(R.id.no_comment_tv);
        this.mCommentRv = (RecyclerView) view.findViewById(R.id.comment_rv);
        this.mCommentRv.setNestedScrollingEnabled(false);
        this.mCloseRl.setOnClickListener(this);
        this.mGiftRl.setOnClickListener(this);
        this.mIsViewPrepared = true;
    }

    @Override // com.wasai.apk.base.LazyFragment
    protected void onFirstVisibleToUser() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mActorId = arguments.getInt("actor_id");
            getIntimateAndGift(this.mActorId);
            getUserComment(this.mActorId);
        }
        this.mIsDataLoadCompleted = true;
    }

    public void loadData(ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> actorInfoBean) {
        this.mActorInfoBean = actorInfoBean;
        this.mCityTv.setText(actorInfoBean.t_city);
        this.mRateTv.setText(actorInfoBean.t_reception);
        this.mStarTv.setText(actorInfoBean.t_constellation);
        this.mWeightTv.setText(actorInfoBean.t_weight + getString(R.string.body_des));
        this.mHighTv.setText(actorInfoBean.t_height + getString(R.string.high_des));
        this.mIdCardTv.setText(getString(R.string.chat_number_one) + actorInfoBean.t_idcard);
        this.mLastTimeTv.setText(getString(R.string.last_time_des) + actorInfoBean.t_login_time);
        List<LabelBean> list = actorInfoBean.lable;
        if (list != null && list.size() > 0) {
            setLabelView(list);
        }
    }

    private void getIntimateAndGift(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21862be).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<IntimateBean<IntimateDetailBean>>>() { // from class: com.wasai.apk.fragment.PersonInfoOneFragment.1
            /* renamed from: a */
            public void onResponse(BaseResponse<IntimateBean<IntimateDetailBean>> baseResponse, int i2) {
                IntimateBean<IntimateDetailBean> intimateBean;
                if (!PersonInfoOneFragment.this.mActivity.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && (intimateBean = baseResponse.m_object) != null) {
                    List<IntimateDetailBean> list = intimateBean.intimates;
                    List<IntimateDetailBean> list2 = intimateBean.gifts;
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (int i3 = 0; i3 < list2.size(); i3++) {
                            if (list2.get(i3).t_gift_still_url == null) {
                                arrayList.add(list2.get(i3));
                            }
                        }
                        list2.removeAll(arrayList);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (list == null || list.size() <= 0) {
                        PersonInfoOneFragment.this.mCloseTv.setVisibility(8);
                        PersonInfoOneFragment.this.mCloseRl.setVisibility(8);
                    } else {
                        PersonInfoOneFragment.this.mCloseTv.setVisibility(0);
                        PersonInfoOneFragment.this.mCloseRl.setVisibility(0);
                        PersonInfoOneFragment personInfoOneFragment = PersonInfoOneFragment.this;
                        personInfoOneFragment.setRecyclerView(personInfoOneFragment.mCloseRv, list, 0);
                        if (list.size() >= 6) {
                            PersonInfoOneFragment.this.mCloseIv.setVisibility(0);
                        }
                    }
                    if (list2 == null || list2.size() <= 0) {
                        PersonInfoOneFragment.this.mGiftTv.setVisibility(8);
                        PersonInfoOneFragment.this.mGiftRl.setVisibility(8);
                        return;
                    }
                    PersonInfoOneFragment.this.mGiftTv.setVisibility(0);
                    PersonInfoOneFragment.this.mGiftRl.setVisibility(0);
                    PersonInfoOneFragment personInfoOneFragment2 = PersonInfoOneFragment.this;
                    personInfoOneFragment2.setRecyclerView(personInfoOneFragment2.mGiftRv, list2, 1);
                    if (list2.size() >= 6) {
                        PersonInfoOneFragment.this.mGiftIv.setVisibility(0);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecyclerView(RecyclerView recyclerView, List<IntimateDetailBean> list, int i) {
        recyclerView.setLayoutManager(new GridLayoutManager(this.mActivity, 6));
        CloseGiftRecyclerAdapter kVar = new CloseGiftRecyclerAdapter(this.mActivity, i);
        recyclerView.setAdapter(kVar);
        kVar.m4863a(list);
        kVar.m4865a(new CloseGiftRecyclerAdapter.AbstractC4746b() { // from class: com.wasai.apk.fragment.PersonInfoOneFragment.2
            @Override // com.wasai.apk.p426a.CloseGiftRecyclerAdapter.AbstractC4746b
            /* renamed from: a */
            public void mo4119a(int i2) {
                if (i2 == 0) {
                    if (PersonInfoOneFragment.this.mCloseIv.getVisibility() == 0 && PersonInfoOneFragment.this.mActorId > 0) {
                        Intent intent = new Intent(PersonInfoOneFragment.this.mActivity, CloseRankActivity.class);
                        intent.putExtra("actor_id", PersonInfoOneFragment.this.mActorId);
                        PersonInfoOneFragment.this.startActivity(intent);
                    }
                } else if (PersonInfoOneFragment.this.mGiftIv.getVisibility() == 0 && PersonInfoOneFragment.this.mActorId > 0) {
                    Intent intent2 = new Intent(PersonInfoOneFragment.this.mActivity, GiftPackActivity.class);
                    intent2.putExtra("actor_id", PersonInfoOneFragment.this.mActorId);
                    PersonInfoOneFragment.this.startActivity(intent2);
                }
            }
        });
    }

    private void getUserComment(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21954s).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<CommentBean>>() { // from class: com.wasai.apk.fragment.PersonInfoOneFragment.3
            /* renamed from: a */
            public void onResponse(BaseListResponse<CommentBean> baseListResponse, int i2) {
                if (baseListResponse != null && baseListResponse.m_istatus == 1) {
                    List<CommentBean> list = baseListResponse.m_object;
                    if (list == null || list.size() <= 0) {
                        PersonInfoOneFragment.this.mNoCommentTv.setVisibility(0);
                        PersonInfoOneFragment.this.mCommentRv.setVisibility(4);
                        return;
                    }
                    if (list.size() >= 10) {
                        list = list.subList(0, 10);
                    }
                    PersonInfoOneFragment.this.mNoCommentTv.setVisibility(8);
                    PersonInfoOneFragment.this.mCommentRv.setVisibility(0);
                    PersonInfoOneFragment.this.mCommentRv.setLayoutManager(new LinearLayoutManager(PersonInfoOneFragment.this.mActivity));
                    InfoCommentRecyclerAdapter zVar = new InfoCommentRecyclerAdapter(PersonInfoOneFragment.this.mActivity);
                    PersonInfoOneFragment.this.mCommentRv.setAdapter(zVar);
                    zVar.m4797a(list);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                PersonInfoOneFragment.this.mNoCommentTv.setVisibility(0);
                PersonInfoOneFragment.this.mCommentRv.setVisibility(4);
            }
        });
    }

    private void setLabelView(List<LabelBean> list) {
        this.mSelfTagLl.removeAllViews();
        int[] iArr = {R.drawable.shape_tag_one, R.drawable.shape_tag_two, R.drawable.shape_tag_three};
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.item_tag_user_info_layout, (ViewGroup) null).findViewById(R.id.content_tv);
                textView.setText(list.get(i).t_label_name);
                textView.setBackgroundResource(iArr[new Random().nextInt(iArr.length)]);
                if (i != 0) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.leftMargin = 20;
                    textView.setLayoutParams(layoutParams);
                }
                this.mSelfTagLl.addView(textView);
            }
            if (this.mSelfTagLl.getChildCount() > 0) {
                this.mSelfTagLl.setVisibility(0);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.close_rl) {
            if (id == R.id.gift_rl && this.mActorId > 0) {
                Intent intent = new Intent(this.mActivity, GiftPackActivity.class);
                intent.putExtra("actor_id", this.mActorId);
                startActivity(intent);
            }
        } else if (this.mActorId > 0) {
            Intent intent2 = new Intent(this.mActivity, CloseRankActivity.class);
            intent2.putExtra("actor_id", this.mActorId);
            startActivity(intent2);
        }
    }

    private void showSeeWeChatRemindDialog(int i) {
        Dialog dialog = new Dialog(this.mActivity, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this.mActivity).inflate(R.layout.dialog_see_we_chat_number_layout, (ViewGroup) null);
        setDialogView(inflate, dialog, i);
        dialog.setContentView(inflate);
        Point point = new Point();
        this.mActivity.getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(false);
        if (!this.mActivity.isFinishing()) {
            dialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog, final int i) {
        TextView textView = (TextView) view.findViewById(R.id.see_des_tv);
        ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> actorInfoBean = this.mActorInfoBean;
        if (!(actorInfoBean == null || actorInfoBean.anchorSetup == null || this.mActorInfoBean.anchorSetup.size() <= 0)) {
            ChargeBean chargeBean = this.mActorInfoBean.anchorSetup.get(0);
            if (i == 0) {
                textView.setText(getResources().getString(R.string.see_we_chat_number_des) + chargeBean.t_weixin_gold + getResources().getString(R.string.gold));
            } else {
                textView.setText(getResources().getString(R.string.see_we_phone_number_des) + chargeBean.t_phone_gold + getResources().getString(R.string.gold));
            }
        }
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.PersonInfoOneFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.PersonInfoOneFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                PersonInfoOneFragment.this.seeWeChat(i);
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seeWeChat(int i) {
        String str;
        if (i == 0) {
            str = ChatApi.f21769R;
        } else {
            str = ChatApi.f21770S;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverConsumeUserId", String.valueOf(this.mActorId));
        OkHttpUtils.m387e().m380a(str).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.fragment.PersonInfoOneFragment.6
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i2) {
                if (!PersonInfoOneFragment.this.mActivity.isFinishing()) {
                    if (baseResponse == null) {
                        ToastUtil.m3822a(PersonInfoOneFragment.this.mActivity, (int) R.string.system_error);
                    } else if (baseResponse.m_istatus == 1 || baseResponse.m_istatus == 2) {
                        String str2 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str2)) {
                            ToastUtil.m3821a(PersonInfoOneFragment.this.mActivity, str2);
                        } else if (baseResponse.m_istatus == 2) {
                            ToastUtil.m3822a(PersonInfoOneFragment.this.mActivity, (int) R.string.vip_free);
                        } else {
                            ToastUtil.m3822a(PersonInfoOneFragment.this.mActivity, (int) R.string.pay_success);
                        }
                    } else if (baseResponse.m_istatus == -1) {
                        ChargeHelper.m4438a(PersonInfoOneFragment.this.mActivity);
                    } else {
                        ToastUtil.m3822a(PersonInfoOneFragment.this.mActivity, (int) R.string.system_error);
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(PersonInfoOneFragment.this.mActivity, (int) R.string.system_error);
            }
        });
    }

    private int getUserSex() {
        if (AppManager.m4489h() == null) {
            return 0;
        }
        ChatUserInfo f = AppManager.m4489h().m4491f();
        if (f != null) {
            int i = f.t_sex;
            if (i != 2) {
                return i;
            }
            return 0;
        }
        int i2 = SharedPreferenceHelper.m4355a(this.mActivity.getApplicationContext()).t_sex;
        if (i2 != 2) {
            return i2;
        }
        return 0;
    }

    private String getUserId() {
        if (AppManager.m4489h() == null) {
            return "";
        }
        ChatUserInfo f = AppManager.m4489h().m4491f();
        if (f == null) {
            return String.valueOf(SharedPreferenceHelper.m4355a(this.mActivity.getApplicationContext()).t_id);
        }
        int i = f.t_id;
        if (i >= 0) {
            return String.valueOf(i);
        }
        return "";
    }
}
