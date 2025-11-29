package com.gen.p172mh.webapps.server.worker;

import android.os.Handler;
import android.support.p019v4.app.NotificationCompat;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.view.View;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.alipay.sdk.widget.C2812j;
import com.eclipsesource.p157v8.C4580V8;
import com.eclipsesource.p157v8.JavaCallback;
import com.eclipsesource.p157v8.JavaVoidCallback;
import com.eclipsesource.p157v8.V8Array;
import com.eclipsesource.p157v8.V8Object;
import com.eclipsesource.p157v8.V8RuntimeException;
import com.eclipsesource.p157v8.V8Value;
import com.eclipsesource.p157v8.utils.V8ObjectUtils;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.build.AbstractC5719c;
import com.gen.p172mh.webapps.listener.AppController;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.modules.C5752b;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.gen.p172mh.webapps.utils.Utils;
import com.gen.p172mh.webapps.webEngine.WebEngine;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.CountDownLatch;
import javax.xml.transform.OutputKeys;

/* renamed from: com.gen.mh.webapps.server.worker.AppRuntime */
/* loaded from: classes4.dex */
public class AppRuntime extends Worker {
    public static final String APP_JS = "/app/app.js";
    AppController appController;
    Handler appHandler;
    String currentPageUrl;
    List<String> pageList;
    Stack<C5752b> pageStack = new Stack<>();
    boolean isPage = false;
    JavaCallback getCurrentPages = new JavaCallback() { // from class: com.gen.mh.webapps.server.worker.AppRuntime.2
        @Override // com.eclipsesource.p157v8.JavaCallback
        public Object invoke(V8Object v8Object, V8Array v8Array) {
            V8Array v8Array2 = new V8Array(AppRuntime.this.runtime);
            for (Object obj : AppRuntime.this.pageStack.toArray()) {
                v8Array2.push((V8Value) ((C5752b) obj).m51513b());
            }
            return v8Array2;
        }
    };
    JavaCallback navigateTo = new JavaCallback() { // from class: com.gen.mh.webapps.server.worker.AppRuntime.3
        @Override // com.eclipsesource.p157v8.JavaCallback
        public Object invoke(V8Object v8Object, V8Array v8Array) {
            return V8ObjectUtils.toV8Array(AppRuntime.this.runtime, Arrays.asList(AppRuntime.this.pageStack.toArray()));
        }
    };
    JavaVoidCallback pageSetData = new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.worker.AppRuntime.4
        @Override // com.eclipsesource.p157v8.JavaVoidCallback
        public void invoke(V8Object v8Object, V8Array v8Array) {
            AppRuntime.this.appController.setData(AppRuntime.this.mGson.toJson(V8ObjectUtils.toMap(v8Array.getObject(0))));
            V8Object object = v8Array.getObject(1);
            V8Array v8Array2 = new V8Array(AppRuntime.this.runtime);
            v8Array2.push((V8Value) AppRuntime.this.runtime);
            object.executeFunction(NotificationCompat.CATEGORY_CALL, v8Array2);
        }
    };
    JavaVoidCallback _onCreate = new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.worker.AppRuntime.5
        @Override // com.eclipsesource.p157v8.JavaVoidCallback
        public void invoke(V8Object v8Object, V8Array v8Array) {
            if (!AppRuntime.this.isPage) {
                final V8Object object = AppRuntime.this.runtime.getObject("map");
                V8Object object2 = v8Array.getObject(0);
                HashMap hashMap = new HashMap();
                final String string = object.getString("id");
                hashMap.put("input", AppRuntime.this.mGson.fromJson(object.get("input").toString(), (Class<Object>) Map.class));
                hashMap.put("id", string);
                hashMap.put("path", object.get("path"));
                V8Array v8Array2 = new V8Array(AppRuntime.this.runtime);
                v8Array2.push((V8Value) V8ObjectUtils.toV8Object(AppRuntime.this.runtime, hashMap));
                object2.registerJavaMethod(new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.worker.AppRuntime.5.2
                    @Override // com.eclipsesource.p157v8.JavaVoidCallback
                    public void invoke(V8Object v8Object2, V8Array v8Array3) {
                        AppRuntime.this.appController.setComponentData(string, AppRuntime.this.mGson.toJson(V8ObjectUtils.toMap(v8Array3.getObject(0))));
                        if (v8Array3.length() > 1) {
                            V8Object object3 = v8Array3.getObject(1);
                            V8Array v8Array4 = new V8Array(AppRuntime.this.runtime);
                            v8Array4.push((V8Value) AppRuntime.this.runtime);
                            object3.executeFunction(NotificationCompat.CATEGORY_CALL, v8Array4);
                        }
                    }
                }, "_setData");
                object2.registerJavaMethod(new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.worker.AppRuntime.5.3
                    @Override // com.eclipsesource.p157v8.JavaVoidCallback
                    public void invoke(V8Object v8Object2, V8Array v8Array3) {
                        Logger.m51443e("_selectComponent");
                        String string2 = object.getString("id");
                        Map<String, ? super Object> map = V8ObjectUtils.toMap(v8Array3.getObject(0));
                        boolean z = v8Array3.getBoolean(1);
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("component_id", string2);
                        hashMap2.put("selector", map);
                        hashMap2.put("all", Boolean.valueOf(z));
                        AppRuntime.this.appController.selectComponent(AppRuntime.this.mGson.toJson(hashMap2));
                    }
                }, "_selectComponent");
                object2.registerJavaMethod(new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.worker.AppRuntime.5.4
                    @Override // com.eclipsesource.p157v8.JavaVoidCallback
                    public void invoke(V8Object v8Object2, V8Array v8Array3) {
                    }
                }, "_hrefURL");
                object2.executeFunction("_$processInputData", v8Array2);
                object2.executeFunction(TopicDb.COLUMN_NAME_CREATED, null);
                try {
                    object2.executeFunction("attached", null);
                } catch (V8RuntimeException e) {
                    e.printStackTrace();
                }
                AppRuntime.this.pageStack.peek().m51510e().put(string, object2);
                AppRuntime.this.appController.onCallBack("_onComponentComplete", object.getString("id"), AppRuntime.this.mGson.toJson(V8ObjectUtils.toMap(object2).get("data")));
                object2.executeFunction("ready", null);
            } else if (v8Array.length() > 0) {
                V8Object object3 = v8Array.getObject(0);
                AppRuntime.this.pageStack.peek().m51516a(object3);
                AppRuntime.this.appController.handlePageData(AppRuntime.this.currentPageUrl, AppRuntime.this.mGson.toJson(V8ObjectUtils.toMap(object3).get("data")));
                object3.registerJavaMethod(AppRuntime.this.pageSetData, "_setData");
                object3.registerJavaMethod(new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.worker.AppRuntime.5.1
                    @Override // com.eclipsesource.p157v8.JavaVoidCallback
                    public void invoke(V8Object v8Object2, V8Array v8Array3) {
                        Logger.m51443e("_selectComponent");
                    }
                }, "_selectComponent");
            }
        }
    };
    Gson mGson = new Gson();

    public AppRuntime(IWebFragmentController iWebFragmentController, Handler handler, AppController appController) {
        super(iWebFragmentController);
        this.appHandler = handler;
        this.appController = appController;
    }

    public File loadFileFromUrl(String str) {
        try {
            URL url = new URL(str);
            File file = new File((this.webViewFragment.getWorkPath() + url.getPath()).replace(this.webViewFragment.getWorkHost(), ""));
            if (file.exists()) {
                return file;
            }
            return null;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void start(String str) {
        Logger.m51442e(C6639b.f21503L, str);
        final File loadFileFromUrl = loadFileFromUrl(str);
        if (loadFileFromUrl.exists() && this.handler != null) {
            this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.AppRuntime.1
                @Override // java.lang.Runnable
                public void run() {
                    AppRuntime.this.start(loadFileFromUrl);
                }
            });
        }
    }

    @Override // com.gen.p172mh.webapps.server.worker.Worker, com.gen.p172mh.webapps.server.p181a.AbstractC5775a, com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void onInit() {
        super.onInit();
        this.runtime.executeScript("console.warn('hello error')");
    }

    @Override // com.gen.p172mh.webapps.server.worker.Worker, com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void onReady(C4580V8 v8) {
        v8.registerJavaMethod(this._onCreate, "_onCreate");
        v8.registerJavaMethod(this.getCurrentPages, "getCurrentPages");
        v8.registerJavaMethod(this.navigateTo, "navigateTo");
    }

    @Override // com.gen.p172mh.webapps.server.worker.Worker
    public void initDefault() {
        File file = new File(this.webViewFragment.getDefaultsPath() + APP_JS);
        List<File> createWorkerBaseFile = createWorkerBaseFile();
        if (file.exists()) {
            createWorkerBaseFile.add(file);
        }
        for (int i = 0; i < createWorkerBaseFile.size(); i++) {
            executeFromPath(createWorkerBaseFile.get(i).getAbsolutePath());
        }
    }

    @Override // com.gen.p172mh.webapps.server.worker.Worker, com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void beforeExecute(File file) {
        super.beforeExecute(file);
        this.runtime.executeScript("global = self = this; exports = {};navigator = null;");
    }

    @Override // com.gen.p172mh.webapps.server.worker.Worker, com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void afterExecute(File file) {
        startLoad();
    }

    private void startLoad() {
        loadPage(this.pageList.get(0), new HashMap());
    }

    public /* synthetic */ void lambda$loadPage$0$AppRuntime(String str) {
        this.appController.checkTabBar(str);
    }

    public void loadPage(final String str, final Map<String, Object> map) {
        this.appHandler.post(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$FQIGQiMXZv8q_07y1BjrBqul5SQ
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$loadPage$0$AppRuntime(str);
            }
        });
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$RXhuG-7xhMZNuUOm7ZRpaczpfSI
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$loadPage$1$AppRuntime(str, map);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void lambda$loadPage$1$AppRuntime(java.lang.String r9, java.util.Map r10) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.p172mh.webapps.server.worker.AppRuntime.lambda$loadPage$1$AppRuntime(java.lang.String, java.util.Map):void");
    }

    public void render(final Map map) {
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$ICcJCvbTdAwcTSULCaQp9CM1jS8
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$render$3$AppRuntime(map);
            }
        });
    }

    public /* synthetic */ void lambda$render$3$AppRuntime(Map map) {
        String obj = map.get("url").toString();
        final HashMap hashMap = new HashMap();
        hashMap.put("baseUrl", obj);
        map.put("debug", false);
        hashMap.put("data", renderData(this.mGson.toJson(map)));
        hashMap.put("mimeType", "text/html");
        hashMap.put(OutputKeys.ENCODING, "utf8");
        hashMap.put("historyUrl", obj);
        this.appHandler.post(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$5yHb2Hvta6igLZS_Io8t-iSngbQ
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$null$2$AppRuntime(hashMap);
            }
        });
    }

    public /* synthetic */ void lambda$null$2$AppRuntime(Map map) {
        this.appController.renderPage(map);
    }

    public void onPageReady() {
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$Ii9_df65govPdGEBUrxKDKz4dDg
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$onPageReady$4$AppRuntime();
            }
        });
    }

    public /* synthetic */ void lambda$onPageReady$4$AppRuntime() {
        V8Object b = this.pageStack.peek().m51513b();
        V8Array v8Array = new V8Array(this.runtime);
        v8Array.push((V8Value) this.runtime.getObject("query"));
        b.executeVoidFunction("onLoad", v8Array);
        b.executeVoidFunction("onReady", null);
    }

    public void componentCall(final Map map) {
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$H0wX9yRzxZsuC3toDTGZ_ssIiaY
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$componentCall$5$AppRuntime(map);
            }
        });
    }

    public /* synthetic */ void lambda$componentCall$5$AppRuntime(Map map) {
        try {
            V8Array v8Array = new V8Array(this.runtime);
            v8Array.push(map.get("func").toString());
            v8Array.push((V8Value) V8ObjectUtils.toV8Array(this.runtime, (List) map.get("argv")));
            C5752b peek = this.pageStack.peek();
            if (peek.m51510e().containsKey(map.get("call_data").toString())) {
                peek.m51510e().get(map.get("call_data").toString()).executeFunction("_call", v8Array);
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                this.appController.onCallBack("_callback", map.get("cid").toString(), hashMap);
            }
        } catch (V8RuntimeException e) {
            e.printStackTrace();
        }
    }

    public void call(final Map map) {
        if (map.containsKey("call_data")) {
            componentCall(map);
        } else {
            this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$uj2KmCZRHKqqINFQskvBRCx5jOE
                @Override // java.lang.Runnable
                public final void run() {
                    AppRuntime.this.lambda$call$6$AppRuntime(map);
                }
            });
        }
    }

    public /* synthetic */ void lambda$call$6$AppRuntime(Map map) {
        try {
            V8Object b = this.pageStack.peek().m51513b();
            V8Array v8Array = new V8Array(this.runtime);
            v8Array.push(map.get("func").toString());
            v8Array.push((V8Value) V8ObjectUtils.toV8Array(this.runtime, (List) map.get("argv")));
            b.executeFunction("_call", v8Array);
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            this.appController.onCallBack("_callback", map.get("cid").toString(), new Gson().toJson(hashMap));
        } catch (V8RuntimeException e) {
            e.printStackTrace();
        }
    }

    private String renderData(String str) {
        byte[] loadData = Utils.loadData(this.webViewFragment.getDefaultsPath() + "/appx.html", Utils.ENCODE_TYPE.DEFAULT, this.webViewFragment.getWACrypto());
        StringBuilder sb = new StringBuilder();
        sb.append("<script>window._base = " + str + "</script>");
        sb.append("<script src=\"" + ("http://" + ResourcesLoader.DEFAULTS_HOST + "/app/android/bridge.js") + "\"></script>\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<script src=\"" + ("http://" + ResourcesLoader.DEFAULTS_HOST + "/app/renderer.js") + "\"></script>\n");
        return inject(new String(loadData), sb.toString(), sb2.toString());
    }

    public void createComponent(final Map map) {
        final String obj = map.get("path").toString();
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$LCekliSirBwCQriv5ZBkNuRQFeY
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$createComponent$7$AppRuntime(map, obj);
            }
        });
    }

    public /* synthetic */ void lambda$createComponent$7$AppRuntime(Map map, String str) {
        this.isPage = false;
        this.runtime.executeScript("global._create_page =false");
        this.runtime.add("map", V8ObjectUtils.toV8Object(this.runtime, map));
        V8Object executeObjectScript = this.runtime.executeObjectScript("_$req");
        V8Array v8Array = new V8Array(this.runtime);
        v8Array.push((V8Value) this.runtime).push(str).push("{}");
        executeObjectScript.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array);
    }

    private static String inject(String str, String str2, String str3) {
        int indexOf;
        String str4;
        int indexOf2;
        if (str.indexOf("</head>") > 0) {
            str4 = str.substring(0, indexOf) + str2 + str.substring(indexOf);
        } else {
            str4 = "<head>" + str2 + "</head>" + str;
        }
        if (str4.indexOf("<body>") + 6 <= 0) {
            return str4;
        }
        return str4.substring(0, indexOf2) + str3 + str4.substring(indexOf2);
    }

    public void setPageList(List<String> list) {
        this.pageList = list;
    }

    public void addWebPanel(final AbstractC5719c cVar) {
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$8E9KS-mDQx6s7_C_AycIC7KUh00
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$addWebPanel$8$AppRuntime(cVar);
            }
        });
    }

    public /* synthetic */ void lambda$addWebPanel$8$AppRuntime(AbstractC5719c cVar) {
        this.pageStack.peek().m51515a(cVar);
    }

    public WebEngine getCurrentWebEngine() {
        return this.pageStack.peek().m51512c();
    }

    public SwipeRefreshLayout getCurrentRefresh() {
        return this.pageStack.peek().m51511d().mo51593b();
    }

    public View getCurrentView() {
        return this.pageStack.peek().m51511d().mo51590e();
    }

    public void onRefresh() {
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$EgaZYdPe8SgE-_dd_dx3VvicTCM
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$onRefresh$9$AppRuntime();
            }
        });
    }

    public /* synthetic */ void lambda$onRefresh$9$AppRuntime() {
        Logger.m51443e(C2812j.f5811e);
        this.pageStack.peek().m51513b().executeFunction("onPullDownRefresh", null);
    }

    public Stack<C5752b> getPageStack() {
        return this.pageStack;
    }

    public void pop(final boolean z) {
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$wRxMq8aZt84u3H4G7ulIMUQ2mdQ
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$pop$10$AppRuntime(z);
            }
        });
    }

    public /* synthetic */ void lambda$pop$10$AppRuntime(boolean z) {
        popSync(z);
        if (getPageStack().size() > 0) {
            C4580V8 v8 = this.runtime;
            v8.executeScript(" __wxRoute = \"" + this.pageStack.peek().m51517a() + "\"");
        }
    }

    private synchronized void popSync(final boolean z) {
        final C5752b peek = this.pageStack.peek();
        peek.m51513b().executeFunction("onUnload", null);
        for (String str : peek.m51510e().keySet()) {
            peek.m51510e().get(str).executeFunction("detached", null);
            peek.m51510e().get(str).close();
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.appHandler.post(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$AJ_muBHBaNuLfMYLa69Bv_HIevs
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.lambda$popSync$11(z, peek, countDownLatch);
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        peek.m51509f();
        getPageStack().pop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$popSync$11(boolean z, C5752b bVar, CountDownLatch countDownLatch) {
        if (z) {
            bVar.m51511d().mo51589f();
        }
        countDownLatch.countDown();
    }

    public void emit(final String str, final List<String> list) {
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$y-UutcB33EmOsxdbCbYtCwuvYkI
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$emit$12$AppRuntime(list, str);
            }
        });
    }

    public /* synthetic */ void lambda$emit$12$AppRuntime(List list, String str) {
        this.runtime.executeFunction(str, V8ObjectUtils.toV8Array(this.runtime, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: doRelease */
    public synchronized void lambda$release$13$AppRuntime() {
        if (this.pageStack != null && this.pageStack.size() > 0) {
            Logger.m51442e("release", this.pageStack.peek().m51517a());
            popSync(true);
            if (this.pageStack.size() > 0) {
                lambda$release$13$AppRuntime();
            }
        }
        if (this.pageStack != null) {
            this.pageStack.clear();
            this.pageStack = null;
        }
        destroyWorker();
    }

    public void release() {
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.-$$Lambda$AppRuntime$jt5eskzvRv-thtNMtAUD-dVQGW8
            @Override // java.lang.Runnable
            public final void run() {
                AppRuntime.this.lambda$release$13$AppRuntime();
            }
        });
    }

    public Hashtable<String, Plugin> getPlugins() {
        return this.plugins;
    }
}
