package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsVirtualMachine;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class X5JsCore {

    /* renamed from: a */
    public static EnumC3705a f11058a;

    /* renamed from: b */
    public static EnumC3705a f11059b;

    /* renamed from: c */
    public static EnumC3705a f11060c;

    /* renamed from: d */
    public final Context f11061d;

    /* renamed from: e */
    public Object f11062e;

    /* renamed from: f */
    public WebView f11063f;

    /* renamed from: com.tencent.smtt.sdk.X5JsCore$a */
    /* loaded from: classes2.dex */
    public enum EnumC3705a {
        UNINITIALIZED,
        UNAVAILABLE,
        AVAILABLE
    }

    static {
        EnumC3705a aVar = EnumC3705a.UNINITIALIZED;
        f11058a = aVar;
        f11059b = aVar;
        f11060c = aVar;
    }

    @Deprecated
    public X5JsCore(Context context) {
        Object a;
        this.f11062e = null;
        this.f11063f = null;
        this.f11061d = context;
        if (!canUseX5JsCore(context) || (a = m11824a("createX5JavaBridge", new Class[]{Context.class}, context)) == null) {
            Log.e("X5JsCore", "X5JsCore create X5JavaBridge failure, use fallback!");
            this.f11063f = new WebView(context);
            this.f11063f.getSettings().setJavaScriptEnabled(true);
            return;
        }
        this.f11062e = a;
    }

    /* renamed from: a */
    public static IX5JsVirtualMachine m11825a(Context context, Looper looper) {
        Object a;
        if (canUseX5JsCore(context) && (a = m11824a("createX5JsVirtualMachine", new Class[]{Context.class, Looper.class}, context, looper)) != null) {
            return (IX5JsVirtualMachine) a;
        }
        Log.e("X5JsCore", "X5JsCore#createVirtualMachine failure!");
        return null;
    }

    /* renamed from: a */
    public static Object m11826a() {
        return m11824a("currentContextData", new Class[0], new Object[0]);
    }

    /* renamed from: a */
    public static Object m11824a(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            C3777w a = C3777w.m11466a();
            if (a != null && a.m11463b()) {
                return a.m11461c().m11443b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", str, clsArr, objArr);
            }
            Log.e("X5JsCore", "X5Jscore#" + str + " - x5CoreEngine is null or is not x5core.");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean canUseX5JsCore(Context context) {
        if (f11058a != EnumC3705a.UNINITIALIZED) {
            return f11058a == EnumC3705a.AVAILABLE;
        }
        f11058a = EnumC3705a.UNAVAILABLE;
        Object a = m11824a("canUseX5JsCore", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        m11824a("setJsValueFactory", new Class[]{Object.class}, JsValue.m11992a());
        f11058a = EnumC3705a.AVAILABLE;
        return true;
    }

    public static boolean canUseX5JsCoreNewAPI(Context context) {
        if (f11060c != EnumC3705a.UNINITIALIZED) {
            return f11060c == EnumC3705a.AVAILABLE;
        }
        f11060c = EnumC3705a.UNAVAILABLE;
        Object a = m11824a("canUseX5JsCoreNewAPI", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f11060c = EnumC3705a.AVAILABLE;
        return true;
    }

    public static boolean canX5JsCoreUseNativeBuffer(Context context) {
        Object a;
        if (f11059b != EnumC3705a.UNINITIALIZED) {
            return f11059b == EnumC3705a.AVAILABLE;
        }
        f11059b = EnumC3705a.UNAVAILABLE;
        if (!canUseX5JsCore(context) || (a = m11824a("canX5JsCoreUseBuffer", new Class[]{Context.class}, context)) == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f11059b = EnumC3705a.AVAILABLE;
        return true;
    }

    @Deprecated
    public void addJavascriptInterface(Object obj, String str) {
        Object obj2 = this.f11062e;
        if (obj2 != null) {
            m11824a("addJavascriptInterface", new Class[]{Object.class, String.class, Object.class}, obj, str, obj2);
            return;
        }
        WebView webView = this.f11063f;
        if (webView != null) {
            webView.addJavascriptInterface(obj, str);
            this.f11063f.loadUrl("about:blank");
        }
    }

    @Deprecated
    public void destroy() {
        Object obj = this.f11062e;
        if (obj != null) {
            m11824a("destroyX5JsCore", new Class[]{Object.class}, obj);
            this.f11062e = null;
            return;
        }
        WebView webView = this.f11063f;
        if (webView != null) {
            webView.clearHistory();
            this.f11063f.clearCache(true);
            this.f11063f.loadUrl("about:blank");
            this.f11063f.freeMemory();
            this.f11063f.pauseTimers();
            this.f11063f.destroy();
            this.f11063f = null;
        }
    }

    @Deprecated
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        Object obj = this.f11062e;
        if (obj != null) {
            m11824a("evaluateJavascript", new Class[]{String.class, ValueCallback.class, Object.class}, str, valueCallback, obj);
            return;
        }
        WebView webView = this.f11063f;
        if (webView != null) {
            webView.evaluateJavascript(str, valueCallback);
        }
    }

    @Deprecated
    public ByteBuffer getNativeBuffer(int i) {
        Object a;
        if (this.f11062e == null || !canX5JsCoreUseNativeBuffer(this.f11061d) || (a = m11824a("getNativeBuffer", new Class[]{Object.class, Integer.TYPE}, this.f11062e, Integer.valueOf(i))) == null || !(a instanceof ByteBuffer)) {
            return null;
        }
        return (ByteBuffer) a;
    }

    @Deprecated
    public int getNativeBufferId() {
        Object a;
        if (this.f11062e == null || !canX5JsCoreUseNativeBuffer(this.f11061d) || (a = m11824a("getNativeBufferId", new Class[]{Object.class}, this.f11062e)) == null || !(a instanceof Integer)) {
            return -1;
        }
        return ((Integer) a).intValue();
    }

    @Deprecated
    public void pause() {
        Object obj = this.f11062e;
        if (obj != null) {
            m11824a("pause", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void pauseTimers() {
        Object obj = this.f11062e;
        if (obj != null) {
            m11824a("pauseTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void removeJavascriptInterface(String str) {
        Object obj = this.f11062e;
        if (obj != null) {
            m11824a("removeJavascriptInterface", new Class[]{String.class, Object.class}, str, obj);
            return;
        }
        WebView webView = this.f11063f;
        if (webView != null) {
            webView.removeJavascriptInterface(str);
        }
    }

    @Deprecated
    public void resume() {
        Object obj = this.f11062e;
        if (obj != null) {
            m11824a("resume", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void resumeTimers() {
        Object obj = this.f11062e;
        if (obj != null) {
            m11824a("resumeTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void setNativeBuffer(int i, ByteBuffer byteBuffer) {
        if (this.f11062e != null && canX5JsCoreUseNativeBuffer(this.f11061d)) {
            m11824a("setNativeBuffer", new Class[]{Object.class, Integer.TYPE, ByteBuffer.class}, this.f11062e, Integer.valueOf(i), byteBuffer);
        }
    }
}
