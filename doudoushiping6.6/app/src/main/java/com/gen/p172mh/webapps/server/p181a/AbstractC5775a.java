package com.gen.p172mh.webapps.server.p181a;

import android.util.Base64;
import android.util.Log;
import com.amazonaws.services.p092s3.internal.Constants;
import com.eclipsesource.p157v8.C4580V8;
import com.eclipsesource.p157v8.JavaVoidCallback;
import com.eclipsesource.p157v8.Releasable;
import com.eclipsesource.p157v8.V8Array;
import com.eclipsesource.p157v8.V8Object;
import com.eclipsesource.p157v8.V8RuntimeException;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.server.C5792c;
import com.gen.p172mh.webapps.server.worker.Console;
import com.gen.p172mh.webapps.utils.Request;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.gson.Gson;
import com.one.cucumber.utils.C10723w;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.tomatolive.library.websocket.nvwebsocket.ConnectSocketParams;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.gen.mh.webapps.server.a.a */
/* loaded from: classes4.dex */
public abstract class AbstractC5775a implements Plugin.AbstractC5680a, AbstractC5788b {
    protected String handleKey;
    protected C5792c handler;
    protected C4580V8 runtime;
    protected IWebFragmentController webViewFragment;
    protected Hashtable<String, Plugin> plugins = new Hashtable<>();
    protected HashMap<String, JSResponseListener> responseListeners = new HashMap<>();
    protected Hashtable<String, String> cacheData = new Hashtable<>();
    protected Stack<String> currentPathStack = new Stack<>();

    public C4580V8 getRuntime() {
        return this.runtime;
    }

    public C5792c getHandler() {
        return this.handler;
    }

    public AbstractC5775a(IWebFragmentController iWebFragmentController) {
        this.webViewFragment = iWebFragmentController;
        this.handler = new C5792c(false, iWebFragmentController);
        initWorkPlugin();
        initWorkNativeView();
        initWorkUnity();
        this.runtime = this.handler.m51462d();
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.a.-$$Lambda$a$o4lei5KVmFew6tcS_cUfxqk0hP0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC5775a.this.lambda$new$0$a();
            }
        });
    }

    public /* synthetic */ void lambda$new$0$a() {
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
        this.runtime.registerJavaMethod(new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.a.a.1
            @Override // com.eclipsesource.p157v8.JavaVoidCallback
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() > 0) {
                    Object obj = v8Array.get(0);
                    Log.e("invoke", obj.toString());
                    if (obj instanceof Releasable) {
                        ((Releasable) obj).release();
                    }
                }
            }
        }, SharePatchInfo.FINGER_PRINT);
        Console console = new Console();
        V8Object v8Object = new V8Object(this.runtime);
        v8Object.registerJavaMethod(console, C10723w.f36403b, C10723w.f36403b, new Class[]{Object.class});
        v8Object.registerJavaMethod(console, "error", "error", new Class[]{Object.class});
        v8Object.registerJavaMethod(console, "error1", "error", new Class[]{Object.class, Object.class});
        v8Object.registerJavaMethod(console, ConnectSocketParams.MESSAGE_WARN_TYPE, ConnectSocketParams.MESSAGE_WARN_TYPE, new Class[]{Object.class});
        this.runtime.add("console", v8Object);
        v8Object.close();
        this.runtime.executeScript("var self = this");
        this.runtime.executeScript("window = self");
        JavaVoidCallback javaVoidCallback = new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.a.a.2
            @Override // com.eclipsesource.p157v8.JavaVoidCallback
            public void invoke(V8Object v8Object2, V8Array v8Array) {
                if (v8Array.length() > 0) {
                    for (int i = 0; i < v8Array.length(); i++) {
                        Object obj = v8Array.get(i);
                        String peek = AbstractC5775a.this.currentPathStack.peek();
                        String substring = peek.substring(0, peek.lastIndexOf(File.separator));
                        if (obj != null) {
                            String obj2 = obj.toString();
                            String[] split = obj2.split(File.separator);
                            if (split.length <= 0 || split[0].equals("")) {
                                substring = substring + obj2;
                            } else {
                                ArrayList arrayList = new ArrayList(Arrays.asList(substring.split("/")));
                                for (int i2 = 0; i2 < split.length; i2++) {
                                    if (!split[i2].equals(".")) {
                                        if (split[i2].equals("..")) {
                                            arrayList.remove(arrayList.size() - 1);
                                        } else {
                                            arrayList.add(split[i2]);
                                        }
                                    }
                                }
                                substring = AbstractC5775a.this.join(arrayList, File.separator);
                            }
                        }
                        AbstractC5775a.this.executeFromPath(substring);
                        if (obj instanceof Releasable) {
                            ((Releasable) obj).release();
                        }
                    }
                }
            }
        };
        this.runtime.registerJavaMethod(javaVoidCallback, "importScript");
        this.runtime.registerJavaMethod(javaVoidCallback, "importScripts");
        C5782a aVar = new C5782a();
        V8Object v8Object2 = new V8Object(this.runtime);
        this.runtime.add("_api", v8Object2);
        v8Object2.registerJavaMethod(aVar, "_callSync", "_callSync", new Class[]{String.class, Object.class});
        v8Object2.registerJavaMethod(aVar, "_call", "_call", new Class[]{String.class, Object.class, String.class});
        v8Object2.registerJavaMethod(aVar, "_getData", "_getData", new Class[]{String.class});
        v8Object2.close();
    }

    public List<File> createWorkerBaseFile() {
        File file = new File(this.webViewFragment.getDefaultsPath());
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            File file2 = new File(absolutePath + "/worker");
            if (file2.exists()) {
                for (File file3 : Arrays.asList(file2.listFiles())) {
                    if (file3.getName().contains("begin")) {
                        arrayList.add(file3);
                    } else if (file3.getName().contains(C6639b.f21504M)) {
                        arrayList.add(file3);
                    }
                }
            }
            File file4 = new File(absolutePath + "/api");
            if (file4.exists()) {
                arrayList.addAll(arrayList.size() - 1, Arrays.asList(file4.listFiles()));
            }
            File file5 = new File(absolutePath + "/android");
            if (file5.exists()) {
                arrayList.addAll(arrayList.size() - 1, Arrays.asList(file5.listFiles()));
            }
        }
        return arrayList;
    }

    @Override // com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void start(final File file) {
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.a.a.3
            @Override // java.lang.Runnable
            public void run() {
                File file2 = file;
                if (file2 != null) {
                    AbstractC5775a.this.beforeExecute(file2);
                    AbstractC5775a.this.executeFromPath(file.getAbsolutePath());
                    AbstractC5775a.this.afterExecute(file);
                }
            }
        });
    }

    public String join(List<String> list, String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (!(i == 0 || i == list.size() - 1)) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public String loadDataFromUrl(final String str) {
        Request request = new Request();
        request.setMethod("GET");
        try {
            request.setUrl(new URL(str));
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        final HashMap hashMap = new HashMap();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        request.setRequestListener(new Request.RequestListener() { // from class: com.gen.mh.webapps.server.a.a.4
            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public void onProgress(long j, long j2) {
            }

            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public boolean onReceiveResponse(Request.Response response) {
                return true;
            }

            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public void onFail(int i, String str2) {
                String className = AbstractC5775a.this.getClassName();
                Log.e(className, "load data from url fail " + str + " message:" + str2);
                hashMap.put("result", "");
                countDownLatch.countDown();
            }

            @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
            public void onComplete(int i, byte[] bArr) {
                hashMap.put("result", new String(bArr));
                countDownLatch.countDown();
            }
        });
        request.start();
        try {
            countDownLatch.await();
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        return (String) hashMap.get("result");
    }

    public String loadDataFromPath(String str) {
        return readFileContent(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void executeFromPath(String str) {
        this.currentPathStack.push(str);
        try {
            this.handler.m51467a(readFileContent(str), str, 0);
        } catch (V8RuntimeException unused) {
        }
        this.currentPathStack.pop();
    }

    public String compileCss(String str, String str2, boolean z) {
        if (str.contains(Utils.getIoDefaultName())) {
            return Utils.processWithFilePath(z ? str2 : null, new String(Utils.loadData(str, Utils.ENCODE_TYPE.DEFAULT, this.webViewFragment.getWACrypto())), this.webViewFragment.getWACrypto().getDefaultCrypto(), this.webViewFragment.getWorkPath(), str);
        }
        return Utils.processWithFilePath(z ? str2 : null, new String(Utils.loadData(str, Utils.ENCODE_TYPE.WORK, this.webViewFragment.getWACrypto())), this.webViewFragment.getWACrypto().getWorkCrypto(), this.webViewFragment.getWorkPath(), str);
    }

    public String readFileContent(String str) {
        Utils.ENCODE_TYPE encode_type;
        if (str.contains(Utils.getIoDefaultName())) {
            encode_type = Utils.ENCODE_TYPE.DEFAULT;
        } else {
            encode_type = Utils.ENCODE_TYPE.WORK;
        }
        byte[] loadData = Utils.loadData(str, encode_type, this.webViewFragment.getWACrypto());
        return loadData != null ? new String(loadData) : "";
    }

    @Override // com.gen.p172mh.webapps.Plugin.AbstractC5680a
    public void executeEvent(final String str, Object obj, JSResponseListener jSResponseListener) {
        final String str2;
        final String str3 = "" + new Date().getTime() + Math.random();
        if (jSResponseListener != null) {
            this.responseListeners.put(str3, jSResponseListener);
        }
        if (obj == null) {
            str2 = Base64.encodeToString(Constants.f8361n.getBytes(), 0);
        } else {
            str2 = Base64.encodeToString(new Gson().toJson(obj).getBytes(), 0);
        }
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.a.a.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC5775a.this.cacheData.put(str3, str2);
                    if (!AbstractC5775a.this.runtime.isReleased()) {
                        C4580V8 v8 = AbstractC5775a.this.runtime;
                        v8.executeScript("native.notify2('" + str + "', '" + str3 + "')");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override // com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void destroyWorker() {
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.a.a.6
            @Override // java.lang.Runnable
            public void run() {
                if (AbstractC5775a.this.runtime != null) {
                    AbstractC5775a.this.handler.m51461e();
                    AbstractC5775a.this.runtime.release(false);
                }
                if (AbstractC5775a.this.currentPathStack != null) {
                    AbstractC5775a.this.currentPathStack.clear();
                }
            }
        });
    }

    /* renamed from: com.gen.mh.webapps.server.a.a$a */
    /* loaded from: classes4.dex */
    public class C5782a {
        public C5782a() {
        }

        /* renamed from: a */
        public void m51474a(String str, Object obj, final String str2) {
            if (AbstractC5775a.this.plugins.containsKey(str)) {
                try {
                    AbstractC5775a.this.plugins.get(str).process(obj.toString(), new Plugin.AbstractC5681b() { // from class: com.gen.mh.webapps.server.a.a.a.1
                        @Override // com.gen.p172mh.webapps.Plugin.AbstractC5681b
                        public void response(Object obj2) {
                            final String json = new Gson().toJson(obj2);
                            AbstractC5775a.this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.a.a.a.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AbstractC5775a.this.cacheData.put(str2, Base64.encodeToString(json.getBytes(), 0));
                                    try {
                                        if (!AbstractC5775a.this.runtime.isReleased()) {
                                            C4580V8 v8 = AbstractC5775a.this.runtime;
                                            v8.executeScript("api._callback('" + str2 + "')");
                                        }
                                    } catch (RuntimeException e) {
                                        e.printStackTrace();
                                    }
                                }
                            });
                        }
                    });
                } catch (Exception e) {
                    Log.i("ProcessError", "Error when process " + str);
                    e.printStackTrace();
                    AbstractC5775a.this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.a.a.a.2
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC5775a.this.cacheData.put(str2, Base64.encodeToString("{\"Error\": \"Execute failed !\"}".getBytes(), 0));
                            try {
                                if (!AbstractC5775a.this.runtime.isReleased()) {
                                    C4580V8 v8 = AbstractC5775a.this.runtime;
                                    v8.executeScript("api._callback('" + str2 + "')");
                                }
                            } catch (RuntimeException e2) {
                                e2.printStackTrace();
                            }
                        }
                    });
                }
            } else {
                AbstractC5775a.this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.a.a.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC5775a.this.cacheData.put(str2, Base64.encodeToString("{\"Error\": \"Plugin not found!\"}".getBytes(), 0));
                        try {
                            if (!AbstractC5775a.this.runtime.isReleased()) {
                                C4580V8 v8 = AbstractC5775a.this.runtime;
                                v8.executeScript("api._callback('" + str2 + "')");
                            }
                        } catch (RuntimeException e2) {
                            e2.printStackTrace();
                        }
                    }
                });
            }
            if (obj instanceof Releasable) {
                ((Releasable) obj).release();
            }
        }

        /* renamed from: a */
        public String m51475a(String str, Object obj) {
            if (!AbstractC5775a.this.plugins.containsKey(str)) {
                return Base64.encodeToString("{\"Error\": \"Plugin not found!\"}".getBytes(), 0);
            }
            Plugin plugin = AbstractC5775a.this.plugins.get(str);
            try {
                try {
                    final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    final StringBuilder sb = new StringBuilder();
                    plugin.process(obj.toString(), new Plugin.AbstractC5681b() { // from class: com.gen.mh.webapps.server.a.a.a.4

                        /* renamed from: a */
                        boolean f16828a = false;

                        @Override // com.gen.p172mh.webapps.Plugin.AbstractC5681b
                        public void response(Object obj2) {
                            this.f16828a = true;
                            sb.append(Base64.encodeToString(new Gson().toJson(obj2).getBytes(), 0));
                            synchronized (atomicBoolean) {
                                atomicBoolean.set(true);
                                atomicBoolean.notify();
                            }
                        }

                        protected void finalize() throws Throwable {
                            if (!this.f16828a) {
                                response(null);
                            }
                            super.finalize();
                        }
                    });
                    synchronized (atomicBoolean) {
                        if (atomicBoolean.get()) {
                            String sb2 = sb.toString();
                            if (obj instanceof Releasable) {
                                ((Releasable) obj).release();
                            }
                            return sb2;
                        }
                        atomicBoolean.wait();
                        String sb3 = sb.toString();
                        if (obj instanceof Releasable) {
                            ((Releasable) obj).release();
                        }
                        return sb3;
                    }
                } catch (Exception e) {
                    Log.i("ProcessError", "Error when process " + str);
                    e.printStackTrace();
                    String encodeToString = Base64.encodeToString("{\"Error\": \"Execute failed !\"}".getBytes(), 0);
                    if (obj instanceof Releasable) {
                        ((Releasable) obj).release();
                    }
                    return encodeToString;
                }
            } catch (Throwable th) {
                if (obj instanceof Releasable) {
                    ((Releasable) obj).release();
                }
                throw th;
            }
        }

        /* renamed from: a */
        public String m51476a(String str) {
            String str2 = AbstractC5775a.this.cacheData.get(str);
            AbstractC5775a.this.cacheData.remove(str);
            return str2;
        }
    }
}
