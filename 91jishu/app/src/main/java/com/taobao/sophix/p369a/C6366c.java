package com.taobao.sophix.p369a;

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
import com.taobao.sophix.p370b.C6379a;
import com.taobao.sophix.p370b.C6387b;
import com.taobao.sophix.p370b.C6388c;
import com.taobao.sophix.p370b.C6389d;
import com.taobao.sophix.p370b.p371a.p372a.C6382b;
import com.taobao.sophix.p370b.p371a.p373b.C6386b;
import com.taobao.sophix.p374c.AbstractC6390a;
import com.taobao.sophix.p374c.C6391b;
import com.taobao.sophix.p374c.C6392c;
import com.taobao.sophix.p379e.C6403a;
import com.taobao.sophix.p379e.C6404b;
import com.taobao.sophix.p379e.C6405c;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6410g;
import com.taobao.sophix.p379e.C6411h;
import com.taobao.sophix.p379e.C6412i;
import com.taobao.sophix.p379e.C6413j;
import com.taobao.sophix.p379e.C6414k;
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
public class C6366c {

    /* renamed from: a */
    private int f25610a;

    /* renamed from: b */
    private File f25611b;

    /* renamed from: c */
    private File f25612c;

    /* renamed from: d */
    private File f25613d;

    /* renamed from: e */
    private File f25614e;

    /* renamed from: f */
    private String f25615f;

    /* renamed from: g */
    private String f25616g;

    /* renamed from: h */
    private boolean f25617h;

    /* renamed from: i */
    private Application f25618i;

    /* renamed from: j */
    private boolean f25619j;

    /* renamed from: k */
    private volatile C6369d f25620k;

    /* renamed from: l */
    private AtomicBoolean f25621l = new AtomicBoolean(false);

    /* renamed from: m */
    private boolean f25622m = false;

    /* renamed from: n */
    private boolean f25623n = false;

    /* renamed from: o */
    private List f25624o = new ArrayList();

    /* renamed from: a */
    private Attributes m4793a(File file) {
        try {
            try {
                JarFile jarFile = new JarFile(file);
                try {
                    InputStream inputStream = jarFile.getInputStream(jarFile.getJarEntry("META-INF/SOPHIX.MF"));
                    Attributes mainAttributes = new Manifest(inputStream).getMainAttributes();
                    String value = mainAttributes.getValue("Sophix-Version");
                    if (!TextUtils.isEmpty(value) && "2.0".equals(value)) {
                        C6405c.m4635a(inputStream);
                        C6405c.m4629a((ZipFile) jarFile);
                        return mainAttributes;
                    }
                    throw new C6365b(76, "require version:2.0 but patch version:" + value);
                } catch (IOException e) {
                    e = e;
                    throw new C6365b(73, e);
                }
            } catch (Throwable th) {
                th = th;
                C6405c.m4635a((Closeable) null);
                C6405c.m4629a((ZipFile) null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            C6405c.m4635a((Closeable) null);
            C6405c.m4629a((ZipFile) null);
            throw th;
        }
    }

    /* renamed from: a */
    private void m4794a(PatchLoadStatusListener patchLoadStatusListener) {
        if (this.f25619j) {
            if (C6413j.m4595a(C6387b.f25671b, "happ_crash_num", 0) >= 5) {
                C6407e.m4613d("PatchManager", "handleLocalPatch", "continuous crash happened too mush, so cleaning patch by force");
                m4780b(false);
            }
            if (C6413j.m4593a((Context) C6387b.f25671b, "hpatch_clear", false)) {
                C6407e.m4613d("PatchManager", "handleLocalPatch", "force cleaning patch as server require clear");
                m4780b(true);
            }
        }
        File m4798a = m4798a();
        if (m4798a != null) {
            C6392c c6392c = new C6392c(3);
            c6392c.f25685d = C6387b.f25670a;
            C6387b.f25672c = m4798a;
            m4792a(m4798a, patchLoadStatusListener, c6392c);
        } else {
            C6407e.m4613d("PatchManager", "handleLocalPatch", "no any patch exists");
        }
        if (this.f25619j) {
            new Handler().postDelayed(new Runnable() { // from class: com.taobao.sophix.a.c.2
                @Override // java.lang.Runnable
                public void run() {
                    C6366c.this.m4769k();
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
    private synchronized void m4792a(File file, PatchLoadStatusListener patchLoadStatusListener, C6392c c6392c) {
        ZipFile zipFile;
        ZipFile zipFile2;
        Attributes m4793a;
        String value;
        boolean z;
        boolean z2;
        boolean z3;
        boolean m4693a;
        boolean z4;
        C6407e.m4615b("PatchManager", "loadPatch", "patchFile", file.getName());
        ZipFile zipFile3 = null;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f25617h) {
                C6407e.m4613d("PatchManager", "loadPatch", "skip verifyPatchLegal in debug mode");
            } else if (!C6412i.m4603a(file)) {
                throw new C6365b(75, "patch signInfo not match to apk");
            }
            try {
                zipFile = new ZipFile(file);
                try {
                    m4793a = m4793a(file);
                    value = m4793a.getValue("Modified-So");
                } catch (C6365b e) {
                    e = e;
                    zipFile2 = zipFile;
                } catch (Throwable th) {
                    th = th;
                    zipFile2 = zipFile;
                }
            } catch (IOException e2) {
                throw new C6365b(77, e2);
            }
        } catch (C6365b e3) {
            e = e3;
        } catch (Throwable th2) {
            th = th2;
        }
        if (!Boolean.valueOf(m4793a.getValue("Has-Res")).booleanValue()) {
            try {
            } catch (C6365b e4) {
                e = e4;
                zipFile3 = zipFile;
                c6392c.m4686a();
                c6392c.f25684c = "201";
                c6392c.f25690i = e.m4799a();
                C6391b.m4687a(c6392c);
                C6407e.m4616b("PatchManager", "loadPatch fail", e, "code", Integer.valueOf(e.m4799a()), "msg", e.getMessage());
                patchLoadStatusListener.onLoad(0, e.m4799a(), e.getMessage(), c6392c.f25685d);
                C6405c.m4629a(zipFile3);
            } catch (Throwable th3) {
                th = th3;
                zipFile3 = zipFile;
                c6392c.m4686a();
                c6392c.f25684c = "201";
                c6392c.f25690i = 71;
                C6391b.m4687a(c6392c);
                C6407e.m4616b("PatchManager", "loadPatch fail", th, new Object[0]);
                patchLoadStatusListener.onLoad(0, 71, th.getMessage(), c6392c.f25685d);
                C6405c.m4629a(zipFile3);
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
                c6392c.f25687f = i;
                boolean z5 = !m4785a(m4793a) && !this.f25623n && C6386b.m4709a();
                c6392c.f25689h = !z5 ? 1 : 0;
                m4770j();
                if (zipFile.getEntry("classes.dex") == null) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    C6407e.m4614c("PatchManager", "loadPatch", "start patch dex file");
                    z2 = new C6379a().m4749a(file, z5, patchLoadStatusListener, c6392c);
                    if (z2) {
                        C6407e.m4614c("PatchManager", "loadPatch", "finish patch dex file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis2));
                        m4768l();
                    } else {
                        C6407e.m4614c("PatchManager", "loadPatch", "wait preload dex file complete");
                        if (C6410g.m4609a(C6387b.f25671b)) {
                            m4769k();
                        }
                    }
                    z3 = false;
                } else {
                    C6407e.m4613d("PatchManager", "loadPatch", "no dex file found");
                    z2 = false;
                    z3 = true;
                }
                if ((!z2 || z3) && z) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    zipFile2 = zipFile;
                    C6407e.m4614c("PatchManager", "loadPatch", "start patch res file");
                    m4693a = new C6389d().m4693a(file);
                    C6407e.m4614c("PatchManager", "loadPatch", "finish patch res file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis3));
                } else {
                    zipFile2 = zipFile;
                    m4693a = false;
                }
                if (!z2) {
                    if (!TextUtils.isEmpty(value)) {
                        long currentTimeMillis4 = System.currentTimeMillis();
                        C6407e.m4614c("PatchManager", "loadPatch", "start patch lib file");
                        z4 = new C6388c().m4700a(value, this.f25612c);
                        C6407e.m4614c("PatchManager", "loadPatch", "finish patch lib file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis4));
                    } else {
                        z4 = false;
                    }
                    if (Build.VERSION.SDK_INT >= 18) {
                        C6388c.m4705a();
                    }
                } else {
                    z4 = false;
                }
                if (!z2 && !m4693a && !z4) {
                    if (z3) {
                        C6407e.m4614c("PatchManager", "loadPatch fail", "invalid patch");
                        patchLoadStatusListener.onLoad(0, 20, "did not load anything", c6392c.f25685d);
                    }
                    C6405c.m4629a(zipFile2);
                }
                if (this.f25620k == null) {
                    this.f25620k = new C6369d(z2, m4693a, z4, z5);
                }
                c6392c.m4686a();
                c6392c.f25686e = System.currentTimeMillis() - currentTimeMillis;
                c6392c.f25684c = "200";
                C6391b.m4687a(c6392c);
                C6407e.m4614c("PatchManager", "loadPatch success", "hasDexPatched", Boolean.valueOf(z2), "hasResPatched", Boolean.valueOf(m4693a), "hasSOPatched", Boolean.valueOf(z4));
                patchLoadStatusListener.onLoad(0, 1, "load success", c6392c.f25685d);
                C6405c.m4629a(zipFile2);
            }
        }
        z = true;
        if (zipFile.getEntry("classes.dex") == null) {
        }
        if (z) {
        }
        if (!TextUtils.isEmpty(value)) {
        }
        c6392c.f25687f = i;
        if (!m4785a(m4793a)) {
        }
        c6392c.f25689h = !z5 ? 1 : 0;
        m4770j();
        if (zipFile.getEntry("classes.dex") == null) {
        }
        if (!z2) {
        }
        long currentTimeMillis32 = System.currentTimeMillis();
        zipFile2 = zipFile;
        C6407e.m4614c("PatchManager", "loadPatch", "start patch res file");
        m4693a = new C6389d().m4693a(file);
        C6407e.m4614c("PatchManager", "loadPatch", "finish patch res file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis32));
        if (!z2) {
        }
        if (!z2) {
            if (z3) {
            }
            C6405c.m4629a(zipFile2);
        }
        if (this.f25620k == null) {
        }
        c6392c.m4686a();
        c6392c.f25686e = System.currentTimeMillis() - currentTimeMillis;
        c6392c.f25684c = "200";
        C6391b.m4687a(c6392c);
        C6407e.m4614c("PatchManager", "loadPatch success", "hasDexPatched", Boolean.valueOf(z2), "hasResPatched", Boolean.valueOf(m4693a), "hasSOPatched", Boolean.valueOf(z4));
        patchLoadStatusListener.onLoad(0, 1, "load success", c6392c.f25685d);
        C6405c.m4629a(zipFile2);
    }

    /* renamed from: a */
    private void m4786a(String str, Throwable th) {
        throw new RuntimeException("abandon initialization: " + str, th);
    }

    /* renamed from: a */
    private boolean m4797a(int i) {
        return (this.f25610a & i) == i;
    }

    /* renamed from: a */
    private boolean m4785a(Attributes attributes) {
        boolean parseBoolean = Boolean.parseBoolean(attributes.getValue("Support-Hot"));
        if (parseBoolean) {
            String value = attributes.getValue("System-Reference");
            if (!TextUtils.isEmpty(value)) {
                C6407e.m4620a("PatchManager", "checkSupportHotfix", "systemReferences", value);
                JSONArray jSONArray = new JSONArray(value);
                ClassLoader classLoader = getClass().getClassLoader();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String str = (String) jSONArray.get(i);
                    try {
                    } catch (ClassNotFoundException e) {
                        C6407e.m4621a("PatchManager", "checkSupportHotfix", e, new Object[0]);
                    }
                    if ((classLoader.loadClass(str).getModifiers() & 1) == 0) {
                        C6407e.m4614c("PatchManager", "checkSupportHotfix", "systemClzName", str, "not public");
                        return false;
                    }
                    continue;
                }
            }
        }
        return parseBoolean;
    }

    /* renamed from: g */
    private void m4773g() {
        int i = this.f25610a | 2;
        this.f25610a = i;
        C6413j.m4592b(C6387b.f25671b, "SP_SOPHIX_DIR_STATE", i);
    }

    /* renamed from: h */
    private boolean m4772h() {
        if (!C6413j.m4594a(C6387b.f25671b, "happ_version", "NO_FOUND_SOPHIX_APP_VERSION").equals(this.f25615f)) {
            if (!this.f25619j) {
                C6407e.m4615b("PatchManager", "checkAppUpdatedForContinue", "app is updated");
                return false;
            }
            C6407e.m4613d("PatchManager", "checkAppUpdatedForContinue", "app is updated. clean old patch.");
            m4780b(false);
        }
        return true;
    }

    /* renamed from: i */
    private boolean m4771i() {
        String m4594a = C6413j.m4594a(C6387b.f25671b, "sophix_system_fingerprint", "INVALID_SYSTEM_FINGERPRINT");
        if (!m4594a.equals("INVALID_SYSTEM_FINGERPRINT") && !m4594a.equals(Build.FINGERPRINT)) {
            if (!this.f25619j) {
                C6407e.m4615b("PatchManager", "checkSystemOTAHappenedForContinue", "OTA happened");
                return false;
            }
            C6407e.m4613d("PatchManager", "checkSystemOTAHappenedForContinue", "OTA happened, so clear odex files");
            C6405c.m4631a(this.f25611b, new File[]{m4798a()});
        }
        return true;
    }

    /* renamed from: j */
    private void m4770j() {
        if (!this.f25619j) {
            C6407e.m4620a("PatchManager", "prepareCrashHandler", "skip");
            return;
        }
        C6413j.m4592b(C6387b.f25671b, "happ_crash_num", C6413j.m4595a(C6387b.f25671b, "happ_crash_num", 0) + 1);
        C6364a.m4801a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m4769k() {
        if (!C6364a.m4802a() || C6364a.m4800b()) {
            return;
        }
        C6364a.m4801a(false);
        C6413j.m4596a(C6387b.f25671b, "happ_crash_num");
        C6407e.m4615b("PatchManager", "clearCrashHandler", "clear crash flag");
    }

    /* renamed from: l */
    private void m4768l() {
        if (C6413j.m4593a((Context) C6387b.f25671b, "happ_ishotfix", false)) {
            C6407e.m4615b("PatchManager", "clearPreVerified", "skip clear at hot");
            return;
        }
        m4791a(getClass());
        for (Class cls : C6382b.m4741a()) {
            m4791a(cls);
        }
    }

    /* renamed from: m */
    private void m4767m() {
        try {
            Class cls = C6411h.f25732a;
            C6411h.m4608a(cls, "mOuterContext").set(C6387b.f25671b.getBaseContext(), this.f25618i);
            Object obj = C6411h.m4608a(cls, "mPackageInfo").get(C6387b.f25671b.getBaseContext());
            C6411h.m4608a(obj.getClass(), "mApplication").set(obj, this.f25618i);
            Object obj2 = C6411h.m4608a(obj.getClass(), "mActivityThread").get(obj);
            C6411h.m4608a(obj2.getClass(), "mInitialApplication").set(obj2, this.f25618i);
            List list = (List) C6411h.m4608a(obj2.getClass(), "mAllApplications").get(obj2);
            for (int i = 0; i < list.size(); i++) {
                list.set(i, this.f25618i);
            }
            C6407e.m4615b("PatchManager", "replaceRealApplication finish", new Object[0]);
        } catch (Exception e) {
            m4786a("replaceRealApplication fail", e);
        }
    }

    /* renamed from: n */
    private void m4766n() {
        Class<?> loadClass;
        try {
            String name = C6387b.f25671b.getClass().getName();
            try {
                ClassLoader classLoader = C6387b.f25671b.getClassLoader();
                loadClass = classLoader.loadClass(name + "$RealApplicationStub");
            } catch (Exception unused) {
                ClassLoader classLoader2 = C6387b.f25671b.getClassLoader();
                loadClass = classLoader2.loadClass(name.replace("_modified_name", "") + "$RealApplicationStub");
            }
            Application application = (Application) ((SophixEntry) loadClass.getAnnotation(SophixEntry.class)).value().newInstance();
            C6411h.m4607a(Application.class, "attach", Context.class).invoke(application, C6387b.f25671b.getBaseContext());
            this.f25618i = application;
            C6407e.m4615b("PatchManager", "callRealAppAttach", "finish call real App.attach, app", application.getClass().getName());
        } catch (Exception e) {
            m4786a("callRealAppAttach", e);
        }
    }

    /* renamed from: o */
    private void m4765o() {
        try {
            Class cls = C6411h.f25733b;
            Object obj = C6411h.m4608a(cls, "mBoundApplication").get(C6411h.m4607a(cls, "currentActivityThread", new Class[0]).invoke(null, new Object[0]));
            List list = (List) C6411h.m4608a(obj.getClass(), "providers").get(obj);
            if (list == null) {
                return;
            }
            this.f25624o.addAll(list);
            list.clear();
        } catch (Exception e) {
            m4786a("removeProvidersTemporarily", e);
        }
    }

    /* renamed from: p */
    private void m4764p() {
        try {
            Class cls = C6411h.f25733b;
            Object invoke = C6411h.m4607a(cls, "currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Object obj = C6411h.m4608a(cls, "mBoundApplication").get(C6411h.m4607a(cls, "currentActivityThread", new Class[0]).invoke(null, new Object[0]));
            List list = (List) C6411h.m4608a(obj.getClass(), "providers").get(obj);
            if (list == null) {
                return;
            }
            list.addAll(this.f25624o);
            this.f25624o.clear();
            C6411h.m4607a(cls, "installContentProviders", Context.class, List.class).invoke(invoke, this.f25618i, list);
        } catch (Exception e) {
            m4786a("installProviders", e);
        }
    }

    /* renamed from: a */
    public File m4798a() {
        File[] listFiles = this.f25611b.listFiles(new FileFilter() { // from class: com.taobao.sophix.a.c.1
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
    public void m4795a(AbstractC6390a abstractC6390a) {
        C6391b.m4688a(abstractC6390a);
    }

    /* renamed from: a */
    public void m4791a(Class cls) {
        C6382b.m4738a(cls);
    }

    /* renamed from: a */
    public void m4790a(String str) {
        File m4632a;
        File file = new File(str);
        this.f25610a = C6413j.m4595a(C6387b.f25671b, "SP_SOPHIX_DIR_STATE", 0);
        boolean m4609a = C6410g.m4609a(C6387b.f25671b);
        if (m4609a && m4797a(2)) {
            int i = (~this.f25610a) & 3;
            this.f25610a = i;
            C6413j.m4592b(C6387b.f25671b, "SP_SOPHIX_DIR_STATE", i);
        }
        if (m4797a(1)) {
            this.f25611b = C6405c.m4632a(file, "patch_");
            this.f25612c = C6405c.m4632a(file, "libs_");
            this.f25613d = C6405c.m4632a(file, "patch");
            m4632a = C6405c.m4632a(file, "libs");
        } else {
            this.f25611b = C6405c.m4632a(file, "patch");
            this.f25612c = C6405c.m4632a(file, "libs");
            this.f25613d = C6405c.m4632a(file, "patch_");
            m4632a = C6405c.m4632a(file, "libs_");
        }
        this.f25614e = m4632a;
        C6407e.m4615b("PatchManager", "initPatchDir", "patchDir", this.f25611b.getName(), "nativeLibDir", this.f25612c.getName());
        C6387b.f25673d = this.f25611b;
        C6387b.f25674e = this.f25612c;
        if (m4609a) {
            C6405c.m4634a(this.f25613d);
            C6405c.m4634a(this.f25614e);
        }
    }

    /* renamed from: a */
    public void m4789a(String str, int i) {
        C6414k.m4588a(str, i);
    }

    /* renamed from: a */
    public synchronized void m4788a(String str, PatchLoadStatusListener patchLoadStatusListener) {
        if (!TextUtils.isEmpty(str)) {
            if (C6387b.f25671b == null) {
                throw new RuntimeException("app is null");
            }
            if (!this.f25621l.get()) {
                C6407e.m4614c("PatchManager", "init", "appVersion", str);
                if (C6387b.f25671b instanceof SophixApplication) {
                    C6387b.f25675f = true;
                } else if (Build.VERSION.SDK_INT >= 28) {
                    C6407e.m4613d("PatchManager", "should use stable initialize when android version >= 9.0.", new Object[0]);
                    return;
                }
                this.f25615f = str;
                this.f25619j = C6410g.m4609a(C6387b.f25671b);
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    C6407e.m4613d("PatchManager", "init recommend to best call in main thread", new Object[0]);
                }
                if (!m4772h() || !m4771i()) {
                    C6407e.m4613d("PatchManager", "patch is not the newest, skip loading in sub-process", new Object[0]);
                } else {
                    m4794a(patchLoadStatusListener);
                }
                if (C6387b.f25675f) {
                    m4765o();
                    m4766n();
                }
                this.f25621l.set(true);
            }
            return;
        }
        throw new RuntimeException("app version is null");
    }

    /* renamed from: a */
    public synchronized void m4787a(String str, PatchLoadStatusListener patchLoadStatusListener, C6392c c6392c) {
        ZipFile zipFile;
        File file;
        Attributes m4793a;
        String value;
        boolean z;
        boolean z2;
        boolean z3;
        C6407e.m4620a("PatchManager", "addPatch", "src patch", str);
        if (!this.f25621l.get()) {
            C6407e.m4612e("PatchManager", "addPatch", "did not init before!!");
            return;
        }
        File file2 = null;
        try {
            file = new File(str);
        } catch (C6365b e) {
            e = e;
            zipFile = null;
        } catch (Throwable th) {
            th = th;
            zipFile = null;
        }
        if (TextUtils.isEmpty(str) || !file.exists() || !file.isFile() || !file.getName().endsWith(".jar")) {
            throw new C6365b(20, "patch is illegal");
        }
        if (!C6414k.m4589a()) {
            throw new C6365b(4, "device is not support");
        }
        boolean z4 = m4798a() != null;
        File file3 = z4 ? this.f25613d : this.f25611b;
        C6405c.m4634a(file3);
        File file4 = new File(file3, file.getName());
        try {
            try {
                C6405c.m4633a(file, file4);
                C6407e.m4620a("PatchManager", "addPatch", "dest patch", file4.getName());
                C6387b.m4706a(c6392c.f25685d);
                if (!TextUtils.isEmpty(this.f25616g)) {
                    C6407e.m4615b("PatchManager", "addPatch", "aes key is set, do decrypt...");
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!C6403a.m4644a(file4.getAbsolutePath(), this.f25616g) || !file4.exists()) {
                        throw new C6365b(72, "aes decrypt fail");
                    }
                    C6407e.m4620a("PatchManager", "addPatch", "finish local aes decrypt patch(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                }
                m4793a = m4793a(file4);
                value = m4793a.getValue("Modified-So");
                zipFile = new ZipFile(file4);
            } catch (IOException e2) {
                throw new C6365b(74, e2);
            }
        } catch (C6365b e3) {
            e = e3;
            zipFile = null;
        } catch (Throwable th2) {
            th = th2;
            zipFile = null;
        }
        try {
            if (!TextUtils.isEmpty(value)) {
                long currentTimeMillis2 = System.currentTimeMillis();
                C6407e.m4620a("PatchManager", "addPatch", "start unzip lib file");
                new C6388c().m4698a(value, zipFile, z4 ? this.f25614e : this.f25612c);
                C6407e.m4620a("PatchManager", "addPatch", "finish unzip lib file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis2));
                z = true;
            } else {
                z = false;
            }
            if (z4) {
                m4773g();
            }
            z2 = m4785a(m4793a) && !this.f25623n && C6386b.m4709a();
        } catch (C6365b e4) {
            e = e4;
            file2 = file4;
            if (file2 != null) {
                file2.delete();
            }
            c6392c.m4686a();
            c6392c.f25684c = "201";
            c6392c.f25690i = e.m4799a();
            C6391b.m4687a(c6392c);
            C6407e.m4616b("PatchManager", "addPatch fail", e, "code", Integer.valueOf(e.m4799a()), "msg", e.getMessage());
            patchLoadStatusListener.onLoad(0, e.m4799a(), e.getMessage(), c6392c.f25685d);
            C6405c.m4629a(zipFile);
        } catch (Throwable th3) {
            th = th3;
            file2 = file4;
            if (file2 != null) {
                file2.delete();
            }
            c6392c.m4686a();
            c6392c.f25684c = "201";
            c6392c.f25690i = 71;
            C6391b.m4687a(c6392c);
            C6407e.m4616b("PatchManager", "addPatch fail", th, new Object[0]);
            patchLoadStatusListener.onLoad(0, 71, th.getMessage(), c6392c.f25685d);
            C6405c.m4629a(zipFile);
        }
        if (!this.f25622m && z4 && z2) {
            C6407e.m4613d("PatchManager", "addPatch is hotfix patch, but app exist old patch, please relaunch app", new Object[0]);
            patchLoadStatusListener.onLoad(0, 12, "relaunch app", c6392c.f25685d);
            C6405c.m4629a(zipFile);
            return;
        }
        boolean z5 = zipFile.getEntry("classes.dex") != null;
        if (!Boolean.valueOf(m4793a.getValue("Has-Res")).booleanValue() && zipFile.getEntry("resources.arsc") == null && zipFile.getEntry("assets") == null) {
            z3 = false;
            if (!z5 || (!z && (!z3 || !z4))) {
                m4792a(file4, patchLoadStatusListener, c6392c);
                C6405c.m4629a(zipFile);
            }
            C6407e.m4613d("PatchManager", "addPatch only need to patch so lib, please relaunch app", new Object[0]);
            patchLoadStatusListener.onLoad(0, 12, "relaunch app", c6392c.f25685d);
            C6405c.m4629a(zipFile);
            return;
        }
        z3 = true;
        if (!z5) {
        }
        m4792a(file4, patchLoadStatusListener, c6392c);
        C6405c.m4629a(zipFile);
    }

    /* renamed from: a */
    public void m4784a(boolean z) {
        this.f25617h = z;
    }

    /* renamed from: b */
    public void m4783b() {
        if (!C6387b.f25675f) {
            C6407e.m4613d("PatchManager", "do not call real App.onCreate", new Object[0]);
        } else if (this.f25618i == null) {
            C6407e.m4613d("PatchManager", "real application is null, fail to call onCreate", new Object[0]);
        } else {
            m4767m();
            m4764p();
            this.f25618i.onCreate();
        }
    }

    /* renamed from: b */
    public void m4782b(Class cls) {
        C6382b.m4730b(cls);
    }

    /* renamed from: b */
    public void m4781b(String str) {
        this.f25616g = str;
    }

    /* renamed from: b */
    public synchronized void m4780b(boolean z) {
        C6407e.m4613d("PatchManager", "cleanPatches", "positive", Boolean.valueOf(z));
        if (m4798a() != null) {
            C6392c c6392c = new C6392c(4);
            c6392c.f25685d = C6387b.f25670a;
            c6392c.f25684c = z ? "300" : "301";
            C6391b.m4687a(c6392c);
        }
        C6405c.m4634a(this.f25611b);
        C6405c.m4634a(this.f25612c);
        boolean m4593a = C6413j.m4593a((Context) C6387b.f25671b, "happ_ishotfix", false);
        String m4594a = C6413j.m4594a(C6387b.f25671b, "SP_SOPHIX_DEVICE_ID", (String) null);
        C6413j.m4597a(C6387b.f25671b);
        C6387b.m4706a(C6387b.f25670a);
        C6413j.m4591b(C6387b.f25671b, "happ_version", this.f25615f);
        C6413j.m4591b(C6387b.f25671b, "SP_SOPHIX_DEVICE_ID", m4594a);
        C6413j.m4590b(C6387b.f25671b, "happ_ishotfix", m4593a);
        C6407e.m4613d("PatchManager", "cleanPatches", "finish clean");
    }

    /* renamed from: c */
    public void m4778c(boolean z) {
        this.f25622m = z;
    }

    /* renamed from: c */
    public boolean m4779c() {
        return this.f25617h;
    }

    /* renamed from: d */
    public Object m4777d() {
        return this.f25620k;
    }

    /* renamed from: d */
    public void m4776d(boolean z) {
        this.f25623n = z;
    }

    /* renamed from: e */
    public void m4775e() {
        C6407e.m4613d("PatchManager", "killProcessSafely", new Object[0]);
        Process.killProcess(Process.myPid());
    }

    /* renamed from: f */
    public void m4774f() {
        C6404b.m4640a();
    }
}
