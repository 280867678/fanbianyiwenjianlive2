package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.RelativeLayout.LayoutParams;
import com.gen.mh.webapp_extensions.manager.WACacheManager;
import com.gen.mh.webapp_extensions.task.CacheTask;
import com.gen.mh.webapp_extensions.task.Task;
import com.gen.mh.webapps.listener.NativeMethod;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodCallback;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.gen.mh.webapps.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.opengl.surface.GLSurface;

public class WAEFGCanvas extends NativeView {
    GLSurface surface;

    @NativeMethod("input")
    public void input(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
    }

    public WAEFGCanvas(Context context) {
        super(context);
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        obj = new LayoutParams(-1, -1);
        this.surface = new GLSurface(getContext());
        setInitNeedWait(true);
        this.surface.setInitCallBack(new -$$Lambda$WAEFGCanvas$Sh4AiSX75fMVwxJwYOuB1DfjpXQ());
        this.surface.setLayoutParams(obj);
        addView(this.surface);
    }

    public /* synthetic */ void lambda$onInitialize$0$WAEFGCanvas() {
        if (getViewInitCallBack() != null) {
            getWebViewFragment().loadComplete(2);
            getViewInitCallBack().onInitSuccess();
        }
    }

    @NativeMethod("loadImage")
    public static void loadImage(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        int size = list.size();
        Boolean valueOf = Boolean.valueOf(false);
        String str = "success";
        if (size >= 2) {
            String obj = list.get(0).toString();
            list = list.get(1).toString();
            if (WACacheManager.getInstance().hasHash(obj)) {
                Bitmap loadFromFile = WACacheManager.getInstance().loadFromFile(obj);
                if (loadFromFile != null) {
                    Map hashMap = new HashMap();
                    Map hashMap2 = new HashMap();
                    hashMap.put(str, Boolean.valueOf(true));
                    hashMap.put("size", hashMap2);
                    hashMap2.put("width", Integer.valueOf(loadFromFile.getWidth()));
                    hashMap2.put("height", Integer.valueOf(loadFromFile.getHeight()));
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("hash:");
                    stringBuilder.append(obj);
                    stringBuilder.append(" src:");
                    stringBuilder.append(list);
                    stringBuilder.append(" map:");
                    stringBuilder.append(hashMap.toString());
                    Log.e("loadImage exist", stringBuilder.toString());
                    nativeViewPlugin$NativeView$MethodCallback.run(hashMap);
                } else {
                    list = new HashMap();
                    list.put(str, valueOf);
                    nativeViewPlugin$NativeView$MethodCallback.run(list);
                }
                return;
            }
            Task cacheTask = new CacheTask(obj, list);
            cacheTask.addEvent();
            cacheTask.setStateListener(new -$$Lambda$WAEFGCanvas$7g-8CfJzk5V_-CvWT56FW4DEf8o(obj, list, nativeViewPlugin$NativeView$MethodCallback));
        } else {
            list = new HashMap();
            list.put(str, valueOf);
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    }

    static /* synthetic */ void lambda$loadImage$1(String str, String str2, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback, int i, int i2) {
        Map hashMap = new HashMap();
        Map hashMap2 = new HashMap();
        hashMap.put("success", Boolean.valueOf(true));
        hashMap.put("size", hashMap2);
        hashMap2.put("width", Integer.valueOf(i));
        hashMap2.put("height", Integer.valueOf(i2));
        i = new StringBuilder();
        i.append("hash:");
        i.append(str);
        i.append(" src:");
        i.append(str2);
        i.append(" map:");
        i.append(hashMap.toString());
        Log.e("loadImage", i.toString());
        nativeViewPlugin$NativeView$MethodCallback.run(hashMap);
    }

    @NativeMethod("draw")
    public void draw(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        this.surface.input(list.get(0).toString());
        this.surface.nativeDraw();
        nativeViewPlugin$NativeView$MethodCallback.run(null);
    }

    @NativeMethod("getResult")
    public void getResult(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ppp:");
        stringBuilder.append(list.get(0).toString());
        Logger.e(stringBuilder.toString());
        list = this.surface.nativeGetResult(list.get(0).toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("result:");
        stringBuilder.append(list);
        Logger.e(stringBuilder.toString());
        nativeViewPlugin$NativeView$MethodCallback.run(list);
    }

    @NativeMethod("getImageData")
    public void getImageData(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        this.surface.getImageData(new float[]{Float.valueOf(list.get(0).toString()).floatValue(), Float.valueOf(list.get(1).toString()).floatValue(), Float.valueOf(list.get(2).toString()).floatValue(), Float.valueOf(list.get(3).toString()).floatValue()});
        nativeViewPlugin$NativeView$MethodCallback.run("success");
    }

    @NativeMethod("setup")
    public void setup(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        Logger.e("setup1", list.toString());
        list = this.surface.nativeSetup(list.get(0).toString(), list.get(1), list.size() >= 3 ? (String) list.get(2) : "");
        Logger.e("setup result", list);
        nativeViewPlugin$NativeView$MethodCallback.run(list);
    }

    @NativeMethod("post")
    public void post(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        this.surface.input(list.get(0).toString());
        nativeViewPlugin$NativeView$MethodCallback.run(null);
    }

    @NativeMethod("setWidth")
    public void setWidth(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        int dip2px = GLSurface.dip2px(getContext(), (float) ((Number) list.get(0)).intValue());
        this.surface.nativeSetWidth(((Number) list.get(0)).intValue());
        getWebViewFragment().getActivity().runOnUiThread(new -$$Lambda$WAEFGCanvas$d9hI25AQOdO6E1faj46ZUo3s8do(this, dip2px));
        nativeViewPlugin$NativeView$MethodCallback.run(Boolean.valueOf(true));
    }

    public /* synthetic */ void lambda$setWidth$2$WAEFGCanvas(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    @NativeMethod("setHeight")
    public void setHeight(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        int dip2px = GLSurface.dip2px(getContext(), (float) ((Number) list.get(0)).intValue());
        this.surface.nativeSetHeight(((Number) list.get(0)).intValue());
        getWebViewFragment().getActivity().runOnUiThread(new -$$Lambda$WAEFGCanvas$TFcvg91JXnm9KLw2wNCjtUq1hG8(this, dip2px));
        nativeViewPlugin$NativeView$MethodCallback.run(Boolean.valueOf(true));
    }

    public /* synthetic */ void lambda$setHeight$3$WAEFGCanvas(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.height = i;
        setLayoutParams(layoutParams);
    }

    public void onDestroy() {
        super.onDestroy();
        GLSurface gLSurface = this.surface;
        if (gLSurface != null) {
            gLSurface.onDestroy();
        }
    }
}
