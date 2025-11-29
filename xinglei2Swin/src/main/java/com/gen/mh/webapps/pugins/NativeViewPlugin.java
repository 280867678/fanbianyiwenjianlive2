package com.gen.mh.webapps.pugins;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.RelativeLayout;
import com.alipay.sdk.packet.e;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.listener.NativeMethod;
import com.gen.mh.webapps.listener.ViewInitCallBack;
import com.gen.mh.webapps.listener.WebappLifecycleObserver;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Utils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.seamless.xhtml.XHTML.ATTR;

public class NativeViewPlugin extends Plugin {
    public static int backViewId = 15000;
    public static int viewId = 1000;
    Map<String, Map<String, Object>> instanceMethods = new HashMap();
    Map<String, Class<NativeView>> nativeClasses = new HashMap();
    int screenHeight;
    int screenWidth;
    Map<String, Map<String, Method>> staticMethods = new HashMap();

    public static class NativeView extends RelativeLayout implements WebappLifecycleObserver {
        Executor executor;
        int firstX = 0;
        int firstY = 0;
        private boolean fixed = false;
        String handlerID;
        private boolean initNeedWait = false;
        private boolean isBackGround = false;
        Map<String, NativeViewPlugin$NativeView$MethodHandler> methodHandlers = new HashMap();
        private float nativeZ = 0.0f;
        public String type;
        ViewInitCallBack viewInitCallBack;
        IWebFragmentController webViewFragment;

        public void onWebCreate() {
        }

        public void onWebDestroy() {
        }

        public void onWebPause() {
        }

        public void onWebResume() {
        }

        public String getType() {
            return this.type;
        }

        public void setType(String str) {
            this.type = str;
        }

        public boolean isInitNeedWait() {
            return this.initNeedWait;
        }

        public void setInitNeedWait(boolean z) {
            this.initNeedWait = z;
        }

        public ViewInitCallBack getViewInitCallBack() {
            return this.viewInitCallBack;
        }

        public void setViewInitCallBack(ViewInitCallBack viewInitCallBack) {
            this.viewInitCallBack = viewInitCallBack;
        }

        public boolean isBackGround() {
            return this.isBackGround;
        }

        public float getNativeZ() {
            return this.nativeZ;
        }

        public IWebFragmentController getWebViewFragment() {
            return this.webViewFragment;
        }

        @NativeMethod("setZ")
        public void setZ(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            this.nativeZ = (float) ((Number) list.get(0)).intValue();
            if (list.size() > 0 && list.get(0) != null) {
                post(new NativeViewPlugin$NativeView$1(this));
            }
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }

        @NativeMethod("hide")
        public void hide(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (list.size() > 0 && list.get(0) != null) {
                post(new NativeViewPlugin$NativeView$2(this, list));
            }
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }

        public NativeView(Context context) {
            super(context);
        }

        public Object getMethods() {
            return this.methodHandlers.keySet().toArray();
        }

        public void setX(float f) {
            super.setX(f);
            if (this.firstX == 0) {
                this.firstX = (int) f;
            }
        }

        public void setY(float f) {
            super.setY(f);
            if (this.firstY == 0) {
                this.firstY = (int) f;
            }
        }

        public void setFixed(boolean z) {
            this.fixed = z;
        }

        public void setXY(int i, int i2) {
            setX((float) i);
            setY((float) i2);
        }

        public void onWebScrollerChange(int i, int i2) {
            if (!this.fixed) {
                if (i2 > 0) {
                    setY((float) (this.firstY - i2));
                }
                if (i > 0) {
                    setX((float) (this.firstX - i2));
                }
            }
        }

        public void setExecutor(Executor executor) {
            this.executor = executor;
        }

        public String getHandlerID() {
            return this.handlerID;
        }

        public void registerMethod(String str, NativeViewPlugin$NativeView$MethodHandler nativeViewPlugin$NativeView$MethodHandler) {
            if (nativeViewPlugin$NativeView$MethodHandler != null) {
                this.methodHandlers.put(str, nativeViewPlugin$NativeView$MethodHandler);
            }
        }

        public void onInitialize(Object obj) {
            if (obj != null) {
                Map map = (Map) obj;
                String str = "is_background";
                this.isBackGround = map.get(str) != null ? ((Boolean) map.get(str)).booleanValue() : null;
            }
            getWebViewFragment().getWebappLifecycleSubject().add(this);
        }

        public void onDestroy() {
            getWebViewFragment().getWebappLifecycleSubject().remove(this);
        }

        public void sendEvent(Object obj, JSResponseListener jSResponseListener) {
            String str = this.handlerID;
            if (str != null && this.webViewFragment != null) {
                this.executor.executeEvent(str, obj, jSResponseListener);
            }
        }

        public void setHandlerID(String str) {
            this.handlerID = str;
        }

        public void actionInvoke(String str, List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (this.methodHandlers.containsKey(str)) {
                ((NativeViewPlugin$NativeView$MethodHandler) this.methodHandlers.get(str)).run(list, nativeViewPlugin$NativeView$MethodCallback);
            }
        }

        public boolean containHandler(String str) {
            return this.methodHandlers.containsKey(str);
        }

        public void setWebViewFragment(IWebFragmentController iWebFragmentController) {
            this.webViewFragment = iWebFragmentController;
        }
    }

    public Map<String, Class<NativeView>> getNativeClasses() {
        return this.nativeClasses;
    }

    public Map<String, Map<String, Method>> getStaticMethods() {
        return this.staticMethods;
    }

    public NativeViewPlugin() {
        super("native_view");
    }

    public <T extends com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView> void registerNativeView(java.lang.Class<T> r8, java.lang.String r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r7.nativeClasses;
        r0.put(r9, r8);
        r0 = r8.getMethods();
        r1 = r0.length;
        r2 = 0;
    L_0x000b:
        if (r2 >= r1) goto L_0x006b;
    L_0x000d:
        r3 = r0[r2];
        r4 = com.gen.mh.webapps.listener.NativeMethod.class;
        r4 = r3.getAnnotation(r4);
        r4 = (com.gen.mh.webapps.listener.NativeMethod) r4;
        if (r4 == 0) goto L_0x0068;
    L_0x0019:
        r5 = r3.getModifiers();
        r5 = java.lang.reflect.Modifier.isStatic(r5);
        if (r5 == 0) goto L_0x0046;
    L_0x0023:
        r5 = r7.staticMethods;
        r5 = r5.containsKey(r9);
        if (r5 == 0) goto L_0x0034;
    L_0x002b:
        r5 = r7.staticMethods;
        r5 = r5.get(r9);
        r5 = (java.util.Map) r5;
        goto L_0x003e;
    L_0x0034:
        r5 = new java.util.HashMap;
        r5.<init>();
        r6 = r7.staticMethods;
        r6.put(r9, r5);
    L_0x003e:
        r4 = r4.value();
        r5.put(r4, r3);
        goto L_0x0068;
    L_0x0046:
        r5 = r7.instanceMethods;
        r5 = r5.containsKey(r9);
        if (r5 == 0) goto L_0x0057;
    L_0x004e:
        r5 = r7.instanceMethods;
        r5 = r5.get(r9);
        r5 = (java.util.Map) r5;
        goto L_0x0061;
    L_0x0057:
        r5 = new java.util.HashMap;
        r5.<init>();
        r6 = r7.instanceMethods;
        r6.put(r9, r5);
    L_0x0061:
        r4 = r4.value();
        r5.put(r4, r3);
    L_0x0068:
        r2 = r2 + 1;
        goto L_0x000b;
    L_0x006b:
        r7.getAllNativeMethods(r8, r9);	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r8 = new java.lang.StringBuilder;	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r8.<init>();	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r0 = "instance:";	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r8.append(r0);	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r8.append(r9);	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r8 = r8.toString();	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r0 = r7.instanceMethods;	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r9 = r0.get(r9);	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r9 = (java.util.Map) r9;	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r9 = r9.keySet();	 Catch:{ NoClassDefFoundError -> 0x0093 }
        r9 = r9.toString();	 Catch:{ NoClassDefFoundError -> 0x0093 }
        com.gen.mh.webapps.utils.Logger.i(r8, r9);	 Catch:{ NoClassDefFoundError -> 0x0093 }
        goto L_0x009b;
    L_0x0093:
        r8 = "registerNative";
        r9 = "请加入播放器版本sdk";
        android.util.Log.w(r8, r9);
    L_0x009b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.pugins.NativeViewPlugin.registerNativeView(java.lang.Class, java.lang.String):void");
    }

    public void getAllNativeMethods(Class<?> cls, String str) {
        if (cls != null) {
            for (Field field : cls.getDeclaredFields()) {
                if (NativeViewPlugin$NativeView$MethodHandler.class.isAssignableFrom(field.getType())) {
                    Map map;
                    if (this.instanceMethods.containsKey(str)) {
                        map = (Map) this.instanceMethods.get(str);
                    } else {
                        map = new HashMap();
                        this.instanceMethods.put(str, map);
                    }
                    map.put(field.getName(), field);
                }
            }
            getAllNativeMethods(cls.getSuperclass(), str);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void process(java.lang.String r8, com.gen.mh.webapps.Plugin.PluginCallback r9) {
        /*
        r7 = this;
        r0 = new com.google.gson.Gson;
        r0.<init>();
        r1 = java.util.Map.class;
        r8 = r0.fromJson(r8, r1);
        r8 = (java.util.Map) r8;
        r0 = "action";
        r0 = r8.get(r0);
        r0 = (java.lang.String) r0;
        r1 = r0.hashCode();
        r2 = 0;
        r3 = 4;
        r4 = 3;
        r5 = 2;
        r6 = 1;
        switch(r1) {
            case -1352294148: goto L_0x004a;
            case -1183693704: goto L_0x0040;
            case -838846263: goto L_0x0036;
            case 955534258: goto L_0x002c;
            case 1557372922: goto L_0x0022;
            default: goto L_0x0021;
        };
    L_0x0021:
        goto L_0x0054;
    L_0x0022:
        r1 = "destroy";
        r1 = r0.equals(r1);
        if (r1 == 0) goto L_0x0054;
    L_0x002a:
        r1 = 3;
        goto L_0x0055;
    L_0x002c:
        r1 = "methods";
        r1 = r0.equals(r1);
        if (r1 == 0) goto L_0x0054;
    L_0x0034:
        r1 = 1;
        goto L_0x0055;
    L_0x0036:
        r1 = "update";
        r1 = r0.equals(r1);
        if (r1 == 0) goto L_0x0054;
    L_0x003e:
        r1 = 2;
        goto L_0x0055;
    L_0x0040:
        r1 = "invoke";
        r1 = r0.equals(r1);
        if (r1 == 0) goto L_0x0054;
    L_0x0048:
        r1 = 4;
        goto L_0x0055;
    L_0x004a:
        r1 = "create";
        r1 = r0.equals(r1);
        if (r1 == 0) goto L_0x0054;
    L_0x0052:
        r1 = 0;
        goto L_0x0055;
    L_0x0054:
        r1 = -1;
    L_0x0055:
        if (r1 == 0) goto L_0x0097;
    L_0x0057:
        if (r1 == r6) goto L_0x0093;
    L_0x0059:
        if (r1 == r5) goto L_0x008f;
    L_0x005b:
        if (r1 == r4) goto L_0x008b;
    L_0x005d:
        if (r1 == r3) goto L_0x0087;
    L_0x005f:
        r8 = new java.util.HashMap;
        r8.<init>();
        r1 = java.lang.Boolean.valueOf(r2);
        r2 = "success";
        r8.put(r2, r1);
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Unsupport action ";
        r1.append(r2);
        r1.append(r0);
        r0 = r1.toString();
        r1 = "msg";
        r8.put(r1, r0);
        r9.response(r8);
        goto L_0x009a;
    L_0x0087:
        r7.invokeAction(r8, r9);
        goto L_0x009a;
    L_0x008b:
        r7.destroyAction(r8, r9);
        goto L_0x009a;
    L_0x008f:
        r7.update(r8, r9);
        goto L_0x009a;
    L_0x0093:
        r7.methods(r8, r9);
        goto L_0x009a;
    L_0x0097:
        r7.createView(r8, r9);
    L_0x009a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.pugins.NativeViewPlugin.process(java.lang.String, com.gen.mh.webapps.Plugin$PluginCallback):void");
    }

    public void update(Map map, PluginCallback pluginCallback) {
        int intValue = ((Number) map.get("view_id")).intValue();
        HashMap hashMap = new HashMap();
        String str = "success";
        if (intValue != 0) {
            updateFrame(findViewById(intValue), (Rect) map.get("rect"), ((Boolean) map.get("animated")).booleanValue());
            hashMap.put(str, Boolean.valueOf(true));
        } else {
            hashMap.put(str, Boolean.valueOf(null));
        }
        pluginCallback.response(hashMap);
    }

    public void invokeAction(Map map, final PluginCallback pluginCallback) {
        String str = "view_id";
        boolean containsKey = map.containsKey(str);
        Boolean valueOf = Boolean.valueOf(false);
        int intValue = containsKey ? ((Number) map.get(str)).intValue() : 0;
        String str2 = ATTR.CLASS;
        Object obj = map.containsKey(str2) ? (String) map.get(str2) : null;
        String str3 = "params";
        String str4 = e.q;
        String str5 = "View not found!";
        String str6 = "msg";
        String str7 = "success";
        List list;
        if (intValue != 0) {
            NativeView findViewById = findViewById(intValue);
            str2 = (String) map.get(str4);
            list = (List) map.get(str3);
            if (str2 == null) {
                map = new HashMap();
                map.put(str7, valueOf);
                map.put(str6, "No method found!");
                pluginCallback.response(map);
            } else if (findViewById == null || !findViewById.containHandler(str2)) {
                if (!(findViewById == null || findViewById.getType() == null || this.instanceMethods.get(findViewById.getType()) == null || !((Map) this.instanceMethods.get(findViewById.getType())).containsKey(str2))) {
                    try {
                        obj = ((Map) this.instanceMethods.get(findViewById.getType())).get(str2);
                        if (obj instanceof Method) {
                            ((Method) obj).invoke(findViewById, new Object[]{list, new NativeViewPlugin$NativeView$MethodCallback() {
                                public void run(Object obj) {
                                    pluginCallback.response(obj);
                                }
                            }});
                            return;
                        }
                    } catch (Map map2) {
                        map2.printStackTrace();
                        map2 = new HashMap();
                        map2.put(str7, valueOf);
                        map2.put(str6, str5);
                        pluginCallback.response(map2);
                    }
                }
                map2 = new HashMap();
                map2.put(str7, valueOf);
                map2.put(str6, "no view found");
                pluginCallback.response(map2);
            } else {
                findViewById.actionInvoke(str2, list, new NativeViewPlugin$NativeView$MethodCallback() {
                    public void run(Object obj) {
                        pluginCallback.response(obj);
                    }
                });
            }
        } else if (obj == null || !this.staticMethods.containsKey(obj)) {
            map2 = new HashMap();
            map2.put(str7, valueOf);
            map2.put(str6, str5);
            pluginCallback.response(map2);
        } else {
            str = (String) map2.get(str4);
            list = (List) map2.get(str3);
            Map map3 = (Map) this.staticMethods.get(obj);
            if (map3.containsKey(str)) {
                try {
                    ((Method) map3.get(str)).invoke(null, new Object[]{list, new NativeViewPlugin$NativeView$MethodCallback() {
                        public void run(Object obj) {
                            pluginCallback.response(obj);
                        }
                    }});
                } catch (Map map22) {
                    map22.printStackTrace();
                    map22 = new HashMap();
                    map22.put(str7, valueOf);
                    map22.put(str6, str5);
                    pluginCallback.response(map22);
                }
            } else {
                map22 = new HashMap();
                map22.put(str7, valueOf);
                map22.put(str6, str5);
                pluginCallback.response(map22);
            }
        }
    }

    public void createView(Map map, PluginCallback pluginCallback) {
        String str = (String) map.get("type");
        String str2 = "msg";
        Boolean valueOf = Boolean.valueOf(false);
        String str3 = "success";
        if (str != null) {
            Class cls = (Class) this.nativeClasses.get(str);
            if (cls != null) {
                getWebViewFragment().getActivity().runOnUiThread(new NativeViewPlugin$4(this, cls, str, map, pluginCallback));
                return;
            }
            map = new HashMap();
            map.put(str3, valueOf);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No type (");
            stringBuilder.append(str);
            stringBuilder.append(") found");
            map.put(str2, stringBuilder.toString());
            pluginCallback.response(map);
            return;
        }
        map = new HashMap();
        map.put(str3, valueOf);
        map.put(str2, "No type");
        pluginCallback.response(map);
    }

    public NativeView doCreateView(Class<NativeView> cls, String str) throws Exception {
        NativeView nativeView = (NativeView) cls.getConstructor(new Class[]{Context.class}).newInstance(new Object[]{getWebViewFragment().getContext()});
        nativeView.setType(str);
        nativeView.setLayoutParams(new LayoutParams(-1, -1));
        return nativeView;
    }

    public void methods(Map map, PluginCallback pluginCallback) {
        map = map.get("type").toString();
        if (map != null) {
            Class cls = (Class) this.nativeClasses.get(map);
            HashMap hashMap = new HashMap();
            String str = "success";
            if (cls != null) {
                Map hashMap2 = new HashMap();
                hashMap2.put("s", this.staticMethods.get(map) == null ? new String[0] : ((Map) this.staticMethods.get(map)).keySet());
                hashMap2.put("i", this.instanceMethods.get(map) == null ? new String[0] : ((Map) this.instanceMethods.get(map)).keySet());
                hashMap.put(str, Boolean.valueOf(true));
                hashMap.put("methods", hashMap2);
            } else {
                hashMap.put(str, Boolean.valueOf(false));
            }
            pluginCallback.response(hashMap);
        }
    }

    public void destroyAction(Map map, PluginCallback pluginCallback) {
        map = ((Number) map.get("view_id")).intValue();
        if (map != null) {
            getWebViewFragment().getActivity().runOnUiThread(new NativeViewPlugin$5(this, map, pluginCallback));
        }
    }

    public NativeView findViewById(int i) {
        if (i < 15000) {
            return (NativeView) getWebViewFragment().getNativeLayer().findViewById(i);
        }
        return (NativeView) getWebViewFragment().getBackgroundNativeLayer().findViewById(i);
    }

    private void addViewAndId(NativeView nativeView) {
        if (nativeView.isBackGround()) {
            getWebViewFragment().getBackgroundNativeLayer().addView(nativeView);
            int i = backViewId;
            backViewId = i + 1;
            nativeView.setId(i);
            return;
        }
        getWebViewFragment().getNativeLayer().addView(nativeView);
        i = viewId;
        viewId = i + 1;
        nativeView.setId(i);
    }

    private void removeView(NativeView nativeView) {
        nativeView.setVisibility(8);
        if (nativeView.isBackGround) {
            getWebViewFragment().getBackgroundNativeLayer().removeView(nativeView);
        } else {
            getWebViewFragment().getNativeLayer().removeView(nativeView);
        }
    }

    public void unload() {
        super.unload();
        for (int i = 0; i < getWebViewFragment().getNativeLayer().getChildCount(); i++) {
            View childAt = getWebViewFragment().getNativeLayer().getChildAt(i);
            if (childAt instanceof NativeView) {
                ((NativeView) childAt).onDestroy();
            }
        }
        for (int i2 = 0; i2 < getWebViewFragment().getBackgroundNativeLayer().getChildCount(); i2++) {
            View childAt2 = getWebViewFragment().getBackgroundNativeLayer().getChildAt(i2);
            if (childAt2 instanceof NativeView) {
                ((NativeView) childAt2).onDestroy();
            }
        }
        getWebViewFragment().getActivity().runOnUiThread(new NativeViewPlugin$6(this));
    }

    void setFrame(NativeView nativeView, Map map) {
        if (map != null) {
            Logger.i("setFrame", map.toString());
            float f = getWebViewFragment().getContext().getResources().getDisplayMetrics().density;
            String str = "x";
            float f2 = 0.0f;
            float floatValue = map.containsKey(str) ? ((Number) map.get(str)).floatValue() * f : 0.0f;
            String str2 = "y";
            if (map.containsKey(str2)) {
                f2 = ((Number) map.get(str2)).floatValue() * f;
            }
            if (this.screenHeight == 0) {
                this.screenHeight = Utils.getDisplayMetrics(nativeView.getContext()).heightPixels;
                this.screenWidth = Utils.getDisplayMetrics(nativeView.getContext()).widthPixels;
            }
            float floatValue2 = ((Number) map.get("width")).floatValue() * f;
            float floatValue3 = ((Number) map.get("height")).floatValue() * f;
            String str3 = "fixed";
            map = map.get(str3) == null ? null : ((Boolean) map.get(str3)).booleanValue();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(floatValue);
            String str4 = "_";
            stringBuilder.append(str4);
            stringBuilder.append(f2);
            stringBuilder.append(str4);
            stringBuilder.append(floatValue2);
            stringBuilder.append(str4);
            stringBuilder.append(floatValue3);
            Logger.i("ssss", stringBuilder.toString());
            nativeView.setFixed(map);
            int i = -1;
            int i2 = floatValue2 > ((float) this.screenWidth) ? -1 : (int) floatValue2;
            if (floatValue3 <= ((float) this.screenHeight)) {
                i = (int) floatValue3;
            }
            nativeView.setLayoutParams(new LayoutParams(i2, i));
            nativeView.setXY((int) floatValue, (int) f2);
        }
    }

    private void updateFrame(NativeView nativeView, Rect rect, boolean z) {
        nativeView.postInvalidate(rect.left, rect.top, rect.right, rect.bottom);
    }
}
