package com.taobao.sophix.p369a;

import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.listener.C6418a;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p370b.C6387b;
import com.taobao.sophix.p374c.C6392c;
import com.taobao.sophix.p375d.C6393a;
import com.taobao.sophix.p375d.p376a.C6396a;
import com.taobao.sophix.p379e.C6405c;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6410g;
import com.taobao.sophix.p379e.C6413j;
import com.taobao.sophix.p379e.C6416l;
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
public class C6370e extends SophixManager {

    /* renamed from: a */
    public static C6370e f25632a = new C6370e();

    /* renamed from: b */
    private String f25633b;

    /* renamed from: f */
    private C6366c f25637f;

    /* renamed from: g */
    private boolean f25638g = false;

    /* renamed from: d */
    private AtomicBoolean f25635d = new AtomicBoolean(false);

    /* renamed from: e */
    private C6393a f25636e = new C6393a();

    /* renamed from: c */
    private PatchLoadStatusListener f25634c = new C6418a();

    private C6370e() {
        C6366c c6366c = new C6366c();
        this.f25637f = c6366c;
        c6366c.m4795a(this.f25636e);
    }

    /* renamed from: c */
    private void m4755c() {
        if (C6387b.f25671b != null) {
            if (!this.f25635d.compareAndSet(false, true)) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            String absolutePath = C6405c.m4632a(C6387b.f25671b.getFilesDir(), "sophix").getAbsolutePath();
            this.f25637f.m4790a(absolutePath);
            C6387b.f25670a = C6413j.m4595a(C6387b.f25671b, "hpatch_version", 0);
            C6407e.m4614c("SophixManager", "Sophix starting...", "sdk", SophixManager.VERSION, "main process", Boolean.valueOf(C6410g.m4609a(C6387b.f25671b)), "fingerprint", Build.FINGERPRINT, "app version", this.f25633b, "patch version", Integer.valueOf(C6387b.f25670a));
            C6396a.m4666a(0, true);
            this.f25636e.m4672a(absolutePath, this.f25633b);
            this.f25637f.m4778c(false);
            this.f25637f.m4776d(false);
            this.f25637f.m4788a(this.f25633b, this.f25634c);
            C6407e.m4615b("SophixManager", "initialize", "time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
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
    public void m4762a(Uri uri, PatchLoadStatusListener patchLoadStatusListener) {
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
        if (C6387b.f25671b != null && this.f25635d.get()) {
            try {
                try {
                } catch (IOException e) {
                    e.printStackTrace();
                }
                if (C6410g.m4609a(C6387b.f25671b)) {
                    try {
                        uri = C6387b.f25671b.getContentResolver().openInputStream(uri);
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
                        File file = new File(C6405c.m4632a(C6387b.f25671b.getFilesDir(), "sophix").getAbsolutePath(), "download_local");
                        if (!file.exists()) {
                            file.mkdirs();
                        } else {
                            C6405c.m4634a(file);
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
            m4759a(str, patchLoadStatusListener);
        }
    }

    /* renamed from: a */
    public void m4760a(final String str, final C6392c c6392c, final PatchLoadStatusListener patchLoadStatusListener) {
        Application application = C6387b.f25671b;
        if (application != null) {
            if (!C6410g.m4609a(application)) {
                C6407e.m4613d("SophixManager", "queryLoadPatch", "not in main progress, skip");
                return;
            } else {
                C6416l.m4585a(new Runnable() { // from class: com.taobao.sophix.a.e.1
                    {
                        C6370e.this = this;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String m4673a = C6370e.this.f25636e.m4673a(str, c6392c, patchLoadStatusListener);
                        if (!TextUtils.isEmpty(m4673a)) {
                            C6370e.this.f25637f.m4787a(m4673a, patchLoadStatusListener, c6392c);
                        }
                    }
                });
                return;
            }
        }
        throw new RuntimeException("app is null");
    }

    /* renamed from: a */
    public void m4759a(String str, PatchLoadStatusListener patchLoadStatusListener) {
        if (!this.f25637f.m4779c()) {
            C6407e.m4613d("SophixManager", "addPatch", "forbid loading local patch for secure reason in release mode");
            return;
        }
        C6392c c6392c = new C6392c(1);
        c6392c.f25685d = -1;
        this.f25637f.m4787a(str, patchLoadStatusListener, c6392c);
    }

    /* renamed from: a */
    public void m4758a(boolean z) {
        this.f25637f.m4780b(z);
    }

    /* renamed from: a */
    public boolean m4763a() {
        return this.f25638g;
    }

    /* renamed from: b */
    public void m4757b() {
        this.f25637f.m4783b();
    }

    @Override // com.taobao.sophix.SophixManager
    public void cleanPatches() {
        m4758a(true);
    }

    @Override // com.taobao.sophix.SophixManager
    public Object getPatchStateInfo() {
        return this.f25637f.m4777d();
    }

    @Override // com.taobao.sophix.SophixManager
    public void initialize() {
        try {
            m4755c();
        } catch (Throwable th) {
            C6407e.m4616b("SophixManager", "init", th, new Object[0]);
            if (C6364a.m4802a()) {
                throw th;
            }
            m4758a(false);
        }
    }

    @Override // com.taobao.sophix.SophixManager
    public void killProcessSafely() {
        this.f25637f.m4775e();
    }

    @Override // com.taobao.sophix.SophixManager
    public void queryAndLoadNewPatch() {
        C6392c c6392c = new C6392c(1);
        c6392c.f25685d = C6387b.f25670a == -1 ? 0 : C6387b.f25670a;
        m4760a(null, c6392c, this.f25634c);
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setAesKey(String str) {
        this.f25637f.m4781b(str);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setAppVersion(String str) {
        this.f25633b = str;
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setContext(Application application) {
        if (this.f25635d.get()) {
            C6407e.m4615b("SophixManager", "setContext", "can not set app again");
        } else {
            C6387b.f25671b = application;
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setEnableClassLoaderLog() {
        this.f25638g = true;
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setEnableDebug(boolean z) {
        if (this.f25635d.get()) {
            C6407e.m4615b("SophixManager", "setEnableDebug", "can not set debug state again");
        } else {
            this.f25637f.m4784a(z);
            C6407e.m4624a(z ? C6407e.EnumC6408a.D : C6407e.EnumC6408a.I);
            try {
                C6387b.f25671b.getClassLoader().loadClass("com.ta.utdid2.device.SophixInvoker").getDeclaredMethod("invokeAlicloudSenderDebug", Boolean.TYPE).invoke(null, Boolean.valueOf(z));
            } catch (Exception e) {
                C6407e.m4621a("SophixManager", "alicloudSender fail to invoke debug", e, new Object[0]);
            }
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setEnableFullLog() {
        C6407e.m4618a(true);
        C6407e.m4624a(C6407e.EnumC6408a.V);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setHost(String str, boolean z) {
        C6407e.m4614c("SophixManager", "setHost", new Object[0]);
        C6396a.m4665a(str, z);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public void setOatSdkVersion(int i) {
        C6413j.m4592b(C6387b.f25671b, "oat_sdk_int", i);
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setPatchLoadStatusStub(PatchLoadStatusListener patchLoadStatusListener) {
        if (patchLoadStatusListener != null) {
            this.f25634c = patchLoadStatusListener;
            C6387b.f25676g = patchLoadStatusListener;
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setPreLoadedClass(Class cls) {
        this.f25637f.m4782b(cls);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setProcessSpecialClass(Class cls) {
        this.f25637f.m4791a(cls);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setSecretMetaData(String str, String str2, String str3) {
        this.f25636e.m4671a(str, str2, str3);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setTags(List<String> list) {
        if (list != null && list.size() > 0) {
            this.f25636e.m4670a(new ArrayList(list));
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setUnsupportedModel(String str, int i) {
        this.f25637f.m4789a(str, i);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setUsingEnhance() {
        this.f25637f.m4774f();
        return this;
    }
}
