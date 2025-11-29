package d.l.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.duoduo.util.t;
import com.xiaomi.push.service.h;
import d.l.c.j;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class h3 extends j.a {

    /* renamed from: a  reason: collision with root package name */
    private Context f10286a;

    /* renamed from: b  reason: collision with root package name */
    private SharedPreferences f10287b;

    /* renamed from: c  reason: collision with root package name */
    private h f10288c;

    public h3(Context context) {
        this.f10286a = context;
        this.f10287b = context.getSharedPreferences("mipush_extra", 0);
        this.f10288c = h.a(context);
    }

    private List<w6> a(File file) {
        RandomAccessFile randomAccessFile;
        FileLock fileLock;
        Throwable th;
        o2 a2 = p2.a().m5873a();
        String a3 = a2 == null ? "" : a2.a();
        FileInputStream fileInputStream = null;
        if (TextUtils.isEmpty(a3)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (u2.f10909a) {
            try {
                File file2 = new File(this.f10286a.getExternalFilesDir(null), "push_cdata.lock");
                m9.m5857a(file2);
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    fileLock = randomAccessFile.getChannel().lock();
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        while (fileInputStream2.read(bArr) == 4) {
                            try {
                                int a4 = d.a(bArr);
                                byte[] bArr2 = new byte[a4];
                                if (fileInputStream2.read(bArr2) != a4) {
                                    break;
                                }
                                byte[] a5 = t2.a(a3, bArr2);
                                if (!(a5 == null || a5.length == 0)) {
                                    w6 w6Var = new w6();
                                    z7.a(w6Var, a5);
                                    arrayList.add(w6Var);
                                }
                            } catch (Exception unused) {
                                fileInputStream = fileInputStream2;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused2) {
                                    }
                                }
                                m9.a(fileInputStream);
                                m9.a(randomAccessFile);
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
                                m9.a(fileInputStream);
                                m9.a(randomAccessFile);
                                throw th;
                            }
                        }
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException unused4) {
                            }
                        }
                        m9.a(fileInputStream2);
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
            m9.a(randomAccessFile);
        }
        return arrayList;
    }

    private void a() {
        SharedPreferences.Editor edit = this.f10287b.edit();
        edit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        edit.commit();
    }

    /* renamed from: a  reason: collision with other method in class */
    private boolean m5716a() {
        if (t.d(this.f10286a)) {
            return false;
        }
        if (!t.f(this.f10286a) || c()) {
            return (t.g(this.f10286a) && !b()) || t.h(this.f10286a);
        }
        return true;
    }

    private boolean b() {
        if (!this.f10288c.a(t6.Upload3GSwitch.a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f10287b.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max((int) t.T_DAY, this.f10288c.a(t6.Upload3GFrequency.a(), 432000)));
    }

    private boolean c() {
        if (!this.f10288c.a(t6.Upload4GSwitch.a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f10287b.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max((int) t.T_DAY, this.f10288c.a(t6.Upload4GFrequency.a(), 259200)));
    }

    @Override // d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 1;
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(this.f10286a.getExternalFilesDir(null), "push_cdata.data");
        if (!t.c(this.f10286a)) {
            if (file.length() > 1863680) {
                file.delete();
            }
        } else if (!m5716a() && file.exists()) {
            List<w6> a2 = a(file);
            if (!e.a(a2)) {
                int size = a2.size();
                if (size > 4000) {
                    a2 = a2.subList(size - 4000, size);
                }
                h7 h7Var = new h7();
                h7Var.a(a2);
                byte[] a3 = m9.a(z7.a(h7Var));
                o7 o7Var = new o7("-1", false);
                o7Var.c(y6.DataCollection.S);
                o7Var.a(a3);
                o2 a4 = p2.a().m5873a();
                if (a4 != null) {
                    a4.a(o7Var, o6.Notification, null);
                }
                a();
            }
            file.delete();
            this.f10287b.edit().remove("ltapn").commit();
        }
    }
}
