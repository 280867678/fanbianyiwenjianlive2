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
    public static EnumC4806a f33473a;

    /* renamed from: b */
    public static EnumC4806a f33474b;

    /* renamed from: c */
    public static EnumC4806a f33475c;

    /* renamed from: d */
    public final Context f33476d;

    /* renamed from: e */
    public Object f33477e;

    /* renamed from: f */
    public WebView f33478f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.X5JsCore$a */
    /* loaded from: classes2.dex */
    public enum EnumC4806a {
        UNINITIALIZED,
        UNAVAILABLE,
        AVAILABLE
    }

    static {
        EnumC4806a aVar = EnumC4806a.UNINITIALIZED;
        f33473a = aVar;
        f33474b = aVar;
        f33475c = aVar;
    }

    @Deprecated
    public X5JsCore(Context context) {
        Object a;
        this.f33477e = null;
        this.f33478f = null;
        this.f33476d = context;
        if (!canUseX5JsCore(context) || (a = m8045a("createX5JavaBridge", new Class[]{Context.class}, context)) == null) {
            Log.e("X5JsCore", "X5JsCore create X5JavaBridge failure, use fallback!");
            this.f33478f = new WebView(context);
            this.f33478f.getSettings().setJavaScriptEnabled(true);
            return;
        }
        this.f33477e = a;
    }

    /* renamed from: a */
    public static IX5JsVirtualMachine m8046a(Context context, Looper looper) {
        Object a;
        if (canUseX5JsCore(context) && (a = m8045a("createX5JsVirtualMachine", new Class[]{Context.class, Looper.class}, context, looper)) != null) {
            return (IX5JsVirtualMachine) a;
        }
        Log.e("X5JsCore", "X5JsCore#createVirtualMachine failure!");
        return null;
    }

    /* renamed from: a */
    public static Object m8047a() {
        return m8045a("currentContextData", new Class[0], new Object[0]);
    }

    /* renamed from: a */
    public static Object m8045a(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            C4851u a = C4851u.m7803a();
            if (a != null && a.m7800b()) {
                return a.m7798c().m7721b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", str, clsArr, objArr);
            }
            Log.e("X5JsCore", "X5Jscore#" + str + " - x5CoreEngine is null or is not x5core.");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean canUseX5JsCore(Context context) {
        if (f33473a != EnumC4806a.UNINITIALIZED) {
            return f33473a == EnumC4806a.AVAILABLE;
        }
        f33473a = EnumC4806a.UNAVAILABLE;
        Object a = m8045a("canUseX5JsCore", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        m8045a("setJsValueFactory", new Class[]{Object.class}, JsValue.m8212a());
        f33473a = EnumC4806a.AVAILABLE;
        return true;
    }

    public static boolean canUseX5JsCoreNewAPI(Context context) {
        if (f33475c != EnumC4806a.UNINITIALIZED) {
            return f33475c == EnumC4806a.AVAILABLE;
        }
        f33475c = EnumC4806a.UNAVAILABLE;
        Object a = m8045a("canUseX5JsCoreNewAPI", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f33475c = EnumC4806a.AVAILABLE;
        return true;
    }

    public static boolean canX5JsCoreUseNativeBuffer(Context context) {
        Object a;
        if (f33474b != EnumC4806a.UNINITIALIZED) {
            return f33474b == EnumC4806a.AVAILABLE;
        }
        f33474b = EnumC4806a.UNAVAILABLE;
        if (!canUseX5JsCore(context) || (a = m8045a("canX5JsCoreUseBuffer", new Class[]{Context.class}, context)) == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f33474b = EnumC4806a.AVAILABLE;
        return true;
    }

    @Deprecated
    public void addJavascriptInterface(Object obj, String str) {
        Object obj2 = this.f33477e;
        if (obj2 != null) {
            m8045a("addJavascriptInterface", new Class[]{Object.class, String.class, Object.class}, obj, str, obj2);
            return;
        }
        WebView webView = this.f33478f;
        if (webView != null) {
            webView.addJavascriptInterface(obj, str);
            this.f33478f.loadUrl("about:blank");
        }
    }

    @Deprecated
    public void destroy() {
        Object obj = this.f33477e;
        if (obj != null) {
            m8045a("destroyX5JsCore", new Class[]{Object.class}, obj);
            this.f33477e = null;
            return;
        }
        WebView webView = this.f33478f;
        if (webView != null) {
            webView.clearHistory();
            this.f33478f.clearCache(true);
            this.f33478f.loadUrl("about:blank");
            this.f33478f.freeMemory();
            this.f33478f.pauseTimers();
            this.f33478f.destroy();
            this.f33478f = null;
        }
    }

    @Deprecated
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        Object obj = this.f33477e;
        if (obj != null) {
            m8045a("evaluateJavascript", new Class[]{String.class, ValueCallback.class, Object.class}, str, valueCallback, obj);
            return;
        }
        WebView webView = this.f33478f;
        if (webView != null) {
            webView.evaluateJavascript(str, valueCallback);
        }
    }

    @Deprecated
    public ByteBuffer getNativeBuffer(int i) {
        Object a;
        if (this.f33477e == null || !canX5JsCoreUseNativeBuffer(this.f33476d) || (a = m8045a("getNativeBuffer", new Class[]{Object.class, Integer.TYPE}, this.f33477e, Integer.valueOf(i))) == null || !(a instanceof ByteBuffer)) {
            return null;
        }
        return (ByteBuffer) a;
    }

    @Deprecated
    public int getNativeBufferId() {
        Object a;
        if (this.f33477e == null || !canX5JsCoreUseNativeBuffer(this.f33476d) || (a = m8045a("getNativeBufferId", new Class[]{Object.class}, this.f33477e)) == null || !(a instanceof Integer)) {
            return -1;
        }
        return ((Integer) a).intValue();
    }

    @Deprecated
    public void pause() {
        Object obj = this.f33477e;
        if (obj != null) {
            m8045a("pause", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void pauseTimers() {
        Object obj = this.f33477e;
        if (obj != null) {
            m8045a("pauseTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void removeJavascriptInterface(String str) {
        Object obj = this.f33477e;
        if (obj != null) {
            m8045a("removeJavascriptInterface", new Class[]{String.class, Object.class}, str, obj);
            return;
        }
        WebView webView = this.f33478f;
        if (webView != null) {
            webView.removeJavascriptInterface(str);
        }
    }

    @Deprecated
    public void resume() {
        Object obj = this.f33477e;
        if (obj != null) {
            m8045a("resume", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void resumeTimers() {
        Object obj = this.f33477e;
        if (obj != null) {
            m8045a("resumeTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void setNativeBuffer(int i, ByteBuffer byteBuffer) {
        if (this.f33477e != null && canX5JsCoreUseNativeBuffer(this.f33476d)) {
            m8045a("setNativeBuffer", new Class[]{Object.class, Integer.TYPE, ByteBuffer.class}, this.f33477e, Integer.valueOf(i), byteBuffer);
        }
    }
}
