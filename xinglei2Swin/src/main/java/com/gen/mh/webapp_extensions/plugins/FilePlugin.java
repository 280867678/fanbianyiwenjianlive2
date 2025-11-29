package com.gen.mh.webapp_extensions.plugins;

import android.util.Base64;
import com.alipay.sdk.util.l;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Utils;
import com.google.gson.Gson;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FilePlugin extends Plugin {
    FilePlugin$FileProcess absolutePath = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            map.put(l.c, FilePlugin.this.getWebViewFragment().realPath((String) list.get(0)));
            return 0;
        }
    };
    FilePlugin$FileProcess access = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            String str = (String) list.get(0);
            ((Number) list.get(1)).intValue();
            if (new File(FilePlugin.this.getWebViewFragment().realPath(str)).exists() != null) {
                return 0;
            }
            map.put("msg", "NoTargetFile");
            return 301;
        }
    };
    FilePlugin$FileProcess appendFile = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            String str = "msg";
            String str2 = (String) list.get(0);
            Object obj = list.get(1);
            Map map2 = (Map) list.get(2);
            list = FilePlugin.this.getWebViewFragment().realPath(str2);
            byte[] dataFrom = Utils.dataFrom(obj);
            try {
                list = new FileOutputStream(new File(list), true);
                list.write(dataFrom);
                list.close();
                return 0;
            } catch (List list2) {
                list2.printStackTrace();
                map.put(str, "FileNotFound");
                return 305;
            } catch (List list22) {
                list22.printStackTrace();
                map.put(str, "FailToAdd");
                return 304;
            }
        }
    };
    FilePlugin$FileProcess copyFile = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            String str = "msg";
            String str2 = (String) list.get(0);
            String str3 = (String) list.get(1);
            str2 = FilePlugin.this.getWebViewFragment().realPath(str2);
            list = FilePlugin.this.getWebViewFragment().realPath(str3);
            try {
                InputStream fileInputStream = new FileInputStream(str2);
                OutputStream fileOutputStream = new FileOutputStream(list);
                Utils.pipe(fileInputStream, fileOutputStream);
                fileInputStream.close();
                fileOutputStream.close();
                return 0;
            } catch (List list2) {
                list2.printStackTrace();
                map.put(str, "No Source File");
                return ErrorCode.ERROR_TBSCORE_SHARE_DIR;
            } catch (List list22) {
                list22.printStackTrace();
                map.put(str, "Fail When Copy");
                return ErrorCode.ERROR_CANLOADVIDEO_RETURN_FALSE;
            }
        }
    };
    FilePlugin$FileProcess mkdir = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            String str = (String) list.get(0);
            Map map2 = (Map) list.get(1);
            str = FilePlugin.this.getWebViewFragment().realPath(str);
            String str2 = "recursive";
            list = map2.containsKey(str2) ? ((Boolean) map2.get(str2)).booleanValue() : null;
            File file = new File(str);
            if (!file.exists()) {
                if (list != null) {
                    file.mkdirs();
                } else {
                    file.mkdir();
                }
            }
            return 0;
        }
    };
    Map<String, FilePlugin$FileProcess> processers = new HashMap();
    FilePlugin$FileProcess readFile = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            String str = "No Target File";
            String str2 = "msg";
            String str3 = (String) list.get(0);
            Map map2 = (Map) list.get(1);
            list = FilePlugin.this.getWebViewFragment().realPath(str3);
            try {
                if (new File(list).exists()) {
                    InputStream fileInputStream = new FileInputStream(list);
                    list = new ByteArrayOutputStream();
                    Utils.pipe(fileInputStream, list);
                    fileInputStream.close();
                    map.put(l.c, Base64.encodeToString(list.toByteArray(), 0));
                    list.close();
                    return 0;
                }
                map.put(str2, str);
                return 341;
            } catch (List list2) {
                list2.printStackTrace();
                map.put(str2, str);
                return 341;
            } catch (List list22) {
                list22.printStackTrace();
                map.put(str2, str);
                return 341;
            }
        }
    };
    FilePlugin$FileProcess readdir = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            String str = (String) list.get(0);
            Map map2 = (Map) list.get(1);
            String str2 = "withFileTypes";
            list = map2.containsKey(str2) ? ((Boolean) map2.get(str2)).booleanValue() : null;
            str = FilePlugin.this.getWebViewFragment().realPath(str);
            if (new File(str).exists()) {
                map.put(l.c, FilePlugin.this.readdir(str, list));
                return 0;
            }
            map.put("msg", "No Dir found");
            return 331;
        }
    };
    FilePlugin$FileProcess rename = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            if (new File(FilePlugin.this.getWebViewFragment().realPath(str)).renameTo(new File(FilePlugin.this.getWebViewFragment().realPath(str2))) != null) {
                return 0;
            }
            map.put("msg", "Fail To Rename");
            return 451;
        }
    };
    FilePlugin$FileProcess rmdir = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            int i = 0;
            File file = new File(FilePlugin.this.getWebViewFragment().realPath((String) list.get(0)));
            String str = "msg";
            if (file.exists() == null) {
                map.put(str, "No Target File");
                return 451;
            } else if (file.isDirectory() != null) {
                if (file.delete() == null) {
                    i = -1;
                }
                return i;
            } else {
                map.put(str, "Target File is not dir");
                return 452;
            }
        }
    };
    FilePlugin$FileProcess rmdir2 = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            String str = (String) list.get(0);
            Map map2 = (Map) list.get(1);
            str = FilePlugin.this.getWebViewFragment().realPath(str);
            String str2 = "recursive";
            list = map2.containsKey(str2) ? ((Boolean) map2.get(str2)).booleanValue() : null;
            File file = new File(FilePlugin.this.getWebViewFragment().realPath(str));
            String str3 = "msg";
            if (!file.exists()) {
                map.put(str3, "No Target File");
                return 451;
            } else if (file.isDirectory()) {
                map = -1;
                if (list != null) {
                    if (Utils.deleteDirWithFile(file) != null) {
                        map = null;
                    }
                    return map;
                }
                if (file.delete() != null) {
                    map = null;
                }
                return map;
            } else {
                map.put(str3, "Target File is not dir");
                return 452;
            }
        }
    };
    FilePlugin$FileProcess stat = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            String str = (String) list.get(0);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("path：");
            stringBuilder.append(str);
            Logger.i(stringBuilder.toString());
            list = FilePlugin.this.getWebViewFragment().realPath(str);
            String str2 = "msg";
            if (new File(list).exists()) {
                HashMap hashMap = new HashMap();
                if (FilePlugin.this.getStat(list, hashMap) == null) {
                    list = new HashMap();
                    str2 = "dev";
                    list.put(str2, Integer.valueOf((String) hashMap.get(str2)));
                    str2 = "ino";
                    list.put(str2, Integer.valueOf((String) hashMap.get(str2)));
                    str2 = "mode";
                    list.put(str2, Integer.valueOf((String) hashMap.get(str2)));
                    str2 = "nlink";
                    list.put(str2, Integer.valueOf((String) hashMap.get(str2)));
                    str2 = "uid";
                    list.put(str2, Integer.valueOf((String) hashMap.get(str2)));
                    str2 = "gid";
                    list.put(str2, Integer.valueOf((String) hashMap.get(str2)));
                    str2 = "rdev";
                    list.put(str2, Integer.valueOf((String) hashMap.get(str2)));
                    str2 = "size";
                    list.put(str2, Long.valueOf((String) hashMap.get(str2)));
                    str2 = "blocks";
                    list.put(str2, Integer.valueOf((String) hashMap.get(str2)));
                    str2 = "blksize";
                    list.put(str2, Integer.valueOf((String) hashMap.get(str2)));
                    list.put("atimeMs", Float.valueOf(Float.valueOf((String) hashMap.get("atime")).floatValue() * 1000.0f));
                    list.put("mtimeMs", Float.valueOf(Float.valueOf((String) hashMap.get("mtime")).floatValue() * 1000.0f));
                    String str3 = (String) hashMap.get("ctime");
                    list.put("ctimeMs", Float.valueOf(Float.valueOf(str3).floatValue() * 1000.0f));
                    list.put("birthtimeMs", Float.valueOf(Float.valueOf(str3).floatValue() * 1000.0f));
                    map.put(l.c, list);
                    return 0;
                }
                map.put(str2, map.get(str2));
                return 462;
            }
            map.put(str2, "No target File");
            return 461;
        }
    };
    FilePlugin$FileProcess unlink = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            if (new File(FilePlugin.this.getWebViewFragment().realPath((String) list.get(0))).delete() != null) {
                return 0;
            }
            map.put("msg", "Fail when unlink");
            return 471;
        }
    };
    FilePlugin$FileProcess writeFile = new FilePlugin$FileProcess() {
        public int process(List list, Map map) {
            String str = "msg";
            String str2 = (String) list.get(0);
            Object obj = list.get(1);
            Map map2 = (Map) list.get(2);
            list = FilePlugin.this.getWebViewFragment().realPath(str2);
            byte[] dataFrom = Utils.dataFrom(obj);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(list));
                fileOutputStream.write(dataFrom);
                fileOutputStream.close();
                return 0;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                map.put(str, "FileNotFound");
                return 481;
            } catch (IOException e2) {
                e2.printStackTrace();
                map.put(str, "FailToAdd");
                return 481;
            }
        }
    };

    native int getStat(String str, Map map);

    public native List<Map> readdir(String str, boolean z);

    static {
        System.loadLibrary("filesystem");
    }

    public FilePlugin() {
        super("filesystem");
        this.processers.put("access", this.access);
        this.processers.put("appendFile", this.appendFile);
        this.processers.put("copyFile", this.copyFile);
        this.processers.put("mkdir", this.mkdir);
        this.processers.put("readdir", this.readdir);
        this.processers.put("readFile", this.readFile);
        this.processers.put("rename", this.rename);
        this.processers.put("rmdir", this.rmdir);
        this.processers.put("stat", this.stat);
        this.processers.put("unlink", this.unlink);
        this.processers.put("writeFile", this.writeFile);
        this.processers.put("absolutePath", this.absolutePath);
        this.processers.put("rmdir2", this.rmdir2);
        Integer num = new Integer(1);
    }

    public void process(String str, PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String str2 = (String) map.get("action");
        List list = (List) map.get("params");
        String str3 = "code";
        if (this.processers.containsKey(str2)) {
            FilePlugin$FileProcess filePlugin$FileProcess = (FilePlugin$FileProcess) this.processers.get(str2);
            Map hashMap = new HashMap();
            hashMap.put(str3, Integer.valueOf(filePlugin$FileProcess.process(list, hashMap)));
            pluginCallback.response(hashMap);
            return;
        }
        str = new HashMap();
        str.put(str3, Integer.valueOf(404));
        str.put("msg", "No Method");
        pluginCallback.response(str);
    }
}
