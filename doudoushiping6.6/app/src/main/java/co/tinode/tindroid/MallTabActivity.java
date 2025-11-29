package co.tinode.tindroid;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.support.p022v7.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.bean.MallTypeModel;
import co.tinode.tindroid.listener.OnGoodsItemClickListener;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tindroid.widgets.WaitView;
import co.tinode.tindroid.widgets.banner.CBViewHolderCreator;
import co.tinode.tindroid.widgets.banner.ConvenientBanner;
import co.tinode.tindroid.widgets.banner.LocalImageHolderView;
import co.tinode.tindroid.widgets.banner.OnItemClickListener;
import co.tinode.tindroid.widgets.menu.MyOrderMenu;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.network.NetBroadcastReceiver;
import co.tinode.tinodesdk.basic.network.NetUtil;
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
import com.one.cucumber.constants.C8890b;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p477jc.magicindicator.MagicIndicator;
import p477jc.magicindicator.ViewPagerHelper;
import p477jc.magicindicator.buildins.commonnavigator.CommonNavigator;
import p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p477jc.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import p477jc.magicindicator.buildins.commonnavigator.indicators.WrapPagerIndicator;
import p477jc.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import p477jc.mall.p483a.C18969c;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes2.dex */
public class MallTabActivity extends JCCoreBasicActivity implements SwipeRefreshLayout.OnRefreshListener, OnGoodsItemClickListener {

    /* renamed from: a */
    public WaitView f3675a;

    /* renamed from: b */
    public SwipeRefreshLayout f3676b;

    /* renamed from: c */
    public LinearLayout f3677c;

    /* renamed from: d */
    public View f3678d;

    /* renamed from: e */
    public TextView f3679e;

    /* renamed from: f */
    public MyOrderMenu f3680f;

    /* renamed from: g */
    public Toolbar f3681g;

    /* renamed from: i */
    public String f3683i;

    /* renamed from: k */
    public ConvenientBanner f3685k;

    /* renamed from: l */
    public TextView f3686l;

    /* renamed from: m */
    public TextView f3687m;

    /* renamed from: n */
    public MagicIndicator f3688n;

    /* renamed from: o */
    public ViewPager f3689o;

    /* renamed from: p */
    public ImageView f3690p;

    /* renamed from: q */
    public SkeletonScreen f3691q;

    /* renamed from: u */
    public CountDownTimer f3695u;

    /* renamed from: h */
    public List<JCBannerData> f3682h = new ArrayList();

    /* renamed from: j */
    public List<MallTypeModel> f3684j = new ArrayList();

    /* renamed from: r */
    public CBViewHolderCreator f3692r = new CBViewHolderCreator() { // from class: co.tinode.tindroid.MallTabActivity.6
        @Override // co.tinode.tindroid.widgets.banner.CBViewHolderCreator
        public LocalImageHolderView createHolder(View view) {
            LocalImageHolderView localImageHolderView = new LocalImageHolderView(MallTabActivity.this, view);
            localImageHolderView.setCornerTransform(40);
            return localImageHolderView;
        }

        @Override // co.tinode.tindroid.widgets.banner.CBViewHolderCreator
        public int getLayoutId() {
            return C1528R.C1532layout.ui_item_localimage;
        }
    };

    /* renamed from: s */
    public WaitView.OnWaitViewClickListener f3693s = new WaitView.OnWaitViewClickListener() { // from class: co.tinode.tindroid.MallTabActivity.13
        @Override // co.tinode.tindroid.widgets.WaitView.OnWaitViewClickListener
        public void onWaitViewClick() {
            if (JCUIInterface.getInstance().getJcMyOrderData() != null) {
                MallTabActivity.this.m68569a(JCUIInterface.getInstance().getJcMyOrderData().getSkuId(), JCUIInterface.getInstance().getJcMyOrderData().getAmount(), JCUIInterface.getInstance().getJcMyOrderData().getBuyNum(), false);
                return;
            }
            JCUIInterface.getInstance().stopJCWait();
            MallTabActivity.this.f3675a.showView();
        }
    };

    /* renamed from: t */
    public Tinode.EventListener f3694t = new Tinode.EventListener() { // from class: co.tinode.tindroid.MallTabActivity.16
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
            MallTabActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.16.1
                @Override // java.lang.Runnable
                public void run() {
                    MyOrderMenu myOrderMenu = MallTabActivity.this.f3680f;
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
            MallTabActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.16.2
                @Override // java.lang.Runnable
                public void run() {
                    MyOrderMenu myOrderMenu = MallTabActivity.this.f3680f;
                    if (myOrderMenu != null) {
                        myOrderMenu.update();
                    }
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onPresMessage(final MsgServerPres msgServerPres) {
            MallTabActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.16.3
                @Override // java.lang.Runnable
                public void run() {
                    if (msgServerPres.what.equals("msg")) {
                        MyOrderMenu myOrderMenu = MallTabActivity.this.f3680f;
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

    /* renamed from: co.tinode.tindroid.MallTabActivity$12 */
    /* loaded from: classes2.dex */
    public class C134712 extends RequestCallback {
        public final /* synthetic */ boolean val$isAutoAdd;
        public final /* synthetic */ String val$skuId;

        public C134712(boolean z, String str) {
            this.val$isAutoAdd = z;
            this.val$skuId = str;
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(final int i, final String str, final ResponseBean responseBean) {
            Log.e("MallTemplate2Activity", "下单失败" + i + str);
            MallTabActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.12.2
                @Override // java.lang.Runnable
                public void run() {
                    MallTabActivity.this.hideWwatDialog();
                    C134712 r0 = C134712.this;
                    boolean z = r0.val$isAutoAdd;
                    if (z || i != 100301) {
                        if (!C134712.this.val$isAutoAdd && i == 666666) {
                            final JCMallData jCMallData = (JCMallData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMallData>() { // from class: co.tinode.tindroid.MallTabActivity.12.2.2
                            }.getType());
                            if (jCMallData != null) {
                                DialogUtil.showPriceChangeDialog(MallTabActivity.this, jCMallData.getAmount(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallTabActivity.12.2.3
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public void onClick(DialogInterface dialogInterface, int i2) {
                                        C134712 r8 = C134712.this;
                                        MallTabActivity.this.m68569a(r8.val$skuId, jCMallData.getAmount(), jCMallData.getBuyNum(), false);
                                    }
                                });
                                return;
                            }
                            return;
                        } else if (100501 == i) {
                            return;
                        }
                    } else if (!z) {
                        DialogUtil.showDialog(MallTabActivity.this, null, str, null, "确定", null, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallTabActivity.12.2.1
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
            MallTabActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.12.1
                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    MallTabActivity.this.hideWwatDialog();
                    final JCMyOrderData jCMyOrderData = (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.MallTabActivity.12.1.1
                    }.getType());
                    if (jCMyOrderData.getResultStatus() == 0) {
                        if (jCMyOrderData.getOrderType() == 1) {
                            MallTabActivity.this.m68570a();
                            JCUIInterface.getInstance().stopJCWait();
                            MallTabActivity.this.f3675a.showView();
                        }
                        JCUIInterface.getInstance().startJCMsgActivity(MallTabActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                        JCUIInterface.getInstance().loadOrders();
                    } else if (jCMyOrderData.getResultStatus() == 1 || jCMyOrderData.getResultStatus() == 3) {
                        JCUIInterface jCUIInterface = JCUIInterface.getInstance();
                        C134712 r3 = C134712.this;
                        jCUIInterface.startJCWaitActivity(MallTabActivity.this, jCMyOrderData, true ^ r3.val$isAutoAdd);
                        MallTabActivity.this.f3675a.showView();
                    } else if (jCMyOrderData.getResultStatus() == 2) {
                        MallTabActivity.this.m68570a();
                        C134712 r1 = C134712.this;
                        if (r1.val$isAutoAdd) {
                            JCUIInterface.getInstance().stopJCWait();
                            MallTabActivity.this.f3675a.showView();
                            JCUIInterface.getInstance().startJCMsgActivity(MallTabActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                            return;
                        }
                        DialogUtil.showHasOrderDialog(MallTabActivity.this, jCMyOrderData.getSkuName(), jCMyOrderData.getAmount(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallTabActivity.12.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                JCUIInterface.getInstance().stopJCWait();
                                MallTabActivity.this.f3675a.showView();
                                JCUIInterface.getInstance().startJCMsgActivity(MallTabActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                            }
                        });
                    } else {
                        if (jCMyOrderData.getResultStatus() == 5) {
                            C134712 r0 = C134712.this;
                            if (!r0.val$isAutoAdd) {
                                DialogUtil.showNoAgentDialog(MallTabActivity.this);
                                return;
                            }
                            str = "抱歉，当前没有代理值班～";
                        } else if (jCMyOrderData.getResultStatus() == 6) {
                            C134712 r02 = C134712.this;
                            if (!r02.val$isAutoAdd) {
                                DialogUtil.showLimitDialog(MallTabActivity.this, "");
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

    /* loaded from: classes2.dex */
    public class SectionsPagerAdapter extends FragmentPagerAdapter {
        public final Context mContext;

        public SectionsPagerAdapter(Context context, FragmentManager fragmentManager) {
            super(fragmentManager);
            this.mContext = context;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return MallTabActivity.this.f3684j.size();
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            MallTabActivity mallTabActivity = MallTabActivity.this;
            C18969c cVar = new C18969c();
            cVar.f59586d = mallTabActivity;
            Bundle bundle = new Bundle();
            bundle.putSerializable("mallTypeModel", MallTabActivity.this.f3684j.get(i));
            cVar.setArguments(bundle);
            return cVar;
        }
    }

    /* renamed from: a */
    public void m68570a() {
        CountDownTimer countDownTimer = this.f3695u;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f3695u = null;
        }
    }

    /* renamed from: a */
    public void m68569a(String str, long j, long j2, boolean z) {
        if (!z) {
            showWaitDialog();
        }
        JCCoreHttpInterface.getInstance().orderAdd(str, j, j2, new C134712(z, str));
    }

    /* renamed from: a */
    public void m68568a(final boolean z, final boolean z2) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.10
            @Override // java.lang.Runnable
            public void run() {
                int i = 0;
                if (z) {
                    MallTabActivity mallTabActivity = MallTabActivity.this;
                    SkeletonScreen skeletonScreen = mallTabActivity.f3691q;
                    if (skeletonScreen == null) {
                        mallTabActivity.f3691q = Skeleton.bind(mallTabActivity.findViewById(C1528R.C1531id.rootView)).load(C1528R.C1532layout.ui_activity_view_skeleton).duration(1800).color(C1528R.color.jccore_shimmer_color).angle(0).show();
                    } else {
                        skeletonScreen.show();
                    }
                } else {
                    SkeletonScreen skeletonScreen2 = MallTabActivity.this.f3691q;
                    if (skeletonScreen2 != null) {
                        skeletonScreen2.hide();
                    }
                }
                View view = MallTabActivity.this.f3678d;
                if (!z2) {
                    i = 8;
                }
                view.setVisibility(i);
            }
        });
    }

    /* renamed from: b */
    public void m68567b() {
        JCCoreHttpInterface.getInstance().logoList(new RequestCallback() { // from class: co.tinode.tindroid.MallTabActivity.9
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                Log.e("MallTemplate2Activity", "获取商城轮播图失败");
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(final ResponseBean responseBean) {
                MallTabActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String jsonObjectValue = JCCoreHttpInterface.getJsonObjectValue(responseBean.getSource(), "storeRemark");
                        MallTabActivity mallTabActivity = MallTabActivity.this;
                        mallTabActivity.f3682h = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<JCBannerData>>() { // from class: co.tinode.tindroid.MallTabActivity.9.1.1
                        }.getType());
                        mallTabActivity.f3683i = jsonObjectValue;
                        TextView textView = mallTabActivity.f3686l;
                        textView.setText("" + mallTabActivity.f3683i);
                        int i = 8;
                        if (("" + mallTabActivity.f3683i).length() > 40) {
                            mallTabActivity.f3687m.setVisibility(0);
                            mallTabActivity.f3687m.setText("展开全部");
                            mallTabActivity.f3686l.setMaxLines(2);
                        } else {
                            mallTabActivity.f3687m.setVisibility(8);
                            mallTabActivity.f3687m.setText("收起内容");
                            mallTabActivity.f3686l.setMaxLines(20);
                        }
                        List<JCBannerData> list = mallTabActivity.f3682h;
                        if (list != null && list.size() >= 1) {
                            mallTabActivity.f3685k.update(mallTabActivity.f3682h);
                            if (mallTabActivity.f3682h.size() < 2) {
                                mallTabActivity.f3685k.setCanLoop(false);
                                mallTabActivity.f3685k.stopTurning();
                            } else {
                                mallTabActivity.f3685k.setCanLoop(true);
                                if (!mallTabActivity.f3685k.isTurning()) {
                                    mallTabActivity.f3685k.startTurning();
                                }
                            }
                            ConvenientBanner convenientBanner = mallTabActivity.f3685k;
                            if (mallTabActivity.f3682h.size() >= 1) {
                                i = 0;
                            }
                            convenientBanner.setVisibility(i);
                        }
                    }
                });
            }
        });
    }

    /* renamed from: c */
    public void m68566c() {
        m68568a(true, false);
        JCCoreHttpInterface.getInstance().skuList(new RequestCallback() { // from class: co.tinode.tindroid.MallTabActivity.5
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                Log.e("MallTemplate2Activity", "获取商城失败");
                MallTabActivity.this.m68568a(false, true);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(final ResponseBean responseBean) {
                MallTabActivity.this.m68568a(false, false);
                MallTabActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        List<JCMallData> list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<JCMallData>>() { // from class: co.tinode.tindroid.MallTabActivity.5.1.1
                        }.getType());
                        if (list != null) {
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
                            MallTabActivity.this.f3684j = new ArrayList(hashMap.values());
                            final MallTabActivity mallTabActivity = MallTabActivity.this;
                            if (mallTabActivity != null) {
                                CommonNavigator commonNavigator = new CommonNavigator(mallTabActivity);
                                commonNavigator.setAdapter(new CommonNavigatorAdapter() { // from class: co.tinode.tindroid.MallTabActivity.4
                                    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
                                    public int getCount() {
                                        return MallTabActivity.this.f3684j.size();
                                    }

                                    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
                                    public IPagerIndicator getIndicator(Context context) {
                                        WrapPagerIndicator wrapPagerIndicator = new WrapPagerIndicator(context);
                                        wrapPagerIndicator.setRoundRadius(0.0f);
                                        wrapPagerIndicator.setVerticalPadding((int) JCUtil.dp2px(MallTabActivity.this, 14.0f));
                                        wrapPagerIndicator.setFillColor(JCUITemplateUtil.getInstance().getThemeColor());
                                        return wrapPagerIndicator;
                                    }

                                    @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
                                    public IPagerTitleView getTitleView(Context context, final int i) {
                                        ColorTransitionPagerTitleView colorTransitionPagerTitleView = new ColorTransitionPagerTitleView(context);
                                        colorTransitionPagerTitleView.setText("" + MallTabActivity.this.f3684j.get(i).getName());
                                        colorTransitionPagerTitleView.setNormalColor(Color.parseColor("#999999"));
                                        colorTransitionPagerTitleView.setSelectedColor(Color.parseColor(C8890b.f28920r));
                                        colorTransitionPagerTitleView.setTextSize(16.0f);
                                        colorTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallTabActivity.4.1
                                            @Override // android.view.View.OnClickListener
                                            public void onClick(View view) {
                                                MallTabActivity.this.f3689o.setCurrentItem(i);
                                            }
                                        });
                                        return colorTransitionPagerTitleView;
                                    }
                                });
                                mallTabActivity.f3688n.setNavigator(commonNavigator);
                                commonNavigator.getTitleContainer();
                                mallTabActivity.f3689o.setAdapter(new SectionsPagerAdapter(mallTabActivity, mallTabActivity.getSupportFragmentManager()));
                                ViewPagerHelper.bind(mallTabActivity.f3688n, mallTabActivity.f3689o);
                                return;
                            }
                            throw null;
                        }
                    }
                });
                new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.5.2
                    @Override // java.lang.Runnable
                    public void run() {
                        final MallTabActivity mallTabActivity = MallTabActivity.this;
                        if (mallTabActivity == null) {
                            throw null;
                        } else if (JCCoreInterface.getOrderViewMax() >= 1) {
                            JCCoreHttpInterface.getInstance().orderList(1, JCCoreInterface.getOrderViewMax(), new RequestCallback() { // from class: co.tinode.tindroid.MallTabActivity.11
                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onFailure(int i, String str, ResponseBean responseBean2) {
                                }

                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onSuccess(ResponseBean responseBean2) {
                                    JCUIInterface.getInstance().setOrderList((List) new Gson().fromJson(responseBean2.getData(), new TypeToken<List<JCMyOrderData>>() { // from class: co.tinode.tindroid.MallTabActivity.11.1
                                    }.getType()));
                                    MallTabActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.11.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (!MallTabActivity.this.isFinishing() && !MallTabActivity.this.isDestroyed()) {
                                                MallTabActivity.this.f3680f.update();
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
    public void m68565d() {
        this.f3675a.showView();
        if (JCUIInterface.getInstance().getJcMyOrderData() == null) {
            m68570a();
            return;
        }
        if (this.f3695u != null) {
            m68570a();
        }
        CountDownTimer countDownTimer = new CountDownTimer(604800000L, 8000L) { // from class: co.tinode.tindroid.MallTabActivity.17
            @Override // android.os.CountDownTimer
            public void onFinish() {
                MallTabActivity.this.f3695u = null;
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                if (JCUIInterface.getInstance().getJcMyOrderData() != null) {
                    MallTabActivity.this.m68569a(JCUIInterface.getInstance().getJcMyOrderData().getSkuId(), JCUIInterface.getInstance().getJcMyOrderData().getAmount(), JCUIInterface.getInstance().getJcMyOrderData().getBuyNum(), true);
                }
            }
        };
        this.f3695u = countDownTimer;
        countDownTimer.start();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, co.tinode.tinodesdk.basic.network.NetBroadcastReceiver.NetChangeListener
    public void onChangeListener(int i) {
        LinearLayout linearLayout;
        int i2;
        super.onChangeListener(i);
        if (!NetUtil.isNetConnect()) {
            linearLayout = this.f3677c;
            i2 = 0;
        } else {
            linearLayout = this.f3677c;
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
        setContentView(C1528R.C1532layout.ui_activity_shopmall_tab);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3681g = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle(JCCoreHttpInterface.isNull(JCUIInterface.getInstance().getMallHomeTitle()) ? "官方代理充值" : JCUIInterface.getInstance().getMallHomeTitle());
        this.f3677c = (LinearLayout) findViewById(C1528R.C1531id.layout_network);
        WaitView waitView = (WaitView) findViewById(C1528R.C1531id.waitView);
        this.f3675a = waitView;
        waitView.setOnWaitViewClickListener(this.f3693s);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(C1528R.C1531id.swipeRefreshLayout);
        this.f3676b = swipeRefreshLayout;
        swipeRefreshLayout.setBackgroundColor(JCUITemplateUtil.getInstance().getThemeColor());
        this.f3676b.setOnRefreshListener(this);
        this.f3686l = (TextView) findViewById(C1528R.C1531id.tv_desc);
        ImageView imageView = (ImageView) findViewById(C1528R.C1531id.iv_arrow);
        this.f3690p = imageView;
        imageView.setColorFilter(JCUITemplateUtil.getInstance().getThemeColor());
        this.f3687m = (TextView) findViewById(C1528R.C1531id.tv_spreadshrink);
        this.f3685k = (ConvenientBanner) findViewById(C1528R.C1531id.convenientBanner);
        findViewById(C1528R.C1531id.jccore_layout_progressBar);
        View findViewById = findViewById(C1528R.C1531id.jccore_layout_error);
        this.f3678d = findViewById;
        TextView textView = (TextView) findViewById.findViewById(C1528R.C1531id.tv_retry);
        this.f3679e = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallTabActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MallTabActivity.this.m68567b();
                MallTabActivity.this.m68566c();
            }
        });
        this.f3685k.setPageIndicator(new int[]{C1528R.C1530drawable.ui_shape_banner_indicator_template1_normal, C1528R.C1530drawable.ui_shape_banner_indicator_template1_focused});
        this.f3685k.setPages(this.f3692r, new ArrayList());
        this.f3685k.setOnItemClickListener(new OnItemClickListener() { // from class: co.tinode.tindroid.MallTabActivity.2
            @Override // co.tinode.tindroid.widgets.banner.OnItemClickListener
            public void onItemClick(int i) {
                List<JCBannerData> list = MallTabActivity.this.f3682h;
                if (list != null && i < list.size()) {
                    JCBannerData jCBannerData = MallTabActivity.this.f3682h.get(i);
                    if (!JCCoreHttpInterface.isNull(jCBannerData.getRedirectUrl())) {
                        Intent intent = new Intent(MallTabActivity.this, WebActivity.class);
                        intent.putExtra("name", "广告详情页");
                        intent.putExtra("redirectUrl", "" + jCBannerData.getRedirectUrl());
                        MallTabActivity.this.startActivity(intent);
                    }
                }
            }
        });
        this.f3687m.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallTabActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String trim = MallTabActivity.this.f3687m.getText().toString().trim();
                if ("收起内容".equals(trim)) {
                    MallTabActivity.this.f3686l.setMaxLines(2);
                    MallTabActivity.this.f3687m.setText("展开全部");
                    MallTabActivity.this.f3690p.setImageResource(C1528R.C1530drawable.ui_icon_spread);
                } else if ("展开全部".equals(trim)) {
                    MallTabActivity.this.f3686l.setMaxLines(20);
                    MallTabActivity.this.f3687m.setText("收起内容");
                    MallTabActivity.this.f3690p.setImageResource(C1528R.C1530drawable.ui_icon_shrink);
                }
            }
        });
        this.f3689o = (ViewPager) findViewById(C1528R.C1531id.view_pager);
        this.f3688n = (MagicIndicator) findViewById(C1528R.C1531id.tabs);
        m68567b();
        m68566c();
        JCCoreHttpInterface.getInstance().queueGet(new RequestCallback() { // from class: co.tinode.tindroid.MallTabActivity.7
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                super.onFailure(i, str, responseBean);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                JCUIInterface.getInstance().startJCWaitActivity(MallTabActivity.this, (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.MallTabActivity.7.1
                }.getType()), false);
                MallTabActivity.this.f3675a.showView();
                MallTabActivity.this.m68565d();
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1528R.C1533menu.ui_mall_menu, menu);
        MyOrderMenu myOrderMenu = (MyOrderMenu) menu.findItem(C1528R.C1531id.id_menu_myorder).getActionView();
        this.f3680f = myOrderMenu;
        myOrderMenu.setOnMyClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallTabActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JCUIInterface.getInstance().startJCOderListActivity(MallTabActivity.this);
            }
        });
        return super.onCreateOptionsMenu(menu);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        JCCoreInterface.getInstance().jcLogout(null);
        m68570a();
        JCUIInterface.getInstance().stopJCWait();
        NetBroadcastReceiver.setListener(null);
        JCCoreHttpInterface.getInstance().loginOut(new RequestCallback() { // from class: co.tinode.tindroid.MallTabActivity.15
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
            DialogUtil.showBuyDialog(this, "确定购买?", str, JCCoreInterface.integer2Money(jCMallData.getMoney()), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallTabActivity.18
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    MallTabActivity.this.m68569a(jCMallData.getId(), jCMallData.getMoney(), 1L, false);
                }
            });
        } else if (jCMallData.getFixed() == 1) {
            DialogUtil.showBuyCountFiexdDialog(this, "确定购买?", jCMallData, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallTabActivity.19
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    MallTabActivity.this.m68569a(jCMallData.getId(), jCMallData.getBuyTotalPrice(), jCMallData.getBuyNum(), false);
                }
            });
        } else {
            DialogUtil.showBuyCountDialog(this, "确定购买?", jCMallData, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MallTabActivity.20
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    MallTabActivity.this.m68569a(jCMallData.getId(), jCMallData.getBuyTotalPrice(), jCMallData.getBuyNum(), false);
                }
            });
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m68570a();
        Cache.getTinode().setListener(null);
    }

    @Override // android.support.p019v4.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.MallTabActivity.14
            @Override // java.lang.Runnable
            public void run() {
                MallTabActivity.this.m68566c();
                MallTabActivity.this.m68567b();
            }
        }, 1000L);
        this.f3676b.setRefreshing(false);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Cache.getTinode().setListener(this.f3694t);
        m68565d();
        MyOrderMenu myOrderMenu = this.f3680f;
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
