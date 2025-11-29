package com.gen.p172mh.webapp_extensions.views;

import android.app.Activity;
import android.content.Context;
import android.widget.RelativeLayout;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.NativeMethod;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.taobao.gcanvas.GCanvasJNI;
import com.taobao.gcanvas.bridges.p349a.p350a.C12119a;
import com.taobao.gcanvas.bridges.p349a.p350a.C12120b;
import com.taobao.gcanvas.bridges.p349a.p350a.C12121c;
import com.taobao.gcanvas.bridges.spec.bridge.AbstractC12125b;
import com.taobao.gcanvas.bridges.spec.module.AbstractC12128a;
import com.taobao.gcanvas.bridges.spec.module.IGBridgeModule;
import com.taobao.gcanvas.p344a.p345a.p346a.p347a.C12109a;
import com.taobao.gcanvas.p348b.C12118c;
import com.taobao.gcanvas.surface.GTextureView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.gen.mh.webapp_extensions.views.GCanvasView */
/* loaded from: classes4.dex */
public class GCanvasView extends NativeViewPlugin.NativeView {

    /* renamed from: a */
    static final String f15970a = "canvas.module";

    /* renamed from: c */
    static C5492a f15971c = new C5492a();

    /* renamed from: b */
    GTextureView f15972b;

    /* renamed from: d */
    IGBridgeModule.ContextType f15973d;

    /* renamed from: e */
    NativeViewPlugin.NativeView.MethodHandler f15974e = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.GCanvasView.2
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() < 1 || !(list.get(0) instanceof Number)) {
                HashMap hashMap = new HashMap();
                hashMap.put("error", "Input Param Error");
                methodCallback.run(hashMap);
                return;
            }
            GCanvasView.f15971c.f15988b.mo31217a(GCanvasView.this.getHandlerID(), ((Number) list.get(0)).intValue() == 0 ? IGBridgeModule.ContextType._2D : IGBridgeModule.ContextType._3D);
            methodCallback.run(null);
        }
    };

    /* renamed from: f */
    NativeViewPlugin.NativeView.MethodHandler f15975f = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.GCanvasView.3
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() < 1 || !(list.get(0) instanceof String)) {
                HashMap hashMap = new HashMap();
                hashMap.put("error", "Input Param Error");
                methodCallback.run(hashMap);
                return;
            }
            GCanvasView.f15971c.f15988b.mo31216a(GCanvasView.this.getHandlerID(), (String) list.get(0));
            methodCallback.run(null);
        }
    };

    /* renamed from: g */
    NativeViewPlugin.NativeView.MethodHandler f15976g = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.GCanvasView.4
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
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
            GCanvasView.f15971c.f15988b.mo31207a(GCanvasView.this.getHandlerID(), (String) list2.get(0), obj instanceof String ? Integer.parseInt((String) obj) : obj instanceof Number ? ((Number) obj).intValue() : 0, new AbstractC5494c() { // from class: com.gen.mh.webapp_extensions.views.GCanvasView.4.1
                @Override // com.gen.p172mh.webapp_extensions.views.GCanvasView.AbstractC5494c
                /* renamed from: a */
                public void mo52040a(Object obj2) {
                    methodCallback.run(obj2);
                }
            });
        }
    };

    /* renamed from: h */
    NativeViewPlugin.NativeView.MethodHandler f15977h = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.GCanvasView.5
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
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
            GCanvasView.f15971c.f15988b.mo31208a(GCanvasView.this.getHandlerID(), intValue, intValue2, intValue3, intValue4, intValue5, str);
            methodCallback.run(null);
        }
    };

    /* renamed from: i */
    NativeViewPlugin.NativeView.MethodHandler f15978i = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.GCanvasView.6
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() == 7) {
                GCanvasView.f15971c.f15988b.mo31209a(GCanvasView.this.getHandlerID(), ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), ((Number) list.get(2)).intValue(), ((Number) list.get(3)).intValue(), ((Number) list.get(4)).intValue(), ((Number) list.get(5)).intValue(), (String) list.get(6));
                methodCallback.run(null);
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("error", "Input Param Error");
            methodCallback.run(hashMap);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gen.mh.webapp_extensions.views.GCanvasView$c */
    /* loaded from: classes4.dex */
    public interface AbstractC5494c {
        /* renamed from: a */
        void mo52040a(Object obj);
    }

    public void sendEvent() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gen.mh.webapp_extensions.views.GCanvasView$a */
    /* loaded from: classes4.dex */
    public static class C5492a extends Plugin {

        /* renamed from: a */
        public Map<String, GCanvasView> f15987a = new HashMap();

        /* renamed from: b */
        C5493b f15988b = new C5493b(this);

        @Override // com.gen.p172mh.webapps.Plugin
        public void process(String str, Plugin.AbstractC5681b bVar) {
        }

        protected C5492a() {
            super(GCanvasView.f15970a);
            this.f15988b.m31212a(new C12109a());
        }

        /* renamed from: a */
        public Context m52042a() {
            return getWebViewFragment().getContext();
        }
    }

    /* renamed from: com.gen.mh.webapp_extensions.views.GCanvasView$b */
    /* loaded from: classes4.dex */
    private static class C5493b extends AbstractC12128a<AbstractC5494c> {

        /* renamed from: a */
        WeakReference<C5492a> f15989a;

        /* renamed from: b */
        C12120b f15990b = new C12120b();

        public C5493b(C5492a aVar) {
            this.f15989a = new WeakReference<>(aVar);
            GCanvasJNI.m31365b();
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        /* renamed from: a */
        public String mo31215a(JSONObject jSONObject) {
            C5492a aVar = this.f15989a.get();
            if (aVar == null) {
                return Boolean.FALSE.toString();
            }
            try {
                if (aVar.f15987a.containsKey(jSONObject.getString("componentId"))) {
                    return Boolean.TRUE.toString();
                }
                return Boolean.FALSE.toString();
            } catch (JSONException unused) {
                return Boolean.FALSE.toString();
            }
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        /* renamed from: a */
        public void mo31217a(String str, IGBridgeModule.ContextType contextType) {
            C5492a aVar = this.f15989a.get();
            if (aVar != null) {
                int width = ((Activity) mo31214a()).getWindowManager().getDefaultDisplay().getWidth();
                double d = width;
                Double.isNaN(d);
                double d2 = d / 750.0d;
                C12118c.m31269c(f41144c, "enable width " + width);
                C12118c.m31269c(f41144c, "enable devicePixelRatio " + d2);
                GCanvasJNI.m31366a(str, true);
                GCanvasJNI.m31368a(str, d2);
                GCanvasJNI.m31367a(str, contextType.value());
                if (GCanvasJNI.sendEvent(str)) {
                    C12118c.m31270c("start to send event in module.");
                    GCanvasView gCanvasView = aVar.f15987a.get(str);
                    if (gCanvasView != null) {
                        gCanvasView.sendEvent();
                    }
                }
                GCanvasView gCanvasView2 = aVar.f15987a.get(str);
                if (gCanvasView2 != null) {
                    gCanvasView2.f15973d = contextType;
                }
            }
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        /* renamed from: a */
        public void mo31218a(String str, double d) {
            GCanvasView gCanvasView = GCanvasView.f15971c.f15987a.get(str);
            if (gCanvasView == null) {
                String str2 = f41144c;
                C12118c.m31266d(str2, "can not find canvas with id ===> " + str);
                return;
            }
            GCanvasJNI.setDevicePixelRatio(gCanvasView.getTextureView().getCanvasKey(), d);
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        /* renamed from: a */
        public void mo31216a(String str, String str2) {
            GCanvasView gCanvasView = GCanvasView.f15971c.f15987a.get(str);
            if (gCanvasView == null) {
                String str3 = f41144c;
                C12118c.m31266d(str3, "can not find canvas with id ===> " + str);
                return;
            }
            GCanvasJNI.render(gCanvasView.getTextureView().getCanvasKey(), str2);
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.AbstractC12128a
        /* renamed from: a */
        public Context mo31214a() {
            C5492a aVar = this.f15989a.get();
            if (aVar == null) {
                return null;
            }
            return aVar.m52042a();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31211a(AbstractC5494c cVar, Object obj) {
            if (cVar == null) {
                return;
            }
            if (obj instanceof C12121c) {
                cVar.mo52040a(((C12121c) obj).m31258a());
            } else if (obj instanceof C12119a) {
                cVar.mo52040a(((C12119a) obj).m31259a());
            }
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.AbstractC12128a
        /* renamed from: b */
        protected AbstractC12125b mo31203b() {
            return this.f15990b;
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
        f15971c.f15988b.mo31206a(jSONArray, (JSONArray) new AbstractC5494c() { // from class: com.gen.mh.webapp_extensions.views.GCanvasView.1
            @Override // com.gen.p172mh.webapp_extensions.views.GCanvasView.AbstractC5494c
            /* renamed from: a */
            public void mo52040a(Object obj2) {
                NativeViewPlugin.NativeView.MethodCallback.this.run(obj2);
            }
        });
    }

    public GTextureView getTextureView() {
        return this.f15972b;
    }

    public GCanvasView(Context context) {
        super(context);
        registerMethod("setContextType", this.f15974e);
        registerMethod("render", this.f15975f);
        registerMethod("bindImageTexture", this.f15976g);
        registerMethod("texImage2D", this.f15977h);
        registerMethod("texSubImage2D", this.f15978i);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        if (getWebViewFragment().findPlugin(f15970a) == null) {
            getWebViewFragment().registerPlugin(f15971c);
        }
        f15971c.f15987a.put(getHandlerID(), this);
        this.f15972b = new GTextureView(getContext(), getHandlerID());
        this.f15972b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.f15972b);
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
        f15971c.f15988b.mo31215a(jSONObject);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onDestroy() {
        super.onDestroy();
        f15971c.f15987a.remove(getHandlerID());
    }
}
