package p067e.p068a.p084r.p085a.p086a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferType;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityOptions;
import com.amazonaws.services.p010s3.model.CannedAccessControlList;
import com.amazonaws.services.p010s3.model.ObjectMetadata;
import com.amazonaws.services.p010s3.model.UploadPartRequest;
import com.google.gson.Gson;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p067e.p068a.p075o.Log;
import p067e.p068a.p089u.p090a.p093f.PartETag;
import p067e.p068a.p097w.p098t.JsonUtils;

/* renamed from: e.a.r.a.a.d */
/* loaded from: classes.dex */
public class TransferDBUtil {

    /* renamed from: b */
    public static final Log f11890b = LogFactory.m21444a(TransferDBUtil.class);

    /* renamed from: c */
    public static final Object f11891c = new Object();

    /* renamed from: d */
    public static TransferDBBase f11892d;

    /* renamed from: a */
    public Gson f11893a = new Gson();

    public TransferDBUtil(Context context) {
        synchronized (f11891c) {
            if (f11892d == null) {
                f11892d = new TransferDBBase(context);
            }
        }
    }

    /* renamed from: a */
    public int m10742a(ContentValues[] contentValuesArr) {
        TransferDBBase cVar = f11892d;
        return cVar.m10754a(cVar.m10752b(), contentValuesArr);
    }

    /* renamed from: b */
    public Uri m10739b(TransferType transferType, String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferUtilityOptions transferUtilityOptions) {
        ContentValues a = m10747a(transferType, str, str2, file, objectMetadata, cannedAccessControlList, transferUtilityOptions);
        TransferDBBase cVar = f11892d;
        return cVar.m10757a(cVar.m10752b(), a);
    }

    /* renamed from: c */
    public int m10737c(int i, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("multipart_id", str);
        return f11892d.m10756a(m10736d(i), contentValues, null, null);
    }

    /* renamed from: d */
    public Uri m10736d(int i) {
        return Uri.parse(f11892d.m10752b() + "/" + i);
    }

    /* renamed from: e */
    public TransferRecord m10735e(int i) {
        Throwable th;
        Cursor cursor;
        TransferRecord hVar = null;
        try {
            cursor = m10732h(i);
            try {
                if (cursor.moveToFirst()) {
                    hVar = new TransferRecord(i);
                    hVar.m10720a(cursor);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return hVar;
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

    /* renamed from: f */
    public long m10734f(int i) {
        Cursor cursor = null;
        try {
            cursor = f11892d.m10753a(m10738c(i), null, null, null, null);
            long j = 0;
            while (cursor.moveToNext()) {
                if (TransferState.PART_COMPLETED.equals(TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow("state"))))) {
                    j += cursor.getLong(cursor.getColumnIndexOrThrow("bytes_total"));
                }
            }
            return j;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: g */
    public List<PartETag> m10733g(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = f11892d.m10753a(m10738c(i), null, null, null, null);
            while (cursor.moveToNext()) {
                arrayList.add(new PartETag(cursor.getInt(cursor.getColumnIndexOrThrow("part_num")), cursor.getString(cursor.getColumnIndexOrThrow("etag"))));
            }
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: h */
    public Cursor m10732h(int i) {
        return f11892d.m10753a(m10736d(i), null, null, null, null);
    }

    /* renamed from: a */
    public int m10744a(TransferRecord hVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(hVar.f11910a));
        contentValues.put("state", hVar.f11919j.toString());
        contentValues.put("bytes_total", Long.valueOf(hVar.f11915f));
        contentValues.put("bytes_current", Long.valueOf(hVar.f11916g));
        return f11892d.m10756a(m10736d(hVar.f11910a), contentValues, null, null);
    }

    /* renamed from: b */
    public int m10740b(int i, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("etag", str);
        return f11892d.m10756a(m10736d(i), contentValues, null, null);
    }

    /* renamed from: c */
    public Uri m10738c(int i) {
        return Uri.parse(f11892d.m10752b() + "/part/" + i);
    }

    /* renamed from: b */
    public int m10741b(int i) {
        return f11892d.m10755a(m10736d(i), null, null);
    }

    /* renamed from: a */
    public int m10750a(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("bytes_current", Long.valueOf(j));
        return f11892d.m10756a(m10736d(i), contentValues, null, null);
    }

    /* renamed from: a */
    public int m10749a(int i, TransferState transferState) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("state", transferState.toString());
        if (TransferState.FAILED.equals(transferState)) {
            return f11892d.m10756a(m10736d(i), contentValues, "state not in (?,?,?,?,?) ", new String[]{TransferState.COMPLETED.toString(), TransferState.PENDING_NETWORK_DISCONNECT.toString(), TransferState.PAUSED.toString(), TransferState.CANCELED.toString(), TransferState.WAITING_FOR_NETWORK.toString()});
        }
        return f11892d.m10756a(m10736d(i), contentValues, null, null);
    }

    /* renamed from: a */
    public Cursor m10746a(TransferType transferType, TransferState[] transferStateArr) {
        String[] strArr;
        String str;
        int length = transferStateArr.length;
        String a = m10751a(length);
        int i = 0;
        if (transferType == TransferType.ANY) {
            str = "state in (" + a + ")";
            String[] strArr2 = new String[length];
            while (i < length) {
                strArr2[i] = transferStateArr[i].toString();
                i++;
            }
            strArr = strArr2;
        } else {
            str = "state in (" + a + ") and type=?";
            String[] strArr3 = new String[length + 1];
            while (i < length) {
                strArr3[i] = transferStateArr[i].toString();
                i++;
            }
            strArr3[i] = transferType.toString();
            strArr = strArr3;
        }
        TransferDBBase cVar = f11892d;
        return cVar.m10753a(cVar.m10752b(), null, str, strArr, null);
    }

    /* renamed from: a */
    public List<UploadPartRequest> m10748a(int i, String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = f11892d.m10753a(m10738c(i), null, null, null, null);
            while (cursor.moveToNext()) {
                if (!TransferState.PART_COMPLETED.equals(TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow("state"))))) {
                    UploadPartRequest withPartSize = new UploadPartRequest().withId(cursor.getInt(cursor.getColumnIndexOrThrow("_id"))).withMainUploadId(cursor.getInt(cursor.getColumnIndexOrThrow("main_upload_id"))).withBucketName(cursor.getString(cursor.getColumnIndexOrThrow("bucket_name"))).withKey(cursor.getString(cursor.getColumnIndexOrThrow("key"))).withUploadId(str).withFile(new File(cursor.getString(cursor.getColumnIndexOrThrow("file")))).withFileOffset(cursor.getLong(cursor.getColumnIndexOrThrow("file_offset"))).withPartNumber(cursor.getInt(cursor.getColumnIndexOrThrow("part_num"))).withPartSize(cursor.getLong(cursor.getColumnIndexOrThrow("bytes_total")));
                    boolean z = true;
                    if (1 != cursor.getInt(cursor.getColumnIndexOrThrow("is_last_part"))) {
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

    /* renamed from: a */
    public final String m10751a(int i) {
        if (i <= 0) {
            f11890b.mo10784d("Cannot create a string of 0 or less placeholders.");
            return null;
        }
        StringBuilder sb = new StringBuilder((i * 2) - 1);
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(",?");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public ContentValues m10743a(String str, String str2, File file, long j, int i, String str3, long j2, int i2, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferUtilityOptions transferUtilityOptions) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", TransferType.UPLOAD.toString());
        contentValues.put("state", TransferState.WAITING.toString());
        contentValues.put("bucket_name", str);
        contentValues.put("key", str2);
        contentValues.put("file", file.getAbsolutePath());
        contentValues.put("bytes_current", (Long) 0L);
        contentValues.put("bytes_total", Long.valueOf(j2));
        contentValues.put("is_multipart", (Integer) 1);
        contentValues.put("part_num", Integer.valueOf(i));
        contentValues.put("file_offset", Long.valueOf(j));
        contentValues.put("multipart_id", str3);
        contentValues.put("is_last_part", Integer.valueOf(i2));
        contentValues.put("is_encrypted", (Integer) 0);
        contentValues.putAll(m10745a(objectMetadata));
        if (cannedAccessControlList != null) {
            contentValues.put("canned_acl", cannedAccessControlList.toString());
        }
        if (transferUtilityOptions != null) {
            contentValues.put("transfer_utility_options", this.f11893a.toJson(transferUtilityOptions));
        }
        return contentValues;
    }

    /* renamed from: a */
    public final ContentValues m10745a(ObjectMetadata objectMetadata) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_metadata", JsonUtils.m10415a(objectMetadata.getUserMetadata()));
        contentValues.put("header_content_type", objectMetadata.getContentType());
        contentValues.put("header_content_encoding", objectMetadata.getContentEncoding());
        contentValues.put("header_cache_control", objectMetadata.getCacheControl());
        contentValues.put("content_md5", objectMetadata.getContentMD5());
        contentValues.put("header_content_disposition", objectMetadata.getContentDisposition());
        contentValues.put("sse_algorithm", objectMetadata.getSSEAlgorithm());
        contentValues.put("kms_key", objectMetadata.getSSEAwsKmsKeyId());
        contentValues.put("expiration_time_rule_id", objectMetadata.getExpirationTimeRuleId());
        if (objectMetadata.getHttpExpiresDate() != null) {
            contentValues.put("http_expires_date", String.valueOf(objectMetadata.getHttpExpiresDate().getTime()));
        }
        if (objectMetadata.getStorageClass() != null) {
            contentValues.put("header_storage_class", objectMetadata.getStorageClass());
        }
        return contentValues;
    }

    /* renamed from: a */
    public final ContentValues m10747a(TransferType transferType, String str, String str2, File file, ObjectMetadata objectMetadata, CannedAccessControlList cannedAccessControlList, TransferUtilityOptions transferUtilityOptions) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", transferType.toString());
        contentValues.put("state", TransferState.WAITING.toString());
        contentValues.put("bucket_name", str);
        contentValues.put("key", str2);
        contentValues.put("file", file.getAbsolutePath());
        long j = 0;
        contentValues.put("bytes_current", (Long) 0L);
        if (transferType.equals(TransferType.UPLOAD)) {
            if (file != null) {
                j = file.length();
            }
            contentValues.put("bytes_total", Long.valueOf(j));
        }
        contentValues.put("is_multipart", (Integer) 0);
        contentValues.put("part_num", (Integer) 0);
        contentValues.put("is_encrypted", (Integer) 0);
        contentValues.putAll(m10745a(objectMetadata));
        if (cannedAccessControlList != null) {
            contentValues.put("canned_acl", cannedAccessControlList.toString());
        }
        if (transferUtilityOptions != null) {
            contentValues.put("transfer_utility_options", this.f11893a.toJson(transferUtilityOptions));
        }
        return contentValues;
    }
}
