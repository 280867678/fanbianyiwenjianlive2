package com.toad.jcchat.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.model.GroupMenberBean;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.p398b.AbstractC13507ae;
import com.toad.jcchat.p398b.C13562k;
import com.toad.jcchat.view.GroupMgrsetAdapter;
import com.toad.jcchat.widgets.C13991c;
import java.util.List;

/* loaded from: classes5.dex */
public class MgrSetActivity extends JCCoreBasicActivity implements GroupMgrsetAdapter.AbstractC13829b, AbstractC13957l {

    /* renamed from: a */
    Toolbar f48112a;

    /* renamed from: b */
    LoadRecyclerView f48113b;

    /* renamed from: c */
    GroupMgrsetAdapter f48114c;

    /* renamed from: d */
    AbstractC13507ae f48115d;

    /* renamed from: e */
    TextView f48116e;

    /* renamed from: f */
    TextView f48117f;

    /* renamed from: g */
    Topic f48118g;

    @Override // com.toad.jcchat.view.AbstractC13957l
    /* renamed from: a */
    public void mo25572a() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MgrSetActivity.2
            @Override // java.lang.Runnable
            public void run() {
                List<GroupMenberBean> a = MgrSetActivity.this.f48115d.mo25969a();
                if (a == null || a.size() < 1) {
                    MgrSetActivity.this.f48114c.m25681a(a);
                    MgrSetActivity.this.f48117f.setVisibility(8);
                    return;
                }
                MgrSetActivity.this.f48117f.setVisibility(0);
                MgrSetActivity.this.f48114c.m25681a(a);
            }
        });
    }

    @Override // com.toad.jcchat.view.GroupMgrsetAdapter.AbstractC13829b
    /* renamed from: a */
    public void mo25643a(int i) {
        Object a = this.f48114c.m25683a(i);
        if (a instanceof GroupMenberBean) {
            final GroupMenberBean groupMenberBean = (GroupMenberBean) a;
            C13991c.m25462a(this, groupMenberBean.getNickname(), new DialogInterface.OnClickListener() { // from class: com.toad.jcchat.view.MgrSetActivity.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    MgrSetActivity mgrSetActivity = MgrSetActivity.this;
                    mgrSetActivity.f48115d.mo25968a(mgrSetActivity.f48118g.getGroupId(), groupMenberBean);
                }
            });
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13957l
    /* renamed from: b */
    public void mo25571b() {
        showWaitDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13957l
    /* renamed from: c */
    public void mo25570c() {
        hideWwatDialog();
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1);
        super.finish();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 101) {
            mo25572a();
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.view.MgrSetActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    Topic topic = MgrSetActivity.this.f48118g;
                    if (topic != null) {
                        topic.noteRead();
                    }
                }
            }, 500L);
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_mgrset);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f48112a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("设置管理员");
        Topic d = C13472a.m26100a().m26056d();
        this.f48118g = d;
        if (d == null) {
            finish();
            return;
        }
        TextView textView = (TextView) findViewById(C13465R.C13468id.tv_addmgr);
        this.f48116e = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.MgrSetActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MgrSetActivity.this.startActivityForResult(new Intent(MgrSetActivity.this, GroupMgrSelectMenberActivity.class), 101);
            }
        });
        TextView textView2 = (TextView) findViewById(C13465R.C13468id.tv_groupmgr_title);
        this.f48117f = textView2;
        textView2.setVisibility(8);
        this.f48114c = new GroupMgrsetAdapter(this, this);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C13465R.C13468id.recycleVieworder);
        this.f48113b = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f48113b.setAdapter(this.f48114c);
        this.f48115d = new C13562k(this, this, this.f48118g);
        mo25572a();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
