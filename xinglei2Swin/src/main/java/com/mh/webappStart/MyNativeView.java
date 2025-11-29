package com.mh.webappStart;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.Toast;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodCallback;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodHandler;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import java.util.HashMap;
import java.util.List;

public class MyNativeView extends NativeView {
    private NativeViewPlugin$NativeView$MethodHandler test = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            Toast.makeText(MyNativeView.this.getContext(), "1111111", 0).show();
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };

    public MyNativeView(Context context) {
        super(context);
        registerMethod("test", this.test);
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        LayoutInflater.from(getContext()).inflate(R.layout.web_sdk_wx_modal, this, true);
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void sendEvent(Object obj, JSResponseListener jSResponseListener) {
        super.sendEvent(obj, jSResponseListener);
    }
}
