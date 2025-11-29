package com.toad.jcchat.view;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.p398b.AbstractC13503aa;
import com.toad.jcchat.p398b.C13541g;

/* loaded from: classes5.dex */
public class GroupMgrSelectMenberActivity extends JCCoreBasicActivity implements AbstractC13955j {

    /* renamed from: a */
    LoadRecyclerView f47989a;

    /* renamed from: b */
    GroupMgrSelectMenberAdapter f47990b;

    /* renamed from: c */
    AbstractC13503aa f47991c;

    /* renamed from: d */
    TextView f47992d;

    /* renamed from: e */
    Topic f47993e;

    /* renamed from: f */
    Toolbar f47994f;

    @Override // com.toad.jcchat.view.AbstractC13955j
    /* renamed from: a */
    public void mo25587a() {
        this.f47992d.setEnabled(this.f47990b.m25689a() > 0);
        this.f47992d.setText("完成");
    }

    @Override // com.toad.jcchat.view.AbstractC13955j
    /* renamed from: b */
    public void mo25586b() {
        setResult(-1);
        finish();
    }

    @Override // com.toad.jcchat.view.AbstractC13955j
    /* renamed from: c */
    public void mo25585c() {
        showWaitDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13955j
    /* renamed from: d */
    public void mo25584d() {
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
        setContentView(C13465R.C13469layout.jcchat_activity_groupmgr_selectmenber);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47994f = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("添加管理员");
        Topic d = C13472a.m26100a().m26056d();
        this.f47993e = d;
        if (d == null) {
            finish();
            return;
        }
        this.f47989a = (LoadRecyclerView) findViewById(C13465R.C13468id.recycleVieworder);
        this.f47992d = (TextView) findViewById(C13465R.C13468id.tv_next);
        this.f47989a.setLayoutManager(new LinearLayoutManager(this));
        GroupMgrSelectMenberAdapter groupMgrSelectMenberAdapter = new GroupMgrSelectMenberAdapter(this, this);
        this.f47990b = groupMgrSelectMenberAdapter;
        this.f47989a.setAdapter(groupMgrSelectMenberAdapter);
        this.f47989a.setEmptyView(findViewById(C13465R.C13468id.jccore_layout_empty));
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C13465R.C13468id.layout_root);
        this.f47991c = new C13541g(this, this, this.f47993e);
        this.f47992d.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupMgrSelectMenberActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Topic d2 = C13472a.m26100a().m26056d();
                if (d2 != null) {
                    Long[] b = GroupMgrSelectMenberActivity.this.f47990b.m25685b();
                    if (b == null || b.length < 1) {
                        JCCoreApplication.showJcToast("请最少选择一个");
                    } else {
                        GroupMgrSelectMenberActivity.this.f47991c.mo26005a(d2.getGroupId(), b);
                    }
                }
            }
        });
        mo25587a();
        this.f47990b.m25686a(this.f47991c.mo26004a(""));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
