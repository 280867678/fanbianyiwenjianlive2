package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.adapter.VideoCoverAdapter;
import com.blmvl.blvl.event.UpdateVideoEvent;
import com.comod.baselib.bean.VideoEditInfo;
import com.comod.baselib.list.BaseListViewAdapter;
import com.gyf.immersionbar.BarHide;
import com.luck.picture.lib.tools.ScreenUtils;
import com.slzhibo.library.ui.view.widget.luban.Checker;
import java.io.File;
import java.lang.ref.WeakReference;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.Config;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.C4327q;
import p067e.p130f.p131a.p135d.ContentUriUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ExtractFrameWorkThread;
import p067e.p130f.p131a.p135d.ExtractVideoInfoUtil;
import p067e.p130f.p131a.p135d.PictureUtils;
import p067e.p130f.p131a.p135d.ScreenUtil;
import p067e.p248k.p249a.ImmersionBar;
import org1.greenrobot.eventbus.EventBus;

/* loaded from: classes.dex */
public class SelectVideoCoverActivity extends AbsActivity implements View.OnClickListener, BaseListViewAdapter.AbstractC0888a<VideoEditInfo> {

    /* renamed from: b */
    public String f758b;

    /* renamed from: c */
    public ExtractVideoInfoUtil f759c;

    /* renamed from: d */
    public ImageView f760d;

    /* renamed from: e */
    public TextView f761e;

    /* renamed from: f */
    public ImageView f762f;

    /* renamed from: g */
    public RecyclerView f763g;

    /* renamed from: h */
    public int f764h;

    /* renamed from: i */
    public int f765i;

    /* renamed from: j */
    public String f766j;

    /* renamed from: k */
    public ExtractFrameWorkThread f767k;

    /* renamed from: m */
    public VideoCoverAdapter f769m;

    /* renamed from: l */
    public String f768l = Config.f12188i;

    /* renamed from: n */
    public boolean f770n = true;

    /* renamed from: o */
    public final HandlerC0668a f771o = new HandlerC0668a(this);

    /* renamed from: com.blmvl.blvl.activity.SelectVideoCoverActivity$a */
    /* loaded from: classes.dex */
    public class HandlerC0668a extends Handler {

        /* renamed from: a */
        public final WeakReference<SelectVideoCoverActivity> f772a;

        public HandlerC0668a(SelectVideoCoverActivity selectVideoCoverActivity) {
            this.f772a = new WeakReference<>(selectVideoCoverActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                SelectVideoCoverActivity selectVideoCoverActivity = this.f772a.get();
                if (selectVideoCoverActivity != null && message.what == 0 && selectVideoCoverActivity.f769m != null) {
                    VideoEditInfo videoEditInfo = (VideoEditInfo) message.obj;
                    selectVideoCoverActivity.f769m.addItem(videoEditInfo);
                    if (SelectVideoCoverActivity.this.f770n) {
                        ImgLoader.m9431a(SelectVideoCoverActivity.this, videoEditInfo.path, SelectVideoCoverActivity.this.f762f);
                        SelectVideoCoverActivity.this.f770n = false;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5085a(BarHide.FLAG_HIDE_STATUS_BAR);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20886G() {
        this.f760d = (ImageView) findViewById(R.id.btn_back);
        this.f761e = (TextView) findViewById(R.id.btn_confirm);
        this.f760d.setOnClickListener(this);
        this.f761e.setOnClickListener(this);
        this.f762f = (ImageView) findViewById(R.id.image_thumb);
        this.f763g = (RecyclerView) findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.f763g.setLayoutManager(linearLayoutManager);
        this.f759c = new ExtractVideoInfoUtil(this, this.f758b);
        this.f764h = this.f759c.m9091a();
        this.f765i = this.f759c.m9089c();
        int min = Math.min(ScreenUtil.m9203a(this) - DpUtil.m9101a(this, 350), this.f764h);
        int i = (this.f765i * min) / this.f764h;
        ViewGroup.LayoutParams layoutParams = this.f762f.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = min;
        this.f762f.setLayoutParams(layoutParams);
        this.f769m = new VideoCoverAdapter();
        this.f763g.setAdapter(this.f769m);
        this.f769m.setOnItemClickListener(this);
    }

    public final void initData() {
        this.f767k = new ExtractFrameWorkThread(ScreenUtils.getScreenWidth(this) / 4, DpUtil.m9101a(this, 55), this.f771o, this.f758b, this.f768l, 0L, Long.valueOf(this.f759c.m9090b()).longValue(), 15);
        this.f767k.start();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        VideoCoverAdapter videoCoverAdapter;
        int id = view.getId();
        if (id == R.id.btn_back) {
            finish();
        } else if (id == R.id.btn_confirm && (videoCoverAdapter = this.f769m) != null && videoCoverAdapter.getItem(0) != null) {
            if (TextUtils.isEmpty(this.f766j)) {
                this.f766j = ((VideoEditInfo) this.f769m.getItem(0)).path;
            }
            String str = System.currentTimeMillis() + Checker.JPEG;
            C4327q.m9086a(this.f766j, Config.f12189j, str);
            UpdateVideoEvent updateVideoEvent = new UpdateVideoEvent();
            updateVideoEvent.height = this.f764h;
            updateVideoEvent.width = this.f765i;
            updateVideoEvent.thumbUrl = Config.f12189j + "/" + str;
            EventBus.m309d().m320a(updateVideoEvent);
            finish();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ExtractVideoInfoUtil pVar = this.f759c;
        if (pVar != null) {
            pVar.m9088d();
        }
        ExtractFrameWorkThread oVar = this.f767k;
        if (oVar != null) {
            oVar.m9096a();
        }
        this.f771o.removeCallbacksAndMessages(null);
        if (!TextUtils.isEmpty(this.f768l)) {
            PictureUtils.m9220a(new File(this.f768l));
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_select_video_cover;
    }

    /* renamed from: a */
    public static void m20885a(Context context, String str) {
        Intent intent = new Intent(context, SelectVideoCoverActivity.class);
        intent.putExtra("videoUrl", str);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        this.f758b = getIntent().getStringExtra("videoUrl");
        if (Build.VERSION.SDK_INT >= 29) {
            this.f758b = ContentUriUtil.m9138a(this, Uri.parse(this.f758b));
        }
        if (!new File(this.f758b).exists()) {
            finish();
            return;
        }
        m20886G();
        initData();
        LogUtil.m9410a("BL_SELECT_VIDEO_COVER_PAGE");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, VideoEditInfo videoEditInfo, int i) {
        this.f766j = videoEditInfo.path;
        ImgLoader.m9423c(this, this.f766j, this.f762f);
    }
}
