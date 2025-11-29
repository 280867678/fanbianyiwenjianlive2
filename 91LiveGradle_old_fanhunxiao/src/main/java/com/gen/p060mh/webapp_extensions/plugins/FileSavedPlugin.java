package com.gen.p060mh.webapp_extensions.plugins;

import android.os.Build;
import android.support.p002v4.app.NotificationCompat;
import android.text.TextUtils;
import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.UploadListener;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.UploadUtils;
import com.google.gson.Gson;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.entity.C2388Ad;
import com.tencent.smtt.sdk.TbsReaderView;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okhttp3.Response;

/* renamed from: com.gen.mh.webapp_extensions.plugins.FileSavedPlugin */
public class FileSavedPlugin extends Plugin {
    Gson gson = new Gson();
    File rootFile;
    String rootPath = "app:///save_files";

    public FileSavedPlugin() {
        super("saved.file");
    }

    @Override // com.gen.p060mh.webapps.Plugin
    public void ready() {
        super.ready();
    }

    @Override // com.gen.p060mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.m1712i("save.file", str);
        if (this.rootFile == null) {
            this.rootFile = new File(transferPath(this.rootPath));
            if (!this.rootFile.exists()) {
                this.rootFile.mkdir();
            }
        }
        Map<String, Object> map = (Map) this.gson.fromJson(str, Map.class);
        if (map != null) {
            String obj = map.get("action").toString();
            char c = 65535;
            switch (obj.hashCode()) {
                case -934610812:
                    if (obj.equals("remove")) {
                        c = 1;
                        break;
                    }
                    break;
                case -838595071:
                    if (obj.equals("upload")) {
                        c = 7;
                        break;
                    }
                    break;
                case -244213580:
                    if (obj.equals("upload.ext")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 100589:
                    if (obj.equals("env")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3237038:
                    if (obj.equals("info")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3322014:
                    if (obj.equals(C2388Ad.TYPE_LIST)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3522941:
                    if (obj.equals("save")) {
                        c = 0;
                        break;
                    }
                    break;
                case 111449576:
                    if (obj.equals("unzip")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1033411199:
                    if (obj.equals("abort.upload")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    actionSave(map, pluginCallback);
                    return;
                case 1:
                    actionRemove(map, pluginCallback);
                    return;
                case 2:
                    actionList(map, pluginCallback);
                    return;
                case 3:
                    actionInfo(map, pluginCallback);
                    return;
                case 4:
                    actionUnzip(map, pluginCallback);
                    return;
                case 5:
                    actionAbortUpload(map, pluginCallback);
                    return;
                case 6:
                    actionEnv(map, pluginCallback);
                    return;
                case 7:
                    actionUpload(map, pluginCallback);
                    return;
                case '\b':
                    actionUploadExt(map, pluginCallback);
                    return;
                default:
                    pluginCallback.response(null);
                    return;
            }
        } else {
            pluginCallback.response(null);
        }
    }

    /* access modifiers changed from: package-private */
    public void actionSave(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        File file;
        boolean z;
        String str = null;
        String transferPath = map.get(TbsReaderView.KEY_FILE_PATH) != null ? transferPath(map.get(TbsReaderView.KEY_FILE_PATH).toString()) : null;
        if (map.get("tempFilePath") != null) {
            str = transferPath(map.get("tempFilePath").toString());
        }
        boolean z2 = true;
        if (!TextUtils.isEmpty(transferPath)) {
            file = new File(transferPath);
            z = false;
        } else if (!TextUtils.isEmpty(str)) {
            file = new File(str);
            z = true;
        } else {
            backSuccess(false, "file path is null", pluginCallback);
            return;
        }
        if (!file.exists()) {
            backSuccess(false, pluginCallback);
            return;
        }
        String createFileName = createFileName(file.getName());
        File file2 = new File(this.rootFile, createFileName);
        if (z) {
            z2 = file.renameTo(file2);
        } else {
            try {
                copyFile(file, file2);
            } catch (IOException e) {
                e.printStackTrace();
                z2 = false;
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("success", Boolean.valueOf(z2));
        if (z2) {
            hashMap.put("savedFilePath", this.rootPath + "/" + createFileName);
        } else {
            hashMap.put(NotificationCompat.CATEGORY_MESSAGE, "save fail");
        }
        pluginCallback.response(hashMap);
    }

    /* access modifiers changed from: package-private */
    public void actionRemove(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        if (map.get(TbsReaderView.KEY_FILE_PATH) == null) {
            backSuccess(false, pluginCallback);
            return;
        }
        File file = new File(transferPath(map.get(TbsReaderView.KEY_FILE_PATH).toString()));
        if (file.exists()) {
            backSuccess(file.delete(), pluginCallback);
        } else {
            backSuccess(false, pluginCallback);
        }
    }

    /* access modifiers changed from: package-private */
    public void actionList(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        File file = new File(transferPath(this.rootPath));
        if (!file.exists() || !file.isDirectory()) {
            backSuccess(false, pluginCallback);
            return;
        }
        File[] listFiles = file.listFiles();
        ArrayList arrayList = new ArrayList();
        for (File file2 : listFiles) {
            arrayList.add(this.rootPath + "/" + file2.getName());
        }
        HashMap hashMap = new HashMap();
        hashMap.put("success", true);
        hashMap.put("fileList", arrayList);
        pluginCallback.response(hashMap);
    }

    /* access modifiers changed from: package-private */
    public void actionInfo(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        long j;
        if (map.get(TbsReaderView.KEY_FILE_PATH) == null) {
            backSuccess(false, pluginCallback);
            return;
        }
        File file = new File(transferPath(map.get(TbsReaderView.KEY_FILE_PATH).toString()));
        if (file.exists()) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    j = Files.readAttributes(file.toPath(), BasicFileAttributes.class, new LinkOption[0]).creationTime().toMillis();
                } else {
                    j = getCreateTimeFromName(file.getName());
                }
            } catch (Exception unused) {
                j = getCreateTimeFromName(file.getName());
            }
            long length = file.length();
            String str = null;
            if (map.get("digestAlgorithm") != null) {
                try {
                    str = createFileHash(map.get("digestAlgorithm").toString(), new FileInputStream(file));
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
            HashMap hashMap = new HashMap();
            hashMap.put("size", Long.valueOf(length));
            hashMap.put("createTime", Long.valueOf(j));
            if (str != null) {
                hashMap.put("digest", str);
            }
            hashMap.put("success", true);
            pluginCallback.response(hashMap);
            return;
        }
        backSuccess(false, pluginCallback);
    }

    /* access modifiers changed from: package-private */
    public void actionUnzip(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        String transferPath = transferPath(map.get("zipFilePath").toString());
        String transferPath2 = transferPath(map.get("targetPath").toString());
        if (transferPath.endsWith(".zip")) {
            File file = new File(transferPath);
            if (!file.exists()) {
                backSuccess(false, pluginCallback);
                return;
            }
            try {
                backSuccess(unZip(file, transferPath2), pluginCallback);
            } catch (RuntimeException e) {
                backSuccess(false, e.getMessage(), pluginCallback);
            }
        } else {
            backSuccess(false, "the file not zip file", pluginCallback);
        }
    }

    /* access modifiers changed from: package-private */
    public void actionAbortUpload(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        if (map.get(DatabaseFieldConfigLoader.FIELD_NAME_ID) == null) {
            backSuccess(false, "no task id", pluginCallback);
            return;
        }
        backSuccess(UploadUtils.getInstance().cancelRequest(map.get(DatabaseFieldConfigLoader.FIELD_NAME_ID).toString()), "no task can abort", pluginCallback);
    }

    /* access modifiers changed from: package-private */
    public void actionEnv(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("success", true);
        hashMap.put("path", this.rootPath);
        pluginCallback.response(hashMap);
    }

    /* access modifiers changed from: package-private */
    public void actionUpload(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        try {
            String obj = map.get("url").toString();
            File file = new File(transferPath(map.get(TbsReaderView.KEY_FILE_PATH).toString()));
            if (!file.exists()) {
                backSuccess(false, pluginCallback);
            } else {
                new Thread(new Runnable(obj, file, map.get("name").toString(), map, map.get(DatabaseFieldConfigLoader.FIELD_NAME_ID).toString(), pluginCallback) {
                    /* class com.gen.p060mh.webapp_extensions.plugins.$$Lambda$FileSavedPlugin$KPnrN3LXAwkyTAB2iCxKUfcp8 */
                    private final /* synthetic */ String f$1;
                    private final /* synthetic */ File f$2;
                    private final /* synthetic */ String f$3;
                    private final /* synthetic */ Map f$4;
                    private final /* synthetic */ String f$5;
                    private final /* synthetic */ Plugin.PluginCallback f$6;

                    {
                        this.f$1 = r2;
                        this.f$2 = r3;
                        this.f$3 = r4;
                        this.f$4 = r5;
                        this.f$5 = r6;
                        this.f$6 = r7;
                    }

                    public final void run() {
                        FileSavedPlugin.this.lambda$actionUpload$0$FileSavedPlugin(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6);
                    }
                }).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
            backSuccess(false, e.getMessage(), pluginCallback);
        }
    }

    public /* synthetic */ void lambda$actionUpload$0$FileSavedPlugin(String str, File file, String str2, Map map, final String str3, final Plugin.PluginCallback pluginCallback) {
        UploadUtils.getInstance().upload(str, file, str2, map.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER), map.get("formData"), map.get("timeout"), str3, new UploadListener() {
            /* class com.gen.p060mh.webapp_extensions.plugins.FileSavedPlugin.C14981 */

            @Override // com.gen.p060mh.webapps.listener.UploadListener
            public void onProgress(long j, long j2) {
                Logger.m1711i("upload  task " + str3 + " progress" + j + " / " + j2);
            }

            @Override // com.gen.p060mh.webapps.listener.UploadListener
            public void onResponse(Response response) {
                try {
                    int code = response.code();
                    String string = response.body().string();
                    Logger.m1709e("data:" + string);
                    HashMap hashMap = new HashMap();
                    hashMap.put("success", true);
                    hashMap.put("data", (Map) FileSavedPlugin.this.gson.fromJson(string, Map.class));
                    hashMap.put("statusCode", Integer.valueOf(code));
                    pluginCallback.response(hashMap);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* access modifiers changed from: package-private */
    public void actionUploadExt(Map<String, Object> map, Plugin.PluginCallback pluginCallback) {
        try {
            String obj = map.get("url").toString();
            File file = new File(transferPath(map.get(TbsReaderView.KEY_FILE_PATH).toString()));
            if (!file.exists()) {
                backSuccess(false, pluginCallback);
                return;
            }
            new Thread(new Runnable(obj, file, map, map.get("method").toString(), map.get("range").toString(), map.get(DatabaseFieldConfigLoader.FIELD_NAME_ID).toString(), pluginCallback) {
                /* class com.gen.p060mh.webapp_extensions.plugins.$$Lambda$FileSavedPlugin$UIRmtvlyP2aZsGNvvasGJuRQ8 */
                private final /* synthetic */ String f$1;
                private final /* synthetic */ File f$2;
                private final /* synthetic */ Map f$3;
                private final /* synthetic */ String f$4;
                private final /* synthetic */ String f$5;
                private final /* synthetic */ String f$6;
                private final /* synthetic */ Plugin.PluginCallback f$7;

                {
                    this.f$1 = r2;
                    this.f$2 = r3;
                    this.f$3 = r4;
                    this.f$4 = r5;
                    this.f$5 = r6;
                    this.f$6 = r7;
                    this.f$7 = r8;
                }

                public final void run() {
                    FileSavedPlugin.this.lambda$actionUploadExt$1$FileSavedPlugin(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7);
                }
            }).start();
        } catch (Exception e) {
            e.printStackTrace();
            backSuccess(false, e.getMessage(), pluginCallback);
        }
    }

    public /* synthetic */ void lambda$actionUploadExt$1$FileSavedPlugin(String str, File file, Map map, String str2, String str3, final String str4, final Plugin.PluginCallback pluginCallback) {
        UploadUtils.getInstance().upload2(str, file, map.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER), map.get("timeout"), str2, str3, str4, new UploadListener() {
            /* class com.gen.p060mh.webapp_extensions.plugins.FileSavedPlugin.C14992 */

            @Override // com.gen.p060mh.webapps.listener.UploadListener
            public void onProgress(long j, long j2) {
                Logger.m1711i("upload  task " + str4 + " progress" + j + " / " + j2);
            }

            @Override // com.gen.p060mh.webapps.listener.UploadListener
            public void onResponse(Response response) {
                try {
                    int code = response.code();
                    String string = response.body().string();
                    Logger.m1711i("data:" + string);
                    HashMap hashMap = new HashMap();
                    hashMap.put("success", true);
                    hashMap.put("data", (Map) FileSavedPlugin.this.gson.fromJson(string, Map.class));
                    hashMap.put("statusCode", Integer.valueOf(code));
                    pluginCallback.response(hashMap);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* access modifiers changed from: package-private */
    public void backSuccess(boolean z, Plugin.PluginCallback pluginCallback) {
        backSuccess(z, "no file exist", pluginCallback);
    }

    /* access modifiers changed from: package-private */
    public void backSuccess(boolean z, String str, Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("success", Boolean.valueOf(z));
        if (!z) {
            hashMap.put(NotificationCompat.CATEGORY_MESSAGE, str);
        }
        pluginCallback.response(hashMap);
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b3 A[SYNTHETIC, Splitter:B:37:0x00b3] */
    public boolean unZip(File file, String str) throws RuntimeException {
        Throwable th;
        Exception e;
        if (file.exists()) {
            ZipFile zipFile = null;
            try {
                ZipFile zipFile2 = new ZipFile(file);
                try {
                    Enumeration<? extends ZipEntry> entries = zipFile2.entries();
                    boolean z = false;
                    while (entries.hasMoreElements()) {
                        ZipEntry zipEntry = (ZipEntry) entries.nextElement();
                        if (zipEntry.isDirectory()) {
                            new File(str + "/" + zipEntry.getName()).mkdirs();
                        } else {
                            File file2 = new File(str + "/" + zipEntry.getName());
                            if (!file2.getParentFile().exists()) {
                                file2.getParentFile().mkdirs();
                            }
                            file2.createNewFile();
                            InputStream inputStream = zipFile2.getInputStream(zipEntry);
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int read = inputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            fileOutputStream.close();
                            inputStream.close();
                        }
                        z = true;
                    }
                    try {
                        zipFile2.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    zipFile = zipFile2;
                    try {
                        throw new RuntimeException("unzip error from ZipUtils", e);
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile2 = zipFile;
                        if (zipFile2 != null) {
                            try {
                                zipFile2.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (zipFile2 != null) {
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                throw new RuntimeException("unzip error from ZipUtils", e);
            }
        } else {
            throw new RuntimeException("the source file not exist");
        }
    }

    private void copyFile(File file, File file2) throws IOException {
        FileChannel fileChannel;
        Throwable th;
        IOException e;
        FileChannel fileChannel2 = null;
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                fileChannel = new FileOutputStream(file2).getChannel();
                try {
                    fileChannel.transferFrom(channel, 0, channel.size());
                    channel.close();
                } catch (IOException e2) {
                    fileChannel2 = channel;
                    e = e2;
                    try {
                        e.printStackTrace();
                        fileChannel2.close();
                        fileChannel.close();
                    } catch (Throwable th2) {
                        th = th2;
                        fileChannel2.close();
                        fileChannel.close();
                        throw th;
                    }
                } catch (Throwable th3) {
                    fileChannel2 = channel;
                    th = th3;
                    fileChannel2.close();
                    fileChannel.close();
                    throw th;
                }
            } catch (IOException e3) {
                fileChannel2 = channel;
                e = e3;
                fileChannel = null;
                e.printStackTrace();
                fileChannel2.close();
                fileChannel.close();
            } catch (Throwable th4) {
                fileChannel2 = channel;
                th = th4;
                fileChannel = null;
                fileChannel2.close();
                fileChannel.close();
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            fileChannel = null;
            e.printStackTrace();
            fileChannel2.close();
            fileChannel.close();
        } catch (Throwable th5) {
            th = th5;
            fileChannel = null;
            fileChannel2.close();
            fileChannel.close();
            throw th;
        }
        fileChannel.close();
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x003e A[SYNTHETIC, Splitter:B:27:0x003e] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0046 A[Catch:{ IOException -> 0x0042 }] */
    private String createFileHash(String str, InputStream inputStream) {
        Throwable th;
        NoSuchAlgorithmException e;
        byte[] bArr = new byte[0];
        DigestInputStream digestInputStream = null;
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            DigestInputStream digestInputStream2 = new DigestInputStream(inputStream, instance);
            try {
                bArr = instance.digest();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                digestInputStream2.close();
            } catch (NoSuchAlgorithmException e3) {
                e = e3;
                digestInputStream = digestInputStream2;
                try {
                    e.printStackTrace();
                    if (inputStream != null) {
                    }
                    if (digestInputStream != null) {
                    }
                    return byteToHexString(bArr);
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                            throw th;
                        }
                    }
                    if (digestInputStream != null) {
                        digestInputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                digestInputStream = digestInputStream2;
                if (inputStream != null) {
                }
                if (digestInputStream != null) {
                }
                throw th;
            }
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            e.printStackTrace();
            if (inputStream != null) {
                inputStream.close();
            }
            if (digestInputStream != null) {
                digestInputStream.close();
            }
            return byteToHexString(bArr);
        }
        return byteToHexString(bArr);
    }

    private String byteToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(Integer.toHexString(b & 255));
        }
        return sb.toString();
    }

    private String createFileName(String str) {
        return "file_" + new Date().getTime() + (new Random().nextInt(900) + 100) + "_" + str;
    }

    private long getCreateTimeFromName(String str) {
        String str2 = str.split("_")[1];
        return Long.valueOf(str2.substring(0, str2.length() - 3)).longValue();
    }

    private String transferPath(String str) {
        return this.webViewFragment.realPath(str);
    }
}
