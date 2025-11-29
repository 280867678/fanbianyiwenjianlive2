package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsVirtualMachine;
import java.nio.ByteBuffer;

public class X5JsCore {

    /* renamed from: a */
    private static EnumC4642a f2403a;

    /* renamed from: b */
    private static EnumC4642a f2404b;

    /* renamed from: c */
    private static EnumC4642a f2405c;

    /* renamed from: d */
    private final Context f2406d;

    /* renamed from: e */
    private Object f2407e = null;

    /* renamed from: f */
    private WebView f2408f = null;

    /* access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.X5JsCore$a */
    public enum EnumC4642a {
        UNINITIALIZED,
        UNAVAILABLE,
        AVAILABLE
    }

    static {
        EnumC4642a aVar = EnumC4642a.UNINITIALIZED;
        f2403a = aVar;
        f2404b = aVar;
        f2405c = aVar;
    }

    @Deprecated
    public X5JsCore(Context context) {
        Object a;
        this.f2406d = context;
        if (!canUseX5JsCore(context) || (a = m2480a("createX5JavaBridge", new Class[]{Context.class}, context)) == null) {
            Log.e("X5JsCore", "X5JsCore create X5JavaBridge failure, use fallback!");
            this.f2408f = new WebView(context);
            this.f2408f.getSettings().setJavaScriptEnabled(true);
            return;
        }
        this.f2407e = a;
    }

    /* renamed from: a */
    protected static IX5JsVirtualMachine m2478a(Context context, Looper looper) {
        Object a;
        if (canUseX5JsCore(context) && (a = m2480a("createX5JsVirtualMachine", new Class[]{Context.class, Looper.class}, context, looper)) != null) {
            return (IX5JsVirtualMachine) a;
        }
        Log.e("X5JsCore", "X5JsCore#createVirtualMachine failure!");
        return null;
    }

    /* renamed from: a */
    protected static Object m2479a() {
        return m2480a("currentContextData", new Class[0], new Object[0]);
    }

    /* renamed from: a */
    private static Object m2480a(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            C4714w a = C4714w.m2839a();
            if (a != null && a.mo52500b()) {
                return a.mo52501c().mo52519b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", str, clsArr, objArr);
            }
            Log.e("X5JsCore", "X5Jscore#" + str + " - x5CoreEngine is null or is not x5core.");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean canUseX5JsCore(Context context) {
        if (f2403a != EnumC4642a.UNINITIALIZED) {
            return f2403a == EnumC4642a.AVAILABLE;
        }
        f2403a = EnumC4642a.UNAVAILABLE;
        Object a = m2480a("canUseX5JsCore", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        m2480a("setJsValueFactory", new Class[]{Object.class}, JsValue.m2308a());
        f2403a = EnumC4642a.AVAILABLE;
        return true;
    }

    public static boolean canUseX5JsCoreNewAPI(Context context) {
        if (f2405c != EnumC4642a.UNINITIALIZED) {
            return f2405c == EnumC4642a.AVAILABLE;
        }
        f2405c = EnumC4642a.UNAVAILABLE;
        Object a = m2480a("canUseX5JsCoreNewAPI", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f2405c = EnumC4642a.AVAILABLE;
        return true;
    }

    public static boolean canX5JsCoreUseNativeBuffer(Context context) {
        Object a;
        if (f2404b != EnumC4642a.UNINITIALIZED) {
            return f2404b == EnumC4642a.AVAILABLE;
        }
        f2404b = EnumC4642a.UNAVAILABLE;
        if (!canUseX5JsCore(context) || (a = m2480a("canX5JsCoreUseBuffer", new Class[]{Context.class}, context)) == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f2404b = EnumC4642a.AVAILABLE;
        return true;
    }

    @Deprecated
    public void addJavascriptInterface(Object obj, String str) {
        Object obj2 = this.f2407e;
        if (obj2 != null) {
            m2480a("addJavascriptInterface", new Class[]{Object.class, String.class, Object.class}, obj, str, obj2);
            return;
        }
        WebView webView = this.f2408f;
        if (webView != null) {
            webView.addJavascriptInterface(obj, str);
            this.f2408f.loadUrl("about:blank");
        }
    }

    @Deprecated
    public void destroy() {
        Object obj = this.f2407e;
        if (obj != null) {
            m2480a("destroyX5JsCore", new Class[]{Object.class}, obj);
            this.f2407e = null;
            return;
        }
        WebView webView = this.f2408f;
        if (webView != null) {
            webView.clearHistory();
            this.f2408f.clearCache(true);
            this.f2408f.loadUrl("about:blank");
            this.f2408f.freeMemory();
            this.f2408f.pauseTimers();
            this.f2408f.destroy();
            this.f2408f = null;
        }
    }

    @Deprecated
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        Object obj = this.f2407e;
        if (obj != null) {
            m2480a("evaluateJavascript", new Class[]{String.class, ValueCallback.class, Object.class}, str, valueCallback, obj);
            return;
        }
        WebView webView = this.f2408f;
        if (webView != null) {
            webView.evaluateJavascript(str, valueCallback);
        }
    }

    @Deprecated
    public ByteBuffer getNativeBuffer(int i) {
        Object a;
        if (this.f2407e == null || !canX5JsCoreUseNativeBuffer(this.f2406d) || (a = m2480a("getNativeBuffer", new Class[]{Object.class, Integer.TYPE}, this.f2407e, Integer.valueOf(i))) == null || !(a instanceof ByteBuffer)) {
            return null;
        }
        return (ByteBuffer) a;
    }

    @Deprecated
    public int getNativeBufferId() {
        Object a;
        if (this.f2407e == null || !canX5JsCoreUseNativeBuffer(this.f2406d) || (a = m2480a("getNativeBufferId", new Class[]{Object.class}, this.f2407e)) == null || !(a instanceof Integer)) {
            return -1;
        }
        return ((Integer) a).intValue();
    }

    @Deprecated
    public void pause() {
        Object obj = this.f2407e;
        if (obj != null) {
            m2480a("pause", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void pauseTimers() {
        Object obj = this.f2407e;
        if (obj != null) {
            m2480a("pauseTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void removeJavascriptInterface(String str) {
        Object obj = this.f2407e;
        if (obj != null) {
            m2480a("removeJavascriptInterface", new Class[]{String.class, Object.class}, str, obj);
            return;
        }
        WebView webView = this.f2408f;
        if (webView != null) {
            webView.removeJavascriptInterface(str);
        }
    }

    @Deprecated
    public void resume() {
        Object obj = this.f2407e;
        if (obj != null) {
            m2480a("resume", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void resumeTimers() {
        Object obj = this.f2407e;
        if (obj != null) {
            m2480a("resumeTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void setNativeBuffer(int i, ByteBuffer byteBuffer) {
        if (this.f2407e != null && canX5JsCoreUseNativeBuffer(this.f2406d)) {
            m2480a("setNativeBuffer", new Class[]{Object.class, Integer.TYPE, ByteBuffer.class}, this.f2407e, Integer.valueOf(i), byteBuffer);
        }
    }
}
