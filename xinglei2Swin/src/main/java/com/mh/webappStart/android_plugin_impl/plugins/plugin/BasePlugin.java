package com.mh.webappStart.android_plugin_impl.plugins.plugin;

import android.app.Activity;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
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

public class BasePlugin extends Plugin {
    protected final String TAG = getClass().getSimpleName();
    protected String callType;
    protected Activity mActivity;

    protected BasePlugin(String str) {
        super(str);
    }

    public void process(String str, PluginCallback pluginCallback) {
        String str2 = this.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("process1: ");
        stringBuilder.append(str);
        Logger.i(str2, stringBuilder.toString());
        this.mActivity = getWebViewFragment().getActivity();
        processAfterEscape(str, pluginCallback);
    }

    public void processAfterEscape(String str, PluginCallback pluginCallback) {
        this.callType = ((BasePluginParamsBean) GsonUtil.getInstance().fromJson(str, BasePluginParamsBean.class)).getCall();
        try {
            ReflectManger.invokeMethod(getClass(), this, this.callType, new Class[]{String.class, PluginCallback.class}, new Object[]{str, pluginCallback});
        } catch (String str2) {
            str2.printStackTrace();
            str2 = new HashMap();
            str2.put("success", Boolean.valueOf(false));
            str2.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
            pluginCallback.response(str2);
        }
    }

    protected BasePluginImpl getBasePluginImpl(Class cls) throws InstantiationException, IllegalAccessException {
        BasePluginImpl basePluginImpl = (BasePluginImpl) CachedImplsMapManager.getInstance().getImplsContainer().get(this.callType);
        if (basePluginImpl != null) {
            return basePluginImpl;
        }
        basePluginImpl = (BasePluginImpl) cls.newInstance();
        basePluginImpl.setExecutor(this.executor);
        CachedImplsMapManager.getInstance().getImplsContainer().put(this.callType, basePluginImpl);
        return basePluginImpl;
    }

    protected BasePluginImpl getBasePairSharePluginImpl(Class cls, boolean z) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        Object stringBuilder;
        String str = "on_off_";
        StringBuilder stringBuilder2;
        if (this.callType.startsWith(DebugKt.DEBUG_PROPERTY_VALUE_ON)) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(this.callType.substring(2));
            stringBuilder = stringBuilder2.toString();
        } else if (this.callType.startsWith(DebugKt.DEBUG_PROPERTY_VALUE_OFF)) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(this.callType.substring(3));
            stringBuilder = stringBuilder2.toString();
        } else {
            str = "start_stop_";
            if (this.callType.startsWith(TtmlNode.START)) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(this.callType.substring(5));
                stringBuilder = stringBuilder2.toString();
            } else if (this.callType.startsWith("stop")) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(this.callType.substring(4));
                stringBuilder = stringBuilder2.toString();
            } else {
                str = "show_hide_";
                if (this.callType.startsWith("show")) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str);
                    stringBuilder2.append(this.callType.substring(4));
                    stringBuilder = stringBuilder2.toString();
                } else if (this.callType.startsWith("hide")) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str);
                    stringBuilder2.append(this.callType.substring(4));
                    stringBuilder = stringBuilder2.toString();
                } else {
                    z = new StringBuilder();
                    z.append("illegal OnOff calltype:");
                    z.append(this.callType);
                    throw new IllegalArgumentException(z.toString());
                }
            }
        }
        BasePluginImpl basePluginImpl = (BasePluginImpl) CachedImplsMapManager.getInstance().getImplsContainer().get(stringBuilder);
        if (basePluginImpl == null) {
            basePluginImpl = (BasePluginImpl) cls.getConstructor(new Class[]{Boolean.class}).newInstance(new Object[]{Boolean.valueOf(z)});
            CachedImplsMapManager.getInstance().getImplsContainer().put(stringBuilder, basePluginImpl);
        } else {
            ((BasePairSharePluginImpl) basePluginImpl).setOn(z);
        }
        basePluginImpl.setExecutor(getExecutor());
        return basePluginImpl;
    }

    public void unload() {
        super.unload();
        if (this.mActivity != null) {
            this.mActivity = null;
        }
    }
}
