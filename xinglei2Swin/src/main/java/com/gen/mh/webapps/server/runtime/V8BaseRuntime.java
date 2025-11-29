package com.gen.mh.webapps.server.runtime;

import android.util.Base64;
import android.util.Log;
import com.alipay.sdk.util.l;
import com.amazonaws.services.s3.internal.Constants;
import com.eclipsesource.v8.JavaVoidCallback;
import com.eclipsesource.v8.Releasable;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.server.HandlerExecutor;
import com.gen.mh.webapps.server.worker.Console;
import com.gen.mh.webapps.utils.Request;
import com.gen.mh.webapps.utils.Request.RequestListener;
import com.gen.mh.webapps.utils.Request.Response;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.utils.Utils.ENCODE_TYPE;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.CountDownLatch;
import org.eclipse.jetty.http.HttpMethods;

public abstract class V8BaseRuntime implements Executor, V8Lifecycle {
    protected Hashtable<String, String> cacheData = new Hashtable();
    protected Stack<String> currentPathStack = new Stack();
    protected String handleKey;
    protected HandlerExecutor handler;
    protected Hashtable<String, Plugin> plugins = new Hashtable();
    protected HashMap<String, JSResponseListener> responseListeners = new HashMap();
    protected V8 runtime;
    protected IWebFragmentController webViewFragment;

    public V8 getRuntime() {
        return this.runtime;
    }

    public HandlerExecutor getHandler() {
        return this.handler;
    }

    public V8BaseRuntime(IWebFragmentController iWebFragmentController) {
        this.webViewFragment = iWebFragmentController;
        this.handler = new HandlerExecutor(false, iWebFragmentController);
        initWorkPlugin();
        initWorkNativeView();
        initWorkUnity();
        this.runtime = this.handler.getV8Runtime();
        this.handler.post(new -$$Lambda$V8BaseRuntime$1ISakbVOAjEtELYz00BKeom1eOw(this));
    }

    public /* synthetic */ void lambda$new$0$V8BaseRuntime() {
        onInit();
        onReady(this.runtime);
    }

    protected void initWorkNativeView() {
        this.webViewFragment.initWorkNativeView(getClassName());
    }

    private void initWorkUnity() {
        this.webViewFragment.initWorkUnity(getClassName());
    }

    public String getClassName() {
        return getClass().getName().substring(getClass().getName().lastIndexOf(".") + 1);
    }

    private void initWorkPlugin() {
        this.webViewFragment.initWorkPlugin(this.plugins, this, getClassName());
    }

    public void onInit() {
        Class cls = Object.class;
        this.runtime.registerJavaMethod(new JavaVoidCallback() {
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() > null) {
                    v8Object = v8Array.get(null);
                    Log.e("invoke", v8Object.toString());
                    if ((v8Object instanceof Releasable) != null) {
                        v8Object.release();
                    }
                }
            }
        }, "print");
        Console console = new Console();
        V8Value v8Object = new V8Object(this.runtime);
        String str = "log";
        v8Object.registerJavaMethod(console, str, str, new Class[]{cls});
        str = "error";
        v8Object.registerJavaMethod(console, str, str, new Class[]{cls});
        v8Object.registerJavaMethod(console, "error1", str, new Class[]{cls, cls});
        Class[] clsArr = new Class[]{cls};
        String str2 = ConnectSocketParams.MESSAGE_WARN_TYPE;
        v8Object.registerJavaMethod(console, str2, str2, clsArr);
        this.runtime.add("console", v8Object);
        v8Object.close();
        this.runtime.executeScript("var self = this");
        this.runtime.executeScript("window = self");
        JavaVoidCallback anonymousClass2 = new JavaVoidCallback() {
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() > null) {
                    for (int i = 0; i < v8Array.length(); i++) {
                        Object obj = v8Array.get(i);
                        String str = (String) V8BaseRuntime.this.currentPathStack.peek();
                        str = str.substring(0, str.lastIndexOf(File.separator));
                        if (obj != null) {
                            String obj2 = obj.toString();
                            String[] split = obj2.split(File.separator);
                            if (split.length <= 0 || split[0].equals("")) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(str);
                                stringBuilder.append(obj2);
                                str = stringBuilder.toString();
                            } else {
                                List arrayList = new ArrayList(Arrays.asList(str.split("/")));
                                for (int i2 = 0; i2 < split.length; i2++) {
                                    if (!split[i2].equals(".")) {
                                        if (split[i2].equals("..")) {
                                            arrayList.remove(arrayList.size() - 1);
                                        } else {
                                            arrayList.add(split[i2]);
                                        }
                                    }
                                }
                                str = V8BaseRuntime.this.join(arrayList, File.separator);
                            }
                        }
                        V8BaseRuntime.this.executeFromPath(str);
                        if (obj instanceof Releasable) {
                            ((Releasable) obj).release();
                        }
                    }
                }
            }
        };
        this.runtime.registerJavaMethod(anonymousClass2, "importScript");
        this.runtime.registerJavaMethod(anonymousClass2, "importScripts");
        V8BaseRuntime$Api v8BaseRuntime$Api = new V8BaseRuntime$Api(this);
        v8Object = new V8Object(this.runtime);
        this.runtime.add("_api", v8Object);
        str2 = "_callSync";
        v8Object.registerJavaMethod(v8BaseRuntime$Api, str2, str2, new Class[]{String.class, cls});
        clsArr = new Class[]{String.class, cls, String.class};
        String str3 = "_call";
        v8Object.registerJavaMethod(v8BaseRuntime$Api, str3, str3, clsArr);
        String str4 = "_getData";
        v8Object.registerJavaMethod(v8BaseRuntime$Api, str4, str4, new Class[]{String.class});
        v8Object.close();
    }

    public List<File> createWorkerBaseFile() {
        File file = new File(this.webViewFragment.getDefaultsPath());
        List<File> arrayList = new ArrayList();
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(absolutePath);
            stringBuilder.append("/worker");
            File file2 = new File(stringBuilder.toString());
            if (file2.exists()) {
                for (File file3 : Arrays.asList(file2.listFiles())) {
                    if (file3.getName().contains("begin")) {
                        arrayList.add(file3);
                    } else if (file3.getName().contains(TtmlNode.END)) {
                        arrayList.add(file3);
                    }
                }
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(absolutePath);
            stringBuilder.append("/api");
            file2 = new File(stringBuilder.toString());
            if (file2.exists()) {
                arrayList.addAll(arrayList.size() - 1, Arrays.asList(file2.listFiles()));
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(absolutePath);
            stringBuilder.append("/android");
            file2 = new File(stringBuilder.toString());
            if (file2.exists()) {
                arrayList.addAll(arrayList.size() - 1, Arrays.asList(file2.listFiles()));
            }
        }
        return arrayList;
    }

    public void start(File file) {
        this.handler.post(new V8BaseRuntime$3(this, file));
    }

    public String join(List<String> list, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        int i = 0;
        while (i < list.size()) {
            stringBuilder.append((String) list.get(i));
            if (!(i == 0 || i == list.size() - 1)) {
                stringBuilder.append(str);
            }
            i++;
        }
        return stringBuilder.toString();
    }

    public String loadDataFromUrl(final String str) {
        Request request = new Request();
        request.setMethod(HttpMethods.GET);
        try {
            request.setUrl(new URL(str));
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        final Map hashMap = new HashMap();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        request.setRequestListener(new RequestListener() {
            public void onProgress(long j, long j2) {
            }

            public boolean onReceiveResponse(Response response) {
                return true;
            }

            public void onFail(int i, String str) {
                i = V8BaseRuntime.this.getClassName();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("load data from url fail ");
                stringBuilder.append(str);
                stringBuilder.append(" message:");
                stringBuilder.append(str);
                Log.e(i, stringBuilder.toString());
                hashMap.put(l.c, "");
                countDownLatch.countDown();
            }

            public void onComplete(int i, byte[] bArr) {
                hashMap.put(l.c, new String(bArr));
                countDownLatch.countDown();
            }
        });
        request.start();
        try {
            countDownLatch.await();
        } catch (String str2) {
            str2.printStackTrace();
        }
        return (String) hashMap.get(l.c);
    }

    public String loadDataFromPath(String str) {
        return readFileContent(str);
    }

    protected void executeFromPath(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.currentPathStack;
        r0.push(r4);
        r0 = r3.readFileContent(r4);
        r1 = r3.handler;	 Catch:{ V8RuntimeException -> 0x000f }
        r2 = 0;	 Catch:{ V8RuntimeException -> 0x000f }
        r1.executeScript(r0, r4, r2);	 Catch:{ V8RuntimeException -> 0x000f }
    L_0x000f:
        r4 = r3.currentPathStack;
        r4.pop();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapps.server.runtime.V8BaseRuntime.executeFromPath(java.lang.String):void");
    }

    public String compileCss(String str, String str2, boolean z) {
        if (str.contains(Utils.getIoDefaultName())) {
            return Utils.processWithFilePath(z ? str2 : null, new String(Utils.loadData(str, ENCODE_TYPE.DEFAULT, this.webViewFragment.getWACrypto())), this.webViewFragment.getWACrypto().getDefaultCrypto(), this.webViewFragment.getWorkPath(), str);
        }
        return Utils.processWithFilePath(z ? str2 : null, new String(Utils.loadData(str, ENCODE_TYPE.WORK, this.webViewFragment.getWACrypto())), this.webViewFragment.getWACrypto().getWorkCrypto(), this.webViewFragment.getWorkPath(), str);
    }

    public String readFileContent(String str) {
        ENCODE_TYPE encode_type;
        if (str.contains(Utils.getIoDefaultName())) {
            encode_type = ENCODE_TYPE.DEFAULT;
        } else {
            encode_type = ENCODE_TYPE.WORK;
        }
        str = Utils.loadData(str, encode_type, this.webViewFragment.getWACrypto());
        return str != null ? new String(str) : "";
    }

    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(new Date().getTime());
        stringBuilder.append(Math.random());
        String stringBuilder2 = stringBuilder.toString();
        if (jSResponseListener != null) {
            this.responseListeners.put(stringBuilder2, jSResponseListener);
        }
        if (obj == null) {
            obj = Base64.encodeToString(Constants.NULL_VERSION_ID.getBytes(), 0);
        } else {
            obj = Base64.encodeToString(new Gson().toJson(obj).getBytes(), 0);
        }
        this.handler.post(new V8BaseRuntime$5(this, stringBuilder2, obj, str));
    }

    public void destroyWorker() {
        this.handler.post(new V8BaseRuntime$6(this));
    }
}
