package co.tinode.tinodesdk.p041db;

import co.tinode.tinodesdk.LocalData;
import co.tinode.tinodesdk.model.Subscription;

/* renamed from: co.tinode.tinodesdk.db.StoredSubscription */
/* loaded from: classes2.dex */
public class StoredSubscription implements LocalData.Payload {

    /* renamed from: id */
    public long f3952id;
    public int status;
    public long topicId;
    public long userId;

    public static long getId(Subscription subscription) {
        StoredSubscription storedSubscription = (StoredSubscription) subscription.getLocal();
        if (storedSubscription == null) {
            return -1L;
        }
        return storedSubscription.f3952id;
    }
}
