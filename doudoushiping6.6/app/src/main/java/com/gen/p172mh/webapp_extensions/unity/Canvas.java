package com.gen.p172mh.webapp_extensions.unity;

import android.app.Activity;
import android.content.Context;
import android.widget.LinearLayout;
import com.gen.p172mh.webapp_extensions.unity.Canvas;
import com.gen.p172mh.webapp_extensions.utils.C5450c;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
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
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.gen.mh.webapp_extensions.unity.Canvas */
/* loaded from: classes4.dex */
public class Canvas extends Unity {
    static float devicePixelRatio;
    static C5369a module = new C5369a();
    public IGBridgeModule.ContextType mType;
    GTextureView textureView;
    Unity.Method setContextType = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.1
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            List list = (List) objArr[0];
            if (list.size() < 1 || !(list.get(0) instanceof Number)) {
                HashMap hashMap = new HashMap();
                hashMap.put("error", "Input Param Error");
                methodCallback.run(hashMap);
                return;
            }
            Canvas.module.f15771b.mo31217a(Canvas.this.getId(), ((Number) list.get(0)).intValue() == 0 ? IGBridgeModule.ContextType._2D : IGBridgeModule.ContextType._3D);
            methodCallback.run(null);
        }
    };
    Unity.Method render = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.7
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            List list = (List) objArr[0];
            if (list.size() < 1 || !(list.get(0) instanceof String)) {
                HashMap hashMap = new HashMap();
                hashMap.put("error", "Input Param Error");
                methodCallback.run(hashMap);
                return;
            }
            Canvas.module.f15771b.mo31216a(Canvas.this.getId(), (String) list.get(0));
            methodCallback.run(null);
        }
    };
    Unity.Method textImage2D = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.8
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            int intValue;
            int intValue2;
            int intValue3;
            int intValue4;
            int intValue5;
            String str;
            List list = (List) objArr[0];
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
            Canvas.module.f15771b.mo31208a(Canvas.this.getId(), intValue, intValue2, intValue3, intValue4, intValue5, str);
            methodCallback.run(null);
        }
    };
    Unity.Method textSubImage2D = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.9
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            List list = (List) objArr[0];
            if (list.size() == 7) {
                Canvas.module.f15771b.mo31209a(Canvas.this.getId(), ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), ((Number) list.get(2)).intValue(), ((Number) list.get(3)).intValue(), ((Number) list.get(4)).intValue(), ((Number) list.get(5)).intValue(), (String) list.get(6));
                methodCallback.run(null);
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("error", "Input Param Error");
            methodCallback.run(hashMap);
        }
    };
    Unity.Method bindImageTexture = new C535610();
    Unity.Method extendCallNative = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.11
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            methodCallback.run(null);
        }
    };
    Unity.Method snapshot = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.12
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
        }
    };
    Unity.Method getImageData = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.13
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
        }
    };
    Unity.Method putImageData = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.14
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
        }
    };
    Unity.Method setHeight = new C53612();
    Unity.Method setWidth = new C53623();
    Unity.Method getHeight = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.4
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51440i("getHeight", "getHeight" + Canvas.this.textureView.getHeight());
            methodCallback.run(Integer.valueOf(Canvas.this.textureView.getHeight()));
        }
    };
    Unity.Method getWidth = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.5
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51440i("getWidth", "getWidth" + Canvas.this.textureView.getWidth());
            methodCallback.run(Integer.valueOf(Canvas.this.textureView.getWidth()));
        }
    };
    Unity.Method measureText = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.Canvas.6
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gen.mh.webapp_extensions.unity.Canvas$c */
    /* loaded from: classes4.dex */
    public interface AbstractC5371c {
        void invoke(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent() {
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

    /* renamed from: com.gen.mh.webapp_extensions.unity.Canvas$10 */
    /* loaded from: classes4.dex */
    class C535610 implements Unity.Method {
        C535610() {
        }

        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(final Unity.MethodCallback methodCallback, Object... objArr) {
            List list = (List) objArr[0];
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
            Canvas.module.f15771b.mo31207a(Canvas.this.getId(), (String) list2.get(0), obj instanceof String ? Integer.parseInt((String) obj) : obj instanceof Number ? ((Number) obj).intValue() : 0, new AbstractC5371c() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$Canvas$10$C1uXsxF3DQixoF6ZtQBx095FOPo
                @Override // com.gen.p172mh.webapp_extensions.unity.Canvas.AbstractC5371c
                public final void invoke(Object obj2) {
                    Canvas.C535610.m52132a(Unity.MethodCallback.this, obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m52132a(Unity.MethodCallback methodCallback, Object obj) {
            Logger.m51440i("bindImageTexture", obj.toString());
            methodCallback.run(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.unity.Canvas$2 */
    /* loaded from: classes4.dex */
    public class C53612 implements Unity.Method {
        C53612() {
        }

        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final int intValue = ((Number) ((List) objArr[0]).get(0)).intValue();
            Logger.m51440i("setHeight", Float.valueOf(intValue / Canvas.devicePixelRatio));
            if (Canvas.this.textureView != null) {
                Canvas.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$Canvas$2$eYnLe5mpjHbddE3jKw2aiYtQYX8
                    @Override // java.lang.Runnable
                    public final void run() {
                        Canvas.C53612.this.m52131a(intValue);
                    }
                });
            }
            methodCallback.run(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m52131a(int i) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) Canvas.this.textureView.getLayoutParams();
            layoutParams.height = i;
            Canvas.this.textureView.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.unity.Canvas$3 */
    /* loaded from: classes4.dex */
    public class C53623 implements Unity.Method {
        C53623() {
        }

        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            final int intValue = ((Number) ((List) objArr[0]).get(0)).intValue();
            Logger.m51440i("setWidth", Float.valueOf(intValue / Canvas.devicePixelRatio));
            if (Canvas.this.textureView != null) {
                Canvas.this.getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$Canvas$3$3JEbkmvE1_xO4FTdhhj8-bIAt9Q
                    @Override // java.lang.Runnable
                    public final void run() {
                        Canvas.C53623.this.m52130a(intValue);
                    }
                });
            }
            methodCallback.run(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m52130a(int i) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) Canvas.this.textureView.getLayoutParams();
            layoutParams.width = i;
            Canvas.this.textureView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.gen.p172mh.webapps.unity.Unity
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        if (getWebViewFragment().findPlugin("canvas.unity") == null) {
            getWebViewFragment().registerPlugin(module);
            devicePixelRatio = C5450c.m52105a(getWebViewFragment().getContext(), 1.0f);
        }
        module.f15770a.put(getId(), this);
        this.textureView = new GTextureView(getWebViewFragment().getContext(), getId());
        this.textureView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        final JSONObject jSONObject = new JSONObject();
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
            } catch (ClassCastException e2) {
                e2.printStackTrace();
            }
        }
        try {
            jSONObject.put("componentId", getId());
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$Canvas$JhgQaLksRyLYT1dcbFsH-BCK63M
            @Override // java.lang.Runnable
            public final void run() {
                Canvas.this.lambda$onInitialize$1$Canvas(jSONObject);
            }
        });
    }

    public /* synthetic */ void lambda$onInitialize$1$Canvas(JSONObject jSONObject) {
        getWebViewFragment().getWebParentContainer().removeView(getWebViewFragment().provideView());
        Logger.m51440i("childCount", Integer.valueOf(getWebViewFragment().getWebParentContainer().getChildCount()));
        if (getWebViewFragment().getWebParentContainer().getChildCount() == 0) {
            getWebViewFragment().getWebParentContainer().addView(this.textureView);
            this.textureView.setBackgroundColor("#ffc933");
        }
        getWebViewFragment().loadComplete(2);
        this.textureView.setVisibility(0);
        module.f15771b.mo31215a(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gen.mh.webapp_extensions.unity.Canvas$a */
    /* loaded from: classes4.dex */
    public static class C5369a extends Plugin {

        /* renamed from: a */
        public Map<String, Canvas> f15770a = new HashMap();

        /* renamed from: b */
        C5370b f15771b = new C5370b(this);

        @Override // com.gen.p172mh.webapps.Plugin
        public void process(String str, Plugin.AbstractC5681b bVar) {
        }

        protected C5369a() {
            super("canvas.unity");
            this.f15771b.m31212a(new C12109a());
        }

        /* renamed from: a */
        public Context m52129a() {
            return getWebViewFragment().getContext();
        }
    }

    /* renamed from: com.gen.mh.webapp_extensions.unity.Canvas$b */
    /* loaded from: classes4.dex */
    public static class C5370b extends AbstractC12128a<AbstractC5371c> {

        /* renamed from: a */
        WeakReference<C5369a> f15772a;

        /* renamed from: b */
        C12120b f15773b = new C12120b();

        public C5370b(C5369a aVar) {
            this.f15772a = new WeakReference<>(aVar);
            GCanvasJNI.m31365b();
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.AbstractC12128a
        /* renamed from: a */
        public Context mo31214a() {
            C5369a aVar = this.f15772a.get();
            if (aVar == null) {
                return null;
            }
            return aVar.m52129a();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo31211a(AbstractC5371c cVar, Object obj) {
            if (cVar == null) {
                return;
            }
            if (obj instanceof C12121c) {
                cVar.invoke(((C12121c) obj).m31258a());
            } else if (obj instanceof C12119a) {
                cVar.invoke(((C12119a) obj).m31259a());
            }
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.AbstractC12128a
        /* renamed from: b */
        protected AbstractC12125b mo31203b() {
            return this.f15773b;
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        /* renamed from: a */
        public String mo31215a(JSONObject jSONObject) {
            C5369a aVar = this.f15772a.get();
            if (aVar == null) {
                return Boolean.FALSE.toString();
            }
            try {
                if (aVar.f15770a.containsKey(jSONObject.getString("componentId"))) {
                    return Boolean.TRUE.toString();
                }
                return Boolean.FALSE.toString();
            } catch (JSONException e) {
                e.printStackTrace();
                return Boolean.TRUE.toString();
            }
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        /* renamed from: a */
        public void mo31217a(String str, IGBridgeModule.ContextType contextType) {
            C5369a aVar = this.f15772a.get();
            if (aVar != null) {
                int width = ((Activity) mo31214a()).getWindowManager().getDefaultDisplay().getWidth();
                String str2 = f41144c;
                Logger.m51444d(str2, "enable width " + width);
                String str3 = f41144c;
                Logger.m51444d(str3, "enable devicePixelRatio " + Canvas.devicePixelRatio);
                GCanvasJNI.m31366a(str, true);
                GCanvasJNI.m31368a(str, (double) Canvas.devicePixelRatio);
                GCanvasJNI.m31367a(str, contextType.value());
                if (GCanvasJNI.sendEvent(str)) {
                    C12118c.m31270c("start to send event in module.");
                    Canvas canvas = aVar.f15770a.get(str);
                    if (canvas != null) {
                        canvas.sendEvent();
                    }
                }
                Canvas canvas2 = aVar.f15770a.get(str);
                if (canvas2 != null) {
                    canvas2.mType = contextType;
                }
            }
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        /* renamed from: a */
        public void mo31218a(String str, double d) {
            Canvas canvas = Canvas.module.f15770a.get(str);
            if (canvas == null) {
                String str2 = f41144c;
                Logger.m51436w(str2, "can not find canvas with id ===> " + str);
                return;
            }
            GCanvasJNI.setDevicePixelRatio(canvas.getTextureView().getCanvasKey(), d);
        }

        @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
        /* renamed from: a */
        public void mo31216a(String str, String str2) {
            Canvas canvas = Canvas.module.f15770a.get(str);
            if (canvas == null) {
                String str3 = f41144c;
                Logger.m51436w(str3, "can not find canvas with id ===> " + str);
                return;
            }
            GCanvasJNI.render(canvas.getTextureView().getCanvasKey(), str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GTextureView getTextureView() {
        return this.textureView;
    }

    @Override // com.gen.p172mh.webapps.unity.Unity
    public void unload() {
        super.unload();
        module.f15770a.remove(getId());
    }
}
