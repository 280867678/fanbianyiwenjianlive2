package com.amazonaws.mobileconnectors.cognito;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.util.Log;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.mobileconnectors.cognito.Dataset.SyncCallback;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;
import com.amazonaws.mobileconnectors.cognito.exceptions.NetworkException;
import com.amazonaws.mobileconnectors.cognito.internal.storage.LocalStorage;
import com.amazonaws.mobileconnectors.cognito.internal.storage.RemoteDataStorage;
import com.amazonaws.mobileconnectors.cognito.internal.util.DatasetUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class DefaultDataset implements Dataset {
    private static final int MAX_RETRY = 3;
    private static final String TAG = "DefaultDataset";
    private final Context context;
    private final String datasetName;
    private final LocalStorage local;
    private SyncOnConnectivity pendingSyncRequest = null;
    private final CognitoCachingCredentialsProvider provider;
    private final RemoteDataStorage remote;

    static class SyncOnConnectivity extends BroadcastReceiver {
        WeakReference<SyncCallback> callbackRef;
        WeakReference<Dataset> datasetRef;

        SyncOnConnectivity(Dataset dataset, SyncCallback syncCallback) {
            this.datasetRef = new WeakReference(dataset);
            this.callbackRef = new WeakReference(syncCallback);
        }

        public void onReceive(Context context, Intent intent) {
            intent = DefaultDataset.isNetworkAvailable(context);
            String str = DefaultDataset.TAG;
            if (intent == null) {
                Log.d(str, "Connectivity is unavailable.");
                return;
            }
            Log.d(str, "Connectivity is available. Try synchronizing.");
            context.unregisterReceiver(this);
            Dataset dataset = (Dataset) this.datasetRef.get();
            SyncCallback syncCallback = (SyncCallback) this.callbackRef.get();
            if (dataset != null) {
                if (syncCallback != null) {
                    dataset.synchronize(syncCallback);
                }
            }
            Log.w(str, "Abort syncOnConnectivity because either dataset or callback was garbage collected");
        }
    }

    public DefaultDataset(Context context, String str, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider, LocalStorage localStorage, RemoteDataStorage remoteDataStorage) {
        this.context = context;
        this.datasetName = str;
        this.provider = cognitoCachingCredentialsProvider;
        this.local = localStorage;
        this.remote = remoteDataStorage;
    }

    public void put(String str, String str2) {
        this.local.putValue(getIdentityId(), this.datasetName, DatasetUtils.validateRecordKey(str), str2);
    }

    public void remove(String str) {
        this.local.putValue(getIdentityId(), this.datasetName, DatasetUtils.validateRecordKey(str), null);
    }

    public String get(String str) {
        return this.local.getValue(getIdentityId(), this.datasetName, DatasetUtils.validateRecordKey(str));
    }

    public void synchronize(final SyncCallback syncCallback) {
        if (syncCallback == null) {
            throw new IllegalArgumentException("callback can't ben null");
        } else if (isNetworkAvailable(this.context)) {
            discardPendingSyncRequest();
            new Thread(new Runnable() {
                public void run() {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("start to synchronize ");
                    stringBuilder.append(DefaultDataset.this.datasetName);
                    String stringBuilder2 = stringBuilder.toString();
                    String str = DefaultDataset.TAG;
                    Log.d(str, stringBuilder2);
                    boolean z = false;
                    try {
                        List localMergedDatasets = DefaultDataset.this.getLocalMergedDatasets();
                        boolean z2 = true;
                        if (!localMergedDatasets.isEmpty()) {
                            StringBuilder stringBuilder3 = new StringBuilder();
                            stringBuilder3.append("detected merge datasets ");
                            stringBuilder3.append(DefaultDataset.this.datasetName);
                            Log.i(str, stringBuilder3.toString());
                            z2 = syncCallback.onDatasetsMerged(DefaultDataset.this, localMergedDatasets);
                        }
                        if (z2) {
                            z = DefaultDataset.this.synchronizeInternal(syncCallback, 3);
                        }
                    } catch (Throwable e) {
                        syncCallback.onFailure(new DataStorageException("Unknown exception", e));
                    }
                    if (z) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("successfully synchronize ");
                        stringBuilder.append(DefaultDataset.this.datasetName);
                        Log.d(str, stringBuilder.toString());
                        return;
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("failed to synchronize ");
                    stringBuilder.append(DefaultDataset.this.datasetName);
                    Log.d(str, stringBuilder.toString());
                }
            }).start();
        } else {
            syncCallback.onFailure(new NetworkException("Network connectivity unavailable."));
        }
    }

    synchronized boolean synchronizeInternal(com.amazonaws.mobileconnectors.cognito.Dataset.SyncCallback r19, int r20) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r18 = this;
        r1 = r18;
        r2 = r19;
        monitor-enter(r18);
        r3 = 0;
        if (r20 >= 0) goto L_0x0011;
    L_0x0008:
        r0 = "DefaultDataset";	 Catch:{ all -> 0x0257 }
        r2 = "synchronize failed because it exceeds maximum retry";	 Catch:{ all -> 0x0257 }
        android.util.Log.e(r0, r2);	 Catch:{ all -> 0x0257 }
        monitor-exit(r18);
        return r3;
    L_0x0011:
        r0 = r1.local;	 Catch:{ all -> 0x0257 }
        r4 = r18.getIdentityId();	 Catch:{ all -> 0x0257 }
        r5 = r1.datasetName;	 Catch:{ all -> 0x0257 }
        r4 = r0.getLastSyncCount(r4, r5);	 Catch:{ all -> 0x0257 }
        r6 = -1;
        r0 = 1;
        r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));
        if (r8 != 0) goto L_0x0047;
    L_0x0024:
        r4 = r1.remote;	 Catch:{ DatasetNotFoundException -> 0x002e }
        r5 = r1.datasetName;	 Catch:{ DatasetNotFoundException -> 0x002e }
        r4.deleteDataset(r5);	 Catch:{ DatasetNotFoundException -> 0x002e }
        goto L_0x002e;
    L_0x002c:
        r0 = move-exception;
        goto L_0x0042;
    L_0x002e:
        r4 = r1.local;	 Catch:{ DataStorageException -> 0x002c }
        r5 = r18.getIdentityId();	 Catch:{ DataStorageException -> 0x002c }
        r6 = r1.datasetName;	 Catch:{ DataStorageException -> 0x002c }
        r4.purgeDataset(r5, r6);	 Catch:{ DataStorageException -> 0x002c }
        r4 = java.util.Collections.emptyList();	 Catch:{ DataStorageException -> 0x002c }
        r2.onSuccess(r1, r4);	 Catch:{ DataStorageException -> 0x002c }
        monitor-exit(r18);
        return r0;
    L_0x0042:
        r2.onFailure(r0);	 Catch:{ all -> 0x0257 }
        monitor-exit(r18);
        return r3;
    L_0x0047:
        r6 = "DefaultDataset";	 Catch:{ all -> 0x0257 }
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0257 }
        r7.<init>();	 Catch:{ all -> 0x0257 }
        r8 = "get latest modified records since ";	 Catch:{ all -> 0x0257 }
        r7.append(r8);	 Catch:{ all -> 0x0257 }
        r7.append(r4);	 Catch:{ all -> 0x0257 }
        r7 = r7.toString();	 Catch:{ all -> 0x0257 }
        android.util.Log.d(r6, r7);	 Catch:{ all -> 0x0257 }
        r6 = r1.remote;	 Catch:{ DataStorageException -> 0x0251 }
        r7 = r1.datasetName;	 Catch:{ DataStorageException -> 0x0251 }
        r6 = r6.listUpdates(r7, r4);	 Catch:{ DataStorageException -> 0x0251 }
        r7 = r6.getMergedDatasetNameList();	 Catch:{ all -> 0x0257 }
        r7 = r7.isEmpty();	 Catch:{ all -> 0x0257 }
        if (r7 != 0) goto L_0x0092;	 Catch:{ all -> 0x0257 }
    L_0x006f:
        r0 = new java.util.ArrayList;	 Catch:{ all -> 0x0257 }
        r4 = r6.getMergedDatasetNameList();	 Catch:{ all -> 0x0257 }
        r0.<init>(r4);	 Catch:{ all -> 0x0257 }
        r0 = r2.onDatasetsMerged(r1, r0);	 Catch:{ all -> 0x0257 }
        if (r0 == 0) goto L_0x0086;	 Catch:{ all -> 0x0257 }
    L_0x007e:
        r0 = r20 + -1;	 Catch:{ all -> 0x0257 }
        r0 = r1.synchronizeInternal(r2, r0);	 Catch:{ all -> 0x0257 }
        monitor-exit(r18);
        return r0;
    L_0x0086:
        r0 = new com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;	 Catch:{ all -> 0x0257 }
        r4 = "Manual cancel";	 Catch:{ all -> 0x0257 }
        r0.<init>(r4);	 Catch:{ all -> 0x0257 }
        r2.onFailure(r0);	 Catch:{ all -> 0x0257 }
        monitor-exit(r18);
        return r3;
    L_0x0092:
        r7 = 0;
        r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1));
        if (r9 == 0) goto L_0x009e;
    L_0x0098:
        r4 = r6.isExists();	 Catch:{ all -> 0x0257 }
        if (r4 == 0) goto L_0x00a4;	 Catch:{ all -> 0x0257 }
    L_0x009e:
        r4 = r6.isDeleted();	 Catch:{ all -> 0x0257 }
        if (r4 == 0) goto L_0x00d9;	 Catch:{ all -> 0x0257 }
    L_0x00a4:
        r4 = r6.getDatasetName();	 Catch:{ all -> 0x0257 }
        r4 = r2.onDatasetDeleted(r1, r4);	 Catch:{ all -> 0x0257 }
        if (r4 == 0) goto L_0x00cd;	 Catch:{ all -> 0x0257 }
    L_0x00ae:
        r3 = r1.local;	 Catch:{ all -> 0x0257 }
        r4 = r18.getIdentityId();	 Catch:{ all -> 0x0257 }
        r5 = r1.datasetName;	 Catch:{ all -> 0x0257 }
        r3.deleteDataset(r4, r5);	 Catch:{ all -> 0x0257 }
        r3 = r1.local;	 Catch:{ all -> 0x0257 }
        r4 = r18.getIdentityId();	 Catch:{ all -> 0x0257 }
        r5 = r1.datasetName;	 Catch:{ all -> 0x0257 }
        r3.purgeDataset(r4, r5);	 Catch:{ all -> 0x0257 }
        r3 = java.util.Collections.emptyList();	 Catch:{ all -> 0x0257 }
        r2.onSuccess(r1, r3);	 Catch:{ all -> 0x0257 }
        monitor-exit(r18);
        return r0;
    L_0x00cd:
        r0 = new com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;	 Catch:{ all -> 0x0257 }
        r4 = "Manual cancel";	 Catch:{ all -> 0x0257 }
        r0.<init>(r4);	 Catch:{ all -> 0x0257 }
        r2.onFailure(r0);	 Catch:{ all -> 0x0257 }
        monitor-exit(r18);
        return r3;
    L_0x00d9:
        r4 = r6.getRecords();	 Catch:{ all -> 0x0257 }
        r9 = r6.getSyncCount();	 Catch:{ all -> 0x0257 }
        r5 = r4.isEmpty();	 Catch:{ all -> 0x0257 }
        if (r5 != 0) goto L_0x01af;	 Catch:{ all -> 0x0257 }
    L_0x00e7:
        r5 = new java.util.ArrayList;	 Catch:{ all -> 0x0257 }
        r5.<init>();	 Catch:{ all -> 0x0257 }
        r11 = r4.iterator();	 Catch:{ all -> 0x0257 }
    L_0x00f0:
        r12 = r11.hasNext();	 Catch:{ all -> 0x0257 }
        if (r12 == 0) goto L_0x013c;	 Catch:{ all -> 0x0257 }
    L_0x00f6:
        r12 = r11.next();	 Catch:{ all -> 0x0257 }
        r12 = (com.amazonaws.mobileconnectors.cognito.Record) r12;	 Catch:{ all -> 0x0257 }
        r13 = r1.local;	 Catch:{ all -> 0x0257 }
        r14 = r18.getIdentityId();	 Catch:{ all -> 0x0257 }
        r15 = r1.datasetName;	 Catch:{ all -> 0x0257 }
        r7 = r12.getKey();	 Catch:{ all -> 0x0257 }
        r7 = r13.getRecord(r14, r15, r7);	 Catch:{ all -> 0x0257 }
        if (r7 == 0) goto L_0x0139;	 Catch:{ all -> 0x0257 }
    L_0x010e:
        r8 = r7.isModified();	 Catch:{ all -> 0x0257 }
        if (r8 == 0) goto L_0x0139;	 Catch:{ all -> 0x0257 }
    L_0x0114:
        r13 = r7.getSyncCount();	 Catch:{ all -> 0x0257 }
        r16 = r12.getSyncCount();	 Catch:{ all -> 0x0257 }
        r8 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1));	 Catch:{ all -> 0x0257 }
        if (r8 == 0) goto L_0x0139;	 Catch:{ all -> 0x0257 }
    L_0x0120:
        r8 = r7.getValue();	 Catch:{ all -> 0x0257 }
        r13 = r12.getValue();	 Catch:{ all -> 0x0257 }
        r8 = com.amazonaws.mobileconnectors.cognito.internal.util.StringUtils.equals(r8, r13);	 Catch:{ all -> 0x0257 }
        if (r8 != 0) goto L_0x0139;	 Catch:{ all -> 0x0257 }
    L_0x012e:
        r8 = new com.amazonaws.mobileconnectors.cognito.SyncConflict;	 Catch:{ all -> 0x0257 }
        r8.<init>(r12, r7);	 Catch:{ all -> 0x0257 }
        r5.add(r8);	 Catch:{ all -> 0x0257 }
        r11.remove();	 Catch:{ all -> 0x0257 }
    L_0x0139:
        r7 = 0;	 Catch:{ all -> 0x0257 }
        goto L_0x00f0;	 Catch:{ all -> 0x0257 }
    L_0x013c:
        r7 = r5.isEmpty();	 Catch:{ all -> 0x0257 }
        if (r7 != 0) goto L_0x0161;	 Catch:{ all -> 0x0257 }
    L_0x0142:
        r7 = "DefaultDataset";	 Catch:{ all -> 0x0257 }
        r8 = "%d records in conflict!";	 Catch:{ all -> 0x0257 }
        r11 = new java.lang.Object[r0];	 Catch:{ all -> 0x0257 }
        r12 = r5.size();	 Catch:{ all -> 0x0257 }
        r12 = java.lang.Integer.valueOf(r12);	 Catch:{ all -> 0x0257 }
        r11[r3] = r12;	 Catch:{ all -> 0x0257 }
        r8 = java.lang.String.format(r8, r11);	 Catch:{ all -> 0x0257 }
        android.util.Log.i(r7, r8);	 Catch:{ all -> 0x0257 }
        r5 = r2.onConflict(r1, r5);	 Catch:{ all -> 0x0257 }
        if (r5 != 0) goto L_0x0161;
    L_0x015f:
        monitor-exit(r18);
        return r3;
    L_0x0161:
        r5 = r4.isEmpty();	 Catch:{ all -> 0x0257 }
        if (r5 != 0) goto L_0x0189;	 Catch:{ all -> 0x0257 }
    L_0x0167:
        r5 = "DefaultDataset";	 Catch:{ all -> 0x0257 }
        r7 = "save %d records to local";	 Catch:{ all -> 0x0257 }
        r8 = new java.lang.Object[r0];	 Catch:{ all -> 0x0257 }
        r11 = r4.size();	 Catch:{ all -> 0x0257 }
        r11 = java.lang.Integer.valueOf(r11);	 Catch:{ all -> 0x0257 }
        r8[r3] = r11;	 Catch:{ all -> 0x0257 }
        r7 = java.lang.String.format(r7, r8);	 Catch:{ all -> 0x0257 }
        android.util.Log.i(r5, r7);	 Catch:{ all -> 0x0257 }
        r5 = r1.local;	 Catch:{ all -> 0x0257 }
        r7 = r18.getIdentityId();	 Catch:{ all -> 0x0257 }
        r8 = r1.datasetName;	 Catch:{ all -> 0x0257 }
        r5.putRecords(r7, r8, r4);	 Catch:{ all -> 0x0257 }
    L_0x0189:
        r5 = "DefaultDataset";	 Catch:{ all -> 0x0257 }
        r7 = "updated sync count %d";	 Catch:{ all -> 0x0257 }
        r8 = new java.lang.Object[r0];	 Catch:{ all -> 0x0257 }
        r11 = r6.getSyncCount();	 Catch:{ all -> 0x0257 }
        r11 = java.lang.Long.valueOf(r11);	 Catch:{ all -> 0x0257 }
        r8[r3] = r11;	 Catch:{ all -> 0x0257 }
        r7 = java.lang.String.format(r7, r8);	 Catch:{ all -> 0x0257 }
        android.util.Log.i(r5, r7);	 Catch:{ all -> 0x0257 }
        r5 = r1.local;	 Catch:{ all -> 0x0257 }
        r7 = r18.getIdentityId();	 Catch:{ all -> 0x0257 }
        r8 = r1.datasetName;	 Catch:{ all -> 0x0257 }
        r11 = r6.getSyncCount();	 Catch:{ all -> 0x0257 }
        r5.updateLastSyncCount(r7, r8, r11);	 Catch:{ all -> 0x0257 }
    L_0x01af:
        r5 = r18.getModifiedRecords();	 Catch:{ all -> 0x0257 }
        r7 = r5.isEmpty();	 Catch:{ all -> 0x0257 }
        if (r7 != 0) goto L_0x024c;	 Catch:{ all -> 0x0257 }
    L_0x01b9:
        r7 = "DefaultDataset";	 Catch:{ all -> 0x0257 }
        r8 = "push %d records to remote";	 Catch:{ all -> 0x0257 }
        r11 = new java.lang.Object[r0];	 Catch:{ all -> 0x0257 }
        r12 = r5.size();	 Catch:{ all -> 0x0257 }
        r12 = java.lang.Integer.valueOf(r12);	 Catch:{ all -> 0x0257 }
        r11[r3] = r12;	 Catch:{ all -> 0x0257 }
        r8 = java.lang.String.format(r8, r11);	 Catch:{ all -> 0x0257 }
        android.util.Log.i(r7, r8);	 Catch:{ all -> 0x0257 }
        r7 = r18.getSharedPreferences();	 Catch:{ DataConflictException -> 0x023d, DataStorageException -> 0x0237 }
        r8 = "deviceId";	 Catch:{ DataConflictException -> 0x023d, DataStorageException -> 0x0237 }
        r11 = 0;	 Catch:{ DataConflictException -> 0x023d, DataStorageException -> 0x0237 }
        r7 = r7.getString(r8, r11);	 Catch:{ DataConflictException -> 0x023d, DataStorageException -> 0x0237 }
        r8 = r1.remote;	 Catch:{ DataConflictException -> 0x023d, DataStorageException -> 0x0237 }
        r11 = r1.datasetName;	 Catch:{ DataConflictException -> 0x023d, DataStorageException -> 0x0237 }
        r6 = r6.getSyncSessionToken();	 Catch:{ DataConflictException -> 0x023d, DataStorageException -> 0x0237 }
        r6 = r8.putRecords(r11, r5, r6, r7);	 Catch:{ DataConflictException -> 0x023d, DataStorageException -> 0x0237 }
        r7 = r1.local;	 Catch:{ all -> 0x0257 }
        r8 = r18.getIdentityId();	 Catch:{ all -> 0x0257 }
        r11 = r1.datasetName;	 Catch:{ all -> 0x0257 }
        r7.conditionallyPutRecords(r8, r11, r6, r5);	 Catch:{ all -> 0x0257 }
        r5 = r6.iterator();	 Catch:{ all -> 0x0257 }
        r6 = 0;	 Catch:{ all -> 0x0257 }
    L_0x01f8:
        r8 = r5.hasNext();	 Catch:{ all -> 0x0257 }
        if (r8 == 0) goto L_0x0211;	 Catch:{ all -> 0x0257 }
    L_0x01fe:
        r8 = r5.next();	 Catch:{ all -> 0x0257 }
        r8 = (com.amazonaws.mobileconnectors.cognito.Record) r8;	 Catch:{ all -> 0x0257 }
        r11 = r8.getSyncCount();	 Catch:{ all -> 0x0257 }
        r13 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1));	 Catch:{ all -> 0x0257 }
        if (r13 >= 0) goto L_0x01f8;	 Catch:{ all -> 0x0257 }
    L_0x020c:
        r6 = r8.getSyncCount();	 Catch:{ all -> 0x0257 }
        goto L_0x01f8;	 Catch:{ all -> 0x0257 }
    L_0x0211:
        r11 = 1;	 Catch:{ all -> 0x0257 }
        r9 = r9 + r11;	 Catch:{ all -> 0x0257 }
        r5 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1));	 Catch:{ all -> 0x0257 }
        if (r5 != 0) goto L_0x024c;	 Catch:{ all -> 0x0257 }
    L_0x0218:
        r5 = "DefaultDataset";	 Catch:{ all -> 0x0257 }
        r8 = "updated sync count %d";	 Catch:{ all -> 0x0257 }
        r9 = new java.lang.Object[r0];	 Catch:{ all -> 0x0257 }
        r10 = java.lang.Long.valueOf(r6);	 Catch:{ all -> 0x0257 }
        r9[r3] = r10;	 Catch:{ all -> 0x0257 }
        r3 = java.lang.String.format(r8, r9);	 Catch:{ all -> 0x0257 }
        android.util.Log.i(r5, r3);	 Catch:{ all -> 0x0257 }
        r3 = r1.local;	 Catch:{ all -> 0x0257 }
        r5 = r18.getIdentityId();	 Catch:{ all -> 0x0257 }
        r8 = r1.datasetName;	 Catch:{ all -> 0x0257 }
        r3.updateLastSyncCount(r5, r8, r6);	 Catch:{ all -> 0x0257 }
        goto L_0x024c;	 Catch:{ all -> 0x0257 }
    L_0x0237:
        r0 = move-exception;	 Catch:{ all -> 0x0257 }
        r2.onFailure(r0);	 Catch:{ all -> 0x0257 }
        monitor-exit(r18);
        return r3;
    L_0x023d:
        r0 = "DefaultDataset";	 Catch:{ all -> 0x0257 }
        r3 = "conflicts detected when pushing changes to remote.";	 Catch:{ all -> 0x0257 }
        android.util.Log.i(r0, r3);	 Catch:{ all -> 0x0257 }
        r0 = r20 + -1;	 Catch:{ all -> 0x0257 }
        r0 = r1.synchronizeInternal(r2, r0);	 Catch:{ all -> 0x0257 }
        monitor-exit(r18);
        return r0;
    L_0x024c:
        r2.onSuccess(r1, r4);	 Catch:{ all -> 0x0257 }
        monitor-exit(r18);
        return r0;
    L_0x0251:
        r0 = move-exception;
        r2.onFailure(r0);	 Catch:{ all -> 0x0257 }
        monitor-exit(r18);
        return r3;
    L_0x0257:
        r0 = move-exception;
        monitor-exit(r18);
        goto L_0x025b;
    L_0x025a:
        throw r0;
    L_0x025b:
        goto L_0x025a;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognito.DefaultDataset.synchronizeInternal(com.amazonaws.mobileconnectors.cognito.Dataset$SyncCallback, int):boolean");
    }

    public List<Record> getAllRecords() {
        return this.local.getRecords(getIdentityId(), this.datasetName);
    }

    public long getTotalSizeInBytes() {
        long j = 0;
        for (Record computeRecordSize : this.local.getRecords(getIdentityId(), this.datasetName)) {
            j += DatasetUtils.computeRecordSize(computeRecordSize);
        }
        return j;
    }

    public long getSizeInBytes(String str) {
        return DatasetUtils.computeRecordSize(this.local.getRecord(getIdentityId(), this.datasetName, DatasetUtils.validateRecordKey(str)));
    }

    public boolean isChanged(String str) {
        str = this.local.getRecord(getIdentityId(), this.datasetName, DatasetUtils.validateRecordKey(str));
        return (str == null || str.isModified() == null) ? null : true;
    }

    public void delete() {
        this.local.deleteDataset(getIdentityId(), this.datasetName);
    }

    public DatasetMetadata getDatasetMetadata() {
        return this.local.getDatasetMetadata(getIdentityId(), this.datasetName);
    }

    public void resolve(List<Record> list) {
        this.local.putRecords(getIdentityId(), this.datasetName, list);
    }

    public void putAll(Map<String, String> map) {
        for (String validateRecordKey : map.keySet()) {
            DatasetUtils.validateRecordKey(validateRecordKey);
        }
        this.local.putAllValues(getIdentityId(), this.datasetName, map);
    }

    public Map<String, String> getAll() {
        Map<String, String> hashMap = new HashMap();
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
        List<String> arrayList = new ArrayList();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.datasetName);
        stringBuilder.append(".");
        String stringBuilder2 = stringBuilder.toString();
        for (DatasetMetadata datasetMetadata : this.local.getDatasets(getIdentityId())) {
            if (datasetMetadata.getDatasetName().startsWith(stringBuilder2)) {
                arrayList.add(datasetMetadata.getDatasetName());
            }
        }
        return arrayList;
    }

    public void synchronizeOnConnectivity(SyncCallback syncCallback) {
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
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = r2.pendingSyncRequest;
        if (r0 == 0) goto L_0x0024;
    L_0x0004:
        r0 = "DefaultDataset";
        r1 = "Discard previous pending sync request";
        android.util.Log.d(r0, r1);
        monitor-enter(r2);
        r0 = r2.context;	 Catch:{ IllegalArgumentException -> 0x0016 }
        r1 = r2.pendingSyncRequest;	 Catch:{ IllegalArgumentException -> 0x0016 }
        r0.unregisterReceiver(r1);	 Catch:{ IllegalArgumentException -> 0x0016 }
        goto L_0x001d;
    L_0x0014:
        r0 = move-exception;
        goto L_0x0022;
    L_0x0016:
        r0 = "DefaultDataset";	 Catch:{ all -> 0x0014 }
        r1 = "SyncOnConnectivity has been unregistered.";	 Catch:{ all -> 0x0014 }
        android.util.Log.d(r0, r1);	 Catch:{ all -> 0x0014 }
    L_0x001d:
        r0 = 0;	 Catch:{ all -> 0x0014 }
        r2.pendingSyncRequest = r0;	 Catch:{ all -> 0x0014 }
        monitor-exit(r2);	 Catch:{ all -> 0x0014 }
        goto L_0x0024;	 Catch:{ all -> 0x0014 }
    L_0x0022:
        monitor-exit(r2);	 Catch:{ all -> 0x0014 }
        throw r0;
    L_0x0024:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognito.DefaultDataset.discardPendingSyncRequest():void");
    }

    static boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        boolean z = false;
        if (connectivityManager == null) {
            return false;
        }
        context = connectivityManager.getActiveNetworkInfo();
        if (!(context == null || context.isConnected() == null)) {
            z = true;
        }
        return z;
    }

    public long getLastSyncCount() {
        return this.local.getLastSyncCount(getIdentityId(), this.datasetName);
    }

    public void unsubscribe() {
        String string = getSharedPreferences().getString("deviceId", "");
        if (string.isEmpty()) {
            throw new IllegalStateException("Device hasn't been registered yet");
        }
        this.remote.unsubscribeFromDataset(this.datasetName, string);
    }

    public void subscribe() {
        String string = getSharedPreferences().getString("deviceId", "");
        if (string.isEmpty()) {
            throw new IllegalStateException("Device hasn't been registered yet");
        }
        this.remote.subscribeToDataset(this.datasetName, string);
    }

    private SharedPreferences getSharedPreferences() {
        return this.context.getSharedPreferences("com.amazonaws.mobileconnectors.cognito", 0);
    }
}
