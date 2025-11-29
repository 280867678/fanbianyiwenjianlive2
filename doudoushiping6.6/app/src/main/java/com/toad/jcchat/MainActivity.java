package com.toad.jcchat;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.design.internal.BottomNavigationItemView;
import android.support.design.widget.BottomNavigationView;
import android.support.p019v4.app.FragmentTransaction;
import android.support.p022v7.widget.Toolbar;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.network.NetBroadcastReceiver;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.toad.jcchat.main.AbstractC13717a;
import com.toad.jcchat.main.FriendFragment;
import com.toad.jcchat.main.NewsFragment;
import com.toad.jcchat.main.NewsMaterialSearchView;
import com.toad.jcchat.main.WodeFragment;
import com.toad.jcchat.p397a.AbstractC13497d;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.p398b.AbstractC13504ab;
import com.toad.jcchat.p398b.C13505ac;
import com.toad.jcchat.view.CacheSetActivity;
import com.toad.jcchat.view.FriendRequestListActivity;
import com.toad.jcchat.view.GroupCreateSelectMenberActivity;
import com.toad.jcchat.view.GroupListActivity;
import com.toad.jcchat.view.MessageActivity;
import com.toad.jcchat.view.NotifiActivity;
import com.toad.jcchat.view.PersonSetActivity;
import com.toad.jcchat.view.PersonSetReadActivity;
import com.toad.jcchat.view.PowerActivity;
import com.toad.jcchat.view.SearchFriendGroupActivity;
import com.toad.jcchat.view.UserDetailActivity;
import com.toad.jcchat.widgets.WorldChatView;
import java.util.ArrayList;
import p477jc.badgeview.Badge;
import p477jc.badgeview.QBadgeView;

/* loaded from: classes5.dex */
public class MainActivity extends JCCoreBasicActivity implements AbstractC13497d, AbstractC13717a {

    /* renamed from: a */
    BottomNavigationView f47046a;

    /* renamed from: b */
    BottomNavigationItemView f47047b;

    /* renamed from: c */
    BottomNavigationItemView f47048c;

    /* renamed from: d */
    Badge f47049d;

    /* renamed from: e */
    Badge f47050e;

    /* renamed from: f */
    Toolbar f47051f;

    /* renamed from: g */
    NewsMaterialSearchView f47052g;

    /* renamed from: h */
    MenuItem f47053h;

    /* renamed from: i */
    MenuItem f47054i;

    /* renamed from: j */
    MenuItem f47055j;

    /* renamed from: k */
    MenuItem f47056k;

    /* renamed from: l */
    NewsFragment f47057l;

    /* renamed from: m */
    FriendFragment f47058m;

    /* renamed from: n */
    WodeFragment f47059n;

    /* renamed from: o */
    public AbstractC13504ab f47060o;

    /* renamed from: p */
    WorldChatView f47061p;

    /* renamed from: q */
    int f47062q;

    /* renamed from: r */
    private BottomNavigationView.AbstractC0371b f47063r = new BottomNavigationView.AbstractC0371b() { // from class: com.toad.jcchat.MainActivity.1
        @Override // android.support.design.widget.BottomNavigationView.AbstractC0371b
        /* renamed from: a */
        public boolean mo26101a(@AbstractC0208af MenuItem menuItem) {
            if (menuItem.getItemId() == C13465R.C13468id.navigation_news) {
                MainActivity.this.getSupportActionBar().setTitle("消息");
                MainActivity.this.f47053h.setVisible(true);
                MainActivity.this.m26112a(0);
                return true;
            } else if (menuItem.getItemId() == C13465R.C13468id.navigation_haoyou) {
                MainActivity.this.getSupportActionBar().setTitle("好友");
                MainActivity.this.f47053h.setVisible(true);
                MainActivity.this.f47054i.setVisible(false);
                MainActivity.this.m26112a(1);
                return true;
            } else if (menuItem.getItemId() != C13465R.C13468id.navigation_wode) {
                return false;
            } else {
                MainActivity.this.getSupportActionBar().setTitle("我的");
                MainActivity.this.f47053h.setVisible(false);
                MainActivity.this.f47054i.setVisible(false);
                MainActivity.this.m26112a(2);
                return true;
            }
        }
    };

    /* renamed from: a */
    public void m26113a() {
        if (JCCoreInterface.getInstance().getJcConfigData().getJcInitData().getOpenPersonalInf() == 1) {
            startActivityForResult(new Intent(this, PersonSetActivity.class), 101);
        } else {
            startActivity(new Intent(this, PersonSetReadActivity.class));
        }
    }

    /* renamed from: a */
    public void m26112a(int i) {
        this.f47052g.m25794f();
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        if (i == 0) {
            beginTransaction.show(this.f47057l);
            beginTransaction.hide(this.f47058m);
        } else if (i == 1) {
            beginTransaction.hide(this.f47057l);
            beginTransaction.show(this.f47058m);
        } else {
            beginTransaction.hide(this.f47057l);
            beginTransaction.hide(this.f47058m);
            beginTransaction.show(this.f47059n);
            beginTransaction.commit();
        }
        beginTransaction.hide(this.f47059n);
        beginTransaction.commit();
    }

    /* renamed from: a */
    public void m26111a(JCCoreUserData jCCoreUserData) {
        Intent intent = new Intent(this, UserDetailActivity.class);
        intent.putExtra(TopicDb.COLUMN_NAME_USERID, jCCoreUserData.getId());
        startActivity(intent);
    }

    /* renamed from: b */
    public void m26110b() {
        startActivity(new Intent(this, PowerActivity.class));
    }

    /* renamed from: b */
    public void m26109b(int i) {
        this.f47049d.setBadgeNumber(i);
    }

    /* renamed from: c */
    public void m26108c() {
        startActivity(new Intent(this, SearchFriendGroupActivity.class));
    }

    /* renamed from: c */
    public void m26107c(int i) {
        Badge badge = this.f47050e;
        if (badge != null) {
            badge.setBadgeNumber(i);
        }
    }

    /* renamed from: d */
    public void m26106d() {
        startActivity(new Intent(this, FriendRequestListActivity.class));
    }

    @Override // com.toad.jcchat.p397a.AbstractC13497d
    /* renamed from: d */
    public void mo25835d(final int i) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.MainActivity.8
            @Override // java.lang.Runnable
            public void run() {
                MainActivity.this.m26107c(i);
            }
        });
    }

    /* renamed from: e */
    public void m26105e() {
        startActivity(new Intent(this, GroupListActivity.class));
    }

    /* renamed from: f */
    public void m26104f() {
        startActivity(new Intent(this, GroupCreateSelectMenberActivity.class));
    }

    /* renamed from: g */
    public void m26103g() {
        startActivity(new Intent(this, CacheSetActivity.class));
    }

    /* renamed from: h */
    public void m26102h() {
        startActivity(new Intent(this, NotifiActivity.class));
    }

    @Override // com.toad.jcchat.main.AbstractC13717a
    /* renamed from: i */
    public void mo25772i() {
        hideLoadingDialog();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 101 && i2 == -1) {
            this.f47059n.m25773b();
        } else if (i == 9999 && i2 == -1) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS");
            if (stringArrayListExtra != null && stringArrayListExtra.size() > 0) {
                String str = stringArrayListExtra.get(0);
                if (!TextUtils.isEmpty(str)) {
                    this.f47052g.m25808a((CharSequence) str, false);
                    return;
                }
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f47052g.m25798d()) {
            this.f47052g.m25794f();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(JCCoreInterface.getInstance().getJcAppConfigData().getOpenFriend() == 1 ? C13465R.C13469layout.jcchat_activity_main : C13465R.C13469layout.jcchat_activity_main_nofriend);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47051f = toolbar;
        setSupportActionBar(toolbar);
        TextView textView = (TextView) findViewById(C13465R.C13468id.tv_title);
        this.f47062q = JCUtil.getScreenWidth(this) / 6;
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("消息");
        this.f47061p = (WorldChatView) findViewById(C13465R.C13468id.layout_worldview);
        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(C13465R.C13468id.nav_view);
        this.f47046a = bottomNavigationView;
        bottomNavigationView.setItemIconTintList(null);
        this.f47046a.setOnNavigationItemSelectedListener(this.f47063r);
        this.f47047b = (BottomNavigationItemView) this.f47046a.findViewById(C13465R.C13468id.navigation_news);
        this.f47048c = (BottomNavigationItemView) this.f47046a.findViewById(C13465R.C13468id.navigation_haoyou);
        BottomNavigationItemView bottomNavigationItemView = (BottomNavigationItemView) this.f47046a.findViewById(C13465R.C13468id.navigation_wode);
        FrameLayout frameLayout = (FrameLayout) this.f47046a.findViewById(C13465R.C13468id.layout_content);
        QBadgeView qBadgeView = new QBadgeView(this);
        this.f47049d = qBadgeView;
        qBadgeView.bindTarget(this.f47047b).setShowShadow(true).setBadgeGravity(8388659).setGravityOffset(this.f47062q, 0.0f, false).setBadgeNumber(0);
        this.f47049d.setBadgeBackgroundColor(Color.parseColor("#FF5224"));
        if (this.f47048c != null) {
            QBadgeView qBadgeView2 = new QBadgeView(this);
            this.f47050e = qBadgeView2;
            qBadgeView2.bindTarget(this.f47048c).setShowShadow(true).setBadgeGravity(8388659).setGravityOffset(this.f47062q, 0.0f, false).setBadgeNumber(0);
            this.f47050e.setBadgeBackgroundColor(Color.parseColor("#FF5224"));
        }
        new QBadgeView(this);
        NewsMaterialSearchView newsMaterialSearchView = (NewsMaterialSearchView) findViewById(C13465R.C13468id.search_view);
        this.f47052g = newsMaterialSearchView;
        newsMaterialSearchView.setVoiceSearch(false);
        this.f47052g.setCursorDrawable(C13465R.C13467drawable.jcchat_custom_cursor);
        this.f47052g.setEllipsize(true);
        this.f47052g.setOnSearchViewListener(new NewsMaterialSearchView.AbstractC13702b() { // from class: com.toad.jcchat.MainActivity.2
            @Override // com.toad.jcchat.main.NewsMaterialSearchView.AbstractC13702b
            /* renamed from: a */
            public void mo25782a() {
                MainActivity.this.getSupportActionBar().hide();
                MainActivity.this.f47046a.setVisibility(8);
            }

            @Override // com.toad.jcchat.main.NewsMaterialSearchView.AbstractC13702b
            /* renamed from: b */
            public void mo25781b() {
                MainActivity.this.getSupportActionBar().show();
                MainActivity.this.f47046a.setVisibility(0);
            }
        });
        this.f47052g.setHint("请输入关键字搜索");
        this.f47052g.setActivity(this);
        C13505ac acVar = new C13505ac(this, this);
        this.f47060o = acVar;
        acVar.mo26015b(this);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        if (bundle == null) {
            this.f47057l = NewsFragment.m25825a();
            this.f47058m = FriendFragment.m25842a();
            this.f47059n = WodeFragment.m25774a();
            beginTransaction.add(C13465R.C13468id.layout_content, this.f47057l, NewsFragment.class.getName());
            beginTransaction.add(C13465R.C13468id.layout_content, this.f47058m, FriendFragment.class.getName());
            beginTransaction.add(C13465R.C13468id.layout_content, this.f47059n, WodeFragment.class.getName());
        } else {
            this.f47057l = (NewsFragment) getSupportFragmentManager().findFragmentByTag(NewsFragment.class.getName());
            this.f47058m = (FriendFragment) getSupportFragmentManager().findFragmentByTag(FriendFragment.class.getName());
            this.f47059n = (WodeFragment) getSupportFragmentManager().findFragmentByTag(WodeFragment.class.getName());
        }
        beginTransaction.show(this.f47057l);
        beginTransaction.hide(this.f47058m);
        beginTransaction.hide(this.f47059n);
        beginTransaction.commit();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C13465R.C13470menu.jcchat_menu_news, menu);
        MenuItem findItem = menu.findItem(C13465R.C13468id.action_search);
        this.f47053h = findItem;
        this.f47052g.setMenuItem(findItem);
        MenuItem findItem2 = menu.findItem(C13465R.C13468id.action_earth);
        this.f47054i = findItem2;
        findItem2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jcchat.MainActivity.3
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                Topic topic;
                AbstractC13499f fVar;
                MainActivity mainActivity;
                C13472a aVar;
                if (MainActivity.this.f47059n.isVisible()) {
                    topic = C13472a.m26100a().m26054e();
                    if (topic == null) {
                        return false;
                    }
                    aVar = C13472a.m26100a();
                    mainActivity = MainActivity.this;
                    fVar = new AbstractC13499f() { // from class: com.toad.jcchat.MainActivity.3.1
                        @Override // com.toad.jcchat.p397a.AbstractC13499f
                        /* renamed from: a */
                        public void mo25620a() {
                            MainActivity.this.startActivity(new Intent(MainActivity.this, MessageActivity.class));
                        }

                        @Override // com.toad.jcchat.p397a.AbstractC13499f
                        /* renamed from: a */
                        public void mo25619a(int i, String str) {
                            JCCoreApplication.showJcToast(str);
                        }
                    };
                } else {
                    topic = C13472a.m26100a().m26054e();
                    if (topic == null) {
                        return false;
                    }
                    aVar = C13472a.m26100a();
                    mainActivity = MainActivity.this;
                    fVar = new AbstractC13499f() { // from class: com.toad.jcchat.MainActivity.3.2
                        @Override // com.toad.jcchat.p397a.AbstractC13499f
                        /* renamed from: a */
                        public void mo25620a() {
                            MainActivity.this.startActivity(new Intent(MainActivity.this, MessageActivity.class));
                        }

                        @Override // com.toad.jcchat.p397a.AbstractC13499f
                        /* renamed from: a */
                        public void mo25619a(int i, String str) {
                            JCCoreApplication.showJcToast(str);
                        }
                    };
                }
                aVar.m26063b(mainActivity, topic, fVar);
                return false;
            }
        });
        menu.findItem(C13465R.C13468id.action_add);
        this.f47055j = menu.findItem(C13465R.C13468id.action_add_group);
        MenuItem findItem3 = menu.findItem(C13465R.C13468id.action_add_friend);
        this.f47056k = findItem3;
        findItem3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jcchat.MainActivity.4
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                MainActivity.this.m26108c();
                return false;
            }
        });
        this.f47055j.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jcchat.MainActivity.5
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                MainActivity.this.m26104f();
                return false;
            }
        });
        if (JCCoreInterface.getInstance().getJcAppConfigData().getOpenFriend() != 1) {
            this.f47056k.setVisible(true);
            this.f47056k.setTitle("搜索玩家");
            this.f47055j.setVisible(false);
        } else {
            this.f47056k.setVisible(true);
            this.f47056k.setTitle("搜索好友");
            this.f47055j.setVisible(true);
            this.f47055j.setTitle("发起群聊");
        }
        JCCoreInterface.getInstance().getJcCoreUserData().getButton();
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        JCCoreInterface.getInstance().jcLogout(null);
        NetBroadcastReceiver.setListener(null);
        JCCoreHttpInterface.getInstance().loginOut(new RequestCallback() { // from class: com.toad.jcchat.MainActivity.7
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                JCCoreInterface.getInstance().jcHttpLogout(null);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                JCCoreInterface.getInstance().jcHttpLogout(null);
            }
        });
        JCCoreInterface.getInstance().forceOut();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.f47052g.m25814a();
        if (this.f47061p.getVisibility() == 0) {
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.MainActivity.6
                @Override // java.lang.Runnable
                public void run() {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.f47061p.m25536a(mainActivity);
                }
            }, C6676a.f21793f);
        }
        super.onResume();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
