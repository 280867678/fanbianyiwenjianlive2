package com.one.cucumber.utils;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.RequestManager;
import com.google.gson.Gson;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.AbstractC8888a;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AdSimpleGameBean;
import com.one.cucumber.entity.AllADBean;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.GameInfoBean;
import com.one.cucumber.entity.StartUpCombine;
import com.one.cucumber.entity.event.MainEvent;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.airborne.AirborneActivity;
import com.one.cucumber.p292ui.create.CreativeCenterActivity;
import com.one.cucumber.p292ui.main.MainActivity;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.square.detail.SquareDetailActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.web.WebActivity;
import com.success.wtsecret.wtsecret.C12047m;
import com.tape.applet.C12143a;
import com.tape.applet.C12144b;
import com.tomatolive.library.TomatoLiveSDK;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p418c.C16310c;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.one.cucumber.utils.a */
/* loaded from: classes3.dex */
public class C10606a {

    /* renamed from: a */
    private static volatile C10606a f36052a;

    /* renamed from: b */
    private ArrayList<AllADBean> f36053b;

    /* renamed from: c */
    private HashMap<Integer, AllADBean> f36054c;

    /* renamed from: d */
    private boolean f36055d = false;

    /* renamed from: e */
    private boolean f36056e = false;

    /* renamed from: com.one.cucumber.utils.a$a */
    /* loaded from: classes4.dex */
    public static class C10610a {

        /* renamed from: a */
        public static final int f36061a = 1;

        /* renamed from: b */
        public static final int f36062b = 2;

        /* renamed from: c */
        public static final int f36063c = 3;

        /* renamed from: d */
        public static final int f36064d = 4;

        /* renamed from: e */
        public static final int f36065e = 5;

        /* renamed from: f */
        public static final int f36066f = 6;

        /* renamed from: g */
        public static final int f36067g = 7;

        /* renamed from: h */
        public static final int f36068h = 8;

        /* renamed from: i */
        public static final int f36069i = 9;

        /* renamed from: j */
        public static final int f36070j = 10;

        /* renamed from: k */
        public static final int f36071k = 11;

        /* renamed from: l */
        public static final int f36072l = 12;

        /* renamed from: m */
        public static final int f36073m = 13;

        /* renamed from: n */
        public static final int f36074n = 14;
    }

    private C10606a() {
    }

    /* renamed from: a */
    public static C10606a m36738a() {
        if (f36052a == null) {
            synchronized (C10606a.class) {
                if (f36052a == null) {
                    f36052a = new C10606a();
                }
            }
        }
        return f36052a;
    }

    /* renamed from: b */
    public ArrayList<AllADBean> m36725b() {
        return this.f36053b;
    }

    /* renamed from: a */
    public void m36728a(ArrayList<AllADBean> arrayList) {
        this.f36053b = arrayList;
        this.f36054c = new HashMap<>();
        Iterator<AllADBean> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AllADBean next = it2.next();
            this.f36054c.put(Integer.valueOf(next.getTypeid()), next);
        }
    }

    @AbstractC0209ag
    /* renamed from: d */
    private ArrayList<ADBean> m36716d(int i) {
        AllADBean allADBean;
        HashMap<Integer, AllADBean> hashMap = this.f36054c;
        if (hashMap == null || (allADBean = hashMap.get(Integer.valueOf(i))) == null) {
            return null;
        }
        return allADBean.getAds();
    }

    @AbstractC0209ag
    /* renamed from: d */
    private ADBean m36715d(ArrayList<ADBean> arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<ADBean> it2 = arrayList.iterator();
            int i = 0;
            while (it2.hasNext()) {
                int adWeight = it2.next().getAdWeight();
                if (adWeight < 0) {
                    adWeight = 0;
                }
                i += adWeight;
            }
            if (i <= 0) {
                return arrayList.get(C10680c.m36317b(arrayList.size()));
            }
            double random = Math.random();
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ADBean aDBean = arrayList.get(i3);
                int adWeight2 = aDBean.getAdWeight();
                if (adWeight2 > 0) {
                    i2 += adWeight2;
                    if ((i2 * 1.0f) / i > random) {
                        return aDBean;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public StartUpCombine.StartPageAdBean m36727a(List<StartUpCombine.StartPageAdBean> list) {
        if (list != null && list.size() > 0) {
            int i = 0;
            for (StartUpCombine.StartPageAdBean startPageAdBean : list) {
                int adWeight = startPageAdBean.getAdWeight();
                if (adWeight < 0) {
                    adWeight = 0;
                }
                i += adWeight;
            }
            if (i <= 0) {
                return list.get(C10680c.m36317b(list.size()));
            }
            double random = Math.random();
            int i2 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                StartUpCombine.StartPageAdBean startPageAdBean2 = list.get(i3);
                int adWeight2 = startPageAdBean2.getAdWeight();
                if (adWeight2 > 0) {
                    i2 += adWeight2;
                    if ((i2 * 1.0f) / i > random) {
                        return startPageAdBean2;
                    }
                }
            }
        }
        return null;
    }

    @AbstractC0209ag
    /* renamed from: e */
    private ADBean m36713e(int i) {
        return m36715d(m36716d(i));
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static ADBean m36737a(int i) {
        return m36738a().m36713e(i);
    }

    @AbstractC0209ag
    /* renamed from: b */
    public static ADBean m36722b(ArrayList<ADBean> arrayList) {
        return m36738a().m36715d(arrayList);
    }

    @AbstractC0209ag
    /* renamed from: b */
    public static ArrayList<ADBean> m36724b(int i) {
        return m36738a().m36716d(i);
    }

    /* renamed from: c */
    public static void m36718c(ArrayList<AllADBean> arrayList) {
        m36738a().m36728a(arrayList);
    }

    /* renamed from: a */
    public static void m36735a(Context context, ADBean aDBean) {
        String str;
        String str2;
        if (context == null || aDBean == null) {
            C10650ay.m36467a("没有配置广告");
            return;
        }
        String linkAddr = aDBean.getLinkAddr();
        int linkType = aDBean.getLinkType();
        if (linkType != 19) {
            switch (linkType) {
                case 1:
                    m36734a(context, aDBean.getLinkAddr());
                    break;
                case 2:
                    VideoPlayActivity.m37181a(context, Integer.parseInt(aDBean.getLinkAddr()), aDBean.getAdName(), aDBean.getAddress());
                    break;
                case 3:
                case 4:
                    NavActivity.m40359a(context, Integer.parseInt(aDBean.getLinkAddr()), 1, aDBean.getAdName());
                    break;
                case 5:
                    m36734a(context, aDBean.getLinkAddr() + "?Seq=" + C10633an.m36595a().m36575b(C8911g.f29067c, "") + "&Authorization=" + C10633an.m36595a().m36569e());
                    break;
                case 6:
                    m36723b(context, aDBean);
                    break;
                case 7:
                    MainActivity.m39414b(context);
                    break;
                case 8:
                    EventBus.getDefault().post(new MainEvent(1002));
                    if (!(context instanceof MainActivity) && (context instanceof Activity)) {
                        ((Activity) context).finish();
                        break;
                    }
                    break;
                case 9:
                    TomatoLiveSDK.getSingleton().toLiveActivity(context, aDBean.getLinkAddr());
                    break;
                case 10:
                    C8967c.m41225a(C8987b.C8999d.C9000a.C9005c.C9006a.f29690g);
                    CreativeCenterActivity.m39977a(context);
                    break;
                case 11:
                    PromoteActivity.m38495a(context);
                    break;
                case 12:
                    if (!m36730a(linkAddr)) {
                        UserSpaceActivity.m38662a(context, linkAddr);
                        break;
                    }
                    break;
                case 13:
                    if (!m36730a(linkAddr)) {
                        SquareDetailActivity.m38008a(context, linkAddr);
                        break;
                    }
                    break;
                case 14:
                    if (!m36730a(linkAddr)) {
                        try {
                            AdSimpleGameBean adSimpleGameBean = (AdSimpleGameBean) new Gson().fromJson(linkAddr, (Class<Object>) AdSimpleGameBean.class);
                            if ((context instanceof Activity) && adSimpleGameBean != null) {
                                m36738a().m36736a((Activity) context, adSimpleGameBean.getGameId(), adSimpleGameBean.getGameCorpId());
                                break;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            C10650ay.m36467a("游戏信息参数解析异常");
                            break;
                        }
                    }
                    break;
                case 15:
                    AirborneActivity.m40272a(context);
                    break;
                case 16:
                    String a = C12047m.m31553a().m31552a(1025);
                    if (!TextUtils.isEmpty(a)) {
                        WebActivity.start(context, a);
                        break;
                    } else {
                        C10650ay.m36467a("没有配置访问地址");
                        return;
                    }
                default:
                    C10650ay.m36467a("不支持的跳转格式，请升级版本");
                    break;
            }
        } else {
            VipRechargeActivity.m38389a(context);
        }
        switch (aDBean.getShowLocation()) {
            case 1:
                str = aDBean.getModuleId() == 1 ? "精选广告" : "频道广告";
                str2 = "2";
                break;
            case 2:
                str = C9025c.C9058c.f29894b;
                str2 = "3";
                break;
            case 3:
                str = C9025c.C9026a.f29737c;
                str2 = "4";
                break;
            case 4:
                str = "我的广告";
                str2 = "5";
                break;
            case 5:
                str = C9025c.C9026a.f29739e;
                str2 = AbstractC8888a.f28876f;
                break;
            case 6:
                str = C9025c.C9026a.f29738d;
                str2 = "7";
                break;
            case 7:
                str = "精选配置模块广告";
                str2 = AbstractC8888a.f28878h;
                break;
            case 8:
                str = C9025c.C9026a.f29740f;
                str2 = AbstractC8888a.f28879i;
                break;
            case 9:
                str = "精选banner下方广告";
                str2 = "10";
                break;
            case 10:
                str = "游戏广告中心";
                str2 = AbstractC8888a.f28881k;
                break;
            case 11:
                str = "蒙层广告";
                str2 = AbstractC8888a.f28882l;
                break;
            default:
                str = "";
                str2 = str;
                break;
        }
        C8932e.m41311a(C9025c.C9026a.f29735a, str, aDBean.getAdName() + "");
        m36729a(String.valueOf(aDBean.getId()), str2, aDBean.isFromLive());
    }

    /* renamed from: a */
    private static boolean m36730a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return false;
        }
        C10650ay.m36467a("跳转参数缺失");
        return true;
    }

    /* renamed from: a */
    public static void m36729a(String str, String str2, boolean z) {
        C10633an.m36595a().m36565g();
        C8940b.m41306a(C8915i.f29371q, String.class).m41250a("bannerId", str).m41250a("bannerType", str2).m41250a("adCls", Integer.valueOf(z ? 2 : 1)).m41253a((RequestCallback) null);
    }

    /* renamed from: a */
    public static void m36732a(StartUpCombine.StartPageAdBean startPageAdBean) {
        if (startPageAdBean != null) {
            m36729a(String.valueOf(startPageAdBean.getId()), "1", false);
        }
    }

    /* renamed from: a */
    public static void m36734a(Context context, String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addFlags(C16398a.f51297ad);
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.getMessage();
            C10650ay.m36467a("跳转的地址不支持打开");
        }
    }

    /* renamed from: b */
    private static void m36723b(final Context context, ADBean aDBean) {
        C8940b.m41306a(C8915i.f29148aQ, GameInfoBean.class).m41250a("id", aDBean.getLinkAddr()).m41253a(new RequestCallback<GameInfoBean>() { // from class: com.one.cucumber.utils.a.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameInfoBean> baseModel2, boolean z) {
                ArrayList<GameInfoBean> arrayList = baseModel2.dataList;
                if (arrayList.size() <= 0) {
                    C10650ay.m36472a(C8607R.string.game_into_fail);
                    return;
                }
                GameInfoBean gameInfoBean = arrayList.get(0);
                Context context2 = context;
                C12144b a = C12143a.m31176a(context2, gameInfoBean.getProgramId() + "", gameInfoBean.getSecretKey(), gameInfoBean.getLinkAddr(), gameInfoBean.getAppid());
                if (!a.m31168a() || gameInfoBean.getGameType() != 2) {
                    C10650ay.m36472a(C8607R.string.game_into_fail);
                } else {
                    C12143a.m31172a(a, gameInfoBean.getGameId());
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GameInfoBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36472a(C8607R.string.game_into_fail);
            }
        });
    }

    /* renamed from: c */
    public List<ADBean> m36719c(int i) {
        ArrayList<ADBean> d = m36738a().m36716d(1);
        ArrayList arrayList = new ArrayList();
        if (d != null && d.size() > 0) {
            Iterator<ADBean> it2 = d.iterator();
            while (it2.hasNext()) {
                ADBean next = it2.next();
                if (i == next.getModuleId()) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public void m36720c() {
        C8940b.m41306a(C8915i.f29146aO, AllADBean.class).m41250a(C16310c.f50908v, (Object) 0).m41254a(4).m41253a(new RequestCallback<AllADBean>() { // from class: com.one.cucumber.utils.a.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AllADBean> baseModel2, boolean z) {
                C10606a.m36718c(baseModel2.dataList);
                C10606a.this.m36733a(C10606a.m36737a(11));
                C10606a.this.m36733a(C10606a.m36737a(12));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m36733a(ADBean aDBean) {
        if (aDBean != null && !TextUtils.isEmpty(aDBean.getThumbnail())) {
            RequestManager with = Glide.with(BaseApplication.getInstance().getApplication());
            with.load(C8915i.m41417a(1002) + aDBean.getThumbnail()).priority(Priority.IMMEDIATE).preload();
        }
    }

    /* renamed from: a */
    public void m36736a(final Activity activity, String str, int i) {
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).showWaitingDialog();
        }
        C8940b.m41306a(C8915i.f29347ed, GameBean.class).m41250a("gameId", str).m41250a("gameCorp", Integer.valueOf(i)).m41253a(new RequestCallback<GameBean>() { // from class: com.one.cucumber.utils.a.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameBean> baseModel2, boolean z) {
                if (baseModel2.dataList == null || baseModel2.dataList.size() <= 0) {
                    C10650ay.m36467a("进入游戏失败（游戏信息获取失败）");
                    return;
                }
                C10680c.m36316b(activity, baseModel2.dataList.get(0));
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                Activity activity2 = activity;
                if (activity2 instanceof BaseActivity) {
                    ((BaseActivity) activity2).hideWaitingDialog();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GameBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36467a("进入游戏失败（游戏信息获取失败）");
            }
        });
    }

    /* renamed from: d */
    public boolean m36717d() {
        return this.f36055d;
    }

    /* renamed from: a */
    public void m36726a(boolean z) {
        this.f36055d = z;
    }

    /* renamed from: e */
    public boolean m36714e() {
        return this.f36056e;
    }

    /* renamed from: b */
    public void m36721b(boolean z) {
        this.f36056e = z;
    }

    /* renamed from: f */
    public void m36712f() {
        this.f36055d = false;
        this.f36056e = false;
    }
}
