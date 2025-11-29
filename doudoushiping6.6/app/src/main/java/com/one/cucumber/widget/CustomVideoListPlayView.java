package com.one.cucumber.widget;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3607a;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.danikula.videocache.C4462i;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8614a;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.SwitchVideoModel;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.entity.download.PayMovieLengthInfo;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10632am;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10676ba;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.video.AbstractC10819c;
import com.one.cucumber.video.C10833i;
import com.one.cucumber.video.PlayPermissionNotInitException;
import com.one.cucumber.video.VideoPlayer;
import com.one.cucumber.video.p303c.C10820a;
import com.shuyu.gsyvideoplayer.p322a.C11633a;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.umeng.socialize.net.dplus.C16398a;
import com.wilbur.clingdemo.C16598b;
import com.wilbur.clingdemo.p437b.C16609c;
import com.youdao.sdk.p449a.C17318i;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.xutils.C21620x;
import org.xutils.DbManager;
import org.xutils.common.util.DensityUtil;

/* loaded from: classes4.dex */
public class CustomVideoListPlayView extends RelativeLayout implements AbstractC10819c {

    /* renamed from: j */
    public static final String f37087j = "VideoListPlayView";

    /* renamed from: a */
    public VideoPlayer f37088a;

    /* renamed from: b */
    public RelativeLayout f37089b;

    /* renamed from: c */
    public ImageView f37090c;

    /* renamed from: d */
    public TextView f37091d;

    /* renamed from: e */
    public TextView f37092e;

    /* renamed from: f */
    public TextView f37093f;

    /* renamed from: g */
    public boolean f37094g;

    /* renamed from: h */
    public boolean f37095h;

    /* renamed from: i */
    public Context f37096i;

    /* renamed from: k */
    public boolean f37097k;

    /* renamed from: l */
    public C17788a f37098l = new C17788a();

    /* renamed from: m */
    private ADBean f37099m;

    /* renamed from: n */
    private CommunityBean f37100n;

    /* renamed from: o */
    private int f37101o;

    /* renamed from: p */
    private DbManager f37102p;

    /* renamed from: q */
    private int f37103q;

    /* renamed from: r */
    private int f37104r;

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35494a(int i, int i2) {
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: a */
    public void mo35474a(String str, Object... objArr) {
    }

    @Override // com.one.cucumber.video.AbstractC10819c
    /* renamed from: b */
    public void mo35469b(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: c */
    public void mo33102c(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: e */
    public void mo33100e(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: f */
    public void mo33099f(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: g */
    public void mo33098g(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: h */
    public void mo33097h(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: i */
    public void mo33096i(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: j */
    public void mo33095j(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: k */
    public void mo33094k(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: l */
    public void mo33093l(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: m */
    public void mo33092m(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: n */
    public void mo33091n(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: o */
    public void mo33090o(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: p */
    public void mo33089p(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: q */
    public void mo33088q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: r */
    public void mo33087r(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: s */
    public void mo33086s(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: t */
    public void mo33085t(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: u */
    public void mo33084u(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: v */
    public void mo33083v(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: w */
    public void mo33082w(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: x */
    public void mo33081x(String str, Object... objArr) {
    }

    /* renamed from: c */
    static /* synthetic */ int m35467c(CustomVideoListPlayView customVideoListPlayView) {
        int i = customVideoListPlayView.f37103q;
        customVideoListPlayView.f37103q = i - 1;
        return i;
    }

    /* renamed from: e */
    static /* synthetic */ int m35463e(CustomVideoListPlayView customVideoListPlayView) {
        int i = customVideoListPlayView.f37104r;
        customVideoListPlayView.f37104r = i - 1;
        return i;
    }

    public CustomVideoListPlayView(Context context) {
        super(context);
        this.f37096i = context;
        m35464e();
    }

    public CustomVideoListPlayView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f37096i = context;
        m35464e();
    }

    /* renamed from: e */
    private void m35464e() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.layout_video_list_play, (ViewGroup) this, true);
        this.f37088a = (VideoPlayer) findViewById(C8607R.C8610id.video_player);
        this.f37089b = (RelativeLayout) findViewById(C8607R.C8610id.rl_video_ad);
        this.f37090c = (ImageView) findViewById(C8607R.C8610id.img_video_ad);
        this.f37091d = (TextView) findViewById(C8607R.C8610id.tv_jump_ad);
        this.f37092e = (TextView) findViewById(C8607R.C8610id.tv_ad_count_down);
        this.f37093f = (TextView) findViewById(C8607R.C8610id.tv_ad_detail);
        this.f37097k = false;
    }

    /* renamed from: b */
    private void m35472b(final Context context, CommunityBean communityBean, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        C8930b.m41333c(imageView, communityBean.getCover().get(0).toString());
        if (imageView.getParent() != null) {
            ((ViewGroup) imageView.getParent()).removeView(imageView);
        }
        this.f37088a.setVisibility(0);
        this.f37088a.setUp("", false, null, "");
        this.f37088a.setCoverImg(communityBean.getCover().get(0).toString());
        boolean z = true;
        new C11633a().setIsTouchWiget(false).setThumbImageView(imageView).setUrl("").setVideoTitle(communityBean.getMovName()).setSetUpLazy(true).setCacheWithPlay(true).setRotateViewAuto(false).setLockLand(true).setPlayTag(f37087j).setShowFullAnimation(false).setNeedLockFull(true).setFullHideStatusBar(true).setPlayPosition(i).setVideoAllCallBack(this).build((StandardGSYVideoPlayer) this.f37088a);
        this.f37088a.setMovId(communityBean.getId());
        this.f37088a.setMovName(communityBean.getMovName());
        this.f37088a.getBackButton().setVisibility(8);
        this.f37088a.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C10624ag.m36660a("ZZZQQQQ", "getFullscreenButton1");
                if (CustomVideoListPlayView.this.f37088a.getCurrentPlayer().isIfCurrentIsFullscreen()) {
                    C10624ag.m36660a("ZZZQQQQ", "getFullscreenButton2");
                    CustomVideoListPlayView.this.f37088a.getCurrentPlayer().onBackFullscreen();
                    return;
                }
                CustomVideoListPlayView.this.f37088a.startWindowFullscreen(context, true, true);
            }
        });
        this.f37088a.setVideoTvListener(new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.12
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CustomVideoListPlayView.this.m35468c();
            }
        });
        this.f37088a.setVideoVipFlagState(communityBean.getVipFlag());
        VideoPlayer videoPlayer = this.f37088a;
        if (communityBean.getType() != 9) {
            z = false;
        }
        videoPlayer.setNoneVipViewingTimeForShortVideo(z);
        this.f37088a.m35757s();
        this.f37088a.setLikePageInit();
        this.f37088a.setIsLikePage();
        C10624ag.m36660a("ZZZQQQ", "videoPlayer.setPlayPosition=" + i);
        this.f37088a.setPlayPosition(i);
    }

    public void setVideoDate(Context context, MovBean movBean, int i, boolean z) {
        if (movBean != null) {
            this.f37100n = new CommunityBean();
            this.f37100n.setId(z ? movBean.getMovId() : movBean.getId());
            this.f37100n.setMovName(movBean.getMovName());
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(movBean.getCover());
            this.f37100n.setCover(arrayList);
            this.f37100n.setVipFlag(movBean.getVipFlag());
            this.f37100n.setIsHot(movBean.getIsHot());
            this.f37100n.setIsLimit(movBean.getIsLimit());
            this.f37100n.setIsOriginal(movBean.getIsOriginal());
            this.f37100n.setOrignalPrice(movBean.getOrignalPrice());
            this.f37100n.setVipPrice(movBean.getVipPrice());
            int i2 = 0;
            int resourceType = movBean.getResourceType();
            if (resourceType == 0 || resourceType == 1) {
                i2 = 8;
            } else if (resourceType == 2) {
                i2 = 2;
            } else if (resourceType == 3) {
                i2 = 9;
            }
            this.f37100n.setResourceType(i2);
            this.f37100n.setAddress(movBean.getAddress());
            CommunityBean.MovSizeBean movSizeBean = new CommunityBean.MovSizeBean();
            if (movBean.getMovSize() != null) {
                if (!TextUtils.isEmpty(movBean.getMovSize().get_$240P())) {
                    movSizeBean.set_$240P(movBean.getMovSize().get_$240P());
                }
                if (!TextUtils.isEmpty(movBean.getMovSize().get_$360P())) {
                    movSizeBean.set_$240P(movBean.getMovSize().get_$360P());
                }
                if (!TextUtils.isEmpty(movBean.getMovSize().get_$480P())) {
                    movSizeBean.set_$240P(movBean.getMovSize().get_$480P());
                }
                if (!TextUtils.isEmpty(movBean.getMovSize().get_$720P())) {
                    movSizeBean.set_$240P(movBean.getMovSize().get_$720P());
                }
                if (!TextUtils.isEmpty(movBean.getMovSize().get_$1080P())) {
                    movSizeBean.set_$240P(movBean.getMovSize().get_$1080P());
                }
            }
            this.f37100n.setMovSize(movSizeBean);
            this.f37101o = i;
            this.f37097k = z;
            m35472b(this.f37096i, this.f37100n, this.f37101o);
        }
    }

    public void setVideoDate(Context context, CommunityBean communityBean, int i, boolean z) {
        if (communityBean != null) {
            this.f37100n = communityBean;
            this.f37101o = i;
            this.f37097k = z;
            m35472b(this.f37096i, this.f37100n, this.f37101o);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11651h
    /* renamed from: d */
    public void mo33101d(String str, Object... objArr) {
        if (this.f37088a != null) {
            C10624ag.m36660a("ZQQQZZZZ", "触发播放标示");
            this.f37088a.setHadPlay(true);
        }
    }

    /* renamed from: a */
    public void m35495a(int i) {
        if (this.f37100n != null) {
            if (this.f37101o != i) {
                this.f37101o = i;
            }
            VideoPlayer videoPlayer = this.f37088a;
            if (videoPlayer != null) {
                videoPlayer.m35757s();
                this.f37088a.m35747x();
                this.f37088a.setIsReseatPlayerState(false);
                this.f37088a.m35747x();
                this.f37088a.setIsReseatPlayerState(false);
                UserInfoBean l = C10633an.m36595a().m36558l();
                this.f37099m = C10606a.m36737a(5);
                if (this.f37099m == null || l == null || l.getIsExpired() == 1) {
                    C10624ag.m36660a("TCTT", "initMovAd没有广告");
                    this.f37089b.setVisibility(8);
                    this.f37088a.getCurrentPlayer().setStartAfterPrepared(true);
                    m35482a(this.f37088a, this.f37100n, this.f37089b, this.f37090c, this.f37096i);
                    return;
                }
                C10624ag.m36660a("TCTT", "initMovAd有广告");
                ImageView imageView = this.f37090c;
                C8930b.m41339a(imageView, C8915i.m41417a(1002) + this.f37099m.getThumbnail(), (RequestOptions) null, new RequestListener() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.13
                    @Override // com.bumptech.glide.request.RequestListener
                    public boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target target, boolean z) {
                        return false;
                    }

                    @Override // com.bumptech.glide.request.RequestListener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
                        C10633an.m36595a().m36584a(C8911g.f29053an, C10633an.m36595a().m36576b(C8911g.f29053an, 0) + 1);
                        return false;
                    }
                });
                int adShowTime = this.f37099m.getAdShowTime();
                this.f37104r = this.f37099m.getAdSkipTime();
                if (this.f37099m.getAdSkipTime() == 0) {
                    C10624ag.m36660a("TCTT", "触发跳过广告，mCurrentAdBean.getAdSkipTime()=" + this.f37099m.getAdSkipTime());
                    this.f37091d.setVisibility(8);
                }
                C10624ag.m36660a("TCTT", "触发没有跳过广告，mCurrentAdBean.getAdSkipTime()=" + this.f37099m.getAdSkipTime());
                this.f37089b.setVisibility(0);
                this.f37088a.getCurrentPlayer().setStartAfterPrepared(false);
                m35486a(this.f37088a, this.f37096i, adShowTime, this.f37092e);
                m35482a(this.f37088a, this.f37100n, this.f37089b, this.f37090c, this.f37096i);
            }
        }
    }

    /* renamed from: a */
    public void m35482a(final VideoPlayer videoPlayer, CommunityBean communityBean, RelativeLayout relativeLayout, ImageView imageView, Context context) {
        this.f37094g = false;
        this.f37095h = false;
        int playPosition = videoPlayer.getPlayPosition();
        C10624ag.m36660a("ZZZZZQQQQ", "pos=" + playPosition + ",mCurrentPlayerPosition=" + this.f37101o);
        if (this.f37101o == playPosition) {
            String b = C10633an.m36595a().m36575b(C8911g.f29064ay, "");
            if (TextUtils.isEmpty(b) || videoPlayer.getIsReseatPlayerState() || C10633an.m36595a().m36568e(C8911g.f29018aA)) {
                C10624ag.m36660a("TCT", "适配器直接播放正片");
                videoPlayer.onAutoCompletion();
                videoPlayer.m35767n();
                videoPlayer.m35845a(false);
                videoPlayer.m35745y();
                if (!TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29065az))) {
                    videoPlayer.setWaterMarkUrl(C10633an.m36595a().m36566f(C8911g.f29065az));
                }
            } else {
                final C4462i[] iVarArr = {C10820a.m35685b(this.f37096i)};
                videoPlayer.setADEndPlayerVideo(new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.14
                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                    public void refreshAction(Object obj) {
                        C4462i[] iVarArr2 = iVarArr;
                        if (iVarArr2[0] != null) {
                            iVarArr2[0] = C10820a.m35685b(CustomVideoListPlayView.this.f37096i);
                            iVarArr[0].m55683a(C10820a.m35686b());
                        }
                        videoPlayer.getCurrentPlayer().setStartAfterPrepared(true);
                        videoPlayer.m35767n();
                        videoPlayer.m35745y();
                        videoPlayer.m35845a(false);
                        if (!TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29065az))) {
                            videoPlayer.setWaterMarkUrl(C10633an.m36595a().m36566f(C8911g.f29065az));
                        }
                    }
                });
                int a = C10700h.m36195a().m36194a(C10700h.m36195a().m36189a(b));
                String str = C8915i.m41417a(a) + b;
                C10624ag.m36660a("TCT", "change1适配器直接播放片头,testProxyUrl=" + str);
                iVarArr[0].m55682a(C10820a.m35686b(), str);
                C10820a.m35686b().m35687a(iVarArr[0]);
                videoPlayer.setUp(iVarArr[0].m55678a(str), false, "");
                videoPlayer.m35845a(true);
                videoPlayer.m35745y();
            }
        }
        m35483a(videoPlayer, communityBean, context);
        setVideoListener(communityBean, context);
    }

    /* renamed from: a */
    public void m35486a(VideoPlayer videoPlayer, Context context, int i, TextView textView) {
        this.f37103q = i;
        textView.setText(this.f37103q + " S");
        m35487a(videoPlayer, context);
    }

    /* renamed from: a */
    private void m35487a(final VideoPlayer videoPlayer, final Context context) {
        this.f37098l.m17132a();
        this.f37098l.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.15
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                TextView textView = CustomVideoListPlayView.this.f37092e;
                textView.setText(CustomVideoListPlayView.this.f37103q + " S");
                if (CustomVideoListPlayView.this.f37103q <= 0) {
                    CustomVideoListPlayView.this.m35462f();
                    CustomVideoListPlayView.this.m35489a(videoPlayer);
                }
                if (CustomVideoListPlayView.this.f37103q > 0) {
                    CustomVideoListPlayView.m35467c(CustomVideoListPlayView.this);
                }
                if (CustomVideoListPlayView.this.f37104r <= 0) {
                    CustomVideoListPlayView.this.f37091d.setText(context.getResources().getString(C8607R.string.skip_ad));
                } else {
                    TextView textView2 = CustomVideoListPlayView.this.f37091d;
                    textView2.setText(context.getResources().getString(C8607R.string.skip_ad) + " (" + CustomVideoListPlayView.this.f37104r + ")");
                }
                if (CustomVideoListPlayView.this.f37104r > 0) {
                    CustomVideoListPlayView.m35463e(CustomVideoListPlayView.this);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m35462f() {
        C17788a aVar = this.f37098l;
        if (aVar != null) {
            aVar.m17132a();
            this.f37103q = -5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35489a(VideoPlayer videoPlayer) {
        this.f37089b.setVisibility(8);
        videoPlayer.getCurrentPlayer().setStartAfterPrepared(true);
        videoPlayer.m35745y();
    }

    public void setVideoListener(final CommunityBean communityBean, final Context context) {
        this.f37088a.setUpdateUserInfoListener(new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.16
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                PromoteActivity.m38495a(context);
            }
        });
        this.f37088a.setErrorStateListener(new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.17
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C10624ag.m36660a("ZZZZZQQQQ", "在播放片头时就触发播放器的播放失败回调，直接隐藏片头播放器，播放正片");
            }
        });
        this.f37088a.setRequestMovBorwse(new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.18
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                C10624ag.m36660a("ZZZZZQQQQ", "setRequestMovBorwse,0");
                CustomVideoListPlayView customVideoListPlayView = CustomVideoListPlayView.this;
                customVideoListPlayView.m35488a(customVideoListPlayView.f37088a, communityBean.getId());
                CustomVideoListPlayView.this.f37088a.m35747x();
                CustomVideoListPlayView.this.f37088a.m35921D();
                CustomVideoListPlayView customVideoListPlayView2 = CustomVideoListPlayView.this;
                customVideoListPlayView2.m35483a(customVideoListPlayView2.f37088a, communityBean, context);
            }
        });
        this.f37088a.setHotVideoListener(new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.19
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CustomVideoListPlayView.this.f37094g = true;
                C10624ag.m36660a("ZZZZZQQQQ", "mHotVideoListener6");
                CommunityBean communityBean2 = communityBean;
                if (communityBean2 == null) {
                    return;
                }
                if (communityBean2.getIsLimit() == 1) {
                    C10537c.m36866b(context, communityBean);
                } else if (communityBean.getIsHot() == 1) {
                    C10537c.m36878a(context, communityBean);
                }
            }
        });
        this.f37088a.setFreeVideoSharedListener(new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.2
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                CustomVideoListPlayView customVideoListPlayView = CustomVideoListPlayView.this;
                customVideoListPlayView.f37095h = true;
                if (communityBean != null) {
                    C10537c.m36861c(customVideoListPlayView.f37096i, communityBean);
                }
            }
        });
        this.f37091d.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a(C9025c.C9026a.f29735a, C9025c.C9026a.f29736b, C9025c.C9026a.f29743i);
                if (CustomVideoListPlayView.this.f37104r <= 0) {
                    CustomVideoListPlayView.this.m35462f();
                    CustomVideoListPlayView customVideoListPlayView = CustomVideoListPlayView.this;
                    customVideoListPlayView.m35489a(customVideoListPlayView.f37088a);
                }
            }
        });
        this.f37090c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustomVideoListPlayView.this.m35493a(context);
            }
        });
        this.f37093f.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustomVideoListPlayView.this.m35493a(context);
            }
        });
        this.f37088a.setFeedbackListener(new AbstractC10557i() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.6
            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35460a(Object obj) {
            }

            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35459a(Object obj, Object obj2) {
                C10624ag.m36660a("ZZZZTTTT", "0没有反馈？");
                if (obj == null || obj2 == null) {
                    C10624ag.m36660a("ZZZZTTTT", "1没有反馈？");
                    return;
                }
                C10624ag.m36660a("ZZZZTTTT", "2没有反馈？");
                final int intValue = ((Integer) obj).intValue();
                final String str = (String) obj2;
                C10987aa.m35112a((Activity) CustomVideoListPlayView.this.f37096i, new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.6.1
                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                    public void refreshAction(Object obj3) {
                        if (obj3 != null) {
                            C8949d a = C8940b.m41306a(C8915i.f29171an, String.class).m41250a("os", C10680c.m36283k()).m41250a("net_info", C10680c.m36336a(CustomVideoListPlayView.this.f37096i)).m41250a(C16398a.f51310e, CustomVideoListPlayView.this.f37096i.getString(C8607R.string.unable_to_player)).m41250a("equi_company", C10680c.m36285j()).m41250a("equi_model", C10680c.m36287i()).m41250a("browId", str);
                            a.m41250a("movId", intValue + "").m41248b().m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.6.1.1
                                @Override // com.one.cucumber.net.net2.RequestCallback
                                public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                                    if (!TextUtils.isEmpty(baseModel2.msg)) {
                                        C10650ay.m36464b(baseModel2.msg, 1);
                                    }
                                }

                                @Override // com.one.cucumber.net.net2.RequestCallback
                                public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                                    super.onFail(baseModel2, th);
                                    if (!TextUtils.isEmpty(baseModel2.msg)) {
                                        C10650ay.m36464b(baseModel2.msg, 1);
                                    }
                                }

                                @Override // com.one.cucumber.net.net2.RequestCallback
                                public void onFinish() {
                                    super.onFinish();
                                }
                            });
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35493a(Context context) {
        if (this.f37099m != null) {
            m35462f();
            if (this.f37103q < 1) {
                this.f37103q = 2;
            }
            this.f37089b.setVisibility(0);
            m35491a(this.f37099m, context);
        }
    }

    /* renamed from: a */
    public void m35475a(String str, Context context) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setFlags(C16398a.f51297ad);
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.getMessage();
        }
    }

    /* renamed from: a */
    public void m35491a(ADBean aDBean, Context context) {
        C10606a.m36735a(context, aDBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35488a(VideoPlayer videoPlayer, int i) {
        m35471b(videoPlayer, i);
        this.f37094g = false;
        this.f37095h = false;
    }

    /* renamed from: b */
    private void m35471b(VideoPlayer videoPlayer, int i) {
        if (this.f37102p == null) {
            this.f37102p = C21620x.getDb(C8614a.f27783c);
        }
        PayMovieLengthInfo payMovieLengthInfo = new PayMovieLengthInfo();
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null) {
            if (l != null) {
                payMovieLengthInfo.setUserId(l.getUserId());
            }
            if (i > 0) {
                payMovieLengthInfo.setMovieId(i);
            }
            payMovieLengthInfo.setLocal(false);
            if (!(videoPlayer == null || videoPlayer.getCurrentPlayer().getCurrentProgressBar() == null)) {
                int progress = videoPlayer.getCurrentPlayer().getCurrentProgressBar().getProgress();
                if (videoPlayer.getCurrentPlayer().getCurrentProgressBar().getProgress() != 100) {
                    payMovieLengthInfo.setPercent("观看至" + progress + "%");
                } else {
                    payMovieLengthInfo.setPercent("已看完");
                }
            }
            C10712p.m36122a(payMovieLengthInfo);
        }
    }

    /* renamed from: a */
    public void m35483a(final VideoPlayer videoPlayer, final CommunityBean communityBean, final Context context) {
        C8940b.m41306a(C8915i.f29105A, VideoDetail.class).m41250a("movId", Integer.valueOf(communityBean.getId())).m41250a("version", C17318i.f55063l).m41253a(new RequestCallback<VideoDetail>() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<VideoDetail> baseModel2, boolean z) {
                if (baseModel2.dataList != null && baseModel2.dataList.size() != 0) {
                    final VideoDetail videoDetail = baseModel2.dataList.get(0);
                    C10633an.m36595a().m36584a(C8911g.f29060au, 0);
                    videoPlayer.setVideoDetail(videoDetail);
                    videoPlayer.setBrowId(videoDetail.getBrowId());
                    UserInfoBean l = C10633an.m36595a().m36558l();
                    videoPlayer.setPayShowMovListener(new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.7.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                            if (C10537c.m36872a(context, false)) {
                                CustomVideoListPlayView.this.m35490a(communityBean, context, videoDetail.getVipPrice(), videoDetail.getOrignalPrice());
                            } else {
                                C3607a.m59693a(LoginActivity.class);
                            }
                        }
                    });
                    try {
                        CustomVideoListPlayView.this.m35481a(videoPlayer, videoDetail);
                        C10833i.m35643a().m35641a(videoPlayer, videoDetail, l);
                    } catch (PlayPermissionNotInitException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: a */
    public void m35481a(VideoPlayer videoPlayer, VideoDetail videoDetail) {
        int a = C10700h.m36195a().m36192a(videoDetail.getAddress());
        m35485a(videoPlayer, (Context) null, videoDetail.getAddress(), C10632am.m36596a(C8915i.m41412c(a), C8915i.m41414b(a)));
        videoPlayer.onAutoCompletion();
        videoPlayer.m35767n();
        videoPlayer.m35845a(false);
        videoPlayer.m35745y();
        if (!TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29065az))) {
            videoPlayer.setWaterMarkUrl(C10633an.m36595a().m36566f(C8911g.f29065az));
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m35484a(VideoPlayer videoPlayer, Context context, CommunityBean communityBean) {
        String str;
        int a = C10700h.m36195a().m36192a(communityBean.getAddress());
        String a2 = C10632am.m36596a(C8915i.m41412c(a), C8915i.m41414b(a));
        C10624ag.m36660a("TCT", "Small根据域名获取的domain===========" + a2);
        m35485a(videoPlayer, context, communityBean.getAddress(), a2);
        if (communityBean.getMovSize() != null) {
            if (!TextUtils.isEmpty(communityBean.getMovSize().get_$360P())) {
                str = communityBean.getMovSize().get_$360P();
            } else if (!TextUtils.isEmpty(communityBean.getMovSize().get_$480P())) {
                str = communityBean.getMovSize().get_$480P();
            } else if (!TextUtils.isEmpty(communityBean.getMovSize().get_$720P())) {
                str = communityBean.getMovSize().get_$720P();
            } else {
                str = !TextUtils.isEmpty(communityBean.getMovSize().get_$240P()) ? communityBean.getMovSize().get_$240P() : "";
            }
            videoPlayer.setNetData(str);
        }
    }

    /* renamed from: a */
    public List<SwitchVideoModel> m35485a(VideoPlayer videoPlayer, Context context, AddressBean addressBean, String str) {
        ArrayList<SwitchVideoModel> switchVideoModelList = SwitchVideoModel.getSwitchVideoModelList(addressBean, str);
        if (switchVideoModelList.size() == 0) {
            return null;
        }
        videoPlayer.setClarity(switchVideoModelList, C10676ba.m36374a(switchVideoModelList, addressBean, C10633an.m36595a().m36560j()));
        return switchVideoModelList;
    }

    /* renamed from: a */
    public void m35490a(final CommunityBean communityBean, final Context context, final int i, final int i2) {
        final int id = communityBean.getId();
        C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.8
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                    C11084p.m34772a((Activity) context, baseModel2.dataList.get(0), id, communityBean.getMovName(), communityBean.getResourceType(), i, i2, new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.8.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                            CustomVideoListPlayView.this.m35492a(context, communityBean, id);
                        }
                    }, new AbstractC10556h() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.8.2
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                        }
                    }, true);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36464b(baseModel2.msg, 1);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: a */
    public void m35492a(final Context context, final CommunityBean communityBean, int i) {
        C8940b.m41306a(C8915i.f29326dj, String.class).m41250a("movId", Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.9
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
                if (CustomVideoListPlayView.this.f37088a != null) {
                    CustomVideoListPlayView customVideoListPlayView = CustomVideoListPlayView.this;
                    customVideoListPlayView.m35488a(customVideoListPlayView.f37088a, communityBean.getId());
                    CustomVideoListPlayView.this.f37088a.m35747x();
                    CustomVideoListPlayView.this.f37088a.m35921D();
                    CustomVideoListPlayView customVideoListPlayView2 = CustomVideoListPlayView.this;
                    customVideoListPlayView2.m35483a(customVideoListPlayView2.f37088a, communityBean, context);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: a */
    public void m35496a() {
        m35462f();
        VideoPlayer videoPlayer = this.f37088a;
        if (videoPlayer != null) {
            videoPlayer.release();
            this.f37088a.setLikePageInit();
        }
        RelativeLayout relativeLayout = this.f37089b;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    public VideoPlayer getVideoPlayer() {
        return this.f37088a;
    }

    /* renamed from: b */
    public void m35473b() {
        VideoPlayer videoPlayer = this.f37088a;
        if (videoPlayer != null) {
            videoPlayer.onBackFullscreen();
        }
    }

    /* renamed from: c */
    public void m35468c() {
        final C11019c cVar;
        Context context = this.f37096i;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            if (this.f37088a.isIfCurrentIsFullscreen()) {
                cVar = new C11019c(activity, DensityUtil.dip2px(274.0f));
                cVar.m35009a(C8607R.C8611layout.view_show_share_device_full_screen);
            } else {
                cVar = new C11019c(activity);
                cVar.m35009a(C8607R.C8611layout.view_show_share_device);
            }
            cVar.m35002b(C8607R.C8610id.iv_cancle).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CustomVideoListPlayView$Cns0_N4dAFAzhgjvjGPCgWEbyFU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C11019c.this.dismiss();
                }
            });
            ListView listView = (ListView) cVar.m35002b(C8607R.C8610id.list_view);
            final List<C16609c> e = C16598b.m22283a().m22265e();
            listView.setAdapter((ListAdapter) new BaseAdapter() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.10
                @Override // android.widget.Adapter
                public Object getItem(int i) {
                    return null;
                }

                @Override // android.widget.Adapter
                public long getItemId(int i) {
                    return 0L;
                }

                @Override // android.widget.Adapter
                public int getCount() {
                    return e.size();
                }

                @Override // android.widget.Adapter
                public View getView(int i, View view, ViewGroup viewGroup) {
                    if (view == null) {
                        view = LayoutInflater.from(CustomVideoListPlayView.this.getContext()).inflate(C8607R.C8611layout.item_share_tv_info, viewGroup, false);
                    }
                    ImageView imageView = (ImageView) view.findViewById(C8607R.C8610id.iv_icon);
                    TextView textView = (TextView) view.findViewById(C8607R.C8610id.tv_name);
                    if (CustomVideoListPlayView.this.f37088a.isIfCurrentIsFullscreen()) {
                        imageView.setImageResource(C8607R.C8609drawable.tv_white);
                        textView.setTextColor(-1);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.f27760tv);
                    }
                    textView.setText(((C16609c) e.get(i)).m22230a());
                    return view;
                }
            });
            listView.setOnItemClickListener(new C1088711(e, cVar));
            if (this.f37088a.isIfCurrentIsFullscreen()) {
                cVar.showAtLocation(this.f37088a, 5, 0, 0);
            } else {
                cVar.m35004a(this.f37088a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.widget.CustomVideoListPlayView$11 */
    /* loaded from: classes4.dex */
    public class C1088711 implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        final /* synthetic */ List f37109a;

        /* renamed from: b */
        final /* synthetic */ C11019c f37110b;

        C1088711(List list, C11019c cVar) {
            this.f37109a = list;
            this.f37110b = cVar;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C16609c cVar = (C16609c) this.f37109a.get(i);
            C16598b.m22283a().m22279a(((C16609c) this.f37109a.get(i)).m22225c());
            C16598b.m22283a().m22277a(CustomVideoListPlayView.this.f37088a.f36582Q, CustomVideoListPlayView.this.f37088a.getCurrentPositionWhenPlaying(), new C108881());
        }

        /* renamed from: com.one.cucumber.widget.CustomVideoListPlayView$11$1 */
        /* loaded from: classes4.dex */
        class C108881 implements C16598b.AbstractC16606b {
            C108881() {
            }

            @Override // com.wilbur.clingdemo.C16598b.AbstractC16606b
            /* renamed from: a */
            public void mo22244a() {
                CustomVideoListPlayView.this.f37088a.post(new Runnable() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.11.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C1088711.this.f37110b.dismiss();
                        CustomVideoListPlayView.this.f37088a.setShareUI(new VideoPlayer.AbstractC10808b() { // from class: com.one.cucumber.widget.CustomVideoListPlayView.11.1.1.1
                            @Override // com.one.cucumber.video.VideoPlayer.AbstractC10808b
                            /* renamed from: a */
                            public void mo35461a() {
                                CustomVideoListPlayView.this.m35468c();
                            }
                        });
                    }
                });
            }

            @Override // com.wilbur.clingdemo.C16598b.AbstractC16606b
            /* renamed from: b */
            public void mo22238b() {
                CustomVideoListPlayView.this.f37088a.m35793d();
            }

            @Override // com.wilbur.clingdemo.C16598b.AbstractC16606b
            /* renamed from: c */
            public void mo22235c() {
                CustomVideoListPlayView.this.f37088a.m35793d();
            }
        }
    }

    /* renamed from: d */
    public void m35466d() {
        try {
            m35487a(this.f37088a, getContext());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
