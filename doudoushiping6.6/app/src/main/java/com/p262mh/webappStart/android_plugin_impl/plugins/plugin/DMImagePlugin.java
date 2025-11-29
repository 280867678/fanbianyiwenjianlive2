package com.p262mh.webappStart.android_plugin_impl.plugins.plugin;

import com.gen.p172mh.webapps.Plugin;
import com.p262mh.webappStart.android_plugin_impl.beans.CompressImageParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.ImagePathParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.ImageSrcParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.CompressImageImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetImageInfoImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWebViewFragmentImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.SaveImageToPhotosAlbumImpl;
import com.p262mh.webappStart.util.C8248g;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin.DMImagePlugin */
/* loaded from: classes4.dex */
public class DMImagePlugin extends BasePlugin {
    public DMImagePlugin() {
        super("image.tools");
    }

    private void compressImage(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(CompressImageImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) CompressImageParamsBean.class), bVar);
    }

    private void getImageInfo(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(GetImageInfoImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ImageSrcParamsBean.class), bVar);
    }

    private void saveImage(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(SaveImageToPhotosAlbumImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ImagePathParamsBean.class), bVar);
    }

    private void saveVideo(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(SaveImageToPhotosAlbumImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ImagePathParamsBean.class), bVar);
    }

    private void previewImage(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(PreviewImageOnWebViewFragmentImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) PreviewImageParamsBean.class), bVar);
    }
}
