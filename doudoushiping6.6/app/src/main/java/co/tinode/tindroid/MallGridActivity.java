package co.tinode.tindroid;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.bean.MallTypeModel;
import co.tinode.tindroid.listener.OnGoodsItemClickListener;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tindroid.widgets.WaitView;
import co.tinode.tindroid.widgets.menu.MyOrderMenu;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.network.NetBroadcastReceiver;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.JCBannerData;
import co.tinode.tinodesdk.model.JCMallData;
import co.tinode.tinodesdk.model.JCMyOrderData;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerInfo;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.ServerMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes2.dex */
public class MallGridActivity extends JCCoreBasicActivity implements SwipeRefreshLayout.OnRefreshListener, OnGoodsItemClickListener {

    /* renamed from: a */
    public WaitView f3626a;

    /* renamed from: b */
    public LoadRecyclerView f3627b;

    /* renamed from: c */
    public MallGridAdapter f3628c;

    /* renamed from: d */
    public SwipeRefreshLayout f3629d;

    /* renamed from: e */
    public LinearLayout f3630e;

    /* renamed from: f */
    public View f3631f;

    /* renamed from: g */
    public TextView f3632g;

    /* renamed from: h */
    public MyOrderMenu f3633h;

    /* renamed from: i */
    public Toolbar f3634i;

    /* renamed from: j */
    public SkeletonScreen f3635j;

    /* renamed from: k */
    public WaitView.OnWaitViewClickListener f3636k = new WaitView.OnWaitViewClickListener() { // from class: co.tinode.tindroid.MallGridActivity.8
        @Override // co.tinode.tindroid.widgets.WaitView.OnWaitViewClickListener
        public void onWaitViewClick() {
            if (JCUIInterface.getInstance().getJcMyOrderData() != null) {
                MallGridActivity.this.m68579a(JCUIInterface.getInstance().getJcMyOrderData().getSkuId(), JCUIInterface.getInstance().getJcMyOrderData().getAmount(), JCUIInterface.getInstance().getJcMyOrderData().getBuyNum(), false);
                return;
            }
            JCUIInterface.getInstance().stopJCWait();
            MallGridActivity.this.f3626a.showView();
        }
    };

    /* renamed from: l */
    public Tinode.EventListener f3637l = new Tinode.EventListener() { // from class: co.tinode.tindroid.MallGridActivity.11
        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onConnect(int i, String str, Map<String, Object> map) {
            super.onConnect(i, str, map);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onCtrlMessage(MsgServerCtrl msgServerCtrl) {
            super.onCtrlMessage(msgServerCtrl);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onDataMessage(MsgServerData msgServerData) {
            super.onDataMessage(msgServerData);
            MallGridActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.11.1
                @Override // java.lang.Runnable
                public void run() {
                    MyOrderMenu myOrderMenu = MallGridActivity.this.f3633h;
                    if (myOrderMenu != null) {
                        myOrderMenu.update();
                    }
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onDisconnect(boolean z, int i, String str) {
            super.onDisconnect(z, i, str);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onInfoMessage(MsgServerInfo msgServerInfo) {
            super.onInfoMessage(msgServerInfo);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onLogin(int i, String str) {
            super.onLogin(i, str);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onMessage(ServerMessage serverMessage) {
            super.onMessage(serverMessage);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onMetaMessage(MsgServerMeta msgServerMeta) {
            super.onMetaMessage(msgServerMeta);
            MallGridActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.11.2
                @Override // java.lang.Runnable
                public void run() {
                    MyOrderMenu myOrderMenu = MallGridActivity.this.f3633h;
                    if (myOrderMenu != null) {
                        myOrderMenu.update();
                    }
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onPresMessage(final MsgServerPres msgServerPres) {
            MallGridActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.11.3
                @Override // java.lang.Runnable
                public void run() {
                    if (msgServerPres.what.equals("msg")) {
                        MyOrderMenu myOrderMenu = MallGridActivity.this.f3633h;
                        if (myOrderMenu != null) {
                            myOrderMenu.update();
                        }
                    } else if (!msgServerPres.what.equals("off")) {
                        msgServerPres.what.equals("on");
                    }
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onRawMessage(String str) {
            super.onRawMessage(str);
        }
    };

    /* renamed from: m */
    public CountDownTimer f3638m;

    /* renamed from: co.tinode.tindroid.MallGridActivity$7 */
    /* loaded from: classes2.dex */
    public class C12857 extends RequestCallback {
        public final /* synthetic */ boolean val$isAutoAdd;
        public final /* synthetic */ String val$skuId;

        public C12857(boolean z, String str) {
            this.val$isAutoAdd = z;
            this.val$skuId = str;
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(final int i, final String str, final ResponseBean responseBean) {
            Log.e("MallTemplate1Activity", "下单失败" + i + str);
            MallGridActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.7.2
                @Override // java.lang.Runnable
                public void run() {
                    MallGridActivity.this.hideWwatDialog();
                    C12857 r0 = C12857.this;
                    boolean z = r0.val$isAutoAdd;
                    if (z || i != 100301) {
                        if (!C12857.this.val$isAutoAdd && i == 666666) {
                            final JCMallData jCMallData = (JCMallData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMallData>() { // from class: co.tinode.tindroid.MallGridActivity.7.2.2
                            }.getType());
                            if (jCMallData != null) {
                                DialogUtil.showPriceChangeDialog(MallGridActivity.this, jCMallData.getAmount(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallGridActivity.7.2.3
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public void onClick(DialogInterface dialogInterface, int i2) {
                                        C12857 r8 = C12857.this;
                                        MallGridActivity.this.m68579a(r8.val$skuId, jCMallData.getAmount(), jCMallData.getBuyNum(), false);
                                    }
                                });
                                return;
                            }
                            return;
                        } else if (i == 100501) {
                            return;
                        }
                    } else if (!z) {
                        DialogUtil.showDialog(MallGridActivity.this, null, str, null, "确定", null, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallGridActivity.7.2.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i2) {
                            }
                        });
                        return;
                    }
                    JCCoreApplication.showJcToast(str);
                }
            });
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(final ResponseBean responseBean) {
            MallGridActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.7.1
                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    MallGridActivity.this.hideWwatDialog();
                    final JCMyOrderData jCMyOrderData = (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.MallGridActivity.7.1.1
                    }.getType());
                    if (jCMyOrderData.getResultStatus() == 0) {
                        if (jCMyOrderData.getOrderType() == 1) {
                            MallGridActivity.this.m68580a();
                            JCUIInterface.getInstance().stopJCWait();
                            MallGridActivity.this.f3626a.showView();
                        }
                        JCUIInterface.getInstance().startJCMsgActivity(MallGridActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                        JCUIInterface.getInstance().loadOrders();
                    } else if (jCMyOrderData.getResultStatus() == 1 || jCMyOrderData.getResultStatus() == 3) {
                        JCUIInterface jCUIInterface = JCUIInterface.getInstance();
                        C12857 r3 = C12857.this;
                        jCUIInterface.startJCWaitActivity(MallGridActivity.this, jCMyOrderData, true ^ r3.val$isAutoAdd);
                        MallGridActivity.this.f3626a.showView();
                    } else if (jCMyOrderData.getResultStatus() == 2) {
                        MallGridActivity.this.m68580a();
                        C12857 r1 = C12857.this;
                        if (r1.val$isAutoAdd) {
                            JCUIInterface.getInstance().stopJCWait();
                            MallGridActivity.this.f3626a.showView();
                            JCUIInterface.getInstance().startJCMsgActivity(MallGridActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                            return;
                        }
                        DialogUtil.showHasOrderDialog(MallGridActivity.this, jCMyOrderData.getSkuName(), jCMyOrderData.getAmount(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallGridActivity.7.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                JCUIInterface.getInstance().stopJCWait();
                                MallGridActivity.this.f3626a.showView();
                                JCUIInterface.getInstance().startJCMsgActivity(MallGridActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                            }
                        });
                    } else {
                        if (jCMyOrderData.getResultStatus() == 5) {
                            C12857 r0 = C12857.this;
                            if (!r0.val$isAutoAdd) {
                                DialogUtil.showNoAgentDialog(MallGridActivity.this);
                                return;
                            }
                            str = "抱歉，当前没有代理值班～";
                        } else if (jCMyOrderData.getResultStatus() == 6) {
                            C12857 r02 = C12857.this;
                            if (!r02.val$isAutoAdd) {
                                DialogUtil.showLimitDialog(MallGridActivity.this, "");
                                return;
                            }
                            str = "下单数量已达上限";
                        } else {
                            str = "下单失败";
                        }
                        JCCoreApplication.showJcToast(str);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m68580a() {
        CountDownTimer countDownTimer = this.f3638m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f3638m = null;
        }
    }

    /* renamed from: a */
    public void m68579a(String str, long j, long j2, boolean z) {
        if (!z) {
            showWaitDialog();
        }
        JCCoreHttpInterface.getInstance().orderAdd(str, j, j2, new C12857(z, str));
    }

    /* renamed from: b */
    public void m68578b() {
        JCCoreHttpInterface.getInstance().logoList(new RequestCallback() { // from class: co.tinode.tindroid.MallGridActivity.4
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                Log.e("MallTemplate1Activity", "获取商城轮播图失败");
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(final ResponseBean responseBean) {
                MallGridActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String jsonObjectValue = JCCoreHttpInterface.getJsonObjectValue(responseBean.getSource(), "storeRemark");
                        MallGridAdapter mallGridAdapter = MallGridActivity.this.f3628c;
                        mallGridAdapter.f3643e = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<JCBannerData>>() { // from class: co.tinode.tindroid.MallGridActivity.4.1.1
                        }.getType());
                        mallGridAdapter.f3644f = jsonObjectValue;
                        mallGridAdapter.notifyItemChanged(0);
                    }
                });
            }
        });
    }

    /* renamed from: c */
    public void m68577c() {
        this.f3627b.setEmptyView(null);
        SkeletonScreen skeletonScreen = this.f3635j;
        if (skeletonScreen == null) {
            this.f3635j = Skeleton.bind(findViewById(C1528R.C1531id.rootView)).load(C1528R.C1532layout.ui_activity_view_skeleton).duration(1800).color(C1528R.color.jccore_shimmer_color).angle(0).show();
        } else {
            skeletonScreen.show();
        }
        JCCoreHttpInterface.getInstance().skuList(new RequestCallback() { // from class: co.tinode.tindroid.MallGridActivity.5
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                Log.e("MallTemplate1Activity", "获取商城失败");
                MallGridActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.5.3
                    @Override // java.lang.Runnable
                    public void run() {
                        SkeletonScreen skeletonScreen2 = MallGridActivity.this.f3635j;
                        if (skeletonScreen2 != null) {
                            skeletonScreen2.hide();
                        }
                        MallGridActivity mallGridActivity = MallGridActivity.this;
                        mallGridActivity.f3627b.setEmptyView(mallGridActivity.f3631f);
                    }
                });
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(final ResponseBean responseBean) {
                MallGridActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        List<JCMallData> list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<JCMallData>>() { // from class: co.tinode.tindroid.MallGridActivity.5.1.1
                        }.getType());
                        if (list != null) {
                            MallGridAdapter mallGridAdapter = MallGridActivity.this.f3628c;
                            if (mallGridAdapter != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add("banner");
                                HashMap hashMap = new HashMap();
                                for (JCMallData jCMallData : list) {
                                    MallTypeModel mallTypeModel = (MallTypeModel) hashMap.get(Integer.valueOf(jCMallData.getTypeId()));
                                    if (mallTypeModel == null) {
                                        MallTypeModel mallTypeModel2 = new MallTypeModel();
                                        mallTypeModel2.setName(jCMallData.getTypeName());
                                        mallTypeModel2.getList().add(jCMallData);
                                        hashMap.put(Integer.valueOf(jCMallData.getTypeId()), mallTypeModel2);
                                    } else {
                                        mallTypeModel.getList().add(jCMallData);
                                    }
                                }
                                arrayList.addAll(new ArrayList(hashMap.values()));
                                mallGridAdapter.f3641c = arrayList;
                                mallGridAdapter.notifyDataSetChanged();
                                SkeletonScreen skeletonScreen2 = MallGridActivity.this.f3635j;
                                if (skeletonScreen2 != null) {
                                    skeletonScreen2.hide();
                                    return;
                                }
                                return;
                            }
                            throw null;
                        }
                    }
                });
                new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.5.2
                    @Override // java.lang.Runnable
                    public void run() {
                        final MallGridActivity mallGridActivity = MallGridActivity.this;
                        if (mallGridActivity == null) {
                            throw null;
                        } else if (JCCoreInterface.getOrderViewMax() >= 1) {
                            JCCoreHttpInterface.getInstance().orderList(1, JCCoreInterface.getOrderViewMax(), new RequestCallback() { // from class: co.tinode.tindroid.MallGridActivity.6
                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onFailure(int i, String str, ResponseBean responseBean2) {
                                }

                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onSuccess(ResponseBean responseBean2) {
                                    JCUIInterface.getInstance().setOrderList((List) new Gson().fromJson(responseBean2.getData(), new TypeToken<List<JCMyOrderData>>() { // from class: co.tinode.tindroid.MallGridActivity.6.1
                                    }.getType()));
                                    MallGridActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.6.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (!MallGridActivity.this.isFinishing() && !MallGridActivity.this.isDestroyed()) {
                                                MallGridActivity.this.f3633h.update();
                                            }
                                        }
                                    });
                                }
                            });
                        }
                    }
                }, C6676a.f21793f);
            }
        });
    }

    /* renamed from: d */
    public void m68576d() {
        this.f3626a.showView();
        if (JCUIInterface.getInstance().getJcMyOrderData() == null) {
            m68580a();
            return;
        }
        if (this.f3638m != null) {
            m68580a();
        }
        CountDownTimer countDownTimer = new CountDownTimer(604800000L, 8000L) { // from class: co.tinode.tindroid.MallGridActivity.12
            @Override // android.os.CountDownTimer
            public void onFinish() {
                MallGridActivity.this.f3638m = null;
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                if (JCUIInterface.getInstance().getJcMyOrderData() != null) {
                    MallGridActivity.this.m68579a(JCUIInterface.getInstance().getJcMyOrderData().getSkuId(), JCUIInterface.getInstance().getJcMyOrderData().getAmount(), JCUIInterface.getInstance().getJcMyOrderData().getBuyNum(), true);
                }
            }
        };
        this.f3638m = countDownTimer;
        countDownTimer.start();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, co.tinode.tinodesdk.basic.network.NetBroadcastReceiver.NetChangeListener
    public void onChangeListener(int i) {
        LinearLayout linearLayout;
        int i2;
        super.onChangeListener(i);
        if (!NetUtil.isNetConnect()) {
            linearLayout = this.f3630e;
            i2 = 0;
        } else {
            linearLayout = this.f3630e;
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
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_shopmall_grid);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3634i = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle(JCCoreHttpInterface.isNull(JCUIInterface.getInstance().getMallHomeTitle()) ? "官方代理充值" : JCUIInterface.getInstance().getMallHomeTitle());
        this.f3630e = (LinearLayout) findViewById(C1528R.C1531id.layout_network);
        this.f3626a = (WaitView) findViewById(C1528R.C1531id.waitView);
        this.f3627b = (LoadRecyclerView) findViewById(C1528R.C1531id.recycleView);
        this.f3629d = (SwipeRefreshLayout) findViewById(C1528R.C1531id.swipeRefreshLayout);
        findViewById(C1528R.C1531id.jccore_layout_progressBar);
        View findViewById = findViewById(C1528R.C1531id.jccore_layout_error);
        this.f3631f = findViewById;
        TextView textView = (TextView) findViewById.findViewById(C1528R.C1531id.tv_retry);
        this.f3632g = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallGridActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MallGridActivity.this.m68578b();
                MallGridActivity.this.m68577c();
            }
        });
        this.f3629d.setOnRefreshListener(this);
        this.f3627b.setLayoutManager(new GridLayoutManager(this, 1));
        MallGridAdapter mallGridAdapter = new MallGridAdapter(this, this);
        this.f3628c = mallGridAdapter;
        this.f3627b.setAdapter(mallGridAdapter);
        this.f3626a.setOnWaitViewClickListener(this.f3636k);
        m68578b();
        m68577c();
        JCCoreHttpInterface.getInstance().queueGet(new RequestCallback() { // from class: co.tinode.tindroid.MallGridActivity.2
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                super.onFailure(i, str, responseBean);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                JCUIInterface.getInstance().startJCWaitActivity(MallGridActivity.this, (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.MallGridActivity.2.1
                }.getType()), false);
                MallGridActivity.this.f3626a.showView();
                MallGridActivity.this.m68576d();
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1528R.C1533menu.ui_mall_menu, menu);
        MyOrderMenu myOrderMenu = (MyOrderMenu) menu.findItem(C1528R.C1531id.id_menu_myorder).getActionView();
        this.f3633h = myOrderMenu;
        myOrderMenu.setOnMyClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallGridActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JCUIInterface.getInstance().startJCOderListActivity(MallGridActivity.this);
            }
        });
        return super.onCreateOptionsMenu(menu);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        JCCoreInterface.getInstance().jcLogout(null);
        m68580a();
        JCUIInterface.getInstance().stopJCWait();
        NetBroadcastReceiver.setListener(null);
        JCCoreHttpInterface.getInstance().loginOut(new RequestCallback() { // from class: co.tinode.tindroid.MallGridActivity.10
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
        super.onDestroy();
    }

    @Override // co.tinode.tindroid.listener.OnGoodsItemClickListener
    public void onGoodsItemClickP(final JCMallData jCMallData) {
        String str;
        if (jCMallData.getOnlyOne() == 1) {
            if (JCCoreHttpInterface.isNull(jCMallData.getName())) {
                str = "/";
            } else {
                str = ConstantUtils.PLACEHOLDER_STR_TWO + jCMallData.getName();
            }
            DialogUtil.showBuyDialog(this, "确定购买?", str, JCCoreInterface.integer2Money(jCMallData.getMoney()), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallGridActivity.13
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    MallGridActivity.this.m68579a(jCMallData.getId(), jCMallData.getMoney(), 1L, false);
                }
            });
        } else if (jCMallData.getFixed() == 1) {
            DialogUtil.showBuyCountFiexdDialog(this, "确定购买?", jCMallData, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallGridActivity.14
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    MallGridActivity.this.m68579a(jCMallData.getId(), jCMallData.getBuyTotalPrice(), jCMallData.getBuyNum(), false);
                }
            });
        } else {
            DialogUtil.showBuyCountDialog(this, "确定购买?", jCMallData, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallGridActivity.15
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    MallGridActivity.this.m68579a(jCMallData.getId(), jCMallData.getBuyTotalPrice(), jCMallData.getBuyNum(), false);
                }
            });
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m68580a();
        Cache.getTinode().setListener(null);
    }

    @Override // android.support.p019v4.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.MallGridActivity.9
            @Override // java.lang.Runnable
            public void run() {
                MallGridActivity.this.m68577c();
                MallGridActivity.this.m68578b();
            }
        }, 1000L);
        this.f3629d.setRefreshing(false);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Cache.getTinode().setListener(this.f3637l);
        m68576d();
        MyOrderMenu myOrderMenu = this.f3633h;
        if (myOrderMenu != null) {
            myOrderMenu.update();
        }
        listenerNetwork();
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
