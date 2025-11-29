package com.fanchen.imovie.view.webview;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.swift.sandhook.xposedcompat.methodgen.HookerDexMaker;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SafeWebView extends WebView {

    /* renamed from: z */
    public static final String[] f13172z = {"getClass", "hashCode", "notify", "notifyAll", "equals", "toString", "wait"};

    /* renamed from: A */
    public final HashMap<String, Object> f13173A = new HashMap<>();

    /* renamed from: B */
    public String f13174B = null;

    /* renamed from: C */
    public boolean f13175C = true;

    /* renamed from: D */
    public OnTouchScrollListener f13176D;

    /* loaded from: classes.dex */
    public interface OnTouchScrollListener {
        /* renamed from: a */
        void mo31345a(int i);
    }

    public SafeWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m31350g(context);
    }

    /* renamed from: a */
    public final void m31351a(String str, String str2) {
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod(str, String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this, str2);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    @Override // com.tencent.smtt.sdk.WebView
    public void addJavascriptInterface(Object obj, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f13173A.put(str, obj);
            m31348j();
        }
    }

    /* renamed from: g */
    public final void m31350g(Context context) {
        m31346l();
        WebSettings settings = getSettings();
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setJavaScriptEnabled(true);
        settings.setSupportMultipleWindows(false);
        settings.setDatabaseEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setAppCacheEnabled(true);
        settings.setAppCacheMaxSize(67108864L);
        settings.setCacheMode(-1);
        settings.setAppCachePath(context.getDir("cache", 0).getPath());
        settings.setGeolocationDatabasePath(context.getDir("database", 0).getPath());
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
    }

    /* renamed from: i */
    public final String m31349i() {
        if (this.f13173A.size() == 0) {
            this.f13174B = null;
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("javascript:(function JsAddJavascriptInterface_(){");
        for (Map.Entry<String, Object> entry : this.f13173A.entrySet()) {
            try {
                m31352a(entry.getKey(), entry.getValue(), sb);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        sb.append("})()");
        return sb.toString();
    }

    /* renamed from: j */
    public void m31348j() {
        if (!TextUtils.isEmpty(this.f13174B)) {
            m31347k();
            return;
        }
        this.f13174B = m31349i();
        m31347k();
    }

    /* renamed from: k */
    public final void m31347k() {
        try {
            if (!TextUtils.isEmpty(this.f13174B)) {
                loadUrl(this.f13174B);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: l */
    public final void m31346l() {
        try {
            m31351a("removeJavascriptInterface", "searchBoxJavaBridge_");
        } catch (Exception unused) {
        }
        try {
            m31351a("removeJavascriptInterface", "accessibility");
        } catch (Exception unused2) {
        }
        try {
            m31351a("removeJavascriptInterface", "accessibilityTraversal");
        } catch (Exception unused3) {
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        OnTouchScrollListener onTouchScrollListener;
        if (motionEvent.getAction() == 0 && (onTouchScrollListener = this.f13176D) != null) {
            onTouchScrollListener.mo31345a(getScrollY());
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCanPullDown(boolean z) {
        this.f13175C = z;
    }

    public void setOnTouchScrollListener(OnTouchScrollListener onTouchScrollListener) {
        this.f13176D = onTouchScrollListener;
    }

    public SafeWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31350g(context);
    }

    /* renamed from: a */
    public final void m31352a(String str, Object obj, StringBuilder sb) {
        Method[] methods;
        if (!(TextUtils.isEmpty(str) || obj == null || sb == null)) {
            Class<?> cls = obj.getClass();
            sb.append("if(typeof(window.");
            sb.append(str);
            sb.append(")!='undefined'){");
            sb.append("}else {");
            sb.append("    window.");
            sb.append(str);
            sb.append("={");
            for (Method method : cls.getMethods()) {
                String name = method.getName();
                if (!m31353a(name)) {
                    sb.append("        ");
                    sb.append(name);
                    sb.append(":function(");
                    int length = method.getParameterTypes().length;
                    if (length > 0) {
                        int i = length - 1;
                        for (int i2 = 0; i2 < i; i2++) {
                            sb.append("arg");
                            sb.append(i2);
                            sb.append(",");
                        }
                        sb.append("arg");
                        sb.append(i);
                    }
                    sb.append(") {");
                    if (method.getReturnType() != Void.TYPE) {
                        sb.append("            return ");
                        sb.append("prompt('");
                        sb.append("MyApp:");
                        sb.append("'+");
                    } else {
                        sb.append("            prompt('");
                        sb.append("MyApp:");
                        sb.append("'+");
                    }
                    sb.append("JSON.stringify({");
                    sb.append("obj");
                    sb.append(":'");
                    sb.append(str);
                    sb.append("',");
                    sb.append("func");
                    sb.append(":'");
                    sb.append(name);
                    sb.append("',");
                    sb.append(HookerDexMaker.PARAMS_FIELD_NAME_ARGS);
                    sb.append(":[");
                    if (length > 0) {
                        int i3 = length - 1;
                        for (int i4 = 0; i4 < i3; i4++) {
                            sb.append("arg");
                            sb.append(i4);
                            sb.append(",");
                        }
                        sb.append("arg");
                        sb.append(i3);
                    }
                    sb.append("]})");
                    sb.append(");");
                    sb.append("        }, ");
                }
            }
            sb.append("    };");
            sb.append("}");
        }
    }

    public SafeWebView(Context context) {
        super(context);
        m31350g(context);
    }

    /* renamed from: a */
    public final boolean m31353a(String str) {
        for (String str2 : f13172z) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }
}
