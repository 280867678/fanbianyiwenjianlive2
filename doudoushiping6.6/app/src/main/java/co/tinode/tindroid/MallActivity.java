package co.tinode.tindroid;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.text.SpannableString;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.MallRecycleViewAdapter;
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
import java.util.List;
import java.util.Map;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes2.dex */
public class MallActivity extends JCCoreBasicActivity implements SwipeRefreshLayout.OnRefreshListener {

    /* renamed from: a */
    public WaitView f3613a;

    /* renamed from: b */
    public LoadRecyclerView f3614b;

    /* renamed from: c */
    public MallRecycleViewAdapter f3615c;

    /* renamed from: d */
    public SwipeRefreshLayout f3616d;

    /* renamed from: e */
    public LinearLayout f3617e;

    /* renamed from: f */
    public View f3618f;

    /* renamed from: g */
    public TextView f3619g;

    /* renamed from: h */
    public MyOrderMenu f3620h;

    /* renamed from: i */
    public Toolbar f3621i;

    /* renamed from: j */
    public SkeletonScreen f3622j;

    /* renamed from: k */
    public WaitView.OnWaitViewClickListener f3623k = new WaitView.OnWaitViewClickListener() { // from class: co.tinode.tindroid.MallActivity.10
        @Override // co.tinode.tindroid.widgets.WaitView.OnWaitViewClickListener
        public void onWaitViewClick() {
            if (JCUIInterface.getInstance().getJcMyOrderData() != null) {
                MallActivity.this.m68584a(JCUIInterface.getInstance().getJcMyOrderData().getSkuId(), JCUIInterface.getInstance().getJcMyOrderData().getAmount(), JCUIInterface.getInstance().getJcMyOrderData().getBuyNum(), false);
                return;
            }
            JCUIInterface.getInstance().stopJCWait();
            MallActivity.this.f3613a.showView();
        }
    };

    /* renamed from: l */
    public Tinode.EventListener f3624l = new Tinode.EventListener() { // from class: co.tinode.tindroid.MallActivity.13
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
            MallActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallActivity.13.1
                @Override // java.lang.Runnable
                public void run() {
                    MyOrderMenu myOrderMenu = MallActivity.this.f3620h;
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
            MallActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallActivity.13.2
                @Override // java.lang.Runnable
                public void run() {
                    MyOrderMenu myOrderMenu = MallActivity.this.f3620h;
                    if (myOrderMenu != null) {
                        myOrderMenu.update();
                    }
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onPresMessage(final MsgServerPres msgServerPres) {
            MallActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallActivity.13.3
                @Override // java.lang.Runnable
                public void run() {
                    if (msgServerPres.what.equals("msg")) {
                        MyOrderMenu myOrderMenu = MallActivity.this.f3620h;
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
    public CountDownTimer f3625m;

    /* renamed from: co.tinode.tindroid.MallActivity$9 */
    /* loaded from: classes2.dex */
    public class C12539 extends RequestCallback {
        public final /* synthetic */ boolean val$isAutoAdd;
        public final /* synthetic */ String val$skuId;

        public C12539(boolean z, String str) {
            this.val$isAutoAdd = z;
            this.val$skuId = str;
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(final int i, final String str, final ResponseBean responseBean) {
            Log.e("MallActivity", "下单失败" + i + str);
            MallActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallActivity.9.2
                @Override // java.lang.Runnable
                public void run() {
                    MallActivity.this.hideWwatDialog();
                    C12539 r0 = C12539.this;
                    boolean z = r0.val$isAutoAdd;
                    if (z || i != 100301) {
                        if (!C12539.this.val$isAutoAdd && i == 666666) {
                            final JCMallData jCMallData = (JCMallData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMallData>() { // from class: co.tinode.tindroid.MallActivity.9.2.2
                            }.getType());
                            if (jCMallData != null) {
                                DialogUtil.showPriceChangeDialog(MallActivity.this, jCMallData.getAmount(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallActivity.9.2.3
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public void onClick(DialogInterface dialogInterface, int i2) {
                                        C12539 r8 = C12539.this;
                                        MallActivity.this.m68584a(r8.val$skuId, jCMallData.getAmount(), jCMallData.getBuyNum(), false);
                                    }
                                });
                                return;
                            }
                            return;
                        } else if (i == 100501) {
                            return;
                        }
                    } else if (!z) {
                        DialogUtil.showDialog(MallActivity.this, null, str, null, "确定", null, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallActivity.9.2.1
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
            MallActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallActivity.9.1
                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    MallActivity.this.hideWwatDialog();
                    final JCMyOrderData jCMyOrderData = (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.MallActivity.9.1.1
                    }.getType());
                    if (jCMyOrderData.getResultStatus() == 0) {
                        if (jCMyOrderData.getOrderType() == 1) {
                            MallActivity.this.m68585a();
                            JCUIInterface.getInstance().stopJCWait();
                            MallActivity.this.f3613a.showView();
                        }
                        JCUIInterface.getInstance().startJCMsgActivity(MallActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                        JCUIInterface.getInstance().loadOrders();
                    } else if (jCMyOrderData.getResultStatus() == 1 || jCMyOrderData.getResultStatus() == 3) {
                        JCUIInterface jCUIInterface = JCUIInterface.getInstance();
                        C12539 r3 = C12539.this;
                        jCUIInterface.startJCWaitActivity(MallActivity.this, jCMyOrderData, true ^ r3.val$isAutoAdd);
                        MallActivity.this.f3613a.showView();
                    } else if (jCMyOrderData.getResultStatus() == 2) {
                        MallActivity.this.m68585a();
                        C12539 r1 = C12539.this;
                        if (r1.val$isAutoAdd) {
                            JCUIInterface.getInstance().stopJCWait();
                            MallActivity.this.f3613a.showView();
                            JCUIInterface.getInstance().startJCMsgActivity(MallActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                            return;
                        }
                        DialogUtil.showHasOrderDialog(MallActivity.this, jCMyOrderData.getSkuName(), jCMyOrderData.getAmount(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallActivity.9.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                JCUIInterface.getInstance().stopJCWait();
                                MallActivity.this.f3613a.showView();
                                JCUIInterface.getInstance().startJCMsgActivity(MallActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                            }
                        });
                    } else {
                        if (jCMyOrderData.getResultStatus() == 5) {
                            C12539 r0 = C12539.this;
                            if (!r0.val$isAutoAdd) {
                                DialogUtil.showNoAgentDialog(MallActivity.this);
                                return;
                            }
                            str = "抱歉，当前没有代理值班～";
                        } else if (jCMyOrderData.getResultStatus() == 6) {
                            C12539 r02 = C12539.this;
                            if (!r02.val$isAutoAdd) {
                                DialogUtil.showLimitDialog(MallActivity.this, "");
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
    public void m68585a() {
        CountDownTimer countDownTimer = this.f3625m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f3625m = null;
        }
    }

    /* renamed from: a */
    public void m68584a(String str, long j, long j2, boolean z) {
        if (!z) {
            showWaitDialog();
        }
        JCCoreHttpInterface.getInstance().orderAdd(str, j, j2, new C12539(z, str));
    }

    /* renamed from: b */
    public void m68583b() {
        JCCoreHttpInterface.getInstance().logoList(new RequestCallback() { // from class: co.tinode.tindroid.MallActivity.6
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                Log.e("MallActivity", "获取商城轮播图失败");
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(final ResponseBean responseBean) {
                MallActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallActivity.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String jsonObjectValue = JCCoreHttpInterface.getJsonObjectValue(responseBean.getSource(), "storeRemark");
                        MallRecycleViewAdapter mallRecycleViewAdapter = MallActivity.this.f3615c;
                        mallRecycleViewAdapter.f3671d = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<JCBannerData>>() { // from class: co.tinode.tindroid.MallActivity.6.1.1
                        }.getType());
                        mallRecycleViewAdapter.f3672e = jsonObjectValue;
                        mallRecycleViewAdapter.notifyItemChanged(0);
                    }
                });
            }
        });
    }

    /* renamed from: c */
    public void m68582c() {
        this.f3614b.setEmptyView(null);
        SkeletonScreen skeletonScreen = this.f3622j;
        if (skeletonScreen == null) {
            this.f3622j = Skeleton.bind(findViewById(C1528R.C1531id.rootView)).load(C1528R.C1532layout.ui_activity_view_skeleton).duration(1800).color(C1528R.color.jccore_shimmer_color).angle(0).show();
        } else {
            skeletonScreen.show();
        }
        JCCoreHttpInterface.getInstance().skuList(new RequestCallback() { // from class: co.tinode.tindroid.MallActivity.7
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                Log.e("MallActivity", "获取商城失败");
                MallActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallActivity.7.3
                    @Override // java.lang.Runnable
                    public void run() {
                        SkeletonScreen skeletonScreen2 = MallActivity.this.f3622j;
                        if (skeletonScreen2 != null) {
                            skeletonScreen2.hide();
                        }
                        MallActivity mallActivity = MallActivity.this;
                        mallActivity.f3614b.setEmptyView(mallActivity.f3618f);
                    }
                });
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(final ResponseBean responseBean) {
                MallActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallActivity.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        List list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<JCMallData>>() { // from class: co.tinode.tindroid.MallActivity.7.1.1
                        }.getType());
                        if (list != null) {
                            MallRecycleViewAdapter mallRecycleViewAdapter = MallActivity.this.f3615c;
                            if (mallRecycleViewAdapter != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add("banner");
                                arrayList.addAll(list);
                                mallRecycleViewAdapter.f3670c = arrayList;
                                mallRecycleViewAdapter.notifyDataSetChanged();
                                SkeletonScreen skeletonScreen2 = MallActivity.this.f3622j;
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
                new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.MallActivity.7.2
                    @Override // java.lang.Runnable
                    public void run() {
                        final MallActivity mallActivity = MallActivity.this;
                        if (mallActivity == null) {
                            throw null;
                        } else if (JCCoreInterface.getOrderViewMax() >= 1) {
                            JCCoreHttpInterface.getInstance().orderList(1, JCCoreInterface.getOrderViewMax(), new RequestCallback() { // from class: co.tinode.tindroid.MallActivity.8
                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onFailure(int i, String str, ResponseBean responseBean2) {
                                }

                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onSuccess(ResponseBean responseBean2) {
                                    JCUIInterface.getInstance().setOrderList((List) new Gson().fromJson(responseBean2.getData(), new TypeToken<List<JCMyOrderData>>() { // from class: co.tinode.tindroid.MallActivity.8.1
                                    }.getType()));
                                    MallActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallActivity.8.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (!MallActivity.this.isFinishing() && !MallActivity.this.isDestroyed()) {
                                                MallActivity.this.f3620h.update();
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
    public void m68581d() {
        this.f3613a.showView();
        if (JCUIInterface.getInstance().getJcMyOrderData() == null) {
            m68585a();
            return;
        }
        if (this.f3625m != null) {
            m68585a();
        }
        CountDownTimer countDownTimer = new CountDownTimer(604800000L, 8000L) { // from class: co.tinode.tindroid.MallActivity.14
            @Override // android.os.CountDownTimer
            public void onFinish() {
                MallActivity.this.f3625m = null;
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                if (JCUIInterface.getInstance().getJcMyOrderData() != null) {
                    MallActivity.this.m68584a(JCUIInterface.getInstance().getJcMyOrderData().getSkuId(), JCUIInterface.getInstance().getJcMyOrderData().getAmount(), JCUIInterface.getInstance().getJcMyOrderData().getBuyNum(), true);
                }
            }
        };
        this.f3625m = countDownTimer;
        countDownTimer.start();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, co.tinode.tinodesdk.basic.network.NetBroadcastReceiver.NetChangeListener
    public void onChangeListener(int i) {
        LinearLayout linearLayout;
        int i2;
        super.onChangeListener(i);
        if (!NetUtil.isNetConnect()) {
            linearLayout = this.f3617e;
            i2 = 0;
        } else {
            linearLayout = this.f3617e;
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
        setContentView(C1528R.C1532layout.ui_activity_shopmall);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3621i = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        String mallHomeTitle = JCCoreHttpInterface.isNull(JCUIInterface.getInstance().getMallHomeTitle()) ? "官方代理充值" : JCUIInterface.getInstance().getMallHomeTitle();
        SpannableString spannableString = new SpannableString(mallHomeTitle);
        JCUIInterface.getInstance().richTextSub(spannableString, mallHomeTitle, mallHomeTitle, Color.parseColor("#333333"));
        getSupportActionBar().setTitle(spannableString);
        this.f3617e = (LinearLayout) findViewById(C1528R.C1531id.layout_network);
        this.f3613a = (WaitView) findViewById(C1528R.C1531id.waitView);
        this.f3614b = (LoadRecyclerView) findViewById(C1528R.C1531id.recycleView);
        this.f3616d = (SwipeRefreshLayout) findViewById(C1528R.C1531id.swipeRefreshLayout);
        findViewById(C1528R.C1531id.jccore_layout_progressBar);
        View findViewById = findViewById(C1528R.C1531id.jccore_layout_error);
        this.f3618f = findViewById;
        TextView textView = (TextView) findViewById.findViewById(C1528R.C1531id.tv_retry);
        this.f3619g = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MallActivity.this.m68583b();
                MallActivity.this.m68582c();
            }
        });
        this.f3616d.setOnRefreshListener(this);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: co.tinode.tindroid.MallActivity.2
            @Override // android.support.p022v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                return i == 0 ? 2 : 1;
            }
        });
        this.f3614b.setLayoutManager(gridLayoutManager);
        MallRecycleViewAdapter mallRecycleViewAdapter = new MallRecycleViewAdapter(this);
        this.f3615c = mallRecycleViewAdapter;
        this.f3614b.setAdapter(mallRecycleViewAdapter);
        this.f3615c.f3674g = new MallRecycleViewAdapter.OnGoodsItemClickListener() { // from class: co.tinode.tindroid.MallActivity.3
            @Override // co.tinode.tindroid.MallRecycleViewAdapter.OnGoodsItemClickListener
            public void onItemClick(View view, int i) {
                String str;
                Object obj = MallActivity.this.f3615c.f3670c.get(i);
                if (obj instanceof JCMallData) {
                    final JCMallData jCMallData = (JCMallData) obj;
                    if (jCMallData.getOnlyOne() == 1) {
                        MallActivity mallActivity = MallActivity.this;
                        if (JCCoreHttpInterface.isNull(jCMallData.getName())) {
                            str = "/";
                        } else {
                            str = ConstantUtils.PLACEHOLDER_STR_TWO + jCMallData.getName();
                        }
                        DialogUtil.showBuyDialog(mallActivity, "确定购买?", str, JCCoreInterface.integer2Money(jCMallData.getMoney()), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallActivity.3.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i2) {
                                MallActivity.this.m68584a(jCMallData.getId(), jCMallData.getMoney(), 1L, false);
                            }
                        });
                    } else if (jCMallData.getFixed() == 1) {
                        DialogUtil.showBuyCountFiexdDialog(MallActivity.this, "确定购买?", jCMallData, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallActivity.3.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i2) {
                                MallActivity.this.m68584a(jCMallData.getId(), jCMallData.getBuyTotalPrice(), jCMallData.getBuyNum(), false);
                            }
                        });
                    } else {
                        DialogUtil.showBuyCountDialog(MallActivity.this, "确定购买?", jCMallData, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallActivity.3.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i2) {
                                MallActivity.this.m68584a(jCMallData.getId(), jCMallData.getBuyTotalPrice(), jCMallData.getBuyNum(), false);
                            }
                        });
                    }
                }
            }
        };
        this.f3613a.setOnWaitViewClickListener(this.f3623k);
        m68583b();
        m68582c();
        JCCoreHttpInterface.getInstance().queueGet(new RequestCallback() { // from class: co.tinode.tindroid.MallActivity.4
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                super.onFailure(i, str, responseBean);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                JCUIInterface.getInstance().startJCWaitActivity(MallActivity.this, (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.MallActivity.4.1
                }.getType()), false);
                MallActivity.this.f3613a.showView();
                MallActivity.this.m68581d();
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1528R.C1533menu.ui_mall_menu, menu);
        MyOrderMenu myOrderMenu = (MyOrderMenu) menu.findItem(C1528R.C1531id.id_menu_myorder).getActionView();
        this.f3620h = myOrderMenu;
        myOrderMenu.setOnMyClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JCUIInterface.getInstance().startJCOderListActivity(MallActivity.this);
            }
        });
        return super.onCreateOptionsMenu(menu);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        JCCoreInterface.getInstance().jcLogout(null);
        m68585a();
        JCUIInterface.getInstance().stopJCWait();
        NetBroadcastReceiver.setListener(null);
        JCCoreHttpInterface.getInstance().loginOut(new RequestCallback() { // from class: co.tinode.tindroid.MallActivity.12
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

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m68585a();
        Cache.getTinode().setListener(null);
    }

    @Override // android.support.p019v4.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.MallActivity.11
            @Override // java.lang.Runnable
            public void run() {
                MallActivity.this.m68582c();
                MallActivity.this.m68583b();
            }
        }, 1000L);
        this.f3616d.setRefreshing(false);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Cache.getTinode().setListener(this.f3624l);
        m68581d();
        MyOrderMenu myOrderMenu = this.f3620h;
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
