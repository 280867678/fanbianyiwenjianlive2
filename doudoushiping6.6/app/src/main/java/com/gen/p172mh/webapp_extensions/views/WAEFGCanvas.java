package com.gen.p172mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.gen.p172mh.webapp_extensions.p173a.C5214a;
import com.gen.p172mh.webapp_extensions.task.C5349a;
import com.gen.p172mh.webapp_extensions.task.Task;
import com.gen.p172mh.webapps.listener.NativeMethod;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.List;
import org.opengl.surface.GLSurface;

/* renamed from: com.gen.mh.webapp_extensions.views.WAEFGCanvas */
/* loaded from: classes4.dex */
public class WAEFGCanvas extends NativeViewPlugin.NativeView {

    /* renamed from: a */
    GLSurface f16050a;

    @NativeMethod("input")
    public void input(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
    }

    public WAEFGCanvas(Context context) {
        super(context);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.f16050a = new GLSurface(getContext());
        setInitNeedWait(true);
        this.f16050a.setInitCallBack(new GLSurface.AbstractC21436a() { // from class: com.gen.mh.webapp_extensions.views.-$$Lambda$WAEFGCanvas$XIO74CHCk_U4GC6JoPj_z_Vx6iU
            @Override // org.opengl.surface.GLSurface.AbstractC21436a
            public final void createSuccess() {
                WAEFGCanvas.this.m52011a();
            }
        });
        this.f16050a.setLayoutParams(layoutParams);
        addView(this.f16050a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m52011a() {
        if (getViewInitCallBack() != null) {
            getWebViewFragment().loadComplete(2);
            getViewInitCallBack().onInitSuccess();
        }
    }

    @NativeMethod("loadImage")
    public static void loadImage(List list, final NativeViewPlugin.NativeView.MethodCallback methodCallback) {
        if (list.size() >= 2) {
            final String obj = list.get(0).toString();
            final String obj2 = list.get(1).toString();
            if (C5214a.m52322a().m52319a(obj)) {
                Bitmap b = C5214a.m52322a().m52317b(obj);
                if (b != null) {
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    hashMap.put(C16398a.f51290X, true);
                    hashMap.put("size", hashMap2);
                    hashMap2.put("width", Integer.valueOf(b.getWidth()));
                    hashMap2.put("height", Integer.valueOf(b.getHeight()));
                    Log.e("loadImage exist", "hash:" + obj + " src:" + obj2 + " map:" + hashMap.toString());
                    methodCallback.run(hashMap);
                    return;
                }
                HashMap hashMap3 = new HashMap();
                hashMap3.put(C16398a.f51290X, false);
                methodCallback.run(hashMap3);
                return;
            }
            C5349a aVar = new C5349a(obj, obj2);
            aVar.m52143b();
            aVar.m52144a(new Task.AbstractC5348a() { // from class: com.gen.mh.webapp_extensions.views.-$$Lambda$WAEFGCanvas$dgy9zhR2pUpby5M_y6TKurSXOnY
                @Override // com.gen.p172mh.webapp_extensions.task.Task.AbstractC5348a
                public final void onComplete(int i, int i2) {
                    WAEFGCanvas.m52009a(obj, obj2, methodCallback, i, i2);
                }
            });
            return;
        }
        HashMap hashMap4 = new HashMap();
        hashMap4.put(C16398a.f51290X, false);
        methodCallback.run(hashMap4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m52009a(String str, String str2, NativeViewPlugin.NativeView.MethodCallback methodCallback, int i, int i2) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("size", hashMap2);
        hashMap2.put("width", Integer.valueOf(i));
        hashMap2.put("height", Integer.valueOf(i2));
        Log.e("loadImage", "hash:" + str + " src:" + str2 + " map:" + hashMap.toString());
        methodCallback.run(hashMap);
    }

    @NativeMethod("draw")
    public void draw(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
        this.f16050a.m1520a(list.get(0).toString());
        this.f16050a.m1512e();
        methodCallback.run(null);
    }

    @NativeMethod("getResult")
    public void getResult(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
        Logger.m51443e("ppp:" + list.get(0).toString());
        Object b = this.f16050a.m1515b(list.get(0).toString());
        Logger.m51443e("result:" + b);
        methodCallback.run(b);
    }

    @NativeMethod("getImageData")
    public void getImageData(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
        this.f16050a.m1518a(new float[]{Float.valueOf(list.get(0).toString()).floatValue(), Float.valueOf(list.get(1).toString()).floatValue(), Float.valueOf(list.get(2).toString()).floatValue(), Float.valueOf(list.get(3).toString()).floatValue()});
        methodCallback.run(C16398a.f51290X);
    }

    @NativeMethod("setup")
    public void setup(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
        Logger.m51442e("setup1", list.toString());
        String a = this.f16050a.m1519a(list.get(0).toString(), list.get(1), list.size() >= 3 ? (String) list.get(2) : "");
        Logger.m51442e("setup result", a);
        methodCallback.run(a);
    }

    @NativeMethod("post")
    public void post(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
        this.f16050a.m1520a(list.get(0).toString());
        methodCallback.run(null);
    }

    @NativeMethod("setWidth")
    public void setWidth(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
        final int a = GLSurface.m1522a(getContext(), ((Number) list.get(0)).intValue());
        this.f16050a.m1525a(((Number) list.get(0)).intValue());
        getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.-$$Lambda$WAEFGCanvas$R1jLCvMGDp0K81Q8ow_c34pFflM
            @Override // java.lang.Runnable
            public final void run() {
                WAEFGCanvas.this.m52008b(a);
            }
        });
        methodCallback.run(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m52008b(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    @NativeMethod("setHeight")
    public void setHeight(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
        final int a = GLSurface.m1522a(getContext(), ((Number) list.get(0)).intValue());
        this.f16050a.m1516b(((Number) list.get(0)).intValue());
        getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.-$$Lambda$WAEFGCanvas$wxYa4Q_4RDytAQVPh60ygYTh-Mk
            @Override // java.lang.Runnable
            public final void run() {
                WAEFGCanvas.this.m52010a(a);
            }
        });
        methodCallback.run(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m52010a(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.height = i;
        setLayoutParams(layoutParams);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onDestroy() {
        super.onDestroy();
        GLSurface gLSurface = this.f16050a;
        if (gLSurface != null) {
            gLSurface.m1513d();
        }
    }
}
