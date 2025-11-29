package com.umeng.analytics.filter;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes2.dex */
public class EventList extends KeyFilter implements FileLockCallback {

    /* renamed from: a */
    public String f34062a;

    /* renamed from: b */
    public String f34063b;

    /* renamed from: c */
    public String f34064c;

    /* renamed from: d */
    public Context f34065d;

    /* renamed from: e */
    public String f34066e;

    /* renamed from: f */
    public FileLockUtil f34067f = new FileLockUtil();

    public EventList(String str, String str2) {
        this.f34062a = str;
        this.f34063b = str;
        this.f34066e = str2;
    }

    /* renamed from: a */
    public void mo7360a() {
    }

    /* renamed from: a */
    public void mo7359a(boolean z) {
    }

    /* renamed from: a */
    public final boolean m7363a(Context context, File file) {
        Throwable th;
        String sb;
        if (file.exists() && TextUtils.isEmpty(this.f34064c)) {
            boolean z = null;
            try {
                try {
                    z = new BufferedReader(new FileReader(file));
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String readLine = z.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb2.append(readLine);
                    }
                    sb = sb2.toString();
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        UMCrashManager.m7016a(context, th);
                        if (z != null) {
                            z.close();
                        }
                        return false;
                    } finally {
                        if (z != null) {
                            try {
                                z.close();
                            } catch (Throwable th4) {
                                UMCrashManager.m7016a(context, th4);
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(sb)) {
                    String b = HelperUtils.m6636b(sb);
                    String a = UMEnvelopeBuild.m7100a(context, this.f34066e, "");
                    this.f34064c = sb;
                    mo7360a();
                    UMRTLog.m7104c("MobclickRT", "--->>> loadEventListFromFile: mEventList = " + this.f34064c);
                    if (!UMUtils.m6316i(context)) {
                        z = b.equalsIgnoreCase(a);
                        if (!z) {
                            return false;
                        }
                        this.f34064c = sb;
                        mo7360a();
                        try {
                            z.close();
                        } catch (Throwable th5) {
                            UMCrashManager.m7016a(context, th5);
                        }
                        return true;
                    } else if (b.equalsIgnoreCase(a)) {
                        this.f34064c = sb;
                        mo7359a(false);
                        try {
                            z.close();
                        } catch (Throwable th6) {
                            UMCrashManager.m7016a(context, th6);
                        }
                        return true;
                    } else {
                        mo7359a(true);
                        try {
                            z.close();
                        } catch (Throwable th7) {
                            UMCrashManager.m7016a(context, th7);
                        }
                        return false;
                    }
                } else {
                    z.close();
                }
            } catch (Throwable th8) {
                UMCrashManager.m7016a(context, th8);
            }
        }
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    /* renamed from: a */
    public boolean mo6340a(String str) {
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    /* renamed from: a */
    public boolean mo6339a(String str, Object obj) {
        return false;
    }

    /* renamed from: b */
    public final void m7361b(Context context, File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(this.f34064c.getBytes());
            fileOutputStream.close();
        } catch (Throwable th) {
            UMCrashManager.m7016a(context, th);
        }
    }

    public String toString() {
        if (TextUtils.isEmpty(this.f34062a) || TextUtils.isEmpty(this.f34063b)) {
            return "Uninitialized EventList.";
        }
        StringBuilder sb = new StringBuilder("[");
        sb.append("EventListName:" + this.f34062a + ",");
        sb.append("listKey:" + this.f34063b + ",");
        if (!TextUtils.isEmpty(this.f34064c)) {
            sb.append("listKeyValue:" + this.f34064c + "]");
        } else {
            sb.append("listKeyValue:empty,");
        }
        if (!TextUtils.isEmpty(this.f34066e)) {
            sb.append("listKeyVer:" + this.f34066e + "]");
        } else {
            sb.append("listKeyVer:empty]");
        }
        return sb.toString();
    }

    @Override // com.umeng.analytics.filter.KeyFilter, com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback
    /* renamed from: b */
    public boolean mo6510b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return true;
        }
        int length = str2.length();
        UMRTLog.m7104c("MobclickRT", "--->>> onPreProcessImprintKey: key = " + str + "; len of value=" + length);
        StringBuilder sb = new StringBuilder();
        sb.append("--->>> onPreProcessImprintKey: value = ");
        sb.append(str2);
        UMRTLog.m7104c("MobclickRT", sb.toString());
        this.f34064c = str2;
        mo7360a();
        File file = new File(this.f34065d.getFilesDir(), this.f34062a);
        if (!file.exists()) {
            try {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    UMCrashManager.m7016a(this.f34065d, e);
                }
            } catch (IOException unused) {
                file.createNewFile();
            }
        }
        this.f34067f.m6337a(file, this, 0);
        mo7359a(false);
        return true;
    }

    /* renamed from: a */
    public final void m7362a(File file) {
        if (this.f34065d != null) {
            synchronized (this.f34067f) {
                if (file.exists()) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    public void m7364a(Context context) {
        if (this.f34065d == null) {
            this.f34065d = context.getApplicationContext();
        }
        File file = new File(this.f34065d.getFilesDir(), this.f34062a);
        if (!TextUtils.isEmpty(UMEnvelopeBuild.m7100a(this.f34065d, this.f34066e, ""))) {
            if (file.exists()) {
                this.f34067f.m6337a(file, this, 1);
            } else {
                mo7359a(true);
            }
        }
        if (UMUtils.m6316i(this.f34065d)) {
            ImprintHandler.m6575a(this.f34065d).m6568a(this.f34063b, (UMImprintPreProcessCallback) this);
            ImprintHandler.m6575a(this.f34065d).m6564b(this.f34066e, this);
        }
    }

    @Override // com.umeng.analytics.filter.KeyFilter, com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    /* renamed from: a */
    public void mo6511a(String str, String str2) {
        if ("ekv_bl_ver".equals(str) && str2 == null) {
            UMRTLog.m7104c("MobclickRT", "--->>> disable black list for ekv.");
            this.f34067f.m6337a(new File(this.f34065d.getFilesDir(), this.f34062a), this, 2);
        }
        if ("ekv_wl_ver".equals(str) && str2 == null) {
            UMRTLog.m7104c("MobclickRT", "--->>> disable white list for ekv.");
            this.f34067f.m6337a(new File(this.f34065d.getFilesDir(), this.f34062a), this, 2);
        }
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    /* renamed from: a */
    public boolean mo6341a(File file, int i) {
        if (i == 0) {
            synchronized (this) {
                m7361b(this.f34065d, file);
            }
        } else if (i == 1) {
            synchronized (this) {
                if (m7363a(this.f34065d, file)) {
                    UMRTLog.m7104c("MobclickRT", "--->>> find event list data file, load it.");
                } else {
                    UMRTLog.m7104c("MobclickRT", "--->>> can't find event list file.");
                }
            }
        } else if (i == 2) {
            synchronized (this) {
                this.f34064c = null;
                m7362a(file);
            }
        }
        return true;
    }
}
