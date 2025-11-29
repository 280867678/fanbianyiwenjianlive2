package com.gen.p172mh.webapp_extensions;

import android.os.Handler;
import com.gen.p172mh.webapp_extensions.fragments.WebAppFragment;
import com.gen.p172mh.webapp_extensions.listener.AppControlListener;
import com.gen.p172mh.webapp_extensions.listener.DOWNLOAD_MODE;
import com.gen.p172mh.webapp_extensions.listener.DownloadListener;
import com.gen.p172mh.webapp_extensions.modules.AppInfo;
import com.gen.p172mh.webapp_extensions.utils.C5453f;
import com.gen.p172mh.webapps.listener.AppResponse;
import com.gen.p172mh.webapps.listener.IErrorInfo;
import com.gen.p172mh.webapps.listener.OnAppInfoResponse;
import com.gen.p172mh.webapps.modules.C5751a;
import com.gen.p172mh.webapps.modules.LoadErrorInfo;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.MD5Utils;
import com.gen.p172mh.webapps.utils.Utils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: com.gen.mh.webapp_extensions.a */
/* loaded from: classes3.dex */
public class C5208a {

    /* renamed from: a */
    AppControlListener f15465a;

    /* renamed from: c */
    C5213a f15467c;

    /* renamed from: d */
    C5453f f15468d;

    /* renamed from: e */
    private AppInfo f15469e;

    /* renamed from: f */
    private Handler f15470f;

    /* renamed from: g */
    private DownloadListener f15471g;

    /* renamed from: h */
    private List<File> f15472h;

    /* renamed from: i */
    private File f15473i;

    /* renamed from: k */
    private String f15475k;

    /* renamed from: j */
    private boolean f15474j = false;

    /* renamed from: b */
    OnAppInfoResponse f15466b = new OnAppInfoResponse() { // from class: com.gen.mh.webapp_extensions.a.1
        @Override // com.gen.p172mh.webapps.listener.OnAppInfoResponse
        public void onComplete(AppResponse appResponse) {
            C5208a.this.f15475k = appResponse.version;
            StringBuilder sb = new StringBuilder();
            sb.append("isNeedUpdate ");
            sb.append(!C5208a.this.f15475k.equals(C5208a.this.f15469e.getVersion()));
            Logger.m51441i(sb.toString());
            if (!C5208a.this.f15475k.equals(C5208a.this.f15469e.getVersion())) {
                C5208a.this.f15469e.setNeedUpdate(1);
            }
            if (WebAppFragment.download_mode != DOWNLOAD_MODE.VERSION || !C5208a.this.f15475k.equals(C5208a.this.f15469e.getVersion())) {
                C5208a.this.f15469e.setTitle(appResponse.title);
                C5208a.this.f15469e.save();
                if (C5208a.this.f15465a != null) {
                    C5208a.this.f15465a.onReceiveInfo(appResponse);
                }
                if (C5208a.this.f15469e.getVersion() == null || C5208a.this.f15469e.getVersion().length() == 0) {
                    C5208a.this.f15465a.onUpdate();
                    C5208a.this.m52335c(appResponse.zipUrl);
                    return;
                }
                C5208a.this.m52340b(appResponse.url);
                return;
            }
            C5208a.this.f15469e.setTitle(appResponse.title);
            C5208a.this.f15469e.save();
            C5208a.this.f15465a.onReady();
        }

        @Override // com.gen.p172mh.webapps.listener.OnAppInfoResponse
        public void onFail(IErrorInfo iErrorInfo) {
            if (C5208a.this.f15465a != null) {
                C5208a.this.f15465a.onFail(iErrorInfo);
            }
        }
    };

    /* renamed from: l */
    private C5453f.AbstractC5458b f15476l = new C5453f.AbstractC5458b() { // from class: com.gen.mh.webapp_extensions.a.3
        @Override // com.gen.p172mh.webapp_extensions.utils.C5453f.AbstractC5458b
        /* renamed from: a */
        public void mo52084a(final IErrorInfo iErrorInfo) {
            C5208a.this.f15470f.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.a.3.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C5208a.this.f15471g != null) {
                        C5208a.this.f15471g.onDownloadFail(iErrorInfo);
                    }
                }
            });
        }

        @Override // com.gen.p172mh.webapp_extensions.utils.C5453f.AbstractC5458b
        /* renamed from: a */
        public void mo52085a(C5453f fVar) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(fVar.m52092e());
            try {
                ZipInputStream zipInputStream = new ZipInputStream(byteArrayInputStream);
                byte[] bArr = new byte[512];
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                    String name = nextEntry.getName();
                    if (nextEntry.isDirectory()) {
                        File file = new File(C5208a.this.m52352a().getAbsolutePath() + "/" + name);
                        if (!file.exists()) {
                            file.mkdirs();
                        } else if (!file.isDirectory()) {
                            file.delete();
                            file.mkdirs();
                        }
                    } else {
                        File file2 = new File(C5208a.this.m52352a().getAbsolutePath() + "/" + name);
                        File parentFile = file2.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        } else if (!parentFile.isDirectory()) {
                            parentFile.delete();
                            parentFile.mkdirs();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        while (true) {
                            int read = zipInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        fileOutputStream.close();
                        zipInputStream.closeEntry();
                    }
                }
                zipInputStream.close();
                byteArrayInputStream.close();
                C5208a.this.m52323k();
                C5208a.this.f15469e.setVersion(C5208a.this.f15475k);
                C5208a.this.f15469e.setNeedUpdate(0);
                C5208a.this.f15469e.save();
                if (C5208a.this.f15465a != null) {
                    C5208a.this.f15465a.onReady();
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (C5208a.this.f15465a != null) {
                    C5208a.this.f15465a.onFail(C5751a.m51518a(203, e.getMessage()));
                }
            }
        }

        @Override // com.gen.p172mh.webapp_extensions.utils.C5453f.AbstractC5458b
        /* renamed from: a */
        public void mo52086a(long j, long j2) {
            if (C5208a.this.f15465a == null) {
                return;
            }
            if (j > j2) {
                C5208a.this.f15465a.onProgress(j2, j2);
            } else {
                C5208a.this.f15465a.onProgress(j, j2);
            }
        }
    };

    /* renamed from: a */
    public void m52347a(DownloadListener downloadListener) {
        this.f15471g = downloadListener;
    }

    /* renamed from: a */
    public void m52351a(Handler handler) {
        this.f15470f = handler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.a$a */
    /* loaded from: classes3.dex */
    public class C5213a extends Thread {

        /* renamed from: a */
        public String f15483a;

        C5213a() {
        }

        /* renamed from: a */
        byte[] m52321a(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1048576];
            while (true) {
                int read = inputStream.read(bArr);
                if (read <= 0) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        }

        /* renamed from: a */
        void m52320a(String str) {
            File file = new File(str.substring(0, str.lastIndexOf("/")));
            if (!file.exists()) {
                file.mkdirs();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String[] split = new String(m52321a(new URL(this.f15483a + "/update.txt?r=" + Math.random()).openStream())).split("\n");
                int length = split.length;
                char c = 0;
                int i = 0;
                long j = 0;
                while (i < length) {
                    String[] split2 = split[i].trim().split("##");
                    if (split2.length >= 3) {
                        String str = split2[c];
                        String str2 = split2[1];
                        long parseLong = Long.parseLong(split2[2]);
                        File file = new File(C5208a.this.m52352a().getPath() + str2);
                        arrayList2.add(file.getAbsolutePath());
                        if (!file.exists() || !str.equals(MD5Utils.encode(new FileInputStream(file)))) {
                            j += parseLong;
                            arrayList.add(str2);
                        }
                    }
                    i++;
                    c = 0;
                }
                if (!isInterrupted()) {
                    if (arrayList.size() == 0) {
                        C5208a.this.m52329f();
                    } else {
                        C5208a.this.f15465a.onProgress(0L, j);
                        int size = arrayList.size();
                        long j2 = 0;
                        for (int i2 = 0; i2 < size; i2++) {
                            if (!isInterrupted()) {
                                String str3 = (String) arrayList.get(i2);
                                String str4 = this.f15483a + str3 + "?r=" + Math.random();
                                URL url = new URL(str4);
                                String str5 = C5208a.this.m52352a().getPath() + str3;
                                m52320a(str5);
                                Logger.m51440i("downLoadUpdate", "Url = " + str4);
                                FileOutputStream fileOutputStream = new FileOutputStream(str5);
                                InputStream openStream = url.openStream();
                                byte[] bArr = new byte[1048576];
                                while (true) {
                                    int read = openStream.read(bArr);
                                    if (read <= 0) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, read);
                                    j2 += read;
                                    if (j2 > j) {
                                        C5208a.this.f15465a.onProgress(j, j);
                                    } else {
                                        C5208a.this.f15465a.onProgress(j2, j);
                                    }
                                }
                                if (isInterrupted()) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        C5208a.this.m52329f();
                    }
                    C5208a.this.m52345a(arrayList2);
                }
            } catch (Exception e) {
                C5208a.this.f15465a.onFail(LoadErrorInfo.DOWNLOAD_FILE_FAIL);
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m52345a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        this.f15472h = new ArrayList();
        this.f15472h = m52346a(WebAppFragment.appRootDir.getAbsolutePath() + "/" + this.f15469e.getAppID());
        Iterator<File> it2 = this.f15472h.iterator();
        while (it2.hasNext()) {
            File next = it2.next();
            if (!next.isDirectory() && m52344a(list, next.getAbsolutePath())) {
                arrayList.add(next);
                it2.remove();
            }
        }
        m52339b(arrayList);
        m52334c(this.f15472h);
    }

    /* renamed from: a */
    public List<File> m52346a(String str) {
        File[] listFiles = new File(str).listFiles();
        if (listFiles != null) {
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i].isDirectory()) {
                    this.f15472h.add(listFiles[i]);
                    m52346a(listFiles[i].getAbsolutePath());
                } else {
                    this.f15472h.add(listFiles[i]);
                }
            }
        }
        return this.f15472h;
    }

    /* renamed from: a */
    public boolean m52344a(List<String> list, String str) {
        String str2 = WebAppFragment.appRootDir.getAbsolutePath() + "/" + this.f15469e.getAppID() + "/";
        if (!str.equals(str2 + WebAppFragment.fileLoadImg)) {
            if (!str.equals(str2 + WebAppFragment.fileLoadBg)) {
                if (!(list == null || list.size() == 0)) {
                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).equals(str)) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m52339b(List<File> list) {
        while (list.size() > 0) {
            list.get(0).delete();
            list.remove(0);
        }
    }

    /* renamed from: c */
    public void m52334c(List<File> list) {
        File file;
        File file2 = null;
        for (int i = 0; i < list.size(); i++) {
            if (file2 == null) {
                file = list.get(i);
            } else {
                if (file2.isDirectory() && !list.get(i).getAbsolutePath().startsWith(file2.getAbsolutePath())) {
                    file2.delete();
                }
                file = list.get(i);
            }
            file2 = file;
        }
    }

    /* renamed from: a */
    public void m52348a(AppControlListener appControlListener) {
        this.f15465a = appControlListener;
    }

    /* renamed from: a */
    public File m52352a() {
        if (this.f15473i == null) {
            this.f15473i = new File(WebAppFragment.appRootDir.getAbsolutePath() + "/" + this.f15469e.getAppID());
            if (!this.f15473i.exists()) {
                this.f15473i.mkdirs();
            }
        }
        return this.f15473i;
    }

    public C5208a(String str) {
        this.f15469e = AppInfo.fromAppID(str);
    }

    /* renamed from: b */
    public AppInfo m52343b() {
        return this.f15469e;
    }

    /* renamed from: c */
    public File m52338c() {
        if (this.f15469e.getAppID() == null) {
            return null;
        }
        return new File(m52352a().getAbsolutePath() + "/.appicon.img");
    }

    /* renamed from: d */
    public File m52333d() {
        return new File(m52352a().getAbsolutePath() + "/.mrk");
    }

    /* renamed from: e */
    public boolean m52331e() {
        if (DOWNLOAD_MODE.WEAK_UPDATE != WebAppFragment.download_mode) {
            m52327g();
            return true;
        } else if (!m52333d().exists()) {
            m52327g();
            return true;
        } else if (this.f15469e.isNeedUpdate() == 1) {
            m52327g();
            return true;
        } else {
            m52326h();
            return false;
        }
    }

    /* renamed from: f */
    public void m52329f() {
        m52323k();
        this.f15469e.setVersion(this.f15475k);
        this.f15469e.setNeedUpdate(0);
        this.f15469e.save();
        this.f15465a.onReady();
    }

    /* renamed from: g */
    public void m52327g() {
        this.f15474j = true;
        this.f15465a.onStart();
        DownloadListener downloadListener = this.f15471g;
        if (downloadListener != null) {
            downloadListener.onRequestAppInfo(this.f15469e.getAppID(), this.f15466b);
        }
    }

    /* renamed from: h */
    public void m52326h() {
        this.f15474j = false;
        DownloadListener downloadListener = this.f15471g;
        if (downloadListener != null) {
            downloadListener.onRequestAppInfo(this.f15469e.getAppID(), this.f15466b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m52323k() {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(m52333d());
            fileOutputStream.write(this.f15475k.getBytes());
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m52325i() {
        C5213a aVar = this.f15467c;
        if (aVar != null) {
            aVar.interrupt();
        }
        C5453f fVar = this.f15468d;
        if (fVar != null) {
            fVar.m52091f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m52340b(String str) {
        this.f15467c = new C5213a();
        C5213a aVar = this.f15467c;
        aVar.f15483a = str;
        aVar.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m52335c(final String str) {
        this.f15470f.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.a.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C5208a.this.f15468d = new C5453f(new URL(str), C5208a.this.m52352a().getAbsolutePath());
                    C5208a.this.f15468d.setOnRequestListener(C5208a.this.f15476l);
                    C5208a.this.f15468d.m52096a();
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: j */
    public void m52324j() {
        if (m52352a() != null) {
            Logger.m51441i("delete db record");
            m52343b().remove();
        }
        if (m52352a() != null) {
            Logger.m51441i("delete file");
            if (this.f15473i.exists()) {
                Utils.deleteDirWithFile(this.f15473i);
                this.f15473i.delete();
            }
        }
    }
}
