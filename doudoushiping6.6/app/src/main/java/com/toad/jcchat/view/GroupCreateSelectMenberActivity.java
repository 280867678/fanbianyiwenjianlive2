package com.toad.jcchat.view;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.p398b.AbstractC13598w;
import com.toad.jcchat.p398b.C13599x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p477jc.slidebar.SlideBar;

/* loaded from: classes5.dex */
public class GroupCreateSelectMenberActivity extends JCCoreBasicActivity implements AbstractC13951f {

    /* renamed from: a */
    LoadRecyclerView f47822a;

    /* renamed from: b */
    GroupCreateSelectMenberAdapter f47823b;

    /* renamed from: c */
    AbstractC13598w f47824c;

    /* renamed from: d */
    TextView f47825d;

    /* renamed from: e */
    Toolbar f47826e;

    /* renamed from: f */
    SlideBar f47827f;

    /* renamed from: g */
    TextView f47828g;

    /* renamed from: h */
    String f47829h = null;

    /* renamed from: i */
    String f47830i = null;

    /* renamed from: j */
    private Handler f47831j;

    @Override // com.toad.jcchat.view.AbstractC13951f
    /* renamed from: a */
    public void mo25601a() {
        int a = this.f47823b.m25732a();
        this.f47825d.setEnabled(a > 0);
        TextView textView = this.f47825d;
        textView.setText("下一步(" + a + ")");
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: a */
    public void m25733a(String str) {
        this.f47829h = str;
        if (this.f47831j == null) {
            this.f47831j = new Handler() { // from class: com.toad.jcchat.view.GroupCreateSelectMenberActivity.3
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    int i = message.what;
                    if (i == 1) {
                        GroupCreateSelectMenberActivity groupCreateSelectMenberActivity = GroupCreateSelectMenberActivity.this;
                        groupCreateSelectMenberActivity.f47828g.setText(groupCreateSelectMenberActivity.f47829h);
                        if (GroupCreateSelectMenberActivity.this.f47828g.getVisibility() != 0) {
                            GroupCreateSelectMenberActivity.this.f47828g.setVisibility(0);
                        }
                        GroupCreateSelectMenberActivity.this.f47831j.removeMessages(2);
                        GroupCreateSelectMenberActivity.this.f47831j.sendEmptyMessageDelayed(2, 500L);
                    } else if (i == 2) {
                        GroupCreateSelectMenberActivity.this.f47828g.setVisibility(8);
                        GroupCreateSelectMenberActivity.this.f47828g.setText("");
                    }
                }
            };
        }
        this.f47831j.sendEmptyMessage(1);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 101) {
            this.f47830i = intent.getStringExtra("nickName");
            ArrayList arrayList = (ArrayList) intent.getSerializableExtra("menbers");
            if (arrayList != null) {
                HashMap hashMap = new HashMap();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    hashMap.put(Long.valueOf(((JCCoreUserData) it2.next()).getId()), Boolean.TRUE);
                }
                this.f47823b.m25728a(hashMap);
                mo25601a();
            } else {
                return;
            }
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
        setContentView(C13465R.C13469layout.jcchat_activity_groupcreate_selectmenber);
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        getWindow();
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47826e = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("创建群聊");
        this.f47822a = (LoadRecyclerView) findViewById(C13465R.C13468id.recycleVieworder);
        this.f47825d = (TextView) findViewById(C13465R.C13468id.tv_next);
        this.f47827f = (SlideBar) findViewById(C13465R.C13468id.slideBar);
        this.f47828g = (TextView) findViewById(C13465R.C13468id.tvLetter);
        this.f47827f.setOnTouchLetterChangeListenner(new SlideBar.OnTouchLetterChangeListenner() { // from class: com.toad.jcchat.view.GroupCreateSelectMenberActivity.1
            @Override // p477jc.slidebar.SlideBar.OnTouchLetterChangeListenner
            public void onTouchLetterChange(boolean z, String str) {
                GroupCreateSelectMenberActivity.this.f47822a.scrollToPosition(GroupCreateSelectMenberActivity.this.f47823b.m25730a(str));
                GroupCreateSelectMenberActivity.this.m25733a(str);
            }
        });
        this.f47822a.setLayoutManager(new LinearLayoutManager(this));
        GroupCreateSelectMenberAdapter groupCreateSelectMenberAdapter = new GroupCreateSelectMenberAdapter(this, this.f47827f, this);
        this.f47823b = groupCreateSelectMenberAdapter;
        this.f47822a.setAdapter(groupCreateSelectMenberAdapter);
        this.f47822a.setEmptyView(findViewById(C13465R.C13468id.jccore_layout_empty));
        this.f47824c = new C13599x(this, this);
        this.f47825d.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupCreateSelectMenberActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList<JCCoreUserData> b = GroupCreateSelectMenberActivity.this.f47823b.m25727b();
                if (b != null && b.size() >= 1) {
                    Intent intent = new Intent(GroupCreateSelectMenberActivity.this, GroupCreateActivity.class);
                    intent.putExtra("menbers", b);
                    intent.putExtra("nickname", GroupCreateSelectMenberActivity.this.f47830i);
                    GroupCreateSelectMenberActivity.this.startActivityForResult(intent, 101);
                }
            }
        });
        mo25601a();
        this.f47823b.m25729a(this.f47824c.mo25937a(null));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
