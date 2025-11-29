package com.p262mh.webappStart.android_plugin_impl.plugins.plugin;

import android.app.Activity;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.p262mh.webappStart.android_plugin_impl.beans.base.BasePluginParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.C8248g;
import com.p262mh.webappStart.util.C8260l;
import com.umeng.socialize.net.dplus.C16398a;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin.BasePlugin */
/* loaded from: classes4.dex */
public class BasePlugin extends Plugin {
    protected final String TAG = getClass().getSimpleName();
    protected String callType;
    protected Activity mActivity;

    /* JADX INFO: Access modifiers changed from: protected */
    public BasePlugin(String str) {
        super(str);
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        String str2 = this.TAG;
        Logger.m51440i(str2, "process1: " + str);
        this.mActivity = getWebViewFragment().getActivity();
        processAfterEscape(str, bVar);
    }

    public void processAfterEscape(String str, Plugin.AbstractC5681b bVar) {
        this.callType = ((BasePluginParamsBean) C8248g.m43343a().fromJson(str, (Class<Object>) BasePluginParamsBean.class)).getCall();
        try {
            C8260l.m43323a(getClass(), this, this.callType, new Class[]{String.class, Plugin.AbstractC5681b.class}, new Object[]{str, bVar});
        } catch (Exception e) {
            e.printStackTrace();
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            hashMap.put("complete", true);
            bVar.response(hashMap);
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
        if (this.callType.startsWith("on")) {
            str = "on_off_" + this.callType.substring(2);
        } else if (this.callType.startsWith("off")) {
            str = "on_off_" + this.callType.substring(3);
        } else if (this.callType.startsWith(C6639b.f21503L)) {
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

    @Override // com.gen.p172mh.webapps.Plugin
    public void unload() {
        super.unload();
        if (this.mActivity != null) {
            this.mActivity = null;
        }
    }
}
