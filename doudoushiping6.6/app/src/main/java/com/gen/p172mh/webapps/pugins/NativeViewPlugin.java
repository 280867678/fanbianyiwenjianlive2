package com.gen.p172mh.webapps.pugins;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.listener.NativeMethod;
import com.gen.p172mh.webapps.listener.ViewInitCallBack;
import com.gen.p172mh.webapps.listener.WebappLifecycleObserver;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.gson.Gson;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.net.dplus.C16398a;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.seamless.xhtml.XHTML;

/* renamed from: com.gen.mh.webapps.pugins.NativeViewPlugin */
/* loaded from: classes4.dex */
public class NativeViewPlugin extends Plugin {

    /* renamed from: d */
    public static int f16772d = 1000;

    /* renamed from: e */
    public static int f16773e = 15000;

    /* renamed from: a */
    Map<String, Class<NativeView>> f16774a = new HashMap();

    /* renamed from: b */
    Map<String, Map<String, Method>> f16775b = new HashMap();

    /* renamed from: c */
    Map<String, Map<String, Object>> f16776c = new HashMap();

    /* renamed from: f */
    int f16777f;

    /* renamed from: g */
    int f16778g;

    /* renamed from: a */
    public Map<String, Class<NativeView>> m51508a() {
        return this.f16774a;
    }

    /* renamed from: b */
    public Map<String, Map<String, Method>> m51499b() {
        return this.f16775b;
    }

    public NativeViewPlugin() {
        super("native_view");
    }

    /* renamed from: a */
    public <T extends NativeView> void m51501a(Class<T> cls, String str) {
        Method[] methods;
        Map<String, Object> map;
        Map<String, Method> map2;
        this.f16774a.put(str, cls);
        for (Method method : cls.getMethods()) {
            NativeMethod nativeMethod = (NativeMethod) method.getAnnotation(NativeMethod.class);
            if (nativeMethod != null) {
                if (Modifier.isStatic(method.getModifiers())) {
                    if (this.f16775b.containsKey(str)) {
                        map2 = this.f16775b.get(str);
                    } else {
                        map2 = new HashMap<>();
                        this.f16775b.put(str, map2);
                    }
                    map2.put(nativeMethod.value(), method);
                } else {
                    if (this.f16776c.containsKey(str)) {
                        map = this.f16776c.get(str);
                    } else {
                        map = new HashMap<>();
                        this.f16776c.put(str, map);
                    }
                    map.put(nativeMethod.value(), method);
                }
            }
        }
        try {
            m51495b((Class<?>) cls, str);
            Logger.m51440i("instance:" + str, this.f16776c.get(str).keySet().toString());
        } catch (NoClassDefFoundError unused) {
            Log.w("registerNative", "请加入播放器版本sdk");
        }
    }

    /* renamed from: b */
    public void m51495b(Class<?> cls, String str) {
        Field[] declaredFields;
        Map<String, Object> map;
        if (cls != null) {
            for (Field field : cls.getDeclaredFields()) {
                if (NativeView.MethodHandler.class.isAssignableFrom(field.getType())) {
                    if (this.f16776c.containsKey(str)) {
                        map = this.f16776c.get(str);
                    } else {
                        map = new HashMap<>();
                        this.f16776c.put(str, map);
                    }
                    map.put(field.getName(), field);
                }
            }
            m51495b(cls.getSuperclass(), str);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        char c;
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String str2 = (String) map.get("action");
        switch (str2.hashCode()) {
            case -1352294148:
                if (str2.equals("create")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1183693704:
                if (str2.equals("invoke")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -838846263:
                if (str2.equals("update")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 955534258:
                if (str2.equals("methods")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1557372922:
                if (str2.equals("destroy")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            Logger.m51442e("process player", str);
            m51491c(map, bVar);
        } else if (c == 1) {
            m51489d(map, bVar);
        } else if (c == 2) {
            m51500a(map, bVar);
        } else if (c == 3) {
            m51488e(map, bVar);
        } else if (c != 4) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            hashMap.put("msg", "Unsupport action " + str2);
            bVar.response(hashMap);
        } else {
            m51494b(map, bVar);
        }
    }

    /* renamed from: a */
    public void m51500a(Map map, Plugin.AbstractC5681b bVar) {
        int intValue = ((Number) map.get("view_id")).intValue();
        HashMap hashMap = new HashMap();
        if (intValue != 0) {
            m51505a(m51507a(intValue), (Rect) map.get("rect"), ((Boolean) map.get("animated")).booleanValue());
            hashMap.put(C16398a.f51290X, true);
        } else {
            hashMap.put(C16398a.f51290X, false);
        }
        bVar.response(hashMap);
    }

    /* renamed from: b */
    public void m51494b(Map map, final Plugin.AbstractC5681b bVar) {
        int intValue = map.containsKey("view_id") ? ((Number) map.get("view_id")).intValue() : 0;
        String str = map.containsKey(XHTML.ATTR.CLASS) ? (String) map.get(XHTML.ATTR.CLASS) : null;
        if (intValue != 0) {
            NativeView a = m51507a(intValue);
            String str2 = (String) map.get("method");
            List list = (List) map.get("params");
            if (str2 == null) {
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, false);
                hashMap.put("msg", "No method found!");
                bVar.response(hashMap);
            } else if (a == null || !a.containHandler(str2)) {
                if (!(a == null || a.getType() == null || this.f16776c.get(a.getType()) == null || !this.f16776c.get(a.getType()).containsKey(str2))) {
                    try {
                        Object obj = this.f16776c.get(a.getType()).get(str2);
                        if (obj instanceof Method) {
                            ((Method) obj).invoke(a, list, new NativeView.MethodCallback() { // from class: com.gen.mh.webapps.pugins.NativeViewPlugin.2
                                @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodCallback
                                public void run(Object obj2) {
                                    bVar.response(obj2);
                                }
                            });
                            return;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put(C16398a.f51290X, false);
                        hashMap2.put("msg", "View not found!");
                        bVar.response(hashMap2);
                    }
                }
                HashMap hashMap3 = new HashMap();
                hashMap3.put(C16398a.f51290X, false);
                hashMap3.put("msg", "no view found");
                bVar.response(hashMap3);
            } else {
                a.actionInvoke(str2, list, new NativeView.MethodCallback() { // from class: com.gen.mh.webapps.pugins.NativeViewPlugin.1
                    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodCallback
                    public void run(Object obj2) {
                        bVar.response(obj2);
                    }
                });
            }
        } else if (str == null || !this.f16775b.containsKey(str)) {
            HashMap hashMap4 = new HashMap();
            hashMap4.put(C16398a.f51290X, false);
            hashMap4.put("msg", "View not found!");
            bVar.response(hashMap4);
        } else {
            String str3 = (String) map.get("method");
            List list2 = (List) map.get("params");
            Map<String, Method> map2 = this.f16775b.get(str);
            if (map2.containsKey(str3)) {
                try {
                    map2.get(str3).invoke(null, list2, new NativeView.MethodCallback() { // from class: com.gen.mh.webapps.pugins.NativeViewPlugin.3
                        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodCallback
                        public void run(Object obj2) {
                            bVar.response(obj2);
                        }
                    });
                } catch (Exception e2) {
                    e2.printStackTrace();
                    HashMap hashMap5 = new HashMap();
                    hashMap5.put(C16398a.f51290X, false);
                    hashMap5.put("msg", "View not found!");
                    bVar.response(hashMap5);
                }
            } else {
                HashMap hashMap6 = new HashMap();
                hashMap6.put(C16398a.f51290X, false);
                hashMap6.put("msg", "View not found!");
                bVar.response(hashMap6);
            }
        }
    }

    /* renamed from: c */
    public void m51491c(Map map, Plugin.AbstractC5681b bVar) {
        String str = (String) map.get("type");
        if (str != null) {
            Class<NativeView> cls = this.f16774a.get(str);
            if (cls != null) {
                getWebViewFragment().getActivity().runOnUiThread(new RunnableC57564(cls, str, map, bVar));
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            hashMap.put("msg", "No type (" + str + ") found");
            bVar.response(hashMap);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put(C16398a.f51290X, false);
        hashMap2.put("msg", "No type");
        bVar.response(hashMap2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapps.pugins.NativeViewPlugin$4 */
    /* loaded from: classes4.dex */
    public class RunnableC57564 implements Runnable {
        final /* synthetic */ Plugin.AbstractC5681b val$callback;
        final /* synthetic */ Map val$inputMap;
        final /* synthetic */ String val$type;
        final /* synthetic */ Class val$viewClass;

        RunnableC57564(Class cls, String str, Map map, Plugin.AbstractC5681b bVar) {
            this.val$viewClass = cls;
            this.val$type = str;
            this.val$inputMap = map;
            this.val$callback = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                NativeView c = NativeViewPlugin.this.m51492c(this.val$viewClass, this.val$type);
                NativeViewPlugin.this.m51504a(c, (Map) this.val$inputMap.get("rect"));
                c.setHandlerID((String) this.val$inputMap.get("handler"));
                c.setWebViewFragment(NativeViewPlugin.this.getWebViewFragment());
                c.setExecutor(NativeViewPlugin.this.getExecutor());
                c.setTag(this.val$type);
                c.onInitialize(this.val$inputMap.get("init"));
                NativeViewPlugin.this.m51506a(c);
                final HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                hashMap.put("view_id", Integer.valueOf(c.getId()));
                hashMap.put("methods", c.getMethods());
                if (c.isInitNeedWait()) {
                    final Plugin.AbstractC5681b bVar = this.val$callback;
                    c.setViewInitCallBack(new ViewInitCallBack() { // from class: com.gen.mh.webapps.pugins.-$$Lambda$NativeViewPlugin$4$ev_Hke_s0CMv2qxVSBzFUPoAdVw
                        @Override // com.gen.p172mh.webapps.listener.ViewInitCallBack
                        public final void onInitSuccess() {
                            Plugin.AbstractC5681b.this.response(hashMap);
                        }
                    });
                } else {
                    this.val$callback.response(hashMap);
                }
            } catch (Exception e) {
                e.printStackTrace();
                HashMap hashMap2 = new HashMap();
                hashMap2.put(C16398a.f51290X, false);
                hashMap2.put("msg", "Error when create NativeView");
                this.val$callback.response(hashMap2);
            }
        }
    }

    /* renamed from: c */
    public NativeView m51492c(Class<NativeView> cls, String str) throws Exception {
        NativeView newInstance = cls.getConstructor(Context.class).newInstance(getWebViewFragment().getContext());
        newInstance.setType(str);
        newInstance.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return newInstance;
    }

    /* renamed from: d */
    public void m51489d(Map map, Plugin.AbstractC5681b bVar) {
        String obj = map.get("type").toString();
        if (obj != null) {
            Class<NativeView> cls = this.f16774a.get(obj);
            HashMap hashMap = new HashMap();
            if (cls != null) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put(C16041ao.f49863ap, this.f16775b.get(obj) == null ? new String[0] : this.f16775b.get(obj).keySet());
                hashMap2.put("i", this.f16776c.get(obj) == null ? new String[0] : this.f16776c.get(obj).keySet());
                hashMap.put(C16398a.f51290X, true);
                hashMap.put("methods", hashMap2);
            } else {
                hashMap.put(C16398a.f51290X, false);
            }
            bVar.response(hashMap);
        }
    }

    /* renamed from: e */
    public void m51488e(Map map, final Plugin.AbstractC5681b bVar) {
        final int intValue = ((Number) map.get("view_id")).intValue();
        if (intValue != 0) {
            getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapps.pugins.NativeViewPlugin.5
                @Override // java.lang.Runnable
                public void run() {
                    NativeView a = NativeViewPlugin.this.m51507a(intValue);
                    if (a != null) {
                        a.onDestroy();
                        NativeViewPlugin.this.m51498b(a);
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put(C16398a.f51290X, true);
                    bVar.response(hashMap);
                }
            });
        }
    }

    /* renamed from: a */
    public NativeView m51507a(int i) {
        if (i < 15000) {
            return (NativeView) getWebViewFragment().getNativeLayer().findViewById(i);
        }
        return (NativeView) getWebViewFragment().getBackgroundNativeLayer().findViewById(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m51506a(NativeView nativeView) {
        if (nativeView.isBackGround()) {
            getWebViewFragment().getBackgroundNativeLayer().addView(nativeView);
            int i = f16773e;
            f16773e = i + 1;
            nativeView.setId(i);
            return;
        }
        getWebViewFragment().getNativeLayer().addView(nativeView);
        int i2 = f16772d;
        f16772d = i2 + 1;
        nativeView.setId(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m51498b(NativeView nativeView) {
        nativeView.setVisibility(8);
        if (nativeView.isBackGround) {
            getWebViewFragment().getBackgroundNativeLayer().removeView(nativeView);
        } else {
            getWebViewFragment().getNativeLayer().removeView(nativeView);
        }
    }

    @Override // com.gen.p172mh.webapps.Plugin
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
        getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapps.pugins.NativeViewPlugin.6
            @Override // java.lang.Runnable
            public void run() {
                NativeViewPlugin.this.getWebViewFragment().getNativeLayer().removeAllViews();
                NativeViewPlugin.this.getWebViewFragment().getBackgroundNativeLayer().removeAllViews();
            }
        });
    }

    /* renamed from: a */
    void m51504a(NativeView nativeView, Map map) {
        if (map != null) {
            Logger.m51440i("setFrame", map.toString());
            float f = getWebViewFragment().getContext().getResources().getDisplayMetrics().density;
            float f2 = 0.0f;
            float floatValue = map.containsKey("x") ? ((Number) map.get("x")).floatValue() * f : 0.0f;
            if (map.containsKey("y")) {
                f2 = ((Number) map.get("y")).floatValue() * f;
            }
            if (this.f16778g == 0) {
                this.f16778g = Utils.getDisplayMetrics(nativeView.getContext()).heightPixels;
                this.f16777f = Utils.getDisplayMetrics(nativeView.getContext()).widthPixels;
            }
            float floatValue2 = ((Number) map.get("width")).floatValue() * f;
            float floatValue3 = ((Number) map.get("height")).floatValue() * f;
            boolean booleanValue = map.get("fixed") == null ? false : ((Boolean) map.get("fixed")).booleanValue();
            Logger.m51440i("ssss", floatValue + AbstractC17582d.f55805a + f2 + AbstractC17582d.f55805a + floatValue2 + AbstractC17582d.f55805a + floatValue3);
            nativeView.setFixed(booleanValue);
            int i = -1;
            int i2 = floatValue2 > ((float) this.f16777f) ? -1 : (int) floatValue2;
            if (floatValue3 <= this.f16778g) {
                i = (int) floatValue3;
            }
            nativeView.setLayoutParams(new FrameLayout.LayoutParams(i2, i));
            nativeView.setXY((int) floatValue, (int) f2);
        }
    }

    /* renamed from: a */
    private void m51505a(NativeView nativeView, Rect rect, boolean z) {
        nativeView.postInvalidate(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView */
    /* loaded from: classes4.dex */
    public static class NativeView extends RelativeLayout implements WebappLifecycleObserver {
        Plugin.AbstractC5680a executor;
        String handlerID;
        public String type;
        ViewInitCallBack viewInitCallBack;
        IWebFragmentController webViewFragment;
        Map<String, MethodHandler> methodHandlers = new HashMap();
        private boolean isBackGround = false;
        private float nativeZ = 0.0f;
        private boolean fixed = false;
        private boolean initNeedWait = false;
        int firstY = 0;
        int firstX = 0;

        /* renamed from: com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodCallback */
        /* loaded from: classes4.dex */
        public interface MethodCallback {
            void run(Object obj);
        }

        /* renamed from: com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodHandler */
        /* loaded from: classes4.dex */
        public interface MethodHandler {
            void run(List list, MethodCallback methodCallback);
        }

        @Override // com.gen.p172mh.webapps.listener.WebappLifecycleObserver
        public void onWebCreate() {
        }

        @Override // com.gen.p172mh.webapps.listener.WebappLifecycleObserver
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
        public void setZ(List list, MethodCallback methodCallback) {
            this.nativeZ = ((Number) list.get(0)).intValue();
            if (list.size() > 0 && list.get(0) != null) {
                post(new Runnable() { // from class: com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ViewGroup viewGroup = (ViewGroup) NativeView.this.getParent();
                        int childCount = viewGroup.getChildCount();
                        TreeMap treeMap = new TreeMap();
                        if (childCount > 1) {
                            for (int i = 0; i < childCount; i++) {
                                NativeView nativeView = (NativeView) viewGroup.getChildAt(i);
                                if (treeMap.containsKey(Float.valueOf(nativeView.getNativeZ()))) {
                                    ((List) treeMap.get(Float.valueOf(nativeView.getNativeZ()))).add(nativeView);
                                } else {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(nativeView);
                                    treeMap.put(Float.valueOf(nativeView.getNativeZ()), arrayList);
                                }
                            }
                            Set<Float> keySet = treeMap.keySet();
                            ArrayList<NativeView> arrayList2 = new ArrayList();
                            for (Float f : keySet) {
                                arrayList2.addAll((Collection) treeMap.get(f));
                            }
                            viewGroup.removeAllViews();
                            for (NativeView nativeView2 : arrayList2) {
                                viewGroup.addView(nativeView2);
                            }
                        }
                    }
                });
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }

        @NativeMethod("hide")
        public void hide(final List list, MethodCallback methodCallback) {
            if (list.size() > 0 && list.get(0) != null) {
                post(new Runnable() { // from class: com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView.2
                    @Override // java.lang.Runnable
                    public void run() {
                        NativeView nativeView = NativeView.this;
                        int i = 0;
                        if (((Boolean) list.get(0)).booleanValue()) {
                            i = 8;
                        }
                        nativeView.setVisibility(i);
                    }
                });
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }

        public NativeView(Context context) {
            super(context);
        }

        public Object getMethods() {
            return this.methodHandlers.keySet().toArray();
        }

        @Override // android.view.View
        public void setX(float f) {
            super.setX(f);
            if (this.firstX == 0) {
                this.firstX = (int) f;
            }
        }

        @Override // android.view.View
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
            setX(i);
            setY(i2);
        }

        @Override // com.gen.p172mh.webapps.listener.WebappLifecycleObserver
        public void onWebScrollerChange(int i, int i2) {
            if (!this.fixed) {
                if (i2 > 0) {
                    setY(this.firstY - i2);
                }
                if (i > 0) {
                    setX(this.firstX - i2);
                }
            }
        }

        public void setExecutor(Plugin.AbstractC5680a aVar) {
            this.executor = aVar;
        }

        public String getHandlerID() {
            return this.handlerID;
        }

        public void registerMethod(String str, MethodHandler methodHandler) {
            if (methodHandler != null) {
                this.methodHandlers.put(str, methodHandler);
            }
        }

        public void onInitialize(Object obj) {
            if (obj != null) {
                Map map = (Map) obj;
                this.isBackGround = map.get("is_background") != null ? ((Boolean) map.get("is_background")).booleanValue() : false;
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

        public void actionInvoke(String str, List list, MethodCallback methodCallback) {
            if (this.methodHandlers.containsKey(str)) {
                this.methodHandlers.get(str).run(list, methodCallback);
            }
        }

        public boolean containHandler(String str) {
            return this.methodHandlers.containsKey(str);
        }

        public void setWebViewFragment(IWebFragmentController iWebFragmentController) {
            this.webViewFragment = iWebFragmentController;
        }
    }
}
