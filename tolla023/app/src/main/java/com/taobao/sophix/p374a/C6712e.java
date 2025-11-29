package com.taobao.sophix.p374a;

import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.listener.C6760a;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p375b.C6729b;
import com.taobao.sophix.p379c.C6734c;
import com.taobao.sophix.p380d.C6735a;
import com.taobao.sophix.p380d.p381a.C6738a;
import com.taobao.sophix.p384e.C6747c;
import com.taobao.sophix.p384e.C6749e;
import com.taobao.sophix.p384e.C6752g;
import com.taobao.sophix.p384e.C6755j;
import com.taobao.sophix.p384e.C6758l;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.taobao.sophix.a.e */
/* loaded from: classes.dex */
public class C6712e extends SophixManager {

    /* renamed from: a */
    public static C6712e f26390a = new C6712e();

    /* renamed from: b */
    private String f26391b;

    /* renamed from: f */
    private C6708c f26395f;

    /* renamed from: g */
    private boolean f26396g = false;

    /* renamed from: d */
    private AtomicBoolean f26393d = new AtomicBoolean(false);

    /* renamed from: e */
    private C6735a f26394e = new C6735a();

    /* renamed from: c */
    private PatchLoadStatusListener f26392c = new C6760a();

    private C6712e() {
        C6708c c6708c = new C6708c();
        this.f26395f = c6708c;
        c6708c.m4924a(this.f26394e);
    }

    /* renamed from: c */
    private void m4884c() {
        if (C6729b.f26429b != null) {
            if (!this.f26393d.compareAndSet(false, true)) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            String absolutePath = C6747c.m4761a(C6729b.f26429b.getFilesDir(), "sophix").getAbsolutePath();
            this.f26395f.m4919a(absolutePath);
            C6729b.f26428a = C6755j.m4724a(C6729b.f26429b, "hpatch_version", 0);
            C6749e.m4743c("SophixManager", "Sophix starting...", "sdk", SophixManager.VERSION, "main process", Boolean.valueOf(C6752g.m4738a(C6729b.f26429b)), "fingerprint", Build.FINGERPRINT, "app version", this.f26391b, "patch version", Integer.valueOf(C6729b.f26428a));
            C6738a.m4795a(0, true);
            this.f26394e.m4801a(absolutePath, this.f26391b);
            this.f26395f.m4907c(false);
            this.f26395f.m4905d(false);
            this.f26395f.m4917a(this.f26391b, this.f26392c);
            C6749e.m4744b("SophixManager", "initialize", "time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            return;
        }
        throw new RuntimeException("app is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.InputStream] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0073 -> B:26:0x00cb). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m4891a(Uri uri, PatchLoadStatusListener patchLoadStatusListener) {
        OutputStream outputStream;
        FileOutputStream fileOutputStream;
        String str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        InputStream inputStream = null;
        str = null;
        str = null;
        str = null;
        if (C6729b.f26429b != null && this.f26393d.get()) {
            try {
                try {
                } catch (IOException e) {
                    e.printStackTrace();
                }
                if (C6752g.m4738a(C6729b.f26429b)) {
                    try {
                        uri = C6729b.f26429b.getContentResolver().openInputStream(uri);
                    } catch (FileNotFoundException e2) {
                        e = e2;
                        uri = 0;
                        fileOutputStream = null;
                    } catch (IOException e3) {
                        e = e3;
                        uri = 0;
                        fileOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        outputStream = null;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        throw th;
                    }
                    try {
                        File file = new File(C6747c.m4761a(C6729b.f26429b.getFilesDir(), "sophix").getAbsolutePath(), "download_local");
                        if (!file.exists()) {
                            file.mkdirs();
                        } else {
                            C6747c.m4763a(file);
                        }
                        File file2 = new File(file, "sophix-patch.jar");
                        fileOutputStream = new FileOutputStream(file2);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int read = uri.read(bArr);
                                if (read <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            fileOutputStream.flush();
                            str = file2.getAbsolutePath();
                            try {
                                uri.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                            fileOutputStream.close();
                        } catch (FileNotFoundException e7) {
                            e = e7;
                            e.printStackTrace();
                            if (uri != 0) {
                                try {
                                    uri.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (!TextUtils.isEmpty(str)) {
                            }
                        } catch (IOException e9) {
                            e = e9;
                            e.printStackTrace();
                            if (uri != 0) {
                                try {
                                    uri.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (!TextUtils.isEmpty(str)) {
                            }
                        }
                    } catch (FileNotFoundException e11) {
                        e = e11;
                        fileOutputStream = null;
                    } catch (IOException e12) {
                        e = e12;
                        fileOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = null;
                        inputStream = uri;
                        if (inputStream != null) {
                        }
                        if (outputStream != null) {
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            m4888a(str, patchLoadStatusListener);
        }
    }

    /* renamed from: a */
    public void m4889a(final String str, final C6734c c6734c, final PatchLoadStatusListener patchLoadStatusListener) {
        Application application = C6729b.f26429b;
        if (application != null) {
            if (!C6752g.m4738a(application)) {
                C6749e.m4742d("SophixManager", "queryLoadPatch", "not in main progress, skip");
                return;
            } else {
                C6758l.m4714a(new Runnable() { // from class: com.taobao.sophix.a.e.1
                    {
                        C6712e.this = this;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String m4802a = C6712e.this.f26394e.m4802a(str, c6734c, patchLoadStatusListener);
                        if (!TextUtils.isEmpty(m4802a)) {
                            C6712e.this.f26395f.m4916a(m4802a, patchLoadStatusListener, c6734c);
                        }
                    }
                });
                return;
            }
        }
        throw new RuntimeException("app is null");
    }

    /* renamed from: a */
    public void m4888a(String str, PatchLoadStatusListener patchLoadStatusListener) {
        if (!this.f26395f.m4908c()) {
            C6749e.m4742d("SophixManager", "addPatch", "forbid loading local patch for secure reason in release mode");
            return;
        }
        C6734c c6734c = new C6734c(1);
        c6734c.f26443d = -1;
        this.f26395f.m4916a(str, patchLoadStatusListener, c6734c);
    }

    /* renamed from: a */
    public void m4887a(boolean z) {
        this.f26395f.m4909b(z);
    }

    /* renamed from: a */
    public boolean m4892a() {
        return this.f26396g;
    }

    /* renamed from: b */
    public void m4886b() {
        this.f26395f.m4912b();
    }

    @Override // com.taobao.sophix.SophixManager
    public void cleanPatches() {
        m4887a(true);
    }

    @Override // com.taobao.sophix.SophixManager
    public Object getPatchStateInfo() {
        return this.f26395f.m4906d();
    }

    @Override // com.taobao.sophix.SophixManager
    public void initialize() {
        try {
            m4884c();
        } catch (Throwable th) {
            C6749e.m4745b("SophixManager", "init", th, new Object[0]);
            if (C6706a.m4931a()) {
                throw th;
            }
            m4887a(false);
        }
    }

    @Override // com.taobao.sophix.SophixManager
    public void killProcessSafely() {
        this.f26395f.m4904e();
    }

    @Override // com.taobao.sophix.SophixManager
    public void queryAndLoadNewPatch() {
        C6734c c6734c = new C6734c(1);
        c6734c.f26443d = C6729b.f26428a == -1 ? 0 : C6729b.f26428a;
        m4889a(null, c6734c, this.f26392c);
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setAesKey(String str) {
        this.f26395f.m4910b(str);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setAppVersion(String str) {
        this.f26391b = str;
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setContext(Application application) {
        if (this.f26393d.get()) {
            C6749e.m4744b("SophixManager", "setContext", "can not set app again");
        } else {
            C6729b.f26429b = application;
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setEnableClassLoaderLog() {
        this.f26396g = true;
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setEnableDebug(boolean z) {
        if (this.f26393d.get()) {
            C6749e.m4744b("SophixManager", "setEnableDebug", "can not set debug state again");
        } else {
            this.f26395f.m4913a(z);
            C6749e.m4753a(z ? C6749e.EnumC6750a.D : C6749e.EnumC6750a.I);
            try {
                C6729b.f26429b.getClassLoader().loadClass("com.ta.utdid2.device.SophixInvoker").getDeclaredMethod("invokeAlicloudSenderDebug", Boolean.TYPE).invoke(null, Boolean.valueOf(z));
            } catch (Exception e) {
                C6749e.m4750a("SophixManager", "alicloudSender fail to invoke debug", e, new Object[0]);
            }
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setEnableFullLog() {
        C6749e.m4747a(true);
        C6749e.m4753a(C6749e.EnumC6750a.V);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setHost(String str, boolean z) {
        C6749e.m4743c("SophixManager", "setHost", new Object[0]);
        C6738a.m4794a(str, z);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public void setOatSdkVersion(int i) {
        C6755j.m4721b(C6729b.f26429b, "oat_sdk_int", i);
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setPatchLoadStatusStub(PatchLoadStatusListener patchLoadStatusListener) {
        if (patchLoadStatusListener != null) {
            this.f26392c = patchLoadStatusListener;
            C6729b.f26434g = patchLoadStatusListener;
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setPreLoadedClass(Class cls) {
        this.f26395f.m4911b(cls);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setProcessSpecialClass(Class cls) {
        this.f26395f.m4920a(cls);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setSecretMetaData(String str, String str2, String str3) {
        this.f26394e.m4800a(str, str2, str3);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setTags(List<String> list) {
        if (list != null && list.size() > 0) {
            this.f26394e.m4799a(new ArrayList(list));
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setUnsupportedModel(String str, int i) {
        this.f26395f.m4918a(str, i);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setUsingEnhance() {
        this.f26395f.m4903f();
        return this;
    }
}
