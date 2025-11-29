package e.a.r.a.a;

import android.database.Cursor;
import android.net.ConnectivityManager;
import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferType;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtilityOptions;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.google.gson.Gson;
import e.a.o.c;
import e.a.w.t.e;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Future;

/* compiled from: TransferRecord.java */
/* loaded from: classes.dex */
public class h {
    public static final c E = LogFactory.a(h.class);
    public String A;
    public TransferUtilityOptions B;
    public Future<?> C;
    public Gson D = new Gson();

    /* renamed from: a  reason: collision with root package name */
    public int f7685a;

    /* renamed from: b  reason: collision with root package name */
    public int f7686b;

    /* renamed from: c  reason: collision with root package name */
    public int f7687c;

    /* renamed from: d  reason: collision with root package name */
    public int f7688d;

    /* renamed from: e  reason: collision with root package name */
    public int f7689e;

    /* renamed from: f  reason: collision with root package name */
    public long f7690f;

    /* renamed from: g  reason: collision with root package name */
    public long f7691g;

    /* renamed from: h  reason: collision with root package name */
    public long f7692h;

    /* renamed from: i  reason: collision with root package name */
    public TransferType f7693i;
    public TransferState j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;
    public String t;
    public Map<String, String> u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    /* compiled from: TransferRecord.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.a.u.a.a f7694b;

        public a(e.a.u.a.a aVar) {
            this.f7694b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f7694b.a(new AbortMultipartUploadRequest(h.this.k, h.this.l, h.this.n));
                c cVar = h.E;
                cVar.a("Successfully clean up multipart upload: " + h.this.f7685a);
            } catch (AmazonClientException e2) {
                c cVar2 = h.E;
                cVar2.a("Failed to abort multiplart upload: " + h.this.f7685a, e2);
            }
        }
    }

    public h(int i2) {
        this.f7685a = i2;
    }

    public void a(Cursor cursor) {
        this.f7685a = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
        this.f7686b = cursor.getInt(cursor.getColumnIndexOrThrow("main_upload_id"));
        this.f7693i = TransferType.getType(cursor.getString(cursor.getColumnIndexOrThrow("type")));
        this.j = TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow("state")));
        this.k = cursor.getString(cursor.getColumnIndexOrThrow("bucket_name"));
        this.l = cursor.getString(cursor.getColumnIndexOrThrow("key"));
        cursor.getString(cursor.getColumnIndexOrThrow("version_id"));
        this.f7690f = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_total"));
        this.f7691g = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_current"));
        cursor.getLong(cursor.getColumnIndexOrThrow("speed"));
        cursor.getInt(cursor.getColumnIndexOrThrow("is_requester_pays"));
        this.f7687c = cursor.getInt(cursor.getColumnIndexOrThrow("is_multipart"));
        this.f7688d = cursor.getInt(cursor.getColumnIndexOrThrow("is_last_part"));
        cursor.getInt(cursor.getColumnIndexOrThrow("is_encrypted"));
        this.f7689e = cursor.getInt(cursor.getColumnIndexOrThrow("part_num"));
        this.o = cursor.getString(cursor.getColumnIndexOrThrow("etag"));
        this.m = cursor.getString(cursor.getColumnIndexOrThrow("file"));
        this.n = cursor.getString(cursor.getColumnIndexOrThrow("multipart_id"));
        cursor.getLong(cursor.getColumnIndexOrThrow("range_start"));
        cursor.getLong(cursor.getColumnIndexOrThrow("range_last"));
        this.f7692h = cursor.getLong(cursor.getColumnIndexOrThrow("file_offset"));
        this.p = cursor.getString(cursor.getColumnIndexOrThrow("header_content_type"));
        cursor.getString(cursor.getColumnIndexOrThrow("header_content_language"));
        this.q = cursor.getString(cursor.getColumnIndexOrThrow("header_content_disposition"));
        this.r = cursor.getString(cursor.getColumnIndexOrThrow("header_content_encoding"));
        this.s = cursor.getString(cursor.getColumnIndexOrThrow("header_cache_control"));
        cursor.getString(cursor.getColumnIndexOrThrow("header_expire"));
        this.u = e.a(cursor.getString(cursor.getColumnIndexOrThrow("user_metadata")));
        this.v = cursor.getString(cursor.getColumnIndexOrThrow("expiration_time_rule_id"));
        this.w = cursor.getString(cursor.getColumnIndexOrThrow("http_expires_date"));
        this.x = cursor.getString(cursor.getColumnIndexOrThrow("sse_algorithm"));
        this.y = cursor.getString(cursor.getColumnIndexOrThrow("kms_key"));
        this.z = cursor.getString(cursor.getColumnIndexOrThrow("content_md5"));
        this.A = cursor.getString(cursor.getColumnIndexOrThrow("canned_acl"));
        this.t = cursor.getString(cursor.getColumnIndexOrThrow("header_storage_class"));
        this.B = (TransferUtilityOptions) this.D.fromJson(cursor.getString(cursor.getColumnIndexOrThrow("transfer_utility_options")), (Class<Object>) TransferUtilityOptions.class);
    }

    public boolean b(e.a.u.a.a aVar, TransferStatusUpdater transferStatusUpdater) {
        if (a(this.j) || TransferState.PAUSED.equals(this.j) || TransferState.PENDING_PAUSE.equals(this.j)) {
            return false;
        }
        transferStatusUpdater.a(this.f7685a, TransferState.PENDING_PAUSE);
        if (b()) {
            this.C.cancel(true);
        }
        return true;
    }

    public String toString() {
        return "[id:" + this.f7685a + ",bucketName:" + this.k + ",key:" + this.l + ",file:" + this.m + ",type:" + this.f7693i + ",bytesTotal:" + this.f7690f + ",bytesCurrent:" + this.f7691g + ",fileOffset:" + this.f7692h + ",state:" + this.j + ",cannedAcl:" + this.A + ",mainUploadId:" + this.f7686b + ",isMultipart:" + this.f7687c + ",isLastPart:" + this.f7688d + ",partNumber:" + this.f7689e + ",multipartId:" + this.n + ",eTag:" + this.o + ",storageClass:" + this.t + ",userMetadata:" + this.u.toString() + ",transferUtilityOptions:" + this.D.toJson(this.B) + "]";
    }

    public boolean b() {
        Future<?> future = this.C;
        return future != null && !future.isDone();
    }

    public boolean a(e.a.u.a.a aVar, d dVar, TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        if (b() || !a() || !a(transferStatusUpdater, connectivityManager)) {
            return false;
        }
        if (this.f7693i.equals(TransferType.DOWNLOAD)) {
            this.C = j.a(new e.a.r.a.a.a(this, aVar, transferStatusUpdater));
            return true;
        }
        this.C = j.a(new m(this, aVar, dVar, transferStatusUpdater));
        return true;
    }

    public boolean a(e.a.u.a.a aVar, TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        boolean a2 = a(transferStatusUpdater, connectivityManager);
        boolean z = false;
        if (!a2 && !a(this.j)) {
            z = true;
            if (b()) {
                this.C.cancel(true);
            }
        }
        return z;
    }

    public boolean a(e.a.u.a.a aVar, TransferStatusUpdater transferStatusUpdater) {
        if (a(this.j)) {
            return false;
        }
        transferStatusUpdater.a(this.f7685a, TransferState.PENDING_CANCEL);
        if (b()) {
            this.C.cancel(true);
        }
        if (TransferType.UPLOAD.equals(this.f7693i) && this.f7687c == 1) {
            new Thread(new a(aVar)).start();
        } else if (TransferType.DOWNLOAD.equals(this.f7693i)) {
            new File(this.m).delete();
        }
        return true;
    }

    public final boolean a(TransferState transferState) {
        return TransferState.COMPLETED.equals(transferState) || TransferState.FAILED.equals(transferState) || TransferState.CANCELED.equals(transferState);
    }

    public final boolean a() {
        return this.f7689e == 0 && !TransferState.COMPLETED.equals(this.j);
    }

    public final boolean a(TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        TransferUtilityOptions transferUtilityOptions;
        if (connectivityManager == null || (transferUtilityOptions = this.B) == null || transferUtilityOptions.getTransferNetworkConnectionType().isConnected(connectivityManager)) {
            return true;
        }
        c cVar = E;
        cVar.b("Network Connection " + this.B.getTransferNetworkConnectionType() + " is not available.");
        transferStatusUpdater.a(this.f7685a, TransferState.WAITING_FOR_NETWORK);
        return false;
    }
}
