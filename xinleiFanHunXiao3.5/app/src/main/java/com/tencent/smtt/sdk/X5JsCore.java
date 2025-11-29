package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.webkit.ValueCallback;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsVirtualMachine;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public class X5JsCore {

    /* renamed from: a */
    private static EnumC8543a f3653a;

    /* renamed from: b */
    private static EnumC8543a f3654b;

    /* renamed from: c */
    private static EnumC8543a f3655c;

    /* renamed from: d */
    private final Context f3656d;

    /* renamed from: e */
    private Object f3657e;

    /* renamed from: f */
    private WebView f3658f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.X5JsCore$a */
    /* loaded from: classes9.dex */
    public enum EnumC8543a {
        UNINITIALIZED,
        UNAVAILABLE,
        AVAILABLE
    }

    static {
        EnumC8543a aVar = EnumC8543a.UNINITIALIZED;
        f3653a = aVar;
        f3654b = aVar;
        f3655c = aVar;
    }

    @Deprecated
    public X5JsCore(Context context) {
        Object a;
        this.f3657e = null;
        this.f3658f = null;
        this.f3656d = context;
        if (!canUseX5JsCore(context) || (a = m884a("createX5JavaBridge", new Class[]{Context.class}, context)) == null) {
            Log.e("X5JsCore", "X5JsCore create X5JavaBridge failure, use fallback!");
            this.f3658f = new WebView(context);
            this.f3658f.getSettings().setJavaScriptEnabled(true);
            return;
        }
        this.f3657e = a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static IX5JsVirtualMachine m885a(Context context, Looper looper) {
        Object a;
        if (canUseX5JsCore(context) && (a = m884a("createX5JsVirtualMachine", new Class[]{Context.class, Looper.class}, context, looper)) != null) {
            return (IX5JsVirtualMachine) a;
        }
        Log.e("X5JsCore", "X5JsCore#createVirtualMachine failure!");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static Object m886a() {
        return m884a("currentContextData", new Class[0], new Object[0]);
    }

    /* renamed from: a */
    private static Object m884a(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            C8615w a = C8615w.m526a();
            if (a != null && a.m523b()) {
                return a.m521c().m503b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", str, clsArr, objArr);
            }
            Log.e("X5JsCore", "X5Jscore#" + str + " - x5CoreEngine is null or is not x5core.");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean canUseX5JsCore(Context context) {
        if (f3653a != EnumC8543a.UNINITIALIZED) {
            return f3653a == EnumC8543a.AVAILABLE;
        }
        f3653a = EnumC8543a.UNAVAILABLE;
        Object a = m884a("canUseX5JsCore", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        m884a("setJsValueFactory", new Class[]{Object.class}, JsValue.m1052a());
        f3653a = EnumC8543a.AVAILABLE;
        return true;
    }

    public static boolean canUseX5JsCoreNewAPI(Context context) {
        if (f3655c != EnumC8543a.UNINITIALIZED) {
            return f3655c == EnumC8543a.AVAILABLE;
        }
        f3655c = EnumC8543a.UNAVAILABLE;
        Object a = m884a("canUseX5JsCoreNewAPI", new Class[]{Context.class}, context);
        if (a == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f3655c = EnumC8543a.AVAILABLE;
        return true;
    }

    public static boolean canX5JsCoreUseNativeBuffer(Context context) {
        Object a;
        if (f3654b != EnumC8543a.UNINITIALIZED) {
            return f3654b == EnumC8543a.AVAILABLE;
        }
        f3654b = EnumC8543a.UNAVAILABLE;
        if (!canUseX5JsCore(context) || (a = m884a("canX5JsCoreUseBuffer", new Class[]{Context.class}, context)) == null || !(a instanceof Boolean) || !((Boolean) a).booleanValue()) {
            return false;
        }
        f3654b = EnumC8543a.AVAILABLE;
        return true;
    }

    @Deprecated
    public void addJavascriptInterface(Object obj, String str) {
        Object obj2 = this.f3657e;
        if (obj2 != null) {
            m884a("addJavascriptInterface", new Class[]{Object.class, String.class, Object.class}, obj, str, obj2);
            return;
        }
        WebView webView = this.f3658f;
        if (webView != null) {
            webView.addJavascriptInterface(obj, str);
            this.f3658f.loadUrl("about:blank");
        }
    }

    @Deprecated
    public void destroy() {
        Object obj = this.f3657e;
        if (obj != null) {
            m884a("destroyX5JsCore", new Class[]{Object.class}, obj);
            this.f3657e = null;
            return;
        }
        WebView webView = this.f3658f;
        if (webView != null) {
            webView.clearHistory();
            this.f3658f.clearCache(true);
            this.f3658f.loadUrl("about:blank");
            this.f3658f.freeMemory();
            this.f3658f.pauseTimers();
            this.f3658f.destroy();
            this.f3658f = null;
        }
    }

    @Deprecated
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        Object obj = this.f3657e;
        if (obj != null) {
            m884a("evaluateJavascript", new Class[]{String.class, ValueCallback.class, Object.class}, str, valueCallback, obj);
            return;
        }
        WebView webView = this.f3658f;
        if (webView != null) {
            webView.evaluateJavascript(str, valueCallback);
        }
    }

    @Deprecated
    public ByteBuffer getNativeBuffer(int i) {
        Object a;
        if (this.f3657e == null || !canX5JsCoreUseNativeBuffer(this.f3656d) || (a = m884a("getNativeBuffer", new Class[]{Object.class, Integer.TYPE}, this.f3657e, Integer.valueOf(i))) == null || !(a instanceof ByteBuffer)) {
            return null;
        }
        return (ByteBuffer) a;
    }

    @Deprecated
    public int getNativeBufferId() {
        Object a;
        if (this.f3657e == null || !canX5JsCoreUseNativeBuffer(this.f3656d) || (a = m884a("getNativeBufferId", new Class[]{Object.class}, this.f3657e)) == null || !(a instanceof Integer)) {
            return -1;
        }
        return ((Integer) a).intValue();
    }

    @Deprecated
    public void pause() {
        Object obj = this.f3657e;
        if (obj != null) {
            m884a(PlayRecord.FLOW_TAG_PAUSE, new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void pauseTimers() {
        Object obj = this.f3657e;
        if (obj != null) {
            m884a("pauseTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void removeJavascriptInterface(String str) {
        Object obj = this.f3657e;
        if (obj != null) {
            m884a("removeJavascriptInterface", new Class[]{String.class, Object.class}, str, obj);
            return;
        }
        WebView webView = this.f3658f;
        if (webView != null) {
            webView.removeJavascriptInterface(str);
        }
    }

    @Deprecated
    public void resume() {
        Object obj = this.f3657e;
        if (obj != null) {
            m884a("resume", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void resumeTimers() {
        Object obj = this.f3657e;
        if (obj != null) {
            m884a("resumeTimers", new Class[]{Object.class}, obj);
        }
    }

    @Deprecated
    public void setNativeBuffer(int i, ByteBuffer byteBuffer) {
        if (this.f3657e != null && canX5JsCoreUseNativeBuffer(this.f3656d)) {
            m884a("setNativeBuffer", new Class[]{Object.class, Integer.TYPE, ByteBuffer.class}, this.f3657e, Integer.valueOf(i), byteBuffer);
        }
    }
}
