package co.tinode.tinodesdk.account;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import co.tinode.tinodesdk.account.Utils;
import co.tinode.tinodesdk.media.AvatarPhoto;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.Subscription;
import co.tinode.tinodesdk.model.VCard;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ContactsManager {
    private static final String TAG = "ContactManager";

    public static synchronized Date updateContacts(Context context, Account account, Collection<Subscription<VxCard, ?>> collection, Date date) {
        synchronized (ContactsManager.class) {
            ContentResolver contentResolver = context.getContentResolver();
            BatchOperation batchOperation = new BatchOperation(contentResolver);
            for (Subscription<VxCard, ?> subscription : collection) {
                if (date == null || (subscription.updated != null && subscription.updated.after(date))) {
                    date = subscription.updated;
                }
                long lookupRawContact = lookupRawContact(contentResolver, subscription.user);
                if (subscription.deleted != null) {
                    if (lookupRawContact > 0) {
                        deleteContact(lookupRawContact, batchOperation);
                    }
                } else if (lookupRawContact > 0) {
                    updateContact(context, contentResolver, subscription, lookupRawContact, batchOperation);
                } else {
                    addContact(context, account, subscription, batchOperation);
                }
                if (batchOperation.size() >= 50) {
                    batchOperation.execute();
                }
            }
            batchOperation.execute();
        }
        return date;
    }

    public static void addContact(Context context, Account account, Subscription<VxCard, ?> subscription, BatchOperation batchOperation) {
        HashMap hashMap;
        HashMap hashMap2;
        try {
            VxCard vxCard = subscription.pub;
            ContactOperations createNewContact = ContactOperations.createNewContact(context, subscription.user, account.name, batchOperation);
            byte[] bArr = null;
            if (subscription.priv instanceof String[]) {
                Utils.ContactHolder contactHolder = new Utils.ContactHolder((String[]) subscription.priv);
                if (contactHolder.emails != null) {
                    hashMap2 = new HashMap();
                    for (String str : contactHolder.emails) {
                        hashMap2.put(str, null);
                    }
                } else {
                    hashMap2 = null;
                }
                if (contactHolder.phones != null) {
                    hashMap = new HashMap();
                    for (String str2 : contactHolder.phones) {
                        hashMap.put(str2, null);
                    }
                } else {
                    hashMap = null;
                }
            } else {
                hashMap2 = null;
                hashMap = null;
            }
            if (vxCard != null) {
                ContactOperations addName = createNewContact.addName(vxCard.f3996fn, vxCard.f3997n != null ? vxCard.f3997n.given : null, vxCard.f3997n != null ? vxCard.f3997n.surname : null);
                if (vxCard.photo != null) {
                    bArr = vxCard.photo.data;
                }
                addName.addAvatar(bArr);
                if (vxCard.email != null) {
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                    }
                    for (int i = 0; i < vxCard.email.length; i++) {
                        hashMap2.put(vxCard.email[i].uri, vxCard.email[i].getType());
                    }
                }
                if (vxCard.tel != null) {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    for (int i2 = 0; i2 < vxCard.tel.length; i2++) {
                        hashMap.put(vxCard.tel[i2].uri, vxCard.tel[i2].getType());
                    }
                }
            }
            if (hashMap2 != null) {
                for (Map.Entry entry : hashMap2.entrySet()) {
                    createNewContact.addEmail((String) entry.getKey());
                }
            }
            if (hashMap != null) {
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    VCard.ContactType contactType = (VCard.ContactType) entry2.getValue();
                    int i3 = 7;
                    if (VCard.ContactType.MOBILE == contactType) {
                        i3 = 2;
                    } else if (VCard.ContactType.HOME == contactType) {
                        i3 = 1;
                    } else if (VCard.ContactType.WORK == contactType) {
                        i3 = 3;
                    }
                    createNewContact.addPhone((String) entry2.getKey(), i3);
                }
            }
            createNewContact.addIm(subscription.user);
            createNewContact.addProfileAction(subscription.user);
        } catch (ClassCastException unused) {
        }
    }

    public static void updateContact(Context context, ContentResolver contentResolver, Subscription<VxCard, ?> subscription, long j, BatchOperation batchOperation) {
        try {
            VxCard vxCard = subscription.pub;
            if (vxCard != null) {
                ContactOperations updateExistingContact = ContactOperations.updateExistingContact(context, j, batchOperation);
                Cursor query = contentResolver.query(DataQuery.CONTENT_URI, DataQuery.PROJECTION, "raw_contact_id=?", new String[]{String.valueOf(j)}, null);
                if (query != null) {
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = false;
                    boolean z5 = false;
                    while (query.moveToNext()) {
                        try {
                            long j2 = query.getLong(0);
                            String string = query.getString(2);
                            Uri withAppendedId = ContentUris.withAppendedId(ContactsContract.Data.CONTENT_URI, j2);
                            char c = 65535;
                            switch (string.hashCode()) {
                                case -1569536764:
                                    if (string.equals("vnd.android.cursor.item/email_v2")) {
                                        c = 2;
                                        break;
                                    }
                                    break;
                                case -1079224304:
                                    if (string.equals("vnd.android.cursor.item/name")) {
                                        c = 0;
                                        break;
                                    }
                                    break;
                                case 684173810:
                                    if (string.equals("vnd.android.cursor.item/phone_v2")) {
                                        c = 1;
                                        break;
                                    }
                                    break;
                                case 905843021:
                                    if (string.equals("vnd.android.cursor.item/photo")) {
                                        c = 3;
                                        break;
                                    }
                                    break;
                            }
                            if (c == 0) {
                                updateExistingContact.updateName(withAppendedId, query.getString(4), query.getString(5), query.getString(3), vxCard.f3997n != null ? vxCard.f3997n.given : null, vxCard.f3997n != null ? vxCard.f3997n.surname : null, vxCard.f3996fn);
                            } else if (c == 1) {
                                int i = query.getInt(4);
                                if (i == 2) {
                                    updateExistingContact.updatePhone(query.getString(3), vxCard.getPhoneByType(VCard.TYPE_MOBILE), withAppendedId);
                                    z = true;
                                } else if (i == 1) {
                                    updateExistingContact.updatePhone(query.getString(3), vxCard.getPhoneByType(VCard.TYPE_HOME), withAppendedId);
                                    z2 = true;
                                } else if (i == 3) {
                                    updateExistingContact.updatePhone(query.getString(3), vxCard.getPhoneByType(VCard.TYPE_BUSINESS), withAppendedId);
                                    z3 = true;
                                }
                            } else if (c == 2) {
                                updateExistingContact.updateEmail((vxCard.email == null || vxCard.email.length <= 0) ? null : vxCard.email[0].uri, query.getString(3), withAppendedId);
                                z4 = true;
                            } else if (c == 3) {
                                updateExistingContact.updateAvatar(vxCard.photo != null ? vxCard.photo.data : null, withAppendedId);
                                z5 = true;
                            }
                        } finally {
                            query.close();
                        }
                    }
                    if (!z) {
                        updateExistingContact.addPhone(vxCard.getPhoneByType(VCard.TYPE_MOBILE), 2);
                    }
                    if (!z2) {
                        updateExistingContact.addPhone(vxCard.getPhoneByType(VCard.TYPE_HOME), 1);
                    }
                    if (!z3) {
                        updateExistingContact.addPhone(vxCard.getPhoneByType(VCard.TYPE_WORK), 3);
                    }
                    if (!z4) {
                        updateExistingContact.addEmail((vxCard.email == null || vxCard.email.length <= 0) ? null : vxCard.email[0].uri);
                    }
                    if (!z5) {
                        updateExistingContact.addAvatar(vxCard.photo != null ? vxCard.photo.data : null);
                    }
                    if (lookupProfile(contentResolver, subscription.user) <= 0) {
                        updateExistingContact.addProfileAction(subscription.user);
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
    }

    public static void makeAccountContactsVisibile(Context context, Account account) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("account_name", account.name);
        contentValues.put("account_type", Utils.ACCOUNT_TYPE);
        contentValues.put("ungrouped_visible", (Integer) 1);
        context.getContentResolver().insert(ContactsContract.Settings.CONTENT_URI, contentValues);
    }

    public static Subscription<VxCard, ?> getStoredSubscription(ContentResolver contentResolver, String str) {
        if (str == null) {
            return null;
        }
        return getRawContact(contentResolver, lookupRawContact(contentResolver, str));
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [co.tinode.tinodesdk.media.VxCard, SP] */
    private static Subscription<VxCard, ?> getRawContact(ContentResolver contentResolver, long j) {
        if (j <= 0) {
            return null;
        }
        ?? vxCard = new VxCard();
        Cursor query = contentResolver.query(DataQuery.CONTENT_URI, DataQuery.PROJECTION, "raw_contact_id=?", new String[]{String.valueOf(j)}, null);
        if (query == null) {
            return null;
        }
        while (query.moveToNext()) {
            try {
                String string = query.getString(2);
                char c = 65535;
                switch (string.hashCode()) {
                    case -1569536764:
                        if (string.equals("vnd.android.cursor.item/email_v2")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -1079224304:
                        if (string.equals("vnd.android.cursor.item/name")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 684173810:
                        if (string.equals("vnd.android.cursor.item/phone_v2")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 905843021:
                        if (string.equals("vnd.android.cursor.item/photo")) {
                            c = 3;
                            break;
                        }
                        break;
                }
                if (c == 0) {
                    if (vxCard.f3997n == null) {
                        vxCard.f3997n = new VCard.Name();
                    }
                    vxCard.f3997n.surname = query.getString(5);
                    vxCard.f3997n.given = query.getString(4);
                    vxCard.f3996fn = query.getString(3);
                } else if (c == 1) {
                    int i = query.getInt(4);
                    if (i == 2) {
                        vxCard.addPhone(query.getString(3), VCard.TYPE_MOBILE);
                    } else if (i == 1) {
                        vxCard.addPhone(query.getString(3), VCard.TYPE_HOME);
                    } else if (i == 3) {
                        vxCard.addPhone(query.getString(3), VCard.TYPE_WORK);
                    }
                } else if (c == 2) {
                    vxCard.addEmail(query.getString(3), VCard.TYPE_OTHER);
                } else if (c == 3) {
                    vxCard.setAvatar(new AvatarPhoto(query.getBlob(6)));
                }
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        Subscription<VxCard, ?> subscription = new Subscription<>();
        subscription.pub = vxCard;
        return subscription;
    }

    private static void deleteContact(long j, BatchOperation batchOperation) {
        batchOperation.add(ContactOperations.newDeleteCpo(ContentUris.withAppendedId(ContactsContract.RawContacts.CONTENT_URI, j), true).build());
    }

    private static long lookupRawContact(ContentResolver contentResolver, String str) {
        Cursor query = contentResolver.query(UserIdQuery.CONTENT_URI, UserIdQuery.PROJECTION, "account_type='co.tinode.account' AND sourceid=?", new String[]{str}, null);
        long j = 0;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    j = query.getLong(0);
                }
            } finally {
                query.close();
            }
        }
        return j;
    }

    private static long lookupProfile(ContentResolver contentResolver, String str) {
        Cursor query = contentResolver.query(ContactsContract.Data.CONTENT_URI, ProfileQuery.PROJECTION, "mimetype='vnd.android.cursor.item/vnd.tinode.profile' AND data1=?", new String[]{str}, null);
        long j = 0;
        if (query == null) {
            return 0L;
        }
        try {
            if (query.moveToFirst()) {
                j = query.getLong(0);
            }
            return j;
        } finally {
            query.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ProfileQuery {
        static final int COLUMN_ID = 0;
        static final String[] PROJECTION = {TransferTable.f7658b};
        static final String SELECTION = "mimetype='vnd.android.cursor.item/vnd.tinode.profile' AND data1=?";

        private ProfileQuery() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class UserIdQuery {
        static final int COLUMN_LINKED_CONTACT_ID = 1;
        static final int COLUMN_RAW_CONTACT_ID = 0;
        static final String SELECTION = "account_type='co.tinode.account' AND sourceid=?";
        static final String[] PROJECTION = {TransferTable.f7658b, "contact_id"};
        static final Uri CONTENT_URI = ContactsContract.RawContacts.CONTENT_URI;

        private UserIdQuery() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class DataQuery {
        static final int COLUMN_AVATAR_IMAGE = 6;
        static final int COLUMN_DATA1 = 3;
        static final int COLUMN_DATA15 = 6;
        static final int COLUMN_DATA2 = 4;
        static final int COLUMN_DATA3 = 5;
        static final int COLUMN_EMAIL_ADDRESS = 3;
        static final int COLUMN_EMAIL_TYPE = 4;
        static final int COLUMN_FAMILY_NAME = 5;
        static final int COLUMN_FULL_NAME = 3;
        static final int COLUMN_GIVEN_NAME = 4;
        static final int COLUMN_ID = 0;
        static final int COLUMN_MIMETYPE = 2;
        static final int COLUMN_NOTE = 3;
        static final int COLUMN_PHONE_NUMBER = 3;
        static final int COLUMN_PHONE_TYPE = 4;
        static final int COLUMN_SERVER_ID = 1;
        static final int COLUMN_SYNC1 = 7;
        static final int COLUMN_SYNC_DIRTY = 7;
        static final String SELECTION = "raw_contact_id=?";
        static final String[] PROJECTION = {TransferTable.f7658b, "sourceid", "mimetype", Utils.DATA_PID, Utils.DATA_SUMMARY, Utils.DATA_DETAIL, "data15", "data_sync1"};
        static final Uri CONTENT_URI = ContactsContract.Data.CONTENT_URI;

        private DataQuery() {
        }
    }
}
