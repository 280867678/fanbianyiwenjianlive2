package co.tinode.tinodesdk.account;

import android.content.ContentProviderOperation;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public class ContactOperations {
    private int mBackReference;
    private final BatchOperation mBatchOperation;
    private final Context mContext;
    private boolean mIsNewContact;
    private boolean mIsYieldAllowed;
    private long mRawContactId;
    private final ContentValues mValues;

    public static ContactOperations createNewContact(Context context, String str, String str2, BatchOperation batchOperation) {
        return new ContactOperations(context, str, str2, batchOperation);
    }

    public static ContactOperations updateExistingContact(Context context, long j, BatchOperation batchOperation) {
        return new ContactOperations(context, j, batchOperation);
    }

    public ContactOperations(Context context, BatchOperation batchOperation) {
        this.mValues = new ContentValues();
        this.mIsYieldAllowed = true;
        this.mContext = context;
        this.mBatchOperation = batchOperation;
    }

    public ContactOperations(Context context, String str, String str2, BatchOperation batchOperation) {
        this(context, batchOperation);
        this.mBackReference = this.mBatchOperation.size();
        this.mIsNewContact = true;
        this.mValues.put("sourceid", str);
        this.mValues.put("account_type", Utils.ACCOUNT_TYPE);
        this.mValues.put("account_name", str2);
        this.mBatchOperation.add(newInsertCpo(ContactsContract.RawContacts.CONTENT_URI, true).withValues(this.mValues).build());
    }

    public ContactOperations(Context context, long j, BatchOperation batchOperation) {
        this(context, batchOperation);
        this.mIsNewContact = false;
        this.mRawContactId = j;
    }

    public ContactOperations addName(String str, String str2, String str3) {
        this.mValues.clear();
        if (!TextUtils.isEmpty(str)) {
            this.mValues.put(Utils.DATA_PID, str);
            this.mValues.put("mimetype", "vnd.android.cursor.item/name");
        } else {
            if (!TextUtils.isEmpty(str2)) {
                this.mValues.put(Utils.DATA_SUMMARY, str2);
                this.mValues.put("mimetype", "vnd.android.cursor.item/name");
            }
            if (!TextUtils.isEmpty(str3)) {
                this.mValues.put(Utils.DATA_DETAIL, str3);
                this.mValues.put("mimetype", "vnd.android.cursor.item/name");
            }
        }
        if (this.mValues.size() > 0) {
            addInsertOp();
        }
        return this;
    }

    public ContactOperations addEmail(String str) {
        this.mValues.clear();
        if (!TextUtils.isEmpty(str)) {
            this.mValues.put(Utils.DATA_PID, str);
            this.mValues.put(Utils.DATA_SUMMARY, (Integer) 3);
            this.mValues.put("mimetype", "vnd.android.cursor.item/email_v2");
            addInsertOp();
        }
        return this;
    }

    public ContactOperations addPhone(String str, int i) {
        this.mValues.clear();
        if (!TextUtils.isEmpty(str)) {
            this.mValues.put(Utils.DATA_PID, str);
            this.mValues.put(Utils.DATA_SUMMARY, Integer.valueOf(i));
            this.mValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
            addInsertOp();
        }
        return this;
    }

    public ContactOperations addIm(String str) {
        this.mValues.clear();
        if (!TextUtils.isEmpty(str)) {
            this.mValues.put(Utils.DATA_PID, str);
            this.mValues.put(Utils.DATA_SUMMARY, (Integer) 3);
            this.mValues.put("mimetype", "vnd.android.cursor.item/im");
            this.mValues.put("data5", (Integer) (-1));
            this.mValues.put("data6", Utils.TINODE_IM_PROTOCOL);
            addInsertOp();
        }
        return this;
    }

    public ContactOperations addAvatar(byte[] bArr) {
        if (bArr != null) {
            this.mValues.clear();
            this.mValues.put("data15", bArr);
            this.mValues.put("mimetype", "vnd.android.cursor.item/photo");
            addInsertOp();
        }
        return this;
    }

    public ContactOperations addProfileAction(String str) {
        this.mValues.clear();
        if (!TextUtils.isEmpty(str)) {
            this.mValues.put("mimetype", Utils.MIME_PROFILE);
            this.mValues.put(Utils.DATA_PID, str);
            this.mValues.put(Utils.DATA_SUMMARY, "Tinode profile");
            this.mValues.put(Utils.DATA_DETAIL, "Send Tinode message");
            addInsertOp();
        }
        return this;
    }

    public ContactOperations addToInvisibleGroup(long j) {
        this.mValues.clear();
        if (j >= 0) {
            this.mValues.put(Utils.DATA_PID, Long.valueOf(j));
            this.mValues.put("mimetype", "vnd.android.cursor.item/group_membership");
            addInsertOp();
        }
        return this;
    }

    public ContactOperations updateEmail(String str, String str2, Uri uri) {
        if (!TextUtils.equals(str2, str)) {
            this.mValues.clear();
            this.mValues.put(Utils.DATA_PID, str);
            addUpdateOp(uri);
        }
        return this;
    }

    public ContactOperations updateName(Uri uri, String str, String str2, String str3, String str4, String str5, String str6) {
        this.mValues.clear();
        if (TextUtils.isEmpty(str6)) {
            if (!TextUtils.equals(str, str4)) {
                this.mValues.put(Utils.DATA_SUMMARY, str4);
            }
            if (!TextUtils.equals(str2, str5)) {
                this.mValues.put(Utils.DATA_DETAIL, str5);
            }
        } else if (!TextUtils.equals(str3, str6)) {
            this.mValues.put(Utils.DATA_PID, str6);
        }
        if (this.mValues.size() > 0) {
            addUpdateOp(uri);
        }
        return this;
    }

    public ContactOperations updatePhone(String str, String str2, Uri uri) {
        if (!TextUtils.equals(str2, str)) {
            this.mValues.clear();
            this.mValues.put(Utils.DATA_PID, str2);
            addUpdateOp(uri);
        }
        return this;
    }

    public ContactOperations updateAvatar(byte[] bArr, Uri uri) {
        if (bArr != null) {
            this.mValues.clear();
            this.mValues.put("data15", bArr);
            this.mValues.put("mimetype", "vnd.android.cursor.item/photo");
            addUpdateOp(uri);
        }
        return this;
    }

    public ContactOperations updateNote(String str, String str2, Uri uri) {
        if (!TextUtils.equals(str, str2)) {
            this.mValues.clear();
            this.mValues.put(Utils.DATA_PID, str);
            addUpdateOp(uri);
        }
        return this;
    }

    private void addInsertOp() {
        if (!this.mIsNewContact) {
            this.mValues.put("raw_contact_id", Long.valueOf(this.mRawContactId));
        }
        ContentProviderOperation.Builder newInsertCpo = newInsertCpo(ContactsContract.Data.CONTENT_URI, this.mIsYieldAllowed);
        newInsertCpo.withValues(this.mValues);
        if (this.mIsNewContact) {
            newInsertCpo.withValueBackReference("raw_contact_id", this.mBackReference);
        }
        this.mIsYieldAllowed = false;
        this.mBatchOperation.add(newInsertCpo.build());
    }

    private void addUpdateOp(Uri uri) {
        ContentProviderOperation.Builder withValues = newUpdateCpo(uri, this.mIsYieldAllowed).withValues(this.mValues);
        this.mIsYieldAllowed = false;
        this.mBatchOperation.add(withValues.build());
    }

    public static ContentProviderOperation.Builder newInsertCpo(Uri uri, boolean z) {
        return ContentProviderOperation.newInsert(addCallerIsSyncAdapterParameter(uri)).withYieldAllowed(z);
    }

    public static ContentProviderOperation.Builder newUpdateCpo(Uri uri, boolean z) {
        return ContentProviderOperation.newUpdate(addCallerIsSyncAdapterParameter(uri)).withYieldAllowed(z);
    }

    public static ContentProviderOperation.Builder newDeleteCpo(Uri uri, boolean z) {
        return ContentProviderOperation.newDelete(addCallerIsSyncAdapterParameter(uri)).withYieldAllowed(z);
    }

    private static Uri addCallerIsSyncAdapterParameter(Uri uri) {
        return uri.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").build();
    }
}
