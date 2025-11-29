package p067e.p068a.p084r.p085a.p086a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferStatusUpdater;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferType;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityOptions;
import com.amazonaws.services.p010s3.model.CannedAccessControlList;
import com.amazonaws.services.p010s3.model.ObjectMetadata;
import java.io.File;
import org.json.JSONObject;
import p067e.p068a.AmazonWebServiceRequest;
import p067e.p068a.p075o.Log;
import p067e.p068a.p077q.p083b.AWSConfiguration;
import p067e.p068a.p087s.Region;
import p067e.p068a.p089u.p090a.AmazonS3;
import p067e.p068a.p089u.p090a.S3ClientOptions;
import p067e.p068a.p097w.VersionInfoUtils;

/* renamed from: e.a.r.a.a.k */
/* loaded from: classes.dex */
public class TransferUtility {

    /* renamed from: f */
    public static final Log f11941f = LogFactory.m21444a(TransferUtility.class);

    /* renamed from: g */
    public static final Object f11942g = new Object();

    /* renamed from: h */
    public static String f11943h = "";

    /* renamed from: a */
    public TransferStatusUpdater f11944a;

    /* renamed from: b */
    public TransferDBUtil f11945b;

    /* renamed from: c */
    public final ConnectivityManager f11946c;

    /* renamed from: d */
    public final AmazonS3 f11947d;

    /* renamed from: e */
    public final TransferUtilityOptions f11948e;

    /* compiled from: TransferUtility.java */
    /* renamed from: e.a.r.a.a.k$b */
    /* loaded from: classes.dex */
    public static class C3929b {

        /* renamed from: a */
        public AmazonS3 f11949a;

        /* renamed from: b */
        public Context f11950b;

        /* renamed from: c */
        public String f11951c;

        /* renamed from: d */
        public AWSConfiguration f11952d;

        /* renamed from: e */
        public TransferUtilityOptions f11953e;

        /* renamed from: a */
        public C3929b m10683a(AmazonS3 aVar) {
            this.f11949a = aVar;
            return this;
        }

        /* renamed from: a */
        public C3929b m10684a(Context context) {
            this.f11950b = context.getApplicationContext();
            return this;
        }

        /* renamed from: a */
        public TransferUtility m10685a() {
            if (this.f11949a == null) {
                throw new IllegalArgumentException("AmazonS3 client is required please set using .s3Client(yourClient)");
            } else if (this.f11950b != null) {
                AWSConfiguration aVar = this.f11952d;
                if (aVar != null) {
                    try {
                        JSONObject a = aVar.m10763a("S3TransferUtility");
                        this.f11949a.mo10631a(Region.m10664c(a.getString("Region")));
                        this.f11951c = a.getString("Bucket");
                        if (a.has("DangerouslyConnectToHTTPEndpointForTesting") ? a.getBoolean("DangerouslyConnectToHTTPEndpointForTesting") : false) {
                            this.f11949a.mo10629a("http://10.0.2.2:20005");
                            AmazonS3 aVar2 = this.f11949a;
                            S3ClientOptions.C3941b e = S3ClientOptions.m10624e();
                            e.m10622a(true);
                            e.m10621b(true);
                            aVar2.mo10630a(e.m10623a());
                        }
                        TransferUtility.m10690b(this.f11952d.m10764a());
                    } catch (Exception e2) {
                        throw new IllegalArgumentException("Failed to read S3TransferUtility please check your setup or awsconfiguration.json file", e2);
                    }
                }
                if (this.f11953e == null) {
                    this.f11953e = new TransferUtilityOptions();
                }
                return new TransferUtility(this.f11949a, this.f11950b, this.f11951c, this.f11953e);
            } else {
                throw new IllegalArgumentException("Context is required please set using .context(applicationContext)");
            }
        }
    }

    /* renamed from: b */
    public static void m10690b(String str) {
        synchronized (f11942g) {
            f11943h = str;
        }
    }

    /* renamed from: c */
    public TransferObserver m10688c(int i) {
        Throwable th;
        Cursor cursor;
        try {
            cursor = this.f11945b.m10732h(i);
            try {
                if (cursor.moveToNext()) {
                    TransferObserver gVar = new TransferObserver(i, this.f11945b);
                    gVar.m10730a(cursor);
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

    /* renamed from: d */
    public boolean m10687d(int i) {
        m10696a("pause_transfer", i);
        return true;
    }

    /* renamed from: e */
    public TransferObserver m10686e(int i) {
        m10696a("resume_transfer", i);
        return m10688c(i);
    }

    public TransferUtility(AmazonS3 aVar, Context context, String str, TransferUtilityOptions transferUtilityOptions) {
        this.f11947d = aVar;
        this.f11948e = transferUtilityOptions;
        this.f11945b = new TransferDBUtil(context.getApplicationContext());
        this.f11944a = TransferStatusUpdater.m21417a(context.getApplicationContext());
        TransferThreadPool.m10702b(this.f11948e.getTransferThreadPoolSize());
        this.f11946c = (ConnectivityManager) context.getSystemService("connectivity");
    }

    /* renamed from: a */
    public static C3929b m10701a() {
        return new C3929b();
    }

    /* renamed from: a */
    public TransferObserver m10694a(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferListener fVar) {
        int i;
        if (file == null || file.isDirectory() || !file.exists()) {
            throw new IllegalArgumentException("Invalid file: " + file);
        }
        if (m10698a(file)) {
            i = m10695a(str, str2, file, objectMetadata, cannedAccessControlList);
        } else {
            i = Integer.parseInt(this.f11945b.m10739b(TransferType.UPLOAD, str, str2, file, objectMetadata, cannedAccessControlList, this.f11948e).getLastPathSegment());
        }
        TransferObserver gVar = new TransferObserver(i, this.f11945b, str, str2, file, fVar);
        m10696a("add_transfer", i);
        return gVar;
    }

    /* renamed from: b */
    public static String m10693b() {
        synchronized (f11942g) {
            if (f11943h != null && !f11943h.trim().isEmpty()) {
                return f11943h.trim() + "/";
            }
            return "";
        }
    }

    /* renamed from: b */
    public TransferObserver m10689b(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        return m10694a(str, str2, file, objectMetadata, cannedAccessControlList, null);
    }

    /* renamed from: b */
    public boolean m10692b(int i) {
        m10700a(i);
        return this.f11945b.m10741b(i) > 0;
    }

    /* renamed from: a */
    public final int m10695a(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        long length = file.length();
        double d = length;
        Double.isNaN(d);
        long max = (long) Math.max(Math.ceil(d / 10000.0d), 5242880.0d);
        double d2 = max;
        Double.isNaN(d);
        Double.isNaN(d2);
        int ceil = ((int) Math.ceil(d / d2)) + 1;
        ContentValues[] contentValuesArr = new ContentValues[ceil];
        contentValuesArr[0] = this.f11945b.m10743a(str, str2, file, 0L, 0, "", file.length(), 0, objectMetadata, cannedAccessControlList, this.f11948e);
        long j = length;
        long j2 = 0;
        int i = 1;
        for (int i2 = 1; i2 < ceil; i2++) {
            long min = Math.min(max, j);
            j -= max;
            contentValuesArr[i2] = this.f11945b.m10743a(str, str2, file, j2, i, "", min, j <= 0 ? 1 : 0, objectMetadata, cannedAccessControlList, this.f11948e);
            j2 += max;
            i++;
        }
        return this.f11945b.m10742a(contentValuesArr);
    }

    /* renamed from: b */
    public static <X extends AmazonWebServiceRequest> X m10691b(X x) {
        RequestClientOptions requestClientOptions = x.getRequestClientOptions();
        requestClientOptions.m21447a("TransferService/" + m10693b() + VersionInfoUtils.m10443c());
        return x;
    }

    /* renamed from: a */
    public boolean m10700a(int i) {
        m10696a("cancel_transfer", i);
        return true;
    }

    /* renamed from: a */
    public final synchronized void m10696a(String str, int i) {
        S3ClientReference.m10760a(Integer.valueOf(i), this.f11947d);
        TransferRecord a = this.f11944a.m21422a(i);
        if (a == null) {
            a = this.f11945b.m10735e(i);
            if (a == null) {
                Log cVar = f11941f;
                cVar.mo10784d("Cannot find transfer with id: " + i);
                return;
            }
            this.f11944a.m21416a(a);
        } else if ("add_transfer".equals(str)) {
            Log cVar2 = f11941f;
            cVar2.mo10786c("Transfer has already been added: " + i);
            return;
        }
        if (!"add_transfer".equals(str) && !"resume_transfer".equals(str)) {
            if ("pause_transfer".equals(str)) {
                a.m10713b(this.f11947d, this.f11944a);
            } else if ("cancel_transfer".equals(str)) {
                a.m10717a(this.f11947d, this.f11944a);
            } else {
                Log cVar3 = f11941f;
                cVar3.mo10784d("Unknown action: " + str);
            }
        }
        a.m10715a(this.f11947d, this.f11945b, this.f11944a, this.f11946c);
    }

    /* renamed from: a */
    public final boolean m10698a(File file) {
        return file != null && file.length() > 5242880;
    }

    /* renamed from: a */
    public static <X extends AmazonWebServiceRequest> X m10699a(X x) {
        RequestClientOptions requestClientOptions = x.getRequestClientOptions();
        requestClientOptions.m21447a("TransferService_multipart/" + m10693b() + VersionInfoUtils.m10443c());
        return x;
    }
}
