package com.toad.jcchat.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.FragmentActivity;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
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
import java.util.ArrayList;
import p477jc.glide.Glide;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;
import p477jc.photopicker.activity.BGAPhotoPreviewActivity;

/* loaded from: classes5.dex */
public class UserDetailFriendRequestActivity extends JCCoreBasicActivity implements AbstractC13495b, AbstractC13961p {

    /* renamed from: a */
    Toolbar f48263a;

    /* renamed from: b */
    AbstractC13511ai f48264b;

    /* renamed from: c */
    ImageView f48265c;

    /* renamed from: d */
    TextView f48266d;

    /* renamed from: e */
    TextView f48267e;

    /* renamed from: f */
    TextView f48268f;

    /* renamed from: g */
    TextView f48269g;

    /* renamed from: h */
    TextView f48270h;

    /* renamed from: i */
    TextView f48271i;

    /* renamed from: j */
    TextView f48272j;

    /* renamed from: k */
    TextView f48273k;

    /* renamed from: l */
    TextView f48274l;

    /* renamed from: m */
    TextView f48275m;

    /* renamed from: n */
    JCCoreUserData f48276n;

    /* renamed from: o */
    FriendRequestBean f48277o;

    /* renamed from: p */
    RelativeLayout f48278p;

    /* renamed from: q */
    Switch f48279q;

    /* renamed from: r */
    boolean f48280r = false;

    /* renamed from: s */
    public View.OnClickListener f48281s = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.12
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDetailFriendRequestActivity userDetailFriendRequestActivity = UserDetailFriendRequestActivity.this;
            if (userDetailFriendRequestActivity.f48276n != null) {
                userDetailFriendRequestActivity.mo25557a();
                C13472a a = C13472a.m26100a();
                UserDetailFriendRequestActivity userDetailFriendRequestActivity2 = UserDetailFriendRequestActivity.this;
                a.m26088a(userDetailFriendRequestActivity2, userDetailFriendRequestActivity2.f48276n, new AbstractC13499f() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.12.1
                    @Override // com.toad.jcchat.p397a.AbstractC13499f
                    /* renamed from: a */
                    public void mo25620a() {
                        UserDetailFriendRequestActivity.this.startActivity(new Intent(UserDetailFriendRequestActivity.this, MessageActivity.class));
                        UserDetailFriendRequestActivity.this.mo25555b();
                    }

                    @Override // com.toad.jcchat.p397a.AbstractC13499f
                    /* renamed from: a */
                    public void mo25619a(int i, String str) {
                        JCCoreApplication.showJcToast(str);
                        UserDetailFriendRequestActivity.this.mo25555b();
                    }
                });
            }
        }
    };

    /* renamed from: t */
    public View.OnClickListener f48282t = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.13
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDetailFriendRequestActivity userDetailFriendRequestActivity = UserDetailFriendRequestActivity.this;
            if (userDetailFriendRequestActivity.f48276n != null) {
                C13991c.m25465a(userDetailFriendRequestActivity, new DialogInterface.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.13.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        UserDetailFriendRequestActivity.this.f48264b.mo25955a();
                    }
                });
            }
        }
    };

    /* renamed from: u */
    public View.OnClickListener f48283u = new View$OnClickListenerC139352();

    /* renamed from: com.toad.jcchat.view.UserDetailFriendRequestActivity$2 */
    /* loaded from: classes5.dex */
    class View$OnClickListenerC139352 implements View.OnClickListener {
        View$OnClickListenerC139352() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDetailFriendRequestActivity.this.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    JCCoreUserData jCCoreUserData = UserDetailFriendRequestActivity.this.f48276n;
                    if (jCCoreUserData != null) {
                        if (jCCoreUserData.getAllowStranger() != 1) {
                            JCCoreApplication.showJcToast("该用户禁用临时会话");
                            return;
                        }
                        UserDetailFriendRequestActivity.this.mo25557a();
                        C13472a a = C13472a.m26100a();
                        UserDetailFriendRequestActivity userDetailFriendRequestActivity = UserDetailFriendRequestActivity.this;
                        a.m26088a(userDetailFriendRequestActivity, userDetailFriendRequestActivity.f48276n, new AbstractC13499f() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.2.1.1
                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25620a() {
                                UserDetailFriendRequestActivity.this.mo25555b();
                                UserDetailFriendRequestActivity.this.startActivity(new Intent(UserDetailFriendRequestActivity.this, MessageActivity.class));
                            }

                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25619a(int i, String str) {
                                JCCoreApplication.showJcToast(str);
                                UserDetailFriendRequestActivity.this.mo25555b();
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
    public void m25623a(JCCoreUserData jCCoreUserData) {
        TextView textView;
        String str;
        TextView textView2;
        View.OnClickListener onClickListener;
        this.f48276n = jCCoreUserData;
        RequestManager with = Glide.with((FragmentActivity) this);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        sb.append(str2);
        sb.append(this.f48276n.getLogo());
        with.load(sb.toString()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(this.f48265c);
        this.f48265c.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (UserDetailFriendRequestActivity.this.f48276n != null) {
                    ArrayList<Object> arrayList = new ArrayList<>();
                    arrayList.add(!JCCoreHttpInterface.isNull(UserDetailFriendRequestActivity.this.f48276n.getLogo()) ? UserDetailFriendRequestActivity.this.f48276n.getLogo() : Integer.valueOf(C13465R.C13467drawable.jcchat_photo_right_circle));
                    UserDetailFriendRequestActivity.this.startActivity(new BGAPhotoPreviewActivity.IntentBuilder(UserDetailFriendRequestActivity.this).previewPhotosMulti(arrayList).build());
                }
            }
        });
        TextView textView3 = this.f48266d;
        textView3.setText(str2 + this.f48276n.getId());
        TextView textView4 = this.f48267e;
        textView4.setText(str2 + this.f48276n.getNickname());
        if (this.f48276n.getSex() == 1) {
            textView = this.f48268f;
            str = "男";
        } else if (this.f48276n.getSex() == 2) {
            textView = this.f48268f;
            str = "女";
        } else {
            this.f48276n.getSex();
            textView = this.f48268f;
            str = "保密";
        }
        textView.setText(str);
        TextView textView5 = this.f48269g;
        if (!JCCoreHttpInterface.isNull(this.f48276n.getBirthday())) {
            str2 = this.f48276n.getBirthday();
        }
        textView5.setText(str2);
        if (this.f48280r) {
            this.f48270h.setVisibility(0);
            this.f48271i.setVisibility(0);
            this.f48273k.setVisibility(8);
            this.f48274l.setVisibility(8);
            this.f48272j.setVisibility(8);
            this.f48275m.setVisibility(8);
            this.f48270h.setOnClickListener(this.f48281s);
            textView2 = this.f48271i;
            onClickListener = this.f48282t;
        } else {
            this.f48270h.setVisibility(8);
            this.f48271i.setVisibility(8);
            if (this.f48277o.getStatus() == 1) {
                this.f48273k.setVisibility(0);
                this.f48274l.setVisibility(0);
                this.f48272j.setVisibility(0);
                this.f48275m.setVisibility(8);
                this.f48273k.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        UserDetailFriendRequestActivity userDetailFriendRequestActivity = UserDetailFriendRequestActivity.this;
                        userDetailFriendRequestActivity.f48264b.mo25954a(2, userDetailFriendRequestActivity.f48277o);
                    }
                });
                this.f48274l.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        UserDetailFriendRequestActivity userDetailFriendRequestActivity = UserDetailFriendRequestActivity.this;
                        userDetailFriendRequestActivity.f48264b.mo25954a(3, userDetailFriendRequestActivity.f48277o);
                    }
                });
                textView2 = this.f48272j;
                onClickListener = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.8
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        UserDetailFriendRequestActivity userDetailFriendRequestActivity = UserDetailFriendRequestActivity.this;
                        userDetailFriendRequestActivity.f48264b.mo25953a(userDetailFriendRequestActivity.f48283u);
                    }
                };
            } else if (this.f48277o.getStatus() == 2) {
                this.f48273k.setVisibility(8);
                this.f48274l.setVisibility(8);
                this.f48272j.setVisibility(0);
                this.f48275m.setVisibility(0);
                this.f48275m.setText("已添加");
                textView2 = this.f48272j;
                onClickListener = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.9
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        UserDetailFriendRequestActivity userDetailFriendRequestActivity = UserDetailFriendRequestActivity.this;
                        userDetailFriendRequestActivity.f48264b.mo25953a(userDetailFriendRequestActivity.f48283u);
                    }
                };
            } else if (this.f48277o.getStatus() == 3) {
                this.f48273k.setVisibility(8);
                this.f48274l.setVisibility(8);
                this.f48272j.setVisibility(0);
                this.f48275m.setVisibility(0);
                this.f48275m.setText("已忽略");
                textView2 = this.f48272j;
                onClickListener = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.10
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        UserDetailFriendRequestActivity userDetailFriendRequestActivity = UserDetailFriendRequestActivity.this;
                        userDetailFriendRequestActivity.f48264b.mo25953a(userDetailFriendRequestActivity.f48283u);
                    }
                };
            } else if (this.f48277o.getStatus() == 4) {
                this.f48273k.setVisibility(8);
                this.f48274l.setVisibility(8);
                this.f48272j.setVisibility(0);
                this.f48275m.setVisibility(0);
                this.f48275m.setText("被删除");
                textView2 = this.f48272j;
                onClickListener = new View.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.11
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        UserDetailFriendRequestActivity userDetailFriendRequestActivity = UserDetailFriendRequestActivity.this;
                        userDetailFriendRequestActivity.f48264b.mo25953a(userDetailFriendRequestActivity.f48283u);
                    }
                };
            } else {
                this.f48273k.setVisibility(8);
                this.f48274l.setVisibility(8);
                this.f48272j.setVisibility(8);
                this.f48275m.setVisibility(8);
                return;
            }
        }
        textView2.setOnClickListener(onClickListener);
    }

    @Override // com.toad.jcchat.p397a.AbstractC13495b
    /* renamed from: a */
    public void mo25622a(MsgServerPres msgServerPres) {
        if (msgServerPres.what.equals("friend-delete")) {
            if ((Tinode.TOPIC_USR_PREFIX + this.f48276n.getTinodeIdEncode()).equals(msgServerPres.src)) {
                m25621c();
            }
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13961p
    /* renamed from: a */
    public void mo25556a(FriendRequestBean friendRequestBean) {
        if (friendRequestBean.getStatus() == 2) {
            this.f48280r = true;
        }
        this.f48277o = friendRequestBean;
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.4
            @Override // java.lang.Runnable
            public void run() {
                UserDetailFriendRequestActivity userDetailFriendRequestActivity = UserDetailFriendRequestActivity.this;
                userDetailFriendRequestActivity.mo25554b(userDetailFriendRequestActivity.f48276n);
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
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.3
            @Override // java.lang.Runnable
            public void run() {
                UserDetailFriendRequestActivity.this.m25623a(jCCoreUserData);
            }
        });
    }

    /* renamed from: c */
    public void m25621c() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.5
            @Override // java.lang.Runnable
            public void run() {
                C13991c.m25456c(UserDetailFriendRequestActivity.this, new DialogInterface.OnClickListener() { // from class: com.toad.jcchat.view.UserDetailFriendRequestActivity.5.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        UserDetailFriendRequestActivity.this.finish();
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
        setContentView(C13465R.C13469layout.jcchat_activity_userdetail_friendrequest);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f48263a = toolbar;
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
        this.f48277o = (FriendRequestBean) serializableExtra;
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C13465R.C13468id.layout_remark);
        this.f48278p = relativeLayout;
        relativeLayout.setVisibility(8);
        Switch r4 = (Switch) findViewById(C13465R.C13468id.sw_blacklist);
        this.f48279q = r4;
        r4.setVisibility(8);
        this.f48275m = (TextView) findViewById(C13465R.C13468id.tv_dealed);
        this.f48265c = (ImageView) findViewById(C13465R.C13468id.iv_logo);
        this.f48266d = (TextView) findViewById(C13465R.C13468id.tv_name);
        this.f48267e = (TextView) findViewById(C13465R.C13468id.tv_nickname);
        this.f48268f = (TextView) findViewById(C13465R.C13468id.tv_sex);
        this.f48269g = (TextView) findViewById(C13465R.C13468id.tv_birthday);
        this.f48270h = (TextView) findViewById(C13465R.C13468id.tv_chat);
        this.f48271i = (TextView) findViewById(C13465R.C13468id.tv_delete);
        this.f48272j = (TextView) findViewById(C13465R.C13468id.tv_quickchat);
        this.f48273k = (TextView) findViewById(C13465R.C13468id.tv_passFriendRequest);
        this.f48274l = (TextView) findViewById(C13465R.C13468id.tv_overLook);
        C13472a a = C13472a.m26100a();
        JCCoreUserData b = a.m26060b("" + this.f48277o.getApplicantEncodeId());
        if (b != null) {
            this.f48280r = true;
            m25623a(b);
        }
        C13579p pVar = new C13579p(this, this);
        this.f48264b = pVar;
        pVar.mo25952a(this.f48277o.getApplicantEncodeId());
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
