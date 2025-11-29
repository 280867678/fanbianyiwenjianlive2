package com.slzhibo.library.ui.activity.home;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener;
import com.slzhibo.library.utils.live.vod.widget.PlayerView;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.presenter.VodPlayerPresenter;
import p067e.slzhibo.library.ui.view.iview.IVodPlayerView;
import p067e.slzhibo.library.utils.C5991i;

/* renamed from: com.slzhibo.library.ui.activity.home.VodPlayerActivity */
/* loaded from: classes2.dex */
public class VodPlayerActivity extends BaseActivity<VodPlayerPresenter> implements IVodPlayerView {

    /* renamed from: n */
    public PlayerView f4760n;

    /* renamed from: o */
    public String f4761o;

    /* renamed from: p */
    public String f4762p;

    /* renamed from: q */
    public boolean f4763q;

    /* renamed from: r */
    public String f4764r;

    /* renamed from: com.slzhibo.library.ui.activity.home.VodPlayerActivity$a */
    /* loaded from: classes2.dex */
    public class C1999a implements OnPlayVodListener {
        public C1999a() {
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onLineUrlError() {
            VodPlayerActivity.this.m18393j(R$string.fq_hj_can_not_play);
            ((VodPlayerPresenter) VodPlayerActivity.this.f4602d).m3867a(VodPlayerActivity.this.f4761o, true);
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onProgressChange(int i) {
            if (i >= 500 && !VodPlayerActivity.this.f4763q) {
                VodPlayerActivity.this.f4763q = true;
                ((VodPlayerPresenter) VodPlayerActivity.this.f4602d).m3868a(VodPlayerActivity.this.f4761o);
            }
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onShowThumbnail(ImageView imageView) {
            GlideUtils.loadImage(VodPlayerActivity.this.f4601c, imageView, VodPlayerActivity.this.f4764r, R$drawable.fq_hj_video_default_bg, true);
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onSubmitReport(View view, String str) {
            ((VodPlayerPresenter) VodPlayerActivity.this.f4602d).m3870a(view, VodPlayerActivity.this.f4762p, VodPlayerActivity.this.f4761o, str);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_hj_simple_player_view_player;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: C */
    public void mo17295C() {
        super.mo17295C();
        this.f4603e.statusBarDarkFont(false).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        String str;
        TextView textView = (TextView) this.f4610l.findViewById(R$id.tv_video_name);
        TextView textView2 = (TextView) this.f4610l.findViewById(R$id.tv_video_time);
        HJProductDetailEntity hJProductDetailEntity = (HJProductDetailEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        String str2 = "";
        if (hJProductDetailEntity != null) {
            this.f4761o = hJProductDetailEntity.f4636id;
            this.f4762p = hJProductDetailEntity.productId;
            str2 = hJProductDetailEntity.fileName;
            str = hJProductDetailEntity.createTime;
            this.f4764r = hJProductDetailEntity.imgUrl;
        } else {
            str = str2;
        }
        textView.setText(str2);
        textView2.setText(C5991i.m1491a(str, "yyyy-MM-dd HH:mm:ss"));
        ((VodPlayerPresenter) this.f4602d).m3867a(this.f4761o, true);
        this.f4760n = new PlayerView(this.f4600b, this.f4610l, 1).setTitle(str2).setScaleType(2).showThumbnail(new C1999a());
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        PlayerView playerView = this.f4760n;
        if (playerView == null || !playerView.onBackPressed()) {
            super.onBackPressed();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PlayerView playerView = this.f4760n;
        if (playerView != null) {
            playerView.onConfigurationChanged(configuration);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PlayerView playerView = this.f4760n;
        if (playerView != null) {
            playerView.onDestroy();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        PlayerView playerView = this.f4760n;
        if (playerView != null) {
            playerView.onPause();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        PlayerView playerView = this.f4760n;
        if (playerView != null) {
            playerView.onResume();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IVodPlayerView
    /* renamed from: b */
    public void mo3164b(List<HJProductUrlEntity> list, boolean z) {
        this.f4760n.setPlaySource(list);
        ((VodPlayerPresenter) this.f4602d).m3865b(this.f4761o);
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R$array.fq_hj_report_type_names);
        for (int i = 0; i < stringArray.length; i++) {
            ReportTypeEntity reportTypeEntity = new ReportTypeEntity();
            reportTypeEntity.code = String.valueOf(i + 2);
            reportTypeEntity.desc = stringArray[i];
            arrayList.add(reportTypeEntity);
        }
        this.f4760n.setReportData(arrayList);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IVodPlayerView
    /* renamed from: g */
    public void mo3163g() {
        finish();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IVodPlayerView
    /* renamed from: h */
    public void mo3162h() {
        PlayerView playerView = this.f4760n;
        if (playerView != null) {
            playerView.setReportEnable(false);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public VodPlayerPresenter mo17085z() {
        return new VodPlayerPresenter(this.f4601c, this);
    }
}
