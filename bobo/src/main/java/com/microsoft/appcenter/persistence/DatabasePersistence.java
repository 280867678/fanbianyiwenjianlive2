package com.microsoft.appcenter.persistence;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.support.annotation.IntRange;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import com.microsoft.appcenter.Constants;
import com.microsoft.appcenter.Flags;
import com.microsoft.appcenter.ingestion.models.Log;
import com.microsoft.appcenter.ingestion.models.one.CommonSchemaLog;
import com.microsoft.appcenter.ingestion.models.one.PartAUtils;
import com.microsoft.appcenter.persistence.Persistence;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.UUIDUtils;
import com.microsoft.appcenter.utils.crypto.CryptoUtils;
import com.microsoft.appcenter.utils.storage.DatabaseManager;
import com.microsoft.appcenter.utils.storage.FileManager;
import com.microsoft.appcenter.utils.storage.SQLiteUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

public class DatabasePersistence extends Persistence {
    @VisibleForTesting
    static final String COLUMN_DATA_TYPE = "type";
    @VisibleForTesting
    static final String COLUMN_GROUP = "persistence_group";
    @VisibleForTesting
    static final String COLUMN_LOG = "log";
    @VisibleForTesting
    static final String COLUMN_PRIORITY = "priority";
    @VisibleForTesting
    static final String COLUMN_TARGET_KEY = "target_key";
    @VisibleForTesting
    static final String COLUMN_TARGET_TOKEN = "target_token";
    @VisibleForTesting
    static final String DATABASE = "com.microsoft.appcenter.persistence";
    private static final String GET_SORT_ORDER = "priority DESC, oid";
    private static final String INDEX_PRIORITY = "ix_logs_priority";
    private static final String PAYLOAD_FILE_EXTENSION = ".json";
    private static final String PAYLOAD_LARGE_DIRECTORY = "/appcenter/database_large_payloads";
    private static final int PAYLOAD_MAX_SIZE = 1992294;
    @VisibleForTesting
    static final ContentValues SCHEMA = getContentValues("", "", "", "", "", 0);
    @VisibleForTesting
    static final String TABLE = "logs";
    private static final int VERSION = 4;
    @VisibleForTesting
    static final int VERSION_TARGET_KEY = 3;
    @VisibleForTesting
    static final int VERSION_TYPE_API_KEY = 2;
    private final Context mContext;
    @VisibleForTesting
    final DatabaseManager mDatabaseManager;
    private final File mLargePayloadDirectory;
    @VisibleForTesting
    final Set<Long> mPendingDbIdentifiers;
    @VisibleForTesting
    final Map<String, List<Long>> mPendingDbIdentifiersGroups;

    public DatabasePersistence(Context context) {
        this(context, 4, SCHEMA);
    }

    DatabasePersistence(Context context, int i, ContentValues contentValues) {
        this.mContext = context;
        this.mPendingDbIdentifiersGroups = new HashMap();
        this.mPendingDbIdentifiers = new HashSet();
        this.mDatabaseManager = new DatabaseManager(context, DATABASE, TABLE, i, contentValues, new DatabaseManager.Listener() {
            /* class com.microsoft.appcenter.persistence.DatabasePersistence.AnonymousClass1 */

            private void createPriorityIndex(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("CREATE INDEX `ix_logs_priority` ON logs (`priority`)");
            }

            @Override // com.microsoft.appcenter.utils.storage.DatabaseManager.Listener
            public void onCreate(SQLiteDatabase sQLiteDatabase) {
                createPriorityIndex(sQLiteDatabase);
            }

            @Override // com.microsoft.appcenter.utils.storage.DatabaseManager.Listener
            public boolean onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
                if (i < 2) {
                    sQLiteDatabase.execSQL("ALTER TABLE logs ADD COLUMN `target_token` TEXT");
                    sQLiteDatabase.execSQL("ALTER TABLE logs ADD COLUMN `type` TEXT");
                }
                if (i < 3) {
                    sQLiteDatabase.execSQL("ALTER TABLE logs ADD COLUMN `target_key` TEXT");
                }
                sQLiteDatabase.execSQL("ALTER TABLE logs ADD COLUMN `priority` INTEGER DEFAULT 1");
                createPriorityIndex(sQLiteDatabase);
                return true;
            }
        });
        this.mLargePayloadDirectory = new File(Constants.FILES_PATH + PAYLOAD_LARGE_DIRECTORY);
        this.mLargePayloadDirectory.mkdirs();
    }

    private static ContentValues getContentValues(@Nullable String str, @Nullable String str2, String str3, String str4, String str5, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_GROUP, str);
        contentValues.put(COLUMN_LOG, str2);
        contentValues.put(COLUMN_TARGET_TOKEN, str3);
        contentValues.put("type", str4);
        contentValues.put(COLUMN_TARGET_KEY, str5);
        contentValues.put(COLUMN_PRIORITY, Integer.valueOf(i));
        return contentValues;
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public boolean setMaxStorageSize(long j) {
        return this.mDatabaseManager.setMaxSize(j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0148, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x014a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0153, code lost:
        throw new com.microsoft.appcenter.persistence.Persistence.PersistenceException("Cannot save large payload in a file.", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x015b, code lost:
        throw new com.microsoft.appcenter.persistence.Persistence.PersistenceException("Cannot convert to JSON string.", r0);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x014a A[ExcHandler: JSONException (r0v1 'e' org.json.JSONException A[CUSTOM_DECLARE]), Splitter:B:1:0x0008] */
    @Override // com.microsoft.appcenter.persistence.Persistence
    public long putLog(@NonNull Log log, @NonNull String str, @IntRange(from = 1, to = 2) int i) throws Persistence.PersistenceException {
        String str2;
        String str3;
        long put;
        try {
            AppCenterLog.debug("AppCenter", "Storing a log to the Persistence database for log type " + log.getType() + " with flags=" + i);
            String serializeLog = getLogSerializer().serializeLog(log);
            int length = serializeLog.getBytes("UTF-8").length;
            boolean z = length >= PAYLOAD_MAX_SIZE;
            if (!(log instanceof CommonSchemaLog)) {
                str3 = null;
                str2 = null;
            } else if (!z) {
                String next = log.getTransmissionTargetTokens().iterator().next();
                str2 = PartAUtils.getTargetKey(next);
                str3 = CryptoUtils.getInstance(this.mContext).encrypt(next);
            } else {
                throw new Persistence.PersistenceException("Log is larger than 1992294 bytes, cannot send to OneCollector.");
            }
            long maxSize = this.mDatabaseManager.getMaxSize();
            if (maxSize != -1) {
                if (!z) {
                    if (maxSize <= ((long) length)) {
                        throw new Persistence.PersistenceException("Log is too large (" + length + " bytes) to store in database. Current maximum database size is " + maxSize + " bytes.");
                    }
                }
                put = this.mDatabaseManager.put(getContentValues(str, z ? null : serializeLog, str3, log.getType(), str2, Flags.getPersistenceFlag(i, false)), COLUMN_PRIORITY);
                if (put != -1) {
                    AppCenterLog.debug("AppCenter", "Stored a log to the Persistence database for log type " + log.getType() + " with databaseId=" + put);
                    if (z) {
                        AppCenterLog.debug("AppCenter", "Payload is larger than what SQLite supports, storing payload in a separate file.");
                        File largePayloadGroupDirectory = getLargePayloadGroupDirectory(str);
                        largePayloadGroupDirectory.mkdir();
                        File largePayloadFile = getLargePayloadFile(largePayloadGroupDirectory, put);
                        FileManager.write(largePayloadFile, serializeLog);
                        AppCenterLog.debug("AppCenter", "Payload written to " + largePayloadFile);
                    }
                    return put;
                }
                throw new Persistence.PersistenceException("Failed to store a log to the Persistence database for log type " + log.getType() + ".");
            }
            throw new Persistence.PersistenceException("Failed to store a log to the Persistence database.");
        } catch (IOException e) {
            this.mDatabaseManager.delete(put);
            throw e;
        } catch (JSONException e2) {
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public File getLargePayloadGroupDirectory(String str) {
        return new File(this.mLargePayloadDirectory, str);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public File getLargePayloadFile(File file, long j) {
        return new File(file, j + ".json");
    }

    private void deleteLog(File file, long j) {
        getLargePayloadFile(file, j).delete();
        this.mDatabaseManager.delete(j);
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public void deleteLogs(@NonNull String str, @NonNull String str2) {
        AppCenterLog.debug("AppCenter", "Deleting logs from the Persistence database for " + str + " with " + str2);
        AppCenterLog.debug("AppCenter", "The IDs for deleting log(s) is/are:");
        Map<String, List<Long>> map = this.mPendingDbIdentifiersGroups;
        List<Long> remove = map.remove(str + str2);
        File largePayloadGroupDirectory = getLargePayloadGroupDirectory(str);
        if (remove != null) {
            for (Long l : remove) {
                AppCenterLog.debug("AppCenter", "\t" + l);
                deleteLog(largePayloadGroupDirectory, l.longValue());
                this.mPendingDbIdentifiers.remove(l);
            }
        }
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public void deleteLogs(String str) {
        AppCenterLog.debug("AppCenter", "Deleting all logs from the Persistence database for " + str);
        File largePayloadGroupDirectory = getLargePayloadGroupDirectory(str);
        File[] listFiles = largePayloadGroupDirectory.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        largePayloadGroupDirectory.delete();
        this.mDatabaseManager.delete(COLUMN_GROUP, str);
        Iterator<String> it2 = this.mPendingDbIdentifiersGroups.keySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().startsWith(str)) {
                it2.remove();
            }
        }
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public int countLogs(@NonNull String str) {
        SQLiteQueryBuilder newSQLiteQueryBuilder = SQLiteUtils.newSQLiteQueryBuilder();
        newSQLiteQueryBuilder.appendWhere("persistence_group = ?");
        int i = 0;
        try {
            Cursor cursor = this.mDatabaseManager.getCursor(newSQLiteQueryBuilder, new String[]{"COUNT(*)"}, new String[]{str}, null);
            try {
                cursor.moveToNext();
                i = cursor.getInt(0);
                return i;
            } finally {
                cursor.close();
            }
        } catch (RuntimeException e) {
            AppCenterLog.error("AppCenter", "Failed to get logs count: ", e);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r20v0, resolved type: java.util.List<com.microsoft.appcenter.ingestion.models.Log> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.microsoft.appcenter.persistence.Persistence
    @Nullable
    public String getLogs(@NonNull String str, @NonNull Collection<String> collection, @IntRange(from = 0) int i, @NonNull List<Log> list) {
        Cursor cursor;
        JSONException e;
        Cursor cursor2;
        AppCenterLog.debug("AppCenter", "Trying to get " + i + " logs from the Persistence database for " + str);
        SQLiteQueryBuilder newSQLiteQueryBuilder = SQLiteUtils.newSQLiteQueryBuilder();
        newSQLiteQueryBuilder.appendWhere("persistence_group = ?");
        String[] strArr = new String[(collection.size() + 1)];
        strArr[0] = str;
        if (!collection.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < collection.size(); i2++) {
                sb.append("?,");
            }
            sb.deleteCharAt(sb.length() - 1);
            newSQLiteQueryBuilder.appendWhere(" AND ");
            newSQLiteQueryBuilder.appendWhere("target_key NOT IN (" + sb.toString() + ")");
            System.arraycopy(collection.toArray(new String[0]), 0, strArr, 1, collection.size());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<Long> arrayList = new ArrayList();
        File largePayloadGroupDirectory = getLargePayloadGroupDirectory(str);
        try {
            cursor = this.mDatabaseManager.getCursor(newSQLiteQueryBuilder, null, strArr, GET_SORT_ORDER);
        } catch (RuntimeException e2) {
            AppCenterLog.error("AppCenter", "Failed to get logs: ", e2);
            cursor = null;
        }
        int i3 = 0;
        while (cursor != null) {
            ContentValues nextValues = this.mDatabaseManager.nextValues(cursor);
            if (nextValues == null || i3 >= i) {
                break;
            }
            Long asLong = nextValues.getAsLong(DatabaseManager.PRIMARY_KEY);
            if (asLong == null) {
                AppCenterLog.error("AppCenter", "Empty database record, probably content was larger than 2MB, need to delete as it's now corrupted.");
                Iterator<Long> it2 = getCorruptedIds(newSQLiteQueryBuilder, strArr).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        cursor2 = cursor;
                        break;
                    }
                    Long next = it2.next();
                    if (!(this.mPendingDbIdentifiers.contains(next) || linkedHashMap.containsKey(next))) {
                        cursor2 = cursor;
                        deleteLog(largePayloadGroupDirectory, next.longValue());
                        AppCenterLog.error("AppCenter", "Empty database corrupted empty record deleted, id=" + next);
                        break;
                    }
                    cursor = cursor;
                }
                cursor = cursor2;
            } else {
                if (!this.mPendingDbIdentifiers.contains(asLong)) {
                    try {
                        String asString = nextValues.getAsString(COLUMN_LOG);
                        if (asString == null) {
                            File largePayloadFile = getLargePayloadFile(largePayloadGroupDirectory, asLong.longValue());
                            AppCenterLog.debug("AppCenter", "Read payload file " + largePayloadFile);
                            asString = FileManager.read(largePayloadFile);
                            if (asString == null) {
                                throw new JSONException("Log payload is null and not stored as a file.");
                            }
                        }
                        Log deserializeLog = getLogSerializer().deserializeLog(asString, nextValues.getAsString("type"));
                        String asString2 = nextValues.getAsString(COLUMN_TARGET_TOKEN);
                        if (asString2 != null) {
                            try {
                                deserializeLog.addTransmissionTarget(CryptoUtils.getInstance(this.mContext).decrypt(asString2, false).getDecryptedData());
                            } catch (JSONException e3) {
                                e = e3;
                                AppCenterLog.error("AppCenter", "Cannot deserialize a log in the database", e);
                                arrayList.add(asLong);
                                cursor = cursor;
                            }
                        }
                        linkedHashMap.put(asLong, deserializeLog);
                        i3++;
                    } catch (JSONException e4) {
                        e = e4;
                        AppCenterLog.error("AppCenter", "Cannot deserialize a log in the database", e);
                        arrayList.add(asLong);
                        cursor = cursor;
                    }
                }
                cursor = cursor;
            }
        }
        if (cursor != null) {
            try {
                cursor.close();
            } catch (RuntimeException unused) {
            }
        }
        if (arrayList.size() > 0) {
            for (Long l : arrayList) {
                deleteLog(largePayloadGroupDirectory, l.longValue());
            }
            AppCenterLog.warn("AppCenter", "Deleted logs that cannot be deserialized");
        }
        if (linkedHashMap.size() <= 0) {
            AppCenterLog.debug("AppCenter", "No logs found in the Persistence database at the moment");
            return null;
        }
        String uuid = UUIDUtils.randomUUID().toString();
        AppCenterLog.debug("AppCenter", "Returning " + linkedHashMap.size() + " log(s) with an ID, " + uuid);
        AppCenterLog.debug("AppCenter", "The SID/ID pairs for returning log(s) is/are:");
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Long l2 = (Long) entry.getKey();
            this.mPendingDbIdentifiers.add(l2);
            arrayList2.add(l2);
            list.add(entry.getValue());
            AppCenterLog.debug("AppCenter", "\t" + ((Log) entry.getValue()).getSid() + " / " + l2);
        }
        this.mPendingDbIdentifiersGroups.put(str + uuid, arrayList2);
        return uuid;
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public void clearPendingLogState() {
        this.mPendingDbIdentifiers.clear();
        this.mPendingDbIdentifiersGroups.clear();
        AppCenterLog.debug("AppCenter", "Cleared pending log states");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mDatabaseManager.close();
    }

    private List<Long> getCorruptedIds(SQLiteQueryBuilder sQLiteQueryBuilder, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursor = this.mDatabaseManager.getCursor(sQLiteQueryBuilder, DatabaseManager.SELECT_PRIMARY_KEY, strArr, null);
            while (cursor.moveToNext()) {
                try {
                    arrayList.add(this.mDatabaseManager.buildValues(cursor).getAsLong(DatabaseManager.PRIMARY_KEY));
                } finally {
                    cursor.close();
                }
            }
        } catch (RuntimeException e) {
            AppCenterLog.error("AppCenter", "Failed to get corrupted ids: ", e);
        }
        return arrayList;
    }
}
