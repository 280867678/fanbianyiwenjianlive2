package com.gen.mh.webapp_extensions.views;

import android.app.Activity;
import android.content.Context;
import android.widget.RelativeLayout.LayoutParams;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.NativeMethod;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodCallback;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodHandler;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.taobao.gcanvas.GCanvasJNI;
import com.taobao.gcanvas.adapters.img.impl.fresco.GCanvasFrescoImageLoader;
import com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackArray;
import com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackDataFactory;
import com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackMap;
import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackDataFactory;
import com.taobao.gcanvas.bridges.spec.module.AbsGBridgeModule;
import com.taobao.gcanvas.bridges.spec.module.IGBridgeModule.ContextType;
import com.taobao.gcanvas.surface.GTextureView;
import com.taobao.gcanvas.util.GLog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class GCanvasView extends NativeView {
    static final String PLUGIN_NAME = "canvas.module";
    static GCanvasModule module = new GCanvasModule();
    NativeViewPlugin$NativeView$MethodHandler bindImageTexture = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, final NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            String str = "Input Param Error";
            String str2 = "error";
            if (list.size() >= 1) {
                if (list.get(0) instanceof List) {
                    list = (List) list.get(0);
                    if (list.size() == 2) {
                        if (list.get(0) instanceof String) {
                            Object obj = list.get(1);
                            int parseInt = obj instanceof String ? Integer.parseInt((String) obj) : obj instanceof Number ? ((Number) obj).intValue() : 0;
                            GCanvasView.module.impl.bindImageTexture(GCanvasView.this.getHandlerID(), (String) list.get(0), parseInt, new GCanvasView$JSCallback() {
                                public void invoke(Object obj) {
                                    nativeViewPlugin$NativeView$MethodCallback.run(obj);
                                }
                            });
                            return;
                        }
                    }
                    list = new HashMap();
                    list.put(str2, str);
                    nativeViewPlugin$NativeView$MethodCallback.run(list);
                    return;
                }
            }
            list = new HashMap();
            list.put(str2, str);
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    ContextType mType;
    NativeViewPlugin$NativeView$MethodHandler render = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (list.size() >= 1) {
                if (list.get(0) instanceof String) {
                    GCanvasView.module.impl.render(GCanvasView.this.getHandlerID(), (String) list.get(0));
                    nativeViewPlugin$NativeView$MethodCallback.run(null);
                    return;
                }
            }
            list = new HashMap();
            list.put("error", "Input Param Error");
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    NativeViewPlugin$NativeView$MethodHandler setContextType = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (list.size() >= 1) {
                if (list.get(0) instanceof Number) {
                    GCanvasView.module.impl.setContextType(GCanvasView.this.getHandlerID(), ((Number) list.get(0)).intValue() == null ? ContextType._2D : ContextType._3D);
                    nativeViewPlugin$NativeView$MethodCallback.run(null);
                    return;
                }
            }
            list = new HashMap();
            list.put("error", "Input Param Error");
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    NativeViewPlugin$NativeView$MethodHandler texImage2D = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            int intValue;
            int intValue2;
            int intValue3;
            int intValue4;
            int intValue5;
            if (list.size() == 6) {
                intValue = ((Number) list.get(0)).intValue();
                intValue2 = ((Number) list.get(1)).intValue();
                intValue3 = ((Number) list.get(2)).intValue();
                intValue4 = ((Number) list.get(3)).intValue();
                intValue5 = ((Number) list.get(4)).intValue();
                list = (String) list.get(5);
            } else if (list.size() == 9) {
                intValue = ((Number) list.get(0)).intValue();
                intValue2 = ((Number) list.get(1)).intValue();
                intValue3 = ((Number) list.get(2)).intValue();
                intValue4 = ((Number) list.get(6)).intValue();
                intValue5 = ((Number) list.get(7)).intValue();
                String str = (String) list.get(8);
            } else {
                list = new HashMap();
                list.put("error", "Input Param Error");
                nativeViewPlugin$NativeView$MethodCallback.run(list);
                return;
            }
            GCanvasView.module.impl.texImage2D(GCanvasView.this.getHandlerID(), intValue, intValue2, intValue3, intValue4, intValue5, list);
            nativeViewPlugin$NativeView$MethodCallback.run(null);
        }
    };
    NativeViewPlugin$NativeView$MethodHandler texSubImage2D = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (list.size() == 7) {
                GCanvasView.module.impl.texSubImage2D(GCanvasView.this.getHandlerID(), ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), ((Number) list.get(2)).intValue(), ((Number) list.get(3)).intValue(), ((Number) list.get(4)).intValue(), ((Number) list.get(5)).intValue(), (String) list.get(6));
                nativeViewPlugin$NativeView$MethodCallback.run(null);
                return;
            }
            list = new HashMap();
            list.put("error", "Input Param Error");
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    GTextureView textureView;

    private static class GCanvasModule extends Plugin {
        GCanvasModuleImpl impl = new GCanvasModuleImpl(this);
        public Map<String, GCanvasView> mComponentMap = new HashMap();

        public void process(String str, PluginCallback pluginCallback) {
        }

        protected GCanvasModule() {
            super(GCanvasView.PLUGIN_NAME);
            this.impl.setImageLoader(new GCanvasFrescoImageLoader());
        }

        public Context getContext() {
            return getWebViewFragment().getContext();
        }
    }

    private static class GCanvasModuleImpl extends AbsGBridgeModule<GCanvasView$JSCallback> {
        WAEJSCallbackDataFactory mFactory = new WAEJSCallbackDataFactory();
        WeakReference<GCanvasModule> mOutRef;

        public GCanvasModuleImpl(GCanvasModule gCanvasModule) {
            this.mOutRef = new WeakReference(gCanvasModule);
            GCanvasJNI.setFontFamilies();
        }

        public java.lang.String enable(org.json.JSONObject r3) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r2 = this;
            r0 = r2.mOutRef;
            r0 = r0.get();
            r0 = (com.gen.mh.webapp_extensions.views.GCanvasView.GCanvasModule) r0;
            if (r0 != 0) goto L_0x0011;
        L_0x000a:
            r3 = java.lang.Boolean.FALSE;
            r3 = r3.toString();
            return r3;
        L_0x0011:
            r1 = "componentId";	 Catch:{ JSONException -> 0x002d }
            r3 = r3.getString(r1);	 Catch:{ JSONException -> 0x002d }
            r0 = r0.mComponentMap;	 Catch:{ JSONException -> 0x002d }
            r3 = r0.containsKey(r3);	 Catch:{ JSONException -> 0x002d }
            if (r3 == 0) goto L_0x0026;	 Catch:{ JSONException -> 0x002d }
        L_0x001f:
            r3 = java.lang.Boolean.TRUE;	 Catch:{ JSONException -> 0x002d }
            r3 = r3.toString();	 Catch:{ JSONException -> 0x002d }
            return r3;	 Catch:{ JSONException -> 0x002d }
        L_0x0026:
            r3 = java.lang.Boolean.FALSE;	 Catch:{ JSONException -> 0x002d }
            r3 = r3.toString();	 Catch:{ JSONException -> 0x002d }
            return r3;
        L_0x002d:
            r3 = java.lang.Boolean.FALSE;
            r3 = r3.toString();
            return r3;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.views.GCanvasView.GCanvasModuleImpl.enable(org.json.JSONObject):java.lang.String");
        }

        public void setContextType(String str, ContextType contextType) {
            GCanvasModule gCanvasModule = (GCanvasModule) this.mOutRef.get();
            if (gCanvasModule != null) {
                int width = ((Activity) getContext()).getWindowManager().getDefaultDisplay().getWidth();
                double d = (double) width;
                Double.isNaN(d);
                d /= 750.0d;
                String str2 = AbsGBridgeModule.TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("enable width ");
                stringBuilder.append(width);
                GLog.d(str2, stringBuilder.toString());
                String str3 = AbsGBridgeModule.TAG;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("enable devicePixelRatio ");
                stringBuilder2.append(d);
                GLog.d(str3, stringBuilder2.toString());
                GCanvasJNI.setWrapperHiQuality(str, true);
                GCanvasJNI.setWrapperDevicePixelRatio(str, d);
                GCanvasJNI.setWrapperContextType(str, contextType.value());
                if (GCanvasJNI.sendEvent(str)) {
                    GLog.d("start to send event in module.");
                    GCanvasView gCanvasView = (GCanvasView) gCanvasModule.mComponentMap.get(str);
                    if (gCanvasView != null) {
                        gCanvasView.sendEvent();
                    }
                }
                GCanvasView gCanvasView2 = (GCanvasView) gCanvasModule.mComponentMap.get(str);
                if (gCanvasView2 != null) {
                    gCanvasView2.mType = contextType;
                }
            }
        }

        public void setDevicePixelRatio(String str, double d) {
            GCanvasView gCanvasView = (GCanvasView) GCanvasView.module.mComponentMap.get(str);
            if (gCanvasView == null) {
                d = AbsGBridgeModule.TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("can not find canvas with id ===> ");
                stringBuilder.append(str);
                GLog.e(d, stringBuilder.toString());
                return;
            }
            GCanvasJNI.setDevicePixelRatio(gCanvasView.getTextureView().getCanvasKey(), d);
        }

        public void render(String str, String str2) {
            GCanvasView gCanvasView = (GCanvasView) GCanvasView.module.mComponentMap.get(str);
            if (gCanvasView == null) {
                str2 = AbsGBridgeModule.TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("can not find canvas with id ===> ");
                stringBuilder.append(str);
                GLog.e(str2, stringBuilder.toString());
                return;
            }
            GCanvasJNI.render(gCanvasView.getTextureView().getCanvasKey(), str2);
        }

        public Context getContext() {
            GCanvasModule gCanvasModule = (GCanvasModule) this.mOutRef.get();
            if (gCanvasModule == null) {
                return null;
            }
            return gCanvasModule.getContext();
        }

        protected void invokeCallback(GCanvasView$JSCallback gCanvasView$JSCallback, Object obj) {
            if (gCanvasView$JSCallback == null) {
                return;
            }
            if (obj instanceof WAEJSCallbackMap) {
                gCanvasView$JSCallback.invoke(((WAEJSCallbackMap) obj).getMap());
            } else if (obj instanceof WAEJSCallbackArray) {
                gCanvasView$JSCallback.invoke(((WAEJSCallbackArray) obj).getArray());
            }
        }

        protected IJSCallbackDataFactory getDataFactory() {
            return this.mFactory;
        }
    }

    public void sendEvent() {
    }

    @NativeMethod("preloadImage")
    public static void preloadImage(List list, final NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        if (list.size() == 1) {
            if (list.get(0) instanceof List) {
                List<Object> list2 = (List) list.get(0);
                JSONArray jSONArray = new JSONArray();
                for (Object put : list2) {
                    jSONArray.put(put);
                }
                module.impl.preLoadImage(jSONArray, new GCanvasView$JSCallback() {
                    public void invoke(Object obj) {
                        nativeViewPlugin$NativeView$MethodCallback.run(obj);
                    }
                });
                return;
            }
        }
        list = new HashMap();
        list.put("error", "Input Param Error");
        nativeViewPlugin$NativeView$MethodCallback.run(list);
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

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        if (getWebViewFragment().findPlugin(PLUGIN_NAME) == null) {
            getWebViewFragment().registerPlugin(module);
        }
        module.mComponentMap.put(getHandlerID(), this);
        this.textureView = new GTextureView(getContext(), getHandlerID());
        this.textureView.setLayoutParams(new LayoutParams(-1, -1));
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

    public void onDestroy() {
        super.onDestroy();
        module.mComponentMap.remove(getHandlerID());
    }
}
