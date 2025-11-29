package com.amazonaws.mobileconnectors.cognito;

import android.util.Log;
import com.amazonaws.mobileconnectors.cognito.Dataset;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DefaultSyncCallback implements Dataset.SyncCallback {
    private static final String TAG = "DefaultSyncCallback";

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset.SyncCallback
    public void onSuccess(Dataset dataset, List<Record> list) {
        Log.i(TAG, String.format("%d records synced successfully.", Integer.valueOf(list.size())));
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset.SyncCallback
    public boolean onConflict(Dataset dataset, List<SyncConflict> list) {
        Log.i(TAG, "onConflict resolved with DefaultSyncCallback's default implementation (last writer wins).");
        ArrayList arrayList = new ArrayList(list.size());
        for (SyncConflict syncConflict : list) {
            arrayList.add(syncConflict.resolveWithLastWriterWins());
        }
        dataset.resolve(arrayList);
        return true;
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset.SyncCallback
    public boolean onDatasetDeleted(Dataset dataset, String str) {
        Log.w(TAG, "onDatasetDeleted was called and DefaultSyncCallback doesn't provide an implementation for it");
        return false;
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset.SyncCallback
    public boolean onDatasetsMerged(Dataset dataset, List<String> list) {
        Log.w(TAG, "onDatasetsMerged was called and DefaultSyncCallback doesn't provide an implementation for it");
        return false;
    }

    @Override // com.amazonaws.mobileconnectors.cognito.Dataset.SyncCallback
    public void onFailure(DataStorageException dataStorageException) {
        Log.e(TAG, "Failure occurred during sync", dataStorageException);
    }
}
