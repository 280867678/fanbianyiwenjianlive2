package com.amazonaws.mobileconnectors.cognito;

import android.util.Log;
import com.amazonaws.mobileconnectors.cognito.Dataset.SyncCallback;
import com.amazonaws.mobileconnectors.cognito.exceptions.DataStorageException;
import java.util.ArrayList;
import java.util.List;

public class DefaultSyncCallback implements SyncCallback {
    private static final String TAG = "DefaultSyncCallback";

    public void onSuccess(Dataset dataset, List<Record> list) {
        Log.i(TAG, String.format("%d records synced successfully.", new Object[]{Integer.valueOf(list.size())}));
    }

    public boolean onConflict(Dataset dataset, List<SyncConflict> list) {
        Log.i(TAG, "onConflict resolved with DefaultSyncCallback's default implementation (last writer wins).");
        List arrayList = new ArrayList(list.size());
        for (SyncConflict resolveWithLastWriterWins : list) {
            arrayList.add(resolveWithLastWriterWins.resolveWithLastWriterWins());
        }
        dataset.resolve(arrayList);
        return true;
    }

    public boolean onDatasetDeleted(Dataset dataset, String str) {
        Log.w(TAG, "onDatasetDeleted was called and DefaultSyncCallback doesn't provide an implementation for it");
        return null;
    }

    public boolean onDatasetsMerged(Dataset dataset, List<String> list) {
        Log.w(TAG, "onDatasetsMerged was called and DefaultSyncCallback doesn't provide an implementation for it");
        return null;
    }

    public void onFailure(DataStorageException dataStorageException) {
        Log.e(TAG, "Failure occurred during sync", dataStorageException);
    }
}
