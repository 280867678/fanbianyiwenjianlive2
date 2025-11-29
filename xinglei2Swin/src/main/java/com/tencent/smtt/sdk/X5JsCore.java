package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.webkit.ValueCallback;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsVirtualMachine;
import java.nio.ByteBuffer;

public class X5JsCore {
    private static a a;
    private static a b;
    private static a c;
    private final Context d;
    private Object e = null;
    private WebView f = null;

    private enum a {
        UNINITIALIZED,
        UNAVAILABLE,
        AVAILABLE
    }

    static {
        a aVar = a.UNINITIALIZED;
        a = aVar;
        b = aVar;
        c = aVar;
    }

    @Deprecated
    public X5JsCore(Context context) {
        this.d = context;
        if (canUseX5JsCore(context)) {
            Object a = a("createX5JavaBridge", new Class[]{Context.class}, context);
            if (a != null) {
                this.e = a;
                return;
            }
        }
        Log.e("X5JsCore", "X5JsCore create X5JavaBridge failure, use fallback!");
        this.f = new WebView(context);
        this.f.getSettings().setJavaScriptEnabled(true);
    }

    protected static IX5JsVirtualMachine a(Context context, Looper looper) {
        if (canUseX5JsCore(context)) {
            Object a = a("createX5JsVirtualMachine", new Class[]{Context.class, Looper.class}, context, looper);
            if (a != null) {
                return (IX5JsVirtualMachine) a;
            }
        }
        Log.e("X5JsCore", "X5JsCore#createVirtualMachine failure!");
        return null;
    }

    protected static Object a() {
        return a("currentContextData", new Class[0], new Object[0]);
    }

    private static Object a(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            w a = w.a();
            if (a != null && a.b()) {
                return a.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", str, clsArr, objArr);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("X5Jscore#");
            stringBuilder.append(str);
            stringBuilder.append(" - x5CoreEngine is null or is not x5core.");
            Log.e("X5JsCore", stringBuilder.toString());
            return null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean canUseX5JsCore(Context context) {
        boolean z = false;
        if (a != a.UNINITIALIZED) {
            if (a == a.AVAILABLE) {
                z = true;
            }
            return z;
        }
        a = a.UNAVAILABLE;
        Object a = a("canUseX5JsCore", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        a("setJsValueFactory", new Class[]{Object.class}, JsValue.a());
        a = a.AVAILABLE;
        return true;
    }

    public static boolean canUseX5JsCoreNewAPI(Context context) {
        boolean z = false;
        if (c != a.UNINITIALIZED) {
            if (c == a.AVAILABLE) {
                z = true;
            }
            return z;
        }
        c = a.UNAVAILABLE;
        Object a = a("canUseX5JsCoreNewAPI", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        c = a.AVAILABLE;
        return true;
    }

    public static boolean canX5JsCoreUseNativeBuffer(Context context) {
        boolean z = true;
        if (b != a.UNINITIALIZED) {
            if (b != a.AVAILABLE) {
                z = false;
            }
            return z;
        }
        b = a.UNAVAILABLE;
        if (!canUseX5JsCore(context)) {
            return false;
        }
        Object a = a("canX5JsCoreUseBuffer", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        b = a.AVAILABLE;
        return true;
    }

    @Deprecated
    public void addJavascriptInterface(Object obj, String str) {
        Class cls = Object.class;
        if (this.e != null) {
            a("addJavascriptInterface", new Class[]{cls, String.class, cls}, obj, str, this.e);
            return;
        }
        WebView webView = this.f;
        if (webView != null) {
            webView.addJavascriptInterface(obj, str);
            this.f.loadUrl("about:blank");
        }
    }

    @Deprecated
    public void destroy() {
        if (this.e != null) {
            a("destroyX5JsCore", new Class[]{Object.class}, this.e);
            this.e = null;
            return;
        }
        WebView webView = this.f;
        if (webView != null) {
            webView.clearHistory();
            this.f.clearCache(true);
            this.f.loadUrl("about:blank");
            this.f.freeMemory();
            this.f.pauseTimers();
            this.f.destroy();
            this.f = null;
        }
    }

    @Deprecated
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (this.e != null) {
            a("evaluateJavascript", new Class[]{String.class, ValueCallback.class, Object.class}, str, valueCallback, this.e);
            return;
        }
        WebView webView = this.f;
        if (webView != null) {
            webView.evaluateJavascript(str, valueCallback);
        }
    }

    @Deprecated
    public ByteBuffer getNativeBuffer(int i) {
        if (this.e != null && canX5JsCoreUseNativeBuffer(this.d)) {
            Object a = a("getNativeBuffer", new Class[]{Object.class, Integer.TYPE}, this.e, Integer.valueOf(i));
            if (a != null && (a instanceof ByteBuffer)) {
                return (ByteBuffer) a;
            }
        }
        return null;
    }

    @Deprecated
    public int getNativeBufferId() {
        if (this.e != null && canX5JsCoreUseNativeBuffer(this.d)) {
            Object a = a("getNativeBufferId", new Class[]{Object.class}, this.e);
            if (a != null && (a instanceof Integer)) {
                return ((Integer) a).intValue();
            }
        }
        return -1;
    }

    @Deprecated
    public void pause() {
        if (this.e != null) {
            a(PlayRecord.FLOW_TAG_PAUSE, new Class[]{Object.class}, this.e);
        }
    }

    @Deprecated
    public void pauseTimers() {
        if (this.e != null) {
            a("pauseTimers", new Class[]{Object.class}, this.e);
        }
    }

    @Deprecated
    public void removeJavascriptInterface(String str) {
        if (this.e != null) {
            a("removeJavascriptInterface", new Class[]{String.class, Object.class}, str, this.e);
            return;
        }
        WebView webView = this.f;
        if (webView != null) {
            webView.removeJavascriptInterface(str);
        }
    }

    @Deprecated
    public void resume() {
        if (this.e != null) {
            a("resume", new Class[]{Object.class}, this.e);
        }
    }

    @Deprecated
    public void resumeTimers() {
        if (this.e != null) {
            a("resumeTimers", new Class[]{Object.class}, this.e);
        }
    }

    @Deprecated
    public void setNativeBuffer(int i, ByteBuffer byteBuffer) {
        if (this.e != null && canX5JsCoreUseNativeBuffer(this.d)) {
            a("setNativeBuffer", new Class[]{Object.class, Integer.TYPE, ByteBuffer.class}, this.e, Integer.valueOf(i), byteBuffer);
        }
    }
}
