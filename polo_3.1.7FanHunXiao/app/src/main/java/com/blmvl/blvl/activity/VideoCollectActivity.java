package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VideoCollectActivity;
import com.blmvl.blvl.adapter.VideoCollectAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCollectBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p248k.p249a.ImmersionBar;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class VideoCollectActivity extends AbsActivity implements OnRefreshListener, OnLoadMoreListener {

    /* renamed from: b */
    public ImageView f855b;

    /* renamed from: c */
    public TextView f856c;

    /* renamed from: d */
    public RecyclerView f857d;

    /* renamed from: e */
    public SmartRefreshLayout f858e;

    /* renamed from: f */
    public LinearLayout f859f;

    /* renamed from: g */
    public View f860g;

    /* renamed from: j */
    public int f863j;

    /* renamed from: k */
    public VideoCollectAdapter f864k;

    /* renamed from: l */
    public int f865l;

    /* renamed from: h */
    public int f861h = 0;

    /* renamed from: i */
    public int f862i = 0;

    /* renamed from: m */
    public boolean f866m = false;

    /* renamed from: n */
    public boolean f867n = true;

    /* renamed from: o */
    public int f868o = 1;

    /* renamed from: com.blmvl.blvl.activity.VideoCollectActivity$a */
    /* loaded from: classes.dex */
    public class C0688a extends RecyclerView.OnScrollListener {
        public C0688a() {
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (VideoCollectActivity.this.f863j == 2) {
                VideoCollectActivity.this.f861h += i2;
                int i3 = (int) (((VideoCollectActivity.this.f861h * 1.0f) / VideoCollectActivity.this.f862i) * 255.0f);
                if (i3 >= 255) {
                    i3 = 255;
                }
                if (i3 == 0) {
                    VideoCollectActivity.this.f856c.setTextColor(-1);
                    VideoCollectActivity.this.f855b.setImageResource(R.mipmap.ic_back_white);
                    ImmersionBar b = ImmersionBar.m5078b(VideoCollectActivity.this);
                    b.m5105D();
                    b.m5070c(false);
                    b.m5072c(R.color.white);
                    b.m5045w();
                } else {
                    VideoCollectActivity.this.f856c.setTextColor(Color.argb(i3, 51, 51, 51));
                    VideoCollectActivity.this.f855b.setImageResource(R.mipmap.ic_back_black);
                    ImmersionBar b2 = ImmersionBar.m5078b(VideoCollectActivity.this);
                    b2.m5105D();
                    b2.m5075b(true, 0.2f);
                    b2.m5072c(R.color.white);
                    b2.m5045w();
                }
                VideoCollectActivity.this.f859f.setBackgroundColor(Color.argb(i3, 255, 255, 255));
                VideoCollectActivity.this.f860g.setBackgroundColor(Color.argb(i3, 245, 245, 245));
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.VideoCollectActivity$b */
    /* loaded from: classes.dex */
    public class C0689b extends HttpCallback {
        public C0689b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            try {
                VideoCollectActivity.this.m20771G();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            try {
                VideoCollectActivity.this.m20771G();
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.m9102c(VideoCollectActivity.this, str);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            try {
                VideoCollectActivity.this.m20771G();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            VideoCollectBean videoCollectBean;
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCollectActivity.this.m20771G();
                if (!TextUtils.isEmpty(str) && (videoCollectBean = (VideoCollectBean) JSON.parseObject(str, VideoCollectBean.class)) != null) {
                    int unused = VideoCollectActivity.this.f868o;
                    List<VideoBean> list = videoCollectBean.getList();
                    if (videoCollectBean.getList() == null || videoCollectBean.getList().isEmpty()) {
                        VideoCollectActivity.this.f858e.m18522d(false);
                        VideoCollectActivity.this.f858e.m18515g();
                        VideoCollectActivity.this.f867n = false;
                        return;
                    }
                    if (VideoCollectActivity.this.f868o == 1) {
                        VideoCollectActivity.this.f864k.refreshAddItems(list);
                    } else {
                        VideoCollectActivity.this.f864k.addItems(list);
                    }
                    VideoCollectActivity.m20753k(VideoCollectActivity.this);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: k */
    public static /* synthetic */ int m20753k(VideoCollectActivity videoCollectActivity) {
        int i = videoCollectActivity.f868o;
        videoCollectActivity.f868o = i + 1;
        return i;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        super.mo20620B();
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5075b(true, 0.8f);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20771G() {
        try {
            this.f866m = false;
            this.f858e.m18524d();
            this.f858e.m18534b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m20770N() {
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("key_title");
            this.f865l = getIntent().getIntExtra("key_id", -1);
            this.f859f = (LinearLayout) findViewById(R.id.layout_title);
            this.f859f.setPadding(0, ScreenUtil.m9201c(this), 0, 0);
            this.f860g = findViewById(R.id.line);
            this.f860g.setVisibility(8);
            this.f855b = (ImageView) findViewById(R.id.img_back);
            ImageView imageView = (ImageView) findViewById(R.id.img_cover);
            this.f855b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.w1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCollectActivity.this.m20766a(view);
                }
            });
            this.f856c = (TextView) findViewById(R.id.tv_title);
            this.f857d = (RecyclerView) findViewById(R.id.recyclerView);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            linearLayoutManager.setOrientation(1);
            this.f857d.setLayoutManager(linearLayoutManager);
            this.f858e = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
            this.f858e.m18540a(SmartRefreshLayoutUtil.m9579b(this));
            this.f858e.m18542a(SmartRefreshLayoutUtil.m9581a(this));
            this.f858e.m18537a((OnRefreshListener) this);
            this.f858e.m18538a((OnLoadMoreListener) this);
            m21291d(stringExtra);
            this.f864k = new VideoCollectAdapter();
            this.f857d.setAdapter(this.f864k);
            this.f857d.addOnScrollListener(new C0688a());
            this.f858e.m18551a();
            EventBus.m309d().m310c(this);
        }
    }

    /* renamed from: Q */
    public final void m20769Q() {
        if (!this.f866m && this.f867n) {
            this.f866m = true;
            m20752l(this.f865l);
        }
    }

    /* renamed from: R */
    public final void m20768R() {
        if (!this.f866m) {
            this.f866m = true;
            this.f868o = 1;
            this.f858e.m18522d(true);
            this.f858e.m18515g();
            this.f867n = true;
            m20752l(this.f865l);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.f864k == null || this.f864k.getItems() == null || (arrayList = (ArrayList) this.f864k.getItems()) == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (arrayList.get(i) != null && ((VideoBean) arrayList.get(i)).getId() == changeVideoEvent.getVid()) {
                        this.f864k.setItem(i, changeVideoEvent.getItem());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (!(this.f864k == null || this.f864k.getItems().isEmpty())) {
                for (int i = 0; i < this.f864k.getItems().size(); i++) {
                    VideoBean videoBean = (VideoBean) this.f864k.getItems().get(i);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        this.f864k.notifyItemChanged(i);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 17) {
                this.f857d.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_video_collect;
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m20768R();
    }

    /* renamed from: l */
    public final void m20752l(int i) {
        HttpUtil.m9742b(i, this.f868o, new C0689b());
    }

    /* renamed from: a */
    public static void m20767a(Context context, String str, int i) {
        try {
            Intent intent = new Intent(context, VideoCollectActivity.class);
            intent.putExtra("key_title", str);
            intent.putExtra("key_id", i);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        this.f862i = DpUtil.m9101a(this, 100);
        m20770N();
    }

    /* renamed from: a */
    public /* synthetic */ void m20766a(View view) {
        finish();
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4730a(@NonNull RefreshLayout jVar) {
        m20769Q();
    }
}
