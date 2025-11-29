package com.gen.mh.webapps.server.worker;

import android.os.Handler;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alipay.sdk.widget.j;
import com.eclipsesource.v8.JavaCallback;
import com.eclipsesource.v8.JavaVoidCallback;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.utils.V8ObjectUtils;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.build.Panel;
import com.gen.mh.webapps.listener.AppController;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.modules.Page;
import com.gen.mh.webapps.server.HandlerExecutor;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.utils.Utils.ENCODE_TYPE;
import com.gen.mh.webapps.webEngine.WebEngine;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.CountDownLatch;

public class AppRuntime extends Worker {
    public static final String APP_JS = "/app/app.js";
    JavaVoidCallback _onCreate = new JavaVoidCallback() {
        public void invoke(V8Object v8Object, V8Array v8Array) {
            v8Object = AppRuntime.this;
            String str = "data";
            String str2 = "_selectComponent";
            String str3 = "_setData";
            if (!v8Object.isPage) {
                v8Object = v8Object.runtime.getObject("map");
                v8Array = v8Array.getObject(0);
                Map hashMap = new HashMap();
                String str4 = "id";
                final String string = v8Object.getString(str4);
                String str5 = "input";
                hashMap.put(str5, AppRuntime.this.mGson.fromJson(v8Object.get(str5).toString(), Map.class));
                hashMap.put(str4, string);
                String str6 = "path";
                hashMap.put(str6, v8Object.get(str6));
                V8Array v8Array2 = new V8Array(AppRuntime.this.runtime);
                v8Array2.push(V8ObjectUtils.toV8Object(AppRuntime.this.runtime, hashMap));
                v8Array.registerJavaMethod(new JavaVoidCallback() {
                    public void invoke(V8Object v8Object, V8Array v8Array) {
                        AppRuntime.this.appController.setComponentData(string, AppRuntime.this.mGson.toJson(V8ObjectUtils.toMap(v8Array.getObject(null))));
                        if (v8Array.length() > 1) {
                            v8Object = v8Array.getObject(1);
                            v8Array = new V8Array(AppRuntime.this.runtime);
                            v8Array.push(AppRuntime.this.runtime);
                            v8Object.executeFunction(NotificationCompat.CATEGORY_CALL, v8Array);
                        }
                    }
                }, str3);
                v8Array.registerJavaMethod(new JavaVoidCallback() {
                    public void invoke(V8Object v8Object, V8Array v8Array) {
                        Logger.e("_selectComponent");
                        v8Object = v8Object.getString("id");
                        Map toMap = V8ObjectUtils.toMap(v8Array.getObject(0));
                        v8Array = v8Array.getBoolean(1);
                        Map hashMap = new HashMap();
                        hashMap.put("component_id", v8Object);
                        hashMap.put("selector", toMap);
                        hashMap.put("all", Boolean.valueOf(v8Array));
                        v8Object = AppRuntime.this;
                        v8Object.appController.selectComponent(v8Object.mGson.toJson(hashMap));
                    }
                }, str2);
                v8Array.registerJavaMethod(new JavaVoidCallback() {
                    public void invoke(V8Object v8Object, V8Array v8Array) {
                    }
                }, "_hrefURL");
                v8Array.executeFunction("_$processInputData", v8Array2);
                v8Array.executeFunction("created", null);
                try {
                    v8Array.executeFunction("attached", null);
                } catch (RuntimeException e) {
                    e.printStackTrace();
                }
                ((Page) AppRuntime.this.pageStack.peek()).getComponents().put(string, v8Array);
                str3 = "_onComponentComplete";
                AppRuntime.this.appController.onCallBack(str3, v8Object.getString(str4), AppRuntime.this.mGson.toJson(V8ObjectUtils.toMap(v8Array).get(str)));
                v8Array.executeFunction("ready", null);
            } else if (v8Array.length() > null) {
                v8Object = v8Array.getObject(0);
                ((Page) AppRuntime.this.pageStack.peek()).setPage(v8Object);
                v8Array = AppRuntime.this;
                v8Array.appController.handlePageData(v8Array.currentPageUrl, v8Array.mGson.toJson(V8ObjectUtils.toMap(v8Object).get(str)));
                v8Object.registerJavaMethod(AppRuntime.this.pageSetData, str3);
                v8Object.registerJavaMethod(new JavaVoidCallback() {
                    public void invoke(V8Object v8Object, V8Array v8Array) {
                        Logger.e("_selectComponent");
                    }
                }, str2);
            }
        }
    };
    AppController appController;
    Handler appHandler;
    String currentPageUrl;
    JavaCallback getCurrentPages = new JavaCallback() {
        public Object invoke(V8Object v8Object, V8Array v8Array) {
            v8Object = new V8Array(AppRuntime.this.runtime);
            for (Object obj : AppRuntime.this.pageStack.toArray()) {
                v8Object.push(((Page) obj).getPage());
            }
            return v8Object;
        }
    };
    boolean isPage = null;
    Gson mGson;
    JavaCallback navigateTo = new JavaCallback() {
        public Object invoke(V8Object v8Object, V8Array v8Array) {
            return V8ObjectUtils.toV8Array(AppRuntime.this.runtime, Arrays.asList(AppRuntime.this.pageStack.toArray()));
        }
    };
    List<String> pageList;
    JavaVoidCallback pageSetData = new JavaVoidCallback() {
        public void invoke(V8Object v8Object, V8Array v8Array) {
            AppRuntime.this.appController.setData(AppRuntime.this.mGson.toJson(V8ObjectUtils.toMap(v8Array.getObject(null))));
            v8Object = v8Array.getObject(1);
            v8Array = new V8Array(AppRuntime.this.runtime);
            v8Array.push(AppRuntime.this.runtime);
            v8Object.executeFunction(NotificationCompat.CATEGORY_CALL, v8Array);
        }
    };
    Stack<Page> pageStack = new Stack();

    public AppRuntime(IWebFragmentController iWebFragmentController, Handler handler, AppController appController) {
        super(iWebFragmentController);
        this.appHandler = handler;
        this.appController = appController;
        this.mGson = new Gson();
    }

    public File loadFileFromUrl(String str) {
        try {
            URL url = new URL(str);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.webViewFragment.getWorkPath());
            stringBuilder.append(url.getPath());
            str = new File(stringBuilder.toString().replace(this.webViewFragment.getWorkHost(), ""));
            if (str.exists()) {
                return str;
            }
        } catch (String str2) {
            str2.printStackTrace();
        }
        return null;
    }

    public void start(String str) {
        Logger.e(TtmlNode.START, str);
        str = loadFileFromUrl(str);
        if (str.exists()) {
            HandlerExecutor handlerExecutor = this.handler;
            if (handlerExecutor != null) {
                handlerExecutor.post(new AppRuntime$1(this, str));
            }
        }
    }

    public void onInit() {
        super.onInit();
        this.runtime.executeScript("console.warn('hello error')");
    }

    public void onReady(V8 v8) {
        v8.registerJavaMethod(this._onCreate, "_onCreate");
        v8.registerJavaMethod(this.getCurrentPages, "getCurrentPages");
        v8.registerJavaMethod(this.navigateTo, "navigateTo");
    }

    public void initDefault() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.webViewFragment.getDefaultsPath());
        stringBuilder.append(APP_JS);
        File file = new File(stringBuilder.toString());
        List createWorkerBaseFile = createWorkerBaseFile();
        if (file.exists()) {
            createWorkerBaseFile.add(file);
        }
        for (int i = 0; i < createWorkerBaseFile.size(); i++) {
            executeFromPath(((File) createWorkerBaseFile.get(i)).getAbsolutePath());
        }
    }

    public void beforeExecute(File file) {
        super.beforeExecute(file);
        this.runtime.executeScript("global = self = this; exports = {};navigator = null;");
    }

    public void afterExecute(File file) {
        startLoad();
    }

    private void startLoad() {
        loadPage((String) this.pageList.get(0), new HashMap());
    }

    public /* synthetic */ void lambda$loadPage$0$AppRuntime(String str) {
        this.appController.checkTabBar(str);
    }

    public void loadPage(String str, Map<String, Object> map) {
        this.appHandler.post(new -$$Lambda$AppRuntime$FQIGQiMXZv8q_07y1BjrBqul5SQ(this, str));
        this.handler.post(new -$$Lambda$AppRuntime$RXhuG-7xhMZNuUOm7ZRpaczpfSI(this, str, map));
    }

    public /* synthetic */ void lambda$loadPage$1$AppRuntime(String str, Map map) {
        String stringBuilder;
        StringBuilder stringBuilder2;
        V8Object v8Object;
        V8Array v8Array;
        this.isPage = true;
        String str2 = ".js";
        String str3 = "http://";
        String str4 = "";
        StringBuilder stringBuilder3;
        StringBuilder stringBuilder4;
        if (str.startsWith(File.separator)) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str3);
            stringBuilder3.append(ResourcesLoader.WORK_HOST);
            stringBuilder3.append(str);
            stringBuilder = stringBuilder3.toString();
            stringBuilder4 = new StringBuilder();
            stringBuilder4.append(this.webViewFragment.getWorkPath());
            stringBuilder4.append(str);
            stringBuilder4.append(str2);
            str = stringBuilder4.toString();
        } else if (this.currentPageUrl == null) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str3);
            stringBuilder3.append(ResourcesLoader.WORK_HOST);
            stringBuilder3.append("/");
            stringBuilder3.append(str);
            stringBuilder = stringBuilder3.toString();
            stringBuilder4 = new StringBuilder();
            stringBuilder4.append(this.webViewFragment.getWorkPath());
            stringBuilder4.append(File.separator);
            stringBuilder4.append(str);
            stringBuilder4.append(str2);
            str = stringBuilder4.toString();
        } else {
            try {
                str = new File(new File(((Page) this.pageStack.peek()).getCurrentPath()).getParent(), str).getCanonicalPath();
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str.replace(new File(this.webViewFragment.getWorkPath()).getCanonicalPath(), this.webViewFragment.getWorkPath()));
                stringBuilder3.append(str2);
                stringBuilder = stringBuilder3.toString();
                try {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str3);
                    stringBuilder2.append(ResourcesLoader.WORK_HOST);
                    stringBuilder2.append(str.replace(new File(this.webViewFragment.getWorkPath()).getCanonicalPath(), str4));
                    String str5 = stringBuilder;
                    stringBuilder = stringBuilder2.toString();
                    str = str5;
                } catch (IOException e) {
                    str = e;
                    str.printStackTrace();
                    str = stringBuilder;
                    stringBuilder = str4;
                    v8Object = this.runtime;
                    v8Object.add("query", V8ObjectUtils.toV8Object(v8Object, map));
                    this.runtime.executeScript("global._create_page=true");
                    map = this.runtime;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(" __wxRoute = \"");
                    stringBuilder2.append(str);
                    stringBuilder2.append("\"");
                    map.executeScript(stringBuilder2.toString());
                    if (new File(str).exists() != null) {
                        Logger.e(String.format("no target path %s found", new Object[]{str}));
                    }
                    this.currentPageUrl = stringBuilder;
                    map = new Page();
                    map.setCurrentPath(str);
                    this.pageStack.push(map);
                    str = str.substring(0, str.length() - 3).replace(this.webViewFragment.getWorkPath(), str4);
                    map = this.runtime.executeObjectScript("_$req");
                    v8Array = new V8Array(this.runtime);
                    v8Array.push(this.runtime).push(str).push(str4);
                    map.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array);
                    return;
                }
            } catch (IOException e2) {
                str = e2;
                stringBuilder = str4;
                str.printStackTrace();
                str = stringBuilder;
                stringBuilder = str4;
                v8Object = this.runtime;
                v8Object.add("query", V8ObjectUtils.toV8Object(v8Object, map));
                this.runtime.executeScript("global._create_page=true");
                map = this.runtime;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(" __wxRoute = \"");
                stringBuilder2.append(str);
                stringBuilder2.append("\"");
                map.executeScript(stringBuilder2.toString());
                if (new File(str).exists() != null) {
                    this.currentPageUrl = stringBuilder;
                    map = new Page();
                    map.setCurrentPath(str);
                    this.pageStack.push(map);
                    str = str.substring(0, str.length() - 3).replace(this.webViewFragment.getWorkPath(), str4);
                    map = this.runtime.executeObjectScript("_$req");
                    v8Array = new V8Array(this.runtime);
                    v8Array.push(this.runtime).push(str).push(str4);
                    map.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array);
                    return;
                }
                Logger.e(String.format("no target path %s found", new Object[]{str}));
            }
        }
        v8Object = this.runtime;
        v8Object.add("query", V8ObjectUtils.toV8Object(v8Object, map));
        this.runtime.executeScript("global._create_page=true");
        map = this.runtime;
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(" __wxRoute = \"");
        stringBuilder2.append(str);
        stringBuilder2.append("\"");
        map.executeScript(stringBuilder2.toString());
        if (new File(str).exists() != null) {
            this.currentPageUrl = stringBuilder;
            map = new Page();
            map.setCurrentPath(str);
            this.pageStack.push(map);
            str = str.substring(0, str.length() - 3).replace(this.webViewFragment.getWorkPath(), str4);
            map = this.runtime.executeObjectScript("_$req");
            v8Array = new V8Array(this.runtime);
            v8Array.push(this.runtime).push(str).push(str4);
            map.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array);
            return;
        }
        Logger.e(String.format("no target path %s found", new Object[]{str}));
    }

    public void render(Map map) {
        this.handler.post(new -$$Lambda$AppRuntime$ICcJCvbTdAwcTSULCaQp9CM1jS8(this, map));
    }

    public /* synthetic */ void lambda$render$3$AppRuntime(Map map) {
        String obj = map.get("url").toString();
        Map hashMap = new HashMap();
        hashMap.put("baseUrl", obj);
        map.put("debug", Boolean.valueOf(false));
        hashMap.put("data", renderData(this.mGson.toJson(map)));
        hashMap.put("mimeType", "text/html");
        hashMap.put("encoding", "utf8");
        hashMap.put("historyUrl", obj);
        this.appHandler.post(new -$$Lambda$AppRuntime$5yHb2Hvta6igLZS_Io8t-iSngbQ(this, hashMap));
    }

    public /* synthetic */ void lambda$null$2$AppRuntime(Map map) {
        this.appController.renderPage(map);
    }

    public void onPageReady() {
        this.handler.post(new -$$Lambda$AppRuntime$Ii9_df65govPdGEBUrxKDKz4dDg(this));
    }

    public /* synthetic */ void lambda$onPageReady$4$AppRuntime() {
        V8Object page = ((Page) this.pageStack.peek()).getPage();
        V8Array v8Array = new V8Array(this.runtime);
        v8Array.push(this.runtime.getObject("query"));
        page.executeVoidFunction("onLoad", v8Array);
        page.executeVoidFunction("onReady", null);
    }

    public void componentCall(Map map) {
        this.handler.post(new -$$Lambda$AppRuntime$H0wX9yRzxZsuC3toDTGZ_ssIiaY(this, map));
    }

    public /* synthetic */ void lambda$componentCall$5$AppRuntime(Map map) {
        String str = "call_data";
        try {
            List list = (List) map.get("argv");
            V8Array v8Array = new V8Array(this.runtime);
            v8Array.push(map.get("func").toString());
            v8Array.push(V8ObjectUtils.toV8Array(this.runtime, list));
            Page page = (Page) this.pageStack.peek();
            if (page.getComponents().containsKey(map.get(str).toString())) {
                ((V8Object) page.getComponents().get(map.get(str).toString())).executeFunction("_call", v8Array);
                Map hashMap = new HashMap();
                hashMap.put("success", Boolean.valueOf(true));
                this.appController.onCallBack("_callback", map.get("cid").toString(), hashMap);
            }
        } catch (Map map2) {
            map2.printStackTrace();
        }
    }

    public void call(Map map) {
        if (map.containsKey("call_data")) {
            componentCall(map);
        } else {
            this.handler.post(new -$$Lambda$AppRuntime$uj2KmCZRHKqqINFQskvBRCx5jOE(this, map));
        }
    }

    public /* synthetic */ void lambda$call$6$AppRuntime(Map map) {
        try {
            V8Object page = ((Page) this.pageStack.peek()).getPage();
            List list = (List) map.get("argv");
            V8Array v8Array = new V8Array(this.runtime);
            v8Array.push(map.get("func").toString());
            v8Array.push(V8ObjectUtils.toV8Array(this.runtime, list));
            page.executeFunction("_call", v8Array);
            Map hashMap = new HashMap();
            hashMap.put("success", Boolean.valueOf(true));
            this.appController.onCallBack("_callback", map.get("cid").toString(), new Gson().toJson(hashMap));
        } catch (Map map2) {
            map2.printStackTrace();
        }
    }

    private String renderData(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.webViewFragment.getDefaultsPath());
        stringBuilder.append("/appx.html");
        byte[] loadData = Utils.loadData(stringBuilder.toString(), ENCODE_TYPE.DEFAULT, this.webViewFragment.getWACrypto());
        StringBuilder stringBuilder2 = new StringBuilder();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("<script>window._base = ");
        stringBuilder3.append(str);
        stringBuilder3.append("</script>");
        stringBuilder2.append(stringBuilder3.toString());
        str = new StringBuilder();
        String str2 = "http://";
        str.append(str2);
        str.append(ResourcesLoader.DEFAULTS_HOST);
        str.append("/app/android/bridge.js");
        str = str.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        String str3 = "<script src=\"";
        stringBuilder4.append(str3);
        stringBuilder4.append(str);
        str = "\"></script>\n";
        stringBuilder4.append(str);
        stringBuilder2.append(stringBuilder4.toString());
        stringBuilder4 = new StringBuilder();
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(str2);
        stringBuilder5.append(ResourcesLoader.DEFAULTS_HOST);
        stringBuilder5.append("/app/renderer.js");
        str2 = stringBuilder5.toString();
        stringBuilder5 = new StringBuilder();
        stringBuilder5.append(str3);
        stringBuilder5.append(str2);
        stringBuilder5.append(str);
        stringBuilder4.append(stringBuilder5.toString());
        return inject(new String(loadData), stringBuilder2.toString(), stringBuilder4.toString());
    }

    public void createComponent(Map map) {
        this.handler.post(new -$$Lambda$AppRuntime$LCekliSirBwCQriv5ZBkNuRQFeY(this, map, map.get("path").toString()));
    }

    public /* synthetic */ void lambda$createComponent$7$AppRuntime(Map map, String str) {
        this.isPage = false;
        this.runtime.executeScript("global._create_page =false");
        V8Object v8Object = this.runtime;
        v8Object.add("map", V8ObjectUtils.toV8Object(v8Object, map));
        map = this.runtime.executeObjectScript("_$req");
        V8Array v8Array = new V8Array(this.runtime);
        v8Array.push(this.runtime).push(str).push("{}");
        map.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array);
    }

    private static String inject(String str, String str2, String str3) {
        String str4 = "</head>";
        int indexOf = str.indexOf(str4);
        if (indexOf > 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str.substring(0, indexOf));
            stringBuilder.append(str2);
            stringBuilder.append(str.substring(indexOf));
            str = stringBuilder.toString();
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("<head>");
            stringBuilder2.append(str2);
            stringBuilder2.append(str4);
            stringBuilder2.append(str);
            str = stringBuilder2.toString();
        }
        str2 = str.indexOf("<body>") + 6;
        if (str2 <= null) {
            return str;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str.substring(0, str2));
        stringBuilder.append(str3);
        stringBuilder.append(str.substring(str2));
        return stringBuilder.toString();
    }

    public void setPageList(List<String> list) {
        this.pageList = list;
    }

    public void addWebPanel(Panel panel) {
        this.handler.post(new -$$Lambda$AppRuntime$zsWZ92-6fcqLu8FcVq4miUMao8A(this, panel));
    }

    public /* synthetic */ void lambda$addWebPanel$8$AppRuntime(Panel panel) {
        ((Page) this.pageStack.peek()).setPanel(panel);
    }

    public WebEngine getCurrentWebEngine() {
        return ((Page) this.pageStack.peek()).getPageView();
    }

    public SwipeRefreshLayout getCurrentRefresh() {
        return ((Page) this.pageStack.peek()).getPanel().getRefreshView();
    }

    public View getCurrentView() {
        return ((Page) this.pageStack.peek()).getPanel().getPanelView();
    }

    public void onRefresh() {
        this.handler.post(new -$$Lambda$AppRuntime$EgaZYdPe8SgE-_dd_dx3VvicTCM(this));
    }

    public /* synthetic */ void lambda$onRefresh$9$AppRuntime() {
        Logger.e(j.e);
        ((Page) this.pageStack.peek()).getPage().executeFunction("onPullDownRefresh", null);
    }

    public Stack<Page> getPageStack() {
        return this.pageStack;
    }

    public void pop(boolean z) {
        this.handler.post(new -$$Lambda$AppRuntime$wRxMq8aZt84u3H4G7ulIMUQ2mdQ(this, z));
    }

    public /* synthetic */ void lambda$pop$10$AppRuntime(boolean z) {
        popSync(z);
        if (getPageStack().size() <= false) {
            z = this.runtime;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" __wxRoute = \"");
            stringBuilder.append(((Page) this.pageStack.peek()).getCurrentPath());
            stringBuilder.append("\"");
            z.executeScript(stringBuilder.toString());
        }
    }

    private synchronized void popSync(boolean z) {
        Page page = (Page) this.pageStack.peek();
        page.getPage().executeFunction("onUnload", null);
        for (String str : page.getComponents().keySet()) {
            ((V8Object) page.getComponents().get(str)).executeFunction("detached", null);
            ((V8Object) page.getComponents().get(str)).close();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.appHandler.post(new -$$Lambda$AppRuntime$MQALLW6SvVUwMzX4y7PG4Ov_57c(z, page, countDownLatch));
        try {
            countDownLatch.await();
        } catch (boolean z2) {
            z2.printStackTrace();
        }
        page.release();
        getPageStack().pop();
    }

    static /* synthetic */ void lambda$popSync$11(boolean z, Page page, CountDownLatch countDownLatch) {
        if (z) {
            page.getPanel().release();
        }
        countDownLatch.countDown();
    }

    public void emit(String str, List<String> list) {
        this.handler.post(new -$$Lambda$AppRuntime$y-UutcB33EmOsxdbCbYtCwuvYkI(this, list, str));
    }

    public /* synthetic */ void lambda$emit$12$AppRuntime(List list, String str) {
        this.runtime.executeFunction(str, V8ObjectUtils.toV8Array(this.runtime, list));
    }

    private synchronized void doRelease() {
        if (this.pageStack != null && this.pageStack.size() > 0) {
            Logger.e("release", ((Page) this.pageStack.peek()).getCurrentPath());
            popSync(true);
            if (this.pageStack.size() > 0) {
                doRelease();
            }
        }
        if (this.pageStack != null) {
            this.pageStack.clear();
            this.pageStack = null;
        }
        destroyWorker();
    }

    public /* synthetic */ void lambda$release$13$AppRuntime() {
        doRelease();
    }

    public void release() {
        this.handler.post(new -$$Lambda$AppRuntime$jt5eskzvRv-thtNMtAUD-dVQGW8(this));
    }

    public Hashtable<String, Plugin> getPlugins() {
        return this.plugins;
    }
}
