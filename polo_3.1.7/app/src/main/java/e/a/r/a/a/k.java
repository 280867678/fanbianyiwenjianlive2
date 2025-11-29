package e.a.r.a.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferType;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtilityOptions;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import e.a.o.c;
import e.a.u.a.b;
import e.a.w.r;
import java.io.File;
import org.json.JSONObject;

/* compiled from: TransferUtility.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: f  reason: collision with root package name */
    public static final c f7699f = LogFactory.a(k.class);

    /* renamed from: g  reason: collision with root package name */
    public static final Object f7700g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public static String f7701h = "";

    /* renamed from: a  reason: collision with root package name */
    public TransferStatusUpdater f7702a;

    /* renamed from: b  reason: collision with root package name */
    public d f7703b;

    /* renamed from: c  reason: collision with root package name */
    public final ConnectivityManager f7704c;

    /* renamed from: d  reason: collision with root package name */
    public final e.a.u.a.a f7705d;

    /* renamed from: e  reason: collision with root package name */
    public final TransferUtilityOptions f7706e;

    /* compiled from: TransferUtility.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public e.a.u.a.a f7707a;

        /* renamed from: b  reason: collision with root package name */
        public Context f7708b;

        /* renamed from: c  reason: collision with root package name */
        public String f7709c;

        /* renamed from: d  reason: collision with root package name */
        public e.a.q.b.a f7710d;

        /* renamed from: e  reason: collision with root package name */
        public TransferUtilityOptions f7711e;

        public b a(e.a.u.a.a aVar) {
            this.f7707a = aVar;
            return this;
        }

        public b a(Context context) {
            this.f7708b = context.getApplicationContext();
            return this;
        }

        public k a() {
            if (this.f7707a == null) {
                throw new IllegalArgumentException("AmazonS3 client is required please set using .s3Client(yourClient)");
            } else if (this.f7708b != null) {
                e.a.q.b.a aVar = this.f7710d;
                if (aVar != null) {
                    try {
                        JSONObject a2 = aVar.a("S3TransferUtility");
                        this.f7707a.a(e.a.s.a.c(a2.getString("Region")));
                        this.f7709c = a2.getString("Bucket");
                        if (a2.has("DangerouslyConnectToHTTPEndpointForTesting") ? a2.getBoolean("DangerouslyConnectToHTTPEndpointForTesting") : false) {
                            this.f7707a.a("http://10.0.2.2:20005");
                            e.a.u.a.a aVar2 = this.f7707a;
                            b.C0070b e2 = e.a.u.a.b.e();
                            e2.a(true);
                            e2.b(true);
                            aVar2.a(e2.a());
                        }
                        k.b(this.f7710d.a());
                    } catch (Exception e3) {
                        throw new IllegalArgumentException("Failed to read S3TransferUtility please check your setup or awsconfiguration.json file", e3);
                    }
                }
                if (this.f7711e == null) {
                    this.f7711e = new TransferUtilityOptions();
                }
                return new k(this.f7707a, this.f7708b, this.f7709c, this.f7711e);
            } else {
                throw new IllegalArgumentException("Context is required please set using .context(applicationContext)");
            }
        }
    }

    public static void b(String str) {
        synchronized (f7700g) {
            f7701h = str;
        }
    }

    public g c(int i2) {
        Throwable th;
        Cursor cursor;
        try {
            cursor = this.f7703b.h(i2);
            try {
                if (cursor.moveToNext()) {
                    g gVar = new g(i2, this.f7703b);
                    gVar.a(cursor);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return gVar;
                }
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    public boolean d(int i2) {
        a("pause_transfer", i2);
        return true;
    }

    public g e(int i2) {
        a("resume_transfer", i2);
        return c(i2);
    }

    public k(e.a.u.a.a aVar, Context context, String str, TransferUtilityOptions transferUtilityOptions) {
        this.f7705d = aVar;
        this.f7706e = transferUtilityOptions;
        this.f7703b = new d(context.getApplicationContext());
        this.f7702a = TransferStatusUpdater.a(context.getApplicationContext());
        j.b(this.f7706e.getTransferThreadPoolSize());
        this.f7704c = (ConnectivityManager) context.getSystemService("connectivity");
    }

    public static b a() {
        return new b();
    }

    public g a(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, f fVar) {
        int i2;
        if (file == null || file.isDirectory() || !file.exists()) {
            throw new IllegalArgumentException("Invalid file: " + file);
        }
        if (a(file)) {
            i2 = a(str, str2, file, objectMetadata, cannedAccessControlList);
        } else {
            i2 = Integer.parseInt(this.f7703b.b(TransferType.UPLOAD, str, str2, file, objectMetadata, cannedAccessControlList, this.f7706e).getLastPathSegment());
        }
        g gVar = new g(i2, this.f7703b, str, str2, file, fVar);
        a("add_transfer", i2);
        return gVar;
    }

    public static String b() {
        synchronized (f7700g) {
            if (f7701h != null && !f7701h.trim().isEmpty()) {
                return f7701h.trim() + "/";
            }
            return "";
        }
    }

    public g b(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        return a(str, str2, file, objectMetadata, cannedAccessControlList, null);
    }

    public boolean b(int i2) {
        a(i2);
        return this.f7703b.b(i2) > 0;
    }

    public final int a(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        long length = file.length();
        double d2 = length;
        Double.isNaN(d2);
        long max = (long) Math.max(Math.ceil(d2 / 10000.0d), 5242880.0d);
        double d3 = max;
        Double.isNaN(d2);
        Double.isNaN(d3);
        int ceil = ((int) Math.ceil(d2 / d3)) + 1;
        ContentValues[] contentValuesArr = new ContentValues[ceil];
        contentValuesArr[0] = this.f7703b.a(str, str2, file, 0L, 0, "", file.length(), 0, objectMetadata, cannedAccessControlList, this.f7706e);
        long j = length;
        long j2 = 0;
        int i2 = 1;
        for (int i3 = 1; i3 < ceil; i3++) {
            long min = Math.min(max, j);
            j -= max;
            contentValuesArr[i3] = this.f7703b.a(str, str2, file, j2, i2, "", min, j <= 0 ? 1 : 0, objectMetadata, cannedAccessControlList, this.f7706e);
            j2 += max;
            i2++;
        }
        return this.f7703b.a(contentValuesArr);
    }

    public static <X extends e.a.b> X b(X x) {
        RequestClientOptions requestClientOptions = x.getRequestClientOptions();
        requestClientOptions.a("TransferService/" + b() + r.c());
        return x;
    }

    public boolean a(int i2) {
        a("cancel_transfer", i2);
        return true;
    }

    public final synchronized void a(String str, int i2) {
        e.a.r.a.a.b.a(Integer.valueOf(i2), this.f7705d);
        h a2 = this.f7702a.a(i2);
        if (a2 == null) {
            a2 = this.f7703b.e(i2);
            if (a2 == null) {
                c cVar = f7699f;
                cVar.d("Cannot find transfer with id: " + i2);
                return;
            }
            this.f7702a.a(a2);
        } else if ("add_transfer".equals(str)) {
            c cVar2 = f7699f;
            cVar2.c("Transfer has already been added: " + i2);
            return;
        }
        if (!"add_transfer".equals(str) && !"resume_transfer".equals(str)) {
            if ("pause_transfer".equals(str)) {
                a2.b(this.f7705d, this.f7702a);
            } else if ("cancel_transfer".equals(str)) {
                a2.a(this.f7705d, this.f7702a);
            } else {
                c cVar3 = f7699f;
                cVar3.d("Unknown action: " + str);
            }
        }
        a2.a(this.f7705d, this.f7703b, this.f7702a, this.f7704c);
    }

    public final boolean a(File file) {
        return file != null && file.length() > 5242880;
    }

    public static <X extends e.a.b> X a(X x) {
        RequestClientOptions requestClientOptions = x.getRequestClientOptions();
        requestClientOptions.a("TransferService_multipart/" + b() + r.c());
        return x;
    }
}
