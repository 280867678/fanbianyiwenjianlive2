package com.amazonaws.mobileconnectors.cognito;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.mobileconnectors.cognito.Dataset;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataConflictException;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;
import com.amazonaws.mobileconnectors.cognito.exceptions.DatasetNotFoundException;
import com.amazonaws.mobileconnectors.cognito.exceptions.NetworkException;
import com.amazonaws.mobileconnectors.cognito.internal.storage.LocalStorage;
import com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage;
import com.amazonaws.mobileconnectors.cognito.internal.util.DatasetUtils;
import com.amazonaws.mobileconnectors.cognito.internal.util.StringUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class DefaultDataset implements Dataset {
    private static final int MAX_RETRY = 3;
    private static final String TAG = "DefaultDataset";
    private final Context context;
    private final String datasetName;
    private final LocalStorage local;
    private SyncOnConnectivity pendingSyncRequest = null;
    private final CognitoCachingCredentialsProvider provider;
    private final RemoteDataStorage remote;

    public DefaultDataset(Context context, String str, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider, LocalStorage localStorage, RemoteDataStorage remoteDataStorage) {
        this.context = context;
        this.datasetName = str;
        this.provider = cognitoCachingCredentialsProvider;
        this.local = localStorage;
        this.remote = remoteDataStorage;
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public void put(String str, String str2) {
        this.local.putValue(getIdentityId(), this.datasetName, DatasetUtils.validateRecordKey(str), str2);
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public void remove(String str) {
        this.local.putValue(getIdentityId(), this.datasetName, DatasetUtils.validateRecordKey(str), null);
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public String get(String str) {
        return this.local.getValue(getIdentityId(), this.datasetName, DatasetUtils.validateRecordKey(str));
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public void synchronize(final Dataset.SyncCallback syncCallback) {
        if (syncCallback == null) {
            throw new IllegalArgumentException("callback can't ben null");
        } else if (!isNetworkAvailable(this.context)) {
            syncCallback.onFailure(new NetworkException("Network connectivity unavailable."));
        } else {
            discardPendingSyncRequest();
            new Thread(new Runnable() { // from class: com.amazonaws.mobileconnectors.cognito.DefaultDataset.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(DefaultDataset.TAG, "start to synchronize " + DefaultDataset.this.datasetName);
                    boolean z = false;
                    try {
                        List<String> localMergedDatasets = DefaultDataset.this.getLocalMergedDatasets();
                        boolean z2 = true;
                        if (!localMergedDatasets.isEmpty()) {
                            Log.i(DefaultDataset.TAG, "detected merge datasets " + DefaultDataset.this.datasetName);
                            z2 = syncCallback.onDatasetsMerged(DefaultDataset.this, localMergedDatasets);
                        }
                        if (z2) {
                            z = DefaultDataset.this.synchronizeInternal(syncCallback, 3);
                        }
                    } catch (Exception e) {
                        syncCallback.onFailure(new DataStorageException("Unknown exception", e));
                    }
                    if (z) {
                        Log.d(DefaultDataset.TAG, "successfully synchronize " + DefaultDataset.this.datasetName);
                        return;
                    }
                    Log.d(DefaultDataset.TAG, "failed to synchronize " + DefaultDataset.this.datasetName);
                }
            }).start();
        }
    }

    synchronized boolean synchronizeInternal(Dataset.SyncCallback syncCallback, int i) {
        if (i < 0) {
            Log.e(TAG, "synchronize failed because it exceeds maximum retry");
            return false;
        }
        long lastSyncCount = this.local.getLastSyncCount(getIdentityId(), this.datasetName);
        if (lastSyncCount == -1) {
            try {
                try {
                    this.remote.deleteDataset(this.datasetName);
                } catch (DatasetNotFoundException unused) {
                }
                this.local.purgeDataset(getIdentityId(), this.datasetName);
                syncCallback.onSuccess(this, Collections.emptyList());
                return true;
            } catch (DataStorageException e) {
                syncCallback.onFailure(e);
                return false;
            }
        } else {
            Log.d(TAG, "get latest modified records since " + lastSyncCount);
            try {
                RemoteDataStorage.DatasetUpdates listUpdates = this.remote.listUpdates(this.datasetName, lastSyncCount);
                if (!listUpdates.getMergedDatasetNameList().isEmpty()) {
                    if (syncCallback.onDatasetsMerged(this, new ArrayList(listUpdates.getMergedDatasetNameList()))) {
                        return synchronizeInternal(syncCallback, i - 1);
                    }
                    syncCallback.onFailure(new DataStorageException("Manual cancel"));
                    return false;
                } else if ((lastSyncCount == 0 || listUpdates.isExists()) && !listUpdates.isDeleted()) {
                    List<Record> records = listUpdates.getRecords();
                    long syncCount = listUpdates.getSyncCount();
                    if (!records.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<Record> it2 = records.iterator();
                        while (it2.hasNext()) {
                            Record next = it2.next();
                            Record record = this.local.getRecord(getIdentityId(), this.datasetName, next.getKey());
                            if (record != null && record.isModified() && record.getSyncCount() != next.getSyncCount() && !StringUtils.equals(record.getValue(), next.getValue())) {
                                arrayList.add(new SyncConflict(next, record));
                                it2.remove();
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Log.i(TAG, String.format("%d records in conflict!", Integer.valueOf(arrayList.size())));
                            if (!syncCallback.onConflict(this, arrayList)) {
                                return false;
                            }
                        }
                        if (!records.isEmpty()) {
                            Log.i(TAG, String.format("save %d records to local", Integer.valueOf(records.size())));
                            this.local.putRecords(getIdentityId(), this.datasetName, records);
                        }
                        Log.i(TAG, String.format("updated sync count %d", Long.valueOf(listUpdates.getSyncCount())));
                        this.local.updateLastSyncCount(getIdentityId(), this.datasetName, listUpdates.getSyncCount());
                    }
                    List<Record> modifiedRecords = getModifiedRecords();
                    if (!modifiedRecords.isEmpty()) {
                        Log.i(TAG, String.format("push %d records to remote", Integer.valueOf(modifiedRecords.size())));
                        try {
                            List<Record> putRecords = this.remote.putRecords(this.datasetName, modifiedRecords, listUpdates.getSyncSessionToken(), getSharedPreferences().getString("deviceId", null));
                            this.local.conditionallyPutRecords(getIdentityId(), this.datasetName, putRecords, modifiedRecords);
                            long j = 0;
                            for (Record record2 : putRecords) {
                                if (j < record2.getSyncCount()) {
                                    j = record2.getSyncCount();
                                }
                            }
                            if (j == syncCount + 1) {
                                Log.i(TAG, String.format("updated sync count %d", Long.valueOf(j)));
                                this.local.updateLastSyncCount(getIdentityId(), this.datasetName, j);
                            }
                        } catch (DataConflictException unused2) {
                            Log.i(TAG, "conflicts detected when pushing changes to remote.");
                            return synchronizeInternal(syncCallback, i - 1);
                        } catch (DataStorageException e2) {
                            syncCallback.onFailure(e2);
                            return false;
                        }
                    }
                    syncCallback.onSuccess(this, records);
                    return true;
                } else if (syncCallback.onDatasetDeleted(this, listUpdates.getDatasetName())) {
                    this.local.deleteDataset(getIdentityId(), this.datasetName);
                    this.local.purgeDataset(getIdentityId(), this.datasetName);
                    syncCallback.onSuccess(this, Collections.emptyList());
                    return true;
                } else {
                    syncCallback.onFailure(new DataStorageException("Manual cancel"));
                    return false;
                }
            } catch (DataStorageException e3) {
                syncCallback.onFailure(e3);
                return false;
            }
        }
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public List<Record> getAllRecords() {
        return this.local.getRecords(getIdentityId(), this.datasetName);
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public long getTotalSizeInBytes() {
        long j = 0;
        for (Record record : this.local.getRecords(getIdentityId(), this.datasetName)) {
            j += DatasetUtils.computeRecordSize(record);
        }
        return j;
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public long getSizeInBytes(String str) {
        return DatasetUtils.computeRecordSize(this.local.getRecord(getIdentityId(), this.datasetName, DatasetUtils.validateRecordKey(str)));
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public boolean isChanged(String str) {
        Record record = this.local.getRecord(getIdentityId(), this.datasetName, DatasetUtils.validateRecordKey(str));
        return record != null && record.isModified();
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public void delete() {
        this.local.deleteDataset(getIdentityId(), this.datasetName);
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public DatasetMetadata getDatasetMetadata() {
        return this.local.getDatasetMetadata(getIdentityId(), this.datasetName);
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public void resolve(List<Record> list) {
        this.local.putRecords(getIdentityId(), this.datasetName, list);
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public void putAll(Map<String, String> map) {
        for (String str : map.keySet()) {
            DatasetUtils.validateRecordKey(str);
        }
        this.local.putAllValues(getIdentityId(), this.datasetName, map);
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public Map<String, String> getAll() {
        HashMap hashMap = new HashMap();
        for (Record record : this.local.getRecords(getIdentityId(), this.datasetName)) {
            if (!record.isDeleted()) {
                hashMap.put(record.getKey(), record.getValue());
            }
        }
        return hashMap;
    }

    String getIdentityId() {
        return DatasetUtils.getIdentityId(this.provider);
    }

    List<Record> getModifiedRecords() {
        return this.local.getModifiedRecords(getIdentityId(), this.datasetName);
    }

    List<String> getLocalMergedDatasets() {
        ArrayList arrayList = new ArrayList();
        String str = this.datasetName + ".";
        for (DatasetMetadata datasetMetadata : this.local.getDatasets(getIdentityId())) {
            if (datasetMetadata.getDatasetName().startsWith(str)) {
                arrayList.add(datasetMetadata.getDatasetName());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SyncOnConnectivity extends BroadcastReceiver {
        WeakReference<Dataset.SyncCallback> callbackRef;
        WeakReference<Dataset> datasetRef;

        SyncOnConnectivity(Dataset dataset, Dataset.SyncCallback syncCallback) {
            this.datasetRef = new WeakReference<>(dataset);
            this.callbackRef = new WeakReference<>(syncCallback);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!DefaultDataset.isNetworkAvailable(context)) {
                Log.d(DefaultDataset.TAG, "Connectivity is unavailable.");
                return;
            }
            Log.d(DefaultDataset.TAG, "Connectivity is available. Try synchronizing.");
            context.unregisterReceiver(this);
            Dataset dataset = this.datasetRef.get();
            Dataset.SyncCallback syncCallback = this.callbackRef.get();
            if (dataset == null || syncCallback == null) {
                Log.w(DefaultDataset.TAG, "Abort syncOnConnectivity because either dataset or callback was garbage collected");
            } else {
                dataset.synchronize(syncCallback);
            }
        }
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public void synchronizeOnConnectivity(Dataset.SyncCallback syncCallback) {
        if (isNetworkAvailable(this.context)) {
            synchronize(syncCallback);
            return;
        }
        discardPendingSyncRequest();
        Log.d(TAG, "Connectivity is unavailable. Scheduling synchronize for when connectivity is resumed.");
        this.pendingSyncRequest = new SyncOnConnectivity(this, syncCallback);
        this.context.registerReceiver(this.pendingSyncRequest, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    void discardPendingSyncRequest() {
        if (this.pendingSyncRequest != null) {
            Log.d(TAG, "Discard previous pending sync request");
            synchronized (this) {
                try {
                    this.context.unregisterReceiver(this.pendingSyncRequest);
                } catch (IllegalArgumentException unused) {
                    Log.d(TAG, "SyncOnConnectivity has been unregistered.");
                }
                this.pendingSyncRequest = null;
            }
        }
    }

    static boolean isNetworkAvailable(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public long getLastSyncCount() {
        return this.local.getLastSyncCount(getIdentityId(), this.datasetName);
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public void unsubscribe() {
        String string = getSharedPreferences().getString("deviceId", "");
        if (!string.isEmpty()) {
            this.remote.unsubscribeFromDataset(this.datasetName, string);
            return;
        }
        throw new IllegalStateException("Device hasn't been registered yet");
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset
    public void subscribe() {
        String string = getSharedPreferences().getString("deviceId", "");
        if (!string.isEmpty()) {
            this.remote.subscribeToDataset(this.datasetName, string);
            return;
        }
        throw new IllegalStateException("Device hasn't been registered yet");
    }

    private SharedPreferences getSharedPreferences() {
        return this.context.getSharedPreferences("com.amazonaws.mobileconnectors.cognito", 0);
    }
}
