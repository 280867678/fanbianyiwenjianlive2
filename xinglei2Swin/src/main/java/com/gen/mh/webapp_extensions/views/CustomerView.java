package com.gen.mh.webapp_extensions.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.widget.RelativeLayout.LayoutParams;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;
import com.gen.mh.webapp_extensions.utils.Tool;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.gen.mh.webapps.server.runtime.V8BaseRuntime;
import com.gen.mh.webapps.utils.Logger;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.cli.HelpFormatter;
import org.dom4j.Attribute;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;

public class CustomerView extends NativeView {
    String function = "function _createNativeView(object) {\n    object._callbacks = {};\n    object.emit = function(name) {\n        var args = [];\n        for (var  i = 1, t = arguments.length; i < t; ++i) {\n            args.push(arguments[i]);\n        }\n        var fn = this['on'+name];\n        var res = null;\n        if (typeof fn === 'function') {\n            res = fn.apply(this, args);\n        }\n        var cbs = this._callbacks[name];\n        if (cbs) {\n            console.log('on'+name);\n            for (var i = 0, t = cbs.length; i < t; ++i) {\n                try {\n                    var r = cbs[i].apply(this, args);\n                    if (!res) res = r;\n                }catch (e) {\n                    console.error(e);\n                }\n            }\n        }\n        return res;\n    };\n    object.on = function(name, fn) {\n        var cbs = this._callbacks[name];\n        if (!cbs) {\n            cbs = this._callbacks[name] = [];\n        }\n        cbs.push(fn);\n    };\n    object.off = function(name, fn) {\n        var cbs = this._callbacks[name];\n        if (cbs) {\n            var idx = cbs.indexOf(fn);\n            if (idx >= 0) {\n                cbs.splice(idx, 1);\n                if (cbs.length == 0) {\n                    delete this._callbacks[name];\n                }\n            }\n        }\n    }\n    return object;\n}\n";
    public Map<String, Object> methods = new HashMap();
    V8BaseRuntime v8BaseRuntime;
    public Map<String, NativeView> viewMap = new HashMap();

    private String getDataFromPath(String str) {
        return "";
    }

    public CustomerView(Context context) {
        super(context);
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        Map map = (Map) obj;
        String str = (String) map.get("path");
        if (str == null) {
            str = (String) map.get(TtmlNode.TAG_LAYOUT);
        } else {
            str = getDataFromPath(str);
        }
        Logger.i(str);
        startReadXml(str);
        str = (String) map.get("src");
        if (str == null) {
            obj = (String) map.get("script");
        } else {
            obj = getDataFromPath(str);
        }
        Logger.i(obj);
        doScript(obj);
    }

    public void startReadXml(String str) {
        try {
            readChild(this, DocumentHelper.parseText(str).getRootElement());
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    private void readChild(NativeView nativeView, Element element) {
        nativeView = readValue(nativeView, element);
        if (element.hasContent()) {
            for (Element readChild : element.elements()) {
                readChild(nativeView, readChild);
            }
        }
    }

    private NativeView readValue(NativeView nativeView, Element element) {
        NativeView nativeView2 = null;
        if (nativeView == null) {
            return null;
        }
        String replace = element.getName().replace(HelpFormatter.DEFAULT_OPT_PREFIX, ".");
        Element<Attribute> attributes = element.attributes();
        Class cls = (Class) getWebViewFragment().getNativeViewPlugin().getNativeClasses().get(replace);
        if (cls != null) {
            try {
                nativeView2 = getWebViewFragment().getNativeViewPlugin().doCreateView(cls, replace);
                nativeView2.setExecutor(new Executor() {
                    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
                        CustomerView.this.v8BaseRuntime.getHandler().post(new CustomerView$1$1(this, (Map) obj));
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
            nativeView.addView(nativeView2);
        }
        if (nativeView2 != null) {
            nativeView = new HashMap();
            for (Attribute attribute : attributes) {
                String name = attribute.getName();
                int i = -1;
                int hashCode = name.hashCode();
                if (hashCode != 3355) {
                    if (hashCode != 97692013) {
                        if (hashCode == 1587754642) {
                            if (name.equals("auto-resize")) {
                                i = 2;
                            }
                        }
                    } else if (name.equals("frame")) {
                        i = 1;
                    }
                } else if (name.equals("id")) {
                    i = 0;
                }
                if (i == 0) {
                    this.viewMap.put(attribute.getValue(), nativeView2);
                    nativeView2.setHandlerID(attribute.getValue());
                } else if (i == 1) {
                    doFrame(nativeView2, attribute.getValue());
                } else if (i != 2) {
                    nativeView.put(Tool.lineToHump('-', attribute.getName()), attribute.getValue());
                } else {
                    doAutoResize(nativeView2, attribute.getValue());
                }
            }
            nativeView2.setWebViewFragment(getWebViewFragment());
            nativeView2.onInitialize(nativeView);
        }
        return nativeView2;
    }

    private void doFrame(NativeView nativeView, String str) {
        doFrame(nativeView, str, false);
    }

    private void doFrame(NativeView nativeView, String str, boolean z) {
        String[] split = str.split(",");
        float f = getWebViewFragment().getContext().getResources().getDisplayMetrics().density;
        if (split.length >= 4) {
            Rect rect = new Rect();
            rect.left = (int) (((float) Integer.valueOf(split[0]).intValue()) * f);
            rect.top = (int) (((float) Integer.valueOf(split[1]).intValue()) * f);
            int intValue = (int) (((float) Integer.valueOf(split[2]).intValue()) * f);
            int intValue2 = (int) (((float) Integer.valueOf(split[3]).intValue()) * f);
            if (split.length >= 5) {
                rect.right = (int) (((float) Integer.valueOf(split[4]).intValue()) * f);
            }
            if (split.length == 6) {
                rect.bottom = (int) (((float) Integer.valueOf(split[5]).intValue()) * f);
            }
            LayoutParams layoutParams = (LayoutParams) nativeView.getLayoutParams();
            int i;
            if (z) {
                int i2 = layoutParams.leftMargin;
                int i3 = layoutParams.topMargin;
                int i4 = layoutParams.rightMargin;
                i = layoutParams.bottomMargin;
                int i5 = rect.left - i2;
                int i6 = rect.top - i3;
                int i7 = rect.right - i4;
                int i8 = rect.bottom - i;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                ofFloat.addUpdateListener(new CustomerView$2(this, layoutParams, i5, i2, i6, i3, i7, i4, i8, i, intValue, intValue2, nativeView));
                ofFloat.setDuration(300);
                ofFloat.start();
            } else {
                int i9 = intValue2;
                layoutParams.setMargins(rect.left, rect.top, rect.right, rect.bottom);
                i = -1;
                if (intValue == 0) {
                    intValue = -1;
                }
                layoutParams.width = intValue;
                if (i9 != 0) {
                    i = i9;
                }
                layoutParams.height = i;
                getWebViewFragment().getActivity().runOnUiThread(new CustomerView$3(this, nativeView, layoutParams));
                return;
            }
        }
        CustomerView customerView = this;
    }

    private void doAutoResize(NativeView nativeView, String str) {
        LayoutParams layoutParams = (LayoutParams) nativeView.getLayoutParams();
        if (str.contains(TtmlNode.LEFT)) {
            layoutParams.addRule(9);
        }
        if (str.contains(TtmlNode.RIGHT)) {
            layoutParams.addRule(11);
        }
        if (str.contains("top")) {
            layoutParams.addRule(10);
        }
        if (str.contains("bottom") != null) {
            layoutParams.addRule(12);
        }
        nativeView.setLayoutParams(layoutParams);
    }

    public void doScript(final String str) {
        this.v8BaseRuntime = new V8BaseRuntime(getWebViewFragment()) {
            public void afterExecute(File file) {
            }

            public void beforeExecute(File file) {
            }

            public void onReady(V8 v8) {
                try {
                    v8.executeScript(str);
                } catch (V8 v82) {
                    v82.printStackTrace();
                }
            }

            public void onInit() {
                super.onInit();
                CustomerView$4$1 customerView$4$1 = new CustomerView$4$1(this);
                V8Value v8Object = new V8Object(this.runtime);
                this.runtime.add("document", v8Object);
                String str = "getElementById";
                v8Object.registerJavaMethod(customerView$4$1, str, str, new Class[]{String.class});
                this.runtime.executeObjectScript(CustomerView.this.function);
            }
        };
    }

    public void onDestroy() {
        super.onDestroy();
        Logger.i("onDestroy");
        removeAllViews();
    }
}
