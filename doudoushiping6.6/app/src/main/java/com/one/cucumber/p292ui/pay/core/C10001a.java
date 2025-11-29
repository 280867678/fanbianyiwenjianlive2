package com.one.cucumber.p292ui.pay.core;

import android.app.Activity;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.AbstractC8888a;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AgentOrderFlagBean;
import com.one.cucumber.entity.JcAppFlagBean;
import com.one.cucumber.entity.ParamBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.tape.applet.C12143a;
import com.tape.applet.C12144b;
import com.toad.jccustomer.JCCustomerInterface;
import java.util.HashMap;

/* renamed from: com.one.cucumber.ui.pay.core.a */
/* loaded from: classes4.dex */
public class C10001a {

    /* renamed from: a */
    private static C10001a f33642a;

    /* renamed from: b */
    private String f33643b = null;

    /* renamed from: com.one.cucumber.ui.pay.core.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10012a {
        /* renamed from: a */
        void mo38223a();

        /* renamed from: a */
        void mo38222a(String str);
    }

    /* renamed from: com.one.cucumber.ui.pay.core.a$b */
    /* loaded from: classes4.dex */
    public interface AbstractC10013b {
        void onResult(boolean z);
    }

    /* renamed from: com.one.cucumber.ui.pay.core.a$c */
    /* loaded from: classes3.dex */
    public @interface AbstractC10014c {

        /* renamed from: a */
        public static final int f33668a = 1;

        /* renamed from: b */
        public static final int f33669b = 2;
    }

    /* renamed from: com.one.cucumber.ui.pay.core.a$d */
    /* loaded from: classes3.dex */
    public @interface AbstractC10015d {

        /* renamed from: a */
        public static final int f33670a = 1;

        /* renamed from: b */
        public static final int f33671b = 2;

        /* renamed from: c */
        public static final int f33672c = 3;
    }

    /* renamed from: a */
    public static C10001a m38465a() {
        if (f33642a == null) {
            synchronized (C10001a.class) {
                if (f33642a == null) {
                    f33642a = new C10001a();
                }
            }
        }
        return f33642a;
    }

    private C10001a() {
    }

    /* renamed from: a */
    public void m38455a(String str) {
        this.f33643b = str;
    }

    /* renamed from: b */
    public String m38454b() {
        return TextUtils.isEmpty(this.f33643b) ? C8890b.C8891a.f28922a : this.f33643b;
    }

    /* renamed from: c */
    public void m38449c() {
        if (TextUtils.isEmpty(this.f33643b)) {
            C8940b.m41306a(C8915i.f29308dR, JcAppFlagBean.class).m41253a(new RequestCallback<JcAppFlagBean>() { // from class: com.one.cucumber.ui.pay.core.a.1
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<JcAppFlagBean> baseModel2, boolean z) {
                    if (baseModel2.dataList != null && !baseModel2.dataList.isEmpty()) {
                        C10001a.this.m38455a(baseModel2.dataList.get(0).getAppFlag());
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m38464a(@AbstractC10015d int i, final AbstractC10013b bVar) {
        C8940b.m41306a(C8915i.f29302dL, AgentOrderFlagBean.class).m41250a("packageType", Integer.valueOf(i)).m41253a(new RequestCallback<AgentOrderFlagBean>() { // from class: com.one.cucumber.ui.pay.core.a.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AgentOrderFlagBean> baseModel2, boolean z) {
                if (bVar != null) {
                    boolean z2 = false;
                    if (baseModel2.dataList == null || baseModel2.dataList.isEmpty()) {
                        bVar.onResult(false);
                        return;
                    }
                    AbstractC10013b bVar2 = bVar;
                    if (baseModel2.dataList.get(0).getOrderFlag() == 1) {
                        z2 = true;
                    }
                    bVar2.onResult(z2);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AgentOrderFlagBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                AbstractC10013b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.onResult(false);
                }
            }
        });
    }

    /* renamed from: a */
    public void m38461a(@AbstractC0208af final Activity activity, @AbstractC0208af final AbstractC10012a aVar) {
        if (Build.VERSION.SDK_INT > 19) {
            m38458a(new AbstractC10012a() { // from class: com.one.cucumber.ui.pay.core.a.3
                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
                /* renamed from: a */
                public void mo38223a() {
                    JCCustomerInterface.getInstance().setCustomerModule(JCCustomerInterface.CustomerModule.CUSTOMERSERVICE).open(activity, new JCCustomerInterface.OpenInterface() { // from class: com.one.cucumber.ui.pay.core.a.3.1
                        @Override // com.toad.jccustomer.JCCustomerInterface.OpenInterface
                        public void openSuccess() {
                            aVar.mo38223a();
                        }

                        @Override // com.toad.jccustomer.JCCustomerInterface.OpenInterface
                        public void openError(String str) {
                            aVar.mo38222a(str);
                        }
                    });
                }

                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
                /* renamed from: a */
                public void mo38222a(String str) {
                    C10650ay.m36464b(str, 1);
                }
            });
        } else {
            m38451b(activity, new AbstractC10012a() { // from class: com.one.cucumber.ui.pay.core.a.4
                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
                /* renamed from: a */
                public void mo38223a() {
                    aVar.mo38223a();
                }

                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
                /* renamed from: a */
                public void mo38222a(String str) {
                    aVar.mo38222a(str);
                }
            });
        }
    }

    /* renamed from: a */
    public void m38463a(@AbstractC0208af final Activity activity, @AbstractC10015d final int i, @AbstractC0208af final AbstractC10012a aVar) {
        if (Build.VERSION.SDK_INT > 19) {
            m38458a(new AbstractC10012a() { // from class: com.one.cucumber.ui.pay.core.a.5
                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
                /* renamed from: a */
                public void mo38223a() {
                    aVar.mo38223a();
                    JCUIInterface.getInstance().setOrderCode(String.valueOf(i)).startJCOderListActivity(activity);
                }

                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
                /* renamed from: a */
                public void mo38222a(String str) {
                    aVar.mo38222a(str);
                }
            });
        } else {
            m38453b(activity, i, aVar);
        }
    }

    /* renamed from: a */
    public void m38462a(@AbstractC0208af final Activity activity, @AbstractC10014c final int i, final String str, @AbstractC0208af final AbstractC10012a aVar) {
        if (TextUtils.isEmpty(str)) {
            aVar.mo38222a("订单创建失败：商品id为空");
        } else if (Build.VERSION.SDK_INT > 19) {
            m38458a(new AbstractC10012a() { // from class: com.one.cucumber.ui.pay.core.a.6
                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
                /* renamed from: a */
                public void mo38223a() {
                    C10001a.this.m38452b(activity, i, str, aVar);
                }

                @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
                /* renamed from: a */
                public void mo38222a(String str2) {
                    aVar.mo38222a(str2);
                }
            });
        } else {
            m38448c(activity, i, str, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38452b(@AbstractC0208af Activity activity, @AbstractC10014c int i, String str, final AbstractC10012a aVar) {
        JCUIInterface.getInstance().setOrderCode(String.valueOf(i)).jcOrderAddSimple(activity, str, 0L, new JCUIInterface.JCOrderAddSimpleCallBack() { // from class: com.one.cucumber.ui.pay.core.a.7
            @Override // co.tinode.tindroid.JCUIInterface.JCOrderAddSimpleCallBack
            public void success(HashMap<String, Object> hashMap) {
                aVar.mo38223a();
            }

            @Override // co.tinode.tindroid.JCUIInterface.JCOrderAddSimpleCallBack
            public void error(int i2, String str2) {
                aVar.mo38222a("订单创建失败");
            }
        });
    }

    /* renamed from: a */
    private void m38458a(@AbstractC0208af AbstractC10012a aVar) {
        if (TextUtils.isEmpty(JCCoreInterface.getInstance().getJcConfigData().getJcInitData().getAppKey())) {
            m38450b(aVar);
            return;
        }
        if (!(JCCoreInterface.getInstance().getJcLoginStatus() == JCCoreInterface.LoginStatus.STATUS_LOGINED.ordinal())) {
            m38447c(aVar);
        } else if (!TextUtils.equals(JCCoreInterface.getInstance().getJcCoreUserData().getAppUserId(), String.valueOf(C10633an.m36595a().m36558l().getUserId()))) {
            m38446d(aVar);
        } else {
            aVar.mo38223a();
        }
    }

    /* renamed from: b */
    private void m38450b(@AbstractC0208af final AbstractC10012a aVar) {
        ParamBean q = C10633an.m36595a().m36553q();
        if (q == null) {
            aVar.mo38222a("客服系统初始化失败：无配置信息");
        } else if (TextUtils.isEmpty(q.getToad_application_url())) {
            aVar.mo38222a("客服系统初始化失败：主服务器地址为空");
        } else if (TextUtils.isEmpty(q.getToad_tinode_url())) {
            aVar.mo38222a("客服系统初始化失败：聊天服务器地址为空");
        } else {
            JCCoreInterface.getInstance().jcAppConfig(q.getToad_application_url(), q.getToad_tinode_url());
            JCCoreInterface.getInstance().jcAppConfig(m38454b(), C8890b.C8891a.f28923b, C8890b.C8891a.f28924c, new JCCoreInterface.JCAppConfigCallback() { // from class: com.one.cucumber.ui.pay.core.a.8
                @Override // co.tinode.tinodesdk.JCCoreInterface.JCAppConfigCallback
                public void success(HashMap<String, Object> hashMap) {
                    C10001a.this.m38447c(aVar);
                }

                @Override // co.tinode.tinodesdk.JCCoreInterface.JCAppConfigCallback
                public void error(int i, String str) {
                    AbstractC10012a aVar2 = aVar;
                    if (TextUtils.isEmpty(str)) {
                        str = "客服系统初始化失败";
                    }
                    aVar2.mo38222a(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m38447c(final AbstractC10012a aVar) {
        String str;
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null) {
            aVar.mo38222a("客服系统登陆失败：用户信息为空");
            return;
        }
        if (TextUtils.isEmpty(l.getIcon())) {
            str = "";
        } else {
            str = C8915i.m41417a(1002) + l.getIcon();
        }
        String b = C10633an.m36595a().m36578b(l);
        JCCoreInterface.getInstance().jcAppLogin(String.valueOf(l.getUserId()), b, 1, b, str, 1, new JCCoreInterface.JCAppLoginCallback() { // from class: com.one.cucumber.ui.pay.core.a.9
            @Override // co.tinode.tinodesdk.JCCoreInterface.JCAppLoginCallback
            public void success(HashMap<String, Object> hashMap) {
                aVar.mo38223a();
            }

            @Override // co.tinode.tinodesdk.JCCoreInterface.JCAppLoginCallback
            public void error(int i, String str2) {
                AbstractC10012a aVar2 = aVar;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "客服系统登陆失败";
                }
                aVar2.mo38222a(str2);
            }
        });
    }

    /* renamed from: d */
    private void m38446d(AbstractC10012a aVar) {
        JCCoreInterface.getInstance().jcLogout(null);
        m38447c(aVar);
    }

    /* renamed from: a */
    private C12144b m38460a(@AbstractC0208af Activity activity, String str) {
        return C12143a.m31176a(activity, AbstractC8888a.f28882l, "WemGybOpKK9KIiwV", str, "app.pay");
    }

    /* renamed from: a */
    private String m38459a(@AbstractC0209ag UserInfoBean userInfoBean, @AbstractC0209ag ParamBean paramBean) {
        if (userInfoBean == null) {
            return "小程序初始化失败：无用户信息";
        }
        if (paramBean == null) {
            return "小程序初始化失败：无配置信息";
        }
        if (TextUtils.isEmpty(paramBean.getToad_applets_domain())) {
            return "小程序初始化失败：小程序域名错误";
        }
        if (TextUtils.isEmpty(paramBean.getToad_tinode_url())) {
            return "小程序初始化失败：聊天服务器地址错误";
        }
        return null;
    }

    /* renamed from: b */
    private void m38453b(@AbstractC0208af Activity activity, @AbstractC10015d int i, @AbstractC0208af AbstractC10012a aVar) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        ParamBean q = C10633an.m36595a().m36553q();
        String a = m38459a(l, q);
        if (a != null) {
            aVar.mo38222a(a);
            return;
        }
        try {
            C12143a.m31174a(m38460a(activity, q.getToad_applets_domain()), C12143a.m31169a(q.getToad_application_url(), q.getToad_tinode_url(), m38454b(), C8890b.C8891a.f28923b, C8890b.C8891a.f28924c), l.getUserId(), C10633an.m36595a().m36578b(l), i, activity.getString(C8607R.string.my_order));
            aVar.mo38223a();
        } catch (Exception e) {
            e.printStackTrace();
            aVar.mo38222a("小程序初始化失败");
        }
    }

    /* renamed from: b */
    private void m38451b(@AbstractC0208af Activity activity, @AbstractC0208af AbstractC10012a aVar) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        ParamBean q = C10633an.m36595a().m36553q();
        String a = m38459a(l, q);
        if (a != null) {
            aVar.mo38222a(a);
            return;
        }
        try {
            C12143a.m31175a(m38460a(activity, q.getToad_applets_domain()), C12143a.m31169a(q.getToad_application_url(), q.getToad_tinode_url(), C8890b.C8891a.f28922a, C8890b.C8891a.f28923b, C8890b.C8891a.f28924c), l.getUserId(), C10633an.m36595a().m36578b(l));
            aVar.mo38223a();
        } catch (Exception e) {
            e.printStackTrace();
            aVar.mo38222a("小程序初始化失败");
        }
    }

    /* renamed from: c */
    private void m38448c(@AbstractC0208af Activity activity, @AbstractC10014c int i, String str, @AbstractC0208af AbstractC10012a aVar) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        ParamBean q = C10633an.m36595a().m36553q();
        String a = m38459a(l, q);
        if (a != null) {
            aVar.mo38222a(a);
            return;
        }
        try {
            C12143a.m31173a(m38460a(activity, q.getToad_applets_domain()), C12143a.m31169a(q.getToad_application_url(), q.getToad_tinode_url(), this.f33643b, C8890b.C8891a.f28923b, C8890b.C8891a.f28924c), str, l.getUserId(), C10633an.m36595a().m36578b(l), i);
            aVar.mo38223a();
        } catch (Exception e) {
            e.printStackTrace();
            aVar.mo38222a("小程序初始化失败");
        }
    }
}
