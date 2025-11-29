package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.util.Log;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.ImageSrcParamsBean;
import com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.C8249h;
import com.p262mh.webappStart.util.bean.C8228a;
import com.umeng.socialize.net.dplus.C16398a;
import io.fabric.sdk.android.services.settings.C17720u;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetImageInfoImpl */
/* loaded from: classes4.dex */
public class GetImageInfoImpl extends BasePluginImpl<ImageSrcParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ImageSrcParamsBean imageSrcParamsBean, final Plugin.AbstractC5681b bVar) {
        final HashMap hashMap = new HashMap();
        if (imageSrcParamsBean.getSrc().startsWith(C17720u.f56329b)) {
            C8228a a = C8249h.m43338a(iWebFragmentController.realPath(imageSrcParamsBean.getSrc()));
            String str = this.TAG;
            Log.e(str, "imageInfo:" + a);
            hashMap.put(C16398a.f51290X, Boolean.valueOf(a != null));
            hashMap.put("width", Integer.valueOf(a.m43392a()));
            hashMap.put("height", Integer.valueOf(a.m43389b()));
            hashMap.put("orientation", a.m43386c());
            hashMap.put("type", a.m43384d());
            bVar.response(hashMap);
            return;
        }
        C8249h.m43341a(iWebFragmentController.getContext(), imageSrcParamsBean.getSrc(), new CommonCallBack<C8228a>() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetImageInfoImpl.1
            public void onResult(C8228a aVar) {
                String str2 = GetImageInfoImpl.this.TAG;
                Log.e(str2, "imageInfo:" + aVar);
                hashMap.put(C16398a.f51290X, Boolean.valueOf(aVar != null));
                hashMap.put("width", Integer.valueOf(aVar.m43392a()));
                hashMap.put("height", Integer.valueOf(aVar.m43389b()));
                hashMap.put("orientation", aVar.m43386c());
                hashMap.put("type", aVar.m43384d());
                bVar.response(hashMap);
            }

            @Override // com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack
            public void onFailure(Exception exc) {
                hashMap.put(C16398a.f51290X, false);
                hashMap.put("complete", true);
                bVar.response(hashMap);
            }
        });
    }
}
