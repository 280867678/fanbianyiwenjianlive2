package com.gen.mh.webapp_extensions.plugins;

import android.text.TextUtils;
import com.alipay.sdk.packet.e;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.UploadListener;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.UploadUtils;
import com.google.gson.Gson;
import com.tencent.smtt.sdk.TbsReaderView;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okhttp3.Response;

public class FileSavedPlugin extends Plugin {
    Gson gson = new Gson();
    File rootFile;
    String rootPath = "app:///save_files";

    public FileSavedPlugin() {
        super("saved.file");
    }

    public void ready() {
        super.ready();
    }

    public void process(String str, PluginCallback pluginCallback) {
        Logger.i("save.file", str);
        if (this.rootFile == null) {
            this.rootFile = new File(transferPath(this.rootPath));
            if (!this.rootFile.exists()) {
                this.rootFile.mkdir();
            }
        }
        Map map = (Map) this.gson.fromJson(str, Map.class);
        if (map != null) {
            String obj = map.get("action").toString();
            Object obj2 = -1;
            switch (obj.hashCode()) {
                case -934610812:
                    if (obj.equals("remove")) {
                        obj2 = 1;
                        break;
                    }
                    break;
                case -838595071:
                    if (obj.equals("upload")) {
                        obj2 = 7;
                        break;
                    }
                    break;
                case -244213580:
                    if (obj.equals("upload.ext")) {
                        obj2 = 8;
                        break;
                    }
                    break;
                case 100589:
                    if (obj.equals("env")) {
                        obj2 = 6;
                        break;
                    }
                    break;
                case 3237038:
                    if (obj.equals("info")) {
                        obj2 = 3;
                        break;
                    }
                    break;
                case 3322014:
                    if (obj.equals("list")) {
                        obj2 = 2;
                        break;
                    }
                    break;
                case 3522941:
                    if (obj.equals("save")) {
                        obj2 = null;
                        break;
                    }
                    break;
                case 111449576:
                    if (obj.equals("unzip")) {
                        obj2 = 4;
                        break;
                    }
                    break;
                case 1033411199:
                    if (obj.equals("abort.upload")) {
                        obj2 = 5;
                        break;
                    }
                    break;
                default:
                    break;
            }
            switch (obj2) {
                case null:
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
                case 8:
                    actionUploadExt(map, pluginCallback);
                    return;
                default:
                    pluginCallback.response(null);
                    return;
            }
        }
        pluginCallback.response(null);
    }

    void actionSave(Map<String, Object> map, PluginCallback pluginCallback) {
        String str = TbsReaderView.KEY_FILE_PATH;
        Object obj = null;
        Object transferPath = map.get(str) != null ? transferPath(map.get(str).toString()) : null;
        String str2 = "tempFilePath";
        if (map.get(str2) != null) {
            obj = transferPath(map.get(str2).toString());
        }
        boolean z = true;
        if (TextUtils.isEmpty(transferPath) == null) {
            map = new File(transferPath);
            transferPath = null;
        } else if (TextUtils.isEmpty(obj) == null) {
            map = new File(obj);
            transferPath = 1;
        } else {
            backSuccess(false, "file path is null", pluginCallback);
            return;
        }
        if (map.exists()) {
            String createFileName = createFileName(map.getName());
            File file = new File(this.rootFile, createFileName);
            if (transferPath != null) {
                z = map.renameTo(file);
            } else {
                try {
                    copyFile(map, file);
                } catch (Map<String, Object> map2) {
                    map2.printStackTrace();
                    z = false;
                }
            }
            map2 = new HashMap();
            map2.put("success", Boolean.valueOf(z));
            if (z) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.rootPath);
                stringBuilder.append("/");
                stringBuilder.append(createFileName);
                map2.put("savedFilePath", stringBuilder.toString());
            } else {
                map2.put("msg", "save fail");
            }
            pluginCallback.response(map2);
            return;
        }
        backSuccess(false, pluginCallback);
    }

    void actionRemove(Map<String, Object> map, PluginCallback pluginCallback) {
        String str = TbsReaderView.KEY_FILE_PATH;
        if (map.get(str) == null) {
            backSuccess(false, pluginCallback);
            return;
        }
        File file = new File(transferPath(map.get(str).toString()));
        if (file.exists() != null) {
            backSuccess(file.delete(), pluginCallback);
        } else {
            backSuccess(false, pluginCallback);
        }
    }

    void actionList(Map<String, Object> map, PluginCallback pluginCallback) {
        File file = new File(transferPath(this.rootPath));
        int i = 0;
        if (file.exists() == null || file.isDirectory() == null) {
            backSuccess(false, pluginCallback);
            return;
        }
        map = file.listFiles();
        List arrayList = new ArrayList();
        int length = map.length;
        while (i < length) {
            File file2 = map[i];
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.rootPath);
            stringBuilder.append("/");
            stringBuilder.append(file2.getName());
            arrayList.add(stringBuilder.toString());
            i++;
        }
        map = new HashMap();
        map.put("success", Boolean.valueOf(true));
        map.put("fileList", arrayList);
        pluginCallback.response(map);
    }

    void actionInfo(java.util.Map<java.lang.String, java.lang.Object> r9, com.gen.mh.webapps.Plugin.PluginCallback r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = "filePath";
        r1 = r9.get(r0);
        r2 = 0;
        if (r1 != 0) goto L_0x000d;
    L_0x0009:
        r8.backSuccess(r2, r10);
        return;
    L_0x000d:
        r0 = r9.get(r0);
        r0 = r0.toString();
        r0 = r8.transferPath(r0);
        r1 = new java.io.File;
        r1.<init>(r0);
        r0 = r1.exists();
        if (r0 == 0) goto L_0x009f;
    L_0x0024:
        r0 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x0048 }
        r3 = 26;	 Catch:{ Exception -> 0x0048 }
        if (r0 < r3) goto L_0x003f;	 Catch:{ Exception -> 0x0048 }
    L_0x002a:
        r0 = r1.toPath();	 Catch:{ Exception -> 0x0048 }
        r3 = java.nio.file.attribute.BasicFileAttributes.class;	 Catch:{ Exception -> 0x0048 }
        r2 = new java.nio.file.LinkOption[r2];	 Catch:{ Exception -> 0x0048 }
        r0 = java.nio.file.Files.readAttributes(r0, r3, r2);	 Catch:{ Exception -> 0x0048 }
        r0 = r0.creationTime();	 Catch:{ Exception -> 0x0048 }
        r2 = r0.toMillis();	 Catch:{ Exception -> 0x0048 }
        goto L_0x0050;	 Catch:{ Exception -> 0x0048 }
    L_0x003f:
        r0 = r1.getName();	 Catch:{ Exception -> 0x0048 }
        r2 = r8.getCreateTimeFromName(r0);	 Catch:{ Exception -> 0x0048 }
        goto L_0x0050;
    L_0x0048:
        r0 = r1.getName();
        r2 = r8.getCreateTimeFromName(r0);
    L_0x0050:
        r4 = r1.length();
        r0 = 0;
        r6 = "digestAlgorithm";
        r7 = r9.get(r6);
        if (r7 == 0) goto L_0x0073;
    L_0x005d:
        r9 = r9.get(r6);
        r9 = r9.toString();
        r6 = new java.io.FileInputStream;	 Catch:{ FileNotFoundException -> 0x006f }
        r6.<init>(r1);	 Catch:{ FileNotFoundException -> 0x006f }
        r0 = r8.createFileHash(r9, r6);	 Catch:{ FileNotFoundException -> 0x006f }
        goto L_0x0073;
    L_0x006f:
        r9 = move-exception;
        r9.printStackTrace();
    L_0x0073:
        r9 = new java.util.HashMap;
        r9.<init>();
        r1 = java.lang.Long.valueOf(r4);
        r4 = "size";
        r9.put(r4, r1);
        r1 = java.lang.Long.valueOf(r2);
        r2 = "createTime";
        r9.put(r2, r1);
        if (r0 == 0) goto L_0x0091;
    L_0x008c:
        r1 = "digest";
        r9.put(r1, r0);
    L_0x0091:
        r0 = 1;
        r0 = java.lang.Boolean.valueOf(r0);
        r1 = "success";
        r9.put(r1, r0);
        r10.response(r9);
        goto L_0x00a2;
    L_0x009f:
        r8.backSuccess(r2, r10);
    L_0x00a2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.plugins.FileSavedPlugin.actionInfo(java.util.Map, com.gen.mh.webapps.Plugin$PluginCallback):void");
    }

    void actionUnzip(Map<String, Object> map, PluginCallback pluginCallback) {
        String transferPath = transferPath(map.get("zipFilePath").toString());
        map = transferPath(map.get("targetPath").toString());
        if (transferPath.endsWith(".zip")) {
            File file = new File(transferPath);
            if (file.exists()) {
                try {
                    backSuccess(unZip(file, map), pluginCallback);
                } catch (Map<String, Object> map2) {
                    backSuccess(false, map2.getMessage(), pluginCallback);
                }
            } else {
                backSuccess(false, pluginCallback);
                return;
            }
        }
        backSuccess(false, "the file not zip file", pluginCallback);
    }

    void actionAbortUpload(Map<String, Object> map, PluginCallback pluginCallback) {
        String str = "id";
        if (map.get(str) == null) {
            backSuccess(null, "no task id", pluginCallback);
            return;
        }
        backSuccess(UploadUtils.getInstance().cancelRequest(map.get(str).toString()), "no task can abort", pluginCallback);
    }

    void actionEnv(Map<String, Object> map, PluginCallback pluginCallback) {
        map = new HashMap();
        map.put("success", Boolean.valueOf(true));
        map.put("path", this.rootPath);
        pluginCallback.response(map);
    }

    void actionUpload(Map<String, Object> map, PluginCallback pluginCallback) {
        try {
            String obj = map.get("url").toString();
            File file = new File(transferPath(map.get(TbsReaderView.KEY_FILE_PATH).toString()));
            if (file.exists()) {
                new Thread(new -$$Lambda$FileSavedPlugin$KPnrN3LXA-w-kyTAB2iCxKUfcp8(this, obj, file, map.get("name").toString(), map, map.get("id").toString(), pluginCallback)).start();
                return;
            }
            backSuccess(false, pluginCallback);
        } catch (Map<String, Object> map2) {
            map2.printStackTrace();
            backSuccess(false, map2.getMessage(), pluginCallback);
        }
    }

    public /* synthetic */ void lambda$actionUpload$0$FileSavedPlugin(String str, File file, String str2, Map map, final String str3, final PluginCallback pluginCallback) {
        UploadUtils.getInstance().upload(str, file, str2, map.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER), map.get("formData"), map.get("timeout"), str3, new UploadListener() {
            public void onProgress(long j, long j2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("upload  task ");
                stringBuilder.append(str3);
                stringBuilder.append(" progress");
                stringBuilder.append(j);
                stringBuilder.append(" / ");
                stringBuilder.append(j2);
                Logger.i(stringBuilder.toString());
            }

            public void onResponse(Response response) {
                try {
                    int code = response.code();
                    response = response.body().string();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("data:");
                    stringBuilder.append(response);
                    Logger.e(stringBuilder.toString());
                    Map map = (Map) FileSavedPlugin.this.gson.fromJson(response, Map.class);
                    Map hashMap = new HashMap();
                    hashMap.put("success", Boolean.valueOf(true));
                    hashMap.put("data", map);
                    hashMap.put("statusCode", Integer.valueOf(code));
                    pluginCallback.response(hashMap);
                } catch (Response response2) {
                    response2.printStackTrace();
                }
            }
        });
    }

    void actionUploadExt(Map<String, Object> map, PluginCallback pluginCallback) {
        String str = "range";
        try {
            String obj = map.get("url").toString();
            File file = new File(transferPath(map.get(TbsReaderView.KEY_FILE_PATH).toString()));
            if (file.exists()) {
                new Thread(new -$$Lambda$FileSavedPlugin$UIRmtvlyP2aZsGNvv-asGJuRQ-8(this, obj, file, map, map.get(e.q).toString(), map.containsKey(str) ? map.get(str).toString() : null, map.get("id").toString(), pluginCallback)).start();
                return;
            }
            backSuccess(false, pluginCallback);
        } catch (Map<String, Object> map2) {
            map2.printStackTrace();
            backSuccess(false, map2.getMessage(), pluginCallback);
        }
    }

    public /* synthetic */ void lambda$actionUploadExt$1$FileSavedPlugin(String str, File file, Map map, String str2, String str3, String str4, PluginCallback pluginCallback) {
        Map map2 = map;
        FileSavedPlugin fileSavedPlugin = this;
        final String str5 = str4;
        final PluginCallback pluginCallback2 = pluginCallback;
        UploadUtils.getInstance().upload2(str, file, map.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER), map.get("timeout"), str2, str3, str5, new UploadListener() {
            public void onProgress(long j, long j2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("upload  task ");
                stringBuilder.append(str5);
                stringBuilder.append(" progress");
                stringBuilder.append(j);
                stringBuilder.append(" / ");
                stringBuilder.append(j2);
                Logger.i(stringBuilder.toString());
            }

            public void onResponse(Response response) {
                try {
                    int code = response.code();
                    response = response.body().string();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("data:");
                    stringBuilder.append(response);
                    Logger.i(stringBuilder.toString());
                    Map hashMap = new HashMap();
                    hashMap.put("success", Boolean.valueOf(true));
                    hashMap.put("data", response);
                    hashMap.put("statusCode", Integer.valueOf(code));
                    pluginCallback2.response(hashMap);
                } catch (Response response2) {
                    response2.printStackTrace();
                }
            }
        });
    }

    void backSuccess(boolean z, PluginCallback pluginCallback) {
        backSuccess(z, "no file exist", pluginCallback);
    }

    void backSuccess(boolean z, String str, PluginCallback pluginCallback) {
        Map hashMap = new HashMap();
        hashMap.put("success", Boolean.valueOf(z));
        if (!z) {
            hashMap.put("msg", str);
        }
        pluginCallback.response(hashMap);
    }

    public boolean unZip(File file, String str) throws RuntimeException {
        ZipFile zipFile;
        if (file.exists()) {
            ZipFile zipFile2 = null;
            try {
                zipFile = new ZipFile(file);
                try {
                    file = zipFile.entries();
                    boolean z = false;
                    while (file.hasMoreElements()) {
                        ZipEntry zipEntry = (ZipEntry) file.nextElement();
                        String str2 = "/";
                        if (zipEntry.isDirectory()) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(str);
                            stringBuilder.append(str2);
                            stringBuilder.append(zipEntry.getName());
                            new File(stringBuilder.toString()).mkdirs();
                        } else {
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str);
                            stringBuilder2.append(str2);
                            stringBuilder2.append(zipEntry.getName());
                            File file2 = new File(stringBuilder2.toString());
                            if (!file2.getParentFile().exists()) {
                                file2.getParentFile().mkdirs();
                            }
                            file2.createNewFile();
                            InputStream inputStream = zipFile.getInputStream(zipEntry);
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
                        zipFile.close();
                    } catch (File file3) {
                        file3.printStackTrace();
                    }
                    return z;
                } catch (Exception e) {
                    file3 = e;
                    zipFile2 = zipFile;
                } catch (Throwable th) {
                    file3 = th;
                }
            } catch (Exception e2) {
                file3 = e2;
                try {
                    throw new RuntimeException("unzip error from ZipUtils", file3);
                } catch (Throwable th2) {
                    file3 = th2;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (String str3) {
                            str3.printStackTrace();
                        }
                    }
                    throw file3;
                }
            }
        }
        throw new RuntimeException("the source file not exist");
    }

    private void copyFile(File file, File file2) throws IOException {
        FileChannel fileChannel = null;
        try {
            file = new FileInputStream(file).getChannel();
            try {
                file2 = new FileOutputStream(file2).getChannel();
                try {
                    file2.transferFrom(file, 0, file.size());
                    file.close();
                } catch (IOException e) {
                    IOException iOException = e;
                    fileChannel = file;
                    file = iOException;
                    try {
                        file.printStackTrace();
                        fileChannel.close();
                        file2.close();
                    } catch (Throwable th) {
                        file = th;
                        fileChannel.close();
                        file2.close();
                        throw file;
                    }
                } catch (Throwable th2) {
                    Throwable th3 = th2;
                    fileChannel = file;
                    file = th3;
                    fileChannel.close();
                    file2.close();
                    throw file;
                }
            } catch (File file22) {
                fileChannel = file;
                file = file22;
                file22 = null;
                file.printStackTrace();
                fileChannel.close();
                file22.close();
            } catch (File file222) {
                fileChannel = file;
                file = file222;
                file222 = null;
                fileChannel.close();
                file222.close();
                throw file;
            }
        } catch (IOException e2) {
            file = e2;
            file222 = null;
            file.printStackTrace();
            fileChannel.close();
            file222.close();
        } catch (Throwable th4) {
            file = th4;
            file222 = null;
            fileChannel.close();
            file222.close();
            throw file;
        }
        file222.close();
    }

    private String createFileHash(String str, InputStream inputStream) {
        byte[] bArr = new byte[0];
        DigestInputStream digestInputStream = null;
        try {
            str = MessageDigest.getInstance(str);
            DigestInputStream digestInputStream2 = new DigestInputStream(inputStream, str);
            try {
                bArr = str.digest();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (String str2) {
                        str2.printStackTrace();
                    }
                }
                digestInputStream2.close();
            } catch (NoSuchAlgorithmException e) {
                str2 = e;
                digestInputStream = digestInputStream2;
                try {
                    str2.printStackTrace();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (digestInputStream != null) {
                        digestInputStream.close();
                    }
                    return byteToHexString(bArr);
                } catch (Throwable th) {
                    str2 = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (InputStream inputStream2) {
                            inputStream2.printStackTrace();
                            throw str2;
                        }
                    }
                    if (digestInputStream != null) {
                        digestInputStream.close();
                    }
                    throw str2;
                }
            } catch (Throwable th2) {
                str2 = th2;
                digestInputStream = digestInputStream2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                if (digestInputStream != null) {
                    digestInputStream.close();
                }
                throw str2;
            }
        } catch (NoSuchAlgorithmException e2) {
            str2 = e2;
            str2.printStackTrace();
            if (inputStream2 != null) {
                inputStream2.close();
            }
            if (digestInputStream != null) {
                digestInputStream.close();
            }
            return byteToHexString(bArr);
        }
        return byteToHexString(bArr);
    }

    private String byteToHexString(byte[] bArr) {
        StringBuilder stringBuilder = new StringBuilder();
        for (byte b : bArr) {
            stringBuilder.append(Integer.toHexString(b & 255));
        }
        return stringBuilder.toString();
    }

    private String createFileName(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("file_");
        stringBuilder.append(new Date().getTime());
        stringBuilder.append(new Random().nextInt(900) + 100);
        stringBuilder.append("_");
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    private long getCreateTimeFromName(String str) {
        str = str.split("_")[1];
        return Long.valueOf(str.substring(0, str.length() - 3)).longValue();
    }

    private String transferPath(String str) {
        return this.webViewFragment.realPath(str);
    }
}
