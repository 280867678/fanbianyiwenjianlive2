package com.taobao.sophix.p370a;

import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.listener.C6391a;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p371b.C6360b;
import com.taobao.sophix.p375c.C6365c;
import com.taobao.sophix.p376d.C6366a;
import com.taobao.sophix.p376d.p377a.C6369a;
import com.taobao.sophix.p380e.C6378c;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6383g;
import com.taobao.sophix.p380e.C6386j;
import com.taobao.sophix.p380e.C6389l;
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
public class C6343e extends SophixManager {

    /* renamed from: a */
    public static C6343e f23475a = new C6343e();

    /* renamed from: b */
    private String f23476b;

    /* renamed from: f */
    private C6339c f23480f;

    /* renamed from: g */
    private boolean f23481g = false;

    /* renamed from: d */
    private AtomicBoolean f23478d = new AtomicBoolean(false);

    /* renamed from: e */
    private C6366a f23479e = new C6366a();

    /* renamed from: c */
    private PatchLoadStatusListener f23477c = new C6391a();

    private C6343e() {
        C6339c c6339c = new C6339c();
        this.f23480f = c6339c;
        c6339c.mo23277a(this.f23479e);
    }

    /* renamed from: c */
    private void m27330c() {
        if (C6360b.f23514b != null) {
            if (!this.f23478d.compareAndSet(false, true)) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            String absolutePath = C6378c.m27469a(C6360b.f23514b.getFilesDir(), "sophix").getAbsolutePath();
            this.f23480f.mo23279a(absolutePath);
            C6360b.f23513a = C6386j.m27507a(C6360b.f23514b, "hpatch_version", 0);
            C6380e.m27490c("SophixManager", "Sophix starting...", "sdk", SophixManager.VERSION, "main process", Boolean.valueOf(C6383g.m27495a(C6360b.f23514b)), "fingerprint", Build.FINGERPRINT, "app version", this.f23476b, "patch version", Integer.valueOf(C6360b.f23513a));
            C6369a.m27431a(0, true);
            this.f23479e.mo23335a(absolutePath, this.f23476b);
            this.f23480f.mo23288c(false);
            this.f23480f.mo23291d(false);
            this.f23480f.mo23281a(this.f23476b, this.f23477c);
            C6380e.m27488b("SophixManager", "initialize", "time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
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
    public void mo23297a(Uri uri, PatchLoadStatusListener patchLoadStatusListener) {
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
        if (C6360b.f23514b != null && this.f23478d.get()) {
            try {
                try {
                } catch (IOException e) {
                    e.printStackTrace();
                }
                if (C6383g.m27495a(C6360b.f23514b)) {
                    try {
                        uri = C6360b.f23514b.getContentResolver().openInputStream(uri);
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
                        File file = new File(C6378c.m27469a(C6360b.f23514b.getFilesDir(), "sophix").getAbsolutePath(), "download_local");
                        if (!file.exists()) {
                            file.mkdirs();
                        } else {
                            C6378c.m27471a(file);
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
            mo23299a(str, patchLoadStatusListener);
        }
    }

    /* renamed from: a */
    public void mo23298a(final String str, final C6365c c6365c, final PatchLoadStatusListener patchLoadStatusListener) {
        Application application = C6360b.f23514b;
        if (application != null) {
            if (!C6383g.m27495a(application)) {
                C6380e.m27491d("SophixManager", "queryLoadPatch", "not in main progress, skip");
                return;
            } else {
                C6389l.m27519a(new Runnable() { // from class: com.taobao.sophix.a.e.1
                    {
                        C6343e.this = this;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String mo23334a = C6343e.this.f23479e.mo23334a(str, c6365c, patchLoadStatusListener);
                        if (!TextUtils.isEmpty(mo23334a)) {
                            C6343e.this.f23480f.mo23282a(mo23334a, patchLoadStatusListener, c6365c);
                        }
                    }
                });
                return;
            }
        }
        throw new RuntimeException("app is null");
    }

    /* renamed from: a */
    public void mo23299a(String str, PatchLoadStatusListener patchLoadStatusListener) {
        if (!this.f23480f.mo23289c()) {
            C6380e.m27491d("SophixManager", "addPatch", "forbid loading local patch for secure reason in release mode");
            return;
        }
        C6365c c6365c = new C6365c(1);
        c6365c.f23528d = -1;
        this.f23480f.mo23282a(str, patchLoadStatusListener, c6365c);
    }

    /* renamed from: a */
    public void mo23300a(boolean z) {
        this.f23480f.mo23287b(z);
    }

    /* renamed from: a */
    public boolean mo23301a() {
        return this.f23481g;
    }

    /* renamed from: b */
    public void mo23302b() {
        this.f23480f.mo23284b();
    }

    @Override // com.taobao.sophix.SophixManager
    public void cleanPatches() {
        mo23300a(true);
    }

    @Override // com.taobao.sophix.SophixManager
    public Object getPatchStateInfo() {
        return this.f23480f.mo23290d();
    }

    @Override // com.taobao.sophix.SophixManager
    public void initialize() {
        try {
            m27330c();
        } catch (Throwable th) {
            C6380e.m27487b("SophixManager", "init", th, new Object[0]);
            if (C6337a.m27290a()) {
                throw th;
            }
            mo23300a(false);
        }
    }

    @Override // com.taobao.sophix.SophixManager
    public void killProcessSafely() {
        this.f23480f.mo23292e();
    }

    @Override // com.taobao.sophix.SophixManager
    public void queryAndLoadNewPatch() {
        C6365c c6365c = new C6365c(1);
        c6365c.f23528d = C6360b.f23513a == -1 ? 0 : C6360b.f23513a;
        mo23298a(null, c6365c, this.f23477c);
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setAesKey(String str) {
        this.f23480f.mo23286b(str);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setAppVersion(String str) {
        this.f23476b = str;
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setContext(Application application) {
        if (this.f23478d.get()) {
            C6380e.m27488b("SophixManager", "setContext", "can not set app again");
        } else {
            C6360b.f23514b = application;
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setEnableClassLoaderLog() {
        this.f23481g = true;
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setEnableDebug(boolean z) {
        if (this.f23478d.get()) {
            C6380e.m27488b("SophixManager", "setEnableDebug", "can not set debug state again");
        } else {
            this.f23480f.mo23283a(z);
            C6380e.m27485a(z ? C6380e.EnumC6381a.D : C6380e.EnumC6381a.I);
            try {
                C6360b.f23514b.getClassLoader().loadClass("com.ta.utdid2.device.SophixInvoker").getDeclaredMethod("invokeAlicloudSenderDebug", Boolean.TYPE).invoke(null, Boolean.valueOf(z));
            } catch (Exception e) {
                C6380e.m27480a("SophixManager", "alicloudSender fail to invoke debug", e, new Object[0]);
            }
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setEnableFullLog() {
        C6380e.m27486a(true);
        C6380e.m27485a(C6380e.EnumC6381a.V);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setHost(String str, boolean z) {
        C6380e.m27490c("SophixManager", "setHost", new Object[0]);
        C6369a.m27432a(str, z);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public void setOatSdkVersion(int i) {
        C6386j.m27512b(C6360b.f23514b, "oat_sdk_int", i);
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setPatchLoadStatusStub(PatchLoadStatusListener patchLoadStatusListener) {
        if (patchLoadStatusListener != null) {
            this.f23477c = patchLoadStatusListener;
            C6360b.f23519g = patchLoadStatusListener;
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setPreLoadedClass(Class cls) {
        this.f23480f.mo23285b(cls);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setProcessSpecialClass(Class cls) {
        this.f23480f.mo23278a(cls);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setSecretMetaData(String str, String str2, String str3) {
        this.f23479e.mo23336a(str, str2, str3);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setTags(List<String> list) {
        if (list != null && list.size() > 0) {
            this.f23479e.mo23337a(new ArrayList(list));
        }
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setUnsupportedModel(String str, int i) {
        this.f23480f.mo23280a(str, i);
        return this;
    }

    @Override // com.taobao.sophix.SophixManager
    public SophixManager setUsingEnhance() {
        this.f23480f.mo23293f();
        return this;
    }
}
