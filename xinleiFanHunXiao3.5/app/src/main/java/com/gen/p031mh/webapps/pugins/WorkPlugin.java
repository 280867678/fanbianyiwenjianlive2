package com.gen.p031mh.webapps.pugins;

import android.net.Uri;
import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.server.worker.Worker;
import com.gen.p031mh.webapps.utils.Logger;
import com.google.gson.Gson;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.pugins.WorkPlugin */
/* loaded from: classes7.dex */
public class WorkPlugin extends Plugin {
    public static int workId = 100001;
    public static Map<Integer, WorkerEntity> workerMap = new HashMap();
    Worker worker;

    /* renamed from: com.gen.mh.webapps.pugins.WorkPlugin$WorkerEntity */
    /* loaded from: classes7.dex */
    public static class WorkerEntity {
        public String handlerKey;
        public Worker worker;
    }

    public WorkPlugin() {
        super("worker");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        char c;
        Logger.m1534i(str);
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String valueOf = String.valueOf(map.get("action"));
        int hashCode = valueOf.hashCode();
        if (hashCode == -1352294148) {
            if (valueOf.equals("create")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 1490029383) {
            if (hashCode == 2035990113 && valueOf.equals("terminate")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (valueOf.equals("postMessage")) {
                c = 2;
            }
            c = 65535;
        }
        if (c == 0) {
            createWorker(map, pluginCallback);
        } else if (c == 1) {
            terminateWorker(map, pluginCallback);
        } else if (c == 2) {
            postMessage(map, pluginCallback);
        }
    }

    private void postMessage(Map map, Plugin.PluginCallback pluginCallback) {
        if (map.get("id") != null) {
            int intValue = ((Number) map.get("id")).intValue();
            if (workerMap.containsKey(Integer.valueOf(intValue))) {
                workerMap.get(Integer.valueOf(intValue)).worker.postMessage(workerMap.get(Integer.valueOf(intValue)).handlerKey, (Map) map.get("data"));
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                pluginCallback.response(hashMap);
                return;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("success", false);
            hashMap2.put("msg", "can not find worker with this id");
            pluginCallback.response(hashMap2);
            return;
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put("success", false);
        hashMap3.put("msg", "worker_id is empty");
        pluginCallback.response(hashMap3);
    }

    private void createWorker(Map map, Plugin.PluginCallback pluginCallback) {
        int i = workId;
        workId = i + 1;
        if (map.get("src") != null) {
            Uri parse = Uri.parse(String.valueOf(map.get("src")));
            File file = new File(getWebViewFragment().getWorkPath() + parse.getPath());
            if (file.exists()) {
                this.worker = new Worker(getWebViewFragment());
                this.worker.start(file);
                WorkerEntity workerEntity = new WorkerEntity();
                workerEntity.handlerKey = map.get("handler_key").toString();
                workerEntity.worker = this.worker;
                workerMap.put(Integer.valueOf(i), workerEntity);
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                hashMap.put("id", Integer.valueOf(i));
                pluginCallback.response(hashMap);
                return;
            }
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("success", false);
        pluginCallback.response(hashMap2);
    }

    private void terminateWorker(Map map, Plugin.PluginCallback pluginCallback) {
        if (map.get("worker_id") != null) {
            int intValue = ((Number) map.get("worker_id")).intValue();
            if (workerMap.containsKey(Integer.valueOf(intValue))) {
                workerMap.get(Integer.valueOf(intValue)).worker.destroyWorker();
                HashMap hashMap = new HashMap();
                hashMap.put("success", true);
                pluginCallback.response(hashMap);
                return;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("success", false);
            hashMap2.put("msg", "can not find worker with this id");
            pluginCallback.response(hashMap2);
            return;
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put("success", false);
        hashMap3.put("msg", "worker_id is empty");
        pluginCallback.response(hashMap3);
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void unload() {
        super.unload();
        Worker worker = this.worker;
        if (worker != null) {
            worker.destroyWorker();
        }
    }
}
