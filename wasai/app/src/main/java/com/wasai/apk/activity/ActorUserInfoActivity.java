package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import butterknife.BindView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActorInfoBean;
import com.wasai.apk.bean.ChargeBean;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.bean.InfoRoomBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.fragment.ActorInfoFragment2;
import com.wasai.apk.fragment.VideoPlayFragment;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.view.tab.FragmentParamBuilder;
import com.wasai.apk.view.tab.TabFragmentAdapter;
import com.wasai.apk.view.viewpager.YViewPager;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;

/* loaded from: classes2.dex */
public class ActorUserInfoActivity extends BaseActivity {
    @BindView
    View errorBtn;
    @BindView
    ProgressBar loadPb;
    private ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> mActorInfoBean;
    int otherId;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean isImmersionBarEnabled() {
        return true;
    }

    public static void start(Context context, int i) {
        Intent intent = new Intent(context, ActorUserInfoActivity.class);
        intent.putExtra("actor_id", i);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_actor_pager);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        this.otherId = getIntent().getIntExtra("actor_id", this.otherId);
        this.errorBtn.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ActorUserInfoActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActorUserInfoActivity.this.getActorInfo();
            }
        });
        getActorInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initFragment() {
        setContentView(R.layout.activity_userinfo_pager);
        YViewPager yViewPager = (YViewPager) findViewById(R.id.pager_vv);
        TabFragmentAdapter hVar = new TabFragmentAdapter(getSupportFragmentManager(), yViewPager);
        if (TextUtils.isEmpty(this.mActorInfoBean.t_addres_url)) {
            hVar.m3431a(FragmentParamBuilder.m3451a().m3448a(ActorInfoFragment2.class).m3445c());
        } else {
            hVar.m3431a(FragmentParamBuilder.m3451a().m3448a(VideoPlayFragment.class).m3445c(), FragmentParamBuilder.m3451a().m3448a(ActorInfoFragment2.class).m3445c());
        }
        yViewPager.setAdapter(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getActorInfo() {
        this.loadPb.setVisibility(0);
        this.errorBtn.setVisibility(8);
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("coverUserId", Integer.valueOf(this.otherId));
        OkHttpUtils.m387e().m380a(ChatApi.f21951p).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>>>() { // from class: com.wasai.apk.activity.ActorUserInfoActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>> baseResponse, int i) {
                if (!ActorUserInfoActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        onError(null, null, 0);
                        return;
                    }
                    ActorUserInfoActivity.this.mActorInfoBean = baseResponse.m_object;
                    ActorUserInfoActivity.this.initFragment();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                if (!ActorUserInfoActivity.this.isFinishing()) {
                    ActorUserInfoActivity.this.loadPb.setVisibility(8);
                    ActorUserInfoActivity.this.errorBtn.setVisibility(0);
                }
            }
        });
    }

    public final ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> getBean() {
        return this.mActorInfoBean;
    }

    @OnClick
    public void onClick() {
        finish();
    }
}
