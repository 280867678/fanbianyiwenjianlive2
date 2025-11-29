package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.CompressImageParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.ImgUtils;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class CompressImageImpl extends BasePluginImpl<CompressImageParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, CompressImageParamsBean compressImageParamsBean, PluginCallback pluginCallback) {
        doAction(iWebFragmentController, compressImageParamsBean, pluginCallback);
    }

    public void doAction(IWebFragmentController iWebFragmentController, CompressImageParamsBean compressImageParamsBean, PluginCallback pluginCallback) {
        CharSequence charSequence = "";
        String str = PlayRecord.FLOW_TAG_COMPLETE;
        String str2 = "success";
        Map hashMap = new HashMap();
        String realPath = iWebFragmentController.realPath(compressImageParamsBean.getSrc());
        Bitmap decodeFile = BitmapFactory.decodeFile(realPath);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(iWebFragmentController.getTempDir().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("dm_");
        stringBuilder.append(System.currentTimeMillis());
        stringBuilder.append(new File(realPath).getName());
        realPath = stringBuilder.toString();
        try {
            compressImageParamsBean = ImgUtils.qualityCompress(decodeFile, new File(realPath), compressImageParamsBean.getQuality());
            stringBuilder = new StringBuilder();
            stringBuilder.append("tmp:///");
            stringBuilder.append(realPath.replace(iWebFragmentController.getTempDir().getAbsolutePath(), charSequence));
            hashMap.put("tempFilePath", stringBuilder.toString());
            hashMap.put(str2, Boolean.valueOf(compressImageParamsBean));
            hashMap.put(str, Boolean.valueOf(true));
            compressImageParamsBean = this.TAG;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("tempFilePath: tmp:///");
            stringBuilder2.append(realPath.replace(iWebFragmentController.getTempDir().getAbsolutePath(), charSequence));
            Log.e(compressImageParamsBean, stringBuilder2.toString());
            pluginCallback.response(hashMap);
        } catch (IWebFragmentController iWebFragmentController2) {
            iWebFragmentController2.printStackTrace();
            hashMap.put(str2, Boolean.valueOf(null));
            hashMap.put(str, Boolean.valueOf(true));
            pluginCallback.response(hashMap);
        }
    }
}
