package co.tinode.tindroid;

import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.support.p022v7.app.ActionBar;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.OrderRecycleViewAdapter;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.SPUtils;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.basic.recycler.AutoSwipeRefreshLayout;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.JCMallData;
import co.tinode.tinodesdk.model.JCMyOrderData;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerInfo;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.ServerMessage;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes2.dex */
public class OrderActivity extends JCCoreBasicActivity implements SwipeRefreshLayout.OnRefreshListener, RecyclerViewScrollListener.OnLoadListener {

    /* renamed from: y */
    public static final String f3764y = "co.tinode.tindroid.OrderActivity";

    /* renamed from: b */
    public AutoSwipeRefreshLayout f3766b;

    /* renamed from: c */
    public LoadRecyclerView f3767c;

    /* renamed from: d */
    public OrderRecycleViewAdapter f3768d;

    /* renamed from: e */
    public ClipboardManager f3769e;

    /* renamed from: f */
    public FooterData f3770f;

    /* renamed from: j */
    public String f3774j;

    /* renamed from: k */
    public JCMyOrderData f3775k;

    /* renamed from: l */
    public View f3776l;

    /* renamed from: m */
    public View f3777m;

    /* renamed from: n */
    public TextView f3778n;

    /* renamed from: p */
    public Toolbar f3780p;

    /* renamed from: s */
    public SkeletonScreen f3783s;

    /* renamed from: a */
    public boolean f3765a = true;

    /* renamed from: g */
    public int f3771g = 1;

    /* renamed from: h */
    public int f3772h = 10;

    /* renamed from: i */
    public boolean f3773i = false;

    /* renamed from: o */
    public boolean f3779o = false;

    /* renamed from: q */
    public String f3781q = null;

    /* renamed from: r */
    public String f3782r = null;

    /* renamed from: t */
    public View.OnClickListener f3784t = new View.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.7
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OrderActivity orderActivity = OrderActivity.this;
            JCMyOrderData jCMyOrderData = orderActivity.f3775k;
            if (jCMyOrderData != null) {
                JCCoreHttpInterface.getInstance().orderUpdate(jCMyOrderData.getId(), 1, new C147111());
                OrderActivity.this.f3775k.setUserComment(1);
                OrderActivity orderActivity2 = OrderActivity.this;
                orderActivity2.f3768d.m68523a(orderActivity2.f3775k.getId());
            }
        }
    };

    /* renamed from: u */
    public DialogInterface.OnClickListener f3785u = new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.8
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            final OrderActivity orderActivity = OrderActivity.this;
            JCMyOrderData jCMyOrderData = orderActivity.f3775k;
            if (jCMyOrderData != null) {
                String id = jCMyOrderData.getId();
                orderActivity.showWaitDialog();
                JCCoreHttpInterface.getInstance().orderFinish(id, new RequestCallback() { // from class: co.tinode.tindroid.OrderActivity.13
                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onFailure(int i2, String str, ResponseBean responseBean) {
                        OrderActivity.this.hideWwatDialog();
                        JCCoreApplication.showJcToast(str);
                    }

                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onSuccess(ResponseBean responseBean) {
                        OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.13.1
                            @Override // java.lang.Runnable
                            public void run() {
                                OrderActivity.this.hideWwatDialog();
                                OrderActivity.this.f3766b.autoRefresh();
                                JCCoreApplication.showJcToast("订单已完成");
                            }
                        });
                    }
                });
            }
        }
    };

    /* renamed from: v */
    public View.OnClickListener f3786v = new View.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.9
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OrderActivity orderActivity = OrderActivity.this;
            JCMyOrderData jCMyOrderData = orderActivity.f3775k;
            if (jCMyOrderData != null) {
                JCCoreHttpInterface.getInstance().orderUpdate(jCMyOrderData.getId(), 2, new C147111());
                OrderActivity.this.f3775k.setUserComment(2);
                OrderActivity orderActivity2 = OrderActivity.this;
                orderActivity2.f3768d.m68523a(orderActivity2.f3775k.getId());
            }
        }
    };

    /* renamed from: w */
    public DialogInterface.OnClickListener f3787w = new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.10
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (OrderActivity.this.f3775k != null) {
                if (JCCoreInterface.getMoneyView() == 2) {
                    OrderActivity orderActivity = OrderActivity.this;
                    orderActivity.m68528a(1, orderActivity.f3775k.getId(), OrderActivity.this.f3775k.getSkuId(), OrderActivity.this.f3775k.getAmount(), OrderActivity.this.f3775k.getBuyNum());
                    return;
                }
                OrderActivity orderActivity2 = OrderActivity.this;
                orderActivity2.m68526a(orderActivity2.f3775k);
            }
        }
    };

    /* renamed from: x */
    public Tinode.EventListener f3788x = new Tinode.EventListener() { // from class: co.tinode.tindroid.OrderActivity.18
        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onCtrlMessage(MsgServerCtrl msgServerCtrl) {
            super.onCtrlMessage(msgServerCtrl);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onDataMessage(MsgServerData msgServerData) {
            super.onDataMessage(msgServerData);
            OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.18.1
                @Override // java.lang.Runnable
                public void run() {
                    OrderActivity.this.f3768d.notifyDataSetChanged();
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onInfoMessage(MsgServerInfo msgServerInfo) {
            super.onInfoMessage(msgServerInfo);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onMessage(ServerMessage serverMessage) {
            super.onMessage(serverMessage);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onMetaMessage(MsgServerMeta msgServerMeta) {
            super.onMetaMessage(msgServerMeta);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onPresMessage(MsgServerPres msgServerPres) {
            OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.18.2
                @Override // java.lang.Runnable
                public void run() {
                    OrderActivity.this.f3768d.notifyDataSetChanged();
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onRawMessage(String str) {
            super.onRawMessage(str);
        }
    };

    /* renamed from: co.tinode.tindroid.OrderActivity$11 */
    /* loaded from: classes2.dex */
    public class C147111 extends RequestCallback {
        public C147111() {
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(int i, final String str, ResponseBean responseBean) {
            OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.11.2
                @Override // java.lang.Runnable
                public void run() {
                    OrderActivity.this.hideWwatDialog();
                    JCCoreApplication.showJcToast(str);
                }
            });
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(ResponseBean responseBean) {
            OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.11.1
                @Override // java.lang.Runnable
                public void run() {
                    JCCoreApplication.showJcToast("订单已评价");
                    OrderActivity.this.hideWwatDialog();
                }
            });
        }
    }

    /* renamed from: co.tinode.tindroid.OrderActivity$14 */
    /* loaded from: classes2.dex */
    public class C147814 extends RequestCallback {
        public final /* synthetic */ JCMyOrderData val$JCMyOrderData;

        public C147814(JCMyOrderData jCMyOrderData) {
            this.val$JCMyOrderData = jCMyOrderData;
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(int i, String str, ResponseBean responseBean) {
            OrderActivity.this.hideWwatDialog();
            if (100303 == i) {
                JCCoreApplication.showJcToast("该商品已下架");
            } else {
                JCCoreApplication.showJcToast(str);
            }
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(ResponseBean responseBean) {
            if (this.val$JCMyOrderData != null) {
                final JCMallData jCMallData = (JCMallData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMallData>() { // from class: co.tinode.tindroid.OrderActivity.14.1
                }.getType());
                OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.14.2
                    @Override // java.lang.Runnable
                    public void run() {
                        OrderActivity.this.hideWwatDialog();
                        JCMallData jCMallData2 = jCMallData;
                        if (jCMallData2 != null) {
                            String str = "";
                            if (jCMallData2.getOnlyOne() == 1) {
                                if (jCMallData.getMoney() < 1) {
                                    jCMallData.setMoney(C147814.this.val$JCMyOrderData.getAmount());
                                }
                                OrderActivity orderActivity = OrderActivity.this;
                                if (!JCCoreHttpInterface.isNull(jCMallData.getName())) {
                                    str = jCMallData.getName();
                                }
                                DialogUtil.showBuyDialog(orderActivity, "确定购买?", str, JCCoreInterface.integer2Money(jCMallData.getMoney()), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.14.2.1
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public void onClick(DialogInterface dialogInterface, int i) {
                                        C147814 r9 = C147814.this;
                                        OrderActivity.this.m68528a(1, r9.val$JCMyOrderData.getId(), jCMallData.getId(), jCMallData.getMoney(), 1L);
                                    }
                                });
                                return;
                            }
                            C147814 r0 = C147814.this;
                            OrderActivity orderActivity2 = OrderActivity.this;
                            if (!JCCoreHttpInterface.isNull(r0.val$JCMyOrderData.getSkuName())) {
                                str = C147814.this.val$JCMyOrderData.getSkuName();
                            }
                            DialogUtil.showBuyDialog(orderActivity2, "确定购买?", str, JCCoreInterface.integer2Money(C147814.this.val$JCMyOrderData.getAmount()), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.14.2.2
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i) {
                                    C147814 r9 = C147814.this;
                                    OrderActivity.this.m68528a(1, r9.val$JCMyOrderData.getId(), C147814.this.val$JCMyOrderData.getSkuId(), C147814.this.val$JCMyOrderData.getAmount(), C147814.this.val$JCMyOrderData.getBuyNum());
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    /* renamed from: co.tinode.tindroid.OrderActivity$15 */
    /* loaded from: classes2.dex */
    public class C148315 extends RequestCallback {
        public final /* synthetic */ long val$buyNum;
        public final /* synthetic */ int val$checkQuantity;
        public final /* synthetic */ String val$id;
        public final /* synthetic */ long val$money;
        public final /* synthetic */ String val$skuId;

        public C148315(String str, String str2, long j, long j2, int i) {
            this.val$id = str;
            this.val$skuId = str2;
            this.val$money = j;
            this.val$buyNum = j2;
            this.val$checkQuantity = i;
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(final int i, final String str, final ResponseBean responseBean) {
            String str2 = OrderActivity.f3764y;
            Log.e(str2, "下单失败" + i + str);
            OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.15.2
                @Override // java.lang.Runnable
                public void run() {
                    OrderActivity.this.hideWwatDialog();
                    int i2 = i;
                    if (i2 == 100301) {
                        DialogUtil.showDialog(OrderActivity.this, null, str, null, "确定", null, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.15.2.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i3) {
                            }
                        });
                    } else if (i2 == 777777) {
                        DialogUtil.showMuchOrderDialog(OrderActivity.this, "该代理超出最大订单量，可能造成订单处理缓慢，是否继续进行？", new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.15.2.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i3) {
                                C148315 r9 = C148315.this;
                                OrderActivity.this.m68528a(2, r9.val$id, r9.val$skuId, r9.val$money, r9.val$buyNum);
                            }
                        });
                    } else if (i2 == 666666) {
                        final JCMallData jCMallData = (JCMallData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMallData>() { // from class: co.tinode.tindroid.OrderActivity.15.2.3
                        }.getType());
                        if (jCMallData != null) {
                            DialogUtil.showPriceChangeDialog(OrderActivity.this, jCMallData.getAmount(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.15.2.4
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i3) {
                                    C148315 r9 = C148315.this;
                                    OrderActivity.this.m68528a(r9.val$checkQuantity, r9.val$id, r9.val$skuId, jCMallData.getAmount(), C148315.this.val$buyNum);
                                }
                            });
                        }
                    } else if (100501 != i2) {
                        JCCoreApplication.showJcToast(str);
                    }
                }
            });
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(final ResponseBean responseBean) {
            OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.15.1
                /* JADX WARN: Code restructure failed: missing block: B:5:0x004a, code lost:
                    if (r0.getOrderType() == 1) goto L6;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r7 = this;
                        co.tinode.tindroid.OrderActivity$15 r0 = co.tinode.tindroid.OrderActivity.C148315.this
                        co.tinode.tindroid.OrderActivity r0 = co.tinode.tindroid.OrderActivity.this
                        r0.hideWwatDialog()
                        com.google.gson.Gson r0 = new com.google.gson.Gson
                        r0.<init>()
                        co.tinode.tinodesdk.http.ResponseBean r1 = r2
                        java.lang.String r1 = r1.getData()
                        co.tinode.tindroid.OrderActivity$15$1$1 r2 = new co.tinode.tindroid.OrderActivity$15$1$1
                        r2.<init>()
                        java.lang.reflect.Type r2 = r2.getType()
                        java.lang.Object r0 = r0.fromJson(r1, r2)
                        co.tinode.tinodesdk.model.JCMyOrderData r0 = (co.tinode.tinodesdk.model.JCMyOrderData) r0
                        int r1 = r0.getResultStatus()
                        r2 = 1
                        if (r1 != 0) goto L54
                        co.tinode.tindroid.JCUIInterface r1 = co.tinode.tindroid.JCUIInterface.getInstance()
                        co.tinode.tindroid.OrderActivity$15 r3 = co.tinode.tindroid.OrderActivity.C148315.this
                        co.tinode.tindroid.OrderActivity r3 = co.tinode.tindroid.OrderActivity.this
                        java.lang.String r4 = r0.getAgentTinodeIdEncode()
                        java.lang.String r5 = r0.getId()
                        int r6 = r0.getOrderType()
                        r1.startJCMsgActivity(r3, r4, r5, r6)
                        co.tinode.tindroid.JCUIInterface r1 = co.tinode.tindroid.JCUIInterface.getInstance()
                        r1.loadOrders()
                        int r0 = r0.getOrderType()
                        if (r0 != r2) goto Lb6
                    L4c:
                        co.tinode.tindroid.JCUIInterface r0 = co.tinode.tindroid.JCUIInterface.getInstance()
                        r0.stopJCWait()
                        goto Lb6
                    L54:
                        int r1 = r0.getResultStatus()
                        if (r1 == r2) goto La4
                        int r1 = r0.getResultStatus()
                        r3 = 3
                        if (r1 != r3) goto L62
                        goto La4
                    L62:
                        int r1 = r0.getResultStatus()
                        r2 = 2
                        if (r1 != r2) goto L7e
                        co.tinode.tindroid.OrderActivity$15 r1 = co.tinode.tindroid.OrderActivity.C148315.this
                        co.tinode.tindroid.OrderActivity r1 = co.tinode.tindroid.OrderActivity.this
                        java.lang.String r2 = r0.getSkuName()
                        long r3 = r0.getAmount()
                        co.tinode.tindroid.OrderActivity$15$1$2 r5 = new co.tinode.tindroid.OrderActivity$15$1$2
                        r5.<init>()
                        co.tinode.tindroid.widgets.DialogUtil.showHasOrderDialog(r1, r2, r3, r5)
                        goto L4c
                    L7e:
                        int r1 = r0.getResultStatus()
                        r2 = 5
                        if (r1 != r2) goto L8d
                        co.tinode.tindroid.OrderActivity$15 r0 = co.tinode.tindroid.OrderActivity.C148315.this
                        co.tinode.tindroid.OrderActivity r0 = co.tinode.tindroid.OrderActivity.this
                        co.tinode.tindroid.widgets.DialogUtil.showNoAgentDialog(r0)
                        goto Lb6
                    L8d:
                        int r0 = r0.getResultStatus()
                        r1 = 6
                        if (r0 != r1) goto L9e
                        co.tinode.tindroid.OrderActivity$15 r0 = co.tinode.tindroid.OrderActivity.C148315.this
                        co.tinode.tindroid.OrderActivity r0 = co.tinode.tindroid.OrderActivity.this
                        java.lang.String r1 = ""
                        co.tinode.tindroid.widgets.DialogUtil.showLimitDialog(r0, r1)
                        goto Lb6
                    L9e:
                        java.lang.String r0 = "网络异常"
                        co.tinode.tinodesdk.JCCoreApplication.showJcToast(r0)
                        goto Lb6
                    La4:
                        co.tinode.tindroid.JCUIInterface r1 = co.tinode.tindroid.JCUIInterface.getInstance()
                        co.tinode.tindroid.OrderActivity$15 r3 = co.tinode.tindroid.OrderActivity.C148315.this
                        co.tinode.tindroid.OrderActivity r3 = co.tinode.tindroid.OrderActivity.this
                        r1.startJCWaitActivity(r3, r0, r2)
                        co.tinode.tindroid.OrderActivity$15 r0 = co.tinode.tindroid.OrderActivity.C148315.this
                        co.tinode.tindroid.OrderActivity r0 = co.tinode.tindroid.OrderActivity.this
                        r0.finish()
                    Lb6:
                        co.tinode.tindroid.OrderActivity$15 r0 = co.tinode.tindroid.OrderActivity.C148315.this
                        co.tinode.tindroid.OrderActivity r0 = co.tinode.tindroid.OrderActivity.this
                        r1 = 0
                        r0.f3774j = r1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.OrderActivity.C148315.RunnableC14841.run():void");
                }
            });
        }
    }

    /* renamed from: a */
    public void m68530a() {
        JCCoreHttpInterface.getInstance().orderList(this.f3771g, this.f3772h, this.f3781q, new RequestCallback() { // from class: co.tinode.tindroid.OrderActivity.17
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                Log.e(OrderActivity.f3764y, "获取订单失败");
                OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.17.2
                    @Override // java.lang.Runnable
                    public void run() {
                        SkeletonScreen skeletonScreen = OrderActivity.this.f3783s;
                        if (skeletonScreen != null) {
                            skeletonScreen.hide();
                        }
                        OrderActivity orderActivity = OrderActivity.this;
                        orderActivity.f3767c.setEmptyView(orderActivity.f3777m);
                        if (OrderActivity.this.f3768d.getItemCount() > 0) {
                            OrderActivity.this.m68529a(-1);
                        }
                    }
                });
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(final ResponseBean responseBean) {
                OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.17.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SkeletonScreen skeletonScreen = OrderActivity.this.f3783s;
                        if (skeletonScreen != null) {
                            skeletonScreen.hide();
                        }
                        OrderActivity orderActivity = OrderActivity.this;
                        orderActivity.f3767c.setEmptyView(orderActivity.f3776l);
                        List list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<JCMyOrderData>>() { // from class: co.tinode.tindroid.OrderActivity.17.1.1
                        }.getType());
                        OrderActivity.this.f3773i = list.size() >= OrderActivity.this.f3771g;
                        OrderActivity orderActivity2 = OrderActivity.this;
                        if (orderActivity2.f3771g == 1 && orderActivity2.f3768d.getItemCount() > 0) {
                            OrderRecycleViewAdapter orderRecycleViewAdapter = OrderActivity.this.f3768d;
                            orderRecycleViewAdapter.f3814c.clear();
                            orderRecycleViewAdapter.notifyDataSetChanged();
                        }
                        OrderRecycleViewAdapter orderRecycleViewAdapter2 = OrderActivity.this.f3768d;
                        orderRecycleViewAdapter2.f3814c.addAll(list);
                        orderRecycleViewAdapter2.notifyDataSetChanged();
                        OrderActivity orderActivity3 = OrderActivity.this;
                        boolean z = orderActivity3.f3773i;
                        int i = 2;
                        if (z) {
                            if (z) {
                                i = -1;
                            } else if (z || !orderActivity3.f3765a) {
                                orderActivity3 = OrderActivity.this;
                            } else {
                                i = 0;
                            }
                        }
                        orderActivity3.m68529a(i);
                        if (OrderActivity.this.f3771g == 1) {
                            SPUtils.putData("ordercache_" + JCCoreInterface.getInstance().getJcCoreUserData().getId(), responseBean.getData());
                        }
                    }
                });
                OrderActivity.this.f3779o = true;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m68529a(int r4) {
        /*
            r3 = this;
            r0 = -1
            r1 = 1
            r2 = 0
            if (r4 == r0) goto L4d
            if (r4 == 0) goto L35
            if (r4 == r1) goto L1d
            r0 = 2
            if (r4 == r0) goto Ld
            goto L6b
        Ld:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f3767c
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            r4.setShowFooter(r1)
            goto L5c
        L1d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f3767c
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            r4.setShowProgressBar(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            android.content.res.Resources r0 = r3.getResources()
            int r2 = co.tinode.tindroid.C1528R.string.load_more
            goto L64
        L35:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f3767c
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            android.content.res.Resources r0 = r3.getResources()
            int r2 = co.tinode.tindroid.C1528R.string.load_more_before
            goto L64
        L4d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f3767c
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            r4.setShowFooter(r2)
        L5c:
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3770f
            android.content.res.Resources r0 = r3.getResources()
            int r2 = co.tinode.tindroid.C1528R.string.load_more_complete
        L64:
            java.lang.String r0 = r0.getString(r2)
            r4.setTitle(r0)
        L6b:
            co.tinode.tindroid.OrderRecycleViewAdapter r4 = r3.f3768d
            if (r4 == 0) goto L7b
            co.tinode.tinodesdk.basic.recycler.FooterData r0 = r3.f3770f
            r4.f3819h = r0
            int r0 = r4.getItemCount()
            int r0 = r0 - r1
            r4.notifyItemChanged(r0)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.OrderActivity.m68529a(int):void");
    }

    /* renamed from: a */
    public void m68528a(int i, String str, String str2, long j, long j2) {
        JCCoreHttpInterface.getInstance().orderAgain(JCCoreInterface.getInstance().getJcCoreUserData().getOrderAgainMode(), i, str, str2, j, j2, new C148315(str, str2, j, j2, i));
    }

    /* renamed from: a */
    public void m68526a(JCMyOrderData jCMyOrderData) {
        if (jCMyOrderData == null) {
            JCCoreApplication.showJcToast("网络错误");
            return;
        }
        showWaitDialog();
        JCCoreHttpInterface.getInstance().skuGet(jCMyOrderData.getSkuId(), new C147814(jCMyOrderData));
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ActionBar actionBar;
        String str;
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_order);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3780p = toolbar;
        setSupportActionBar(toolbar);
        this.f3781q = getIntent().getStringExtra("orderCode");
        this.f3782r = getIntent().getStringExtra("title");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        if (JCCoreHttpInterface.isNull(this.f3782r)) {
            actionBar = getSupportActionBar();
            str = "我的订单";
        } else {
            actionBar = getSupportActionBar();
            str = this.f3782r;
        }
        actionBar.setTitle(str);
        this.f3776l = findViewById(C1528R.C1531id.jccore_layout_empty);
        findViewById(C1528R.C1531id.jccore_layout_progressBar);
        this.f3777m = findViewById(C1528R.C1531id.jccore_layout_error);
        TextView textView = (TextView) findViewById(C1528R.C1531id.tv_retry);
        this.f3778n = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                OrderActivity orderActivity = OrderActivity.this;
                SkeletonScreen skeletonScreen = orderActivity.f3783s;
                if (skeletonScreen == null) {
                    orderActivity.f3783s = Skeleton.bind(orderActivity.findViewById(C1528R.C1531id.rootView)).load(C1528R.C1532layout.ui_activity_view_skeleton_order).duration(1800).color(C1528R.color.jccore_shimmer_color).angle(0).show();
                } else {
                    skeletonScreen.show();
                }
                OrderActivity.this.onRefresh();
            }
        });
        this.f3766b = (AutoSwipeRefreshLayout) findViewById(C1528R.C1531id.swipe_container);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C1528R.C1531id.recycleVieworder);
        this.f3767c = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        OrderRecycleViewAdapter orderRecycleViewAdapter = new OrderRecycleViewAdapter(this);
        this.f3768d = orderRecycleViewAdapter;
        this.f3767c.setAdapter(orderRecycleViewAdapter);
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(SPUtils.getData("ordercache_" + JCCoreInterface.getInstance().getJcCoreUserData().getId(), ""));
        String sb2 = sb.toString();
        if (!JCCoreHttpInterface.isNull(sb2)) {
            List list = (List) new Gson().fromJson(sb2, new TypeToken<List<JCMyOrderData>>() { // from class: co.tinode.tindroid.OrderActivity.2
            }.getType());
            if (list == null || list.size() < 1) {
                SkeletonScreen skeletonScreen = this.f3783s;
                if (skeletonScreen == null) {
                    this.f3783s = Skeleton.bind(findViewById(C1528R.C1531id.rootView)).load(C1528R.C1532layout.ui_activity_view_skeleton_order).duration(1800).color(C1528R.color.jccore_shimmer_color).angle(0).show();
                } else {
                    skeletonScreen.show();
                }
            } else {
                OrderRecycleViewAdapter orderRecycleViewAdapter2 = this.f3768d;
                orderRecycleViewAdapter2.f3814c.addAll(list);
                orderRecycleViewAdapter2.notifyDataSetChanged();
            }
        }
        m68530a();
        this.f3767c.setOnLoadListener(this);
        this.f3766b.setOnRefreshListener(this);
        this.f3770f = new FooterData(false, false, getResources().getString(C1528R.string.load_more_before));
        this.f3769e = (ClipboardManager) getSystemService("clipboard");
        this.f3768d.f3815d = new OrderRecycleViewAdapter.OnCopyListener() { // from class: co.tinode.tindroid.OrderActivity.3
            @Override // co.tinode.tindroid.OrderRecycleViewAdapter.OnCopyListener
            public void onCopy(String str2) {
                OrderActivity.this.f3769e.setText(str2);
                JCCoreApplication.showJcToast("复制成功");
            }
        };
        this.f3768d.f3818g = new OrderRecycleViewAdapter.OnWidgetsClickListener() { // from class: co.tinode.tindroid.OrderActivity.4
            @Override // co.tinode.tindroid.OrderRecycleViewAdapter.OnWidgetsClickListener
            public void onWidgetsClick(int i) {
                JCMyOrderData jCMyOrderData = (JCMyOrderData) OrderActivity.this.f3768d.m68524a(i);
                if (jCMyOrderData != null) {
                    JCUIInterface.getInstance().startJCMsgActivity(OrderActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                    OrderActivity.this.f3774j = jCMyOrderData.getId();
                }
            }
        };
        this.f3768d.f3816e = new OrderRecycleViewAdapter.OnWidgetsClickListener() { // from class: co.tinode.tindroid.OrderActivity.5
            @Override // co.tinode.tindroid.OrderRecycleViewAdapter.OnWidgetsClickListener
            public void onWidgetsClick(int i) {
                OrderActivity orderActivity;
                final JCMyOrderData jCMyOrderData = (JCMyOrderData) OrderActivity.this.f3768d.m68524a(i);
                if (jCMyOrderData != null) {
                    if (jCMyOrderData.getStatus() == 1) {
                        DialogUtil.showCancleOrderDialog(OrderActivity.this, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.OrderActivity.5.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i2) {
                                final OrderActivity orderActivity2 = OrderActivity.this;
                                JCMyOrderData jCMyOrderData2 = jCMyOrderData;
                                orderActivity2.showWaitDialog();
                                JCCoreHttpInterface.getInstance().orderCancel(jCMyOrderData2.getId(), 3, new RequestCallback() { // from class: co.tinode.tindroid.OrderActivity.12
                                    @Override // co.tinode.tinodesdk.http.RequestCallback
                                    public void onFailure(int i3, String str2, ResponseBean responseBean) {
                                        OrderActivity.this.hideWwatDialog();
                                        JCCoreApplication.showJcToast(str2);
                                    }

                                    @Override // co.tinode.tinodesdk.http.RequestCallback
                                    public void onSuccess(ResponseBean responseBean) {
                                        OrderActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.12.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                OrderActivity.this.hideWwatDialog();
                                                OrderActivity.this.f3766b.autoRefresh();
                                                JCCoreApplication.showJcToast("订单已取消");
                                            }
                                        });
                                    }
                                });
                            }
                        });
                        return;
                    }
                    if (jCMyOrderData.getStatus() == 8) {
                        OrderActivity orderActivity2 = OrderActivity.this;
                        DialogUtil.showFinishDialog(orderActivity2, "完成订单", "确定完成这笔订单吗？", orderActivity2.f3785u);
                        orderActivity = OrderActivity.this;
                    } else {
                        OrderActivity orderActivity3 = OrderActivity.this;
                        DialogUtil.showOrderOKDialog(orderActivity3, jCMyOrderData, orderActivity3.f3787w, orderActivity3.f3784t, orderActivity3.f3786v);
                        orderActivity = OrderActivity.this;
                    }
                    orderActivity.f3775k = jCMyOrderData;
                }
            }
        };
        this.f3768d.f3817f = new OrderRecycleViewAdapter.OnWidgetsClickListener() { // from class: co.tinode.tindroid.OrderActivity.6
            @Override // co.tinode.tindroid.OrderRecycleViewAdapter.OnWidgetsClickListener
            public void onWidgetsClick(int i) {
                JCMyOrderData jCMyOrderData = (JCMyOrderData) OrderActivity.this.f3768d.m68524a(i);
                if (jCMyOrderData != null) {
                    if (jCMyOrderData.getStatus() == 1 || jCMyOrderData.getStatus() == 8) {
                        JCUIInterface.getInstance().startJCMsgActivity(OrderActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                        OrderActivity.this.f3774j = jCMyOrderData.getId();
                    } else if (JCCoreInterface.getMoneyView() == 2) {
                        OrderActivity.this.m68528a(1, jCMyOrderData.getId(), jCMyOrderData.getSkuId(), jCMyOrderData.getAmount(), jCMyOrderData.getBuyNum());
                    } else {
                        OrderActivity.this.m68526a(jCMyOrderData);
                    }
                }
            }
        };
        JCUIInterface.getInstance().setHasCreateOrder(false);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener.OnLoadListener
    public void onLoad() {
        if (!NetUtil.isNetConnect()) {
            m68529a(0);
            this.f3766b.setRefreshing(false);
        } else if (!this.f3773i || !this.f3765a) {
            m68529a(2);
        } else {
            this.f3771g++;
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.16
                @Override // java.lang.Runnable
                public void run() {
                    OrderActivity.this.m68530a();
                }
            }, 1000L);
            m68529a(1);
            this.f3766b.setRefreshing(false);
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Cache.getTinode().setListener(null);
    }

    @Override // android.support.p019v4.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        if (!NetUtil.isNetConnect()) {
            m68529a(0);
            this.f3766b.setRefreshing(false);
            return;
        }
        m68529a(-1);
        this.f3765a = true;
        this.f3771g = 1;
        OrderRecycleViewAdapter orderRecycleViewAdapter = this.f3768d;
        orderRecycleViewAdapter.f3814c.clear();
        orderRecycleViewAdapter.notifyDataSetChanged();
        m68530a();
        this.f3766b.setRefreshing(false);
        m68529a(0);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (JCUIInterface.getInstance().isHasCreateOrder()) {
            this.f3766b.autoRefresh();
            JCUIInterface.getInstance().setHasCreateOrder(false);
        } else if (JCCoreHttpInterface.isNull(this.f3774j)) {
            if (this.f3779o) {
                this.f3766b.autoRefresh();
            }
            Cache.getTinode().setListener(this.f3788x);
        }
        this.f3768d.notifyDataSetChanged();
        JCCoreHttpInterface.getInstance().orderGet(this.f3774j, new RequestCallback() { // from class: co.tinode.tindroid.OrderActivity.19
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                final JCMyOrderData jCMyOrderData = (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.OrderActivity.19.1
                }.getType());
                OrderActivity orderActivity = OrderActivity.this;
                orderActivity.f3774j = "";
                orderActivity.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.OrderActivity.19.2
                    @Override // java.lang.Runnable
                    public void run() {
                        OrderActivity orderActivity2 = OrderActivity.this;
                        if (!(orderActivity2 == null || orderActivity2.isFinishing())) {
                            OrderRecycleViewAdapter orderRecycleViewAdapter = OrderActivity.this.f3768d;
                            JCMyOrderData jCMyOrderData2 = jCMyOrderData;
                            if (!(orderRecycleViewAdapter.f3814c == null || jCMyOrderData2 == null)) {
                                for (int i = 0; i < orderRecycleViewAdapter.f3814c.size(); i++) {
                                    if (("" + jCMyOrderData2.getId()).equals("" + ((JCMyOrderData) orderRecycleViewAdapter.f3814c.get(i)).getId())) {
                                        orderRecycleViewAdapter.f3814c.set(i, jCMyOrderData2);
                                        orderRecycleViewAdapter.notifyDataSetChanged();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                });
            }
        });
        Cache.getTinode().setListener(this.f3788x);
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
