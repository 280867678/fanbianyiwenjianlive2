package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.p076mh.webappStart.android_plugin_impl.beans.CompressImageParamsBean;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p076mh.webappStart.util.ImgUtils;
import java.io.File;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.CompressImageImpl */
public class CompressImageImpl extends BasePluginImpl<CompressImageParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, CompressImageParamsBean compressImageParamsBean, Plugin.PluginCallback pluginCallback) {
        doAction(iWebFragmentController, compressImageParamsBean, pluginCallback);
    }

    public void doAction(IWebFragmentController iWebFragmentController, CompressImageParamsBean compressImageParamsBean, Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        String realPath = iWebFragmentController.realPath(compressImageParamsBean.getSrc());
        Bitmap decodeFile = BitmapFactory.decodeFile(realPath);
        String str = iWebFragmentController.getTempDir().getAbsolutePath() + File.separator + "dm_" + System.currentTimeMillis() + new File(realPath).getName();
        try {
            boolean qualityCompress = ImgUtils.qualityCompress(decodeFile, new File(str), compressImageParamsBean.getQuality());
            hashMap.put("tempFilePath", "tmp:///" + str.replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
            hashMap.put("success", Boolean.valueOf(qualityCompress));
            hashMap.put("complete", true);
            Log.e(this.TAG, "tempFilePath: tmp:///" + str.replace(iWebFragmentController.getTempDir().getAbsolutePath(), ""));
            pluginCallback.response(hashMap);
        } catch (Exception e) {
            e.printStackTrace();
            hashMap.put("success", false);
            hashMap.put("complete", true);
            pluginCallback.response(hashMap);
        }
    }
}
