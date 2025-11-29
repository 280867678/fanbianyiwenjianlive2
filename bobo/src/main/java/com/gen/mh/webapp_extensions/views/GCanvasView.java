package com.gen.mh.webapp_extensions.views;

import android.app.Activity;
import android.content.Context;
import android.widget.RelativeLayout;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.NativeMethod;
import com.gen.mh.webapps.pugins.NativeViewPlugin;
import com.taobao.gcanvas.GCanvasJNI;
import com.taobao.gcanvas.adapters.img.impl.fresco.GCanvasFrescoImageLoader;
import com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackArray;
import com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackDataFactory;
import com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackMap;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackDataFactory;
import com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule;
import com.taobao.gcanvas.bridges.spec.module.IGBridgeModule;
import com.taobao.gcanvas.surface.GTextureView;
import com.taobao.gcanvas.util.GLog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class GCanvasView extends NativeViewPlugin.NativeView {
    static final String PLUGIN_NAME = "canvas.module";
    static GCanvasModule module = new GCanvasModule();
    NativeViewPlugin.NativeView.MethodHandler bindImageTexture = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.mh.webapp_extensions.views.GCanvasView.AnonymousClass4 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, final NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() < 1 || !(list.get(0) instanceof List)) {
                HashMap hashMap = new HashMap();
                hashMap.put("error", "Input Param Error");
                methodCallback.run(hashMap);
                return;
            }
            List list2 = (List) list.get(0);
            if (list2.size() != 2 || !(list2.get(0) instanceof String)) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("error", "Input Param Error");
                methodCallback.run(hashMap2);
                return;
            }
            Object obj = list2.get(1);
            GCanvasView.module.impl.bindImageTexture(GCanvasView.this.getHandlerID(), (String) list2.get(0), obj instanceof String ? Integer.parseInt((String) obj) : obj instanceof Number ? ((Number) obj).intValue() : 0, new JSCallback() {
                /* class com.gen.mh.webapp_extensions.views.GCanvasView.AnonymousClass4.AnonymousClass1 */

                @Override // com.gen.mh.webapp_extensions.views.GCanvasView.JSCallback
                public void invoke(Object obj) {
                    methodCallback.run(obj);
                }
            });
        }
    };
    IGBridgeModule.ContextType mType;
    NativeViewPlugin.NativeView.MethodHandler render = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.mh.webapp_extensions.views.GCanvasView.AnonymousClass3 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() < 1 || !(list.get(0) instanceof String)) {
                HashMap hashMap = new HashMap();
                hashMap.put("error", "Input Param Error");
                methodCallback.run(hashMap);
                return;
            }
            GCanvasView.module.impl.render(GCanvasView.this.getHandlerID(), (String) list.get(0));
            methodCallback.run(null);
        }
    };
    NativeViewPlugin.NativeView.MethodHandler setContextType = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.mh.webapp_extensions.views.GCanvasView.AnonymousClass2 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() < 1 || !(list.get(0) instanceof Number)) {
                HashMap hashMap = new HashMap();
                hashMap.put("error", "Input Param Error");
                methodCallback.run(hashMap);
                return;
            }
            GCanvasView.module.impl.setContextType(GCanvasView.this.getHandlerID(), ((Number) list.get(0)).intValue() == 0 ? IGBridgeModule.ContextType._2D : IGBridgeModule.ContextType._3D);
            methodCallback.run(null);
        }
    };
    NativeViewPlugin.NativeView.MethodHandler texImage2D = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.mh.webapp_extensions.views.GCanvasView.AnonymousClass5 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            int intValue;
            int intValue2;
            int intValue3;
            int intValue4;
            int intValue5;
            String str;
            if (list.size() == 6) {
                intValue = ((Number) list.get(0)).intValue();
                intValue2 = ((Number) list.get(1)).intValue();
                intValue3 = ((Number) list.get(2)).intValue();
                intValue4 = ((Number) list.get(3)).intValue();
                intValue5 = ((Number) list.get(4)).intValue();
                str = (String) list.get(5);
            } else if (list.size() == 9) {
                intValue = ((Number) list.get(0)).intValue();
                intValue2 = ((Number) list.get(1)).intValue();
                intValue3 = ((Number) list.get(2)).intValue();
                intValue4 = ((Number) list.get(6)).intValue();
                intValue5 = ((Number) list.get(7)).intValue();
                str = (String) list.get(8);
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("error", "Input Param Error");
                methodCallback.run(hashMap);
                return;
            }
            GCanvasView.module.impl.texImage2D(GCanvasView.this.getHandlerID(), intValue, intValue2, intValue3, intValue4, intValue5, str);
            methodCallback.run(null);
        }
    };
    NativeViewPlugin.NativeView.MethodHandler texSubImage2D = new NativeViewPlugin.NativeView.MethodHandler() {
        /* class com.gen.mh.webapp_extensions.views.GCanvasView.AnonymousClass6 */

        @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() == 7) {
                GCanvasView.module.impl.texSubImage2D(GCanvasView.this.getHandlerID(), ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), ((Number) list.get(2)).intValue(), ((Number) list.get(3)).intValue(), ((Number) list.get(4)).intValue(), ((Number) list.get(5)).intValue(), (String) list.get(6));
                methodCallback.run(null);
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("error", "Input Param Error");
            methodCallback.run(hashMap);
        }
    };
    GTextureView textureView;

    /* access modifiers changed from: private */
    public interface JSCallback {
        void invoke(Object obj);
    }

    public void sendEvent() {
    }

    /* access modifiers changed from: private */
    public static class GCanvasModule extends Plugin {
        GCanvasModuleImpl impl = new GCanvasModuleImpl(this);
        public Map<String, GCanvasView> mComponentMap = new HashMap();

        @Override // com.gen.mh.webapps.Plugin
        public void process(String str, Plugin.PluginCallback pluginCallback) {
        }

        protected GCanvasModule() {
            super(GCanvasView.PLUGIN_NAME);
            this.impl.setImageLoader(new GCanvasFrescoImageLoader());
        }

        public Context getContext() {
            return getWebViewFragment().getContext();
        }
    }

    private static class GCanvasModuleImpl extends AbsGBridgeModule<JSCallback> {
        WAEJSCallbackDataFactory mFactory = new WAEJSCallbackDataFactory();
        WeakReference<GCanvasModule> mOutRef;

        public GCanvasModuleImpl(GCanvasModule gCanvasModule) {
            this.mOutRef = new WeakReference<>(gCanvasModule);
            GCanvasJNI.setFontFamilies();
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        public String enable(JSONObject jSONObject) {
            GCanvasModule gCanvasModule = this.mOutRef.get();
            if (gCanvasModule == null) {
                return Boolean.FALSE.toString();
            }
            try {
                if (gCanvasModule.mComponentMap.containsKey(jSONObject.getString("componentId"))) {
                    return Boolean.TRUE.toString();
                }
                return Boolean.FALSE.toString();
            } catch (JSONException unused) {
                return Boolean.FALSE.toString();
            }
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        public void setContextType(String str, IGBridgeModule.ContextType contextType) {
            GCanvasModule gCanvasModule = this.mOutRef.get();
            if (gCanvasModule != null) {
                int width = ((Activity) getContext()).getWindowManager().getDefaultDisplay().getWidth();
                double d = (double) width;
                Double.isNaN(d);
                double d2 = d / 750.0d;
                String str2 = TAG;
                GLog.d(str2, "enable width " + width);
                String str3 = TAG;
                GLog.d(str3, "enable devicePixelRatio " + d2);
                GCanvasJNI.setWrapperHiQuality(str, true);
                GCanvasJNI.setWrapperDevicePixelRatio(str, d2);
                GCanvasJNI.setWrapperContextType(str, contextType.value());
                if (GCanvasJNI.sendEvent(str)) {
                    GLog.d("start to send event in module.");
                    GCanvasView gCanvasView = gCanvasModule.mComponentMap.get(str);
                    if (gCanvasView != null) {
                        gCanvasView.sendEvent();
                    }
                }
                GCanvasView gCanvasView2 = gCanvasModule.mComponentMap.get(str);
                if (gCanvasView2 != null) {
                    gCanvasView2.mType = contextType;
                }
            }
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        public void setDevicePixelRatio(String str, double d) {
            GCanvasView gCanvasView = GCanvasView.module.mComponentMap.get(str);
            if (gCanvasView == null) {
                String str2 = TAG;
                GLog.e(str2, "can not find canvas with id ===> " + str);
                return;
            }
            GCanvasJNI.setDevicePixelRatio(gCanvasView.getTextureView().getCanvasKey(), d);
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        public void render(String str, String str2) {
            GCanvasView gCanvasView = GCanvasView.module.mComponentMap.get(str);
            if (gCanvasView == null) {
                String str3 = TAG;
                GLog.e(str3, "can not find canvas with id ===> " + str);
                return;
            }
            GCanvasJNI.render(gCanvasView.getTextureView().getCanvasKey(), str2);
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule
        public Context getContext() {
            GCanvasModule gCanvasModule = this.mOutRef.get();
            if (gCanvasModule == null) {
                return null;
            }
            return gCanvasModule.getContext();
        }

        /* access modifiers changed from: protected */
        public void invokeCallback(JSCallback jSCallback, Object obj) {
            if (jSCallback == null) {
                return;
            }
            if (obj instanceof WAEJSCallbackMap) {
                jSCallback.invoke(((WAEJSCallbackMap) obj).getMap());
            } else if (obj instanceof WAEJSCallbackArray) {
                jSCallback.invoke(((WAEJSCallbackArray) obj).getArray());
            }
        }

        /* access modifiers changed from: protected */
        @Override // com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule
        public IJSCallbackDataFactory getDataFactory() {
            return this.mFactory;
        }
    }

    @NativeMethod("preloadImage")
    public static void preloadImage(List list, final NativeViewPlugin.NativeView.MethodCallback methodCallback) {
        if (list.size() != 1 || !(list.get(0) instanceof List)) {
            HashMap hashMap = new HashMap();
            hashMap.put("error", "Input Param Error");
            methodCallback.run(hashMap);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (Object obj : (List) list.get(0)) {
            jSONArray.put(obj);
        }
        module.impl.preLoadImage(jSONArray, new JSCallback() {
            /* class com.gen.mh.webapp_extensions.views.GCanvasView.AnonymousClass1 */

            @Override // com.gen.mh.webapp_extensions.views.GCanvasView.JSCallback
            public void invoke(Object obj) {
                methodCallback.run(obj);
            }
        });
    }

    public GTextureView getTextureView() {
        return this.textureView;
    }

    public GCanvasView(Context context) {
        super(context);
        registerMethod("setContextType", this.setContextType);
        registerMethod("render", this.render);
        registerMethod("bindImageTexture", this.bindImageTexture);
        registerMethod("texImage2D", this.texImage2D);
        registerMethod("texSubImage2D", this.texSubImage2D);
    }

    @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        if (getWebViewFragment().findPlugin(PLUGIN_NAME) == null) {
            getWebViewFragment().registerPlugin(module);
        }
        module.mComponentMap.put(getHandlerID(), this);
        this.textureView = new GTextureView(getContext(), getHandlerID());
        this.textureView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.textureView);
        JSONObject jSONObject = new JSONObject();
        if (obj != null) {
            Map map = (Map) obj;
            for (String str : map.keySet()) {
                try {
                    jSONObject.put(str, map.get(str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        module.impl.enable(jSONObject);
    }

    @Override // com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onDestroy() {
        super.onDestroy();
        module.mComponentMap.remove(getHandlerID());
    }
}
