package com.gen.mh.webapps.container;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.container.Container.-CC;
import com.gen.mh.webapps.listener.AppController;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.pugins.ClosePlugin;
import com.gen.mh.webapps.pugins.CommonJSPlugin;
import com.gen.mh.webapps.pugins.CompletePlugin;
import com.gen.mh.webapps.pugins.HrefPlugin;
import com.gen.mh.webapps.pugins.NativeViewPlugin;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.gen.mh.webapps.pugins.RequestPlugin;
import com.gen.mh.webapps.pugins.ResponsePlugin;
import com.gen.mh.webapps.pugins.ServerPlugin;
import com.gen.mh.webapps.pugins.SettingsPlugin;
import com.gen.mh.webapps.pugins.StoragePlugin;
import com.gen.mh.webapps.pugins.SystemInfoPlugin;
import com.gen.mh.webapps.pugins.WorkPlugin;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.UnityPlugin;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.webEngine.WebEngine;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

public abstract class BaseContainerFragment extends Fragment implements Executor, Container {
    protected NativeViewPlugin nativeViewPlugin;
    protected Hashtable<String, Plugin> plugins = new Hashtable();
    protected ResponsePlugin responsePlugin;
    protected ServerPlugin serverPlugin;
    protected UnityPlugin unityPlugin;
    protected IWebFragmentController webFragmentController;
    protected NativeViewPlugin workerNativeViewPlugin;
    protected UnityPlugin workerUnityPlugin;

    public void close() {
    }

    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
    }

    public /* synthetic */ AppController getAppController() {
        return -CC.$default$getAppController(this);
    }

    public List<Runnable> getRunnable() {
        return null;
    }

    public WebEngine getWebEngine() {
        return null;
    }

    public /* synthetic */ void initWorkUnity() {
        -CC.$default$initWorkUnity(this);
    }

    public void initializerUnitObject() {
    }

    public void onBackPressed() {
    }

    public void processConfigs(Map map) {
    }

    public Fragment provideFragment() {
        return this;
    }

    public void releaseRunnableList() {
    }

    public void start(String str, String str2) {
    }

    public void setWebFragmentController(IWebFragmentController iWebFragmentController) {
        this.webFragmentController = iWebFragmentController;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    public <T extends NativeView> void registerNativeView(Class<T> cls, String str) {
        getNativeViewPlugin().registerNativeView(cls, str);
    }

    public <T extends Unity> void registerUnity(Class<T> cls, String str) {
        getUnityPlugin().registerUnity(cls, str);
    }

    public NativeViewPlugin getNativeViewPlugin() {
        if (this.nativeViewPlugin == null) {
            this.nativeViewPlugin = new NativeViewPlugin();
        }
        return this.nativeViewPlugin;
    }

    public UnityPlugin getUnityPlugin() {
        if (this.unityPlugin == null) {
            this.unityPlugin = new UnityPlugin();
            Logger.e("unityPlugin init");
        }
        return this.unityPlugin;
    }

    public void registerObject(Unity unity, String str) {
        getUnityPlugin().registerObject(unity, str);
    }

    public NativeViewPlugin getWorkerNativeViewPlugin() {
        if (this.workerNativeViewPlugin == null) {
            this.workerNativeViewPlugin = new NativeViewPlugin();
        }
        return this.workerNativeViewPlugin;
    }

    public UnityPlugin getWorkerUnityPlugin() {
        if (this.workerUnityPlugin == null) {
            this.workerUnityPlugin = new UnityPlugin();
        }
        return this.workerUnityPlugin;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    public ServerPlugin getServerPlugin() {
        if (this.serverPlugin == null) {
            this.serverPlugin = new ServerPlugin();
        }
        return this.serverPlugin;
    }

    public void registerPlugin(Plugin plugin) {
        plugin.webViewFragment = this.webFragmentController;
        plugin.executor = this;
        this.plugins.put(plugin.getName(), plugin);
    }

    public Hashtable<String, Plugin> getPlugins() {
        return this.plugins;
    }

    public void initWorkPlugin(Hashtable<String, Plugin> hashtable, Executor executor, String str) {
        registerWorkerPlugin(new RequestPlugin(), hashtable, executor);
        registerWorkerPlugin(new HrefPlugin(), hashtable, executor);
        registerWorkerPlugin(getWorkerNativeViewPlugin(), hashtable, executor);
    }

    public void registerWorkerPlugin(Plugin plugin, Hashtable<String, Plugin> hashtable, Executor executor) {
        plugin.webViewFragment = this.webFragmentController;
        plugin.executor = executor;
        hashtable.put(plugin.getName(), plugin);
    }

    public void initializerPlugins() {
        Logger.e("initializerPlugins");
        Plugin responsePlugin = new ResponsePlugin();
        this.responsePlugin = responsePlugin;
        registerPlugin(responsePlugin);
        registerPlugin(new CompletePlugin());
        registerPlugin(new CommonJSPlugin());
        registerPlugin(new StoragePlugin());
        registerPlugin(new SettingsPlugin());
        registerPlugin(new RequestPlugin());
        registerPlugin(new HrefPlugin());
        registerPlugin(new SystemInfoPlugin());
        registerPlugin(new ClosePlugin());
        registerPlugin(getNativeViewPlugin());
        registerPlugin(getUnityPlugin());
        registerPlugin(new WorkPlugin());
        registerPlugin(getServerPlugin());
    }
}
