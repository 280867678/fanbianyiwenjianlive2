package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentActivity;
import android.support.p025v4.app.FragmentPagerAdapter;
import android.support.p025v4.view.ViewPager;
import android.support.p036v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.p252d.p255c.DrawableTransitionOptions;
import com.gyf.barlibrary.ImmersionBar;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.bean.InviteBean;
import com.wasai.apk.bean.InviteRewardBean;
import com.wasai.apk.fragment.invite.ManFragment;
import com.wasai.apk.fragment.invite.RewardFragment;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class InviteEarnActivity extends AppCompatActivity {

    /* renamed from: a */
    protected ImmersionBar f20575a;

    /* renamed from: b */
    Intent f20576b;

    /* renamed from: c */
    private Unbinder f20577c;
    @BindView

    /* renamed from: i */
    LinearLayout f20578i;
    @BindView
    ViewPager mContentVp;
    @BindView
    TextView mEarnGoldTv;
    @BindView
    TextView mInviteManTv;
    @BindView
    TabLayout mTabLayout;
    @BindView
    TextView mWeekInviteManTv;
    @BindView
    TextView mWeekShareTv;
    @BindView

    /* renamed from: w */
    LinearLayout f20579w;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_invite_earn_layout2);
        this.f20577c = ButterKnife.m21584a(this);
        m4723b();
        m4722c();
        m4721d();
        Glide.m11477a((FragmentActivity) this).m11132a("https://wasa1-1306294050.file.myqcloud.com/kefu/bg_text.png").m11158a((TransitionOptions<?, ? super Drawable>) DrawableTransitionOptions.m10574a(300)).m11167a((ImageView) findViewById(R.id.bg_yphy_iv));
    }

    /* renamed from: c */
    private void m4722c() {
        final ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.reward_twenty));
        arrayList.add(getString(R.string.number_twenty));
        final ArrayList arrayList2 = new ArrayList();
        RewardFragment rewardFragment = new RewardFragment();
        ManFragment manFragment = new ManFragment();
        arrayList2.add(rewardFragment);
        arrayList2.add(manFragment);
        this.mContentVp.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) { // from class: com.wasai.apk.activity.InviteEarnActivity.1
            @Override // android.support.p025v4.app.FragmentPagerAdapter
            public Fragment getItem(int i) {
                return (Fragment) arrayList2.get(i);
            }

            @Override // android.support.p025v4.view.PagerAdapter
            public int getCount() {
                return arrayList2.size();
            }

            @Override // android.support.p025v4.view.PagerAdapter
            public CharSequence getPageTitle(int i) {
                return (CharSequence) arrayList.get(i);
            }
        });
        this.mContentVp.setOffscreenPageLimit(arrayList2.size());
        this.mTabLayout.setupWithViewPager(this.mContentVp);
    }

    /* renamed from: d */
    private void m4721d() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m4726a());
        OkHttpUtils.m387e().m380a(ChatApi.f21752A).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<InviteBean>>() { // from class: com.wasai.apk.activity.InviteEarnActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<InviteBean> baseResponse, int i) {
                InviteBean inviteBean;
                if (!InviteEarnActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && (inviteBean = baseResponse.m_object) != null) {
                    InviteEarnActivity.this.mEarnGoldTv.setText(String.valueOf(inviteBean.profitTotal));
                    InviteEarnActivity.this.mInviteManTv.setText(String.valueOf(inviteBean.oneSpreadCount + inviteBean.twoSpreadCount));
                    InviteEarnActivity.this.mWeekInviteManTv.setText(String.valueOf(inviteBean.refereeNum));
                    TextView textView = InviteEarnActivity.this.mWeekShareTv;
                    textView.setText(String.valueOf(inviteBean.refereeRate) + "%");
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.back_black_iv /* 2131296356 */:
                finish();
                return;
            case R.id.earn_tv /* 2131296616 */:
                this.f20576b = new Intent(getApplicationContext(), ErWeiCodeActivity.class);
                startActivity(this.f20576b);
                return;
            case R.id.invite_man_l /* 2131296832 */:
                this.f20576b = new Intent(getApplicationContext(), InviteEarnListActivity.class);
                this.f20576b.putExtra("type", "0");
                startActivity(this.f20576b);
                return;
            case R.id.rule_tv /* 2131297140 */:
                m4720e();
                return;
            case R.id.week_invite_man_l /* 2131297499 */:
                this.f20576b = new Intent(getApplicationContext(), InviteEarnListActivity.class);
                this.f20576b.putExtra("type", "1");
                startActivity(this.f20576b);
                return;
            default:
                return;
        }
    }

    /* renamed from: e */
    private void m4720e() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_reward_rule_layout, (ViewGroup) null);
        m4725a(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    /* renamed from: a */
    private void m4725a(View view, final Dialog dialog) {
        m4724a((TextView) view.findViewById(R.id.content_tv));
        ((ImageView) view.findViewById(R.id.cancel_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.InviteEarnActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
    }

    /* renamed from: a */
    private void m4724a(final TextView textView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m4726a());
        OkHttpUtils.m387e().m380a(ChatApi.f21801aW).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<InviteRewardBean>>() { // from class: com.wasai.apk.activity.InviteEarnActivity.4
            /* renamed from: a */
            public void onResponse(BaseResponse<InviteRewardBean> baseResponse, int i) {
                InviteRewardBean inviteRewardBean;
                if (!InviteEarnActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && (inviteRewardBean = baseResponse.m_object) != null) {
                    String str = inviteRewardBean.t_award_rules;
                    if (!TextUtils.isEmpty(str)) {
                        textView.setText(str);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public String m4726a() {
        if (AppManager.m4489h() == null) {
            return "";
        }
        ChatUserInfo f = AppManager.m4489h().m4491f();
        if (f == null) {
            return String.valueOf(SharedPreferenceHelper.m4355a(getApplicationContext()).t_id);
        }
        int i = f.t_id;
        if (i >= 0) {
            return String.valueOf(i);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Unbinder unbinder = this.f20577c;
        if (unbinder != null) {
            unbinder.mo4074a();
        }
        ImmersionBar eVar = this.f20575a;
        if (eVar != null) {
            eVar.m9679b();
        }
    }

    /* renamed from: b */
    protected void m4723b() {
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(8192);
            return;
        }
        this.f20575a = ImmersionBar.m9685a(this);
        this.f20575a.m9681a(true).m9686a(R.color.black).m9687a();
    }
}
