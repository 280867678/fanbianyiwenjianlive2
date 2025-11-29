package com.gen.mh.webapp_extensions.unity;

import android.app.Activity;
import android.content.Context;
import android.widget.LinearLayout.LayoutParams;
import com.gen.mh.webapp_extensions.utils.DeviceUtils;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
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
import org.json.JSONException;
import org.json.JSONObject;

public class Canvas extends Unity {
    static float devicePixelRatio;
    static GCanvasModule module = new GCanvasModule();
    Method bindImageTexture = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            List list = (List) objArr[0];
            String str = "Input Param Error";
            String str2 = "error";
            if (list.size() >= 1) {
                if (list.get(0) instanceof List) {
                    list = (List) list.get(0);
                    if (list.size() == 2) {
                        if (list.get(0) instanceof String) {
                            Object obj = list.get(1);
                            int parseInt = obj instanceof String ? Integer.parseInt((String) obj) : obj instanceof Number ? ((Number) obj).intValue() : 0;
                            Canvas.module.impl.bindImageTexture(Canvas.this.getId(), (String) list.get(0), parseInt, new -$$Lambda$Canvas$5$0VWGs1aQVwgB-isim1A8Y5KzMyk(methodCallback));
                            return;
                        }
                    }
                    objArr = new HashMap();
                    objArr.put(str2, str);
                    methodCallback.run(objArr);
                    return;
                }
            }
            objArr = new HashMap();
            objArr.put(str2, str);
            methodCallback.run(objArr);
        }

        static /* synthetic */ void lambda$call$0(MethodCallback methodCallback, Object obj) {
            Logger.i("bindImageTexture", obj.toString());
            methodCallback.run(obj);
        }
    };
    Method extendCallNative = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            methodCallback.run(null);
        }
    };
    Method getHeight = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = new StringBuilder();
            String str = "getHeight";
            objArr.append(str);
            objArr.append(Canvas.this.textureView.getHeight());
            Logger.i(str, objArr.toString());
            methodCallback.run(Integer.valueOf(Canvas.this.textureView.getHeight()));
        }
    };
    Method getImageData = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
        }
    };
    Method getWidth = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = new StringBuilder();
            String str = "getWidth";
            objArr.append(str);
            objArr.append(Canvas.this.textureView.getWidth());
            Logger.i(str, objArr.toString());
            methodCallback.run(Integer.valueOf(Canvas.this.textureView.getWidth()));
        }
    };
    public ContextType mType;
    Method measureText = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
        }
    };
    Method putImageData = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
        }
    };
    Method render = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            List list = (List) objArr[0];
            if (list.size() >= 1) {
                if (list.get(0) instanceof String) {
                    Canvas.module.impl.render(Canvas.this.getId(), (String) list.get(0));
                    methodCallback.run(null);
                    return;
                }
            }
            objArr = new HashMap();
            objArr.put("error", "Input Param Error");
            methodCallback.run(objArr);
        }
    };
    Method setContextType = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            List list = (List) objArr[0];
            if (list.size() >= 1) {
                if (list.get(0) instanceof Number) {
                    Canvas.module.impl.setContextType(Canvas.this.getId(), ((Number) list.get(0)).intValue() == null ? ContextType._2D : ContextType._3D);
                    methodCallback.run(null);
                    return;
                }
            }
            objArr = new HashMap();
            objArr.put("error", "Input Param Error");
            methodCallback.run(objArr);
        }
    };
    Method setHeight = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = ((Number) ((List) objArr[0]).get(0)).intValue();
            Logger.i("setHeight", Float.valueOf(((float) objArr) / Canvas.devicePixelRatio));
            Unity unity = Canvas.this;
            if (unity.textureView != null) {
                unity.getWebViewFragment().getActivity().runOnUiThread(new -$$Lambda$Canvas$10$0R1U_WpU0XcvRcckXQPJ65_rieI(this, objArr));
            }
            methodCallback.run(null);
        }

        public /* synthetic */ void lambda$call$0$Canvas$10(int i) {
            LayoutParams layoutParams = (LayoutParams) Canvas.this.textureView.getLayoutParams();
            layoutParams.height = i;
            Canvas.this.textureView.setLayoutParams(layoutParams);
        }
    };
    Method setWidth = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = ((Number) ((List) objArr[0]).get(0)).intValue();
            Logger.i("setWidth", Float.valueOf(((float) objArr) / Canvas.devicePixelRatio));
            Unity unity = Canvas.this;
            if (unity.textureView != null) {
                unity.getWebViewFragment().getActivity().runOnUiThread(new -$$Lambda$Canvas$11$ysh7G9LXnxJ3_4MBeQ9Ip_obGlQ(this, objArr));
            }
            methodCallback.run(null);
        }

        public /* synthetic */ void lambda$call$0$Canvas$11(int i) {
            LayoutParams layoutParams = (LayoutParams) Canvas.this.textureView.getLayoutParams();
            layoutParams.width = i;
            Canvas.this.textureView.setLayoutParams(layoutParams);
        }
    };
    Method snapshot = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
        }
    };
    Method textImage2D = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            int intValue;
            int intValue2;
            int intValue3;
            int intValue4;
            int intValue5;
            List list = (List) objArr[0];
            if (list.size() == 6) {
                intValue = ((Number) list.get(0)).intValue();
                intValue2 = ((Number) list.get(1)).intValue();
                intValue3 = ((Number) list.get(2)).intValue();
                intValue4 = ((Number) list.get(3)).intValue();
                intValue5 = ((Number) list.get(4)).intValue();
                objArr = (String) list.get(5);
            } else if (list.size() == 9) {
                intValue = ((Number) list.get(0)).intValue();
                intValue2 = ((Number) list.get(1)).intValue();
                intValue3 = ((Number) list.get(2)).intValue();
                intValue4 = ((Number) list.get(6)).intValue();
                intValue5 = ((Number) list.get(7)).intValue();
                String str = (String) list.get(8);
            } else {
                objArr = new HashMap();
                objArr.put("error", "Input Param Error");
                methodCallback.run(objArr);
                return;
            }
            Canvas.module.impl.texImage2D(Canvas.this.getId(), intValue, intValue2, intValue3, intValue4, intValue5, objArr);
            methodCallback.run(null);
        }
    };
    Method textSubImage2D = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            List list = (List) objArr[0];
            if (list.size() == 7) {
                Canvas.module.impl.texSubImage2D(Canvas.this.getId(), ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), ((Number) list.get(2)).intValue(), ((Number) list.get(3)).intValue(), ((Number) list.get(4)).intValue(), ((Number) list.get(5)).intValue(), (String) list.get(6));
                methodCallback.run(null);
                return;
            }
            objArr = new HashMap();
            objArr.put("error", "Input Param Error");
            methodCallback.run(objArr);
        }
    };
    GTextureView textureView;

    private static class GCanvasModule extends Plugin {
        GCanvasModuleImpl impl = new GCanvasModuleImpl(this);
        public Map<String, Canvas> mComponentMap = new HashMap();

        public void process(String str, PluginCallback pluginCallback) {
        }

        protected GCanvasModule() {
            super("canvas.unity");
            this.impl.setImageLoader(new GCanvasFrescoImageLoader());
        }

        public Context getContext() {
            return getWebViewFragment().getContext();
        }
    }

    public static class GCanvasModuleImpl extends AbsGBridgeModule<Canvas$JSCallback> {
        WAEJSCallbackDataFactory mFactory = new WAEJSCallbackDataFactory();
        WeakReference<GCanvasModule> mOutRef;

        public GCanvasModuleImpl(GCanvasModule gCanvasModule) {
            this.mOutRef = new WeakReference(gCanvasModule);
            GCanvasJNI.setFontFamilies();
        }

        public Context getContext() {
            GCanvasModule gCanvasModule = (GCanvasModule) this.mOutRef.get();
            if (gCanvasModule == null) {
                return null;
            }
            return gCanvasModule.getContext();
        }

        protected void invokeCallback(Canvas$JSCallback canvas$JSCallback, Object obj) {
            if (canvas$JSCallback == null) {
                return;
            }
            if (obj instanceof WAEJSCallbackMap) {
                canvas$JSCallback.invoke(((WAEJSCallbackMap) obj).getMap());
            } else if (obj instanceof WAEJSCallbackArray) {
                canvas$JSCallback.invoke(((WAEJSCallbackArray) obj).getArray());
            }
        }

        protected IJSCallbackDataFactory getDataFactory() {
            return this.mFactory;
        }

        public String enable(JSONObject jSONObject) {
            GCanvasModule gCanvasModule = (GCanvasModule) this.mOutRef.get();
            if (gCanvasModule == null) {
                return Boolean.FALSE.toString();
            }
            try {
                if (gCanvasModule.mComponentMap.containsKey(jSONObject.getString("componentId")) != null) {
                    return Boolean.TRUE.toString();
                }
                return Boolean.FALSE.toString();
            } catch (JSONObject jSONObject2) {
                jSONObject2.printStackTrace();
                return Boolean.TRUE.toString();
            }
        }

        public void setContextType(String str, ContextType contextType) {
            GCanvasModule gCanvasModule = (GCanvasModule) this.mOutRef.get();
            if (gCanvasModule != null) {
                int width = ((Activity) getContext()).getWindowManager().getDefaultDisplay().getWidth();
                String str2 = AbsGBridgeModule.TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("enable width ");
                stringBuilder.append(width);
                Logger.d(str2, stringBuilder.toString());
                String str3 = AbsGBridgeModule.TAG;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("enable devicePixelRatio ");
                stringBuilder2.append(Canvas.devicePixelRatio);
                Logger.d(str3, stringBuilder2.toString());
                GCanvasJNI.setWrapperHiQuality(str, true);
                GCanvasJNI.setWrapperDevicePixelRatio(str, (double) Canvas.devicePixelRatio);
                GCanvasJNI.setWrapperContextType(str, contextType.value());
                if (GCanvasJNI.sendEvent(str)) {
                    GLog.d("start to send event in module.");
                    Canvas canvas = (Canvas) gCanvasModule.mComponentMap.get(str);
                    if (canvas != null) {
                        canvas.sendEvent();
                    }
                }
                Canvas canvas2 = (Canvas) gCanvasModule.mComponentMap.get(str);
                if (canvas2 != null) {
                    canvas2.mType = contextType;
                }
            }
        }

        public void setDevicePixelRatio(String str, double d) {
            Canvas canvas = (Canvas) Canvas.module.mComponentMap.get(str);
            if (canvas == null) {
                d = AbsGBridgeModule.TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("can not find canvas with id ===> ");
                stringBuilder.append(str);
                Logger.w(d, stringBuilder.toString());
                return;
            }
            GCanvasJNI.setDevicePixelRatio(canvas.getTextureView().getCanvasKey(), d);
        }

        public void render(String str, String str2) {
            Canvas canvas = (Canvas) Canvas.module.mComponentMap.get(str);
            if (canvas == null) {
                str2 = AbsGBridgeModule.TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("can not find canvas with id ===> ");
                stringBuilder.append(str);
                Logger.w(str2, stringBuilder.toString());
                return;
            }
            GCanvasJNI.render(canvas.getTextureView().getCanvasKey(), str2);
        }
    }

    private void sendEvent() {
    }

    public Canvas() {
        registerMethod("setContextType", this.setContextType);
        registerMethod("render", this.render);
        registerMethod("textImage2D", this.textImage2D);
        registerMethod("textSubImage2D", this.textSubImage2D);
        registerMethod("bindImageTexture", this.bindImageTexture);
        registerMethod("extendCallNative", this.extendCallNative);
        registerMethod("snapshot", this.snapshot);
        registerMethod("getImageData", this.getImageData);
        registerMethod("putImageData", this.putImageData);
        registerMethod("setHeight", this.setHeight);
        registerMethod("getHeight", this.getHeight);
        registerMethod("setWidth", this.setWidth);
        registerMethod("getWidth", this.getWidth);
        registerMethod("measureText", this.measureText);
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        if (getWebViewFragment().findPlugin("canvas.unity") == null) {
            getWebViewFragment().registerPlugin(module);
            devicePixelRatio = DeviceUtils.dpToPixel(getWebViewFragment().getContext(), 1.0f);
        }
        module.mComponentMap.put(getId(), this);
        this.textureView = new GTextureView(getWebViewFragment().getContext(), getId());
        this.textureView.setLayoutParams(new LayoutParams(-1, -1));
        JSONObject jSONObject = new JSONObject();
        if (obj != null && (obj instanceof Map)) {
            try {
                Map map = (Map) obj;
                for (String str : map.keySet()) {
                    try {
                        jSONObject.put(str, map.get(str));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            } catch (Object obj2) {
                obj2.printStackTrace();
            }
        }
        try {
            jSONObject.put("componentId", getId());
        } catch (Object obj22) {
            obj22.printStackTrace();
        }
        getWebViewFragment().getActivity().runOnUiThread(new -$$Lambda$Canvas$JhgQaLksRyLYT1dcbFsH-BCK63M(this, jSONObject));
    }

    public /* synthetic */ void lambda$onInitialize$1$Canvas(JSONObject jSONObject) {
        getWebViewFragment().getWebParentContainer().removeView(getWebViewFragment().provideView());
        Logger.i("childCount", Integer.valueOf(getWebViewFragment().getWebParentContainer().getChildCount()));
        if (getWebViewFragment().getWebParentContainer().getChildCount() == 0) {
            getWebViewFragment().getWebParentContainer().addView(this.textureView);
            this.textureView.setBackgroundColor("#ffc933");
        }
        getWebViewFragment().loadComplete(2);
        this.textureView.setVisibility(0);
        module.impl.enable(jSONObject);
    }

    private GTextureView getTextureView() {
        return this.textureView;
    }

    public void unload() {
        super.unload();
        module.mComponentMap.remove(getId());
    }
}
