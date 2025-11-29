package com.gen.p172mh.webapp_extensions.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.widget.RelativeLayout;
import com.eclipsesource.p157v8.C4580V8;
import com.eclipsesource.p157v8.V8Array;
import com.eclipsesource.p157v8.V8Object;
import com.eclipsesource.p157v8.V8RuntimeException;
import com.eclipsesource.p157v8.V8Value;
import com.eclipsesource.p157v8.utils.V8ObjectUtils;
import com.gen.p172mh.webapp_extensions.utils.C5463j;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.server.p181a.AbstractC5775a;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20395i;
import org.dom4j.C20393g;
import org.dom4j.DocumentException;

/* renamed from: com.gen.mh.webapp_extensions.views.CustomerView */
/* loaded from: classes4.dex */
public class CustomerView extends NativeViewPlugin.NativeView {

    /* renamed from: a */
    AbstractC5775a f15936a;

    /* renamed from: b */
    String f15937b = "function _createNativeView(object) {\n    object._callbacks = {};\n    object.emit = function(name) {\n        var args = [];\n        for (var  i = 1, t = arguments.length; i < t; ++i) {\n            args.push(arguments[i]);\n        }\n        var fn = this['on'+name];\n        var res = null;\n        if (typeof fn === 'function') {\n            res = fn.apply(this, args);\n        }\n        var cbs = this._callbacks[name];\n        if (cbs) {\n            console.log('on'+name);\n            for (var i = 0, t = cbs.length; i < t; ++i) {\n                try {\n                    var r = cbs[i].apply(this, args);\n                    if (!res) res = r;\n                }catch (e) {\n                    console.error(e);\n                }\n            }\n        }\n        return res;\n    };\n    object.on = function(name, fn) {\n        var cbs = this._callbacks[name];\n        if (!cbs) {\n            cbs = this._callbacks[name] = [];\n        }\n        cbs.push(fn);\n    };\n    object.off = function(name, fn) {\n        var cbs = this._callbacks[name];\n        if (cbs) {\n            var idx = cbs.indexOf(fn);\n            if (idx >= 0) {\n                cbs.splice(idx, 1);\n                if (cbs.length == 0) {\n                    delete this._callbacks[name];\n                }\n            }\n        }\n    }\n    return object;\n}\n";
    public Map<String, NativeViewPlugin.NativeView> viewMap = new HashMap();
    public Map<String, Object> methods = new HashMap();

    /* renamed from: a */
    private String m52045a(String str) {
        return "";
    }

    public CustomerView(Context context) {
        super(context);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(Object obj) {
        String str;
        String str2;
        super.onInitialize(obj);
        Map map = (Map) obj;
        String str3 = (String) map.get("path");
        if (str3 == null) {
            str = (String) map.get(C6639b.f21514j);
        } else {
            str = m52045a(str3);
        }
        Logger.m51441i(str);
        startReadXml(str);
        String str4 = (String) map.get("src");
        if (str4 == null) {
            str2 = (String) map.get("script");
        } else {
            str2 = m52045a(str4);
        }
        Logger.m51441i(str2);
        doScript(str2);
    }

    public void startReadXml(String str) {
        try {
            m52046a(this, C20393g.m6651i(str).getRootElement());
        } catch (DocumentException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m52046a(NativeViewPlugin.NativeView nativeView, AbstractC20395i iVar) {
        NativeViewPlugin.NativeView b = m52043b(nativeView, iVar);
        if (iVar.hasContent()) {
            for (AbstractC20395i iVar2 : iVar.elements()) {
                m52046a(b, iVar2);
            }
        }
    }

    /* renamed from: b */
    private NativeViewPlugin.NativeView m52043b(NativeViewPlugin.NativeView nativeView, AbstractC20395i iVar) {
        final NativeViewPlugin.NativeView nativeView2 = null;
        if (nativeView == null) {
            return null;
        }
        String replace = iVar.getName().replace(C16737c.f52603s, ".");
        List<AbstractC20362a> attributes = iVar.attributes();
        Class<NativeViewPlugin.NativeView> cls = getWebViewFragment().getNativeViewPlugin().m51508a().get(replace);
        if (cls != null) {
            try {
                nativeView2 = getWebViewFragment().getNativeViewPlugin().m51492c(cls, replace);
                nativeView2.setExecutor(new Plugin.AbstractC5680a() { // from class: com.gen.mh.webapp_extensions.views.CustomerView.1
                    @Override // com.gen.p172mh.webapps.Plugin.AbstractC5680a
                    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
                        final Map map = (Map) obj;
                        CustomerView.this.f15936a.getHandler().m51470a(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.CustomerView.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                V8Array v8Array = new V8Array(CustomerView.this.f15936a.getRuntime());
                                v8Array.push(map.get("type")).push((V8Value) V8ObjectUtils.toV8Object(CustomerView.this.f15936a.getRuntime(), (Map) map.get("value")));
                                try {
                                    CustomerView.this.f15936a.getRuntime().getObject(nativeView2.getHandlerID()).executeFunction("emit", v8Array);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
            nativeView.addView(nativeView2);
        }
        if (nativeView2 != null) {
            HashMap hashMap = new HashMap();
            for (AbstractC20362a aVar : attributes) {
                String name = aVar.getName();
                char c = 65535;
                int hashCode = name.hashCode();
                if (hashCode != 3355) {
                    if (hashCode != 97692013) {
                        if (hashCode == 1587754642 && name.equals("auto-resize")) {
                            c = 2;
                        }
                    } else if (name.equals("frame")) {
                        c = 1;
                    }
                } else if (name.equals("id")) {
                    c = 0;
                }
                if (c == 0) {
                    this.viewMap.put(aVar.getValue(), nativeView2);
                    nativeView2.setHandlerID(aVar.getValue());
                } else if (c == 1) {
                    m52048a(nativeView2, aVar.getValue());
                } else if (c != 2) {
                    hashMap.put(C5463j.m52075a('-', aVar.getName()), aVar.getValue());
                } else {
                    m52044b(nativeView2, aVar.getValue());
                }
            }
            nativeView2.setWebViewFragment(getWebViewFragment());
            nativeView2.onInitialize(hashMap);
        }
        return nativeView2;
    }

    /* renamed from: a */
    private void m52048a(NativeViewPlugin.NativeView nativeView, String str) {
        m52047a(nativeView, str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m52047a(final NativeViewPlugin.NativeView nativeView, String str, boolean z) {
        String[] split = str.split(C16737c.f52602r);
        float f = getWebViewFragment().getContext().getResources().getDisplayMetrics().density;
        if (split.length >= 4) {
            Rect rect = new Rect();
            rect.left = (int) (Integer.valueOf(split[0]).intValue() * f);
            rect.top = (int) (Integer.valueOf(split[1]).intValue() * f);
            final int intValue = (int) (Integer.valueOf(split[2]).intValue() * f);
            final int intValue2 = (int) (Integer.valueOf(split[3]).intValue() * f);
            if (split.length >= 5) {
                rect.right = (int) (Integer.valueOf(split[4]).intValue() * f);
            }
            if (split.length == 6) {
                rect.bottom = (int) (Integer.valueOf(split[5]).intValue() * f);
            }
            final RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) nativeView.getLayoutParams();
            if (z) {
                final int i = layoutParams.leftMargin;
                final int i2 = layoutParams.topMargin;
                final int i3 = layoutParams.rightMargin;
                final int i4 = layoutParams.bottomMargin;
                final int i5 = rect.left - i;
                final int i6 = rect.top - i2;
                final int i7 = rect.right - i3;
                final int i8 = rect.bottom - i4;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.gen.mh.webapp_extensions.views.CustomerView.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        layoutParams.setMargins(((int) (i5 * floatValue)) + i, ((int) (i6 * floatValue)) + i2, ((int) (i7 * floatValue)) + i3, ((int) (floatValue * i8)) + i4);
                        RelativeLayout.LayoutParams layoutParams2 = layoutParams;
                        int i9 = intValue;
                        if (i9 == 0) {
                            i9 = -1;
                        }
                        layoutParams2.width = i9;
                        RelativeLayout.LayoutParams layoutParams3 = layoutParams;
                        int i10 = intValue2;
                        if (i10 == 0) {
                            i10 = -1;
                        }
                        layoutParams3.height = i10;
                        CustomerView.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.CustomerView.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                nativeView.setLayoutParams(layoutParams);
                            }
                        });
                    }
                });
                ofFloat.setDuration(300L);
                ofFloat.start();
            } else {
                layoutParams.setMargins(rect.left, rect.top, rect.right, rect.bottom);
                int i9 = -1;
                if (intValue == 0) {
                    intValue = -1;
                }
                layoutParams.width = intValue;
                if (intValue2 != 0) {
                    i9 = intValue2;
                }
                layoutParams.height = i9;
                getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.CustomerView.3
                    @Override // java.lang.Runnable
                    public void run() {
                        nativeView.setLayoutParams(layoutParams);
                    }
                });
            }
        }
    }

    /* renamed from: b */
    private void m52044b(NativeViewPlugin.NativeView nativeView, String str) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) nativeView.getLayoutParams();
        if (str.contains(C6639b.f21500I)) {
            layoutParams.addRule(9);
        }
        if (str.contains(C6639b.f21502K)) {
            layoutParams.addRule(11);
        }
        if (str.contains("top")) {
            layoutParams.addRule(10);
        }
        if (str.contains("bottom")) {
            layoutParams.addRule(12);
        }
        nativeView.setLayoutParams(layoutParams);
    }

    public void doScript(final String str) {
        this.f15936a = new AbstractC5775a(getWebViewFragment()) { // from class: com.gen.mh.webapp_extensions.views.CustomerView.4
            @Override // com.gen.p172mh.webapps.server.p181a.AbstractC5788b
            public void afterExecute(File file) {
            }

            @Override // com.gen.p172mh.webapps.server.p181a.AbstractC5788b
            public void beforeExecute(File file) {
            }

            @Override // com.gen.p172mh.webapps.server.p181a.AbstractC5788b
            public void onReady(C4580V8 v8) {
                try {
                    v8.executeScript(str);
                } catch (V8RuntimeException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.gen.p172mh.webapps.server.p181a.AbstractC5775a, com.gen.p172mh.webapps.server.p181a.AbstractC5788b
            public void onInit() {
                super.onInit();
                Object obj = new Object() { // from class: com.gen.mh.webapp_extensions.views.CustomerView.4.1
                };
                V8Object v8Object = new V8Object(this.runtime);
                this.runtime.add("document", v8Object);
                v8Object.registerJavaMethod(obj, "getElementById", "getElementById", new Class[]{String.class});
                this.runtime.executeObjectScript(CustomerView.this.f15937b);
            }
        };
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onDestroy() {
        super.onDestroy();
        Logger.m51441i("onDestroy");
        removeAllViews();
    }
}
