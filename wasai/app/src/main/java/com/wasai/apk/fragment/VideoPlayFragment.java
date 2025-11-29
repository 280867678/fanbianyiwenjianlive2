package com.wasai.apk.fragment;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.p025v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.pili.pldroid.player.PLOnErrorListener;
import com.pili.pldroid.player.widget.PLVideoTextureView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.activity.ReportActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActorInfoBean;
import com.wasai.apk.bean.ChargeBean;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.bean.InfoRoomBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.dialog.GiftDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p432g.AudioVideoRequester;
import com.wasai.apk.p432g.FocusRequester;
import com.wasai.apk.p436j.C6042e;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.viewpager.YViewPager;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class VideoPlayFragment extends BaseFragment {
    @BindView
    TextView ageTv;
    @BindView
    TextView followTv;
    @BindView
    ImageView headImg;
    @BindView
    View infoView;
    private int mActorId;
    private ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> mActorInfoBean;
    @BindView
    TextView nickTv;
    @BindView
    TextView onlineTv;
    @BindView
    PLVideoTextureView plv;
    Unbinder unbinder;
    @BindView
    View upView;
    private String videoUrl;
    private boolean canPlay = true;
    int[] stateIcons = {R.drawable.shape_free_indicator, R.drawable.shape_busy_indicator, R.drawable.shape_offline_indicator};
    int[] stateTexts = {R.string.free, R.string.busy, R.string.offline};

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_actor_pager_video;
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.infoView.setVisibility(8);
        this.mActorId = getActivity().getIntent().getIntExtra("actor_id", 0);
        this.videoUrl = getActivity().getIntent().getStringExtra("video_url");
        getActorInfo();
        playVideoWithUrl(this.videoUrl);
        YViewPager yViewPager = (YViewPager) getActivity().findViewById(R.id.pager_vv);
        if (yViewPager != null) {
            yViewPager.addOnPageChangeListener(new ViewPager.C0472j() { // from class: com.wasai.apk.fragment.VideoPlayFragment.1
                @Override // android.support.p025v4.view.ViewPager.C0472j, android.support.p025v4.view.ViewPager.AbstractC0467f
                public void onPageSelected(int i) {
                    if (VideoPlayFragment.this.plv == null) {
                        return;
                    }
                    if (i == 0) {
                        VideoPlayFragment.this.plv.start();
                        VideoPlayFragment.this.canPlay = true;
                        return;
                    }
                    VideoPlayFragment.this.plv.pause();
                    VideoPlayFragment.this.canPlay = false;
                }
            });
        } else {
            this.upView.setVisibility(8);
            this.headImg.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.VideoPlayFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActorUserInfoActivity.start(VideoPlayFragment.this.getActivity(), VideoPlayFragment.this.mActorId);
                }
            });
        }
        this.plv.setOnErrorListener(new PLOnErrorListener() { // from class: com.wasai.apk.fragment.VideoPlayFragment.3
            @Override // com.pili.pldroid.player.PLOnErrorListener
            public boolean onError(int i) {
                ToastUtil.m3820a("Sorry,播放失败" + i);
                return false;
            }
        });
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.unbinder = ButterKnife.m21582a(this, onCreateView);
        return onCreateView;
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        PLVideoTextureView pLVideoTextureView = this.plv;
        if (pLVideoTextureView != null) {
            pLVideoTextureView.stopPlayback();
        }
        super.onDestroyView();
        this.unbinder.mo4074a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadData(ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> actorInfoBean) {
        this.mActorInfoBean = actorInfoBean;
        if (actorInfoBean != null) {
            if (this.mActorId != AppManager.m4489h().m4491f().t_id) {
                this.infoView.setVisibility(0);
            }
            Glide.m11477a(getActivity()).m11132a(actorInfoBean.t_handImg).m11406a((int) R.drawable.default_head_img).m11389b(C6042e.m3875a(getActivity(), 50.0f)).m11396a((Transformation<Bitmap>) new GlideCircleTransform(getActivity())).m11167a(this.headImg);
            this.nickTv.setText(actorInfoBean.t_nickName);
            boolean z = true;
            this.ageTv.setText(String.format("%s岁", Integer.valueOf(actorInfoBean.t_age)));
            if (actorInfoBean.isFollow != 1) {
                z = false;
            }
            refreshFollow(z);
            this.onlineTv.setCompoundDrawablesRelativeWithIntrinsicBounds(this.stateIcons[actorInfoBean.t_onLine], 0, 0, 0);
            this.onlineTv.setText(this.stateTexts[actorInfoBean.t_onLine]);
            if (TextUtils.isEmpty(this.videoUrl) && !TextUtils.isEmpty(actorInfoBean.t_addres_url)) {
                this.videoUrl = actorInfoBean.t_addres_url;
                playVideoWithUrl(actorInfoBean.t_addres_url);
            }
        }
    }

    private void playVideoWithUrl(String str) {
        if (this.plv != null && !TextUtils.isEmpty(str)) {
            this.videoUrl = str;
            if (!this.plv.isPlaying()) {
                this.plv.setVideoPath(str);
                this.plv.setLooping(true);
                this.plv.start();
            }
        }
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onPause() {
        super.onPause();
        PLVideoTextureView pLVideoTextureView = this.plv;
        if (pLVideoTextureView != null) {
            pLVideoTextureView.pause();
        }
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        PLVideoTextureView pLVideoTextureView = this.plv;
        if (pLVideoTextureView != null && this.canPlay) {
            pLVideoTextureView.start();
        }
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.audio_chat_btn /* 2131296343 */:
            case R.id.video_chat_btn /* 2131297447 */:
                if (this.mActorInfoBean == null) {
                    getActorInfo();
                    return;
                } else if (AppManager.m4489h().m4491f().t_sex == this.mActorInfoBean.t_sex) {
                    ToastUtil.m3822a(getActivity(), (int) R.string.sex_can_not_communicate);
                    return;
                } else {
                    AudioVideoRequester bVar = new AudioVideoRequester(getActivity(), true, this.mActorId, null, null);
                    if (view.getId() == R.id.video_chat_btn) {
                        bVar.m4052b();
                        return;
                    } else {
                        bVar.m4050c();
                        return;
                    }
                }
            case R.id.back_iv /* 2131296358 */:
                getActivity().finish();
                return;
            case R.id.complain_iv /* 2131296518 */:
                Intent intent = new Intent(getActivity(), ReportActivity.class);
                intent.putExtra("actor_id", this.mActorId);
                startActivity(intent);
                return;
            case R.id.follow_tv /* 2131296680 */:
                follow(view.isSelected());
                return;
            case R.id.send_gift_btn /* 2131297180 */:
                new GiftDialog(this.mContext, this.mActorId).show();
                return;
            case R.id.text_chat_btn /* 2131297283 */:
                if (this.mActorInfoBean == null) {
                    getActorInfo();
                    return;
                } else {
                    IMHelper.m4422a(getActivity(), this.mActorInfoBean.t_nickName, this.mActorId);
                    return;
                }
            default:
                return;
        }
    }

    private void follow(boolean z) {
        final boolean z2 = !z;
        new FocusRequester() { // from class: com.wasai.apk.fragment.VideoPlayFragment.4
            @Override // com.wasai.apk.p432g.FocusRequester
            /* renamed from: a */
            public void mo3953a(BaseResponse baseResponse, boolean z3) {
                if (VideoPlayFragment.this.getActivity() != null && !VideoPlayFragment.this.getActivity().isFinishing()) {
                    VideoPlayFragment.this.refreshFollow(z2);
                }
            }
        }.m4032a(this.mActorId, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshFollow(boolean z) {
        this.followTv.setSelected(z);
        this.followTv.setText(z ? "已关注" : "关注");
        this.followTv.setCompoundDrawablesRelativeWithIntrinsicBounds(0, z ? R.drawable.video_follow_actor_selected : R.drawable.video_follow_actor_unselected, 0, 0);
    }

    private void getActorInfo() {
        if (getActivity() instanceof ActorUserInfoActivity) {
            this.mActorInfoBean = ((ActorUserInfoActivity) getActivity()).getBean();
        }
        ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> actorInfoBean = this.mActorInfoBean;
        if (actorInfoBean == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
            hashMap.put("coverUserId", Integer.valueOf(this.mActorId));
            OkHttpUtils.m387e().m380a(ChatApi.f21951p).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>>>() { // from class: com.wasai.apk.fragment.VideoPlayFragment.5
                /* renamed from: a */
                public void onResponse(BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>> baseResponse, int i) {
                    if (VideoPlayFragment.this.getActivity() != null && !VideoPlayFragment.this.getActivity().isFinishing() && baseResponse != null && baseResponse.m_istatus == 1) {
                        VideoPlayFragment.this.loadData(baseResponse.m_object);
                    }
                }
            });
            return;
        }
        loadData(actorInfoBean);
    }
}
