package com.p048mh.webappStart.android_plugin_impl.plugins.plugin;

import com.gen.p031mh.webapps.Plugin;
import com.p048mh.webappStart.android_plugin_impl.beans.CompressImageParamsBean;
import com.p048mh.webappStart.android_plugin_impl.beans.ImagePathParamsBean;
import com.p048mh.webappStart.android_plugin_impl.beans.ImageSrcParamsBean;
import com.p048mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.CompressImageImpl;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetImageInfoImpl;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWebViewFragmentImpl;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.SaveImageToPhotosAlbumImpl;
import com.p048mh.webappStart.util.GsonUtil;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin.DMImagePlugin */
/* loaded from: classes8.dex */
public class DMImagePlugin extends BasePlugin {
    public DMImagePlugin() {
        super("image.tools");
    }

    private void compressImage(String str, Plugin.PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(CompressImageImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, (Class<Object>) CompressImageParamsBean.class), pluginCallback);
    }

    private void getImageInfo(String str, Plugin.PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(GetImageInfoImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, (Class<Object>) ImageSrcParamsBean.class), pluginCallback);
    }

    private void saveImage(String str, Plugin.PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(SaveImageToPhotosAlbumImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, (Class<Object>) ImagePathParamsBean.class), pluginCallback);
    }

    private void saveVideo(String str, Plugin.PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(SaveImageToPhotosAlbumImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, (Class<Object>) ImagePathParamsBean.class), pluginCallback);
    }

    private void previewImage(String str, Plugin.PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(PreviewImageOnWebViewFragmentImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, (Class<Object>) PreviewImageParamsBean.class), pluginCallback);
    }
}
