package com.toad.jccustomer.view;

import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.AppManager;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.network.NetBroadcastReceiver;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.presenter.HelpCenterPresenterImpl;
import com.toad.jccustomer.view.HelpCenterActivity;
import com.toad.jccustomer.view.NoCustomerActivity;
import com.toad.jccustomer.view.WaitActivity;
import com.toad.jccustomer.widgets.JCCustomerDialog;
import com.umeng.socialize.net.dplus.C16398a;
import p477jc.customer.p480b.C18825h;
import p477jc.customer.p481c.AbstractC18837h;
import p477jc.customer.p482d.AbstractC18847e;

/* loaded from: classes5.dex */
public class HelpCenterActivity extends JCCoreBasicActivity implements AbstractC18847e {

    /* renamed from: a */
    public RelativeLayout f48806a;

    /* renamed from: b */
    public RelativeLayout f48807b;

    /* renamed from: c */
    public RelativeLayout f48808c;

    /* renamed from: d */
    public RelativeLayout f48809d;

    /* renamed from: e */
    public AbstractC18837h f48810e;

    /* renamed from: f */
    public TextView f48811f;

    /* renamed from: g */
    public TextView f48812g;

    /* renamed from: h */
    public Toolbar f48813h;

    /* renamed from: i */
    public LinearLayout f48814i;

    /* renamed from: com.toad.jccustomer.view.HelpCenterActivity$6 */
    /* loaded from: classes5.dex */
    public class RunnableC142116 implements Runnable {
        public final /* synthetic */ int val$count;

        public RunnableC142116(int i) {
            this.val$count = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView;
            TextView textView2;
            String str;
            int i = this.val$count;
            int i2 = 0;
            if (i > 99) {
                textView2 = HelpCenterActivity.this.f48811f;
                str = "99+";
            } else if (i > 0) {
                textView2 = HelpCenterActivity.this.f48811f;
                str = "" + this.val$count;
            } else {
                HelpCenterActivity.this.f48811f.setText("0");
                textView = HelpCenterActivity.this.f48811f;
                i2 = 8;
                textView.setVisibility(i2);
            }
            textView2.setText(str);
            textView = HelpCenterActivity.this.f48811f;
            textView.setVisibility(i2);
        }
    }

    /* renamed from: com.toad.jccustomer.view.HelpCenterActivity$7 */
    /* loaded from: classes5.dex */
    public class RunnableC142127 implements Runnable {
        public final /* synthetic */ int val$count;

        public RunnableC142127(int i) {
            this.val$count = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView;
            TextView textView2;
            String str;
            int i = this.val$count;
            int i2 = 0;
            if (i > 99) {
                textView2 = HelpCenterActivity.this.f48812g;
                str = "99+";
            } else if (i > 0) {
                textView2 = HelpCenterActivity.this.f48812g;
                str = "" + this.val$count;
            } else {
                HelpCenterActivity.this.f48812g.setText("0");
                textView = HelpCenterActivity.this.f48812g;
                i2 = 8;
                textView.setVisibility(i2);
            }
            textView2.setText(str);
            textView = HelpCenterActivity.this.f48812g;
            textView.setVisibility(i2);
        }
    }

    /* renamed from: a */
    public void m25316a(OrderWorkBean orderWorkBean) {
        if (orderWorkBean.getStatus() == 0 || orderWorkBean.getStatus() == 1 || orderWorkBean.getStatus() == 2) {
            JCCustomerInterface.getInstance().startJCCustomerActivity(this, orderWorkBean.getId());
        } else {
            JCCoreApplication.showJcToast("工单异常");
        }
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, co.tinode.tinodesdk.basic.network.NetBroadcastReceiver.NetChangeListener
    public void onChangeListener(int i) {
        LinearLayout linearLayout;
        int i2;
        super.onChangeListener(i);
        if (!NetUtil.isNetConnect()) {
            linearLayout = this.f48814i;
            i2 = 0;
        } else {
            linearLayout = this.f48814i;
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C14030R.C14034layout.jccustomer_activity_helpcenter);
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48813h = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        String customerHomeTitle = JCCustomerInterface.getInstance().getCustomerHomeTitle();
        if (JCCoreHttpInterface.isNull(customerHomeTitle)) {
            this.f48813h.setTitle("客服中心");
        } else {
            this.f48813h.setTitle(customerHomeTitle);
        }
        this.f48814i = (LinearLayout) findViewById(C14030R.C14033id.layout_network);
        this.f48809d = (RelativeLayout) findViewById(C14030R.C14033id.layout_feedback);
        this.f48806a = (RelativeLayout) findViewById(C14030R.C14033id.layout_fag);
        this.f48807b = (RelativeLayout) findViewById(C14030R.C14033id.layout_service);
        this.f48808c = (RelativeLayout) findViewById(C14030R.C14033id.layout_record);
        this.f48811f = (TextView) findViewById(C14030R.C14033id.ui_unread);
        this.f48812g = (TextView) findViewById(C14030R.C14033id.ui_unread_record);
        this.f48810e = new HelpCenterPresenterImpl(this);
        this.f48806a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.HelpCenterActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC18847e eVar = ((HelpCenterPresenterImpl) HelpCenterActivity.this.f48810e).f48661a;
                if (eVar != null) {
                    HelpCenterActivity helpCenterActivity = (HelpCenterActivity) eVar;
                    if (!NetUtil.isNetConnect()) {
                        JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                    } else {
                        helpCenterActivity.startActivity(new Intent(helpCenterActivity, FAQActivity.class));
                    }
                }
            }
        });
        this.f48807b.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.HelpCenterActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (JCCustomerInterface.getInstance().getUnreadAdvisory() < 1) {
                    final HelpCenterPresenterImpl helpCenterPresenterImpl = (HelpCenterPresenterImpl) HelpCenterActivity.this.f48810e;
                    ((HelpCenterActivity) helpCenterPresenterImpl.f48661a).showWaitDialog();
                    ((C18825h) helpCenterPresenterImpl.f48663c).m14671a(new RequestCallback() { // from class: com.toad.jccustomer.presenter.HelpCenterPresenterImpl.1
                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onFailure(int i, String str, ResponseBean responseBean) {
                            ((HelpCenterActivity) helpCenterPresenterImpl.f48661a).hideWwatDialog();
                            JCCoreApplication.showJcToast(str);
                        }

                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onSuccess(ResponseBean responseBean) {
                            ((HelpCenterActivity) helpCenterPresenterImpl.f48661a).hideWwatDialog();
                            OrderWorkBean orderWorkBean = (OrderWorkBean) new Gson().fromJson(responseBean.getData(), new TypeToken<OrderWorkBean>() { // from class: com.toad.jccustomer.presenter.HelpCenterPresenterImpl.1.1
                                {
                                    C140961.this = this;
                                }
                            }.getType());
                            if (orderWorkBean.getResultStatus() != 0) {
                                if (orderWorkBean.getResultStatus() == 1) {
                                    JCCustomerInterface.getInstance().startWait();
                                    HelpCenterActivity helpCenterActivity = (HelpCenterActivity) helpCenterPresenterImpl.f48661a;
                                    if (helpCenterActivity != null) {
                                        helpCenterActivity.startActivity(new Intent(helpCenterActivity, WaitActivity.class));
                                        return;
                                    }
                                    throw null;
                                } else if (orderWorkBean.getResultStatus() == 3) {
                                    if (JCCoreHttpInterface.isNull(orderWorkBean.getId())) {
                                        JCCustomerInterface.getInstance().startWait();
                                        HelpCenterActivity helpCenterActivity2 = (HelpCenterActivity) helpCenterPresenterImpl.f48661a;
                                        if (helpCenterActivity2 != null) {
                                            helpCenterActivity2.startActivity(new Intent(helpCenterActivity2, WaitActivity.class));
                                            return;
                                        }
                                        throw null;
                                    }
                                } else if (orderWorkBean.getResultStatus() == 2) {
                                    ((HelpCenterActivity) helpCenterPresenterImpl.f48661a).m25316a(orderWorkBean);
                                    return;
                                } else if (orderWorkBean.getResultStatus() == 7) {
                                    HelpCenterActivity helpCenterActivity3 = (HelpCenterActivity) helpCenterPresenterImpl.f48661a;
                                    if (helpCenterActivity3 != null) {
                                        helpCenterActivity3.startActivity(new Intent(helpCenterActivity3, NoCustomerActivity.class));
                                        return;
                                    }
                                    throw null;
                                } else if (JCCoreHttpInterface.isNull(responseBean.getResultMsg())) {
                                    final HelpCenterActivity helpCenterActivity4 = (HelpCenterActivity) helpCenterPresenterImpl.f48661a;
                                    if (helpCenterActivity4 != null) {
                                        helpCenterActivity4.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.HelpCenterActivity.5
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                JCCustomerDialog.showAddWorkorderErrorDialog(HelpCenterActivity.this, r2);
                                            }
                                        });
                                        return;
                                    }
                                    throw null;
                                } else {
                                    AbstractC18847e eVar = helpCenterPresenterImpl.f48661a;
                                    final String resultMsg = responseBean.getResultMsg();
                                    final HelpCenterActivity helpCenterActivity5 = (HelpCenterActivity) eVar;
                                    if (helpCenterActivity5 != null) {
                                        helpCenterActivity5.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.HelpCenterActivity.5
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                JCCustomerDialog.showAddWorkorderErrorDialog(HelpCenterActivity.this, resultMsg);
                                            }
                                        });
                                        return;
                                    }
                                    throw null;
                                }
                            }
                            ((HelpCenterActivity) helpCenterPresenterImpl.f48661a).m25316a(orderWorkBean);
                        }
                    });
                    return;
                }
                OrderWorkBean orderWorkBeanListener = JCCustomerInterface.getInstance().getOrderWorkBeanListener();
                if (orderWorkBeanListener != null) {
                    AppManager.getInst().releaseAcitivitiesByClass(MessageActivity.class);
                    JCCustomerInterface.getInstance().startJCCustomerActivity(HelpCenterActivity.this, orderWorkBeanListener.getId());
                }
            }
        });
        this.f48808c.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.HelpCenterActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC18847e eVar = ((HelpCenterPresenterImpl) HelpCenterActivity.this.f48810e).f48661a;
                if (eVar != null) {
                    HelpCenterActivity helpCenterActivity = (HelpCenterActivity) eVar;
                    helpCenterActivity.startActivity(new Intent(helpCenterActivity, WorkOrderActivity.class));
                }
            }
        });
        this.f48809d.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.HelpCenterActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HelpCenterActivity.this.startActivity(new Intent(HelpCenterActivity.this, FeedbackActivity.class));
            }
        });
        runOnUiThread(new RunnableC142116(0));
        runOnUiThread(new RunnableC142127(0));
        JCCustomerInterface.getInstance().requestEvaluationConfig();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AbstractC18837h hVar = this.f48810e;
        if (hVar != null) {
            final HelpCenterPresenterImpl helpCenterPresenterImpl = (HelpCenterPresenterImpl) hVar;
            helpCenterPresenterImpl.f48661a = null;
            JCCustomerInterface.getInstance().stopWait();
            JCCoreInterface.getInstance().jcLogout(null);
            NetBroadcastReceiver.setListener(null);
            JCCoreHttpInterface.getInstance().loginOut(new RequestCallback() { // from class: com.toad.jccustomer.presenter.HelpCenterPresenterImpl.4
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    Log.e("loginOut", C16398a.f51288V);
                    JCCoreInterface.getInstance().jcHttpLogout(null);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    Log.e("loginOut", C16398a.f51290X);
                    JCCoreInterface.getInstance().jcHttpLogout(null);
                }
            });
            JCCoreInterface.getInstance().forceOut();
        }
        super.onDestroy();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (((HelpCenterPresenterImpl) this.f48810e) != null) {
            Cache.getTinode().setListener(null);
            return;
        }
        throw null;
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Cache.getTinode().attachMeTopic(null);
        HelpCenterPresenterImpl helpCenterPresenterImpl = (HelpCenterPresenterImpl) this.f48810e;
        if (helpCenterPresenterImpl != null) {
            Cache.getTinode().setListener(helpCenterPresenterImpl);
            JCCustomerInterface.getInstance().getServiceUnread(null);
            listenerNetwork();
            return;
        }
        throw null;
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
