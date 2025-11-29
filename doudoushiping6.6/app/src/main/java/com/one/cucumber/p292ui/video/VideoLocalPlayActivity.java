package com.one.cucumber.p292ui.video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.danikula.videocache.C4462i;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.download.PayMovieLengthInfo;
import com.one.cucumber.entity.event.ShareEvent;
import com.one.cucumber.p292ui.video.C10534b;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.video.VideoPlayer;
import com.one.cucumber.video.p303c.C10820a;
import com.one.cucumber.widget.C11019c;
import com.shuyu.gsyvideoplayer.C11665e;
import com.shuyu.gsyvideoplayer.p322a.C11633a;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11647d;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.wilbur.clingdemo.C16598b;
import com.wilbur.clingdemo.p437b.C16609c;
import de.greenrobot.event.EventBus;
import java.io.File;
import java.util.List;
import org.xutils.common.util.DensityUtil;

/* renamed from: com.one.cucumber.ui.video.VideoLocalPlayActivity */
/* loaded from: classes4.dex */
public class VideoLocalPlayActivity extends BaseActivity {

    /* renamed from: b */
    private static int f35380b = 1;

    /* renamed from: c */
    private static int f35381c = 2;

    /* renamed from: d */
    private static String f35382d = "param_url";

    /* renamed from: e */
    private static String f35383e = "param_name";

    /* renamed from: f */
    private static String f35384f = "param_key";

    /* renamed from: g */
    private static String f35385g = "param_movid";

    /* renamed from: h */
    private static String f35386h = "param_mode";

    /* renamed from: i */
    private static String f35387i = "param_is_square_video";

    /* renamed from: a */
    protected OrientationUtils f35388a;

    /* renamed from: j */
    private int f35389j;

    /* renamed from: k */
    private boolean f35390k;

    /* renamed from: l */
    private VideoPlayer f35391l;

    /* renamed from: m */
    private String f35392m;

    /* renamed from: n */
    private String f35393n;

    /* renamed from: o */
    private long f35394o;

    /* renamed from: p */
    private int f35395p;

    /* renamed from: q */
    private boolean f35396q;

    /* renamed from: r */
    private SeekBar f35397r;

    /* renamed from: s */
    private C4462i f35398s;

    /* renamed from: t */
    private C10534b f35399t;

    /* renamed from: u */
    private boolean f35400u;

    /* renamed from: a */
    public static void m37197a(Context context, String str, long j, String str2, int i, boolean z) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString(f35382d, str);
        bundle.putString(f35383e, str2);
        bundle.putLong(f35384f, j);
        bundle.putInt(f35385g, i);
        bundle.putInt(f35386h, f35380b);
        bundle.putBoolean(f35387i, z);
        intent.putExtras(bundle);
        intent.setClass(context, VideoLocalPlayActivity.class);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m37198a(Context context, String str) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString(f35382d, str);
        bundle.putInt(f35386h, f35381c);
        intent.putExtras(bundle);
        intent.setClass(context, VideoLocalPlayActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            finish();
            return;
        }
        this.f35389j = extras.getInt(f35386h, f35380b);
        this.f35390k = extras.getBoolean(f35387i, false);
        this.f35392m = extras.getString(f35382d);
        if (this.f35389j == f35380b) {
            this.f35395p = extras.getInt(f35385g);
            this.f35393n = extras.getString(f35383e);
            this.f35394o = extras.getLong(f35384f);
        }
        setRequestedOrientation(1);
        getWindow().setFlags(1024, 1024);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f35399t = new C10534b(this);
        this.f35399t.m36896a();
        this.f35399t.setOnAudioFocusChangeListener(new C10534b.AbstractC10535a() { // from class: com.one.cucumber.ui.video.VideoLocalPlayActivity.1
            @Override // com.one.cucumber.p292ui.video.C10534b.AbstractC10535a
            /* renamed from: a */
            public void mo36893a(int i) {
                C10624ag.m36660a("focusChange", "focusChange=" + i);
            }
        });
        m37188d();
        C16598b.m22283a().m22281a(BaseApplication.application(), new Handler());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    /* renamed from: a */
    public C11633a m37199a() {
        return new C11633a().setUrl(this.f35389j == f35380b ? "" : this.f35392m).setCacheWithPlay(false).setVideoTitle(this.f35393n, this.f35389j == f35380b).setIsTouchWiget(true).setRotateViewAuto(false).setRotateWithSystem(false).setLockLand(false).setShowFullAnimation(false).setFullHideStatusBar(false).setNeedLockFull(true);
    }

    public void onEventMainThread(ShareEvent shareEvent) {
        C10537c.m36884a(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f35391l.getCurrentPlayer().isPlaying()) {
            this.f35391l.getCurrentPlayer().onVideoPause();
            this.f35400u = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f35400u) {
            ((ImageView) this.f35391l.getCurrentPlayer().getStartButton()).callOnClick();
            this.f35400u = false;
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f35397r.getProgress() != 100) {
            C10633an.m36595a().m36583a(C10633an.f36130b, (this.f35397r.getProgress() * this.f35391l.getDuration()) / 100);
        } else {
            C10633an.m36595a().m36583a(C10633an.f36130b, 0L);
        }
        if (this.f35389j == f35380b) {
            C10633an.m36595a().m36584a(C10633an.f36129a, this.f35395p);
            m37194a(this.f35391l, this.f35395p);
        }
        this.f35391l.setVideoAllCallBack(null);
        C11665e.m33025b();
        super.onBackPressed();
    }

    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f35399t.m36894b();
        EventBus.getDefault().unregister(this);
        C16598b.m22283a().m22267d();
    }

    /* renamed from: a */
    private void m37194a(VideoPlayer videoPlayer, int i) {
        PayMovieLengthInfo payMovieLengthInfo = new PayMovieLengthInfo();
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null) {
            payMovieLengthInfo.setUserId(l.getUserId());
        }
        if (i > 0) {
            payMovieLengthInfo.setMovieId(i);
        }
        payMovieLengthInfo.setLocal(true);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37190c() {
        if (this.f35395p == C10633an.m36595a().m36577b(C10633an.f36129a)) {
            final long[] jArr = {0};
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.VideoLocalPlayActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    jArr[0] = C10633an.m36595a().m36572c(C10633an.f36130b);
                    long[] jArr2 = jArr;
                    if (jArr2[0] <= 10) {
                        jArr2[0] = 10;
                    }
                    VideoLocalPlayActivity.this.f35391l.seekTo(jArr[0]);
                    C10633an.m36595a().m36584a(C10633an.f36129a, -1);
                }
            }, 500L);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_video_local_play;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35391l = (VideoPlayer) findViewById(C8607R.C8610id.video_player);
    }

    /* renamed from: d */
    private void m37188d() {
        C10624ag.m36660a("TCT", "时间10");
        this.f35388a = new OrientationUtils(this, this.f35391l);
        this.f35388a.setEnable(false);
        if (this.f35388a.getIsLand() != 1) {
            this.f35388a.resolveByClick();
        }
        m37199a().build((StandardGSYVideoPlayer) this.f35391l);
        this.f35391l = (VideoPlayer) this.f35391l.startWindowFullscreen(this.mContext, true, true);
        this.f35391l.m35779h();
        this.f35391l.setSquareVideo(this.f35390k);
        if (this.f35390k) {
            this.f35391l.setSquareVideoHideDownload(true);
        }
        this.f35391l.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.VideoLocalPlayActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoLocalPlayActivity.this.onBackPressed();
            }
        });
        this.f35397r = (SeekBar) this.f35391l.findViewById(C8607R.C8610id.progress);
        C10624ag.m36660a("TCT", "时间11");
        this.f35391l.getCurrentPlayer().setGSYVideoProgressListener(new AbstractC11647d() { // from class: com.one.cucumber.ui.video.VideoLocalPlayActivity.4
            @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11647d
            /* renamed from: a */
            public void mo33104a(int i, int i2, int i3, int i4) {
                if (i3 / 1000 >= 0 && !VideoLocalPlayActivity.this.f35396q && C10712p.m36120b(VideoLocalPlayActivity.this.f35395p) == 2) {
                    VideoLocalPlayActivity.this.f35396q = true;
                    VideoLocalPlayActivity.this.m37190c();
                }
            }
        });
        this.f35391l.setLocalRestartListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoLocalPlayActivity.5
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                VideoLocalPlayActivity.this.m37186e();
            }
        });
        m37186e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m37186e() {
        if (this.f35389j == f35380b) {
            m37184f();
        } else {
            this.f35391l.m35765o();
        }
    }

    /* renamed from: f */
    private void m37184f() {
        this.f35391l.setVisibility(0);
        String str = this.f35392m;
        this.f35398s = C10820a.m35685b(getApplicationContext());
        this.f35398s.m55682a(C10820a.m35686b(), str);
        this.f35398s.f13015a.f12955a = new File(C10723w.m36016g().getAbsolutePath());
        C10820a.m35686b().m35687a(this.f35398s);
        this.f35391l.setUp(this.f35398s.m55678a(str), true, this.f35393n);
        if (!TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29065az))) {
            this.f35391l.setWaterMarkUrl(C10633an.m36595a().m36566f(C8911g.f29065az));
        }
        this.f35391l.m35765o();
        this.f35391l.setVideoTvListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.VideoLocalPlayActivity.6
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                VideoLocalPlayActivity.this.m37192b();
            }
        });
    }

    /* renamed from: b */
    public void m37192b() {
        final C11019c cVar;
        Activity activity = this.mContext instanceof Activity ? (Activity) this.mContext : null;
        if (activity != null) {
            if (this.f35391l.isIfCurrentIsFullscreen()) {
                cVar = new C11019c(activity, DensityUtil.dip2px(274.0f));
                cVar.m35009a(C8607R.C8611layout.view_show_share_device_full_screen);
            } else {
                cVar = new C11019c(activity);
                cVar.m35009a(C8607R.C8611layout.view_show_share_device);
            }
            cVar.m35002b(C8607R.C8610id.iv_cancle).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.-$$Lambda$VideoLocalPlayActivity$R2g83O4-4xKRF-RPbPGdAi6lfUI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C11019c.this.dismiss();
                }
            });
            ListView listView = (ListView) cVar.m35002b(C8607R.C8610id.list_view);
            final List<C16609c> e = C16598b.m22283a().m22265e();
            listView.setAdapter((ListAdapter) new BaseAdapter() { // from class: com.one.cucumber.ui.video.VideoLocalPlayActivity.7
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
                        view = LayoutInflater.from(VideoLocalPlayActivity.this).inflate(C8607R.C8611layout.item_share_tv_info, viewGroup, false);
                    }
                    ImageView imageView = (ImageView) view.findViewById(C8607R.C8610id.iv_icon);
                    TextView textView = (TextView) view.findViewById(C8607R.C8610id.tv_name);
                    if (VideoLocalPlayActivity.this.f35391l.isIfCurrentIsFullscreen()) {
                        imageView.setImageResource(C8607R.C8609drawable.tv_white);
                        textView.setTextColor(-1);
                    } else {
                        imageView.setImageResource(C8607R.C8609drawable.f27760tv);
                    }
                    textView.setText(((C16609c) e.get(i)).m22230a());
                    return view;
                }
            });
            listView.setOnItemClickListener(new C104338(e, cVar));
            if (this.f35391l.isIfCurrentIsFullscreen()) {
                cVar.showAtLocation(this.f35391l, 5, 0, 0);
            } else {
                cVar.m35004a(this.f35391l);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.video.VideoLocalPlayActivity$8 */
    /* loaded from: classes4.dex */
    public class C104338 implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        final /* synthetic */ List f35410a;

        /* renamed from: b */
        final /* synthetic */ C11019c f35411b;

        C104338(List list, C11019c cVar) {
            this.f35410a = list;
            this.f35411b = cVar;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C16598b.m22283a().m22279a(((C16609c) this.f35410a.get(i)).m22225c());
            C16598b.m22283a().m22277a(VideoLocalPlayActivity.this.f35391l.f36582Q, VideoLocalPlayActivity.this.f35391l.getCurrentPositionWhenPlaying(), new C104341());
        }

        /* renamed from: com.one.cucumber.ui.video.VideoLocalPlayActivity$8$1 */
        /* loaded from: classes4.dex */
        class C104341 implements C16598b.AbstractC16606b {
            C104341() {
            }

            @Override // com.wilbur.clingdemo.C16598b.AbstractC16606b
            /* renamed from: a */
            public void mo22244a() {
                VideoLocalPlayActivity.this.f35391l.post(new Runnable() { // from class: com.one.cucumber.ui.video.VideoLocalPlayActivity.8.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C104338.this.f35411b.dismiss();
                        VideoLocalPlayActivity.this.f35391l.setShareUI(new VideoPlayer.AbstractC10808b() { // from class: com.one.cucumber.ui.video.VideoLocalPlayActivity.8.1.1.1
                            @Override // com.one.cucumber.video.VideoPlayer.AbstractC10808b
                            /* renamed from: a */
                            public void mo35461a() {
                                VideoLocalPlayActivity.this.m37192b();
                            }
                        });
                    }
                });
            }

            @Override // com.wilbur.clingdemo.C16598b.AbstractC16606b
            /* renamed from: b */
            public void mo22238b() {
                VideoLocalPlayActivity.this.f35391l.m35793d();
            }

            @Override // com.wilbur.clingdemo.C16598b.AbstractC16606b
            /* renamed from: c */
            public void mo22235c() {
                VideoLocalPlayActivity.this.f35391l.m35793d();
            }
        }
    }
}
