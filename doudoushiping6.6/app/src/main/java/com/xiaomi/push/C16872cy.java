package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.service.C17219s;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.cy */
/* loaded from: classes3.dex */
public class C16872cy extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    private Context f52938a;

    /* renamed from: b */
    private SharedPreferences f52939b;

    /* renamed from: c */
    private C17219s f52940c;

    public C16872cy(Context context) {
        this.f52938a = context;
        this.f52939b = context.getSharedPreferences("mipush_extra", 0);
        this.f52940c = C17219s.m19098a(context);
    }

    /* renamed from: a */
    private List<C17030hn> m21079a(File file) {
        RandomAccessFile randomAccessFile;
        FileLock fileLock;
        Throwable th;
        AbstractC16862co b = C16863cp.m21105a().m21103b();
        String a = b == null ? "" : b.mo21107a();
        FileInputStream fileInputStream = null;
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (C16866cs.f52929a) {
            try {
                File file2 = new File(this.f52938a.getExternalFilesDir(null), "push_cdata.lock");
                C17083jk.m19618c(file2);
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    fileLock = randomAccessFile.getChannel().lock();
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        while (fileInputStream2.read(bArr) == 4) {
                            try {
                                int a2 = C16948f.m20586a(bArr);
                                byte[] bArr2 = new byte[a2];
                                if (fileInputStream2.read(bArr2) != a2) {
                                    break;
                                }
                                byte[] a3 = C16865cr.m21100a(a, bArr2);
                                if (!(a3 == null || a3.length == 0)) {
                                    C17030hn hnVar = new C17030hn();
                                    C17001gp.m20340a(hnVar, a3);
                                    arrayList.add(hnVar);
                                    m21080a(hnVar);
                                }
                            } catch (Exception unused) {
                                fileInputStream = fileInputStream2;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused2) {
                                    }
                                }
                                C17083jk.m19626a(fileInputStream);
                                C17083jk.m19626a(randomAccessFile);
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
                                C17083jk.m19626a(fileInputStream);
                                C17083jk.m19626a(randomAccessFile);
                                throw th;
                            }
                        }
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException unused4) {
                            }
                        }
                        C17083jk.m19626a(fileInputStream2);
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
            C17083jk.m19626a(randomAccessFile);
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m21080a(C17030hn hnVar) {
        if (hnVar.f53780a == EnumC17024hh.AppInstallList && !hnVar.f53781a.startsWith("same_")) {
            SharedPreferences.Editor edit = this.f52939b.edit();
            edit.putLong("dc_job_result_time_4", hnVar.f53779a);
            edit.putString("dc_job_result_4", C16800as.m21354a(hnVar.f53781a));
            edit.commit();
        }
    }

    /* renamed from: b */
    private boolean m21078b() {
        if (C16790am.m21395f(this.f52938a)) {
            return false;
        }
        if ((C16790am.m21393h(this.f52938a) || C16790am.m21394g(this.f52938a)) && !m21076d()) {
            return true;
        }
        return (C16790am.m21392i(this.f52938a) && !m21077c()) || C16790am.m21391j(this.f52938a);
    }

    /* renamed from: c */
    private boolean m21077c() {
        if (!this.f52940c.m19099a(EnumC17027hk.Upload3GSwitch.m20262a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f52939b.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f52940c.m19101a(EnumC17027hk.Upload3GFrequency.m20262a(), 432000)));
    }

    /* renamed from: d */
    private boolean m21076d() {
        if (!this.f52940c.m19099a(EnumC17027hk.Upload4GSwitch.m20262a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f52939b.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f52940c.m19101a(EnumC17027hk.Upload4GFrequency.m20262a(), 259200)));
    }

    /* renamed from: e */
    private void m21075e() {
        SharedPreferences.Editor edit = this.f52939b.edit();
        edit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        edit.commit();
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "1";
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(this.f52938a.getExternalFilesDir(null), "push_cdata.data");
        if (!C16790am.m21396e(this.f52938a)) {
            if (file.length() > 1863680) {
                file.delete();
            }
        } else if (!m21078b() && file.exists()) {
            List<C17030hn> a = m21079a(file);
            if (!C17016h.m20313a(a)) {
                int size = a.size();
                if (size > 4000) {
                    a = a.subList(size - 4000, size);
                }
                C17041hy hyVar = new C17041hy();
                hyVar.m20060a(a);
                byte[] a2 = C17083jk.m19621a(C17001gp.m20341a(hyVar));
                C17048ie ieVar = new C17048ie("-1", false);
                ieVar.m19958c(EnumC17032hp.DataCollection.f53842a);
                ieVar.m19965a(a2);
                AbstractC16862co b = C16863cp.m21105a().m21103b();
                if (b != null) {
                    b.mo21106a(ieVar, EnumC17022hf.Notification, null);
                }
                m21075e();
            }
            file.delete();
        }
    }
}
