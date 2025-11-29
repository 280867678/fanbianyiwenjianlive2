package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.p036v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.PopupWindow;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.p168a.p169a.JSON;
import com.p168a.p169a.TypeReference;
import com.p168a.p169a.p172c.Feature;
import com.pili.pldroid.player.PLOnPreparedListener;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.p426a.VideoPagerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p432g.PageRequester;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.view.recycle.AbstractC6135e;
import com.wasai.apk.view.recycle.ViewPagerLayoutManager;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class VideoPagerActivity extends BaseActivity {
    private int currentIndex;
    private int defaultIndex;
    private Handler handler = new Handler(Looper.getMainLooper());
    private ViewPagerLayoutManager mLayoutManager;
    private boolean noMoreData;
    @BindView
    SmartRefreshLayout refreshLayout;
    private PageRequester<AlbumBean> requester;
    @BindView

    /* renamed from: rv */
    RecyclerView f21617rv;
    private VideoPagerAdapter videoPagerAdapter;
    private VideoPagerAdapter.C4700a videoPagerHolder;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean isImmersionBarEnabled() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        pauseVideoView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        VideoPagerAdapter.C4700a aVar = this.videoPagerHolder;
        if (aVar != null) {
            aVar.f19730i.stopPlayback();
        }
    }

    public static void start(Context context, List<AlbumBean> list, int i, int i2, int i3) {
        Intent intent = new Intent(context, VideoPagerActivity.class);
        intent.putExtra("data", JSON.m17447a(list));
        intent.putExtra("index", i);
        intent.putExtra("queryType", i3 + "");
        intent.putExtra("page", i2);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_video_pager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setVolumeControlStream(3);
        super.onCreate(bundle);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        this.defaultIndex = getIntent().getIntExtra("index", 0);
        this.currentIndex = this.defaultIndex;
        initRecycle();
    }

    private void pauseVideoView() {
        if (this.videoPagerHolder != null && !isFinishing()) {
            this.videoPagerHolder.f19730i.pause();
            this.videoPagerHolder.f19730i.setTag(true);
            this.videoPagerHolder.f19734m.setVisibility(0);
        }
    }

    private void initRecycle() {
        this.mLayoutManager = new ViewPagerLayoutManager(this, 1);
        this.mLayoutManager.m3511a(new AbstractC6135e() { // from class: com.wasai.apk.activity.VideoPagerActivity.1
            @Override // com.wasai.apk.view.recycle.AbstractC6135e
            /* renamed from: a */
            public void mo3474a() {
                VideoPagerActivity.this.playVideo(VideoPagerActivity.this.videoPagerAdapter.m4928a(VideoPagerActivity.this.defaultIndex));
            }

            @Override // com.wasai.apk.view.recycle.AbstractC6135e
            /* renamed from: a */
            public void mo3472a(View view) {
                VideoPagerAdapter.C4700a aVar = (VideoPagerAdapter.C4700a) VideoPagerActivity.this.f21617rv.getChildViewHolder(view);
                if (aVar != null) {
                    VideoPagerActivity.this.videoPagerAdapter.m4919d(aVar);
                }
            }

            @Override // com.wasai.apk.view.recycle.AbstractC6135e
            /* renamed from: a */
            public void mo3473a(int i, boolean z) {
                Log.d("pp", "onPageSelected: " + i);
                AlbumBean a = VideoPagerActivity.this.videoPagerAdapter.m4928a(i);
                VideoPagerActivity.this.currentIndex = i;
                VideoPagerActivity.this.playVideo(a);
                boolean z2 = true;
                if ((VideoPagerActivity.this.videoPagerAdapter.getItemCount() - 1) - i > 5) {
                    z2 = false;
                }
                if (z2 && !VideoPagerActivity.this.noMoreData && !VideoPagerActivity.this.requester.m4013d()) {
                    VideoPagerActivity.this.requester.m4019b();
                }
            }
        });
        this.videoPagerAdapter = new VideoPagerAdapter(this) { // from class: com.wasai.apk.activity.VideoPagerActivity.5
            @Override // com.wasai.apk.p426a.VideoPagerAdapter
            /* renamed from: a */
            public void mo4572a() {
                VideoPagerActivity videoPagerActivity = VideoPagerActivity.this;
                videoPagerActivity.playVideo(videoPagerActivity.videoPagerAdapter.m4928a(VideoPagerActivity.this.currentIndex));
            }
        };
        List<AlbumBean> list = (List) JSON.m17441a(getIntent().getStringExtra("data"), new TypeReference<List<AlbumBean>>() { // from class: com.wasai.apk.activity.VideoPagerActivity.6
        }, new Feature[0]);
        this.videoPagerAdapter.m4923a(list, false);
        this.f21617rv.setLayoutManager(this.mLayoutManager);
        this.f21617rv.setAdapter(this.videoPagerAdapter);
        this.f21617rv.scrollToPosition(this.defaultIndex);
        this.mLayoutManager.m3514a(this.defaultIndex);
        this.refreshLayout.m6548e(false);
        this.refreshLayout.m6550d(false);
        this.refreshLayout.m6553c(false);
        this.refreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.VideoPagerActivity.7
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                iVar.mo6530d(0);
            }
        });
        this.refreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.VideoPagerActivity.8
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                if (!VideoPagerActivity.this.requester.m4013d()) {
                    VideoPagerActivity.this.requester.m4019b();
                }
            }
        });
        this.requester = new PageRequester<AlbumBean>() { // from class: com.wasai.apk.activity.VideoPagerActivity.9
            @Override // com.wasai.apk.p432g.PageRequester
            /* renamed from: a */
            public void mo4020a(List<AlbumBean> list2, boolean z) {
                if (list2 != null) {
                    VideoPagerActivity.this.videoPagerAdapter.m4923a(list2, false);
                }
            }
        };
        this.requester.m4024a(new PageRequester.C6006a() { // from class: com.wasai.apk.activity.VideoPagerActivity.10
            @Override // com.wasai.apk.p432g.PageRequester.C6006a, com.wasai.apk.p432g.PageRequester.AbstractC6007b
            /* renamed from: b */
            public void mo4008b() {
                if (VideoPagerActivity.this.refreshLayout != null) {
                    VideoPagerActivity.this.refreshLayout.mo6525m();
                }
                VideoPagerActivity.this.noMoreData = true;
            }

            @Override // com.wasai.apk.p432g.PageRequester.C6006a, com.wasai.apk.p432g.PageRequester.AbstractC6007b
            /* renamed from: c */
            public void mo4007c() {
                if (VideoPagerActivity.this.refreshLayout != null) {
                    VideoPagerActivity.this.refreshLayout.mo6524n();
                }
            }
        });
        this.requester.m4016b(ChatApi.f21805aa);
        this.requester.m4021a("queryType", getIntent().getStringExtra("queryType"));
        this.requester.m4029a(getIntent().getIntExtra("page", 1));
        if (this.defaultIndex == list.size() - 1) {
            this.requester.m4019b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void playVideo(final AlbumBean albumBean) {
        VideoPagerAdapter.C4700a aVar = null;
        this.handler.removeCallbacksAndMessages(null);
        if (this.videoPagerHolder != null) {
            this.videoPagerHolder.f19733l.setOnClickListener(null);
            this.videoPagerHolder.f19730i.stopPlayback();
        }
        String str = albumBean.t_addres_url;
        if (albumBean.canSee()) {
            int i = 0;
            while (true) {
                if (i >= this.f21617rv.getChildCount()) {
                    break;
                }
                VideoPagerAdapter.C4700a aVar2 = (VideoPagerAdapter.C4700a) this.f21617rv.getChildViewHolder(this.f21617rv.getChildAt(i));
                if (aVar2.f19735n == this.currentIndex) {
                    aVar = aVar2;
                    break;
                }
                i++;
            }
            if (aVar == null) {
                aVar = (VideoPagerAdapter.C4700a) this.f21617rv.getChildViewHolder(this.f21617rv.getChildAt(0));
            }
            this.videoPagerHolder = aVar;
            aVar.f19730i.setVideoPath(str);
            aVar.f19730i.setLooping(true);
            aVar.f19730i.start();
            aVar.f19730i.setTag(false);
            aVar.f19730i.setOnPreparedListener(new PLOnPreparedListener() { // from class: com.wasai.apk.activity.VideoPagerActivity.11
                @Override // com.pili.pldroid.player.PLOnPreparedListener
                public void onPrepared(int i2) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(300L);
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.activity.VideoPagerActivity.11.1
                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                            VideoPagerActivity.this.videoPagerHolder.f19731j.setVisibility(8);
                        }
                    });
                    VideoPagerActivity.this.videoPagerHolder.f19731j.startAnimation(alphaAnimation);
                }
            });
            aVar.f19733l.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoPagerActivity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (VideoPagerActivity.this.videoPagerHolder.f19730i.getTag() == null) {
                        VideoPagerActivity.this.playVideo(albumBean);
                    } else if (!VideoPagerActivity.this.videoPagerHolder.f19730i.isPlaying() || VideoPagerActivity.this.isPause()) {
                        VideoPagerActivity.this.videoPagerHolder.f19730i.start();
                        VideoPagerActivity.this.videoPagerHolder.f19734m.setVisibility(8);
                        VideoPagerActivity.this.videoPagerHolder.f19730i.setTag(false);
                    } else {
                        VideoPagerActivity.this.videoPagerHolder.f19730i.pause();
                        VideoPagerActivity.this.videoPagerHolder.f19734m.setVisibility(0);
                        VideoPagerActivity.this.videoPagerHolder.f19730i.setTag(true);
                    }
                }
            });
            addSeeTime(albumBean.t_id);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPause() {
        return this.videoPagerHolder.f19730i.getTag() != null && ((Boolean) this.videoPagerHolder.f19730i.getTag()).booleanValue();
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.back_iv) {
            finish();
        } else if (id == R.id.complain_iv) {
            showComplainPopup(view);
        }
    }

    private void addSeeTime(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("fileId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21795aQ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VideoPagerActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
            }
        });
    }

    private void showComplainPopup(View view) {
        View inflate = LayoutInflater.from(this).inflate(R.layout.popup_complain_layout, (ViewGroup) null, false);
        final PopupWindow popupWindow = new PopupWindow(inflate, DevicesUtil.m3873a(getApplicationContext(), 81.0f), DevicesUtil.m3873a(getApplicationContext(), 81.0f), true);
        ((TextView) inflate.findViewById(R.id.complain_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoPagerActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent(VideoPagerActivity.this.getApplicationContext(), ReportActivity.class);
                intent.putExtra("actor_id", VideoPagerActivity.this.videoPagerAdapter.m4928a(VideoPagerActivity.this.currentIndex).t_id);
                VideoPagerActivity.this.startActivity(intent);
                popupWindow.dismiss();
            }
        });
        ((TextView) inflate.findViewById(R.id.report_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.VideoPagerActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent(VideoPagerActivity.this.getApplicationContext(), ReportActivity.class);
                intent.putExtra("actor_id", VideoPagerActivity.this.videoPagerAdapter.m4928a(VideoPagerActivity.this.currentIndex).t_id);
                VideoPagerActivity.this.startActivity(intent);
                popupWindow.dismiss();
            }
        });
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchable(true);
        popupWindow.showAsDropDown(view, -123, 3);
    }
}
