package com.mh.webappStart.android_plugin_impl.plugins.plugin;

import android.app.Activity;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.utils.Logger;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mh.webappStart.android_plugin_impl.beans.base.BasePluginParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.GsonUtil;
import com.mh.webappStart.util.ReflectManger;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import kotlinx.coroutines.DebugKt;

/* loaded from: classes8.dex */
public class BasePlugin extends Plugin {
    protected final String TAG = getClass().getSimpleName();
    protected String callType;
    protected Activity mActivity;

    /* JADX INFO: Access modifiers changed from: protected */
    public BasePlugin(String str) {
        super(str);
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        String str2 = this.TAG;
        Logger.i(str2, "process1: " + str);
        this.mActivity = getWebViewFragment().getActivity();
        processAfterEscape(str, pluginCallback);
    }

    public void processAfterEscape(String str, Plugin.PluginCallback pluginCallback) {
        this.callType = ((BasePluginParamsBean) GsonUtil.getInstance().fromJson(str, (Class<Object>) BasePluginParamsBean.class)).getCall();
        try {
            ReflectManger.invokeMethod(getClass(), this, this.callType, new Class[]{String.class, Plugin.PluginCallback.class}, new Object[]{str, pluginCallback});
        } catch (Exception e) {
            e.printStackTrace();
            HashMap hashMap = new HashMap();
            hashMap.put("success", false);
            hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, true);
            pluginCallback.response(hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BasePluginImpl getBasePluginImpl(Class cls) throws InstantiationException, IllegalAccessException {
        BasePluginImpl basePluginImpl = CachedImplsMapManager.getInstance().getImplsContainer().get(this.callType);
        if (basePluginImpl != null) {
            return basePluginImpl;
        }
        BasePluginImpl basePluginImpl2 = (BasePluginImpl) cls.newInstance();
        basePluginImpl2.setExecutor(this.executor);
        CachedImplsMapManager.getInstance().getImplsContainer().put(this.callType, basePluginImpl2);
        return basePluginImpl2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BasePluginImpl getBasePairSharePluginImpl(Class cls, boolean z) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        String str;
        if (this.callType.startsWith(DebugKt.DEBUG_PROPERTY_VALUE_ON)) {
            str = "on_off_" + this.callType.substring(2);
        } else if (this.callType.startsWith(DebugKt.DEBUG_PROPERTY_VALUE_OFF)) {
            str = "on_off_" + this.callType.substring(3);
        } else if (this.callType.startsWith(TtmlNode.START)) {
            str = "start_stop_" + this.callType.substring(5);
        } else if (this.callType.startsWith("stop")) {
            str = "start_stop_" + this.callType.substring(4);
        } else if (this.callType.startsWith("show")) {
            str = "show_hide_" + this.callType.substring(4);
        } else if (this.callType.startsWith("hide")) {
            str = "show_hide_" + this.callType.substring(4);
        } else {
            throw new IllegalArgumentException("illegal OnOff calltype:" + this.callType);
        }
        BasePluginImpl basePluginImpl = CachedImplsMapManager.getInstance().getImplsContainer().get(str);
        if (basePluginImpl == null) {
            basePluginImpl = (BasePluginImpl) cls.getConstructor(Boolean.class).newInstance(Boolean.valueOf(z));
            CachedImplsMapManager.getInstance().getImplsContainer().put(str, basePluginImpl);
        } else {
            ((BasePairSharePluginImpl) basePluginImpl).setOn(z);
        }
        basePluginImpl.setExecutor(getExecutor());
        return basePluginImpl;
    }

    @Override // com.gen.mh.webapps.Plugin
    public void unload() {
        super.unload();
        if (this.mActivity != null) {
            this.mActivity = null;
        }
    }
}
