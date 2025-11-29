package d.e.d.a1;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ali.auth.third.core.model.Constants;
import com.duoduo.data.model.r;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.b0;
import com.duoduo.util.f;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.jg.bh.BH;
import com.stub.StubApp;
import d.e.a.a.c;
import d.e.b.g.q;
import d.e.d.a1.g;
import d.e.d.o;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CmccWebUtils.java */
/* loaded from: classes.dex */
public class d implements d.e.d.a1.e {
    private static final String TAG = "CmccWebUtils";
    private final String TYPE_INIT_WEB_SDK;
    private final String TYPE_QUERY_DEFAULT_RING;
    private final g.a errorResult;
    private boolean isInited;
    private Context mContext;
    private r mDefaultRing;
    private WeakReference<Context> mDialogWindow;
    private HashMap<String, f> mHandlers;
    private String mListId;
    private r mOrderRing;
    private String mPhoneNum;
    private WeakReference<d.e.d.a1.b> mSetActivity;
    private WebView mWebView;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CmccWebUtils.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.doInitWebView();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CmccWebUtils.java */
    /* loaded from: classes.dex */
    public class b extends f {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f8236f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ r f8237g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ v f8238h;

        b(String str, r rVar, v vVar) {
            this.f8236f = str;
            this.f8237g = rVar;
            this.f8238h = vVar;
        }

        @Override // d.e.d.a1.f
        public void c(g.a aVar) {
            n0.a("检查用户信息失败");
            com.duoduo.util.v0.a.b(d.TAG, "检查用户信息失败");
            this.f8238h.H = -1;
        }

        @Override // d.e.d.a1.f
        public void d(g.a aVar) {
            d.e.d.u0.c.a(this.f8236f);
            d.this.loadOrderRingView(this.f8237g);
            com.duoduo.util.v0.a.b(d.TAG, "初始化成功");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CmccWebUtils.java */
    /* loaded from: classes.dex */
    public class c {
        public static final String RES_DEFAULTRING = "defaultRing";
        public static final String RES_INITANDCHECKSTATE = "initAndCheckState";
        public static final String RES_INITSUCCESS = "initSuccess";
        public static final String RES_ORDERVIPSUCCESS = "orderVipSuccess";
        public static final String RES_UPDATEUSERSTATE = "updateUserState";
        private String action;
        private a data;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: CmccWebUtils.java */
        /* loaded from: classes.dex */
        public class a {
            private boolean actionResult;
            private boolean cailingState;
            private boolean closeWindow;
            private String message;
            private r ringInfo;
            private boolean vipState;

            /* synthetic */ a(c cVar, a aVar) {
                this();
            }

            private a() {
            }
        }

        /* synthetic */ c(d dVar, String str, a aVar) {
            this(str);
        }

        private void parseResult(String str) {
            JSONObject optJSONObject;
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.action = jSONObject.optString(Constants.WEB_ACTION);
                if (!k0.e(this.action) && (optJSONObject = jSONObject.optJSONObject("data")) != null) {
                    this.data = new a(this, null);
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("ringInfo");
                    boolean z = false;
                    if (optJSONObject2 != null) {
                        r rVar = new r();
                        rVar.f3688b = optJSONObject2.optString("name", "");
                        rVar.f3689c = optJSONObject2.optString("singer", "");
                        rVar.G = optJSONObject2.optString("id", "");
                        rVar.f3687a = rVar.G.hashCode();
                        rVar.I = 0;
                        rVar.f3695i = 48;
                        this.data.ringInfo = rVar;
                    }
                    this.data.cailingState = optJSONObject.optInt("cailingState") == 1;
                    a aVar = this.data;
                    if (optJSONObject.optInt("vipState") == 1) {
                        z = true;
                    }
                    aVar.vipState = z;
                    this.data.closeWindow = optJSONObject.optBoolean("closeWindow");
                    this.data.actionResult = optJSONObject.optBoolean("actionResult");
                    this.data.message = optJSONObject.optString("message");
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }

        private c(String str) {
            parseResult(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CmccWebUtils.java */
    /* renamed from: d.e.d.a1.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0210d {

        /* renamed from: a  reason: collision with root package name */
        private static final d f8240a = new d(null);

        private C0210d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CmccWebUtils.java */
    /* loaded from: classes.dex */
    public class e {

        /* compiled from: CmccWebUtils.java */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f8242e;

            a(String str) {
                this.f8242e = str;
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                e.this.a(this.f8242e);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CmccWebUtils.java */
        /* loaded from: classes.dex */
        public class b implements d.e {
            b() {
            }

            @Override // com.duoduo.ui.widgets.d.e
            public void a() {
                d.this.mDialogWindow = null;
            }

            @Override // com.duoduo.ui.widgets.d.e
            public void onCancel() {
                d.this.mDialogWindow = null;
            }
        }

        private e() {
        }

        private void b() {
        }

        private void b(c.a aVar) {
            if (aVar != null) {
                v vVar = q.k().f8059c;
                if (aVar.vipState != vVar.e() || aVar.cailingState != vVar.c()) {
                    if (aVar.vipState) {
                        vVar.H = 1;
                    } else {
                        vVar.H = 0;
                    }
                    if (aVar.cailingState) {
                        vVar.G = 1;
                    } else {
                        vVar.G = 0;
                    }
                }
            }
        }

        @JavascriptInterface
        public void callNativeMethod(String str) {
            if (!k0.e(str)) {
                d.e.a.a.c.b().a(new a(str));
            }
        }

        /* synthetic */ e(d dVar, a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(@g0 String str) {
            com.duoduo.util.v0.a.b(d.TAG, str);
            c cVar = new c(d.this, str, null);
            if (!k0.e(cVar.action)) {
                if (cVar.action.equals(c.RES_ORDERVIPSUCCESS)) {
                    n0.a("开通多多VIP成功");
                    o0.d("Cailing", "OrderSuccess");
                } else if (cVar.action.equals(c.RES_INITSUCCESS)) {
                    a(cVar.data, false);
                } else if (cVar.action.equals(c.RES_INITANDCHECKSTATE)) {
                    a(cVar.data, true);
                } else if (cVar.action.equals(c.RES_DEFAULTRING)) {
                    a(cVar.data);
                } else if (cVar.action.equals(c.RES_UPDATEUSERSTATE)) {
                    if (cVar.data == null || !cVar.data.actionResult) {
                        d.this.mDialogWindow = null;
                        if (cVar.data != null) {
                            n0.a(cVar.data.message);
                        } else {
                            n0.a("彩铃设置失败");
                        }
                        o0.d("Cailing", "SetFail");
                    } else if (b0.a("RES_UPDATEUSERSTATE", 500L).booleanValue()) {
                        a();
                        o0.d("Cailing", "SetSuccess");
                    }
                    b(cVar.data);
                }
                if (!cVar.action.equals(c.RES_INITSUCCESS) && cVar.data != null && cVar.data.closeWindow && d.this.mSetActivity != null && d.this.mSetActivity.get() != null && ((d.e.d.a1.b) d.this.mSetActivity.get()).Y()) {
                    o.b(((d.e.d.a1.b) d.this.mSetActivity.get()).b());
                    com.duoduo.util.v0.a.b(d.TAG, "goBack");
                }
            }
        }

        private void a() {
            if (!(d.this.mDialogWindow == null || d.this.mOrderRing == null)) {
                FragmentActivity fragmentActivity = (Context) d.this.mDialogWindow.get();
                if (fragmentActivity instanceof FragmentActivity) {
                    com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
                    dVar.G0();
                    dVar.f("提示");
                    dVar.d("您已成功将" + d.this.mOrderRing.f3688b + "设置为彩铃");
                    dVar.a(new b());
                    dVar.a(fragmentActivity.getSupportFragmentManager(), "successDialog");
                }
            }
            n0.a("彩铃设置成功");
        }

        private void a(c.a aVar, boolean z) {
            String str;
            f requestHandler = d.this.getRequestHandler("init_web_sdk");
            if (aVar != null && aVar.actionResult) {
                if (requestHandler != null) {
                    String str2 = BH.BH_TAG;
                    if (z) {
                        str = aVar.cailingState ? "0" : str2;
                        if (aVar.vipState) {
                            str2 = "0";
                        }
                        if (aVar.vipState) {
                            q.k().f8059c.H = 1;
                        }
                        if (aVar.cailingState) {
                            q.k().f8059c.G = 1;
                        }
                    } else {
                        str = q.k().f8059c.c() ? "0" : str2;
                        if (q.k().f8059c.j()) {
                            str2 = "0";
                        }
                    }
                    g.b bVar = new g.b();
                    bVar.a("0");
                    bVar.b("caling: " + str + "\nvip: " + str2 + "\n默认彩铃：\ncid：" + d.this.mDefaultRing.G + "\nname：" + d.this.mDefaultRing.f3688b + "\nsinger：" + d.this.mDefaultRing.f3689c);
                    bVar.f8255d = new g.a(str2, "查询vip状态成功");
                    bVar.f8254c = new g.a(str, "查询彩铃状态成功");
                    requestHandler.d(bVar);
                }
                d.this.isInited = true;
                d.this.removeRequestHandler("init_web_sdk");
            } else if (requestHandler != null) {
                requestHandler.c(d.this.errorResult);
            }
        }

        private void a(c.a aVar) {
            f fVar = (f) d.this.mHandlers.get("query_default_ring");
            if (aVar == null || !aVar.actionResult || aVar.ringInfo == null) {
                if (fVar != null) {
                    fVar.c(d.this.errorResult);
                }
                d.this.removeRequestHandler("query_default_ring");
                return;
            }
            d.this.mDefaultRing = aVar.ringInfo;
            if (fVar != null) {
                g.c cVar = new g.c();
                cVar.f8256c = d.this.mDefaultRing;
                cVar.f8252a = "0";
                cVar.f8253b = "获取默认彩铃成功";
                fVar.d(cVar);
                d.this.removeRequestHandler("query_default_ring");
            }
        }
    }

    /* synthetic */ d(a aVar) {
        this();
    }

    private void callWebMethod(String str) {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.loadUrl("javascript:callWebMethod('" + str + "')");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    public void doInitWebView() {
        this.mWebView = new WebView(this.mContext);
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setDatabasePath(StubApp.getOrigApplicationContext(this.mContext.getApplicationContext()).getDir("database", 0).getPath());
        settings.setGeolocationEnabled(true);
        settings.setAllowContentAccess(true);
        settings.setBlockNetworkLoads(false);
        settings.setBlockNetworkImage(false);
        settings.setSavePassword(false);
        settings.setAllowFileAccess(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setCacheMode(2);
        settings.setDomStorageEnabled(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        settings.setDefaultTextEncodingName("UTF-8");
        this.mWebView.removeJavascriptInterface("accessibility");
        this.mWebView.removeJavascriptInterface("accessibilityTraversal");
        this.mWebView.addJavascriptInterface(new e(this, null), "app");
        this.mWebView.setWebViewClient(new WebViewClient());
        this.mWebView.setWebChromeClient(new WebChromeClient());
        this.mWebView.setBackgroundColor(0);
    }

    private String getBaseUrlParams(v vVar, String str, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phone", str);
            if (z && vVar != null) {
                jSONObject.put("vipState", vVar.e() ? 1 : 0);
                jSONObject.put("cailingState", getCailingState(vVar));
            }
            jSONObject.put("from", "DJDuoduo_ar");
            jSONObject.put("version", com.shoujiduoduo.dj.a.VERSION_NAME);
            return jSONObject.toString();
        } catch (JSONException e2) {
            e2.printStackTrace();
            StringBuilder sb = new StringBuilder();
            if (!z || vVar == null) {
                sb.append("{\"+phone\":\"");
                sb.append(str);
                sb.append("\"");
            } else {
                int cailingState = getCailingState(vVar);
                sb.append("{\"phone\":\"");
                sb.append(str);
                sb.append("\",\"vipState\":");
                sb.append(vVar.e() ? 1 : 0);
                sb.append(",\"cailingState\":");
                sb.append(cailingState);
            }
            sb.append(",\"from\":");
            sb.append("\"DJDuoduo_ar\"");
            sb.append(",\"version\":");
            sb.append("\"4.0.6\"");
            sb.append("}");
            return sb.toString();
        }
    }

    private int getCailingState(@g0 v vVar) {
        if (vVar.c()) {
            return 1;
        }
        return vVar.G == -1 ? -1 : 0;
    }

    private String getCommonExtParams() {
        v vVar = q.k().f8059c;
        boolean e2 = vVar.e();
        boolean c2 = vVar.c();
        return "&vipstate=" + (e2 ? 1 : 0) + "&crbt=" + (c2 ? 1 : 0) + "&pn=" + vVar.F;
    }

    public static d getInstance() {
        return C0210d.f8240a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f getRequestHandler(String str) {
        HashMap<String, f> hashMap = this.mHandlers;
        if (hashMap != null) {
            return hashMap.get(str);
        }
        return null;
    }

    private String getRingManagerUrl() {
        return "https://vip.shoujiduoduo.com/cailing/vip/new201803/ringmgr.php?ddsrc=ring_ar&sp=cm" + getCommonExtParams();
    }

    private void initWebView() {
        Handler handler = new Handler(Looper.getMainLooper());
        if (handler.getLooper().getThread().getId() == Thread.currentThread().getId()) {
            doInitWebView();
        } else {
            handler.post(new a());
        }
    }

    private void loadInitAndOrderRingView(String str, @g0 r rVar) {
        v vVar = q.k().f8059c;
        vVar.F = str;
        initWebSDK(new b(str, rVar, vVar), str, false);
    }

    private void loadOpenVipView() {
        String a2 = d.e.d.a1.c.a("orderCailingAndVip", null);
        if (a2 != null) {
            callWebMethod(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadOrderRingView(@g0 r rVar) {
        String a2 = d.e.d.a1.c.a("orderRing", rVar);
        if (a2 != null) {
            callWebMethod(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRequestHandler(String str) {
        HashMap<String, f> hashMap = this.mHandlers;
        if (hashMap != null) {
            hashMap.remove(str);
        }
    }

    private void setCallbackHandler(String str, f fVar) {
        HashMap<String, f> hashMap = this.mHandlers;
        if (hashMap != null && fVar != null) {
            hashMap.put(str, fVar);
        }
    }

    private void setVipState(boolean z) {
    }

    private void toCailingSetActivity(FragmentActivity fragmentActivity) {
        o.g(fragmentActivity);
    }

    @Override // d.e.d.a1.e
    public void destroy() {
        ViewParent parent;
        WebView webView = this.mWebView;
        if (webView != null && (parent = webView.getParent()) != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.removeView(this.mWebView);
            Context context = viewGroup.getContext();
            if (context != null && (context instanceof Activity)) {
                ((Activity) context).finish();
            }
        }
    }

    @Override // d.e.d.a1.e
    public r getDefaultRing() {
        return this.mDefaultRing;
    }

    @Override // d.e.d.a1.e
    public WebView getWebView(Fragment fragment) {
        if (!(fragment instanceof d.e.d.a1.b)) {
            return null;
        }
        this.mSetActivity = new WeakReference<>((d.e.d.a1.b) fragment);
        return this.mWebView;
    }

    @Override // d.e.d.a1.e
    public void initWebSDK(f fVar, String str, boolean z) {
        v vVar = q.k().f8059c;
        String str2 = (str != null || vVar == null) ? str : vVar.F;
        f.b c2 = f.c(str);
        if (k0.e(str) || c2 == f.b.cm) {
            setCallbackHandler("init_web_sdk", fVar);
            this.mPhoneNum = str2;
            this.isInited = false;
            this.mWebView.loadUrl("https://vip.shoujiduoduo.com/cailing/vip/smartvip/vip.html?data=" + getBaseUrlParams(vVar, str2, z));
        } else if (fVar != null) {
            fVar.c(this.errorResult);
        }
    }

    @Override // d.e.d.a1.e
    public boolean isInited() {
        return this.isInited;
    }

    @Override // d.e.d.a1.e
    public void queryDefaultRingByApp(f fVar) {
        if (this.isInited) {
            String a2 = d.e.d.a1.c.a("queryDefaultRing", null);
            if (!k0.e(a2)) {
                setCallbackHandler("query_default_ring", fVar);
                callWebMethod(a2);
            }
        } else if (fVar != null) {
            fVar.c(this.errorResult);
        }
    }

    @Override // d.e.d.a1.e
    public void reset() {
        ViewParent parent;
        WebView webView = this.mWebView;
        if (!(webView == null || (parent = webView.getParent()) == null)) {
            ((ViewGroup) parent).removeView(this.mWebView);
        }
        WeakReference<d.e.d.a1.b> weakReference = this.mSetActivity;
        if (weakReference != null) {
            weakReference.clear();
            this.mSetActivity = null;
        }
    }

    @Override // d.e.d.a1.e
    public void toInitAndOrderRingView(FragmentActivity fragmentActivity, String str, @g0 r rVar) {
        this.mOrderRing = rVar;
        if (this.mDialogWindow != null) {
            this.mDialogWindow = null;
        }
        this.mDialogWindow = new WeakReference<>(fragmentActivity);
        loadInitAndOrderRingView(str, rVar);
        toCailingSetActivity(fragmentActivity);
    }

    @Override // d.e.d.a1.e
    public void toOpenVipView(FragmentActivity fragmentActivity) {
        loadOpenVipView();
        toCailingSetActivity(fragmentActivity);
    }

    @Override // d.e.d.a1.e
    public void toOrderRingView(@g0 FragmentActivity fragmentActivity, @g0 r rVar) {
        if (fragmentActivity.isFinishing()) {
            return;
        }
        if (!this.isInited) {
            n0.a("彩铃设置失败，请稍后再试");
            return;
        }
        this.mOrderRing = rVar;
        if (this.mDialogWindow != null) {
            this.mDialogWindow = null;
        }
        this.mDialogWindow = new WeakReference<>(fragmentActivity);
        loadOrderRingView(rVar);
        toCailingSetActivity(fragmentActivity);
    }

    @Override // d.e.d.a1.e
    public void toRingManagerView() {
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.duoduo.dj.App] */
    private d() {
        this.TYPE_INIT_WEB_SDK = "init_web_sdk";
        this.TYPE_QUERY_DEFAULT_RING = "query_default_ring";
        this.mListId = "";
        this.errorResult = new g.a("-1", "对不起，中国移动的彩铃服务正在进行系统维护，请谅解");
        this.isInited = false;
        this.mContext = App.d();
        this.mDefaultRing = new r();
        this.mHandlers = new HashMap<>();
        initWebView();
    }
}
