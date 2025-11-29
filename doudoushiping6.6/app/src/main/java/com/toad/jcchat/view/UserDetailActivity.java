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
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.p397a.AbstractC13495b;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.p398b.AbstractC13512aj;
import com.toad.jcchat.p398b.C13586q;
import com.toad.jcchat.widgets.C13991c;
import java.util.ArrayList;
import p477jc.glide.Glide;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;
import p477jc.photopicker.activity.BGAPhotoPreviewActivity;

/* loaded from: classes5.dex */
public class UserDetailActivity extends JCCoreBasicActivity implements AbstractC13495b, AbstractC13962q {

    /* renamed from: a */
    Toolbar f48230a;

    /* renamed from: b */
    AbstractC13512aj f48231b;

    /* renamed from: c */
    ImageView f48232c;

    /* renamed from: d */
    TextView f48233d;

    /* renamed from: e */
    TextView f48234e;

    /* renamed from: f */
    TextView f48235f;

    /* renamed from: g */
    TextView f48236g;

    /* renamed from: h */
    TextView f48237h;

    /* renamed from: i */
    TextView f48238i;

    /* renamed from: j */
    TextView f48239j;

    /* renamed from: k */
    TextView f48240k;

    /* renamed from: l */
    JCCoreUserData f48241l;

    /* renamed from: m */
    public View.OnClickListener f48242m = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailActivity.6
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDetailActivity userDetailActivity = UserDetailActivity.this;
            if (userDetailActivity.f48241l != null) {
                userDetailActivity.mo25553a();
                C13472a a = C13472a.m26100a();
                UserDetailActivity userDetailActivity2 = UserDetailActivity.this;
                a.m26088a(userDetailActivity2, userDetailActivity2.f48241l, new AbstractC13499f() { // from class: com.toad.jcchat.view.UserDetailActivity.6.1
                    @Override // com.toad.jcchat.p397a.AbstractC13499f
                    /* renamed from: a */
                    public void mo25620a() {
                        UserDetailActivity.this.startActivity(new Intent(UserDetailActivity.this, MessageActivity.class));
                        UserDetailActivity.this.mo25552b();
                    }

                    @Override // com.toad.jcchat.p397a.AbstractC13499f
                    /* renamed from: a */
                    public void mo25619a(int i, String str) {
                        JCCoreApplication.showJcToast(str);
                        UserDetailActivity.this.mo25552b();
                    }
                });
            }
        }
    };

    /* renamed from: n */
    public View.OnClickListener f48243n = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailActivity.7
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDetailActivity userDetailActivity = UserDetailActivity.this;
            if (userDetailActivity.f48241l != null) {
                C13991c.m25465a(userDetailActivity, new DialogInterface.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailActivity.7.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        UserDetailActivity.this.f48231b.mo25951a();
                    }
                });
            }
        }
    };

    /* renamed from: o */
    public View.OnClickListener f48244o = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailActivity.8
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDetailActivity.this.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.UserDetailActivity.8.1
                @Override // java.lang.Runnable
                public void run() {
                    JCCoreUserData jCCoreUserData = UserDetailActivity.this.f48241l;
                    if (jCCoreUserData != null) {
                        if (jCCoreUserData.getAllowFriend() != 1) {
                            JCCoreApplication.showJcToast("对方不允许被加好友");
                        } else if (UserDetailActivity.this.f48241l.getApplyCount() > 0) {
                            JCCoreApplication.showJcToast("已发送请求");
                        } else {
                            UserDetailActivity.this.f48231b.mo25948b();
                        }
                    }
                }
            });
        }
    };

    /* renamed from: p */
    public View.OnClickListener f48245p = new View$OnClickListenerC139259();

    /* renamed from: com.toad.jcchat.view.UserDetailActivity$9 */
    /* loaded from: classes5.dex */
    class View$OnClickListenerC139259 implements View.OnClickListener {
        View$OnClickListenerC139259() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDetailActivity.this.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.UserDetailActivity.9.1
                @Override // java.lang.Runnable
                public void run() {
                    JCCoreUserData jCCoreUserData = UserDetailActivity.this.f48241l;
                    if (jCCoreUserData != null) {
                        if (jCCoreUserData.getAllowStranger() != 1) {
                            JCCoreApplication.showJcToast("该用户禁用临时会话");
                            return;
                        }
                        UserDetailActivity.this.mo25553a();
                        C13472a a = C13472a.m26100a();
                        UserDetailActivity userDetailActivity = UserDetailActivity.this;
                        a.m26088a(userDetailActivity, userDetailActivity.f48241l, new AbstractC13499f() { // from class: com.toad.jcchat.view.UserDetailActivity.9.1.1
                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25620a() {
                                UserDetailActivity.this.mo25552b();
                                UserDetailActivity.this.startActivity(new Intent(UserDetailActivity.this, MessageActivity.class));
                            }

                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25619a(int i, String str) {
                                JCCoreApplication.showJcToast(str);
                                UserDetailActivity.this.mo25552b();
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13962q
    /* renamed from: a */
    public void mo25553a() {
        showWaitDialog();
    }

    /* renamed from: a */
    public void m25625a(JCCoreUserData jCCoreUserData) {
        TextView textView;
        String str;
        TextView textView2;
        View.OnClickListener onClickListener;
        this.f48241l = jCCoreUserData;
        RequestManager with = Glide.with((FragmentActivity) this);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        sb.append(str2);
        sb.append(this.f48241l.getLogo());
        with.load(sb.toString()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(this.f48232c);
        this.f48232c.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (UserDetailActivity.this.f48241l != null) {
                    ArrayList<Object> arrayList = new ArrayList<>();
                    arrayList.add(!JCCoreHttpInterface.isNull(UserDetailActivity.this.f48241l.getLogo()) ? UserDetailActivity.this.f48241l.getLogo() : Integer.valueOf(C13465R.C13467drawable.jcchat_photo_right_circle));
                    UserDetailActivity.this.startActivity(new BGAPhotoPreviewActivity.IntentBuilder(UserDetailActivity.this).previewPhotosMulti(arrayList).build());
                }
            }
        });
        TextView textView3 = this.f48233d;
        textView3.setText(str2 + this.f48241l.getId());
        TextView textView4 = this.f48234e;
        textView4.setText(str2 + this.f48241l.getNickname());
        if (this.f48241l.getSex() == 1) {
            textView = this.f48235f;
            str = "男";
        } else if (this.f48241l.getSex() == 2) {
            textView = this.f48235f;
            str = "女";
        } else {
            this.f48241l.getSex();
            textView = this.f48235f;
            str = "保密";
        }
        textView.setText(str);
        TextView textView5 = this.f48236g;
        if (!JCCoreHttpInterface.isNull(this.f48241l.getBirthday())) {
            str2 = this.f48241l.getBirthday();
        }
        textView5.setText(str2);
        if (JCCoreInterface.getInstance().getJcCoreUserData().getId() == this.f48241l.getId()) {
            this.f48237h.setVisibility(8);
            this.f48238i.setVisibility(8);
            this.f48239j.setVisibility(8);
            this.f48240k.setVisibility(8);
            return;
        }
        if (JCCoreInterface.getInstance().getJcAppConfigData().getOpenFriend() != 1) {
            this.f48237h.setVisibility(8);
            this.f48238i.setVisibility(8);
            this.f48239j.setVisibility(8);
            this.f48240k.setVisibility(0);
            textView2 = this.f48240k;
            onClickListener = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UserDetailActivity userDetailActivity = UserDetailActivity.this;
                    userDetailActivity.f48231b.mo25949a(userDetailActivity.f48245p);
                }
            };
        } else if (this.f48241l.getFriendCount() > 0) {
            this.f48237h.setVisibility(0);
            this.f48238i.setVisibility(0);
            this.f48239j.setVisibility(8);
            this.f48240k.setVisibility(8);
            this.f48237h.setOnClickListener(this.f48242m);
            textView2 = this.f48238i;
            onClickListener = this.f48243n;
        } else {
            this.f48237h.setVisibility(8);
            this.f48238i.setVisibility(8);
            this.f48239j.setVisibility(0);
            this.f48240k.setVisibility(0);
            this.f48239j.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UserDetailActivity userDetailActivity = UserDetailActivity.this;
                    userDetailActivity.f48231b.mo25949a(userDetailActivity.f48244o);
                }
            });
            textView2 = this.f48240k;
            onClickListener = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UserDetailActivity userDetailActivity = UserDetailActivity.this;
                    userDetailActivity.f48231b.mo25949a(userDetailActivity.f48245p);
                }
            };
        }
        textView2.setOnClickListener(onClickListener);
    }

    @Override // com.toad.jcchat.p397a.AbstractC13495b
    /* renamed from: a */
    public void mo25622a(MsgServerPres msgServerPres) {
        if (msgServerPres.what.equals("friend-delete")) {
            if ((Tinode.TOPIC_USR_PREFIX + this.f48241l.getTinodeIdEncode()).equals(msgServerPres.src)) {
                m25624c();
            }
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13962q
    /* renamed from: b */
    public void mo25552b() {
        hideWwatDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13962q
    /* renamed from: b */
    public void mo25551b(final JCCoreUserData jCCoreUserData) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.UserDetailActivity.10
            @Override // java.lang.Runnable
            public void run() {
                UserDetailActivity.this.m25625a(jCCoreUserData);
            }
        });
    }

    /* renamed from: c */
    public void m25624c() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.UserDetailActivity.2
            @Override // java.lang.Runnable
            public void run() {
                C13991c.m25456c(UserDetailActivity.this, new DialogInterface.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailActivity.2.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        UserDetailActivity.this.finish();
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
        setContentView(C13465R.C13469layout.jcchat_activity_userdetail);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f48230a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("用户详情");
        long longExtra = getIntent().getLongExtra(TopicDb.COLUMN_NAME_USERID, -1L);
        if (longExtra == -1) {
            finish();
            return;
        }
        this.f48232c = (ImageView) findViewById(C13465R.C13468id.iv_logo);
        this.f48233d = (TextView) findViewById(C13465R.C13468id.tv_name);
        this.f48234e = (TextView) findViewById(C13465R.C13468id.tv_nickname);
        this.f48235f = (TextView) findViewById(C13465R.C13468id.tv_sex);
        this.f48236g = (TextView) findViewById(C13465R.C13468id.tv_birthday);
        this.f48237h = (TextView) findViewById(C13465R.C13468id.tv_chat);
        this.f48238i = (TextView) findViewById(C13465R.C13468id.tv_delete);
        this.f48239j = (TextView) findViewById(C13465R.C13468id.tv_add);
        this.f48240k = (TextView) findViewById(C13465R.C13468id.tv_quickchat);
        C13472a a = C13472a.m26100a();
        JCCoreUserData a2 = a.m26071a("" + longExtra);
        if (a2 != null) {
            m25625a(a2);
        }
        C13586q qVar = new C13586q(this, this);
        this.f48231b = qVar;
        qVar.mo25950a(longExtra);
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
