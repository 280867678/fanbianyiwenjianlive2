package com.amazonaws.mobileconnectors.cognito.internal.storage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.amazonaws.mobileconnectors.cognito.DatasetMetadata;
import com.amazonaws.mobileconnectors.cognito.DatasetMetadata.Builder;
import com.amazonaws.mobileconnectors.cognito.Record;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;
import com.amazonaws.mobileconnectors.cognito.internal.util.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class SQLiteLocalStorage implements LocalStorage {
    static final String TABLE_DATASETS = "datasets";
    static final String TABLE_RECORDS = "records";
    private static final String TAG = "SQLiteLocalStorage";
    private final DatabaseHelper helper;

    private class DatabaseHelper extends SQLiteOpenHelper {
        private static final int DB_VERSION = 2;

        public DatabaseHelper(Context context, String str) {
            super(context.getApplicationContext(), str, null, 2);
        }

        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("CREATE TABLE datasets(identity_id TEXT NOT NULL,dataset_name TEXT NOT NULL,creation_timestamp INTEGER DEFAULT 0,last_modified_timestamp INTEGER DEFAULT 0,last_modified_by TEXT,storage_size_bytes INTEGER DEFAULT 0,record_count INTEGER DEFAULT 0,last_sync_count INTEGER NOT NULL DEFAULT 0,last_sync_timestamp INTEGER DEFAULT 0,last_sync_result TEXT,UNIQUE (identity_id, dataset_name))");
            sQLiteDatabase.execSQL("CREATE TABLE records(identity_id TEXT NOT NULL,dataset_name TEXT NOT NULL,key TEXT NOT NULL,value TEXT,sync_count INTEGER NOT NULL DEFAULT 0,last_modified_timestamp INTEGER DEFAULT 0,last_modified_by TEXT,device_last_modified_timestamp INTEGER DEFAULT 0,modified INTEGER NOT NULL DEFAULT 1,UNIQUE (identity_id, dataset_name, key))");
        }

        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            Log.w(SQLiteLocalStorage.TAG, "Upgrading database; wiping all data");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS datasets");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS records");
            onCreate(sQLiteDatabase);
        }
    }

    static class DatasetColumns {
        static final String[] ALL = new String[]{IDENTITY_ID, DATASET_NAME, CREATION_TIMESTAMP, LAST_MODIFIED_TIMESTAMP, LAST_MODIFIED_BY, STORAGE_SIZE_BYTES, RECORD_COUNT, LAST_SYNC_COUNT, LAST_SYNC_TIMESTAMP, LAST_SYNC_RESULT};
        static final String CREATION_TIMESTAMP = "creation_timestamp";
        static final String DATASET_NAME = "dataset_name";
        static final String IDENTITY_ID = "identity_id";
        static final String LAST_MODIFIED_BY = "last_modified_by";
        static final String LAST_MODIFIED_TIMESTAMP = "last_modified_timestamp";
        static final String LAST_SYNC_COUNT = "last_sync_count";
        static final String LAST_SYNC_RESULT = "last_sync_result";
        static final String LAST_SYNC_TIMESTAMP = "last_sync_timestamp";
        static final String RECORD_COUNT = "record_count";
        static final String STORAGE_SIZE_BYTES = "storage_size_bytes";

        DatasetColumns() {
        }
    }

    static class RecordColumns {
        static final String[] ALL = new String[]{IDENTITY_ID, DATASET_NAME, "key", "value", SYNC_COUNT, LAST_MODIFIED_TIMESTAMP, LAST_MODIFIED_BY, DEVICE_LAST_MODIFIED_TIMESTAMP, MODIFIED};
        static final String DATASET_NAME = "dataset_name";
        static final String DEVICE_LAST_MODIFIED_TIMESTAMP = "device_last_modified_timestamp";
        static final String IDENTITY_ID = "identity_id";
        static final String KEY = "key";
        static final String LAST_MODIFIED_BY = "last_modified_by";
        static final String LAST_MODIFIED_TIMESTAMP = "last_modified_timestamp";
        static final String MODIFIED = "modified";
        static final String SYNC_COUNT = "sync_count";
        static final String VALUE = "value";

        RecordColumns() {
        }
    }

    public SQLiteLocalStorage(Context context, String str) {
        this.helper = new DatabaseHelper(context, str);
    }

    public void createDataset(String str, String str2) {
        SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            if (getMetadataInternal(writableDatabase, str, str2) == null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("identity_id", str);
                contentValues.put("dataset_name", str2);
                contentValues.put("creation_timestamp", String.valueOf(new Date().getTime()));
                contentValues.put("last_modified_timestamp", String.valueOf(new Date().getTime()));
                if (writableDatabase.insert(TABLE_DATASETS, null, contentValues) == -1) {
                    Log.e(TAG, String.format("couldn't create dataset %s", new Object[]{str2}));
                }
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public String getValue(String str, String str2, String str3) {
        str = getRecord(str, str2, str3);
        if (str == null) {
            return null;
        }
        return str.getValue();
    }

    public void putValue(String str, String str2, String str3, String str4) {
        SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
        if (putValueInternal(writableDatabase, str, str2, str3, str4)) {
            updateLastModifiedTimestamp(writableDatabase, str, str2);
            return;
        }
        Log.e(TAG, String.format("failed to put record [%s: %s] into dataset %s", new Object[]{str3, str4, str2}));
    }

    public Map<String, String> getValueMap(String str, String str2) {
        Map<String, String> hashMap = new HashMap();
        for (Record record : getRecords(str, str2)) {
            if (!record.isDeleted()) {
                hashMap.put(record.getKey(), record.getValue());
            }
        }
        return hashMap;
    }

    public void putAllValues(String str, String str2, Map<String, String> map) {
        SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            map = map.entrySet().iterator();
            while (map.hasNext()) {
                Entry entry = (Entry) map.next();
                putValueInternal(writableDatabase, str, str2, (String) entry.getKey(), (String) entry.getValue());
            }
            updateLastModifiedTimestamp(writableDatabase, str, str2);
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    boolean putValueInternal(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        Record record = getRecord(str, str2, str3);
        boolean z = true;
        if (record != null && StringUtils.equals(record.getValue(), str4)) {
            return true;
        }
        long j;
        ContentValues contentValues = new ContentValues();
        contentValues.put("identity_id", str);
        contentValues.put("dataset_name", str2);
        contentValues.put("key", str3);
        contentValues.put("value", str4);
        contentValues.put("modified", Boolean.valueOf(true));
        if (record == null) {
            j = 0;
        } else {
            j = record.getSyncCount();
        }
        contentValues.put("sync_count", Long.valueOf(j));
        contentValues.put("device_last_modified_timestamp", String.valueOf(new Date().getTime()));
        str4 = TABLE_RECORDS;
        if (record == null) {
            if (sQLiteDatabase.insert(str4, null, contentValues) == -1) {
                z = false;
            }
            return z;
        }
        if (sQLiteDatabase.update(str4, contentValues, "identity_id = ? AND dataset_name = ? AND key = ?", new String[]{str, str2, str3}) != 1) {
            z = false;
        }
        return z;
    }

    public List<DatasetMetadata> getDatasets(String str) {
        List<DatasetMetadata> arrayList = new ArrayList();
        str = this.helper.getWritableDatabase().query(TABLE_DATASETS, DatasetColumns.ALL, "identity_id = ?", new String[]{str}, null, null, null);
        while (str.moveToNext()) {
            arrayList.add(cursorToDatasetMetadata(str));
        }
        str.close();
        return arrayList;
    }

    public DatasetMetadata getDatasetMetadata(String str, String str2) throws DataStorageException {
        str = this.helper.getWritableDatabase().query(TABLE_DATASETS, DatasetColumns.ALL, "identity_id = ? AND dataset_name = ?", new String[]{str, str2}, null, null, null);
        str2 = str.moveToFirst() != null ? cursorToDatasetMetadata(str) : null;
        str.close();
        return str2;
    }

    DatasetMetadata cursorToDatasetMetadata(Cursor cursor) {
        return new Builder(cursor.getString(cursor.getColumnIndex("dataset_name"))).creationDate(new Date(cursor.getLong(cursor.getColumnIndex("creation_timestamp")))).lastModifiedDate(new Date(cursor.getLong(cursor.getColumnIndex("last_modified_timestamp")))).lastModifiedBy(cursor.getString(cursor.getColumnIndex("last_modified_by"))).storageSizeBytes(cursor.getLong(cursor.getColumnIndex("storage_size_bytes"))).recordCount(cursor.getLong(cursor.getColumnIndex("record_count"))).build();
    }

    public Record getRecord(String str, String str2, String str3) {
        str = this.helper.getWritableDatabase().query(TABLE_RECORDS, RecordColumns.ALL, "identity_id = ? AND dataset_name = ? AND key = ?", new String[]{str, str2, str3}, null, null, null);
        str2 = str.moveToFirst() != null ? cursorToRecord(str) : null;
        str.close();
        return str2;
    }

    public List<Record> getRecords(String str, String str2) {
        List<Record> arrayList = new ArrayList();
        str = this.helper.getWritableDatabase().query(TABLE_RECORDS, RecordColumns.ALL, "identity_id = ? AND dataset_name = ?", new String[]{str, str2}, null, null, null);
        while (str.moveToNext() != null) {
            arrayList.add(cursorToRecord(str));
        }
        str.close();
        return arrayList;
    }

    Record cursorToRecord(Cursor cursor) {
        Record.Builder lastModifiedBy = new Record.Builder(cursor.getString(cursor.getColumnIndex("key"))).value(cursor.getString(cursor.getColumnIndex("value"))).syncCount(cursor.getLong(cursor.getColumnIndex("sync_count"))).deviceLastModifiedDate(new Date(cursor.getLong(cursor.getColumnIndex("device_last_modified_timestamp")))).lastModifiedDate(new Date(cursor.getLong(cursor.getColumnIndex("last_modified_timestamp")))).lastModifiedBy(cursor.getString(cursor.getColumnIndex("last_modified_by")));
        boolean z = true;
        if (cursor.getInt(cursor.getColumnIndex("modified")) != 1) {
            z = false;
        }
        return lastModifiedBy.modified(z).build();
    }

    public void putRecords(String str, String str2, List<Record> list) {
        SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            for (Record updateOrInsertRecord : list) {
                updateOrInsertRecord(writableDatabase, str, str2, updateOrInsertRecord);
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public void conditionallyPutRecords(String str, String str2, List<Record> list, List<Record> list2) {
        Map hashMap = new HashMap();
        for (Record record : list2) {
            hashMap.put(record.getKey(), record);
        }
        list2 = this.helper.getWritableDatabase();
        list2.beginTransaction();
        try {
            for (Record record2 : list) {
                Record record3 = getRecord(str, str2, record2.getKey());
                Record record4 = (Record) hashMap.get(record2.getKey());
                if (!(record3 == null || record4 == null)) {
                    if (StringUtils.equals(record3.getValue(), record4.getValue()) && record3.getSyncCount() == record4.getSyncCount()) {
                        if (!StringUtils.equals(record3.getLastModifiedBy(), record4.getLastModifiedBy())) {
                        }
                    }
                }
                updateOrInsertRecord(list2, str, str2, record2);
            }
            list2.setTransactionSuccessful();
        } finally {
            list2.endTransaction();
        }
    }

    public void deleteDataset(String str, String str2) {
        String str3 = TAG;
        String str4 = "identity_id = ? AND dataset_name = ?";
        SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            int delete = writableDatabase.delete(TABLE_RECORDS, str4, new String[]{str, str2});
            Log.i(str3, String.format("%d records were deleted from dataset %s", new Object[]{Integer.valueOf(delete), str2}));
            ContentValues contentValues = new ContentValues();
            contentValues.put("last_modified_timestamp", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("last_sync_count", String.valueOf(-1));
            if (writableDatabase.update(TABLE_DATASETS, contentValues, str4, new String[]{str, str2}) != 1) {
                Log.e(str3, String.format("couldn't mark dataset %s deleted", new Object[]{str2}));
            } else {
                writableDatabase.setTransactionSuccessful();
            }
            writableDatabase.endTransaction();
        } catch (Throwable th) {
            writableDatabase.endTransaction();
        }
    }

    public void purgeDataset(String str, String str2) {
        deleteDataset(str, str2);
        if (this.helper.getWritableDatabase().delete(TABLE_DATASETS, "identity_id = ? AND dataset_name = ?", new String[]{str, str2}) != 1) {
            Log.e(TAG, String.format("failed to purge dataset %s", new Object[]{str2}));
        }
    }

    public long getLastSyncCount(String str, String str2) {
        Cursor query = this.helper.getWritableDatabase().query(TABLE_DATASETS, DatasetColumns.ALL, "identity_id = ? AND dataset_name = ?", new String[]{str, str2}, null, null, null);
        if (query.moveToFirst()) {
            str = (long) query.getInt(query.getColumnIndex("last_sync_count"));
        } else {
            Log.w(TAG, String.format("couldn't find %s in %s table", new Object[]{str2, TABLE_DATASETS}));
            str = 0;
        }
        query.close();
        return str;
    }

    public List<Record> getModifiedRecords(String str, String str2) {
        List<Record> arrayList = new ArrayList();
        str = this.helper.getWritableDatabase().query(TABLE_RECORDS, RecordColumns.ALL, "identity_id = ? AND dataset_name = ? AND modified = ?", new String[]{str, str2, String.valueOf(1)}, null, null, null);
        while (str.moveToNext() != null) {
            arrayList.add(cursorToRecord(str));
        }
        str.close();
        return arrayList;
    }

    public void close() {
        this.helper.close();
    }

    public void updateLastSyncCount(String str, String str2, long j) {
        SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("last_sync_count", Long.valueOf(j));
        contentValues.put("last_sync_timestamp", Long.valueOf(System.currentTimeMillis()));
        if (writableDatabase.update(TABLE_DATASETS, contentValues, "identity_id = ? AND dataset_name = ?", new String[]{str, str2}) != 1) {
            Log.e(TAG, String.format("failed to update last sync count of dataset %s", new Object[]{str2}));
        }
    }

    public void wipeData() {
        SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            writableDatabase.execSQL("DELETE FROM datasets");
            writableDatabase.execSQL("DELETE FROM records");
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    void updateLastModifiedTimestamp(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("last_modified_timestamp", Long.valueOf(System.currentTimeMillis()));
        if (sQLiteDatabase.update(TABLE_DATASETS, contentValues, "identity_id = ? AND dataset_name = ?", new String[]{str, str2}) != 1) {
            Log.w(TAG, String.format("failed to update last modified timestamp of dataset %s", new Object[]{str2}));
        }
    }

    void removeRecord(SQLiteDatabase sQLiteDatabase, String str, String str2, Record record) {
        if (sQLiteDatabase.delete(TABLE_RECORDS, "identity_id = ? AND dataset_name = ? AND key = ?", new String[]{str, str2, record.getKey()}) == null) {
            Log.w(TAG, String.format("failed to delete record %s from dataset %s", new Object[]{record.getKey(), str2}));
        }
    }

    void updateOrInsertRecord(SQLiteDatabase sQLiteDatabase, String str, String str2, Record record) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("identity_id", str);
        contentValues.put("dataset_name", str2);
        contentValues.put("key", record.getKey());
        contentValues.put("value", record.getValue());
        contentValues.put("sync_count", Long.valueOf(record.getSyncCount()));
        contentValues.put("modified", Boolean.valueOf(record.isModified()));
        contentValues.put("last_modified_by", record.getLastModifiedBy());
        if (record.getLastModifiedDate() != null) {
            contentValues.put("last_modified_timestamp", String.valueOf(record.getLastModifiedDate().getTime()));
        }
        if (record.getDeviceLastModifiedDate() != null) {
            contentValues.put("device_last_modified_timestamp", String.valueOf(record.getDeviceLastModifiedDate().getTime()));
        }
        if (sQLiteDatabase.replace(TABLE_RECORDS, null, contentValues) == -1) {
            Log.e(TAG, String.format("failed to store record [%s: %s] into dataset %s", new Object[]{record.getKey(), record.getValue(), str2}));
        }
    }

    Set<String> getCommonDatasetNames(String str, String str2) {
        Collection hashSet = new HashSet();
        Set<String> hashSet2 = new HashSet();
        if (!(str == null || str2 == null)) {
            String<DatasetMetadata> datasets = getDatasets(str2);
            for (DatasetMetadata datasetName : getDatasets(str)) {
                hashSet2.add(datasetName.getDatasetName());
            }
            for (DatasetMetadata datasetName2 : datasets) {
                hashSet.add(datasetName2.getDatasetName());
            }
            hashSet2.retainAll(hashSet);
        }
        return hashSet2;
    }

    public synchronized void changeIdentityId(String str, String str2) {
        SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            StringBuilder stringBuilder;
            if ("unknown".equals(str)) {
                Set<String> commonDatasetNames = getCommonDatasetNames(str, str2);
                if (commonDatasetNames.size() > 0) {
                    for (String str3 : commonDatasetNames) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("UPDATE datasets SET dataset_name = '");
                        stringBuilder2.append(str3);
                        stringBuilder2.append(".");
                        stringBuilder2.append(str);
                        stringBuilder2.append("'");
                        stringBuilder2.append(" WHERE ");
                        stringBuilder2.append("identity_id");
                        stringBuilder2.append(" = ?");
                        stringBuilder2.append(" AND ");
                        stringBuilder2.append("dataset_name");
                        stringBuilder2.append(" = ?");
                        writableDatabase.execSQL(stringBuilder2.toString(), new String[]{str, str3});
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("UPDATE records SET dataset_name = '");
                        stringBuilder2.append(str3);
                        stringBuilder2.append(".");
                        stringBuilder2.append(str);
                        stringBuilder2.append("'");
                        stringBuilder2.append(" WHERE ");
                        stringBuilder2.append("identity_id");
                        stringBuilder2.append(" = ?");
                        stringBuilder2.append(" AND ");
                        stringBuilder2.append("dataset_name");
                        stringBuilder2.append(" = ?");
                        writableDatabase.execSQL(stringBuilder2.toString(), new String[]{str, str3});
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE datasets SET identity_id = '");
                stringBuilder.append(str2);
                stringBuilder.append("'");
                stringBuilder.append(" WHERE ");
                stringBuilder.append("identity_id");
                stringBuilder.append(" = ?");
                writableDatabase.execSQL(stringBuilder.toString(), new String[]{str});
                stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE records SET identity_id = '");
                stringBuilder.append(str2);
                stringBuilder.append("'");
                stringBuilder.append(" WHERE ");
                stringBuilder.append("identity_id");
                stringBuilder.append(" = ?");
                writableDatabase.execSQL(stringBuilder.toString(), new String[]{str});
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("INSERT INTO datasets(identity_id,dataset_name,creation_timestamp,storage_size_bytes,record_count) SELECT '");
                stringBuilder.append(str2);
                stringBuilder.append("',");
                stringBuilder.append("dataset_name");
                stringBuilder.append(",");
                stringBuilder.append("creation_timestamp");
                stringBuilder.append(",");
                stringBuilder.append("storage_size_bytes");
                stringBuilder.append(",");
                stringBuilder.append("record_count");
                stringBuilder.append(" FROM ");
                stringBuilder.append(TABLE_DATASETS);
                stringBuilder.append(" WHERE ");
                stringBuilder.append("identity_id");
                stringBuilder.append(" = ?");
                writableDatabase.execSQL(stringBuilder.toString(), new String[]{str});
                stringBuilder = new StringBuilder();
                stringBuilder.append("INSERT INTO records(identity_id,dataset_name,key,value,last_modified_timestamp,last_modified_by,device_last_modified_timestamp) SELECT '");
                stringBuilder.append(str2);
                stringBuilder.append("',");
                stringBuilder.append("dataset_name");
                stringBuilder.append(",");
                stringBuilder.append("key");
                stringBuilder.append(",");
                stringBuilder.append("value");
                stringBuilder.append(",");
                stringBuilder.append("last_modified_timestamp");
                stringBuilder.append(",");
                stringBuilder.append("last_modified_by");
                stringBuilder.append(",");
                stringBuilder.append("device_last_modified_timestamp");
                stringBuilder.append(" FROM ");
                stringBuilder.append(TABLE_RECORDS);
                stringBuilder.append(" WHERE ");
                stringBuilder.append("identity_id");
                stringBuilder.append(" = ?");
                writableDatabase.execSQL(stringBuilder.toString(), new String[]{str});
                stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE datasets SET identity_id = '");
                stringBuilder.append(str2);
                stringBuilder.append("', ");
                stringBuilder.append("dataset_name");
                stringBuilder.append(" = ");
                stringBuilder.append("dataset_name");
                stringBuilder.append(" || '.");
                stringBuilder.append(str);
                stringBuilder.append("'");
                stringBuilder.append(" WHERE ");
                stringBuilder.append("identity_id");
                stringBuilder.append(" = ?");
                writableDatabase.execSQL(stringBuilder.toString(), new String[]{str});
                stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE records SET identity_id = '");
                stringBuilder.append(str2);
                stringBuilder.append("', ");
                stringBuilder.append("dataset_name");
                stringBuilder.append(" = ");
                stringBuilder.append("dataset_name");
                stringBuilder.append(" || '.");
                stringBuilder.append(str);
                stringBuilder.append("'");
                stringBuilder.append(" WHERE ");
                stringBuilder.append("identity_id");
                stringBuilder.append(" = ?");
                writableDatabase.execSQL(stringBuilder.toString(), new String[]{str});
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public void updateDatasetMetadata(String str, List<DatasetMetadata> list) {
        SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            for (DatasetMetadata updateDatasetMetadataInternal : list) {
                if (!updateDatasetMetadataInternal(writableDatabase, str, updateDatasetMetadataInternal)) {
                    Log.w(TAG, String.format("couldn't update dataset metadata %s", new Object[]{updateDatasetMetadataInternal.getDatasetName()}));
                }
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    DatasetMetadata getMetadataInternal(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        sQLiteDatabase = sQLiteDatabase.query(TABLE_DATASETS, DatasetColumns.ALL, "identity_id = ? AND dataset_name = ?", new String[]{str, str2}, null, null, null);
        str = sQLiteDatabase.moveToFirst() != null ? cursorToDatasetMetadata(sQLiteDatabase) : null;
        sQLiteDatabase.close();
        return str;
    }

    boolean updateDatasetMetadataInternal(SQLiteDatabase sQLiteDatabase, String str, DatasetMetadata datasetMetadata) {
        DatasetMetadata metadataInternal = getMetadataInternal(sQLiteDatabase, str, datasetMetadata.getDatasetName());
        ContentValues contentValues = new ContentValues();
        contentValues.put("identity_id", str);
        contentValues.put("dataset_name", datasetMetadata.getDatasetName());
        contentValues.put("creation_timestamp", Long.valueOf(datasetMetadata.getCreationDate().getTime()));
        contentValues.put("last_modified_timestamp", Long.valueOf(datasetMetadata.getLastModifiedDate().getTime()));
        contentValues.put("last_modified_by", datasetMetadata.getLastModifiedBy());
        contentValues.put("record_count", Long.valueOf(datasetMetadata.getRecordCount()));
        contentValues.put("storage_size_bytes", Long.valueOf(datasetMetadata.getStorageSizeBytes()));
        String str2 = TABLE_DATASETS;
        boolean z = false;
        if (metadataInternal == null) {
            if (sQLiteDatabase.insert(str2, null, contentValues) != -1) {
                z = true;
            }
            return z;
        }
        if (sQLiteDatabase.update(str2, contentValues, "identity_id = ? AND dataset_name = ?", new String[]{str, datasetMetadata.getDatasetName()}) == 1) {
            z = true;
        }
        return z;
    }
}
