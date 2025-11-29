package com.p262mh.webappStart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.mh.webappStart.MyNativeView */
/* loaded from: classes4.dex */
public class MyNativeView extends NativeViewPlugin.NativeView {

    /* renamed from: a */
    private NativeViewPlugin.NativeView.MethodHandler f26416a = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.mh.webappStart.MyNativeView.1
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            Toast.makeText(MyNativeView.this.getContext(), "1111111", 0).show();
            methodCallback.run(hashMap);
        }
    };

    public MyNativeView(Context context) {
        super(context);
        registerMethod("test", this.f26416a);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        LayoutInflater.from(getContext()).inflate(C5201R.C5205layout.web_sdk_wx_modal, (ViewGroup) this, true);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void sendEvent(Object obj, JSResponseListener jSResponseListener) {
        super.sendEvent(obj, jSResponseListener);
    }
}
