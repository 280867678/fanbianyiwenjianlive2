package com.one.cucumber.p292ui.usernotification;

import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.UserNotificationAdapter;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.PlacardBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.notification.NotificationBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p281db.DataDB;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.usernotification.UserNotificationActivity */
/* loaded from: classes4.dex */
public class UserNotificationActivity extends BackBaseActivity {

    /* renamed from: d */
    private SmartRefreshLayout f34329d;

    /* renamed from: e */
    private RecyclerView f34330e;

    /* renamed from: f */
    private ClassicsFooter f34331f;

    /* renamed from: g */
    private long f34332g;

    /* renamed from: h */
    private Gloading.Holder f34333h;

    /* renamed from: i */
    private UserNotificationAdapter f34334i;

    /* renamed from: j */
    private List<PlacardBean> f34335j = new ArrayList();

    /* renamed from: k */
    private ImageView f34336k;

    /* renamed from: l */
    private ImageView f34337l;

    /* renamed from: m */
    private ImageView f34338m;

    /* renamed from: n */
    private ImageView f34339n;

    /* renamed from: o */
    private ImageView f34340o;

    /* renamed from: p */
    private ImageView f34341p;

    /* renamed from: q */
    private UserInfoBean f34342q;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null) {
            this.f34332g = l.getUserId();
            this.f34334i.m41689a(this.f34332g);
        }
        this.f34341p.setVisibility(C10633an.m36595a().m36568e(C8911g.f29044ae) ? 0 : 4);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f34333h = Gloading.inject(this.f34329d).withRetry(new Runnable() { // from class: com.one.cucumber.ui.usernotification.UserNotificationActivity.1
            @Override // java.lang.Runnable
            public void run() {
                if (C10680c.m36261w()) {
                    UserNotificationActivity.this.showWaitingDialog();
                    UserNotificationActivity.this.m37847d();
                }
            }
        });
        this.f34333h.showLoading();
        this.f34329d.mo33364c(true);
        this.f34329d.mo33368b(false);
        this.f34329d.mo33353f(true);
        this.f34329d.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.ui.usernotification.UserNotificationActivity.2
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.usernotification.UserNotificationActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        UserNotificationActivity.this.m37849c();
                    }
                }, 500L);
            }
        });
        this.f34331f = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
        this.f34331f.mo33243b(getResources().getColor(C8607R.color.theme));
        m37845e();
        m37849c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37849c() {
        m37841g();
        m37847d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m37847d() {
        C8940b.m41306a(C8915i.f29130Z, PlacardBean.class).m41253a(new RequestCallback<PlacardBean>() { // from class: com.one.cucumber.ui.usernotification.UserNotificationActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<PlacardBean> baseModel2, boolean z) {
                UserNotificationActivity.this.f34335j = baseModel2.dataList;
                if (UserNotificationActivity.this.f34335j == null || UserNotificationActivity.this.f34335j.size() == 0) {
                    UserNotificationActivity.this.f34333h.showEmpty();
                    return;
                }
                UserNotificationActivity.this.f34333h.showLoadSuccess();
                DataDB a = DataDB.m41330a();
                for (PlacardBean placardBean : UserNotificationActivity.this.f34335j) {
                    if (TextUtils.equals("1", a.m41324a(String.valueOf(placardBean.getId()), true))) {
                        placardBean.setIsNew(0);
                    } else {
                        placardBean.setIsNew(1);
                    }
                }
                UserNotificationActivity.this.f34334i.setNewData(UserNotificationActivity.this.f34335j);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                UserNotificationActivity.this.f34333h.showEmpty();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                UserNotificationActivity.this.f34329d.mo33366c();
                UserNotificationActivity.this.f34329d.mo33363d();
            }
        });
    }

    /* renamed from: e */
    private void m37845e() {
        this.f34330e.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f34334i = new UserNotificationAdapter(this);
        this.f34330e.setAdapter(this.f34334i);
        this.f34332g = 0L;
        this.f34342q = C10633an.m36595a().m36558l();
        UserInfoBean userInfoBean = this.f34342q;
        if (userInfoBean != null) {
            this.f34332g = userInfoBean.getUserId();
            this.f34334i.m41689a(this.f34332g);
            return;
        }
        m37843f();
    }

    /* renamed from: f */
    private void m37843f() {
        C8940b.m41306a(C8915i.f29165ah, UserInfoBean.class).m41253a(new RequestCallback<UserInfoBean>() { // from class: com.one.cucumber.ui.usernotification.UserNotificationActivity.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserInfoBean> baseModel2, boolean z) {
                UserInfoBean userInfoBean = baseModel2.dataList.get(0);
                C10633an.m36595a().m36587a(userInfoBean);
                UserNotificationActivity.this.f34332g = userInfoBean.getUserId();
                UserNotificationActivity.this.f34334i.m41689a(UserNotificationActivity.this.f34332g);
            }
        });
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.function_notification;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_user_notification;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(this.f34336k, this.f34338m, this.f34340o);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.iv_fans) {
            this.f34337l.setVisibility(8);
            C8932e.m41311a("通知", C9025c.C9102z.C9113k.f30174f, C9025c.C9102z.C9113k.f30174f);
            FansListActivity.m37913a(this, this.f34342q.getMyInviteCode(), C9025c.C9052b.C9055c.f29873c);
        } else if (id == C8607R.C8610id.iv_like) {
            this.f34339n.setVisibility(8);
            C8932e.m41311a("通知", C9025c.C9102z.C9113k.f30175g, C9025c.C9102z.C9113k.f30175g);
            LikeListActivity.m37890a(this);
        } else if (id == C8607R.C8610id.iv_comment) {
            this.f34341p.setVisibility(8);
            C8932e.m41311a("通知", C9025c.C9102z.C9113k.f30176h, C9025c.C9102z.C9113k.f30176h);
            UserMessageActivity.m37872a(this);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34329d = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f34330e = (RecyclerView) findViewById(C8607R.C8610id.recyclerview_user_notification);
        this.f34331f = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
        this.f34336k = (ImageView) findViewById(C8607R.C8610id.iv_fans);
        this.f34337l = (ImageView) findViewById(C8607R.C8610id.iv_fans_red);
        this.f34338m = (ImageView) findViewById(C8607R.C8610id.iv_like);
        this.f34339n = (ImageView) findViewById(C8607R.C8610id.iv_like_red);
        this.f34340o = (ImageView) findViewById(C8607R.C8610id.iv_comment);
        this.f34341p = (ImageView) findViewById(C8607R.C8610id.iv_comment_red);
    }

    /* renamed from: g */
    private void m37841g() {
        C9314l.m40425a(this.mContext, C8915i.f29264ca, new TypeToken<HttpResult<ArrayList<NotificationBean>>>() { // from class: com.one.cucumber.ui.usernotification.UserNotificationActivity.6
        }.getType(), (Map<String, Object>) null, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<NotificationBean>>() { // from class: com.one.cucumber.ui.usernotification.UserNotificationActivity.5
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<NotificationBean>> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<NotificationBean>> httpResult) {
                NotificationBean notificationBean;
                ArrayList<NotificationBean> arrayList = httpResult.data;
                if (arrayList != null && arrayList.size() != 0 && (notificationBean = arrayList.get(0)) != null) {
                    if (notificationBean.getHasAnswer() == 1) {
                        UserNotificationActivity.this.f34341p.setVisibility(0);
                    }
                    if (notificationBean.getHasAttention() == 1) {
                        UserNotificationActivity.this.f34337l.setVisibility(0);
                    }
                    notificationBean.getHasUp();
                    if (notificationBean.getHasFavo() == 1) {
                        UserNotificationActivity.this.f34339n.setVisibility(0);
                    }
                }
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                UserNotificationActivity.this.f34333h.showNetError();
            }
        });
    }
}
