package com.taobao.sophix.p370a;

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
import com.taobao.sophix.p371b.C6352a;
import com.taobao.sophix.p371b.C6360b;
import com.taobao.sophix.p371b.C6361c;
import com.taobao.sophix.p371b.C6362d;
import com.taobao.sophix.p371b.p372a.p373a.C6355b;
import com.taobao.sophix.p371b.p372a.p374b.C6359b;
import com.taobao.sophix.p375c.AbstractC6363a;
import com.taobao.sophix.p375c.C6364b;
import com.taobao.sophix.p375c.C6365c;
import com.taobao.sophix.p380e.C6376a;
import com.taobao.sophix.p380e.C6377b;
import com.taobao.sophix.p380e.C6378c;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6383g;
import com.taobao.sophix.p380e.C6384h;
import com.taobao.sophix.p380e.C6385i;
import com.taobao.sophix.p380e.C6386j;
import com.taobao.sophix.p380e.C6387k;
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
public class C6339c {

    /* renamed from: a */
    private int f23453a;

    /* renamed from: b */
    private File f23454b;

    /* renamed from: c */
    private File f23455c;

    /* renamed from: d */
    private File f23456d;

    /* renamed from: e */
    private File f23457e;

    /* renamed from: f */
    private String f23458f;

    /* renamed from: g */
    private String f23459g;

    /* renamed from: h */
    private boolean f23460h;

    /* renamed from: i */
    private Application f23461i;

    /* renamed from: j */
    private boolean f23462j;

    /* renamed from: k */
    private volatile C6342d f23463k;

    /* renamed from: l */
    private AtomicBoolean f23464l = new AtomicBoolean(false);

    /* renamed from: m */
    private boolean f23465m = false;

    /* renamed from: n */
    private boolean f23466n = false;

    /* renamed from: o */
    private List f23467o = new ArrayList();

    /* renamed from: a */
    private Attributes m27293a(File file) {
        try {
            try {
                JarFile jarFile = new JarFile(file);
                try {
                    InputStream inputStream = jarFile.getInputStream(jarFile.getJarEntry("META-INF/SOPHIX.MF"));
                    Attributes mainAttributes = new Manifest(inputStream).getMainAttributes();
                    String value = mainAttributes.getValue("Sophix-Version");
                    if (!TextUtils.isEmpty(value) && "2.0".equals(value)) {
                        C6378c.m27470a(inputStream);
                        C6378c.m27475a((ZipFile) jarFile);
                        return mainAttributes;
                    }
                    throw new C6338b(76, "require version:2.0 but patch version:" + value);
                } catch (IOException e) {
                    e = e;
                    throw new C6338b(73, e);
                }
            } catch (Throwable th) {
                th = th;
                C6378c.m27470a((Closeable) null);
                C6378c.m27475a((ZipFile) null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            C6378c.m27470a((Closeable) null);
            C6378c.m27475a((ZipFile) null);
            throw th;
        }
    }

    /* renamed from: a */
    private void m27295a(PatchLoadStatusListener patchLoadStatusListener) {
        if (this.f23462j) {
            if (C6386j.m27507a(C6360b.f23514b, "happ_crash_num", 0) >= 5) {
                C6380e.m27491d("PatchManager", "handleLocalPatch", "continuous crash happened too mush, so cleaning patch by force");
                mo23287b(false);
            }
            if (C6386j.m27511a((Context) C6360b.f23514b, "hpatch_clear", false)) {
                C6380e.m27491d("PatchManager", "handleLocalPatch", "force cleaning patch as server require clear");
                mo23287b(true);
            }
        }
        File mo23276a = mo23276a();
        if (mo23276a != null) {
            C6365c c6365c = new C6365c(3);
            c6365c.f23528d = C6360b.f23513a;
            C6360b.f23515c = mo23276a;
            m27296a(mo23276a, patchLoadStatusListener, c6365c);
        } else {
            C6380e.m27491d("PatchManager", "handleLocalPatch", "no any patch exists");
        }
        if (this.f23462j) {
            new Handler().postDelayed(new Runnable() { // from class: com.taobao.sophix.a.c.2
                @Override // java.lang.Runnable
                public void run() {
                    C6339c.this.m27304k();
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
    private synchronized void m27296a(File file, PatchLoadStatusListener patchLoadStatusListener, C6365c c6365c) {
        ZipFile zipFile;
        ZipFile zipFile2;
        Attributes m27293a;
        String value;
        boolean z;
        boolean z2;
        boolean z3;
        boolean mo23329a;
        boolean z4;
        C6380e.m27488b("PatchManager", "loadPatch", "patchFile", file.getName());
        ZipFile zipFile3 = null;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f23460h) {
                C6380e.m27491d("PatchManager", "loadPatch", "skip verifyPatchLegal in debug mode");
            } else if (!C6385i.m27503a(file)) {
                throw new C6338b(75, "patch signInfo not match to apk");
            }
            try {
                zipFile = new ZipFile(file);
                try {
                    m27293a = m27293a(file);
                    value = m27293a.getValue("Modified-So");
                } catch (C6338b e) {
                    e = e;
                    zipFile2 = zipFile;
                } catch (Throwable th) {
                    th = th;
                    zipFile2 = zipFile;
                }
            } catch (IOException e2) {
                throw new C6338b(77, e2);
            }
        } catch (C6338b e3) {
            e = e3;
        } catch (Throwable th2) {
            th = th2;
        }
        if (!Boolean.valueOf(m27293a.getValue("Has-Res")).booleanValue()) {
            try {
            } catch (C6338b e4) {
                e = e4;
                zipFile3 = zipFile;
                c6365c.mo23331a();
                c6365c.f23527c = "201";
                c6365c.f23533i = e.mo23275a();
                C6364b.m27410a(c6365c);
                C6380e.m27487b("PatchManager", "loadPatch fail", e, "code", Integer.valueOf(e.mo23275a()), "msg", e.getMessage());
                patchLoadStatusListener.onLoad(0, e.mo23275a(), e.getMessage(), c6365c.f23528d);
                C6378c.m27475a(zipFile3);
            } catch (Throwable th3) {
                th = th3;
                zipFile3 = zipFile;
                c6365c.mo23331a();
                c6365c.f23527c = "201";
                c6365c.f23533i = 71;
                C6364b.m27410a(c6365c);
                C6380e.m27487b("PatchManager", "loadPatch fail", th, new Object[0]);
                patchLoadStatusListener.onLoad(0, 71, th.getMessage(), c6365c.f23528d);
                C6378c.m27475a(zipFile3);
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
                c6365c.f23530f = i;
                boolean z5 = !m27299a(m27293a) && !this.f23466n && C6359b.m27387a();
                c6365c.f23532h = !z5 ? 1 : 0;
                m27303j();
                if (zipFile.getEntry("classes.dex") == null) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    C6380e.m27490c("PatchManager", "loadPatch", "start patch dex file");
                    z2 = new C6352a().mo23312a(file, z5, patchLoadStatusListener, c6365c);
                    if (z2) {
                        C6380e.m27490c("PatchManager", "loadPatch", "finish patch dex file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis2));
                        m27305l();
                    } else {
                        C6380e.m27490c("PatchManager", "loadPatch", "wait preload dex file complete");
                        if (C6383g.m27495a(C6360b.f23514b)) {
                            m27304k();
                        }
                    }
                    z3 = false;
                } else {
                    C6380e.m27491d("PatchManager", "loadPatch", "no dex file found");
                    z2 = false;
                    z3 = true;
                }
                if ((!z2 || z3) && z) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    zipFile2 = zipFile;
                    C6380e.m27490c("PatchManager", "loadPatch", "start patch res file");
                    mo23329a = new C6362d().mo23329a(file);
                    C6380e.m27490c("PatchManager", "loadPatch", "finish patch res file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis3));
                } else {
                    zipFile2 = zipFile;
                    mo23329a = false;
                }
                if (!z2) {
                    if (!TextUtils.isEmpty(value)) {
                        long currentTimeMillis4 = System.currentTimeMillis();
                        C6380e.m27490c("PatchManager", "loadPatch", "start patch lib file");
                        z4 = new C6361c().mo23328a(value, this.f23455c);
                        C6380e.m27490c("PatchManager", "loadPatch", "finish patch lib file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis4));
                    } else {
                        z4 = false;
                    }
                    if (Build.VERSION.SDK_INT >= 18) {
                        C6361c.m27394a();
                    }
                } else {
                    z4 = false;
                }
                if (!z2 && !mo23329a && !z4) {
                    if (z3) {
                        C6380e.m27490c("PatchManager", "loadPatch fail", "invalid patch");
                        patchLoadStatusListener.onLoad(0, 20, "did not load anything", c6365c.f23528d);
                    }
                    C6378c.m27475a(zipFile2);
                }
                if (this.f23463k == null) {
                    this.f23463k = new C6342d(z2, mo23329a, z4, z5);
                }
                c6365c.mo23331a();
                c6365c.f23529e = System.currentTimeMillis() - currentTimeMillis;
                c6365c.f23527c = "200";
                C6364b.m27410a(c6365c);
                C6380e.m27490c("PatchManager", "loadPatch success", "hasDexPatched", Boolean.valueOf(z2), "hasResPatched", Boolean.valueOf(mo23329a), "hasSOPatched", Boolean.valueOf(z4));
                patchLoadStatusListener.onLoad(0, 1, "load success", c6365c.f23528d);
                C6378c.m27475a(zipFile2);
            }
        }
        z = true;
        if (zipFile.getEntry("classes.dex") == null) {
        }
        if (z) {
        }
        if (!TextUtils.isEmpty(value)) {
        }
        c6365c.f23530f = i;
        if (!m27299a(m27293a)) {
        }
        c6365c.f23532h = !z5 ? 1 : 0;
        m27303j();
        if (zipFile.getEntry("classes.dex") == null) {
        }
        if (!z2) {
        }
        long currentTimeMillis32 = System.currentTimeMillis();
        zipFile2 = zipFile;
        C6380e.m27490c("PatchManager", "loadPatch", "start patch res file");
        mo23329a = new C6362d().mo23329a(file);
        C6380e.m27490c("PatchManager", "loadPatch", "finish patch res file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis32));
        if (!z2) {
        }
        if (!z2) {
            if (z3) {
            }
            C6378c.m27475a(zipFile2);
        }
        if (this.f23463k == null) {
        }
        c6365c.mo23331a();
        c6365c.f23529e = System.currentTimeMillis() - currentTimeMillis;
        c6365c.f23527c = "200";
        C6364b.m27410a(c6365c);
        C6380e.m27490c("PatchManager", "loadPatch success", "hasDexPatched", Boolean.valueOf(z2), "hasResPatched", Boolean.valueOf(mo23329a), "hasSOPatched", Boolean.valueOf(z4));
        patchLoadStatusListener.onLoad(0, 1, "load success", c6365c.f23528d);
        C6378c.m27475a(zipFile2);
    }

    /* renamed from: a */
    private void m27297a(String str, Throwable th) {
        throw new RuntimeException("abandon initialization: " + str, th);
    }

    /* renamed from: a */
    private boolean m27298a(int i) {
        return (this.f23453a & i) == i;
    }

    /* renamed from: a */
    private boolean m27299a(Attributes attributes) {
        boolean parseBoolean = Boolean.parseBoolean(attributes.getValue("Support-Hot"));
        if (parseBoolean) {
            String value = attributes.getValue("System-Reference");
            if (!TextUtils.isEmpty(value)) {
                C6380e.m27481a("PatchManager", "checkSupportHotfix", "systemReferences", value);
                JSONArray jSONArray = new JSONArray(value);
                ClassLoader classLoader = getClass().getClassLoader();
                for (int i = 0; i < jSONArray.length(); i++) {
                    String str = (String) jSONArray.get(i);
                    try {
                    } catch (ClassNotFoundException e) {
                        C6380e.m27480a("PatchManager", "checkSupportHotfix", e, new Object[0]);
                    }
                    if ((classLoader.loadClass(str).getModifiers() & 1) == 0) {
                        C6380e.m27490c("PatchManager", "checkSupportHotfix", "systemClzName", str, "not public");
                        return false;
                    }
                    continue;
                }
            }
        }
        return parseBoolean;
    }

    /* renamed from: g */
    private void m27300g() {
        int i = this.f23453a | 2;
        this.f23453a = i;
        C6386j.m27512b(C6360b.f23514b, "SP_SOPHIX_DIR_STATE", i);
    }

    /* renamed from: h */
    private boolean m27301h() {
        if (!C6386j.m27508a(C6360b.f23514b, "happ_version", "NO_FOUND_SOPHIX_APP_VERSION").equals(this.f23458f)) {
            if (!this.f23462j) {
                C6380e.m27488b("PatchManager", "checkAppUpdatedForContinue", "app is updated");
                return false;
            }
            C6380e.m27491d("PatchManager", "checkAppUpdatedForContinue", "app is updated. clean old patch.");
            mo23287b(false);
        }
        return true;
    }

    /* renamed from: i */
    private boolean m27302i() {
        String m27508a = C6386j.m27508a(C6360b.f23514b, "sophix_system_fingerprint", "INVALID_SYSTEM_FINGERPRINT");
        if (!m27508a.equals("INVALID_SYSTEM_FINGERPRINT") && !m27508a.equals(Build.FINGERPRINT)) {
            if (!this.f23462j) {
                C6380e.m27488b("PatchManager", "checkSystemOTAHappenedForContinue", "OTA happened");
                return false;
            }
            C6380e.m27491d("PatchManager", "checkSystemOTAHappenedForContinue", "OTA happened, so clear odex files");
            C6378c.m27473a(this.f23454b, new File[]{mo23276a()});
        }
        return true;
    }

    /* renamed from: j */
    private void m27303j() {
        if (!this.f23462j) {
            C6380e.m27481a("PatchManager", "prepareCrashHandler", "skip");
            return;
        }
        C6386j.m27512b(C6360b.f23514b, "happ_crash_num", C6386j.m27507a(C6360b.f23514b, "happ_crash_num", 0) + 1);
        C6337a.m27289a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m27304k() {
        if (!C6337a.m27290a() || C6337a.m27291b()) {
            return;
        }
        C6337a.m27289a(false);
        C6386j.m27510a(C6360b.f23514b, "happ_crash_num");
        C6380e.m27488b("PatchManager", "clearCrashHandler", "clear crash flag");
    }

    /* renamed from: l */
    private void m27305l() {
        if (C6386j.m27511a((Context) C6360b.f23514b, "happ_ishotfix", false)) {
            C6380e.m27488b("PatchManager", "clearPreVerified", "skip clear at hot");
            return;
        }
        mo23278a(getClass());
        for (Class cls : C6355b.m27356a()) {
            mo23278a(cls);
        }
    }

    /* renamed from: m */
    private void m27306m() {
        try {
            Class cls = C6384h.f23575a;
            C6384h.m27498a(cls, "mOuterContext").set(C6360b.f23514b.getBaseContext(), this.f23461i);
            Object obj = C6384h.m27498a(cls, "mPackageInfo").get(C6360b.f23514b.getBaseContext());
            C6384h.m27498a(obj.getClass(), "mApplication").set(obj, this.f23461i);
            Object obj2 = C6384h.m27498a(obj.getClass(), "mActivityThread").get(obj);
            C6384h.m27498a(obj2.getClass(), "mInitialApplication").set(obj2, this.f23461i);
            List list = (List) C6384h.m27498a(obj2.getClass(), "mAllApplications").get(obj2);
            for (int i = 0; i < list.size(); i++) {
                list.set(i, this.f23461i);
            }
            C6380e.m27488b("PatchManager", "replaceRealApplication finish", new Object[0]);
        } catch (Exception e) {
            m27297a("replaceRealApplication fail", e);
        }
    }

    /* renamed from: n */
    private void m27307n() {
        Class<?> loadClass;
        try {
            String name = C6360b.f23514b.getClass().getName();
            try {
                ClassLoader classLoader = C6360b.f23514b.getClassLoader();
                loadClass = classLoader.loadClass(name + "$RealApplicationStub");
            } catch (Exception unused) {
                ClassLoader classLoader2 = C6360b.f23514b.getClassLoader();
                loadClass = classLoader2.loadClass(name.replace("_modified_name", "") + "$RealApplicationStub");
            }
            Application application = (Application) ((SophixEntry) loadClass.getAnnotation(SophixEntry.class)).value().newInstance();
            C6384h.m27499a(Application.class, "attach", Context.class).invoke(application, C6360b.f23514b.getBaseContext());
            this.f23461i = application;
            C6380e.m27488b("PatchManager", "callRealAppAttach", "finish call real App.attach, app", application.getClass().getName());
        } catch (Exception e) {
            m27297a("callRealAppAttach", e);
        }
    }

    /* renamed from: o */
    private void m27308o() {
        try {
            Class cls = C6384h.f23576b;
            Object obj = C6384h.m27498a(cls, "mBoundApplication").get(C6384h.m27499a(cls, "currentActivityThread", new Class[0]).invoke(null, new Object[0]));
            List list = (List) C6384h.m27498a(obj.getClass(), "providers").get(obj);
            if (list == null) {
                return;
            }
            this.f23467o.addAll(list);
            list.clear();
        } catch (Exception e) {
            m27297a("removeProvidersTemporarily", e);
        }
    }

    /* renamed from: p */
    private void m27309p() {
        try {
            Class cls = C6384h.f23576b;
            Object invoke = C6384h.m27499a(cls, "currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Object obj = C6384h.m27498a(cls, "mBoundApplication").get(C6384h.m27499a(cls, "currentActivityThread", new Class[0]).invoke(null, new Object[0]));
            List list = (List) C6384h.m27498a(obj.getClass(), "providers").get(obj);
            if (list == null) {
                return;
            }
            list.addAll(this.f23467o);
            this.f23467o.clear();
            C6384h.m27499a(cls, "installContentProviders", Context.class, List.class).invoke(invoke, this.f23461i, list);
        } catch (Exception e) {
            m27297a("installProviders", e);
        }
    }

    /* renamed from: a */
    public File mo23276a() {
        File[] listFiles = this.f23454b.listFiles(new FileFilter() { // from class: com.taobao.sophix.a.c.1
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
    public void mo23277a(AbstractC6363a abstractC6363a) {
        C6364b.m27409a(abstractC6363a);
    }

    /* renamed from: a */
    public void mo23278a(Class cls) {
        C6355b.m27358a(cls);
    }

    /* renamed from: a */
    public void mo23279a(String str) {
        File m27469a;
        File file = new File(str);
        this.f23453a = C6386j.m27507a(C6360b.f23514b, "SP_SOPHIX_DIR_STATE", 0);
        boolean m27495a = C6383g.m27495a(C6360b.f23514b);
        if (m27495a && m27298a(2)) {
            int i = (~this.f23453a) & 3;
            this.f23453a = i;
            C6386j.m27512b(C6360b.f23514b, "SP_SOPHIX_DIR_STATE", i);
        }
        if (m27298a(1)) {
            this.f23454b = C6378c.m27469a(file, "patch_");
            this.f23455c = C6378c.m27469a(file, "libs_");
            this.f23456d = C6378c.m27469a(file, "patch");
            m27469a = C6378c.m27469a(file, "libs");
        } else {
            this.f23454b = C6378c.m27469a(file, "patch");
            this.f23455c = C6378c.m27469a(file, "libs");
            this.f23456d = C6378c.m27469a(file, "patch_");
            m27469a = C6378c.m27469a(file, "libs_");
        }
        this.f23457e = m27469a;
        C6380e.m27488b("PatchManager", "initPatchDir", "patchDir", this.f23454b.getName(), "nativeLibDir", this.f23455c.getName());
        C6360b.f23516d = this.f23454b;
        C6360b.f23517e = this.f23455c;
        if (m27495a) {
            C6378c.m27471a(this.f23456d);
            C6378c.m27471a(this.f23457e);
        }
    }

    /* renamed from: a */
    public void mo23280a(String str, int i) {
        C6387k.m27515a(str, i);
    }

    /* renamed from: a */
    public synchronized void mo23281a(String str, PatchLoadStatusListener patchLoadStatusListener) {
        if (!TextUtils.isEmpty(str)) {
            if (C6360b.f23514b == null) {
                throw new RuntimeException("app is null");
            }
            if (!this.f23464l.get()) {
                C6380e.m27490c("PatchManager", "init", "appVersion", str);
                if (C6360b.f23514b instanceof SophixApplication) {
                    C6360b.f23518f = true;
                } else if (Build.VERSION.SDK_INT >= 28) {
                    C6380e.m27491d("PatchManager", "should use stable initialize when android version >= 9.0.", new Object[0]);
                    return;
                }
                this.f23458f = str;
                this.f23462j = C6383g.m27495a(C6360b.f23514b);
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    C6380e.m27491d("PatchManager", "init recommend to best call in main thread", new Object[0]);
                }
                if (!m27301h() || !m27302i()) {
                    C6380e.m27491d("PatchManager", "patch is not the newest, skip loading in sub-process", new Object[0]);
                } else {
                    m27295a(patchLoadStatusListener);
                }
                if (C6360b.f23518f) {
                    m27308o();
                    m27307n();
                }
                this.f23464l.set(true);
            }
            return;
        }
        throw new RuntimeException("app version is null");
    }

    /* renamed from: a */
    public synchronized void mo23282a(String str, PatchLoadStatusListener patchLoadStatusListener, C6365c c6365c) {
        ZipFile zipFile;
        File file;
        Attributes m27293a;
        String value;
        boolean z;
        boolean z2;
        boolean z3;
        C6380e.m27481a("PatchManager", "addPatch", "src patch", str);
        if (!this.f23464l.get()) {
            C6380e.m27492e("PatchManager", "addPatch", "did not init before!!");
            return;
        }
        File file2 = null;
        try {
            file = new File(str);
        } catch (C6338b e) {
            e = e;
            zipFile = null;
        } catch (Throwable th) {
            th = th;
            zipFile = null;
        }
        if (TextUtils.isEmpty(str) || !file.exists() || !file.isFile() || !file.getName().endsWith(".jar")) {
            throw new C6338b(20, "patch is illegal");
        }
        if (!C6387k.m27516a()) {
            throw new C6338b(4, "device is not support");
        }
        boolean z4 = mo23276a() != null;
        File file3 = z4 ? this.f23456d : this.f23454b;
        C6378c.m27471a(file3);
        File file4 = new File(file3, file.getName());
        try {
            try {
                C6378c.m27472a(file, file4);
                C6380e.m27481a("PatchManager", "addPatch", "dest patch", file4.getName());
                C6360b.m27390a(c6365c.f23528d);
                if (!TextUtils.isEmpty(this.f23459g)) {
                    C6380e.m27488b("PatchManager", "addPatch", "aes key is set, do decrypt...");
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!C6376a.m27460a(file4.getAbsolutePath(), this.f23459g) || !file4.exists()) {
                        throw new C6338b(72, "aes decrypt fail");
                    }
                    C6380e.m27481a("PatchManager", "addPatch", "finish local aes decrypt patch(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                }
                m27293a = m27293a(file4);
                value = m27293a.getValue("Modified-So");
                zipFile = new ZipFile(file4);
            } catch (IOException e2) {
                throw new C6338b(74, e2);
            }
        } catch (C6338b e3) {
            e = e3;
            zipFile = null;
        } catch (Throwable th2) {
            th = th2;
            zipFile = null;
        }
        try {
            if (!TextUtils.isEmpty(value)) {
                long currentTimeMillis2 = System.currentTimeMillis();
                C6380e.m27481a("PatchManager", "addPatch", "start unzip lib file");
                new C6361c().mo23327a(value, zipFile, z4 ? this.f23457e : this.f23455c);
                C6380e.m27481a("PatchManager", "addPatch", "finish unzip lib file(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis2));
                z = true;
            } else {
                z = false;
            }
            if (z4) {
                m27300g();
            }
            z2 = m27299a(m27293a) && !this.f23466n && C6359b.m27387a();
        } catch (C6338b e4) {
            e = e4;
            file2 = file4;
            if (file2 != null) {
                file2.delete();
            }
            c6365c.mo23331a();
            c6365c.f23527c = "201";
            c6365c.f23533i = e.mo23275a();
            C6364b.m27410a(c6365c);
            C6380e.m27487b("PatchManager", "addPatch fail", e, "code", Integer.valueOf(e.mo23275a()), "msg", e.getMessage());
            patchLoadStatusListener.onLoad(0, e.mo23275a(), e.getMessage(), c6365c.f23528d);
            C6378c.m27475a(zipFile);
        } catch (Throwable th3) {
            th = th3;
            file2 = file4;
            if (file2 != null) {
                file2.delete();
            }
            c6365c.mo23331a();
            c6365c.f23527c = "201";
            c6365c.f23533i = 71;
            C6364b.m27410a(c6365c);
            C6380e.m27487b("PatchManager", "addPatch fail", th, new Object[0]);
            patchLoadStatusListener.onLoad(0, 71, th.getMessage(), c6365c.f23528d);
            C6378c.m27475a(zipFile);
        }
        if (!this.f23465m && z4 && z2) {
            C6380e.m27491d("PatchManager", "addPatch is hotfix patch, but app exist old patch, please relaunch app", new Object[0]);
            patchLoadStatusListener.onLoad(0, 12, "relaunch app", c6365c.f23528d);
            C6378c.m27475a(zipFile);
            return;
        }
        boolean z5 = zipFile.getEntry("classes.dex") != null;
        if (!Boolean.valueOf(m27293a.getValue("Has-Res")).booleanValue() && zipFile.getEntry("resources.arsc") == null && zipFile.getEntry("assets") == null) {
            z3 = false;
            if (!z5 || (!z && (!z3 || !z4))) {
                m27296a(file4, patchLoadStatusListener, c6365c);
                C6378c.m27475a(zipFile);
            }
            C6380e.m27491d("PatchManager", "addPatch only need to patch so lib, please relaunch app", new Object[0]);
            patchLoadStatusListener.onLoad(0, 12, "relaunch app", c6365c.f23528d);
            C6378c.m27475a(zipFile);
            return;
        }
        z3 = true;
        if (!z5) {
        }
        m27296a(file4, patchLoadStatusListener, c6365c);
        C6378c.m27475a(zipFile);
    }

    /* renamed from: a */
    public void mo23283a(boolean z) {
        this.f23460h = z;
    }

    /* renamed from: b */
    public void mo23284b() {
        if (!C6360b.f23518f) {
            C6380e.m27491d("PatchManager", "do not call real App.onCreate", new Object[0]);
        } else if (this.f23461i == null) {
            C6380e.m27491d("PatchManager", "real application is null, fail to call onCreate", new Object[0]);
        } else {
            m27306m();
            m27309p();
            this.f23461i.onCreate();
        }
    }

    /* renamed from: b */
    public void mo23285b(Class cls) {
        C6355b.m27363b(cls);
    }

    /* renamed from: b */
    public void mo23286b(String str) {
        this.f23459g = str;
    }

    /* renamed from: b */
    public synchronized void mo23287b(boolean z) {
        C6380e.m27491d("PatchManager", "cleanPatches", "positive", Boolean.valueOf(z));
        if (mo23276a() != null) {
            C6365c c6365c = new C6365c(4);
            c6365c.f23528d = C6360b.f23513a;
            c6365c.f23527c = z ? "300" : "301";
            C6364b.m27410a(c6365c);
        }
        C6378c.m27471a(this.f23454b);
        C6378c.m27471a(this.f23455c);
        boolean m27511a = C6386j.m27511a((Context) C6360b.f23514b, "happ_ishotfix", false);
        String m27508a = C6386j.m27508a(C6360b.f23514b, "SP_SOPHIX_DEVICE_ID", (String) null);
        C6386j.m27509a(C6360b.f23514b);
        C6360b.m27390a(C6360b.f23513a);
        C6386j.m27513b(C6360b.f23514b, "happ_version", this.f23458f);
        C6386j.m27513b(C6360b.f23514b, "SP_SOPHIX_DEVICE_ID", m27508a);
        C6386j.m27514b(C6360b.f23514b, "happ_ishotfix", m27511a);
        C6380e.m27491d("PatchManager", "cleanPatches", "finish clean");
    }

    /* renamed from: c */
    public void mo23288c(boolean z) {
        this.f23465m = z;
    }

    /* renamed from: c */
    public boolean mo23289c() {
        return this.f23460h;
    }

    /* renamed from: d */
    public Object mo23290d() {
        return this.f23463k;
    }

    /* renamed from: d */
    public void mo23291d(boolean z) {
        this.f23466n = z;
    }

    /* renamed from: e */
    public void mo23292e() {
        C6380e.m27491d("PatchManager", "killProcessSafely", new Object[0]);
        Process.killProcess(Process.myPid());
    }

    /* renamed from: f */
    public void mo23293f() {
        C6377b.m27464a();
    }
}
