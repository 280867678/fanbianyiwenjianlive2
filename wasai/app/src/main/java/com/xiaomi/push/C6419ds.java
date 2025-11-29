package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.service.C6665aq;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.ds */
/* loaded from: classes2.dex */
public class C6419ds extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    private Context f24277a;

    /* renamed from: a */
    private SharedPreferences f24278a;

    /* renamed from: a */
    private C6665aq f24279a;

    public C6419ds(Context context) {
        this.f24277a = context;
        this.f24278a = context.getSharedPreferences("mipush_extra", 0);
        this.f24279a = C6665aq.m676a(context);
    }

    /* renamed from: a */
    private List<C6552hn> m2248a(File file) {
        RandomAccessFile randomAccessFile;
        FileLock fileLock;
        Throwable th;
        AbstractC6409di a = C6410dj.m2273a().m2274a();
        String a2 = a == null ? "" : a.mo2276a();
        FileInputStream fileInputStream = null;
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (C6413dm.f24268a) {
            try {
                File file2 = new File(this.f24277a.getExternalFilesDir(null), "push_cdata.lock");
                C6754y.m404a(file2);
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    fileLock = randomAccessFile.getChannel().lock();
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        while (fileInputStream2.read(bArr) == 4) {
                            try {
                                int a3 = C6296ac.m2695a(bArr);
                                byte[] bArr2 = new byte[a3];
                                if (fileInputStream2.read(bArr2) != a3) {
                                    break;
                                }
                                byte[] a4 = C6412dl.m2269a(a2, bArr2);
                                if (!(a4 == null || a4.length == 0)) {
                                    C6552hn hnVar = new C6552hn();
                                    C6581ip.m1016a(hnVar, a4);
                                    arrayList.add(hnVar);
                                    m2249a(hnVar);
                                }
                            } catch (Exception unused) {
                                fileInputStream = fileInputStream2;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused2) {
                                    }
                                }
                                C6754y.m407a(fileInputStream);
                                C6754y.m407a(randomAccessFile);
                                return arrayList;
                            } catch (Throwable th2) {
                                th = th2;
                                fileInputStream = fileInputStream2;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused3) {
                                    }
                                }
                                C6754y.m407a(fileInputStream);
                                C6754y.m407a(randomAccessFile);
                                throw th;
                            }
                        }
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException unused4) {
                            }
                        }
                        C6754y.m407a(fileInputStream2);
                    } catch (Exception unused5) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception unused6) {
                    fileLock = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileLock = null;
                }
            } catch (Exception unused7) {
                fileLock = null;
                randomAccessFile = null;
            } catch (Throwable th5) {
                th = th5;
                fileLock = null;
                randomAccessFile = null;
            }
            C6754y.m407a(randomAccessFile);
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m2251a() {
        SharedPreferences.Editor edit = this.f24278a.edit();
        edit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        edit.commit();
    }

    /* renamed from: a */
    private void m2249a(C6552hn hnVar) {
        if (hnVar.f25073a == EnumC6546hh.AppInstallList && !hnVar.f25074a.startsWith("same_")) {
            SharedPreferences.Editor edit = this.f24278a.edit();
            edit.putLong("dc_job_result_time_4", hnVar.f25072a);
            edit.putString("dc_job_result_4", C6347bm.m2521a(hnVar.f25074a));
            edit.commit();
        }
    }

    /* renamed from: a */
    private boolean m2250a() {
        if (C6337bg.m2560e(this.f24277a)) {
            return false;
        }
        if ((C6337bg.m2558g(this.f24277a) || C6337bg.m2559f(this.f24277a)) && !m2246c()) {
            return true;
        }
        return (C6337bg.m2557h(this.f24277a) && !m2247b()) || C6337bg.m2556i(this.f24277a);
    }

    /* renamed from: b */
    private boolean m2247b() {
        if (!this.f24279a.m677a(EnumC6549hk.Upload3GSwitch.m1596a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f24278a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f24279a.m679a(EnumC6549hk.Upload3GFrequency.m1596a(), 432000)));
    }

    /* renamed from: c */
    private boolean m2246c() {
        if (!this.f24279a.m677a(EnumC6549hk.Upload4GSwitch.m1596a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f24278a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f24279a.m679a(EnumC6549hk.Upload4GFrequency.m1596a(), 259200)));
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return "1";
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(this.f24277a.getExternalFilesDir(null), "push_cdata.data");
        if (!C6337bg.m2561d(this.f24277a)) {
            if (file.length() > 1863680) {
                file.delete();
            }
        } else if (!m2250a() && file.exists()) {
            List<C6552hn> a = m2248a(file);
            if (!C6297ad.m2694a(a)) {
                int size = a.size();
                if (size > 4000) {
                    a = a.subList(size - 4000, size);
                }
                C6563hy hyVar = new C6563hy();
                hyVar.m1394a(a);
                byte[] a2 = C6754y.m400a(C6581ip.m1017a(hyVar));
                C6570ie ieVar = new C6570ie("-1", false);
                ieVar.m1254c(EnumC6554hp.DataCollection.f25135a);
                ieVar.m1261a(a2);
                AbstractC6409di a3 = C6410dj.m2273a().m2274a();
                if (a3 != null) {
                    a3.mo2275a(ieVar, EnumC6544hf.Notification, null);
                }
                m2251a();
            }
            file.delete();
        }
    }
}
