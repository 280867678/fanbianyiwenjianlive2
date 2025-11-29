package com.gen.mh.webapps.pugins;

import android.net.Uri;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.server.runtime.V8BaseRuntime;
import com.gen.mh.webapps.server.worker.Worker;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class WorkPlugin extends Plugin {
    public static int workId = 100001;
    public static Map<Integer, WorkPlugin$WorkerEntity> workerMap = new HashMap();
    Worker worker;

    public WorkPlugin() {
        super("worker");
    }

    public void process(String str, PluginCallback pluginCallback) {
        int i;
        Logger.i(str);
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String valueOf = String.valueOf(map.get("action"));
        int hashCode = valueOf.hashCode();
        if (hashCode != -1352294148) {
            if (hashCode != 1490029383) {
                if (hashCode == 2035990113) {
                    if (valueOf.equals("terminate")) {
                        i = 1;
                        if (i == 0) {
                            createWorker(map, pluginCallback);
                        } else if (i == 1) {
                            terminateWorker(map, pluginCallback);
                        } else if (i == 2) {
                            postMessage(map, pluginCallback);
                        }
                    }
                }
            } else if (valueOf.equals("postMessage")) {
                i = 2;
                if (i == 0) {
                    createWorker(map, pluginCallback);
                } else if (i == 1) {
                    terminateWorker(map, pluginCallback);
                } else if (i == 2) {
                    postMessage(map, pluginCallback);
                }
            }
        } else if (valueOf.equals("create")) {
            i = 0;
            if (i == 0) {
                createWorker(map, pluginCallback);
            } else if (i == 1) {
                terminateWorker(map, pluginCallback);
            } else if (i == 2) {
                postMessage(map, pluginCallback);
            }
        }
        i = -1;
        if (i == 0) {
            createWorker(map, pluginCallback);
        } else if (i == 1) {
            terminateWorker(map, pluginCallback);
        } else if (i == 2) {
            postMessage(map, pluginCallback);
        }
    }

    private void postMessage(Map map, PluginCallback pluginCallback) {
        String str = "id";
        Object obj = map.get(str);
        String str2 = "msg";
        Boolean valueOf = Boolean.valueOf(false);
        String str3 = "success";
        if (obj != null) {
            int intValue = ((Number) map.get(str)).intValue();
            if (workerMap.containsKey(Integer.valueOf(intValue))) {
                ((WorkPlugin$WorkerEntity) workerMap.get(Integer.valueOf(intValue))).worker.postMessage(((WorkPlugin$WorkerEntity) workerMap.get(Integer.valueOf(intValue))).handlerKey, (Map) map.get("data"));
                map = new HashMap();
                map.put(str3, Boolean.valueOf(true));
                pluginCallback.response(map);
                return;
            }
            map = new HashMap();
            map.put(str3, valueOf);
            map.put(str2, "can not find worker with this id");
            pluginCallback.response(map);
            return;
        }
        map = new HashMap();
        map.put(str3, valueOf);
        map.put(str2, "worker_id is empty");
        pluginCallback.response(map);
    }

    private void createWorker(Map map, PluginCallback pluginCallback) {
        int i = workId;
        workId = i + 1;
        String str = "src";
        String str2 = "success";
        if (map.get(str) != null) {
            Uri parse = Uri.parse(String.valueOf(map.get(str)));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getWebViewFragment().getWorkPath());
            stringBuilder.append(parse.getPath());
            File file = new File(stringBuilder.toString());
            if (file.exists()) {
                this.worker = new Worker(getWebViewFragment());
                this.worker.start(file);
                WorkPlugin$WorkerEntity workPlugin$WorkerEntity = new WorkPlugin$WorkerEntity();
                workPlugin$WorkerEntity.handlerKey = map.get("handler_key").toString();
                workPlugin$WorkerEntity.worker = this.worker;
                workerMap.put(Integer.valueOf(i), workPlugin$WorkerEntity);
                map = new HashMap();
                map.put(str2, Boolean.valueOf(true));
                map.put("id", Integer.valueOf(i));
                pluginCallback.response(map);
            } else {
                return;
            }
        }
        map = new HashMap();
        map.put(str2, Boolean.valueOf(false));
        pluginCallback.response(map);
    }

    private void terminateWorker(Map map, PluginCallback pluginCallback) {
        String str = "worker_id";
        Object obj = map.get(str);
        String str2 = "msg";
        Boolean valueOf = Boolean.valueOf(false);
        String str3 = "success";
        if (obj != null) {
            map = ((Number) map.get(str)).intValue();
            if (workerMap.containsKey(Integer.valueOf(map))) {
                ((WorkPlugin$WorkerEntity) workerMap.get(Integer.valueOf(map))).worker.destroyWorker();
                map = new HashMap();
                map.put(str3, Boolean.valueOf(true));
                pluginCallback.response(map);
                return;
            }
            map = new HashMap();
            map.put(str3, valueOf);
            map.put(str2, "can not find worker with this id");
            pluginCallback.response(map);
            return;
        }
        map = new HashMap();
        map.put(str3, valueOf);
        map.put(str2, "worker_id is empty");
        pluginCallback.response(map);
    }

    public void unload() {
        super.unload();
        V8BaseRuntime v8BaseRuntime = this.worker;
        if (v8BaseRuntime != null) {
            v8BaseRuntime.destroyWorker();
        }
    }
}
