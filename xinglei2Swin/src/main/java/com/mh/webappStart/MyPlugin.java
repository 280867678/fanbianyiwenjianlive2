package com.mh.webappStart;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.beans.ShowLoadingParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.base.BasePluginParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.LoadingImpl;
import com.mh.webappStart.util.GsonUtil;

public class MyPlugin extends Plugin {
    private LoadingImpl loadingImpl;

    public MyPlugin() {
        super("demo");
    }

    public void process(String str, PluginCallback pluginCallback) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("process: ");
        stringBuilder.append(str);
        Logger.i("MyPlugin", stringBuilder.toString());
        str = ((BasePluginParamsBean) GsonUtil.getInstance().fromJson(str, BasePluginParamsBean.class)).getCall();
        if ("test1".equals(str)) {
            test1(pluginCallback);
        } else if ("test2".equals(str) != null) {
            test2(pluginCallback);
        }
    }

    private void test2(PluginCallback pluginCallback) {
        testHideLoading(pluginCallback);
    }

    private void test1(PluginCallback pluginCallback) {
        testShowLoading(pluginCallback);
    }

    private void testShowLoading(PluginCallback pluginCallback) {
        ShowLoadingParamsBean showLoadingParamsBean = new ShowLoadingParamsBean();
        showLoadingParamsBean.setTitle("万达附近啊");
        this.loadingImpl = new LoadingImpl(Boolean.valueOf(true));
        this.loadingImpl.action(getWebViewFragment(), showLoadingParamsBean, pluginCallback);
    }

    private void testHideLoading(PluginCallback pluginCallback) {
        BasePairSharePluginImpl basePairSharePluginImpl = this.loadingImpl;
        if (basePairSharePluginImpl != null) {
            basePairSharePluginImpl.setOn(false);
            this.loadingImpl.action(getWebViewFragment(), null, pluginCallback);
        }
    }
}
