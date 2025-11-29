package com.one.cucumber.p292ui.mine;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.app.NotificationCompat;
import android.support.p019v4.app.NotificationManagerCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.TaskListBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.MainEvent;
import com.one.cucumber.main.C9235b;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p278c.C8866a;
import com.one.cucumber.p278c.p279a.AbstractC8875c;
import com.one.cucumber.p278c.p279a.AbstractC8877e;
import com.one.cucumber.p278c.p279a.C8876d;
import com.one.cucumber.p278c.p279a.RunnableC8882g;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.login.BindPhoneActivity;
import com.one.cucumber.p292ui.login.PhoneSignVerificationActivity;
import com.one.cucumber.p292ui.login.UserRegistrationActivity;
import com.one.cucumber.p292ui.mine.TaskActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.receiver.NotifyClickReceiver;
import com.one.cucumber.utils.C10629aj;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.tbruyelle.rxpermissions2.RxPermissions;
import de.greenrobot.event.EventBus;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.File;
import java.util.Collection;
import java.util.List;
import org.xutils.C21620x;
import org.xutils.common.Callback;
import org.xutils.http.RequestParams;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.ui.mine.TaskActivity */
/* loaded from: classes4.dex */
public class TaskActivity extends BaseActivity implements AbstractC8875c, AbstractC8877e {

    /* renamed from: a */
    private TextView f33243a;

    /* renamed from: b */
    private TextView f33244b;

    /* renamed from: c */
    private TextView f33245c;

    /* renamed from: d */
    private RecyclerView f33246d;

    /* renamed from: e */
    private RecyclerView f33247e;

    /* renamed from: f */
    private RunnableC8882g f33248f;

    /* renamed from: g */
    private BaseQuickAdapter<TaskListBean.DayTaskBean, BaseViewHolder> f33249g;

    /* renamed from: h */
    private BaseQuickAdapter<TaskListBean.OnceTaskBean, BaseViewHolder> f33250h;

    /* renamed from: i */
    private int f33251i;

    /* renamed from: j */
    private int f33252j;

    /* renamed from: k */
    private NotificationManagerCompat f33253k;

    /* renamed from: l */
    private NotificationCompat.Builder f33254l;

    /* renamed from: m */
    private int f33255m = 701;

    /* renamed from: n */
    private boolean f33256n = false;
    @SuppressLint({"SdCardPath"})

    /* renamed from: o */
    private String f33257o = "/sdcard/Download/game.apk";

    /* renamed from: p */
    private C8876d f33258p;

    /* renamed from: q */
    private UserInfoBean f33259q;

    /* renamed from: r */
    private BaseModel2<TaskListBean> f33260r;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m38853a(int i, int i2) {
        return i2 == 0 ? i == 0 ? "去签到" : i == 1 ? "去点击" : i == 2 ? "去观影" : i == 3 ? "去观看" : i == 4 ? "去发言" : i == 5 ? "去分享" : i == 6 ? "去绑定" : i == 7 ? "去填写" : i == 8 ? "去下载" : i == 9 ? "去完善" : i == 10 ? "去送礼" : "去执行" : i2 == 1 ? "立即领取" : i2 == 2 ? "已领取" : "";
    }

    /* renamed from: a */
    public static void m38852a(Context context) {
        PromoteActivity.m38495a(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f33258p == null) {
            this.f33258p = new C8876d(this);
        }
        this.f33259q = C10633an.m36595a().m36558l();
        this.f33249g = new C99021(C8607R.C8611layout.item_task);
        this.f33250h = new C99032(C8607R.C8611layout.item_task);
        this.f33246d.setLayoutManager(new LinearLayoutManager(getmContext(), 1, false) { // from class: com.one.cucumber.ui.mine.TaskActivity.3
            @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        this.f33247e.setLayoutManager(new LinearLayoutManager(getmContext(), 1, false) { // from class: com.one.cucumber.ui.mine.TaskActivity.4
            @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        this.f33246d.setAdapter(this.f33249g);
        this.f33247e.setAdapter(this.f33250h);
        UserInfoBean userInfoBean = this.f33259q;
        if (userInfoBean != null) {
            this.f33245c.setText(userInfoBean.getDailyViewNum() > 999 ? getResources().getString(C8607R.string.infinite) : getResources().getString(C8607R.string.got_x_views, Integer.valueOf(this.f33259q.getDailyViewNum())));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.TaskActivity$1 */
    /* loaded from: classes4.dex */
    public class C99021 extends BaseQuickAdapter<TaskListBean.DayTaskBean, BaseViewHolder> {
        C99021(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, final TaskListBean.DayTaskBean dayTaskBean) {
            C8930b.m41336b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_icon), dayTaskBean.getThumbnail());
            baseViewHolder.setText(C8607R.C8610id.tv_title, dayTaskBean.getTaskName());
            baseViewHolder.setText(C8607R.C8610id.tv_desc, dayTaskBean.getRewardNum());
            baseViewHolder.setText(C8607R.C8610id.tv_button, TaskActivity.this.m38853a(dayTaskBean.getTaskType(), dayTaskBean.getTaskState()));
            baseViewHolder.setTextColor(C8607R.C8610id.tv_button, TaskActivity.this.getResources().getColor(dayTaskBean.getTaskState() == 2 ? C8607R.color.desc : C8607R.color.title));
            baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_button, dayTaskBean.getTaskState() == 2 ? C8607R.C8609drawable.shape_30_label_show : C8607R.C8609drawable.shape_30_theme);
            baseViewHolder.getView(C8607R.C8610id.tv_button).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$TaskActivity$1$Ev3j7PxxFNxT5WgE3Cjfq4FfPts
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TaskActivity.C99021.this.m38819a(dayTaskBean, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38819a(TaskListBean.DayTaskBean dayTaskBean, View view) {
            TaskActivity.this.m38842a(dayTaskBean.getTaskName(), dayTaskBean.getId(), dayTaskBean.getTaskType(), dayTaskBean.getTaskState());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.TaskActivity$2 */
    /* loaded from: classes4.dex */
    public class C99032 extends BaseQuickAdapter<TaskListBean.OnceTaskBean, BaseViewHolder> {
        C99032(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, final TaskListBean.OnceTaskBean onceTaskBean) {
            C8930b.m41336b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_icon), onceTaskBean.getThumbnail());
            baseViewHolder.setText(C8607R.C8610id.tv_title, onceTaskBean.getTaskName());
            baseViewHolder.setText(C8607R.C8610id.tv_desc, onceTaskBean.getRewardNum());
            baseViewHolder.setText(C8607R.C8610id.tv_button, TaskActivity.this.m38853a(onceTaskBean.getTaskType(), onceTaskBean.getTaskState()));
            baseViewHolder.setTextColor(C8607R.C8610id.tv_button, TaskActivity.this.getResources().getColor(onceTaskBean.getTaskState() == 2 ? C8607R.color.desc : C8607R.color.title));
            baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_button, onceTaskBean.getTaskState() == 2 ? C8607R.C8609drawable.shape_30_label_show : C8607R.C8609drawable.shape_30_theme);
            baseViewHolder.getView(C8607R.C8610id.tv_button).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$TaskActivity$2$wdvB-nRK0cxvQQUAW35BbY29b5g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TaskActivity.C99032.this.m38817a(onceTaskBean, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38817a(TaskListBean.OnceTaskBean onceTaskBean, View view) {
            TaskActivity.this.m38842a(onceTaskBean.getTaskName(), onceTaskBean.getId(), onceTaskBean.getTaskType(), onceTaskBean.getTaskState());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m38839b();
        UserInfoBean userInfoBean = this.f33259q;
        if (userInfoBean != null && userInfoBean.getHasDownloadApplication() == 0) {
            this.f33256n = true;
            C8866a.m41471a().execute(this.f33258p);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_task;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33243a = (TextView) findViewById(C8607R.C8610id.tv_v_coin_count);
        this.f33244b = (TextView) findViewById(C8607R.C8610id.tv_today_v_coin);
        this.f33245c = (TextView) findViewById(C8607R.C8610id.tv_get_view_count);
        this.f33246d = (RecyclerView) findViewById(C8607R.C8610id.recycler_view_day);
        this.f33247e = (RecyclerView) findViewById(C8607R.C8610id.recycler_view_welfare);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_detail, C8607R.C8610id.tv_change_v_coin, C8607R.C8610id.rl_invite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38839b() {
        C8940b.m41306a(C8915i.f29239cB, TaskListBean.class).m41253a(new RequestCallback<TaskListBean>() { // from class: com.one.cucumber.ui.mine.TaskActivity.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<TaskListBean> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    TaskActivity.this.f33260r = baseModel2;
                    TaskActivity.this.f33249g.getData().clear();
                    TaskActivity.this.f33250h.getData().clear();
                    TaskListBean taskListBean = baseModel2.dataList.get(0);
                    TaskActivity.this.f33243a.setText(String.valueOf(taskListBean.getVcoinLeft()));
                    TaskActivity.this.f33244b.setText(TaskActivity.this.getResources().getString(C8607R.string.today_add_time, Integer.valueOf(taskListBean.getVcoinToday())));
                    TaskActivity.this.f33249g.addData((Collection) taskListBean.getDayTask());
                    TaskActivity.this.f33250h.addData((Collection) taskListBean.getOnceTask());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38842a(String str, int i, int i2, int i3) {
        UserInfoBean userInfoBean;
        if (i2 == 0) {
            C8932e.m41311a(C9025c.C9038ai.f29800a, C9025c.C9038ai.f29800a, "每日签到去签到任务", i3 == 0 ? "去签到" : i3 == 1 ? "立即领取" : "已完成");
        }
        if (i2 != 0 && i2 <= 5) {
            C8932e.m41311a(C9025c.C9038ai.f29800a, C9025c.C9038ai.f29800a, "每日任务", str, m38853a(i2, i3));
        }
        if (i2 > 5) {
            C8932e.m41311a(C9025c.C9038ai.f29800a, C9025c.C9038ai.f29800a, "福利任务", str, m38853a(i2, i3));
        }
        if (i3 == 0) {
            if (i2 == 0) {
                C8932e.m41311a(C9025c.C9038ai.f29800a, C9025c.C9038ai.f29800a, C9025c.C9038ai.C9039a.f29804d);
                C10680c.m36337a((Activity) this, true, new Callback.SampleCallback<String>() { // from class: com.one.cucumber.ui.mine.TaskActivity.6
                    @Override // org.xutils.common.Callback.CommonCallback
                    public void onError(Throwable th, boolean z) {
                    }

                    public void onSuccess(String str2) {
                        TaskActivity.this.m38839b();
                    }
                });
            } else if (i2 == 1 || i2 == 2) {
                C8932e.m41311a("我的", C9025c.C9102z.C9114l.f30181a, C9025c.C9102z.C9114l.f30186f, C9025c.C9026a.f29735a);
                EventBus.getDefault().post(new C9235b(1001));
                EventBus.getDefault().post(new MainEvent(1001));
                finish();
            } else if (i2 == 3 || i2 == 4 || i2 == 10) {
                EventBus.getDefault().post(new MainEvent(1002));
                finish();
            } else if (i2 == 5) {
                PromoteActivity.m38495a(this.mContext);
            } else if (i2 == 6) {
                UserInfoBean userInfoBean2 = this.f33259q;
                if (userInfoBean2 == null) {
                    return;
                }
                if (userInfoBean2.getUserCls() == 1) {
                    PhoneSignVerificationActivity.m39772a(this);
                } else if (TextUtils.isEmpty(this.f33259q.getPhone())) {
                    startActivity(new Intent(this, BindPhoneActivity.class));
                }
            } else if (i2 == 7) {
                UserRegistrationActivity.m39739a(this);
            } else if (i2 == 8) {
                if (this.f33248f == null && (userInfoBean = this.f33259q) != null) {
                    this.f33248f = new RunnableC8882g(userInfoBean.getApplication_url(), this);
                }
                if (this.f33256n) {
                    C10650ay.m36472a(C8607R.string.check_download_task_status);
                    return;
                }
                C8932e.m41311a("我的", C9025c.C9102z.C9114l.f30181a, C9025c.C9102z.C9114l.f30186f, "下载应用");
                UserInfoBean userInfoBean3 = this.f33259q;
                if (userInfoBean3 == null) {
                    C10650ay.m36472a(C8607R.string.txt_empty);
                } else if (!userInfoBean3.getApplication_url().endsWith(".apk")) {
                    C10650ay.m36472a(C8607R.string.txt_empty);
                } else {
                    new RxPermissions(this).request("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new AbstractC17742ag<Boolean>() { // from class: com.one.cucumber.ui.mine.TaskActivity.7
                        @Override // io.reactivex.AbstractC17742ag
                        public void onComplete() {
                        }

                        @Override // io.reactivex.AbstractC17742ag
                        public void onError(Throwable th) {
                        }

                        @Override // io.reactivex.AbstractC17742ag
                        public void onSubscribe(AbstractC17789b bVar) {
                        }

                        /* renamed from: a */
                        public void onNext(Boolean bool) {
                            if (!bool.booleanValue()) {
                                C10650ay.m36467a(TaskActivity.this.getString(C8607R.string.no_write_external_storage));
                            } else {
                                C8866a.m41471a().execute(TaskActivity.this.f33248f);
                            }
                        }
                    });
                }
            } else if (i2 != 9) {
                EventBus.getDefault().post(new C9235b(1001));
                EventBus.getDefault().post(new MainEvent(1001));
                finish();
            } else if (C10537c.m36867b(this.mContext)) {
                startActivity(new Intent(this, UserManagerActivity.class));
            }
        } else if (i3 == 1) {
            m38854a(i);
        }
    }

    /* renamed from: a */
    private void m38854a(int i) {
        C8940b.m41306a(C8915i.f29238cA, String.class).m41245c(2).m41250a("id", Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.TaskActivity.8
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                TaskActivity.this.m38839b();
                C10650ay.m36467a(baseModel2.msg);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (baseModel2 != null) {
                    C10650ay.m36467a(baseModel2.msg);
                }
            }
        });
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_detail) {
            VCoinDetailActivity.m38558a(this);
        } else if (id == C8607R.C8610id.tv_change_v_coin) {
            C8932e.m41311a(C9025c.C9038ai.f29800a, C9025c.C9038ai.f29800a, C9025c.C9038ai.C9039a.f29802b);
            try {
                VCoinActivity.m38572a((Context) this, this.f33260r.dataList.get(0).getVcoinLeft(), true);
            } catch (Exception unused) {
                C10650ay.m36472a(C8607R.string.get_v_coin_info);
            }
        } else if (id == C8607R.C8610id.rl_invite) {
            C8932e.m41311a(C9025c.C9038ai.f29800a, C9025c.C9038ai.f29800a, C9025c.C9038ai.C9039a.f29803c);
            PromoteActivity.m38495a(this);
        }
    }

    /* renamed from: a */
    private void m38841a(String str, String str2, Callback.ProgressCallback<File> progressCallback) {
        RequestParams requestParams = new RequestParams(str);
        requestParams.setSaveFilePath(str2);
        requestParams.setAutoRename(true);
        C21620x.http().get(requestParams, progressCallback);
    }

    @Override // com.one.cucumber.p278c.p279a.AbstractC8875c
    /* renamed from: a */
    public void mo38843a(String str) {
        m38841a(str, this.f33257o, new Callback.ProgressCallback<File>() { // from class: com.one.cucumber.ui.mine.TaskActivity.9
            @Override // org.xutils.common.Callback.ProgressCallback
            public void onWaiting() {
                C10629aj.m36604a(TaskActivity.this.getmContext(), C8890b.C8892b.f28925a, C8890b.C8892b.f28926b);
                TaskActivity taskActivity = TaskActivity.this;
                taskActivity.f33254l = C10629aj.m36603a(taskActivity.getmContext(), C8890b.C8892b.f28925a, TaskActivity.this.getString(C8607R.string.download_task_notify_title), TaskActivity.this.getString(C8607R.string.download_now));
            }

            @Override // org.xutils.common.Callback.ProgressCallback
            public void onStarted() {
                TaskActivity.this.f33251i = 100;
                TaskActivity.this.f33252j = 0;
                TaskActivity.this.f33254l.setProgress(TaskActivity.this.f33251i, TaskActivity.this.f33252j, false);
                TaskActivity taskActivity = TaskActivity.this;
                taskActivity.f33253k = NotificationManagerCompat.from(taskActivity.getmContext());
                TaskActivity.this.f33253k.notify(TaskActivity.this.f33255m, TaskActivity.this.f33254l.build());
                C1002b.m70391a(TaskActivity.this.TAG).mo70352c("onStarted: 开始下载", new Object[0]);
            }

            @Override // org.xutils.common.Callback.ProgressCallback
            public void onLoading(long j, long j2, boolean z) {
                C1002b.AbstractC1005b a = C1002b.m70391a(TaskActivity.this.TAG);
                a.mo70352c("onLoading: 下载中：" + j2 + "/" + j, new Object[0]);
                TaskActivity.this.f33254l.setProgress(100, (int) (((((float) j2) * 100.0f) / ((float) j)) * 1.0f), false);
                TaskActivity.this.f33253k.notify(TaskActivity.this.f33255m, TaskActivity.this.f33254l.build());
            }

            public void onSuccess(File file) {
                C1002b.m70391a(TaskActivity.this.TAG).mo70352c("onSuccess: %s", file.getAbsolutePath());
                TaskActivity.this.f33254l.setProgress(100, 100, false).setContentText(TaskActivity.this.getString(C8607R.string.download_finish));
                TaskActivity.this.f33254l.setContentIntent(NotifyClickReceiver.m40630a(TaskActivity.this.getmContext(), TaskActivity.this.f33255m, file.getAbsolutePath()));
                TaskActivity.this.f33253k.notify(TaskActivity.this.f33255m, TaskActivity.this.f33254l.build());
                C10680c.m36304c(file.getAbsolutePath());
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onError(Throwable th, boolean z) {
                TaskActivity.this.f33254l.setContentText(TaskActivity.this.getString(C8607R.string.download_failed));
                TaskActivity.this.f33253k.notify(TaskActivity.this.f33255m, TaskActivity.this.f33254l.build());
                C1002b.m70391a(TaskActivity.this.TAG).mo70346e("onError: %s", th.getMessage());
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onCancelled(Callback.CancelledException cancelledException) {
                C1002b.m70391a(TaskActivity.this.TAG).mo70352c("onCancelled: 下载取消", new Object[0]);
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onFinished() {
                C1002b.m70391a(TaskActivity.this.TAG).mo70352c("onFinished: 下载结束", new Object[0]);
            }
        });
    }

    @Override // com.one.cucumber.p278c.p279a.AbstractC8875c
    /* renamed from: a */
    public void mo38855a() {
        C10650ay.m36472a(C8607R.string.network_not_work);
    }

    @Override // com.one.cucumber.p278c.p279a.AbstractC8875c
    /* renamed from: a */
    public void mo38844a(Exception exc) {
        C10650ay.m36472a(C8607R.string.txt_empty);
    }

    @Override // com.one.cucumber.p278c.p279a.AbstractC8877e
    /* renamed from: a */
    public void mo38840a(List<String> list) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                if (this.f33259q != null) {
                    if (TextUtils.equals(list.get(i), this.f33259q.getApplication_name())) {
                        this.f33259q.setHasDownloadApplication(1);
                        C10633an.m36595a().m36587a(this.f33259q);
                        NotificationManagerCompat notificationManagerCompat = this.f33253k;
                        if (notificationManagerCompat != null) {
                            notificationManagerCompat.cancel(this.f33255m);
                        }
                        m38836c();
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f33256n = false;
        }
    }

    /* renamed from: c */
    private void m38836c() {
        C8940b.m41306a(C8915i.f29128X, String.class).m41250a("downloadApplication", (Object) 1).m41250a("joinPotatogroup", (Object) 0).m41245c(2).m41253a((RequestCallback) null);
    }
}
