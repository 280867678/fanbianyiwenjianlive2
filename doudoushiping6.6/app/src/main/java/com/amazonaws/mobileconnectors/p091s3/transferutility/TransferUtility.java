package com.amazonaws.mobileconnectors.p091s3.transferutility;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.regions.Region;
import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.S3ClientOptions;
import com.amazonaws.services.p092s3.internal.Constants;
import com.amazonaws.services.p092s3.model.CannedAccessControlList;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.util.VersionInfoUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility */
/* loaded from: classes2.dex */
public class TransferUtility {

    /* renamed from: b */
    static final int f7688b = 5242880;

    /* renamed from: g */
    private static final String f7691g = "add_transfer";

    /* renamed from: h */
    private static final String f7692h = "pause_transfer";

    /* renamed from: i */
    private static final String f7693i = "resume_transfer";

    /* renamed from: j */
    private static final String f7694j = "cancel_transfer";

    /* renamed from: a */
    final ConnectivityManager f7696a;

    /* renamed from: d */
    private TransferStatusUpdater f7697d;

    /* renamed from: e */
    private TransferDBUtil f7698e;

    /* renamed from: l */
    private final AmazonS3 f7699l;

    /* renamed from: m */
    private final String f7700m;

    /* renamed from: n */
    private final TransferUtilityOptions f7701n;

    /* renamed from: c */
    private static final Log f7689c = LogFactory.m65837a(TransferUtility.class);

    /* renamed from: f */
    private static final Object f7690f = new Object();

    /* renamed from: k */
    private static String f7695k = "";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m64632b(String str) {
        synchronized (f7690f) {
            f7695k = str;
        }
    }

    /* renamed from: c */
    private static String m64628c() {
        synchronized (f7690f) {
            if (f7695k != null && !f7695k.trim().isEmpty()) {
                return f7695k.trim() + "/";
            }
            return "";
        }
    }

    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility$Builder */
    /* loaded from: classes2.dex */
    public static class Builder {

        /* renamed from: a */
        private AmazonS3 f7702a;

        /* renamed from: b */
        private Context f7703b;

        /* renamed from: c */
        private String f7704c;

        /* renamed from: d */
        private AWSConfiguration f7705d;

        /* renamed from: e */
        private TransferUtilityOptions f7706e;

        protected Builder() {
        }

        /* renamed from: a */
        public Builder m64617a(AmazonS3 amazonS3) {
            this.f7702a = amazonS3;
            return this;
        }

        /* renamed from: a */
        public Builder m64620a(Context context) {
            this.f7703b = context.getApplicationContext();
            return this;
        }

        /* renamed from: a */
        public Builder m64616a(String str) {
            this.f7704c = str;
            return this;
        }

        /* renamed from: a */
        public Builder m64619a(AWSConfiguration aWSConfiguration) {
            this.f7705d = aWSConfiguration;
            return this;
        }

        /* renamed from: a */
        public Builder m64618a(TransferUtilityOptions transferUtilityOptions) {
            this.f7706e = transferUtilityOptions;
            return this;
        }

        /* renamed from: a */
        public TransferUtility m64621a() {
            if (this.f7702a == null) {
                throw new IllegalArgumentException("AmazonS3 client is required please set using .s3Client(yourClient)");
            } else if (this.f7703b != null) {
                AWSConfiguration aWSConfiguration = this.f7705d;
                if (aWSConfiguration != null) {
                    try {
                        JSONObject a = aWSConfiguration.m65304a("S3TransferUtility");
                        this.f7702a.mo63583a(Region.m64597a(a.getString("Region")));
                        this.f7704c = a.getString("Bucket");
                        if (a.has(Constants.f8353f) ? a.getBoolean(Constants.f8353f) : false) {
                            this.f7702a.mo63509a(Constants.f8354g);
                            this.f7702a.mo63581a(S3ClientOptions.m63375a().m63362b(true).m63364a(true).m63365a());
                        }
                        TransferUtility.m64632b(this.f7705d.m65307a());
                    } catch (Exception e) {
                        throw new IllegalArgumentException("Failed to read S3TransferUtility please check your setup or awsconfiguration.json file", e);
                    }
                }
                if (this.f7706e == null) {
                    this.f7706e = new TransferUtilityOptions();
                }
                return new TransferUtility(this.f7702a, this.f7703b, this.f7704c, this.f7706e);
            } else {
                throw new IllegalArgumentException("Context is required please set using .context(applicationContext)");
            }
        }
    }

    /* renamed from: a */
    public static Builder m64658a() {
        return new Builder();
    }

    private TransferUtility(AmazonS3 amazonS3, Context context, String str, TransferUtilityOptions transferUtilityOptions) {
        this.f7699l = amazonS3;
        this.f7700m = str;
        this.f7701n = transferUtilityOptions;
        this.f7698e = new TransferDBUtil(context.getApplicationContext());
        this.f7697d = TransferStatusUpdater.m64678a(context.getApplicationContext());
        TransferThreadPool.m64662a(this.f7701n.getTransferThreadPoolSize());
        this.f7696a = (ConnectivityManager) context.getSystemService("connectivity");
    }

    @Deprecated
    public TransferUtility(AmazonS3 amazonS3, Context context) {
        this.f7699l = amazonS3;
        this.f7700m = null;
        this.f7701n = new TransferUtilityOptions();
        this.f7698e = new TransferDBUtil(context.getApplicationContext());
        this.f7697d = TransferStatusUpdater.m64678a(context.getApplicationContext());
        TransferThreadPool.m64662a(this.f7701n.getTransferThreadPoolSize());
        this.f7696a = (ConnectivityManager) context.getSystemService("connectivity");
    }

    /* renamed from: d */
    private String m64625d() {
        String str = this.f7700m;
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("TransferUtility has not been configured with a default bucket. Please use the corresponding method that specifies bucket name or configure the default bucket name in construction of the object. See TransferUtility.builder().defaultBucket() or TransferUtility.builder().awsConfiguration()");
    }

    /* renamed from: a */
    public TransferObserver m64643a(String str, String str2, File file) {
        return m64642a(str, str2, file, (TransferListener) null);
    }

    /* renamed from: a */
    public TransferObserver m64649a(String str, File file) {
        return m64642a(m64625d(), str, file, (TransferListener) null);
    }

    /* renamed from: a */
    public TransferObserver m64642a(String str, String str2, File file, TransferListener transferListener) {
        if (file == null || file.isDirectory()) {
            throw new IllegalArgumentException("Invalid file: " + file);
        }
        int parseInt = Integer.parseInt(this.f7698e.m64746a(TransferType.DOWNLOAD, str, str2, file, this.f7701n).getLastPathSegment());
        if (file.isFile()) {
            Log log = f7689c;
            log.mo65844d("Overwrite existing file: " + file);
            file.delete();
        }
        TransferObserver transferObserver = new TransferObserver(parseInt, this.f7698e, str, str2, file, transferListener);
        m64650a(f7691g, parseInt);
        return transferObserver;
    }

    /* renamed from: a */
    public TransferObserver m64648a(String str, File file, TransferListener transferListener) {
        return m64642a(m64625d(), str, file, transferListener);
    }

    /* renamed from: b */
    public TransferObserver m64630b(String str, String str2, File file) {
        return m64640a(str, str2, file, new ObjectMetadata());
    }

    /* renamed from: b */
    public TransferObserver m64631b(String str, File file) {
        return m64640a(m64625d(), str, file, new ObjectMetadata());
    }

    /* renamed from: a */
    public TransferObserver m64641a(String str, String str2, File file, CannedAccessControlList cannedAccessControlList) {
        return m64639a(str, str2, file, new ObjectMetadata(), cannedAccessControlList);
    }

    /* renamed from: a */
    public TransferObserver m64647a(String str, File file, CannedAccessControlList cannedAccessControlList) {
        return m64639a(m64625d(), str, file, new ObjectMetadata(), cannedAccessControlList);
    }

    /* renamed from: a */
    public TransferObserver m64640a(String str, String str2, File file, ObjectMetadata objectMetadata) {
        return m64639a(str, str2, file, objectMetadata, (CannedAccessControlList) null);
    }

    /* renamed from: a */
    public TransferObserver m64646a(String str, File file, ObjectMetadata objectMetadata) {
        return m64639a(m64625d(), str, file, objectMetadata, (CannedAccessControlList) null);
    }

    /* renamed from: a */
    public TransferObserver m64639a(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        return m64638a(str, str2, file, objectMetadata, cannedAccessControlList, null);
    }

    /* renamed from: a */
    public TransferObserver m64645a(String str, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        return m64638a(m64625d(), str, file, objectMetadata, cannedAccessControlList, null);
    }

    /* renamed from: a */
    public TransferObserver m64638a(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferListener transferListener) {
        int i;
        if (file == null || file.isDirectory() || !file.exists()) {
            throw new IllegalArgumentException("Invalid file: " + file);
        }
        if (m64652a(file)) {
            i = m64629b(str, str2, file, objectMetadata, cannedAccessControlList);
        } else {
            i = Integer.parseInt(this.f7698e.m64744a(TransferType.UPLOAD, str, str2, file, objectMetadata, cannedAccessControlList, this.f7701n).getLastPathSegment());
        }
        TransferObserver transferObserver = new TransferObserver(i, this.f7698e, str, str2, file, transferListener);
        m64650a(f7691g, i);
        return transferObserver;
    }

    /* renamed from: a */
    public TransferObserver m64644a(String str, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferListener transferListener) {
        return m64638a(m64625d(), str, file, objectMetadata, cannedAccessControlList, transferListener);
    }

    /* renamed from: a */
    public TransferObserver m64657a(int i) {
        Throwable th;
        Cursor cursor;
        try {
            cursor = this.f7698e.m64756a(i);
            try {
                if (cursor.moveToNext()) {
                    TransferObserver transferObserver = new TransferObserver(i, this.f7698e);
                    transferObserver.m64711a(cursor);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return transferObserver;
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

    /* renamed from: a */
    public List<TransferObserver> m64655a(TransferType transferType) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.f7698e.m64728c(transferType);
            while (cursor.moveToNext()) {
                TransferObserver transferObserver = new TransferObserver(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7658b)), this.f7698e);
                transferObserver.m64711a(cursor);
                arrayList.add(transferObserver);
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: a */
    public List<TransferObserver> m64654a(TransferType transferType, TransferState transferState) {
        return m64653a(transferType, new TransferState[]{transferState});
    }

    /* renamed from: a */
    public List<TransferObserver> m64653a(TransferType transferType, TransferState[] transferStateArr) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.f7698e.m64743a(transferType, transferStateArr);
            while (cursor.moveToNext()) {
                if (cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7670n)) == 0) {
                    TransferObserver transferObserver = new TransferObserver(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7658b)), this.f7698e);
                    transferObserver.m64711a(cursor);
                    arrayList.add(transferObserver);
                }
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: b */
    private List<Integer> m64633b(TransferType transferType, TransferState[] transferStateArr) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.f7698e.m64743a(transferType, transferStateArr);
            while (cursor.moveToNext()) {
                if (cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7670n)) == 0) {
                    arrayList.add(Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7658b))));
                }
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: b */
    private int m64629b(String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList) {
        long length = file.length();
        double d = length;
        Double.isNaN(d);
        long max = (long) Math.max(Math.ceil(d / 10000.0d), 5242880.0d);
        double d2 = max;
        Double.isNaN(d);
        Double.isNaN(d2);
        int ceil = ((int) Math.ceil(d / d2)) + 1;
        ContentValues[] contentValuesArr = new ContentValues[ceil];
        contentValuesArr[0] = this.f7698e.m64740a(str, str2, file, 0L, 0, "", file.length(), 0, objectMetadata, cannedAccessControlList, this.f7701n);
        long j = length;
        long j2 = 0;
        int i = 1;
        for (int i2 = 1; i2 < ceil; i2++) {
            long min = Math.min(max, j);
            j -= max;
            contentValuesArr[i2] = this.f7698e.m64740a(str, str2, file, j2, i, "", min, j <= 0 ? 1 : 0, objectMetadata, cannedAccessControlList, this.f7701n);
            j2 += max;
            i++;
        }
        return this.f7698e.m64739a(contentValuesArr);
    }

    /* renamed from: b */
    public boolean m64636b(int i) {
        m64650a(f7692h, i);
        return true;
    }

    /* renamed from: b */
    public void m64634b(TransferType transferType) {
        Cursor cursor = null;
        try {
            cursor = this.f7698e.m64728c(transferType);
            while (cursor.moveToNext()) {
                m64636b(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7658b)));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: c */
    public TransferObserver m64627c(int i) {
        m64650a(f7693i, i);
        return m64657a(i);
    }

    /* renamed from: c */
    public List<TransferObserver> m64626c(TransferType transferType) {
        ArrayList arrayList = new ArrayList();
        for (Integer num : m64633b(transferType, new TransferState[]{TransferState.PAUSED, TransferState.FAILED, TransferState.CANCELED})) {
            arrayList.add(m64627c(num.intValue()));
        }
        return arrayList;
    }

    /* renamed from: d */
    public boolean m64624d(int i) {
        m64650a(f7694j, i);
        return true;
    }

    /* renamed from: d */
    public void m64623d(TransferType transferType) {
        Cursor cursor = null;
        try {
            cursor = this.f7698e.m64728c(transferType);
            while (cursor.moveToNext()) {
                m64624d(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7658b)));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: e */
    public boolean m64622e(int i) {
        m64624d(i);
        return this.f7698e.m64730c(i) > 0;
    }

    /* renamed from: a */
    private synchronized void m64650a(String str, int i) {
        S3ClientReference.m64769a(Integer.valueOf(i), this.f7699l);
        TransferRecord a = this.f7697d.m64683a(i);
        if (a == null) {
            a = this.f7698e.m64721h(i);
            if (a == null) {
                Log log = f7689c;
                log.mo65841e("Cannot find transfer with id: " + i);
                return;
            }
            this.f7697d.m64677a(a);
        } else if (f7691g.equals(str)) {
            Log log2 = f7689c;
            log2.mo65844d("Transfer has already been added: " + i);
            return;
        }
        if (!f7691g.equals(str) && !f7693i.equals(str)) {
            if (f7692h.equals(str)) {
                a.m64689a(this.f7699l, this.f7697d);
            } else if (f7694j.equals(str)) {
                a.m64686b(this.f7699l, this.f7697d);
            } else {
                Log log3 = f7689c;
                log3.mo65841e("Unknown action: " + str);
            }
        }
        a.m64690a(this.f7699l, this.f7698e, this.f7697d, this.f7696a);
    }

    /* renamed from: a */
    private boolean m64652a(File file) {
        return file != null && file.length() > 5242880;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <X extends AmazonWebServiceRequest> X m64656a(X x) {
        RequestClientOptions requestClientOptions = x.getRequestClientOptions();
        requestClientOptions.m66307b("TransferService/" + m64628c() + VersionInfoUtils.m61844a());
        return x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static <X extends AmazonWebServiceRequest> X m64635b(X x) {
        RequestClientOptions requestClientOptions = x.getRequestClientOptions();
        requestClientOptions.m66307b("TransferService_multipart/" + m64628c() + VersionInfoUtils.m61844a());
        return x;
    }

    /* renamed from: b */
    TransferDBUtil m64637b() {
        return this.f7698e;
    }
}
