package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.graphics.BitmapFactory;
import android.util.Log;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.CompressImageParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.C8249h;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.CompressImageImpl */
/* loaded from: classes4.dex */
public class CompressImageImpl extends BasePluginImpl<CompressImageParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, CompressImageParamsBean compressImageParamsBean, Plugin.AbstractC5681b bVar) {
        doAction(iWebFragmentController, compressImageParamsBean, bVar);
    }

    public void doAction(IWebFragmentController iWebFragmentController, CompressImageParamsBean compressImageParamsBean, Plugin.AbstractC5681b bVar) {
        String realPath;
        String str;
        HashMap hashMap = new HashMap();
        try {
            boolean a = C8249h.m43339a(BitmapFactory.decodeFile(iWebFragmentController.realPath(compressImageParamsBean.getSrc())), new File(iWebFragmentController.getTempDir().getAbsolutePath() + File.separator + "dm_" + System.currentTimeMillis() + new File(realPath).getName()), compressImageParamsBean.getQuality());
            hashMap.put("tempFilePath", "tmp:///" + str.replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
            hashMap.put(C16398a.f51290X, Boolean.valueOf(a));
            hashMap.put("complete", true);
            Log.e(this.TAG, "tempFilePath: tmp:///" + str.replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
            bVar.response(hashMap);
        } catch (Exception e) {
            e.printStackTrace();
            hashMap.put(C16398a.f51290X, false);
            hashMap.put("complete", true);
            bVar.response(hashMap);
        }
    }
}
