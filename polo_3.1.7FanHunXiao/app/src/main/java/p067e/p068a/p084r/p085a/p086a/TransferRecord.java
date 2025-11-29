package p067e.p068a.p084r.p085a.p086a;

import android.database.Cursor;
import android.net.ConnectivityManager;
import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferStatusUpdater;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferType;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityOptions;
import com.amazonaws.services.p010s3.model.AbortMultipartUploadRequest;
import com.google.gson.Gson;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Future;
import p067e.p068a.p075o.Log;
import p067e.p068a.p089u.p090a.AmazonS3;
import p067e.p068a.p097w.p098t.JsonUtils;

/* renamed from: e.a.r.a.a.h */
/* loaded from: classes.dex */
public class TransferRecord {

    /* renamed from: E */
    public static final Log f11905E = LogFactory.m21444a(TransferRecord.class);

    /* renamed from: A */
    public String f11906A;

    /* renamed from: B */
    public TransferUtilityOptions f11907B;

    /* renamed from: C */
    public Future<?> f11908C;

    /* renamed from: D */
    public Gson f11909D = new Gson();

    /* renamed from: a */
    public int f11910a;

    /* renamed from: b */
    public int f11911b;

    /* renamed from: c */
    public int f11912c;

    /* renamed from: d */
    public int f11913d;

    /* renamed from: e */
    public int f11914e;

    /* renamed from: f */
    public long f11915f;

    /* renamed from: g */
    public long f11916g;

    /* renamed from: h */
    public long f11917h;

    /* renamed from: i */
    public TransferType f11918i;

    /* renamed from: j */
    public TransferState f11919j;

    /* renamed from: k */
    public String f11920k;

    /* renamed from: l */
    public String f11921l;

    /* renamed from: m */
    public String f11922m;

    /* renamed from: n */
    public String f11923n;

    /* renamed from: o */
    public String f11924o;

    /* renamed from: p */
    public String f11925p;

    /* renamed from: q */
    public String f11926q;

    /* renamed from: r */
    public String f11927r;

    /* renamed from: s */
    public String f11928s;

    /* renamed from: t */
    public String f11929t;

    /* renamed from: u */
    public Map<String, String> f11930u;

    /* renamed from: v */
    public String f11931v;

    /* renamed from: w */
    public String f11932w;

    /* renamed from: x */
    public String f11933x;

    /* renamed from: y */
    public String f11934y;

    /* renamed from: z */
    public String f11935z;

    /* compiled from: TransferRecord.java */
    /* renamed from: e.a.r.a.a.h$a */
    /* loaded from: classes.dex */
    public class RunnableC3927a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ AmazonS3 f11936b;

        public RunnableC3927a(AmazonS3 aVar) {
            this.f11936b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f11936b.mo10637a(new AbortMultipartUploadRequest(TransferRecord.this.f11920k, TransferRecord.this.f11921l, TransferRecord.this.f11923n));
                Log cVar = TransferRecord.f11905E;
                cVar.mo10792a("Successfully clean up multipart upload: " + TransferRecord.this.f11910a);
            } catch (AmazonClientException e) {
                Log cVar2 = TransferRecord.f11905E;
                cVar2.mo10791a("Failed to abort multiplart upload: " + TransferRecord.this.f11910a, e);
            }
        }
    }

    public TransferRecord(int i) {
        this.f11910a = i;
    }

    /* renamed from: a */
    public void m10720a(Cursor cursor) {
        this.f11910a = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
        this.f11911b = cursor.getInt(cursor.getColumnIndexOrThrow("main_upload_id"));
        this.f11918i = TransferType.getType(cursor.getString(cursor.getColumnIndexOrThrow("type")));
        this.f11919j = TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow("state")));
        this.f11920k = cursor.getString(cursor.getColumnIndexOrThrow("bucket_name"));
        this.f11921l = cursor.getString(cursor.getColumnIndexOrThrow("key"));
        cursor.getString(cursor.getColumnIndexOrThrow("version_id"));
        this.f11915f = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_total"));
        this.f11916g = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_current"));
        cursor.getLong(cursor.getColumnIndexOrThrow("speed"));
        cursor.getInt(cursor.getColumnIndexOrThrow("is_requester_pays"));
        this.f11912c = cursor.getInt(cursor.getColumnIndexOrThrow("is_multipart"));
        this.f11913d = cursor.getInt(cursor.getColumnIndexOrThrow("is_last_part"));
        cursor.getInt(cursor.getColumnIndexOrThrow("is_encrypted"));
        this.f11914e = cursor.getInt(cursor.getColumnIndexOrThrow("part_num"));
        this.f11924o = cursor.getString(cursor.getColumnIndexOrThrow("etag"));
        this.f11922m = cursor.getString(cursor.getColumnIndexOrThrow("file"));
        this.f11923n = cursor.getString(cursor.getColumnIndexOrThrow("multipart_id"));
        cursor.getLong(cursor.getColumnIndexOrThrow("range_start"));
        cursor.getLong(cursor.getColumnIndexOrThrow("range_last"));
        this.f11917h = cursor.getLong(cursor.getColumnIndexOrThrow("file_offset"));
        this.f11925p = cursor.getString(cursor.getColumnIndexOrThrow("header_content_type"));
        cursor.getString(cursor.getColumnIndexOrThrow("header_content_language"));
        this.f11926q = cursor.getString(cursor.getColumnIndexOrThrow("header_content_disposition"));
        this.f11927r = cursor.getString(cursor.getColumnIndexOrThrow("header_content_encoding"));
        this.f11928s = cursor.getString(cursor.getColumnIndexOrThrow("header_cache_control"));
        cursor.getString(cursor.getColumnIndexOrThrow("header_expire"));
        this.f11930u = JsonUtils.m10416a(cursor.getString(cursor.getColumnIndexOrThrow("user_metadata")));
        this.f11931v = cursor.getString(cursor.getColumnIndexOrThrow("expiration_time_rule_id"));
        this.f11932w = cursor.getString(cursor.getColumnIndexOrThrow("http_expires_date"));
        this.f11933x = cursor.getString(cursor.getColumnIndexOrThrow("sse_algorithm"));
        this.f11934y = cursor.getString(cursor.getColumnIndexOrThrow("kms_key"));
        this.f11935z = cursor.getString(cursor.getColumnIndexOrThrow("content_md5"));
        this.f11906A = cursor.getString(cursor.getColumnIndexOrThrow("canned_acl"));
        this.f11929t = cursor.getString(cursor.getColumnIndexOrThrow("header_storage_class"));
        this.f11907B = (TransferUtilityOptions) this.f11909D.fromJson(cursor.getString(cursor.getColumnIndexOrThrow("transfer_utility_options")), (Class<Object>) TransferUtilityOptions.class);
    }

    /* renamed from: b */
    public boolean m10713b(AmazonS3 aVar, TransferStatusUpdater transferStatusUpdater) {
        if (m10719a(this.f11919j) || TransferState.PAUSED.equals(this.f11919j) || TransferState.PENDING_PAUSE.equals(this.f11919j)) {
            return false;
        }
        transferStatusUpdater.m21420a(this.f11910a, TransferState.PENDING_PAUSE);
        if (m10714b()) {
            this.f11908C.cancel(true);
        }
        return true;
    }

    public String toString() {
        return "[id:" + this.f11910a + ",bucketName:" + this.f11920k + ",key:" + this.f11921l + ",file:" + this.f11922m + ",type:" + this.f11918i + ",bytesTotal:" + this.f11915f + ",bytesCurrent:" + this.f11916g + ",fileOffset:" + this.f11917h + ",state:" + this.f11919j + ",cannedAcl:" + this.f11906A + ",mainUploadId:" + this.f11911b + ",isMultipart:" + this.f11912c + ",isLastPart:" + this.f11913d + ",partNumber:" + this.f11914e + ",multipartId:" + this.f11923n + ",eTag:" + this.f11924o + ",storageClass:" + this.f11929t + ",userMetadata:" + this.f11930u.toString() + ",transferUtilityOptions:" + this.f11909D.toJson(this.f11907B) + "]";
    }

    /* renamed from: b */
    public boolean m10714b() {
        Future<?> future = this.f11908C;
        return future != null && !future.isDone();
    }

    /* renamed from: a */
    public boolean m10715a(AmazonS3 aVar, TransferDBUtil dVar, TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        if (m10714b() || !m10721a() || !m10718a(transferStatusUpdater, connectivityManager)) {
            return false;
        }
        if (this.f11918i.equals(TransferType.DOWNLOAD)) {
            this.f11908C = TransferThreadPool.m10703a(new DownloadTask(this, aVar, transferStatusUpdater));
            return true;
        }
        this.f11908C = TransferThreadPool.m10703a(new UploadTask(this, aVar, dVar, transferStatusUpdater));
        return true;
    }

    /* renamed from: a */
    public boolean m10716a(AmazonS3 aVar, TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        boolean a = m10718a(transferStatusUpdater, connectivityManager);
        boolean z = false;
        if (!a && !m10719a(this.f11919j)) {
            z = true;
            if (m10714b()) {
                this.f11908C.cancel(true);
            }
        }
        return z;
    }

    /* renamed from: a */
    public boolean m10717a(AmazonS3 aVar, TransferStatusUpdater transferStatusUpdater) {
        if (m10719a(this.f11919j)) {
            return false;
        }
        transferStatusUpdater.m21420a(this.f11910a, TransferState.PENDING_CANCEL);
        if (m10714b()) {
            this.f11908C.cancel(true);
        }
        if (TransferType.UPLOAD.equals(this.f11918i) && this.f11912c == 1) {
            new Thread(new RunnableC3927a(aVar)).start();
        } else if (TransferType.DOWNLOAD.equals(this.f11918i)) {
            new File(this.f11922m).delete();
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m10719a(TransferState transferState) {
        return TransferState.COMPLETED.equals(transferState) || TransferState.FAILED.equals(transferState) || TransferState.CANCELED.equals(transferState);
    }

    /* renamed from: a */
    public final boolean m10721a() {
        return this.f11914e == 0 && !TransferState.COMPLETED.equals(this.f11919j);
    }

    /* renamed from: a */
    public final boolean m10718a(TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        TransferUtilityOptions transferUtilityOptions;
        if (connectivityManager == null || (transferUtilityOptions = this.f11907B) == null || transferUtilityOptions.getTransferNetworkConnectionType().isConnected(connectivityManager)) {
            return true;
        }
        Log cVar = f11905E;
        cVar.mo10789b("Network Connection " + this.f11907B.getTransferNetworkConnectionType() + " is not available.");
        transferStatusUpdater.m21420a(this.f11910a, TransferState.WAITING_FOR_NETWORK);
        return false;
    }
}
