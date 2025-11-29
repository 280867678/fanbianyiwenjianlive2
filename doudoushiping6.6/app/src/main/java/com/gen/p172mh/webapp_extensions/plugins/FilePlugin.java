package com.gen.p172mh.webapp_extensions.plugins;

import android.util.Base64;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.gson.Gson;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.FilePlugin */
/* loaded from: classes4.dex */
public class FilePlugin extends Plugin {

    /* renamed from: a */
    Map<String, AbstractC5301a> f15648a = new HashMap();

    /* renamed from: b */
    AbstractC5301a f15649b = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.1
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            ((Number) list.get(1)).intValue();
            if (new File(FilePlugin.this.getWebViewFragment().realPath((String) list.get(0))).exists()) {
                return 0;
            }
            map.put("msg", "NoTargetFile");
            return 301;
        }
    };

    /* renamed from: c */
    AbstractC5301a f15650c = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.6
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            Object obj = list.get(1);
            Map map2 = (Map) list.get(2);
            String realPath = FilePlugin.this.getWebViewFragment().realPath((String) list.get(0));
            byte[] dataFrom = Utils.dataFrom(obj);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(realPath), true);
                fileOutputStream.write(dataFrom);
                fileOutputStream.close();
                return 0;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                map.put("msg", "FileNotFound");
                return 305;
            } catch (IOException e2) {
                e2.printStackTrace();
                map.put("msg", "FailToAdd");
                return 304;
            }
        }
    };

    /* renamed from: d */
    AbstractC5301a f15651d = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.7
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            String realPath = FilePlugin.this.getWebViewFragment().realPath((String) list.get(0));
            String realPath2 = FilePlugin.this.getWebViewFragment().realPath((String) list.get(1));
            try {
                FileInputStream fileInputStream = new FileInputStream(realPath);
                FileOutputStream fileOutputStream = new FileOutputStream(realPath2);
                Utils.pipe(fileInputStream, fileOutputStream);
                fileInputStream.close();
                fileOutputStream.close();
                return 0;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                map.put("msg", "No Source File");
                return TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR;
            } catch (IOException e2) {
                e2.printStackTrace();
                map.put("msg", "Fail When Copy");
                return TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_FALSE;
            }
        }
    };

    /* renamed from: e */
    AbstractC5301a f15652e = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.8
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            Map map2 = (Map) list.get(1);
            String realPath = FilePlugin.this.getWebViewFragment().realPath((String) list.get(0));
            boolean booleanValue = map2.containsKey("recursive") ? ((Boolean) map2.get("recursive")).booleanValue() : false;
            File file = new File(realPath);
            if (!file.exists()) {
                if (booleanValue) {
                    file.mkdirs();
                } else {
                    file.mkdir();
                }
            }
            return 0;
        }
    };

    /* renamed from: f */
    AbstractC5301a f15653f = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.9
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            String str = (String) list.get(0);
            Map map2 = (Map) list.get(1);
            boolean booleanValue = map2.containsKey("withFileTypes") ? ((Boolean) map2.get("withFileTypes")).booleanValue() : false;
            String realPath = FilePlugin.this.getWebViewFragment().realPath(str);
            if (new File(realPath).exists()) {
                map.put("result", FilePlugin.this.readdir(realPath, booleanValue));
                return 0;
            }
            map.put("msg", "No Dir found");
            return TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_EMPTY_BUNDLE;
        }
    };

    /* renamed from: g */
    AbstractC5301a f15654g = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.10
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            Map map2 = (Map) list.get(1);
            String realPath = FilePlugin.this.getWebViewFragment().realPath((String) list.get(0));
            try {
                if (!new File(realPath).exists()) {
                    map.put("msg", "No Target File");
                    return 341;
                }
                FileInputStream fileInputStream = new FileInputStream(realPath);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Utils.pipe(fileInputStream, byteArrayOutputStream);
                fileInputStream.close();
                map.put("result", Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0));
                byteArrayOutputStream.close();
                return 0;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                map.put("msg", "No Target File");
                return 341;
            } catch (IOException e2) {
                e2.printStackTrace();
                map.put("msg", "No Target File");
                return 341;
            }
        }
    };

    /* renamed from: h */
    AbstractC5301a f15655h = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.11
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            if (new File(FilePlugin.this.getWebViewFragment().realPath((String) list.get(0))).renameTo(new File(FilePlugin.this.getWebViewFragment().realPath((String) list.get(1))))) {
                return 0;
            }
            map.put("msg", "Fail To Rename");
            return 451;
        }
    };

    /* renamed from: i */
    AbstractC5301a f15656i = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.12
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            File file = new File(FilePlugin.this.getWebViewFragment().realPath((String) list.get(0)));
            if (!file.exists()) {
                map.put("msg", "No Target File");
                return 451;
            } else if (file.isDirectory()) {
                return file.delete() ? 0 : -1;
            } else {
                map.put("msg", "Target File is not dir");
                return 452;
            }
        }
    };

    /* renamed from: j */
    AbstractC5301a f15657j = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.13
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            Map map2 = (Map) list.get(1);
            String realPath = FilePlugin.this.getWebViewFragment().realPath((String) list.get(0));
            boolean booleanValue = map2.containsKey("recursive") ? ((Boolean) map2.get("recursive")).booleanValue() : false;
            File file = new File(FilePlugin.this.getWebViewFragment().realPath(realPath));
            if (!file.exists()) {
                map.put("msg", "No Target File");
                return 451;
            } else if (file.isDirectory()) {
                return booleanValue ? Utils.deleteDirWithFile(file) ? 0 : -1 : file.delete() ? 0 : -1;
            } else {
                map.put("msg", "Target File is not dir");
                return 452;
            }
        }
    };

    /* renamed from: k */
    AbstractC5301a f15658k = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.2
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            String str = (String) list.get(0);
            Logger.m51441i("path：" + str);
            String realPath = FilePlugin.this.getWebViewFragment().realPath(str);
            if (new File(realPath).exists()) {
                HashMap hashMap = new HashMap();
                if (FilePlugin.this.getStat(realPath, hashMap) == 0) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("dev", Integer.valueOf((String) hashMap.get("dev")));
                    hashMap2.put("ino", Integer.valueOf((String) hashMap.get("ino")));
                    hashMap2.put("mode", Integer.valueOf((String) hashMap.get("mode")));
                    hashMap2.put("nlink", Integer.valueOf((String) hashMap.get("nlink")));
                    hashMap2.put("uid", Integer.valueOf((String) hashMap.get("uid")));
                    hashMap2.put("gid", Integer.valueOf((String) hashMap.get("gid")));
                    hashMap2.put("rdev", Integer.valueOf((String) hashMap.get("rdev")));
                    hashMap2.put("size", Long.valueOf((String) hashMap.get("size")));
                    hashMap2.put("blocks", Integer.valueOf((String) hashMap.get("blocks")));
                    hashMap2.put("blksize", Integer.valueOf((String) hashMap.get("blksize")));
                    hashMap2.put("atimeMs", Float.valueOf(Float.valueOf((String) hashMap.get("atime")).floatValue() * 1000.0f));
                    hashMap2.put("mtimeMs", Float.valueOf(Float.valueOf((String) hashMap.get("mtime")).floatValue() * 1000.0f));
                    String str2 = (String) hashMap.get("ctime");
                    hashMap2.put("ctimeMs", Float.valueOf(Float.valueOf(str2).floatValue() * 1000.0f));
                    hashMap2.put("birthtimeMs", Float.valueOf(Float.valueOf(str2).floatValue() * 1000.0f));
                    map.put("result", hashMap2);
                    return 0;
                }
                map.put("msg", map.get("msg"));
                return 462;
            }
            map.put("msg", "No target File");
            return 461;
        }
    };

    /* renamed from: l */
    AbstractC5301a f15659l = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.3
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            if (new File(FilePlugin.this.getWebViewFragment().realPath((String) list.get(0))).delete()) {
                return 0;
            }
            map.put("msg", "Fail when unlink");
            return 471;
        }
    };

    /* renamed from: m */
    AbstractC5301a f15660m = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.4
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            Object obj = list.get(1);
            Map map2 = (Map) list.get(2);
            String realPath = FilePlugin.this.getWebViewFragment().realPath((String) list.get(0));
            byte[] dataFrom = Utils.dataFrom(obj);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(realPath));
                fileOutputStream.write(dataFrom);
                fileOutputStream.close();
                return 0;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                map.put("msg", "FileNotFound");
                return 481;
            } catch (IOException e2) {
                e2.printStackTrace();
                map.put("msg", "FailToAdd");
                return 481;
            }
        }
    };

    /* renamed from: n */
    AbstractC5301a f15661n = new AbstractC5301a() { // from class: com.gen.mh.webapp_extensions.plugins.FilePlugin.5
        @Override // com.gen.p172mh.webapp_extensions.plugins.FilePlugin.AbstractC5301a
        /* renamed from: a */
        public int mo52207a(List list, Map map) {
            map.put("result", FilePlugin.this.getWebViewFragment().realPath((String) list.get(0)));
            return 0;
        }
    };

    /* renamed from: com.gen.mh.webapp_extensions.plugins.FilePlugin$a */
    /* loaded from: classes4.dex */
    private interface AbstractC5301a {
        /* renamed from: a */
        int mo52207a(List list, Map map);
    }

    native int getStat(String str, Map map);

    public native List<Map> readdir(String str, boolean z);

    static {
        System.loadLibrary("filesystem");
    }

    public FilePlugin() {
        super("filesystem");
        this.f15648a.put(C16041ao.f49836P, this.f15649b);
        this.f15648a.put("appendFile", this.f15650c);
        this.f15648a.put("copyFile", this.f15651d);
        this.f15648a.put("mkdir", this.f15652e);
        this.f15648a.put("readdir", this.f15653f);
        this.f15648a.put("readFile", this.f15654g);
        this.f15648a.put("rename", this.f15655h);
        this.f15648a.put("rmdir", this.f15656i);
        this.f15648a.put("stat", this.f15658k);
        this.f15648a.put("unlink", this.f15659l);
        this.f15648a.put("writeFile", this.f15660m);
        this.f15648a.put("absolutePath", this.f15661n);
        this.f15648a.put("rmdir2", this.f15657j);
        new Integer(1);
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String str2 = (String) map.get("action");
        List list = (List) map.get("params");
        if (this.f15648a.containsKey(str2)) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16323b.f50960t, Integer.valueOf(this.f15648a.get(str2).mo52207a(list, hashMap)));
            bVar.response(hashMap);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put(C16323b.f50960t, 404);
        hashMap2.put("msg", "No Method");
        bVar.response(hashMap2);
    }
}
