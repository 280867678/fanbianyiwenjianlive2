package com.taobao.sophix.p374a;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.taobao.sophix.SophixApplication;
import com.taobao.sophix.SophixEntry;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p375b.C6721a;
import com.taobao.sophix.p375b.C6729b;
import com.taobao.sophix.p375b.C6730c;
import com.taobao.sophix.p375b.C6731d;
import com.taobao.sophix.p375b.p376a.p377a.C6724b;
import com.taobao.sophix.p375b.p376a.p378b.C6728b;
import com.taobao.sophix.p379c.AbstractC6732a;
import com.taobao.sophix.p379c.C6733b;
import com.taobao.sophix.p379c.C6734c;
import com.taobao.sophix.p384e.C6745a;
import com.taobao.sophix.p384e.C6746b;
import com.taobao.sophix.p384e.C6747c;
import com.taobao.sophix.p384e.C6749e;
import com.taobao.sophix.p384e.C6752g;
import com.taobao.sophix.p384e.C6753h;
import com.taobao.sophix.p384e.C6754i;
import com.taobao.sophix.p384e.C6755j;
import com.taobao.sophix.p384e.C6756k;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.jar.Attributes;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.zip.ZipFile;
import org.json.JSONArray;

/* renamed from: com.taobao.sophix.a.c */
/* loaded from: classes.dex */
public class C6708c {

    /* renamed from: a */
    private int f26368a;

    /* renamed from: b */
    private File f26369b;

    /* renamed from: c */
    private File f26370c;

    /* renamed from: d */
    private File f26371d;

    /* renamed from: e */
    private File f26372e;

    /* renamed from: f */
    private String f26373f;

    /* renamed from: g */
    private String f26374g;

    /* renamed from: h */
    private boolean f26375h;

    /* renamed from: i */
    private Application f26376i;

    /* renamed from: j */
    private boolean f26377j;

    /* renamed from: k */
    private volatile C6711d f26378k;

    /* renamed from: l */
    private AtomicBoolean f26379l = new AtomicBoolean(false);

    /* renamed from: m */
    private boolean f26380m = false;

    /* renamed from: n */
    private boolean f26381n = false;

    /* renamed from: o */
    private List f26382o = new ArrayList();

    /* renamed from: a */
    private Attributes m4922a(File file) {
        try {
            try {
                JarFile jarFile = new JarFile(file);
                try {
                    InputStream inputStream = jarFile.getInputStream(jarFile.getJarEntry("META-INF/SOPHIX.MF"));
                    Attributes mainAttributes = new Manifest(inputStream).getMainAttributes();
                    String value = mainAttributes.getValue("Sophix-Version");
                    if (!TextUtils.isEmpty(value) && "2.0".equals(value)) {
                        C6747c.m4764a(inputStream);
                        C6747c.m4758a((ZipFile) jarFile);
                        return mainAttributes;
                    }
                    throw new C6707b(76, "require version:2.0 but patch version:" + value);
                } catch (IOException e) {
                    e = e;
                    throw new C6707b(73, e);
                }
            } catch (Throwable th) {
                th = th;
                C6747c.m4764a((Closeable) null);
                C6747c.m4758a((ZipFile) null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            C6747c.m4764a((Closeable) null);
            C6747c.m4758a((ZipFile) null);
            throw th;
        }
    }

    /* renamed from: a */
    private void m4923a(PatchLoadStatusListener patchLoadStatusListener) {
        if (this.f26377j) {
            if (C6755j.m4724a(C6729b.f26429b, "happ_crash_num", 0) >= 5) {
                C6749e.m4742d("PatchManager", "handleLocalPatch", "continuous crash happened too mush, so cleaning patch by force");
                m4909b(false);
            }
            if (C6755j.m4722a((Context) C6729b.f26429b, "hpatch_clear", false)) {
                C6749e.m4742d("PatchManager", "handleLocalPatch", "force cleaning patch as server require clear");
                m4909b(true);
            }
        }
        File m4927a = m4927a();
        if (m4927a != null) {
            C6734c c6734c = new C6734c(3);
            c6734c.f26443d = C6729b.f26428a;
            C6729b.f26430c = m4927a;
            m4921a(m4927a, patchLoadStatusListener, c6734c);
        } else {
            C6749e.m4742d("PatchManager", "handleLocalPatch", "no any patch exists");
        }
        if (this.f26377j) {
            new Handler().postDelayed(new Runnable() { // from class: com.taobao.sophix.a.c.2
                @Override // java.lang.Runnable
                public void run() {
                    C6708c.this.m4898k();
                }
            }, 3000L);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(34:3|4|5|6|(2:8|(1:10)(2:106|107))(1:108)|11|12|14|15|(3:89|90|(19:94|18|(1:20)(1:88)|(1:22)|23|(1:25)|26|(1:87)(1:32)|(1:34)(1:86)|35|(3:37|(1:39)(2:82|(1:84))|40)(1:85)|(4:68|69|70|71)(1:43)|(4:45|(1:47)(1:65)|48|(1:50))(1:66)|(3:(1:56)|57|58)|61|(1:63)|64|57|58))|17|18|(0)(0)|(0)|23|(0)|26|(1:28)|87|(0)(0)|35|(0)(0)|(0)|68|69|70|71|(0)(0)|(3:(0)|57|58)|61|(0)|64|57|58) */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01c2, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0249, code lost:
        r4 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01bf, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0243, code lost:
        r4 = r16;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008e A[Catch: all -> 0x0240, b -> 0x0246, TryCatch #10 {b -> 0x0246, all -> 0x0240, blocks: (B:15:0x004b, B:18:0x0081, B:22:0x008e, B:23:0x0090, B:25:0x0096, B:26:0x0098, B:35:0x00b2, B:68:0x012f, B:85:0x0118), top: B:14:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0096 A[Catch: all -> 0x0240, b -> 0x0246, TryCatch #10 {b -> 0x0246, all -> 0x0240, blocks: (B:15:0x004b, B:18:0x0081, B:22:0x008e, B:23:0x0090, B:25:0x0096, B:26:0x0098, B:35:0x00b2, B:68:0x012f, B:85:0x0118), top: B:14:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf A[Catch: all -> 0x0078, b -> 0x007c, TRY_ENTER, TryCatch #11 {b -> 0x007c, all -> 0x0078, blocks: (B:90:0x0065, B:92:0x006d, B:28:0x00a0, B:30:0x00a4, B:37:0x00bf, B:39:0x00db, B:82:0x00fc, B:84:0x0113), top: B:89:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0171 A[Catch: all -> 0x01bf, b -> 0x01c2, TryCatch #8 {b -> 0x01c2, all -> 0x01bf, blocks: (B:45:0x0171, B:47:0x0177, B:48:0x01b5, B:50:0x01bb, B:56:0x01cf, B:61:0x01e8, B:63:0x01ec, B:64:0x01f3, B:71:0x013a), top: B:70:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01cf A[Catch: all -> 0x01bf, b -> 0x01c2, TryCatch #8 {b -> 0x01c2, all -> 0x01bf, blocks: (B:45:0x0171, B:47:0x0177, B:48:0x01b5, B:50:0x01bb, B:56:0x01cf, B:61:0x01e8, B:63:0x01ec, B:64:0x01f3, B:71:0x013a), top: B:70:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ec A[Catch: all -> 0x01bf, b -> 0x01c2, TryCatch #8 {b -> 0x01c2, all -> 0x01bf, blocks: (B:45:0x0171, B:47:0x0177, B:48:0x01b5, B:50:0x01bb, B:56:0x01cf, B:61:0x01e8, B:63:0x01ec, B:64:0x01f3, B:71:0x013a), top: B:70:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0118 A[Catch: all -> 0x0240, b -> 0x0246, TRY_ENTER, TryCatch #10 {b -> 0x0246, all -> 0x0240, blocks: (B:15:0x004b, B:18:0x0081, B:22:0x008e, B:23:0x0090, B:25:0x0096, B:26:0x0098, B:35:0x00b2, B:68:0x012f, B:85:0x0118), top: B:14:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x008b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void m4921a(File file, PatchLoadStatusListener patchLoadStatusListener, C6734c c6734c) {
        ZipFile zipFile;
        ZipFile zipFile2;
        Attributes m4922a;
        String value;
        boolean z;
        boolean z2;
        boolean z3;
        boolean m4822a;
        boolean z4;
        C6749e.m4744b("PatchManager", "loadPatch", "patchFile", file.getName());
        ZipFile zipFile3 = null;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f26375h) {
                C6749e.m4742d("PatchManager", "loadPatch", "skip verifyPatchLegal in debug mode");
            } else if (!C6754i.m4732a(file)) {
                throw new C6707b(75, "patch signInfo not match to apk");
            }
            try {
                zipFile = new ZipFile(file);
                try {
                    m4922a = m4922a(file);
                    value = m4922a.getValue("Modified-So");
                } catch (C6707b e) {
                    e = e;
                    zipFile2 = zipFile;
                } catch (Throwable th) {
                    th = th;
                    zipFile2 = zipFile;
                }
            } catch (IOException e2) {
                throw new C6707b(77, e2);
            }
        } catch (C6707b e3) {
            e = e3;
        } catch (Throwable th2) {
            th = th2;
        }
        if (!Boolean.valueOf(m4922a.getValue("Has-Res")).booleanValue()) {
            try {
            } catch (C6707b e4) {
                e = e4;
                zipFile3 = zipFile;
                c6734c.m4815a();
                c6734c.f26442c = "201";
                c6734c.f26448i = e.m4928a();
                C6733b.m4816a(c6734c);
                C6749e.m4745b("PatchManager", "loadPatch fail", e, "code", Integer.valueOf(e.m4928a()), "msg", e.getMessage());
                patchLoadStatusListener.onLoad(0, e.m4928a(), e.getMessage(), c6734c.f26443d);
                C6747c.m4758a(zipFile3);
            } catch (Throwable th3) {
                th = th3;
                zipFile3 = zipFile;
                c6734c.m4815a();
                c6734c.f26442c = "201";
                c6734c.f26448i = 71;
                C6733b.m4816a(c6734c);
                C6749e.m4745b("PatchManager", "loadPatch fail", th, new Object[0]);
                patchLoadStatusListener.onLoad(0, 71, th.getMessage(), c6734c.f26443d);
                C6747c.m4758a(zipFile3);
            }
            if (zipFile.getEntry("resources.arsc") == null && zipFile.getEntry("assets") == null) {
                z = false;
                int i = zipFile.getEntry("classes.dex") == null ? 1 : 0;
                if (z) {
                    i |= 4;
                }
                if (!TextUtils.isEmpty(value)) {
                    i |= 2;
                }
                c6734c.f26445f = i;
                boolean z5 = !m4914a(m4922a) && !this.f26381n && C6728b.m4838a();
                c6734c.f26447h = !z5 ? 1 : 0;
                m4899j();
                if (zipFile.getEntry("classes.dex") == null) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    C6749e.m4743c("PatchManager", "loadPatch", "start patch dex file");
                    z2 = new C6721a().m4878a(file, z5, patchLoadStatusListener, c6734c);
                    if (z2) {
                        C6749e.m4743c("PatchManager", "loadPatch", "finish patch dex file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis2));
                        m4897l();
                    } else {
                        C6749e.m4743c("PatchManager", "loadPatch", "wait preload dex file complete");
                        if (C6752g.m4738a(C6729b.f26429b)) {
                            m4898k();
                        }
                    }
                    z3 = false;
                } else {
                    C6749e.m4742d("PatchManager", "loadPatch", "no dex file found");
                    z2 = false;
                    z3 = true;
                }
                if ((!z2 || z3) && z) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    zipFile2 = zipFile;
                    C6749e.m4743c("PatchManager", "loadPatch", "start patch res file");
                    m4822a = new C6731d().m4822a(file);
                    C6749e.m4743c("PatchManager", "loadPatch", "finish patch res file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis3));
                } else {
                    zipFile2 = zipFile;
                    m4822a = false;
                }
                if (!z2) {
                    if (!TextUtils.isEmpty(value)) {
                        long currentTimeMillis4 = System.currentTimeMillis();
                        C6749e.m4743c("PatchManager", "loadPatch", "start patch lib file");
                        z4 = new C6730c().m4829a(value, this.f26370c);
                        C6749e.m4743c("PatchManager", "loadPatch", "finish patch lib file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis4));
                    } else {
                        z4 = false;
                    }
                    if (Build.VERSION.SDK_INT >= 18) {
                        C6730c.m4834a();
                    }
                } else {
                    z4 = false;
                }
                if (!z2 && !m4822a && !z4) {
                    if (z3) {
                        C6749e.m4743c("PatchManager", "loadPatch fail", "invalid patch");
                        patchLoadStatusListener.onLoad(0, 20, "did not load anything", c6734c.f26443d);
                    }
                    C6747c.m4758a(zipFile2);
                }
                if (this.f26378k == null) {
                    this.f26378k = new C6711d(z2, m4822a, z4, z5);
                }
                c6734c.m4815a();
                c6734c.f26444e = System.currentTimeMillis() - currentTimeMillis;
                c6734c.f26442c = "200";
                C6733b.m4816a(c6734c);
                C6749e.m4743c("PatchManager", "loadPatch success", "hasDexPatched", Boolean.valueOf(z2), "hasResPatched", Boolean.valueOf(m4822a), "hasSOPatched", Boolean.valueOf(z4));
                patchLoadStatusListener.onLoad(0, 1, "load success", c6734c.f26443d);
                C6747c.m4758a(zipFile2);
            }
        }
        z = true;
        if (zipFile.getEntry("classes.dex") == null) {
        }
        if (z) {
        }
        if (!TextUtils.isEmpty(value)) {
        }
        c6734c.f26445f = i;
        if (!m4914a(m4922a)) {
        }
        c6734c.f26447h = !z5 ? 1 : 0;
        m4899j();
        if (zipFile.getEntry("classes.dex") == null) {
        }
        if (!z2) {
        }
        long currentTimeMillis32 = System.currentTimeMillis();
        zipFile2 = zipFile;
        C6749e.m4743c("PatchManager", "loadPatch", "start patch res file");
        m4822a = new C6731d().m4822a(file);
        C6749e.m4743c("PatchManager", "loadPatch", "finish patch res file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis32));
        if (!z2) {
        }
        if (!z2) {
            if (z3) {
            }
            C6747c.m4758a(zipFile2);
        }
        if (this.f26378k == null) {
        }
        c6734c.m4815a();
        c6734c.f26444e = System.currentTimeMillis() - currentTimeMillis;
        c6734c.f26442c = "200";
        C6733b.m4816a(c6734c);
        C6749e.m4743c("PatchManager", "loadPatch success", "hasDexPatched", Boolean.valueOf(z2), "hasResPatched", Boolean.valueOf(m4822a), "hasSOPatched", Boolean.valueOf(z4));
        patchLoadStatusListener.onLoad(0, 1, "load success", c6734c.f26443d);
        C6747c.m4758a(zipFile2);
    }

    /* renamed from: a */
    private void m4915a(String str, Throwable th) {
        throw new RuntimeException("abandon initialization: " + str, th);
    }

    /* renamed from: a */
    private boolean m4926a(int i) {
        return (this.f26368a & i) == i;
    }

    /* renamed from: a */
    private boolean m4914a(Attributes attributes) {
        boolean parseBoolean = Boolean.parseBoolean(attributes.getValue("Support-Hot"));
        if (parseBoolean) {
            String value = attributes.getValue("System-Reference");
            if (!TextUtils.isEmpty(value)) {
                C6749e.m4749a("PatchManager", "checkSupportHotfix", "systemReferences", value);
                JSONArray jSONArray = new JSONArray(value);
                ClassLoader classLoader = getClass().getClassLoader();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String str = (String) jSONArray.get(i);
                    try {
                    } catch (ClassNotFoundException e) {
                        C6749e.m4750a("PatchManager", "checkSupportHotfix", e, new Object[0]);
                    }
                    if ((classLoader.loadClass(str).getModifiers() & 1) == 0) {
                        C6749e.m4743c("PatchManager", "checkSupportHotfix", "systemClzName", str, "not public");
                        return false;
                    }
                    continue;
                }
            }
        }
        return parseBoolean;
    }

    /* renamed from: g */
    private void m4902g() {
        int i = this.f26368a | 2;
        this.f26368a = i;
        C6755j.m4721b(C6729b.f26429b, "SP_SOPHIX_DIR_STATE", i);
    }

    /* renamed from: h */
    private boolean m4901h() {
        if (!C6755j.m4723a(C6729b.f26429b, "happ_version", "NO_FOUND_SOPHIX_APP_VERSION").equals(this.f26373f)) {
            if (!this.f26377j) {
                C6749e.m4744b("PatchManager", "checkAppUpdatedForContinue", "app is updated");
                return false;
            }
            C6749e.m4742d("PatchManager", "checkAppUpdatedForContinue", "app is updated. clean old patch.");
            m4909b(false);
        }
        return true;
    }

    /* renamed from: i */
    private boolean m4900i() {
        String m4723a = C6755j.m4723a(C6729b.f26429b, "sophix_system_fingerprint", "INVALID_SYSTEM_FINGERPRINT");
        if (!m4723a.equals("INVALID_SYSTEM_FINGERPRINT") && !m4723a.equals(Build.FINGERPRINT)) {
            if (!this.f26377j) {
                C6749e.m4744b("PatchManager", "checkSystemOTAHappenedForContinue", "OTA happened");
                return false;
            }
            C6749e.m4742d("PatchManager", "checkSystemOTAHappenedForContinue", "OTA happened, so clear odex files");
            C6747c.m4760a(this.f26369b, new File[]{m4927a()});
        }
        return true;
    }

    /* renamed from: j */
    private void m4899j() {
        if (!this.f26377j) {
            C6749e.m4749a("PatchManager", "prepareCrashHandler", "skip");
            return;
        }
        C6755j.m4721b(C6729b.f26429b, "happ_crash_num", C6755j.m4724a(C6729b.f26429b, "happ_crash_num", 0) + 1);
        C6706a.m4930a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m4898k() {
        if (!C6706a.m4931a() || C6706a.m4929b()) {
            return;
        }
        C6706a.m4930a(false);
        C6755j.m4725a(C6729b.f26429b, "happ_crash_num");
        C6749e.m4744b("PatchManager", "clearCrashHandler", "clear crash flag");
    }

    /* renamed from: l */
    private void m4897l() {
        if (C6755j.m4722a((Context) C6729b.f26429b, "happ_ishotfix", false)) {
            C6749e.m4744b("PatchManager", "clearPreVerified", "skip clear at hot");
            return;
        }
        m4920a(getClass());
        for (Class cls : C6724b.m4870a()) {
            m4920a(cls);
        }
    }

    /* renamed from: m */
    private void m4896m() {
        try {
            Class cls = C6753h.f26490a;
            C6753h.m4737a(cls, "mOuterContext").set(C6729b.f26429b.getBaseContext(), this.f26376i);
            Object obj = C6753h.m4737a(cls, "mPackageInfo").get(C6729b.f26429b.getBaseContext());
            C6753h.m4737a(obj.getClass(), "mApplication").set(obj, this.f26376i);
            Object obj2 = C6753h.m4737a(obj.getClass(), "mActivityThread").get(obj);
            C6753h.m4737a(obj2.getClass(), "mInitialApplication").set(obj2, this.f26376i);
            List list = (List) C6753h.m4737a(obj2.getClass(), "mAllApplications").get(obj2);
            for (int i = 0; i < list.size(); i++) {
                list.set(i, this.f26376i);
            }
            C6749e.m4744b("PatchManager", "replaceRealApplication finish", new Object[0]);
        } catch (Exception e) {
            m4915a("replaceRealApplication fail", e);
        }
    }

    /* renamed from: n */
    private void m4895n() {
        Class<?> loadClass;
        try {
            String name = C6729b.f26429b.getClass().getName();
            try {
                ClassLoader classLoader = C6729b.f26429b.getClassLoader();
                loadClass = classLoader.loadClass(name + "$RealApplicationStub");
            } catch (Exception unused) {
                ClassLoader classLoader2 = C6729b.f26429b.getClassLoader();
                loadClass = classLoader2.loadClass(name.replace("_modified_name", "") + "$RealApplicationStub");
            }
            Application application = (Application) ((SophixEntry) loadClass.getAnnotation(SophixEntry.class)).value().newInstance();
            C6753h.m4736a(Application.class, "attach", Context.class).invoke(application, C6729b.f26429b.getBaseContext());
            this.f26376i = application;
            C6749e.m4744b("PatchManager", "callRealAppAttach", "finish call real App.attach, app", application.getClass().getName());
        } catch (Exception e) {
            m4915a("callRealAppAttach", e);
        }
    }

    /* renamed from: o */
    private void m4894o() {
        try {
            Class cls = C6753h.f26491b;
            Object obj = C6753h.m4737a(cls, "mBoundApplication").get(C6753h.m4736a(cls, "currentActivityThread", new Class[0]).invoke(null, new Object[0]));
            List list = (List) C6753h.m4737a(obj.getClass(), "providers").get(obj);
            if (list == null) {
                return;
            }
            this.f26382o.addAll(list);
            list.clear();
        } catch (Exception e) {
            m4915a("removeProvidersTemporarily", e);
        }
    }

    /* renamed from: p */
    private void m4893p() {
        try {
            Class cls = C6753h.f26491b;
            Object invoke = C6753h.m4736a(cls, "currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Object obj = C6753h.m4737a(cls, "mBoundApplication").get(C6753h.m4736a(cls, "currentActivityThread", new Class[0]).invoke(null, new Object[0]));
            List list = (List) C6753h.m4737a(obj.getClass(), "providers").get(obj);
            if (list == null) {
                return;
            }
            list.addAll(this.f26382o);
            this.f26382o.clear();
            C6753h.m4736a(cls, "installContentProviders", Context.class, List.class).invoke(invoke, this.f26376i, list);
        } catch (Exception e) {
            m4915a("installProviders", e);
        }
    }

    /* renamed from: a */
    public File m4927a() {
        File[] listFiles = this.f26369b.listFiles(new FileFilter() { // from class: com.taobao.sophix.a.c.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file.getName().endsWith(".jar");
            }
        });
        if (listFiles == null || listFiles.length <= 0) {
            return null;
        }
        return listFiles[0];
    }

    /* renamed from: a */
    public void m4924a(AbstractC6732a abstractC6732a) {
        C6733b.m4817a(abstractC6732a);
    }

    /* renamed from: a */
    public void m4920a(Class cls) {
        C6724b.m4867a(cls);
    }

    /* renamed from: a */
    public void m4919a(String str) {
        File m4761a;
        File file = new File(str);
        this.f26368a = C6755j.m4724a(C6729b.f26429b, "SP_SOPHIX_DIR_STATE", 0);
        boolean m4738a = C6752g.m4738a(C6729b.f26429b);
        if (m4738a && m4926a(2)) {
            int i = (~this.f26368a) & 3;
            this.f26368a = i;
            C6755j.m4721b(C6729b.f26429b, "SP_SOPHIX_DIR_STATE", i);
        }
        if (m4926a(1)) {
            this.f26369b = C6747c.m4761a(file, "patch_");
            this.f26370c = C6747c.m4761a(file, "libs_");
            this.f26371d = C6747c.m4761a(file, "patch");
            m4761a = C6747c.m4761a(file, "libs");
        } else {
            this.f26369b = C6747c.m4761a(file, "patch");
            this.f26370c = C6747c.m4761a(file, "libs");
            this.f26371d = C6747c.m4761a(file, "patch_");
            m4761a = C6747c.m4761a(file, "libs_");
        }
        this.f26372e = m4761a;
        C6749e.m4744b("PatchManager", "initPatchDir", "patchDir", this.f26369b.getName(), "nativeLibDir", this.f26370c.getName());
        C6729b.f26431d = this.f26369b;
        C6729b.f26432e = this.f26370c;
        if (m4738a) {
            C6747c.m4763a(this.f26371d);
            C6747c.m4763a(this.f26372e);
        }
    }

    /* renamed from: a */
    public void m4918a(String str, int i) {
        C6756k.m4717a(str, i);
    }

    /* renamed from: a */
    public synchronized void m4917a(String str, PatchLoadStatusListener patchLoadStatusListener) {
        if (!TextUtils.isEmpty(str)) {
            if (C6729b.f26429b == null) {
                throw new RuntimeException("app is null");
            }
            if (!this.f26379l.get()) {
                C6749e.m4743c("PatchManager", "init", "appVersion", str);
                if (C6729b.f26429b instanceof SophixApplication) {
                    C6729b.f26433f = true;
                } else if (Build.VERSION.SDK_INT >= 28) {
                    C6749e.m4742d("PatchManager", "should use stable initialize when android version >= 9.0.", new Object[0]);
                    return;
                }
                this.f26373f = str;
                this.f26377j = C6752g.m4738a(C6729b.f26429b);
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    C6749e.m4742d("PatchManager", "init recommend to best call in main thread", new Object[0]);
                }
                if (!m4901h() || !m4900i()) {
                    C6749e.m4742d("PatchManager", "patch is not the newest, skip loading in sub-process", new Object[0]);
                } else {
                    m4923a(patchLoadStatusListener);
                }
                if (C6729b.f26433f) {
                    m4894o();
                    m4895n();
                }
                this.f26379l.set(true);
            }
            return;
        }
        throw new RuntimeException("app version is null");
    }

    /* renamed from: a */
    public synchronized void m4916a(String str, PatchLoadStatusListener patchLoadStatusListener, C6734c c6734c) {
        ZipFile zipFile;
        File file;
        Attributes m4922a;
        String value;
        boolean z;
        boolean z2;
        boolean z3;
        C6749e.m4749a("PatchManager", "addPatch", "src patch", str);
        if (!this.f26379l.get()) {
            C6749e.m4741e("PatchManager", "addPatch", "did not init before!!");
            return;
        }
        File file2 = null;
        try {
            file = new File(str);
        } catch (C6707b e) {
            e = e;
            zipFile = null;
        } catch (Throwable th) {
            th = th;
            zipFile = null;
        }
        if (TextUtils.isEmpty(str) || !file.exists() || !file.isFile() || !file.getName().endsWith(".jar")) {
            throw new C6707b(20, "patch is illegal");
        }
        if (!C6756k.m4718a()) {
            throw new C6707b(4, "device is not support");
        }
        boolean z4 = m4927a() != null;
        File file3 = z4 ? this.f26371d : this.f26369b;
        C6747c.m4763a(file3);
        File file4 = new File(file3, file.getName());
        try {
            try {
                C6747c.m4762a(file, file4);
                C6749e.m4749a("PatchManager", "addPatch", "dest patch", file4.getName());
                C6729b.m4835a(c6734c.f26443d);
                if (!TextUtils.isEmpty(this.f26374g)) {
                    C6749e.m4744b("PatchManager", "addPatch", "aes key is set, do decrypt...");
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!C6745a.m4773a(file4.getAbsolutePath(), this.f26374g) || !file4.exists()) {
                        throw new C6707b(72, "aes decrypt fail");
                    }
                    C6749e.m4749a("PatchManager", "addPatch", "finish local aes decrypt patch(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                }
                m4922a = m4922a(file4);
                value = m4922a.getValue("Modified-So");
                zipFile = new ZipFile(file4);
            } catch (IOException e2) {
                throw new C6707b(74, e2);
            }
        } catch (C6707b e3) {
            e = e3;
            zipFile = null;
        } catch (Throwable th2) {
            th = th2;
            zipFile = null;
        }
        try {
            if (!TextUtils.isEmpty(value)) {
                long currentTimeMillis2 = System.currentTimeMillis();
                C6749e.m4749a("PatchManager", "addPatch", "start unzip lib file");
                new C6730c().m4827a(value, zipFile, z4 ? this.f26372e : this.f26370c);
                C6749e.m4749a("PatchManager", "addPatch", "finish unzip lib file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis2));
                z = true;
            } else {
                z = false;
            }
            if (z4) {
                m4902g();
            }
            z2 = m4914a(m4922a) && !this.f26381n && C6728b.m4838a();
        } catch (C6707b e4) {
            e = e4;
            file2 = file4;
            if (file2 != null) {
                file2.delete();
            }
            c6734c.m4815a();
            c6734c.f26442c = "201";
            c6734c.f26448i = e.m4928a();
            C6733b.m4816a(c6734c);
            C6749e.m4745b("PatchManager", "addPatch fail", e, "code", Integer.valueOf(e.m4928a()), "msg", e.getMessage());
            patchLoadStatusListener.onLoad(0, e.m4928a(), e.getMessage(), c6734c.f26443d);
            C6747c.m4758a(zipFile);
        } catch (Throwable th3) {
            th = th3;
            file2 = file4;
            if (file2 != null) {
                file2.delete();
            }
            c6734c.m4815a();
            c6734c.f26442c = "201";
            c6734c.f26448i = 71;
            C6733b.m4816a(c6734c);
            C6749e.m4745b("PatchManager", "addPatch fail", th, new Object[0]);
            patchLoadStatusListener.onLoad(0, 71, th.getMessage(), c6734c.f26443d);
            C6747c.m4758a(zipFile);
        }
        if (!this.f26380m && z4 && z2) {
            C6749e.m4742d("PatchManager", "addPatch is hotfix patch, but app exist old patch, please relaunch app", new Object[0]);
            patchLoadStatusListener.onLoad(0, 12, "relaunch app", c6734c.f26443d);
            C6747c.m4758a(zipFile);
            return;
        }
        boolean z5 = zipFile.getEntry("classes.dex") != null;
        if (!Boolean.valueOf(m4922a.getValue("Has-Res")).booleanValue() && zipFile.getEntry("resources.arsc") == null && zipFile.getEntry("assets") == null) {
            z3 = false;
            if (!z5 || (!z && (!z3 || !z4))) {
                m4921a(file4, patchLoadStatusListener, c6734c);
                C6747c.m4758a(zipFile);
            }
            C6749e.m4742d("PatchManager", "addPatch only need to patch so lib, please relaunch app", new Object[0]);
            patchLoadStatusListener.onLoad(0, 12, "relaunch app", c6734c.f26443d);
            C6747c.m4758a(zipFile);
            return;
        }
        z3 = true;
        if (!z5) {
        }
        m4921a(file4, patchLoadStatusListener, c6734c);
        C6747c.m4758a(zipFile);
    }

    /* renamed from: a */
    public void m4913a(boolean z) {
        this.f26375h = z;
    }

    /* renamed from: b */
    public void m4912b() {
        if (!C6729b.f26433f) {
            C6749e.m4742d("PatchManager", "do not call real App.onCreate", new Object[0]);
        } else if (this.f26376i == null) {
            C6749e.m4742d("PatchManager", "real application is null, fail to call onCreate", new Object[0]);
        } else {
            m4896m();
            m4893p();
            this.f26376i.onCreate();
        }
    }

    /* renamed from: b */
    public void m4911b(Class cls) {
        C6724b.m4859b(cls);
    }

    /* renamed from: b */
    public void m4910b(String str) {
        this.f26374g = str;
    }

    /* renamed from: b */
    public synchronized void m4909b(boolean z) {
        C6749e.m4742d("PatchManager", "cleanPatches", "positive", Boolean.valueOf(z));
        if (m4927a() != null) {
            C6734c c6734c = new C6734c(4);
            c6734c.f26443d = C6729b.f26428a;
            c6734c.f26442c = z ? "300" : "301";
            C6733b.m4816a(c6734c);
        }
        C6747c.m4763a(this.f26369b);
        C6747c.m4763a(this.f26370c);
        boolean m4722a = C6755j.m4722a((Context) C6729b.f26429b, "happ_ishotfix", false);
        String m4723a = C6755j.m4723a(C6729b.f26429b, "SP_SOPHIX_DEVICE_ID", (String) null);
        C6755j.m4726a(C6729b.f26429b);
        C6729b.m4835a(C6729b.f26428a);
        C6755j.m4720b(C6729b.f26429b, "happ_version", this.f26373f);
        C6755j.m4720b(C6729b.f26429b, "SP_SOPHIX_DEVICE_ID", m4723a);
        C6755j.m4719b(C6729b.f26429b, "happ_ishotfix", m4722a);
        C6749e.m4742d("PatchManager", "cleanPatches", "finish clean");
    }

    /* renamed from: c */
    public void m4907c(boolean z) {
        this.f26380m = z;
    }

    /* renamed from: c */
    public boolean m4908c() {
        return this.f26375h;
    }

    /* renamed from: d */
    public Object m4906d() {
        return this.f26378k;
    }

    /* renamed from: d */
    public void m4905d(boolean z) {
        this.f26381n = z;
    }

    /* renamed from: e */
    public void m4904e() {
        C6749e.m4742d("PatchManager", "killProcessSafely", new Object[0]);
        Process.killProcess(Process.myPid());
    }

    /* renamed from: f */
    public void m4903f() {
        C6746b.m4769a();
    }
}
