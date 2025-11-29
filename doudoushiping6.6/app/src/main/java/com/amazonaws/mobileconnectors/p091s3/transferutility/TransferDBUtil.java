package com.amazonaws.mobileconnectors.p091s3.transferutility;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.model.CannedAccessControlList;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PartETag;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.util.json.JsonUtils;
import com.google.gson.Gson;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferDBUtil */
/* loaded from: classes2.dex */
class TransferDBUtil {

    /* renamed from: b */
    private static final String f7537b = ",?";

    /* renamed from: d */
    private static TransferDBBase f7539d;

    /* renamed from: e */
    private Gson f7540e = new Gson();

    /* renamed from: a */
    private static final Log f7536a = LogFactory.m65837a(TransferDBUtil.class);

    /* renamed from: c */
    private static final Object f7538c = new Object();

    public TransferDBUtil(Context context) {
        synchronized (f7538c) {
            if (f7539d == null) {
                f7539d = new TransferDBBase(context);
            }
        }
    }

    /* renamed from: a */
    public void m64757a() {
        synchronized (f7538c) {
            if (f7539d != null) {
                f7539d.m64761b();
            }
        }
    }

    /* renamed from: a */
    public Uri m64741a(String str, String str2, File file, long j, int i, String str3, long j2, int i2, TransferUtilityOptions transferUtilityOptions) {
        ContentValues a = m64740a(str, str2, file, j, i, str3, j2, i2, new ObjectMetadata(), null, transferUtilityOptions);
        TransferDBBase transferDBBase = f7539d;
        return transferDBBase.m64766a(transferDBBase.m64760c(), a);
    }

    /* renamed from: a */
    public Uri m64745a(TransferType transferType, String str, String str2, File file, ObjectMetadata objectMetadata, TransferUtilityOptions transferUtilityOptions) {
        return m64744a(transferType, str, str2, file, objectMetadata, null, transferUtilityOptions);
    }

    /* renamed from: a */
    public Uri m64744a(TransferType transferType, String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferUtilityOptions transferUtilityOptions) {
        ContentValues b = m64732b(transferType, str, str2, file, objectMetadata, cannedAccessControlList, transferUtilityOptions);
        TransferDBBase transferDBBase = f7539d;
        return transferDBBase.m64766a(transferDBBase.m64760c(), b);
    }

    /* renamed from: a */
    public Uri m64746a(TransferType transferType, String str, String str2, File file, TransferUtilityOptions transferUtilityOptions) {
        return m64745a(transferType, str, str2, file, new ObjectMetadata(), transferUtilityOptions);
    }

    /* renamed from: a */
    public int m64739a(ContentValues[] contentValuesArr) {
        TransferDBBase transferDBBase = f7539d;
        return transferDBBase.m64763a(transferDBBase.m64760c(), contentValuesArr);
    }

    /* renamed from: a */
    public int m64750a(TransferRecord transferRecord) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7658b, Integer.valueOf(transferRecord.f7577a));
        contentValues.put(TransferTable.f7661e, transferRecord.f7591o.toString());
        contentValues.put(TransferTable.f7664h, Long.valueOf(transferRecord.f7584h));
        contentValues.put(TransferTable.f7665i, Long.valueOf(transferRecord.f7585i));
        return f7539d.m64765a(m64723f(transferRecord.f7577a), contentValues, null, null);
    }

    /* renamed from: a */
    public int m64754a(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7665i, Long.valueOf(j));
        return f7539d.m64765a(m64723f(i), contentValues, null, null);
    }

    /* renamed from: b */
    public int m64736b(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7664h, Long.valueOf(j));
        return f7539d.m64765a(m64723f(i), contentValues, null, null);
    }

    /* renamed from: a */
    public int m64753a(int i, TransferState transferState) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7661e, transferState.toString());
        if (TransferState.FAILED.equals(transferState)) {
            return f7539d.m64765a(m64723f(i), contentValues, "state not in (?,?,?,?,?) ", new String[]{TransferState.COMPLETED.toString(), TransferState.PENDING_NETWORK_DISCONNECT.toString(), TransferState.PAUSED.toString(), TransferState.CANCELED.toString(), TransferState.WAITING_FOR_NETWORK.toString()});
        }
        return f7539d.m64765a(m64723f(i), contentValues, null, null);
    }

    /* renamed from: b */
    public int m64735b(int i, TransferState transferState) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7661e, transferState.toString());
        TransferDBBase transferDBBase = f7539d;
        Uri c = transferDBBase.m64760c();
        return transferDBBase.m64765a(c, contentValues, "_id=" + i, null);
    }

    /* renamed from: a */
    public int m64752a(int i, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7671o, str);
        return f7539d.m64765a(m64723f(i), contentValues, null, null);
    }

    /* renamed from: b */
    public int m64734b(int i, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7672p, str);
        return f7539d.m64765a(m64723f(i), contentValues, null, null);
    }

    /* renamed from: b */
    public int m64738b() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7661e, TransferState.PENDING_NETWORK_DISCONNECT.toString());
        TransferDBBase transferDBBase = f7539d;
        return transferDBBase.m64765a(transferDBBase.m64760c(), contentValues, "state in (?,?,?)", new String[]{TransferState.IN_PROGRESS.toString(), TransferState.RESUMED_WAITING.toString(), TransferState.WAITING.toString()});
    }

    /* renamed from: c */
    public int m64731c() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7661e, TransferState.RESUMED_WAITING.toString());
        TransferDBBase transferDBBase = f7539d;
        return transferDBBase.m64765a(transferDBBase.m64760c(), contentValues, "state in (?,?)", new String[]{TransferState.PENDING_NETWORK_DISCONNECT.toString(), TransferState.WAITING_FOR_NETWORK.toString()});
    }

    /* renamed from: d */
    public int m64727d() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7661e, TransferState.PAUSED.toString());
        TransferDBBase transferDBBase = f7539d;
        return transferDBBase.m64765a(transferDBBase.m64760c(), contentValues, "state in (?,?,?,?)", new String[]{TransferState.IN_PROGRESS.toString(), TransferState.PENDING_PAUSE.toString(), TransferState.RESUMED_WAITING.toString(), TransferState.WAITING.toString()});
    }

    /* renamed from: a */
    public int m64748a(TransferType transferType) {
        String str;
        String[] strArr;
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7661e, TransferState.PENDING_PAUSE.toString());
        if (transferType == TransferType.ANY) {
            str = "state in (?,?,?)";
            strArr = new String[]{TransferState.IN_PROGRESS.toString(), TransferState.RESUMED_WAITING.toString(), TransferState.WAITING.toString()};
        } else {
            strArr = new String[]{TransferState.IN_PROGRESS.toString(), TransferState.RESUMED_WAITING.toString(), TransferState.WAITING.toString(), transferType.toString()};
            str = "state in (?,?,?) and type=?";
        }
        TransferDBBase transferDBBase = f7539d;
        return transferDBBase.m64765a(transferDBBase.m64760c(), contentValues, str, strArr);
    }

    /* renamed from: b */
    public int m64733b(TransferType transferType) {
        String str;
        String[] strArr;
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7661e, TransferState.PENDING_CANCEL.toString());
        if (transferType == TransferType.ANY) {
            str = "state in (?,?,?,?,?)";
            strArr = new String[]{TransferState.IN_PROGRESS.toString(), TransferState.RESUMED_WAITING.toString(), TransferState.WAITING.toString(), TransferState.PAUSED.toString(), TransferState.WAITING_FOR_NETWORK.toString()};
        } else {
            strArr = new String[]{TransferState.IN_PROGRESS.toString(), TransferState.RESUMED_WAITING.toString(), TransferState.WAITING.toString(), TransferState.PAUSED.toString(), TransferState.WAITING_FOR_NETWORK.toString(), transferType.toString()};
            str = "state in (?,?,?,?,?) and type=?";
        }
        TransferDBBase transferDBBase = f7539d;
        return transferDBBase.m64765a(transferDBBase.m64760c(), contentValues, str, strArr);
    }

    /* renamed from: c */
    public Cursor m64728c(TransferType transferType) {
        if (transferType == TransferType.ANY) {
            TransferDBBase transferDBBase = f7539d;
            return transferDBBase.m64762a(transferDBBase.m64760c(), null, null, null, null);
        }
        TransferDBBase transferDBBase2 = f7539d;
        return transferDBBase2.m64762a(transferDBBase2.m64760c(), null, "type=?", new String[]{transferType.toString()}, null);
    }

    /* renamed from: a */
    public Cursor m64747a(TransferType transferType, TransferState transferState) {
        if (transferType == TransferType.ANY) {
            return f7539d.m64762a(m64749a(transferState), null, null, null, null);
        }
        return f7539d.m64762a(m64749a(transferState), null, "type=?", new String[]{transferType.toString()}, null);
    }

    /* renamed from: a */
    public Cursor m64743a(TransferType transferType, TransferState[] transferStateArr) {
        String[] strArr;
        String str;
        int length = transferStateArr.length;
        String i = m64720i(length);
        int i2 = 0;
        if (transferType == TransferType.ANY) {
            str = "state in (" + i + ")";
            String[] strArr2 = new String[length];
            while (i2 < length) {
                strArr2[i2] = transferStateArr[i2].toString();
                i2++;
            }
            strArr = strArr2;
        } else {
            str = "state in (" + i + ") and type=?";
            String[] strArr3 = new String[length + 1];
            while (i2 < length) {
                strArr3[i2] = transferStateArr[i2].toString();
                i2++;
            }
            strArr3[i2] = transferType.toString();
            strArr = strArr3;
        }
        TransferDBBase transferDBBase = f7539d;
        return transferDBBase.m64762a(transferDBBase.m64760c(), null, str, strArr, null);
    }

    /* renamed from: a */
    public Cursor m64756a(int i) {
        return f7539d.m64762a(m64723f(i), null, null, null, null);
    }

    /* renamed from: b */
    public long m64737b(int i) {
        Cursor cursor = null;
        try {
            cursor = f7539d.m64762a(m64722g(i), null, null, null, null);
            long j = 0;
            while (cursor.moveToNext()) {
                if (TransferState.PART_COMPLETED.equals(TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7661e))))) {
                    j += cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7664h));
                }
            }
            return j;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
        r8 = r0.getLong(r0.getColumnIndexOrThrow(com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable.f7665i));
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long m64755a(int r8, int r9) {
        /*
            r7 = this;
            r0 = 0
            com.amazonaws.mobileconnectors.s3.transferutility.TransferDBBase r1 = com.amazonaws.mobileconnectors.p091s3.transferutility.TransferDBUtil.f7539d     // Catch: java.lang.Throwable -> L4a
            android.net.Uri r2 = r7.m64722g(r8)     // Catch: java.lang.Throwable -> L4a
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r0 = r1.m64762a(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4a
        Lf:
            boolean r8 = r0.moveToNext()     // Catch: java.lang.Throwable -> L4a
            if (r8 == 0) goto L42
            java.lang.String r8 = "part_num"
            int r8 = r0.getColumnIndexOrThrow(r8)     // Catch: java.lang.Throwable -> L4a
            int r8 = r0.getInt(r8)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r1 = "state"
            int r1 = r0.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r1 = r0.getString(r1)     // Catch: java.lang.Throwable -> L4a
            if (r8 != r9) goto Lf
            com.amazonaws.mobileconnectors.s3.transferutility.TransferState r8 = com.amazonaws.mobileconnectors.p091s3.transferutility.TransferState.PART_COMPLETED     // Catch: java.lang.Throwable -> L4a
            com.amazonaws.mobileconnectors.s3.transferutility.TransferState r1 = com.amazonaws.mobileconnectors.p091s3.transferutility.TransferState.getState(r1)     // Catch: java.lang.Throwable -> L4a
            boolean r8 = r8.equals(r1)     // Catch: java.lang.Throwable -> L4a
            if (r8 != 0) goto Lf
            java.lang.String r8 = "bytes_current"
            int r8 = r0.getColumnIndexOrThrow(r8)     // Catch: java.lang.Throwable -> L4a
            long r8 = r0.getLong(r8)     // Catch: java.lang.Throwable -> L4a
            goto L44
        L42:
            r8 = 0
        L44:
            if (r0 == 0) goto L49
            r0.close()
        L49:
            return r8
        L4a:
            r8 = move-exception
            if (r0 == 0) goto L50
            r0.close()
        L50:
            goto L52
        L51:
            throw r8
        L52:
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.p091s3.transferutility.TransferDBUtil.m64755a(int, int):long");
    }

    /* renamed from: c */
    public int m64730c(int i) {
        return f7539d.m64764a(m64723f(i), null, null);
    }

    /* renamed from: d */
    public List<PartETag> m64726d(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = f7539d.m64762a(m64722g(i), null, null, null, null);
            while (cursor.moveToNext()) {
                arrayList.add(new PartETag(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7670n)), cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7672p))));
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: c */
    public List<UploadPartRequest> m64729c(int i, String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = f7539d.m64762a(m64722g(i), null, null, null, null);
            while (cursor.moveToNext()) {
                if (!TransferState.PART_COMPLETED.equals(TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7661e))))) {
                    UploadPartRequest withPartSize = new UploadPartRequest().withId(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7658b))).withMainUploadId(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7659c))).withBucketName(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7662f))).withKey(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7663g))).withUploadId(str).withFile(new File(cursor.getString(cursor.getColumnIndexOrThrow("file")))).withFileOffset(cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7667k))).withPartNumber(cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7670n))).withPartSize(cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7664h)));
                    boolean z = true;
                    if (1 != cursor.getInt(cursor.getColumnIndexOrThrow(TransferTable.f7669m))) {
                        z = false;
                    }
                    arrayList.add(withPartSize.withLastPart(z));
                }
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: e */
    public boolean m64724e(int i) {
        Cursor cursor = null;
        try {
            cursor = f7539d.m64762a(m64722g(i), null, "state=?", new String[]{TransferState.WAITING_FOR_NETWORK.toString()}, null);
            return cursor.moveToNext();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: i */
    private String m64720i(int i) {
        if (i <= 0) {
            f7536a.mo65841e("Cannot create a string of 0 or less placeholders.");
            return null;
        }
        StringBuilder sb = new StringBuilder((i * 2) - 1);
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(f7537b);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public ContentValues m64740a(String str, String str2, File file, long j, int i, String str3, long j2, int i2, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferUtilityOptions transferUtilityOptions) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", TransferType.UPLOAD.toString());
        contentValues.put(TransferTable.f7661e, TransferState.WAITING.toString());
        contentValues.put(TransferTable.f7662f, str);
        contentValues.put(TransferTable.f7663g, str2);
        contentValues.put("file", file.getAbsolutePath());
        contentValues.put(TransferTable.f7665i, (Long) 0L);
        contentValues.put(TransferTable.f7664h, Long.valueOf(j2));
        contentValues.put(TransferTable.f7668l, (Integer) 1);
        contentValues.put(TransferTable.f7670n, Integer.valueOf(i));
        contentValues.put(TransferTable.f7667k, Long.valueOf(j));
        contentValues.put(TransferTable.f7671o, str3);
        contentValues.put(TransferTable.f7669m, Integer.valueOf(i2));
        contentValues.put(TransferTable.f7675s, (Integer) 0);
        contentValues.putAll(m64742a(objectMetadata));
        if (cannedAccessControlList != null) {
            contentValues.put(TransferTable.f7649J, cannedAccessControlList.toString());
        }
        if (transferUtilityOptions != null) {
            contentValues.put(TransferTable.f7650K, this.f7540e.toJson(transferUtilityOptions));
        }
        return contentValues;
    }

    /* renamed from: a */
    private ContentValues m64742a(ObjectMetadata objectMetadata) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TransferTable.f7647H, JsonUtils.m61770a(objectMetadata.getUserMetadata()));
        contentValues.put(TransferTable.f7680x, objectMetadata.getContentType());
        contentValues.put(TransferTable.f7640A, objectMetadata.getContentEncoding());
        contentValues.put(TransferTable.f7641B, objectMetadata.getCacheControl());
        contentValues.put(TransferTable.f7646G, objectMetadata.getContentMD5());
        contentValues.put(TransferTable.f7682z, objectMetadata.getContentDisposition());
        contentValues.put(TransferTable.f7645F, objectMetadata.getSSEAlgorithm());
        contentValues.put(TransferTable.f7648I, objectMetadata.getSSEAwsKmsKeyId());
        contentValues.put(TransferTable.f7643D, objectMetadata.getExpirationTimeRuleId());
        if (objectMetadata.getHttpExpiresDate() != null) {
            contentValues.put(TransferTable.f7644E, String.valueOf(objectMetadata.getHttpExpiresDate().getTime()));
        }
        if (objectMetadata.getStorageClass() != null) {
            contentValues.put(TransferTable.f7642C, objectMetadata.getStorageClass());
        }
        return contentValues;
    }

    /* renamed from: b */
    private ContentValues m64732b(TransferType transferType, String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferUtilityOptions transferUtilityOptions) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", transferType.toString());
        contentValues.put(TransferTable.f7661e, TransferState.WAITING.toString());
        contentValues.put(TransferTable.f7662f, str);
        contentValues.put(TransferTable.f7663g, str2);
        contentValues.put("file", file.getAbsolutePath());
        long j = 0;
        contentValues.put(TransferTable.f7665i, (Long) 0L);
        if (transferType.equals(TransferType.UPLOAD)) {
            if (file != null) {
                j = file.length();
            }
            contentValues.put(TransferTable.f7664h, Long.valueOf(j));
        }
        contentValues.put(TransferTable.f7668l, (Integer) 0);
        contentValues.put(TransferTable.f7670n, (Integer) 0);
        contentValues.put(TransferTable.f7675s, (Integer) 0);
        contentValues.putAll(m64742a(objectMetadata));
        if (cannedAccessControlList != null) {
            contentValues.put(TransferTable.f7649J, cannedAccessControlList.toString());
        }
        if (transferUtilityOptions != null) {
            contentValues.put(TransferTable.f7650K, this.f7540e.toJson(transferUtilityOptions));
        }
        return contentValues;
    }

    /* renamed from: e */
    public Uri m64725e() {
        return f7539d.m64760c();
    }

    /* renamed from: f */
    public Uri m64723f(int i) {
        return Uri.parse(f7539d.m64760c() + "/" + i);
    }

    /* renamed from: g */
    public Uri m64722g(int i) {
        return Uri.parse(f7539d.m64760c() + "/part/" + i);
    }

    /* renamed from: a */
    public Uri m64749a(TransferState transferState) {
        return Uri.parse(f7539d.m64760c() + "/state/" + transferState.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public TransferRecord m64721h(int i) {
        Throwable th;
        Cursor cursor;
        TransferRecord transferRecord = null;
        try {
            cursor = m64756a(i);
            try {
                if (cursor.moveToFirst()) {
                    transferRecord = new TransferRecord(i);
                    transferRecord.m64693a(cursor);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return transferRecord;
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
    static TransferDBBase m64751a(Context context) {
        TransferDBBase transferDBBase;
        synchronized (f7538c) {
            if (f7539d == null) {
                f7539d = new TransferDBBase(context);
            }
            transferDBBase = f7539d;
        }
        return transferDBBase;
    }
}
