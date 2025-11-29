package d.j.a;

import android.app.Activity;
import android.app.Application;
import android.util.Log;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alibaba.baichuan.android.trade.AlibcTrade;
import com.alibaba.baichuan.android.trade.AlibcTradeSDK;
import com.alibaba.baichuan.android.trade.callback.AlibcTradeCallback;
import com.alibaba.baichuan.android.trade.callback.AlibcTradeInitCallback;
import com.alibaba.baichuan.android.trade.model.AlibcShowParams;
import com.alibaba.baichuan.android.trade.model.OpenType;
import com.alibaba.baichuan.android.trade.page.AlibcDetailPage;
import com.alibaba.baichuan.trade.biz.applink.adapter.AlibcFailModeType;
import com.alibaba.baichuan.trade.biz.context.AlibcTradeResult;
import com.alibaba.baichuan.trade.biz.core.taoke.AlibcTaokeParams;
import com.alibaba.baichuan.trade.common.utils.AlibcLogger;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DAlibcTradeSDK.java */
/* loaded from: classes.dex */
public enum d {
    Ins;
    

    /* renamed from: h  reason: collision with root package name */
    private static final String f9560h = d.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private AlibcTaokeParams f9563b;

    /* renamed from: c  reason: collision with root package name */
    private AlibcShowParams f9564c;

    /* renamed from: d  reason: collision with root package name */
    private Map<String, String> f9565d;

    /* renamed from: a  reason: collision with root package name */
    private boolean f9562a = false;

    /* renamed from: e  reason: collision with root package name */
    private String f9566e = "";

    /* renamed from: f  reason: collision with root package name */
    private String f9567f = "";

    /* renamed from: g  reason: collision with root package name */
    private String f9568g = "";

    /* compiled from: DAlibcTradeSDK.java */
    /* loaded from: classes.dex */
    class a implements AlibcTradeInitCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.j.a.c f9569a;

        a(d.j.a.c cVar) {
            this.f9569a = cVar;
        }

        public void onFailure(int i2, String str) {
            d.this.f9562a = false;
            String str2 = d.f9560h;
            Log.d(str2, "初始化阿里百川失败,错误码=" + i2 + " / 错误消息=" + str);
            d.j.a.c cVar = this.f9569a;
            if (cVar != null) {
                cVar.onFailure(i2, str);
            }
        }

        public void onSuccess() {
            d.this.f9562a = true;
            Log.d(d.f9560h, "初始化阿里百川成功");
            com.alibaba.baichuan.android.trade.a.setSyncForTaoke(true);
            com.alibaba.baichuan.android.trade.a.setShouldUseAlipay(true);
            d.j.a.c cVar = this.f9569a;
            if (cVar != null) {
                cVar.onSuccess();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DAlibcTradeSDK.java */
    /* loaded from: classes.dex */
    public class b implements AlibcTradeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.j.a.b f9571a;

        b(d.j.a.b bVar) {
            this.f9571a = bVar;
        }

        public void onFailure(int i2, String str) {
            String str2 = d.f9560h;
            AlibcLogger.e(str2, "code=" + i2 + ", msg=" + str);
            d.j.a.b bVar = this.f9571a;
            if (bVar != null) {
                bVar.onFailure(i2, str);
            }
        }

        public void onTradeSuccess(AlibcTradeResult alibcTradeResult) {
            AlibcLogger.i(d.f9560h, "open detail page success");
            d.j.a.b bVar = this.f9571a;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DAlibcTradeSDK.java */
    /* loaded from: classes.dex */
    public class c implements AlibcTradeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.j.a.b f9573a;

        c(d.j.a.b bVar) {
            this.f9573a = bVar;
        }

        public void onFailure(int i2, String str) {
            String str2 = d.f9560h;
            AlibcLogger.e(str2, "code=" + i2 + ", msg=" + str);
            d.j.a.b bVar = this.f9573a;
            if (bVar != null) {
                bVar.onFailure(i2, str);
            }
        }

        public void onTradeSuccess(AlibcTradeResult alibcTradeResult) {
            AlibcLogger.i(d.f9560h, "request success");
            d.j.a.b bVar = this.f9573a;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    d() {
    }

    private AlibcTaokeParams c() {
        if (this.f9563b == null) {
            this.f9563b = new AlibcTaokeParams("", "", "");
            this.f9563b.setPid(this.f9566e);
            this.f9563b.setAdzoneid(this.f9567f);
            this.f9563b.extraParams = new HashMap();
            this.f9563b.extraParams.put("taokeAppkey", this.f9568g);
        }
        return this.f9563b;
    }

    private Map<String, String> d() {
        if (this.f9565d == null) {
            this.f9565d = new HashMap();
            this.f9565d.put("isv_code", "1.0.0");
        }
        return this.f9565d;
    }

    public void b(Activity activity, String str, d.j.a.b bVar) {
        b(activity, str, null, bVar);
    }

    public void b(Activity activity, String str, WebView webView, d.j.a.b bVar) {
        if (this.f9562a) {
            AlibcTrade.openByUrl(activity, "", str, webView, new WebViewClient(), new WebChromeClient(), b(), c(), d(), new c(bVar));
        }
    }

    public void a(Application application, String str, String str2, String str3, d.j.a.c cVar) {
        if (!this.f9562a) {
            this.f9566e = str;
            this.f9567f = str2;
            this.f9568g = str3;
            AlibcTradeSDK.asyncInit(application, new a(cVar));
        }
    }

    private AlibcShowParams b() {
        if (this.f9564c == null) {
            this.f9564c = new AlibcShowParams();
            this.f9564c.setOpenType(OpenType.Native);
            this.f9564c.setClientType("taobao");
            this.f9564c.setBackUrl("alisdk://");
            this.f9564c.setNativeOpenFailedMode(AlibcFailModeType.AlibcNativeFailModeJumpH5);
        }
        return this.f9564c;
    }

    public void a(Activity activity, String str, d.j.a.b bVar) {
        a(activity, str, null, bVar);
    }

    public void a(Activity activity, String str, WebView webView, d.j.a.b bVar) {
        if (this.f9562a) {
            AlibcTrade.openByBizCode(activity, new AlibcDetailPage(str), webView, new WebViewClient(), new WebChromeClient(), "detail", b(), c(), d(), new b(bVar));
        }
    }
}
