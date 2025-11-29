package com.toad.jcchat.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.app.ActionBar;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.p398b.AbstractC13596u;
import com.toad.jcchat.p398b.C13517c;
import p477jc.slidebar.SlideBar;

/* loaded from: classes5.dex */
public class GroupAddMenberSelectMenberActivity extends JCCoreBasicActivity implements AbstractC13950e {

    /* renamed from: a */
    AbstractC13596u f47750a;

    /* renamed from: b */
    LoadRecyclerView f47751b;

    /* renamed from: c */
    GroupAddMenberSelectMenberAdapter f47752c;

    /* renamed from: d */
    TextView f47753d;

    /* renamed from: e */
    Topic f47754e;

    /* renamed from: f */
    Toolbar f47755f;

    /* renamed from: g */
    SlideBar f47756g;

    /* renamed from: h */
    TextView f47757h;

    /* renamed from: i */
    String f47758i = null;

    /* renamed from: j */
    private Handler f47759j;

    @Override // com.toad.jcchat.view.AbstractC13950e
    /* renamed from: a */
    public void mo25605a() {
        int a = this.f47752c.m25758a();
        this.f47753d.setEnabled(a > 0);
        TextView textView = this.f47753d;
        textView.setText("已选人数（" + a + "），完成");
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: a */
    public void m25759a(String str) {
        this.f47758i = str;
        if (this.f47759j == null) {
            this.f47759j = new Handler() { // from class: com.toad.jcchat.view.GroupAddMenberSelectMenberActivity.4
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    int i = message.what;
                    if (i == 1) {
                        GroupAddMenberSelectMenberActivity groupAddMenberSelectMenberActivity = GroupAddMenberSelectMenberActivity.this;
                        groupAddMenberSelectMenberActivity.f47757h.setText(groupAddMenberSelectMenberActivity.f47758i);
                        if (GroupAddMenberSelectMenberActivity.this.f47757h.getVisibility() != 0) {
                            GroupAddMenberSelectMenberActivity.this.f47757h.setVisibility(0);
                        }
                        GroupAddMenberSelectMenberActivity.this.f47759j.removeMessages(2);
                        GroupAddMenberSelectMenberActivity.this.f47759j.sendEmptyMessageDelayed(2, 500L);
                    } else if (i == 2) {
                        GroupAddMenberSelectMenberActivity.this.f47757h.setVisibility(8);
                        GroupAddMenberSelectMenberActivity.this.f47757h.setText("");
                    }
                }
            };
        }
        this.f47759j.sendEmptyMessage(1);
    }

    @Override // com.toad.jcchat.view.AbstractC13950e
    /* renamed from: b */
    public void mo25604b() {
        setResult(-1);
        finish();
    }

    @Override // com.toad.jcchat.view.AbstractC13950e
    /* renamed from: c */
    public void mo25603c() {
        showWaitDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13950e
    /* renamed from: d */
    public void mo25602d() {
        hideWwatDialog();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_group_selectmenber);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47755f = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        Topic d = C13472a.m26100a().m26056d();
        this.f47754e = d;
        if (d == null) {
            finish();
            return;
        }
        String groupName = d.getGroupName();
        ActionBar supportActionBar = getSupportActionBar();
        if (JCCoreHttpInterface.isNull(groupName)) {
            groupName = "";
        }
        supportActionBar.setTitle(groupName);
        SlideBar slideBar = (SlideBar) findViewById(C13465R.C13468id.slideBar);
        this.f47756g = slideBar;
        this.f47752c = new GroupAddMenberSelectMenberAdapter(this, slideBar, this);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C13465R.C13468id.recycleVieworder);
        this.f47751b = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f47751b.setAdapter(this.f47752c);
        this.f47751b.setEmptyView(findViewById(C13465R.C13468id.jccore_layout_empty));
        this.f47757h = (TextView) findViewById(C13465R.C13468id.tvLetter);
        this.f47756g.setOnTouchLetterChangeListenner(new SlideBar.OnTouchLetterChangeListenner() { // from class: com.toad.jcchat.view.GroupAddMenberSelectMenberActivity.1
            @Override // p477jc.slidebar.SlideBar.OnTouchLetterChangeListenner
            public void onTouchLetterChange(boolean z, String str) {
                GroupAddMenberSelectMenberActivity.this.f47751b.scrollToPosition(GroupAddMenberSelectMenberActivity.this.f47752c.m25755a(str));
                GroupAddMenberSelectMenberActivity.this.m25759a(str);
            }
        });
        this.f47751b.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.toad.jcchat.view.GroupAddMenberSelectMenberActivity.2
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (recyclerView != null && recyclerView.getChildCount() > 0) {
                    GroupAddMenberSelectMenberActivity.this.f47756g.setLetter(GroupAddMenberSelectMenberActivity.this.f47752c.m25757a(((RecyclerView.LayoutParams) recyclerView.getChildAt(0).getLayoutParams()).getViewAdapterPosition()));
                }
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }
        });
        TextView textView = (TextView) findViewById(C13465R.C13468id.tv_next);
        this.f47753d = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupAddMenberSelectMenberActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Topic d2 = C13472a.m26100a().m26056d();
                if (d2 != null) {
                    GroupAddMenberSelectMenberActivity.this.f47750a.mo25942a(d2.getGroupId(), GroupAddMenberSelectMenberActivity.this.f47752c.m25753b());
                }
            }
        });
        C13517c cVar = new C13517c(this, this, this.f47754e);
        this.f47750a = cVar;
        this.f47752c.m25754a(cVar.mo25941a(""));
        mo25605a();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
