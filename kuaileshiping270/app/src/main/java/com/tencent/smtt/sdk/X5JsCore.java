package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Looper;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsVirtualMachine;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public class X5JsCore {

    /* renamed from: a */
    public static EnumC2588a f1623a;

    /* renamed from: b */
    public static EnumC2588a f1624b;

    /* renamed from: c */
    public static EnumC2588a f1625c;

    /* renamed from: d */
    public final Context f1626d;

    /* renamed from: e */
    public Object f1627e;

    /* renamed from: f */
    public WebView f1628f;

    /* renamed from: com.tencent.smtt.sdk.X5JsCore$a */
    /* loaded from: classes4.dex */
    public enum EnumC2588a {
        UNINITIALIZED,
        UNAVAILABLE,
        AVAILABLE
    }

    static {
        EnumC2588a aVar = EnumC2588a.UNINITIALIZED;
        f1623a = aVar;
        f1624b = aVar;
        f1625c = aVar;
    }

    @Deprecated
    public X5JsCore(Context context) {
        Object a;
        this.f1627e = null;
        this.f1628f = null;
        this.f1626d = context;
        if (!canUseX5JsCore(context) || (a = m723a("createX5JavaBridge", new Class[]{Context.class}, context)) == null) {
            WebView webView = new WebView(context);
            this.f1628f = webView;
            webView.getSettings().setJavaScriptEnabled(true);
            return;
        }
        this.f1627e = a;
    }

    /* renamed from: a */
    public static IX5JsVirtualMachine m724a(Context context, Looper looper) {
        Object a;
        if (!canUseX5JsCore(context) || (a = m723a("createX5JsVirtualMachine", new Class[]{Context.class, Looper.class}, context, looper)) == null) {
            return null;
        }
        return (IX5JsVirtualMachine) a;
    }

    /* renamed from: a */
    public static Object m725a() {
        return m723a("currentContextData", new Class[0], new Object[0]);
    }

    /* renamed from: a */
    public static Object m723a(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            C2661x a = C2661x.m354a();
            if (a != null && a.m351b()) {
                return a.m349c().m331b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", str, clsArr, objArr);
            }
            String str2 = "X5Jscore#" + str + " - x5CoreEngine is null or is not x5core.";
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean canUseX5JsCore(Context context) {
        if (f1623a != EnumC2588a.UNINITIALIZED) {
            return f1623a == EnumC2588a.AVAILABLE;
        }
        f1623a = EnumC2588a.UNAVAILABLE;
        Object a = m723a("canUseX5JsCore", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        m723a("setJsValueFactory", new Class[]{Object.class}, JsValue.m906a());
        f1623a = EnumC2588a.AVAILABLE;
        return true;
    }

    public static boolean canUseX5JsCoreNewAPI(Context context) {
        if (f1625c != EnumC2588a.UNINITIALIZED) {
            return f1625c == EnumC2588a.AVAILABLE;
        }
        f1625c = EnumC2588a.UNAVAILABLE;
        Object a = m723a("canUseX5JsCoreNewAPI", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f1625c = EnumC2588a.AVAILABLE;
        return true;
    }

    public static boolean canX5JsCoreUseNativeBuffer(Context context) {
        Object a;
        if (f1624b != EnumC2588a.UNINITIALIZED) {
            return f1624b == EnumC2588a.AVAILABLE;
        }
        f1624b = EnumC2588a.UNAVAILABLE;
        if (!canUseX5JsCore(context) || (a = m723a("canX5JsCoreUseBuffer", new Class[]{Context.class}, context)) == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f1624b = EnumC2588a.AVAILABLE;
        return true;
    }

    @Deprecated
    public void addJavascriptInterface(Object obj, String str) {
        Object obj2 = this.f1627e;
        if (obj2 != null) {
            m723a("addJavascriptInterface", new Class[]{Object.class, String.class, Object.class}, obj, str, obj2);
            return;
        }
        WebView webView = this.f1628f;
        if (webView != null) {
            webView.addJavascriptInterface(obj, str);
            this.f1628f.loadUrl("about:blank");
        }
    }

    @Deprecated
    public void destroy() {
        Object obj = this.f1627e;
        if (obj != null) {
            m723a("destroyX5JsCore", new Class[]{Object.class}, obj);
            this.f1627e = null;
            return;
        }
        WebView webView = this.f1628f;
        if (webView != null) {
            webView.clearHistory();
            this.f1628f.clearCache(true);
            this.f1628f.loadUrl("about:blank");
            this.f1628f.freeMemory();
            this.f1628f.pauseTimers();
            this.f1628f.destroy();
            this.f1628f = null;
        }
    }

    @Deprecated
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        Object obj = this.f1627e;
        if (obj != null) {
            m723a("evaluateJavascript", new Class[]{String.class, ValueCallback.class, Object.class}, str, valueCallback, obj);
            return;
        }
        WebView webView = this.f1628f;
        if (webView != null) {
            webView.evaluateJavascript(str, valueCallback);
        }
    }

    @Deprecated
    public ByteBuffer getNativeBuffer(int i) {
        Object a;
        if (this.f1627e == null || !canX5JsCoreUseNativeBuffer(this.f1626d) || (a = m723a("getNativeBuffer", new Class[]{Object.class, Integer.TYPE}, this.f1627e, Integer.valueOf(i))) == null || !(a instanceof ByteBuffer)) {
            return null;
        }
        return (ByteBuffer) a;
    }

    @Deprecated
    public int getNativeBufferId() {
        Object a;
        if (this.f1627e == null || !canX5JsCoreUseNativeBuffer(this.f1626d) || (a = m723a("getNativeBufferId", new Class[]{Object.class}, this.f1627e)) == null || !(a instanceof Integer)) {
            return -1;
        }
        return ((Integer) a).intValue();
    }

    @Deprecated
    public void pause() {
        Object obj = this.f1627e;
        if (obj != null) {
            m723a("pause", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void pauseTimers() {
        Object obj = this.f1627e;
        if (obj != null) {
            m723a("pauseTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void removeJavascriptInterface(String str) {
        Object obj = this.f1627e;
        if (obj != null) {
            m723a("removeJavascriptInterface", new Class[]{String.class, Object.class}, str, obj);
            return;
        }
        WebView webView = this.f1628f;
        if (webView != null) {
            webView.removeJavascriptInterface(str);
        }
    }

    @Deprecated
    public void resume() {
        Object obj = this.f1627e;
        if (obj != null) {
            m723a("resume", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void resumeTimers() {
        Object obj = this.f1627e;
        if (obj != null) {
            m723a("resumeTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void setNativeBuffer(int i, ByteBuffer byteBuffer) {
        if (this.f1627e != null && canX5JsCoreUseNativeBuffer(this.f1626d)) {
            m723a("setNativeBuffer", new Class[]{Object.class, Integer.TYPE, ByteBuffer.class}, this.f1627e, Integer.valueOf(i), byteBuffer);
        }
    }
}
