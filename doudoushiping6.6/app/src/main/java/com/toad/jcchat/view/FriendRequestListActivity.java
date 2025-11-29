package com.toad.jcchat.view;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.bean.FriendRequestBean;
import com.toad.jcchat.p398b.AbstractC13595t;
import com.toad.jcchat.p398b.C13513b;
import com.toad.jcchat.view.FriendRequestListAdapter;
import java.util.List;
import p477jc.helper.WeSwipe;

/* loaded from: classes5.dex */
public class FriendRequestListActivity extends JCCoreBasicActivity implements RecyclerViewScrollListener.OnLoadListener, AbstractC13949d {

    /* renamed from: a */
    Toolbar f47708a;

    /* renamed from: b */
    LoadRecyclerView f47709b;

    /* renamed from: c */
    FriendRequestListAdapter f47710c;

    /* renamed from: d */
    AbstractC13595t f47711d;

    /* renamed from: e */
    TextView f47712e;

    /* renamed from: h */
    private FooterData f47715h;

    /* renamed from: g */
    private boolean f47714g = true;

    /* renamed from: f */
    FriendRequestListAdapter.AbstractC13739b f47713f = new FriendRequestListAdapter.AbstractC13739b() { // from class: com.toad.jcchat.view.FriendRequestListActivity.3
        @Override // com.toad.jcchat.view.FriendRequestListAdapter.AbstractC13739b
        /* renamed from: a */
        public void mo25763a(int i) {
            Intent intent;
            Object a = FriendRequestListActivity.this.f47710c.m25768a(i);
            if (a instanceof FriendRequestBean) {
                FriendRequestBean friendRequestBean = (FriendRequestBean) a;
                if (friendRequestBean.getType() == 1) {
                    intent = new Intent(FriendRequestListActivity.this, UserDetailFriendRequestActivity.class);
                } else if (friendRequestBean.getType() == 2) {
                    intent = new Intent(FriendRequestListActivity.this, GroupDetailFriendRequestActivity.class);
                } else {
                    return;
                }
                intent.putExtra("data", friendRequestBean);
                FriendRequestListActivity.this.startActivity(intent);
            }
        }

        @Override // com.toad.jcchat.view.FriendRequestListAdapter.AbstractC13739b
        /* renamed from: b */
        public void mo25762b(int i) {
            Object a = FriendRequestListActivity.this.f47710c.m25768a(i);
            if (a instanceof FriendRequestBean) {
                FriendRequestListActivity.this.f47711d.mo25946a(4, (FriendRequestBean) a);
            }
        }

        @Override // com.toad.jcchat.view.FriendRequestListAdapter.AbstractC13739b
        /* renamed from: c */
        public void mo25761c(int i) {
            Intent intent;
            Object a = FriendRequestListActivity.this.f47710c.m25768a(i);
            if (a instanceof FriendRequestBean) {
                FriendRequestBean friendRequestBean = (FriendRequestBean) a;
                if (friendRequestBean.getType() == 1) {
                    intent = new Intent(FriendRequestListActivity.this, UserDetailFriendRequestActivity.class);
                } else if (friendRequestBean.getType() == 2) {
                    intent = new Intent(FriendRequestListActivity.this, GroupDetailFriendRequestActivity.class);
                } else {
                    return;
                }
                intent.putExtra("data", friendRequestBean);
                FriendRequestListActivity.this.startActivity(intent);
            }
        }
    };

    @Override // com.toad.jcchat.view.AbstractC13949d
    /* renamed from: a */
    public void mo25615a() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.FriendRequestListActivity.4
            @Override // java.lang.Runnable
            public void run() {
                FriendRequestListActivity.this.f47710c.m25769a();
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13949d
    /* renamed from: a */
    public void mo25614a(final int i) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.FriendRequestListActivity.10
            /* JADX WARN: Removed duplicated region for block: B:17:0x00ae  */
            /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    r4 = this;
                    int r0 = r2
                    r1 = -1
                    r2 = 0
                    if (r0 == r1) goto L7a
                    r1 = 1
                    if (r0 == 0) goto L52
                    if (r0 == r1) goto L2a
                    r3 = 2
                    if (r0 == r3) goto L10
                    goto La8
                L10:
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r0 = r0.f47709b
                    r0.setLoading(r2)
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    r0.setShowProgressBar(r2)
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    r0.setShowFooter(r1)
                    goto L93
                L2a:
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r0 = r0.f47709b
                    r0.setLoading(r2)
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    r0.setShowProgressBar(r1)
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    r0.setShowFooter(r1)
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    com.toad.jcchat.view.FriendRequestListActivity r1 = com.toad.jcchat.view.FriendRequestListActivity.this
                    android.content.res.Resources r1 = r1.getResources()
                    int r2 = com.toad.jcchat.C13465R.string.jccore_load_more
                    goto La1
                L52:
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r0 = r0.f47709b
                    r0.setLoading(r2)
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    r0.setShowProgressBar(r2)
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    r0.setShowFooter(r1)
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    com.toad.jcchat.view.FriendRequestListActivity r1 = com.toad.jcchat.view.FriendRequestListActivity.this
                    android.content.res.Resources r1 = r1.getResources()
                    int r2 = com.toad.jcchat.C13465R.string.jccore_load_more_before
                    goto La1
                L7a:
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r0 = r0.f47709b
                    r0.setLoading(r2)
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    r0.setShowProgressBar(r2)
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    r0.setShowFooter(r2)
                L93:
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    com.toad.jcchat.view.FriendRequestListActivity r1 = com.toad.jcchat.view.FriendRequestListActivity.this
                    android.content.res.Resources r1 = r1.getResources()
                    int r2 = com.toad.jcchat.C13465R.string.jccore_load_more_complete
                La1:
                    java.lang.String r1 = r1.getString(r2)
                    r0.setTitle(r1)
                La8:
                    com.toad.jcchat.view.FriendRequestListActivity r0 = com.toad.jcchat.view.FriendRequestListActivity.this
                    com.toad.jcchat.view.FriendRequestListAdapter r1 = r0.f47710c
                    if (r1 == 0) goto Lb5
                    co.tinode.tinodesdk.basic.recycler.FooterData r0 = com.toad.jcchat.view.FriendRequestListActivity.m25770a(r0)
                    r1.m25767a(r0)
                Lb5:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.view.FriendRequestListActivity.RunnableC1372610.run():void");
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13949d
    /* renamed from: a */
    public void mo25613a(final int i, final FriendRequestBean friendRequestBean) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.FriendRequestListActivity.6
            @Override // java.lang.Runnable
            public void run() {
                int i2 = i;
                if (i2 == 4) {
                    friendRequestBean.setStatus(i2);
                    FriendRequestListActivity.this.f47710c.m25766a(friendRequestBean);
                }
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13949d
    /* renamed from: a */
    public void mo25612a(final List<FriendRequestBean> list) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.FriendRequestListActivity.5
            @Override // java.lang.Runnable
            public void run() {
                FriendRequestListActivity.this.f47710c.m25764a(list);
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13949d
    /* renamed from: b */
    public void mo25611b() {
        showWaitDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13949d
    /* renamed from: c */
    public void mo25610c() {
        hideWwatDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13949d
    /* renamed from: d */
    public void mo25609d() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.FriendRequestListActivity.7
            @Override // java.lang.Runnable
            public void run() {
                FriendRequestListActivity friendRequestListActivity = FriendRequestListActivity.this;
                friendRequestListActivity.f47709b.setEmptyView(friendRequestListActivity.findViewById(C13465R.C13468id.jccore_layout_progressBar));
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13949d
    /* renamed from: e */
    public void mo25608e() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.FriendRequestListActivity.8
            @Override // java.lang.Runnable
            public void run() {
                FriendRequestListActivity friendRequestListActivity = FriendRequestListActivity.this;
                friendRequestListActivity.f47709b.setEmptyView(friendRequestListActivity.findViewById(C13465R.C13468id.jccore_layout_empty));
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13949d
    /* renamed from: f */
    public void mo25607f() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.FriendRequestListActivity.9
            @Override // java.lang.Runnable
            public void run() {
                FriendRequestListActivity friendRequestListActivity = FriendRequestListActivity.this;
                friendRequestListActivity.f47709b.setEmptyView(friendRequestListActivity.findViewById(C13465R.C13468id.jccore_layout_error));
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13949d
    /* renamed from: g */
    public boolean mo25606g() {
        return this.f47714g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_friendrequestlist);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47708a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("好友请求");
        findViewById(C13465R.C13468id.jccore_layout_empty);
        ((ImageView) findViewById(C13465R.C13468id.iv_emptyLogo)).setImageResource(C13465R.C13467drawable.jcchat_default_bg_nochat);
        ((TextView) findViewById(C13465R.C13468id.tv_emptyTitle)).setText("你还没有记录");
        findViewById(C13465R.C13468id.jccore_layout_progressBar);
        findViewById(C13465R.C13468id.jccore_layout_error);
        TextView textView = (TextView) findViewById(C13465R.C13468id.tv_retry);
        this.f47712e = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.FriendRequestListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FriendRequestListActivity.this.f47711d.mo25945b();
            }
        });
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C13465R.C13468id.recycleVieworder);
        this.f47709b = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        FriendRequestListAdapter friendRequestListAdapter = new FriendRequestListAdapter(this, this.f47713f);
        this.f47710c = friendRequestListAdapter;
        this.f47709b.setAdapter(friendRequestListAdapter);
        WeSwipe.attach(this.f47709b).setType(2);
        this.f47709b.setOnLoadListener(this);
        this.f47715h = new FooterData(false, false, getResources().getString(C13465R.string.jccore_load_more_before));
        C13513b bVar = new C13513b(this, this);
        this.f47711d = bVar;
        bVar.mo25945b();
    }

    @Override // co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener.OnLoadListener
    public void onLoad() {
        int i;
        if (!NetUtil.isNetConnect()) {
            mo25614a(0);
            return;
        }
        if (!this.f47711d.mo25943d() || !this.f47714g) {
            i = 2;
        } else {
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.view.FriendRequestListActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    FriendRequestListActivity.this.f47711d.mo25944c();
                }
            }, 1000L);
            i = 1;
        }
        mo25614a(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.f47711d.mo25945b();
        super.onResume();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
