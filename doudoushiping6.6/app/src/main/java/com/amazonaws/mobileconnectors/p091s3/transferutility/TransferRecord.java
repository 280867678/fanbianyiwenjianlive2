package com.amazonaws.mobileconnectors.p091s3.transferutility;

import android.database.Cursor;
import android.net.ConnectivityManager;
import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.util.json.JsonUtils;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferRecord */
/* loaded from: classes2.dex */
public class TransferRecord {

    /* renamed from: K */
    private static final Log f7564K = LogFactory.m65837a(TransferRecord.class);

    /* renamed from: A */
    public String f7565A;

    /* renamed from: B */
    public String f7566B;

    /* renamed from: C */
    public Map<String, String> f7567C;

    /* renamed from: D */
    public String f7568D;

    /* renamed from: E */
    public String f7569E;

    /* renamed from: F */
    public String f7570F;

    /* renamed from: G */
    public String f7571G;

    /* renamed from: H */
    public String f7572H;

    /* renamed from: I */
    public String f7573I;

    /* renamed from: J */
    public TransferUtilityOptions f7574J;

    /* renamed from: L */
    private Future<?> f7575L;

    /* renamed from: M */
    private Gson f7576M = new Gson();

    /* renamed from: a */
    public int f7577a;

    /* renamed from: b */
    public int f7578b;

    /* renamed from: c */
    public int f7579c;

    /* renamed from: d */
    public int f7580d;

    /* renamed from: e */
    public int f7581e;

    /* renamed from: f */
    public int f7582f;

    /* renamed from: g */
    public int f7583g;

    /* renamed from: h */
    public long f7584h;

    /* renamed from: i */
    public long f7585i;

    /* renamed from: j */
    public long f7586j;

    /* renamed from: k */
    public long f7587k;

    /* renamed from: l */
    public long f7588l;

    /* renamed from: m */
    public long f7589m;

    /* renamed from: n */
    public TransferType f7590n;

    /* renamed from: o */
    public TransferState f7591o;

    /* renamed from: p */
    public String f7592p;

    /* renamed from: q */
    public String f7593q;

    /* renamed from: r */
    public String f7594r;

    /* renamed from: s */
    public String f7595s;

    /* renamed from: t */
    public String f7596t;

    /* renamed from: u */
    public String f7597u;

    /* renamed from: v */
    public String f7598v;

    /* renamed from: w */
    public String f7599w;

    /* renamed from: x */
    public String f7600x;

    /* renamed from: y */
    public String f7601y;

    /* renamed from: z */
    public String f7602z;

    public TransferRecord(int i) {
        this.f7577a = i;
    }

    /* renamed from: a */
    public void m64693a(Cursor cursor) {
        this.f7577a = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7658b));
        this.f7578b = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7659c));
        this.f7590n = TransferType.getType(cursor.getString(cursor.getColumnIndexOrThrow("type")));
        this.f7591o = TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7661e)));
        this.f7592p = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7662f));
        this.f7593q = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7663g));
        this.f7594r = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7677u));
        this.f7584h = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7664h));
        this.f7585i = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7665i));
        this.f7586j = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7676t));
        this.f7579c = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7679w));
        this.f7580d = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7668l));
        this.f7581e = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7669m));
        this.f7582f = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7675s));
        this.f7583g = cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7670n));
        this.f7597u = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7672p));
        this.f7595s = cursor.getString(cursor.getColumnIndexOrThrow("file"));
        this.f7596t = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7671o));
        this.f7587k = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7673q));
        this.f7588l = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7674r));
        this.f7589m = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7667k));
        this.f7598v = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7680x));
        this.f7599w = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7681y));
        this.f7600x = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7682z));
        this.f7601y = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7640A));
        this.f7602z = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7641B));
        this.f7565A = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7678v));
        this.f7567C = JsonUtils.m61771a(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7647H)));
        this.f7568D = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7643D));
        this.f7569E = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7644E));
        this.f7570F = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7645F));
        this.f7571G = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7648I));
        this.f7572H = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7646G));
        this.f7573I = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7649J));
        this.f7566B = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7642C));
        this.f7574J = (TransferUtilityOptions) this.f7576M.fromJson(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7650K)), (Class<Object>) TransferUtilityOptions.class);
    }

    /* renamed from: a */
    public boolean m64690a(AmazonS3 amazonS3, TransferDBUtil transferDBUtil, TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        if (m64695a() || !m64685c() || !m64691a(transferStatusUpdater, connectivityManager)) {
            return false;
        }
        if (this.f7590n.equals(TransferType.DOWNLOAD)) {
            this.f7575L = TransferThreadPool.m64661a(new DownloadTask(this, amazonS3, transferStatusUpdater));
            return true;
        }
        this.f7575L = TransferThreadPool.m64661a(new UploadTask(this, amazonS3, transferDBUtil, transferStatusUpdater));
        return true;
    }

    /* renamed from: a */
    public boolean m64689a(AmazonS3 amazonS3, TransferStatusUpdater transferStatusUpdater) {
        if (m64692a(this.f7591o) || TransferState.PAUSED.equals(this.f7591o) || TransferState.PENDING_PAUSE.equals(this.f7591o)) {
            return false;
        }
        transferStatusUpdater.m64680a(this.f7577a, TransferState.PENDING_PAUSE);
        if (m64695a()) {
            this.f7575L.cancel(true);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m64688a(AmazonS3 amazonS3, TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        boolean a = m64691a(transferStatusUpdater, connectivityManager);
        boolean z = false;
        if (!a && !m64692a(this.f7591o)) {
            z = true;
            if (m64695a()) {
                this.f7575L.cancel(true);
            }
        }
        return z;
    }

    /* renamed from: b */
    public boolean m64686b(final AmazonS3 amazonS3, TransferStatusUpdater transferStatusUpdater) {
        if (m64692a(this.f7591o)) {
            return false;
        }
        transferStatusUpdater.m64680a(this.f7577a, TransferState.PENDING_CANCEL);
        if (m64695a()) {
            this.f7575L.cancel(true);
        }
        if (TransferType.UPLOAD.equals(this.f7590n) && this.f7580d == 1) {
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferRecord.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        amazonS3.mo63282a(new AbortMultipartUploadRequest(TransferRecord.this.f7592p, TransferRecord.this.f7593q, TransferRecord.this.f7596t));
                        Log log = TransferRecord.f7564K;
                        log.mo65850b("Successfully clean up multipart upload: " + TransferRecord.this.f7577a);
                    } catch (AmazonClientException e) {
                        Log log2 = TransferRecord.f7564K;
                        log2.mo65849b("Failed to abort multiplart upload: " + TransferRecord.this.f7577a, e);
                    }
                }
            }).start();
        } else if (TransferType.DOWNLOAD.equals(this.f7590n)) {
            new File(this.f7595s).delete();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m64695a() {
        Future<?> future = this.f7575L;
        return future != null && !future.isDone();
    }

    /* renamed from: a */
    void m64694a(long j) throws InterruptedException, ExecutionException, TimeoutException {
        if (m64695a()) {
            this.f7575L.get(j, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: a */
    private boolean m64692a(TransferState transferState) {
        return TransferState.COMPLETED.equals(transferState) || TransferState.FAILED.equals(transferState) || TransferState.CANCELED.equals(transferState);
    }

    /* renamed from: c */
    private boolean m64685c() {
        return this.f7583g == 0 && !TransferState.COMPLETED.equals(this.f7591o);
    }

    public String toString() {
        return "[id:" + this.f7577a + C16737c.f52602r + "bucketName:" + this.f7592p + C16737c.f52602r + "key:" + this.f7593q + C16737c.f52602r + "file:" + this.f7595s + C16737c.f52602r + "type:" + this.f7590n + C16737c.f52602r + "bytesTotal:" + this.f7584h + C16737c.f52602r + "bytesCurrent:" + this.f7585i + C16737c.f52602r + "fileOffset:" + this.f7589m + C16737c.f52602r + "state:" + this.f7591o + C16737c.f52602r + "cannedAcl:" + this.f7573I + C16737c.f52602r + "mainUploadId:" + this.f7578b + C16737c.f52602r + "isMultipart:" + this.f7580d + C16737c.f52602r + "isLastPart:" + this.f7581e + C16737c.f52602r + "partNumber:" + this.f7583g + C16737c.f52602r + "multipartId:" + this.f7596t + C16737c.f52602r + "eTag:" + this.f7597u + C16737c.f52602r + "storageClass:" + this.f7566B + C16737c.f52602r + "userMetadata:" + this.f7567C.toString() + C16737c.f52602r + "transferUtilityOptions:" + this.f7576M.toJson(this.f7574J) + "]";
    }

    /* renamed from: a */
    private boolean m64691a(TransferStatusUpdater transferStatusUpdater, ConnectivityManager connectivityManager) {
        TransferUtilityOptions transferUtilityOptions;
        if (connectivityManager == null || (transferUtilityOptions = this.f7574J) == null || transferUtilityOptions.getTransferNetworkConnectionType().isConnected(connectivityManager)) {
            return true;
        }
        Log log = f7564K;
        log.mo65847c("Network Connection " + this.f7574J.getTransferNetworkConnectionType() + " is not available.");
        transferStatusUpdater.m64680a(this.f7577a, TransferState.WAITING_FOR_NETWORK);
        return false;
    }
}
