package co.tinode.tinodesdk.account;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.OperationApplicationException;
import android.net.Uri;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class BatchOperation {
    private final String TAG = "BatchOperation";
    private final ArrayList<ContentProviderOperation> mOperations = new ArrayList<>();
    private final ContentResolver mResolver;

    public BatchOperation(ContentResolver contentResolver) {
        this.mResolver = contentResolver;
    }

    public int size() {
        return this.mOperations.size();
    }

    public void add(ContentProviderOperation contentProviderOperation) {
        this.mOperations.add(contentProviderOperation);
    }

    public List<Uri> execute() {
        ArrayList arrayList = new ArrayList();
        if (this.mOperations.size() == 0) {
            return arrayList;
        }
        try {
            ContentProviderResult[] applyBatch = this.mResolver.applyBatch(Utils.SYNC_AUTHORITY, this.mOperations);
            if (applyBatch.length > 0) {
                for (ContentProviderResult contentProviderResult : applyBatch) {
                    arrayList.add(contentProviderResult.uri);
                }
            }
        } catch (OperationApplicationException | RemoteException e) {
            Log.e("BatchOperation", "storing contact data failed", e);
        }
        this.mOperations.clear();
        return arrayList;
    }
}
