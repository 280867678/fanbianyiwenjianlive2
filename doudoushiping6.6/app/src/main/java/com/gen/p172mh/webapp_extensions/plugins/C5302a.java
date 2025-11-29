package com.gen.p172mh.webapp_extensions.plugins;

import android.os.Build;
import android.text.TextUtils;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.UploadListener;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.UploadUtils;
import com.google.gson.Gson;
import com.one.cucumber.utils.C10723w;
import com.tencent.smtt.sdk.TbsReaderView;
import com.umeng.socialize.net.dplus.C16398a;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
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
import okhttp3.C19977ad;

/* renamed from: com.gen.mh.webapp_extensions.plugins.a */
/* loaded from: classes4.dex */
public class C5302a extends Plugin {

    /* renamed from: b */
    File f15676b;

    /* renamed from: c */
    String f15677c = "app:///save_files";

    /* renamed from: a */
    Gson f15675a = new Gson();

    public C5302a() {
        super("saved.file");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void ready() {
        super.ready();
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51440i("save.file", str);
        if (this.f15676b == null) {
            this.f15676b = new File(m52194c(this.f15677c));
            if (!this.f15676b.exists()) {
                this.f15676b.mkdir();
            }
        }
        Map<String, Object> map = (Map) this.f15675a.fromJson(str, (Class<Object>) Map.class);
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
                    if (obj.equals("list")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3522941:
                    if (obj.equals(C10723w.f36414m)) {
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
                    m52200a(map, bVar);
                    return;
                case 1:
                    m52195b(map, bVar);
                    return;
                case 2:
                    m52193c(map, bVar);
                    return;
                case 3:
                    m52192d(map, bVar);
                    return;
                case 4:
                    m52191e(map, bVar);
                    return;
                case 5:
                    m52190f(map, bVar);
                    return;
                case 6:
                    m52189g(map, bVar);
                    return;
                case 7:
                    m52188h(map, bVar);
                    return;
                case '\b':
                    m52187i(map, bVar);
                    return;
                default:
                    bVar.response(null);
                    return;
            }
        } else {
            bVar.response(null);
        }
    }

    /* renamed from: a */
    void m52200a(Map<String, Object> map, Plugin.AbstractC5681b bVar) {
        File file;
        boolean z;
        String str = null;
        String c = map.get(TbsReaderView.KEY_FILE_PATH) != null ? m52194c(map.get(TbsReaderView.KEY_FILE_PATH).toString()) : null;
        if (map.get("tempFilePath") != null) {
            str = m52194c(map.get("tempFilePath").toString());
        }
        boolean z2 = true;
        if (!TextUtils.isEmpty(c)) {
            file = new File(c);
            z = false;
        } else if (!TextUtils.isEmpty(str)) {
            file = new File(str);
            z = true;
        } else {
            m52198a(false, "file path is null", bVar);
            return;
        }
        if (!file.exists()) {
            m52199a(false, bVar);
            return;
        }
        String a = m52204a(file.getName());
        File file2 = new File(this.f15676b, a);
        if (z) {
            z2 = file.renameTo(file2);
        } else {
            try {
                m52206a(file, file2);
            } catch (IOException e) {
                e.printStackTrace();
                z2 = false;
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, Boolean.valueOf(z2));
        if (z2) {
            hashMap.put("savedFilePath", this.f15677c + "/" + a);
        } else {
            hashMap.put("msg", "save fail");
        }
        bVar.response(hashMap);
    }

    /* renamed from: b */
    void m52195b(Map<String, Object> map, Plugin.AbstractC5681b bVar) {
        if (map.get(TbsReaderView.KEY_FILE_PATH) == null) {
            m52199a(false, bVar);
            return;
        }
        File file = new File(m52194c(map.get(TbsReaderView.KEY_FILE_PATH).toString()));
        if (file.exists()) {
            m52199a(file.delete(), bVar);
        } else {
            m52199a(false, bVar);
        }
    }

    /* renamed from: c */
    void m52193c(Map<String, Object> map, Plugin.AbstractC5681b bVar) {
        File file = new File(m52194c(this.f15677c));
        if (!file.exists() || !file.isDirectory()) {
            m52199a(false, bVar);
            return;
        }
        File[] listFiles = file.listFiles();
        ArrayList arrayList = new ArrayList();
        for (File file2 : listFiles) {
            arrayList.add(this.f15677c + "/" + file2.getName());
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("fileList", arrayList);
        bVar.response(hashMap);
    }

    /* renamed from: d */
    void m52192d(Map<String, Object> map, Plugin.AbstractC5681b bVar) {
        long j;
        if (map.get(TbsReaderView.KEY_FILE_PATH) == null) {
            m52199a(false, bVar);
            return;
        }
        File file = new File(m52194c(map.get(TbsReaderView.KEY_FILE_PATH).toString()));
        if (file.exists()) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    j = Files.readAttributes(file.toPath(), BasicFileAttributes.class, new LinkOption[0]).creationTime().toMillis();
                } else {
                    j = m52196b(file.getName());
                }
            } catch (Exception unused) {
                j = m52196b(file.getName());
            }
            long length = file.length();
            String str = null;
            if (map.get("digestAlgorithm") != null) {
                try {
                    str = m52201a(map.get("digestAlgorithm").toString(), new FileInputStream(file));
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
            hashMap.put(C16398a.f51290X, true);
            bVar.response(hashMap);
            return;
        }
        m52199a(false, bVar);
    }

    /* renamed from: e */
    void m52191e(Map<String, Object> map, Plugin.AbstractC5681b bVar) {
        String c = m52194c(map.get("zipFilePath").toString());
        String c2 = m52194c(map.get("targetPath").toString());
        if (c.endsWith(".zip")) {
            File file = new File(c);
            if (!file.exists()) {
                m52199a(false, bVar);
                return;
            }
            try {
                m52199a(m52205a(file, c2), bVar);
            } catch (RuntimeException e) {
                m52198a(false, e.getMessage(), bVar);
            }
        } else {
            m52198a(false, "the file not zip file", bVar);
        }
    }

    /* renamed from: f */
    void m52190f(Map<String, Object> map, Plugin.AbstractC5681b bVar) {
        if (map.get("id") == null) {
            m52198a(false, "no task id", bVar);
            return;
        }
        m52198a(UploadUtils.getInstance().cancelRequest(map.get("id").toString()), "no task can abort", bVar);
    }

    /* renamed from: g */
    void m52189g(Map<String, Object> map, Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("path", this.f15677c);
        bVar.response(hashMap);
    }

    /* renamed from: h */
    void m52188h(final Map<String, Object> map, final Plugin.AbstractC5681b bVar) {
        try {
            final String obj = map.get("url").toString();
            final File file = new File(m52194c(map.get(TbsReaderView.KEY_FILE_PATH).toString()));
            if (!file.exists()) {
                m52199a(false, bVar);
                return;
            }
            final String obj2 = map.get("name").toString();
            final String obj3 = map.get("id").toString();
            new Thread(new Runnable() { // from class: com.gen.mh.webapp_extensions.plugins.-$$Lambda$a$Q9zVH6ZWKyDiT17EA8QR2QCW6_s
                @Override // java.lang.Runnable
                public final void run() {
                    C5302a.this.m52203a(obj, file, obj2, map, obj3, bVar);
                }
            }).start();
        } catch (Exception e) {
            e.printStackTrace();
            m52198a(false, e.getMessage(), bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m52203a(String str, File file, String str2, Map map, final String str3, final Plugin.AbstractC5681b bVar) {
        UploadUtils.getInstance().upload(str, file, str2, map.get("header"), map.get("formData"), map.get("timeout"), str3, new UploadListener() { // from class: com.gen.mh.webapp_extensions.plugins.a.1
            @Override // com.gen.p172mh.webapps.listener.UploadListener
            public void onProgress(long j, long j2) {
                Logger.m51441i("upload  task " + str3 + " progress" + j + " / " + j2);
            }

            @Override // com.gen.p172mh.webapps.listener.UploadListener
            public void onResponse(C19977ad adVar) {
                try {
                    int c = adVar.m8536c();
                    String g = adVar.m8531h().m8496g();
                    Logger.m51443e("data:" + g);
                    HashMap hashMap = new HashMap();
                    hashMap.put(C16398a.f51290X, true);
                    hashMap.put("data", (Map) C5302a.this.f15675a.fromJson(g, (Class<Object>) Map.class));
                    hashMap.put("statusCode", Integer.valueOf(c));
                    bVar.response(hashMap);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: i */
    void m52187i(final Map<String, Object> map, final Plugin.AbstractC5681b bVar) {
        try {
            final String obj = map.get("url").toString();
            final File file = new File(m52194c(map.get(TbsReaderView.KEY_FILE_PATH).toString()));
            if (!file.exists()) {
                m52199a(false, bVar);
                return;
            }
            final String obj2 = map.get("id").toString();
            final String obj3 = map.get("method").toString();
            final String obj4 = map.get("range").toString();
            new Thread(new Runnable() { // from class: com.gen.mh.webapp_extensions.plugins.-$$Lambda$a$Iap8qMS00XfFP4W9SdkwR3pUGTU
                @Override // java.lang.Runnable
                public final void run() {
                    C5302a.this.m52202a(obj, file, map, obj3, obj4, obj2, bVar);
                }
            }).start();
        } catch (Exception e) {
            e.printStackTrace();
            m52198a(false, e.getMessage(), bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m52202a(String str, File file, Map map, String str2, String str3, final String str4, final Plugin.AbstractC5681b bVar) {
        UploadUtils.getInstance().upload2(str, file, map.get("header"), map.get("timeout"), str2, str3, str4, new UploadListener() { // from class: com.gen.mh.webapp_extensions.plugins.a.2
            @Override // com.gen.p172mh.webapps.listener.UploadListener
            public void onProgress(long j, long j2) {
                Logger.m51441i("upload  task " + str4 + " progress" + j + " / " + j2);
            }

            @Override // com.gen.p172mh.webapps.listener.UploadListener
            public void onResponse(C19977ad adVar) {
                try {
                    int c = adVar.m8536c();
                    String g = adVar.m8531h().m8496g();
                    Logger.m51443e("data:" + g);
                    HashMap hashMap = new HashMap();
                    hashMap.put(C16398a.f51290X, true);
                    hashMap.put("data", (Map) C5302a.this.f15675a.fromJson(g, (Class<Object>) Map.class));
                    hashMap.put("statusCode", Integer.valueOf(c));
                    bVar.response(hashMap);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    void m52199a(boolean z, Plugin.AbstractC5681b bVar) {
        m52198a(z, "no file exist", bVar);
    }

    /* renamed from: a */
    void m52198a(boolean z, String str, Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, Boolean.valueOf(z));
        if (!z) {
            hashMap.put("msg", str);
        }
        bVar.response(hashMap);
    }

    /* renamed from: a */
    public boolean m52205a(File file, String str) throws RuntimeException {
        Throwable th;
        Exception e;
        if (file.exists()) {
            ZipFile zipFile = null;
            try {
                try {
                    zipFile = new ZipFile(file);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                Enumeration<? extends ZipEntry> entries = zipFile.entries();
                boolean z = false;
                while (entries.hasMoreElements()) {
                    ZipEntry nextElement = entries.nextElement();
                    if (nextElement.isDirectory()) {
                        new File(str + "/" + nextElement.getName()).mkdirs();
                    } else {
                        File file2 = new File(str + "/" + nextElement.getName());
                        if (!file2.getParentFile().exists()) {
                            file2.getParentFile().mkdirs();
                        }
                        file2.createNewFile();
                        InputStream inputStream = zipFile.getInputStream(nextElement);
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
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                return z;
            } catch (Exception e4) {
                e = e4;
                throw new RuntimeException("unzip error from ZipUtils", e);
            } catch (Throwable th3) {
                th = th3;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } else {
            throw new RuntimeException("the source file not exist");
        }
    }

    /* renamed from: a */
    private void m52206a(File file, File file2) throws IOException {
        FileChannel fileChannel;
        IOException e;
        FileChannel fileChannel2 = null;
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                fileChannel = new FileOutputStream(file2).getChannel();
                try {
                    fileChannel.transferFrom(channel, 0L, channel.size());
                    channel.close();
                } catch (IOException e2) {
                    e = e2;
                    fileChannel2 = channel;
                    try {
                        e.printStackTrace();
                        fileChannel2.close();
                        fileChannel.close();
                    } catch (Throwable th) {
                        th = th;
                        fileChannel2.close();
                        fileChannel.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel2 = channel;
                    fileChannel2.close();
                    fileChannel.close();
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                fileChannel2 = channel;
                fileChannel = null;
            } catch (Throwable th3) {
                th = th3;
                fileChannel2 = channel;
                fileChannel = null;
            }
        } catch (IOException e4) {
            e = e4;
            fileChannel = null;
        } catch (Throwable th4) {
            th = th4;
            fileChannel = null;
        }
        fileChannel.close();
    }

    /* renamed from: a */
    private String m52201a(String str, InputStream inputStream) {
        NoSuchAlgorithmException e;
        MessageDigest messageDigest;
        DigestInputStream digestInputStream;
        byte[] bArr = new byte[0];
        DigestInputStream digestInputStream2 = null;
        try {
            try {
                try {
                    messageDigest = MessageDigest.getInstance(str);
                    digestInputStream = new DigestInputStream(inputStream, messageDigest);
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (NoSuchAlgorithmException e3) {
                e = e3;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bArr = messageDigest.digest();
            if (inputStream != null) {
                inputStream.close();
            }
            digestInputStream.close();
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            digestInputStream2 = digestInputStream;
            e.printStackTrace();
            if (inputStream != null) {
                inputStream.close();
            }
            if (digestInputStream2 != null) {
                digestInputStream2.close();
            }
            return m52197a(bArr);
        } catch (Throwable th2) {
            th = th2;
            digestInputStream2 = digestInputStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                    throw th;
                }
            }
            if (digestInputStream2 != null) {
                digestInputStream2.close();
            }
            throw th;
        }
        return m52197a(bArr);
    }

    /* renamed from: a */
    private String m52197a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(Integer.toHexString(b & 255));
        }
        return sb.toString();
    }

    /* renamed from: a */
    private String m52204a(String str) {
        return "file_" + new Date().getTime() + (new Random().nextInt(900) + 100) + AbstractC17582d.f55805a + str;
    }

    /* renamed from: b */
    private long m52196b(String str) {
        String str2 = str.split(AbstractC17582d.f55805a)[1];
        return Long.valueOf(str2.substring(0, str2.length() - 3)).longValue();
    }

    /* renamed from: c */
    private String m52194c(String str) {
        return this.webViewFragment.realPath(str);
    }
}
