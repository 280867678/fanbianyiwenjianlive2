package org.eclipse.jetty.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: org.eclipse.jetty.util.t */
/* loaded from: classes.dex */
public class C20972t extends FilterOutputStream {

    /* renamed from: a */
    static final String f65379a = "yyyy_mm_dd";

    /* renamed from: b */
    static final String f65380b = "yyyy_MM_dd";

    /* renamed from: c */
    static final String f65381c = "HHmmssSSS";

    /* renamed from: d */
    static final int f65382d = 31;

    /* renamed from: e */
    private static Timer f65383e;

    /* renamed from: f */
    private C20974a f65384f;

    /* renamed from: g */
    private SimpleDateFormat f65385g;

    /* renamed from: h */
    private SimpleDateFormat f65386h;

    /* renamed from: i */
    private String f65387i;

    /* renamed from: j */
    private File f65388j;

    /* renamed from: k */
    private boolean f65389k;

    /* renamed from: l */
    private int f65390l;

    public C20972t(String str) throws IOException {
        this(str, true, 31);
    }

    public C20972t(String str, boolean z) throws IOException {
        this(str, z, 31);
    }

    public C20972t(String str, boolean z, int i) throws IOException {
        this(str, z, i, TimeZone.getDefault());
    }

    public C20972t(String str, boolean z, int i, TimeZone timeZone) throws IOException {
        this(str, z, i, timeZone, null, null);
    }

    public C20972t(String str, boolean z, int i, TimeZone timeZone, String str2, String str3) throws IOException {
        super(null);
        this.f65386h = new SimpleDateFormat(str2 == null ? f65380b : str2);
        this.f65385g = new SimpleDateFormat(str3 == null ? f65381c : str3);
        this.f65385g.setTimeZone(timeZone);
        this.f65386h.setTimeZone(timeZone);
        if (str != null) {
            str = str.trim();
            if (str.length() == 0) {
                str = null;
            }
        }
        if (str != null) {
            this.f65387i = str;
            this.f65389k = z;
            this.f65390l = i;
            m2975d();
            synchronized (C20972t.class) {
                if (f65383e == null) {
                    f65383e = new Timer(C20972t.class.getName(), true);
                }
                this.f65384f = new C20974a();
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeZone(timeZone);
                GregorianCalendar gregorianCalendar = new GregorianCalendar(calendar.get(1), calendar.get(2), calendar.get(5), 23, 0);
                gregorianCalendar.setTimeZone(timeZone);
                gregorianCalendar.add(10, 1);
                f65383e.scheduleAtFixedRate(this.f65384f, gregorianCalendar.getTime(), 86400000L);
            }
            return;
        }
        throw new IllegalArgumentException("Invalid filename");
    }

    /* renamed from: a */
    public String m2980a() {
        return this.f65387i;
    }

    /* renamed from: b */
    public String m2978b() {
        File file = this.f65388j;
        if (file == null) {
            return null;
        }
        return file.toString();
    }

    /* renamed from: c */
    public int m2976c() {
        return this.f65390l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized void m2975d() throws IOException {
        this.f65387i = new File(this.f65387i).getCanonicalPath();
        File file = new File(this.f65387i);
        File file2 = new File(file.getParent());
        if (!file2.isDirectory() || !file2.canWrite()) {
            throw new IOException("Cannot write log directory " + file2);
        }
        Date date = new Date();
        String name = file.getName();
        int indexOf = name.toLowerCase(Locale.ENGLISH).indexOf(f65379a);
        if (indexOf >= 0) {
            file = new File(file2, name.substring(0, indexOf) + this.f65386h.format(date) + name.substring(indexOf + 10));
        }
        if (file.exists() && !file.canWrite()) {
            throw new IOException("Cannot write log file " + file);
        }
        if (this.out == null || !file.equals(this.f65388j)) {
            this.f65388j = file;
            if (!this.f65389k && file.exists()) {
                file.renameTo(new File(file.toString() + "." + this.f65385g.format(date)));
            }
            OutputStream outputStream = this.out;
            this.out = new FileOutputStream(file.toString(), this.f65389k);
            if (outputStream != null) {
                outputStream.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m2974e() {
        String[] list;
        if (this.f65390l > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            File file = new File(this.f65387i);
            File file2 = new File(file.getParent());
            String name = file.getName();
            int indexOf = name.toLowerCase(Locale.ENGLISH).indexOf(f65379a);
            if (indexOf >= 0) {
                String substring = name.substring(0, indexOf);
                String substring2 = name.substring(indexOf + 10);
                for (String str : file2.list()) {
                    if (str.startsWith(substring) && str.indexOf(substring2, substring.length()) >= 0) {
                        File file3 = new File(file2, str);
                        if ((currentTimeMillis - file3.lastModified()) / 86400000 > this.f65390l) {
                            file3.delete();
                        }
                    }
                }
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.out.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.out.write(bArr, i, i2);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (C20972t.class) {
            try {
                super.close();
                this.out = null;
                this.f65388j = null;
                this.f65384f.cancel();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: org.eclipse.jetty.util.t$a */
    /* loaded from: classes.dex */
    private class C20974a extends TimerTask {
        private C20974a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                C20972t.this.m2975d();
                C20972t.this.m2974e();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
