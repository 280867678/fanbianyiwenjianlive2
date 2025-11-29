package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsVirtualMachine;
import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public class X5JsCore {

    /* renamed from: a */
    private static EnumC13181a f46110a = EnumC13181a.UNINITIALIZED;

    /* renamed from: b */
    private static EnumC13181a f46111b = EnumC13181a.UNINITIALIZED;

    /* renamed from: c */
    private static EnumC13181a f46112c = EnumC13181a.UNINITIALIZED;

    /* renamed from: d */
    private final Context f46113d;

    /* renamed from: e */
    private Object f46114e;

    /* renamed from: f */
    private WebView f46115f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.X5JsCore$a */
    /* loaded from: classes5.dex */
    public enum EnumC13181a {
        UNINITIALIZED,
        UNAVAILABLE,
        AVAILABLE
    }

    @Deprecated
    public X5JsCore(Context context) {
        Object a;
        this.f46114e = null;
        this.f46115f = null;
        this.f46113d = context;
        if (!canUseX5JsCore(context) || (a = m27085a("createX5JavaBridge", new Class[]{Context.class}, context)) == null) {
            Log.e("X5JsCore", "X5JsCore create X5JavaBridge failure, use fallback!");
            this.f46115f = new WebView(context);
            this.f46115f.getSettings().setJavaScriptEnabled(true);
            return;
        }
        this.f46114e = a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static IX5JsVirtualMachine m27086a(Context context, Looper looper) {
        Object a;
        if (canUseX5JsCore(context) && (a = m27085a("createX5JsVirtualMachine", new Class[]{Context.class, Looper.class}, context, looper)) != null) {
            return (IX5JsVirtualMachine) a;
        }
        Log.e("X5JsCore", "X5JsCore#createVirtualMachine failure!");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static Object m27087a() {
        return m27085a("currentContextData", new Class[0], new Object[0]);
    }

    /* renamed from: a */
    private static Object m27085a(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            C13253w a = C13253w.m26727a();
            if (a != null && a.m26724b()) {
                return a.m26722c().m26704b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", str, clsArr, objArr);
            }
            Log.e("X5JsCore", "X5Jscore#" + str + " - x5CoreEngine is null or is not x5core.");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean canUseX5JsCore(Context context) {
        if (f46110a != EnumC13181a.UNINITIALIZED) {
            return f46110a == EnumC13181a.AVAILABLE;
        }
        f46110a = EnumC13181a.UNAVAILABLE;
        Object a = m27085a("canUseX5JsCore", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        m27085a("setJsValueFactory", new Class[]{Object.class}, JsValue.m27253a());
        f46110a = EnumC13181a.AVAILABLE;
        return true;
    }

    public static boolean canUseX5JsCoreNewAPI(Context context) {
        if (f46112c != EnumC13181a.UNINITIALIZED) {
            return f46112c == EnumC13181a.AVAILABLE;
        }
        f46112c = EnumC13181a.UNAVAILABLE;
        Object a = m27085a("canUseX5JsCoreNewAPI", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f46112c = EnumC13181a.AVAILABLE;
        return true;
    }

    public static boolean canX5JsCoreUseNativeBuffer(Context context) {
        Object a;
        if (f46111b != EnumC13181a.UNINITIALIZED) {
            return f46111b == EnumC13181a.AVAILABLE;
        }
        f46111b = EnumC13181a.UNAVAILABLE;
        if (!canUseX5JsCore(context) || (a = m27085a("canX5JsCoreUseBuffer", new Class[]{Context.class}, context)) == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f46111b = EnumC13181a.AVAILABLE;
        return true;
    }

    @Deprecated
    public void addJavascriptInterface(Object obj, String str) {
        Object obj2 = this.f46114e;
        if (obj2 != null) {
            m27085a("addJavascriptInterface", new Class[]{Object.class, String.class, Object.class}, obj, str, obj2);
            return;
        }
        WebView webView = this.f46115f;
        if (webView != null) {
            webView.addJavascriptInterface(obj, str);
            this.f46115f.loadUrl("about:blank");
        }
    }

    @Deprecated
    public void destroy() {
        Object obj = this.f46114e;
        if (obj != null) {
            m27085a("destroyX5JsCore", new Class[]{Object.class}, obj);
            this.f46114e = null;
            return;
        }
        WebView webView = this.f46115f;
        if (webView != null) {
            webView.clearHistory();
            this.f46115f.clearCache(true);
            this.f46115f.loadUrl("about:blank");
            this.f46115f.freeMemory();
            this.f46115f.pauseTimers();
            this.f46115f.destroy();
            this.f46115f = null;
        }
    }

    @Deprecated
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        Object obj = this.f46114e;
        if (obj != null) {
            m27085a("evaluateJavascript", new Class[]{String.class, ValueCallback.class, Object.class}, str, valueCallback, obj);
            return;
        }
        WebView webView = this.f46115f;
        if (webView != null) {
            webView.evaluateJavascript(str, valueCallback);
        }
    }

    @Deprecated
    public ByteBuffer getNativeBuffer(int i) {
        Object a;
        if (this.f46114e == null || !canX5JsCoreUseNativeBuffer(this.f46113d) || (a = m27085a("getNativeBuffer", new Class[]{Object.class, Integer.TYPE}, this.f46114e, Integer.valueOf(i))) == null || !(a instanceof ByteBuffer)) {
            return null;
        }
        return (ByteBuffer) a;
    }

    @Deprecated
    public int getNativeBufferId() {
        Object a;
        if (this.f46114e == null || !canX5JsCoreUseNativeBuffer(this.f46113d) || (a = m27085a("getNativeBufferId", new Class[]{Object.class}, this.f46114e)) == null || !(a instanceof Integer)) {
            return -1;
        }
        return ((Integer) a).intValue();
    }

    @Deprecated
    public void pause() {
        Object obj = this.f46114e;
        if (obj != null) {
            m27085a("pause", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void pauseTimers() {
        Object obj = this.f46114e;
        if (obj != null) {
            m27085a("pauseTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void removeJavascriptInterface(String str) {
        Object obj = this.f46114e;
        if (obj != null) {
            m27085a("removeJavascriptInterface", new Class[]{String.class, Object.class}, str, obj);
            return;
        }
        WebView webView = this.f46115f;
        if (webView != null) {
            webView.removeJavascriptInterface(str);
        }
    }

    @Deprecated
    public void resume() {
        Object obj = this.f46114e;
        if (obj != null) {
            m27085a("resume", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void resumeTimers() {
        Object obj = this.f46114e;
        if (obj != null) {
            m27085a("resumeTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void setNativeBuffer(int i, ByteBuffer byteBuffer) {
        if (this.f46114e != null && canX5JsCoreUseNativeBuffer(this.f46113d)) {
            m27085a("setNativeBuffer", new Class[]{Object.class, Integer.TYPE, ByteBuffer.class}, this.f46114e, Integer.valueOf(i), byteBuffer);
        }
    }
}
