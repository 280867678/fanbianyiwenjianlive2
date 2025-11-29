package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsVirtualMachine;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class X5JsCore {

    /* renamed from: a  reason: collision with root package name */
    public static a f6981a;

    /* renamed from: b  reason: collision with root package name */
    public static a f6982b;

    /* renamed from: c  reason: collision with root package name */
    public static a f6983c;

    /* renamed from: d  reason: collision with root package name */
    public final Context f6984d;

    /* renamed from: e  reason: collision with root package name */
    public Object f6985e;

    /* renamed from: f  reason: collision with root package name */
    public WebView f6986f;

    /* loaded from: classes2.dex */
    public enum a {
        UNINITIALIZED,
        UNAVAILABLE,
        AVAILABLE
    }

    static {
        a aVar = a.UNINITIALIZED;
        f6981a = aVar;
        f6982b = aVar;
        f6983c = aVar;
    }

    @Deprecated
    public X5JsCore(Context context) {
        Object a2;
        this.f6985e = null;
        this.f6986f = null;
        this.f6984d = context;
        if (!canUseX5JsCore(context) || (a2 = a("createX5JavaBridge", new Class[]{Context.class}, context)) == null) {
            Log.e("X5JsCore", "X5JsCore create X5JavaBridge failure, use fallback!");
            this.f6986f = new WebView(context);
            this.f6986f.getSettings().setJavaScriptEnabled(true);
            return;
        }
        this.f6985e = a2;
    }

    public static IX5JsVirtualMachine a(Context context, Looper looper) {
        Object a2;
        if (canUseX5JsCore(context) && (a2 = a("createX5JsVirtualMachine", new Class[]{Context.class, Looper.class}, context, looper)) != null) {
            return (IX5JsVirtualMachine) a2;
        }
        Log.e("X5JsCore", "X5JsCore#createVirtualMachine failure!");
        return null;
    }

    public static Object a() {
        return a("currentContextData", new Class[0], new Object[0]);
    }

    public static Object a(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            w a2 = w.a();
            if (a2 != null && a2.b()) {
                return a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", str, clsArr, objArr);
            }
            Log.e("X5JsCore", "X5Jscore#" + str + " - x5CoreEngine is null or is not x5core.");
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static boolean canUseX5JsCore(Context context) {
        if (f6981a != a.UNINITIALIZED) {
            return f6981a == a.AVAILABLE;
        }
        f6981a = a.UNAVAILABLE;
        Object a2 = a("canUseX5JsCore", new Class[]{Context.class}, context);
        if (a2 == null || !(a2 instanceof Boolean) || !((Boolean) a2).booleanValue()) {
            return false;
        }
        a("setJsValueFactory", new Class[]{Object.class}, JsValue.a());
        f6981a = a.AVAILABLE;
        return true;
    }

    public static boolean canUseX5JsCoreNewAPI(Context context) {
        if (f6983c != a.UNINITIALIZED) {
            return f6983c == a.AVAILABLE;
        }
        f6983c = a.UNAVAILABLE;
        Object a2 = a("canUseX5JsCoreNewAPI", new Class[]{Context.class}, context);
        if (a2 == null || !(a2 instanceof Boolean) || !((Boolean) a2).booleanValue()) {
            return false;
        }
        f6983c = a.AVAILABLE;
        return true;
    }

    public static boolean canX5JsCoreUseNativeBuffer(Context context) {
        Object a2;
        if (f6982b != a.UNINITIALIZED) {
            return f6982b == a.AVAILABLE;
        }
        f6982b = a.UNAVAILABLE;
        if (!canUseX5JsCore(context) || (a2 = a("canX5JsCoreUseBuffer", new Class[]{Context.class}, context)) == null || !(a2 instanceof Boolean) || !((Boolean) a2).booleanValue()) {
            return false;
        }
        f6982b = a.AVAILABLE;
        return true;
    }

    @Deprecated
    public void addJavascriptInterface(Object obj, String str) {
        Object obj2 = this.f6985e;
        if (obj2 != null) {
            a("addJavascriptInterface", new Class[]{Object.class, String.class, Object.class}, obj, str, obj2);
            return;
        }
        WebView webView = this.f6986f;
        if (webView != null) {
            webView.addJavascriptInterface(obj, str);
            this.f6986f.loadUrl("about:blank");
        }
    }

    @Deprecated
    public void destroy() {
        Object obj = this.f6985e;
        if (obj != null) {
            a("destroyX5JsCore", new Class[]{Object.class}, obj);
            this.f6985e = null;
            return;
        }
        WebView webView = this.f6986f;
        if (webView != null) {
            webView.clearHistory();
            this.f6986f.clearCache(true);
            this.f6986f.loadUrl("about:blank");
            this.f6986f.freeMemory();
            this.f6986f.pauseTimers();
            this.f6986f.destroy();
            this.f6986f = null;
        }
    }

    @Deprecated
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        Object obj = this.f6985e;
        if (obj != null) {
            a("evaluateJavascript", new Class[]{String.class, ValueCallback.class, Object.class}, str, valueCallback, obj);
            return;
        }
        WebView webView = this.f6986f;
        if (webView != null) {
            webView.evaluateJavascript(str, valueCallback);
        }
    }

    @Deprecated
    public ByteBuffer getNativeBuffer(int i2) {
        Object a2;
        if (this.f6985e == null || !canX5JsCoreUseNativeBuffer(this.f6984d) || (a2 = a("getNativeBuffer", new Class[]{Object.class, Integer.TYPE}, this.f6985e, Integer.valueOf(i2))) == null || !(a2 instanceof ByteBuffer)) {
            return null;
        }
        return (ByteBuffer) a2;
    }

    @Deprecated
    public int getNativeBufferId() {
        Object a2;
        if (this.f6985e == null || !canX5JsCoreUseNativeBuffer(this.f6984d) || (a2 = a("getNativeBufferId", new Class[]{Object.class}, this.f6985e)) == null || !(a2 instanceof Integer)) {
            return -1;
        }
        return ((Integer) a2).intValue();
    }

    @Deprecated
    public void pause() {
        Object obj = this.f6985e;
        if (obj != null) {
            a("pause", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void pauseTimers() {
        Object obj = this.f6985e;
        if (obj != null) {
            a("pauseTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void removeJavascriptInterface(String str) {
        Object obj = this.f6985e;
        if (obj != null) {
            a("removeJavascriptInterface", new Class[]{String.class, Object.class}, str, obj);
            return;
        }
        WebView webView = this.f6986f;
        if (webView != null) {
            webView.removeJavascriptInterface(str);
        }
    }

    @Deprecated
    public void resume() {
        Object obj = this.f6985e;
        if (obj != null) {
            a("resume", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void resumeTimers() {
        Object obj = this.f6985e;
        if (obj != null) {
            a("resumeTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void setNativeBuffer(int i2, ByteBuffer byteBuffer) {
        if (this.f6985e != null && canX5JsCoreUseNativeBuffer(this.f6984d)) {
            a("setNativeBuffer", new Class[]{Object.class, Integer.TYPE, ByteBuffer.class}, this.f6985e, Integer.valueOf(i2), byteBuffer);
        }
    }
}
