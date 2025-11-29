package com.toad.jcchat.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.FragmentActivity;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.model.MsgServerPres;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.bean.FriendRequestBean;
import com.toad.jcchat.p397a.AbstractC13495b;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.p398b.AbstractC13511ai;
import com.toad.jcchat.p398b.C13579p;
import com.toad.jcchat.widgets.C13991c;
import java.io.Serializable;
import p477jc.glide.Glide;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;

/* loaded from: classes5.dex */
public class GroupDetailFriendRequestActivity extends JCCoreBasicActivity implements AbstractC13495b, AbstractC13961p {

    /* renamed from: a */
    Toolbar f47915a;

    /* renamed from: b */
    AbstractC13511ai f47916b;

    /* renamed from: c */
    ImageView f47917c;

    /* renamed from: d */
    TextView f47918d;

    /* renamed from: e */
    TextView f47919e;

    /* renamed from: f */
    TextView f47920f;

    /* renamed from: g */
    TextView f47921g;

    /* renamed from: h */
    TextView f47922h;

    /* renamed from: i */
    TextView f47923i;

    /* renamed from: j */
    TextView f47924j;

    /* renamed from: k */
    JCCoreUserData f47925k;

    /* renamed from: l */
    FriendRequestBean f47926l;

    /* renamed from: m */
    public View.OnClickListener f47927m = new View$OnClickListenerC138018();

    /* renamed from: com.toad.jcchat.view.GroupDetailFriendRequestActivity$8 */
    /* loaded from: classes5.dex */
    class View$OnClickListenerC138018 implements View.OnClickListener {
        View$OnClickListenerC138018() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GroupDetailFriendRequestActivity.this.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.8.1
                @Override // java.lang.Runnable
                public void run() {
                    JCCoreUserData jCCoreUserData = GroupDetailFriendRequestActivity.this.f47925k;
                    if (jCCoreUserData != null) {
                        if (jCCoreUserData.getAllowStranger() != 1) {
                            JCCoreApplication.showJcToast("该用户禁用临时会话");
                            return;
                        }
                        GroupDetailFriendRequestActivity.this.mo25557a();
                        C13472a a = C13472a.m26100a();
                        GroupDetailFriendRequestActivity groupDetailFriendRequestActivity = GroupDetailFriendRequestActivity.this;
                        a.m26088a(groupDetailFriendRequestActivity, groupDetailFriendRequestActivity.f47925k, new AbstractC13499f() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.8.1.1
                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25620a() {
                                GroupDetailFriendRequestActivity.this.mo25555b();
                                GroupDetailFriendRequestActivity.this.startActivity(new Intent(GroupDetailFriendRequestActivity.this, MessageActivity.class));
                            }

                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25619a(int i, String str) {
                                JCCoreApplication.showJcToast(str);
                                GroupDetailFriendRequestActivity.this.mo25555b();
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13961p
    /* renamed from: a */
    public void mo25557a() {
        showWaitDialog();
    }

    /* renamed from: a */
    public void m25703a(JCCoreUserData jCCoreUserData) {
        TextView textView;
        View.OnClickListener onClickListener;
        this.f47925k = jCCoreUserData;
        RequestManager with = Glide.with((FragmentActivity) this);
        with.load("" + jCCoreUserData.getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(this.f47917c);
        TextView textView2 = this.f47918d;
        textView2.setText("" + jCCoreUserData.getId());
        TextView textView3 = this.f47919e;
        textView3.setText("" + jCCoreUserData.getNickname());
        TextView textView4 = this.f47920f;
        textView4.setText("" + this.f47926l.getGroupsName());
        if (this.f47926l.getStatus() == 1) {
            this.f47922h.setVisibility(0);
            this.f47923i.setVisibility(0);
            this.f47921g.setVisibility(0);
            this.f47924j.setVisibility(8);
            this.f47922h.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GroupDetailFriendRequestActivity groupDetailFriendRequestActivity = GroupDetailFriendRequestActivity.this;
                    groupDetailFriendRequestActivity.f47916b.mo25954a(2, groupDetailFriendRequestActivity.f47926l);
                }
            });
            this.f47923i.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GroupDetailFriendRequestActivity groupDetailFriendRequestActivity = GroupDetailFriendRequestActivity.this;
                    groupDetailFriendRequestActivity.f47916b.mo25954a(3, groupDetailFriendRequestActivity.f47926l);
                }
            });
            textView = this.f47921g;
            onClickListener = new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GroupDetailFriendRequestActivity groupDetailFriendRequestActivity = GroupDetailFriendRequestActivity.this;
                    groupDetailFriendRequestActivity.f47916b.mo25953a(groupDetailFriendRequestActivity.f47927m);
                }
            };
        } else if (this.f47926l.getStatus() == 2) {
            this.f47922h.setVisibility(8);
            this.f47923i.setVisibility(8);
            this.f47921g.setVisibility(0);
            this.f47924j.setVisibility(0);
            this.f47924j.setText("已添加");
            textView = this.f47921g;
            onClickListener = new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GroupDetailFriendRequestActivity groupDetailFriendRequestActivity = GroupDetailFriendRequestActivity.this;
                    groupDetailFriendRequestActivity.f47916b.mo25953a(groupDetailFriendRequestActivity.f47927m);
                }
            };
        } else if (this.f47926l.getStatus() == 3) {
            this.f47922h.setVisibility(8);
            this.f47923i.setVisibility(8);
            this.f47921g.setVisibility(0);
            this.f47924j.setVisibility(0);
            this.f47924j.setText("已忽略");
            textView = this.f47921g;
            onClickListener = new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GroupDetailFriendRequestActivity groupDetailFriendRequestActivity = GroupDetailFriendRequestActivity.this;
                    groupDetailFriendRequestActivity.f47916b.mo25953a(groupDetailFriendRequestActivity.f47927m);
                }
            };
        } else if (this.f47926l.getStatus() == 4) {
            this.f47922h.setVisibility(8);
            this.f47923i.setVisibility(8);
            this.f47921g.setVisibility(0);
            this.f47924j.setVisibility(0);
            this.f47924j.setText("被删除");
            textView = this.f47921g;
            onClickListener = new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GroupDetailFriendRequestActivity groupDetailFriendRequestActivity = GroupDetailFriendRequestActivity.this;
                    groupDetailFriendRequestActivity.f47916b.mo25953a(groupDetailFriendRequestActivity.f47927m);
                }
            };
        } else {
            this.f47922h.setVisibility(8);
            this.f47923i.setVisibility(8);
            this.f47921g.setVisibility(8);
            this.f47924j.setVisibility(8);
            return;
        }
        textView.setOnClickListener(onClickListener);
    }

    @Override // com.toad.jcchat.p397a.AbstractC13495b
    /* renamed from: a */
    public void mo25622a(MsgServerPres msgServerPres) {
        if (msgServerPres.what.equals("friend-delete")) {
            if ((Tinode.TOPIC_USR_PREFIX + this.f47925k.getTinodeIdEncode()).equals(msgServerPres.src)) {
                m25702c();
            }
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13961p
    /* renamed from: a */
    public void mo25556a(FriendRequestBean friendRequestBean) {
        this.f47926l = friendRequestBean;
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.10
            @Override // java.lang.Runnable
            public void run() {
                GroupDetailFriendRequestActivity groupDetailFriendRequestActivity = GroupDetailFriendRequestActivity.this;
                groupDetailFriendRequestActivity.mo25554b(groupDetailFriendRequestActivity.f47925k);
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13961p
    /* renamed from: b */
    public void mo25555b() {
        hideWwatDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13961p
    /* renamed from: b */
    public void mo25554b(final JCCoreUserData jCCoreUserData) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.9
            @Override // java.lang.Runnable
            public void run() {
                GroupDetailFriendRequestActivity.this.m25703a(jCCoreUserData);
            }
        });
    }

    /* renamed from: c */
    public void m25702c() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.2
            @Override // java.lang.Runnable
            public void run() {
                C13991c.m25456c(GroupDetailFriendRequestActivity.this, new DialogInterface.OnClickListener() { // from class: com.toad.jcchat.view.GroupDetailFriendRequestActivity.2.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        GroupDetailFriendRequestActivity.this.finish();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_groupdetail_friendrequest);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47915a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("用户详情");
        Serializable serializableExtra = getIntent().getSerializableExtra("data");
        if (!(serializableExtra instanceof FriendRequestBean)) {
            finish();
            return;
        }
        this.f47926l = (FriendRequestBean) serializableExtra;
        this.f47924j = (TextView) findViewById(C13465R.C13468id.tv_dealed);
        this.f47917c = (ImageView) findViewById(C13465R.C13468id.iv_logo);
        this.f47918d = (TextView) findViewById(C13465R.C13468id.tv_name);
        this.f47919e = (TextView) findViewById(C13465R.C13468id.tv_nickname);
        this.f47920f = (TextView) findViewById(C13465R.C13468id.tv_groupName);
        this.f47921g = (TextView) findViewById(C13465R.C13468id.tv_quickchat);
        this.f47922h = (TextView) findViewById(C13465R.C13468id.tv_passFriendRequest);
        this.f47923i = (TextView) findViewById(C13465R.C13468id.tv_overLook);
        C13472a a = C13472a.m26100a();
        JCCoreUserData b = a.m26060b("" + this.f47926l.getApplicantEncodeId());
        if (b != null) {
            m25703a(b);
        }
        C13579p pVar = new C13579p(this, this);
        this.f47916b = pVar;
        pVar.mo25952a(this.f47926l.getApplicantEncodeId());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C13472a.m26100a().m26078a((AbstractC13495b) null);
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C13472a.m26100a().m26078a((AbstractC13495b) this);
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
