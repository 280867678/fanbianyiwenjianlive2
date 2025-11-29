package co.tinode.tinodesdk.p041db;

import android.database.Cursor;
import android.util.Log;
import co.tinode.tinodesdk.LocalData;
import co.tinode.tinodesdk.Topic;
import java.util.Date;

/* renamed from: co.tinode.tinodesdk.db.StoredTopic */
/* loaded from: classes3.dex */
public class StoredTopic implements LocalData.Payload {
    private static final String TAG = "StoredTopic";

    /* renamed from: id */
    public long f3953id;
    public Date lastUsed;
    public int maxLocalSeq;
    public int minLocalSeq;
    public int nextUnsentId;
    public int status;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void deserialize(Topic topic, Cursor cursor) {
        StoredTopic storedTopic = new StoredTopic();
        storedTopic.f3953id = cursor.getLong(0);
        storedTopic.status = cursor.getInt(2);
        storedTopic.lastUsed = new Date(cursor.getLong(15));
        storedTopic.minLocalSeq = cursor.getInt(16);
        storedTopic.maxLocalSeq = cursor.getInt(17);
        storedTopic.nextUnsentId = cursor.getInt(18);
        topic.setUpdated(new Date(cursor.getLong(7)));
        topic.setTouched(storedTopic.lastUsed);
        topic.setRead(cursor.getInt(8));
        topic.setRecv(cursor.getInt(9));
        topic.setSeq(cursor.getInt(10));
        topic.setClear(cursor.getInt(11));
        topic.setMaxDel(cursor.getInt(12));
        topic.setTags(BaseDb.deserializeTags(cursor.getString(19)));
        topic.setPub(BaseDb.deserialize(cursor.getString(20)));
        topic.setPriv(BaseDb.deserialize(cursor.getString(21)));
        topic.setAccessMode(BaseDb.deserializeMode(cursor.getString(13)));
        topic.setDefacs(BaseDb.deserializeDefacs(cursor.getString(14)));
        topic.setOrderId(cursor.getString(22));
        topic.setUserType(cursor.getInt(23));
        topic.setUserId(cursor.getString(24));
        topic.setWorkOrderId(cursor.getString(25));
        topic.setLocal(storedTopic);
    }

    public static long getId(Topic topic) {
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        if (storedTopic != null) {
            return storedTopic.f3953id;
        }
        return -1L;
    }

    public static boolean isAllDataLoaded(Topic topic) {
        String str;
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        StringBuilder sb = new StringBuilder();
        sb.append("Is all data loaded? ");
        if (storedTopic == null) {
            str = "st=null";
        } else {
            str = "st.min=" + storedTopic.minLocalSeq;
        }
        sb.append(str);
        sb.append(", topic.seq=");
        sb.append(topic.getSeq());
        Log.d(TAG, sb.toString());
        if (topic.getSeq() != 0) {
            return storedTopic != null && storedTopic.minLocalSeq == 1;
        }
        return true;
    }

    public static boolean isAllDataLoadedNotFirst(Topic topic) {
        String str;
        int i;
        StoredTopic storedTopic = (StoredTopic) topic.getLocal();
        StringBuilder sb = new StringBuilder();
        sb.append("Is all data loaded not first? ");
        if (storedTopic == null) {
            str = "st=null";
        } else {
            str = "st.min=" + storedTopic.minLocalSeq;
        }
        sb.append(str);
        sb.append(", topic.seq=");
        sb.append(topic.getSeq());
        Log.d(TAG, sb.toString());
        return storedTopic != null && (i = storedTopic.minLocalSeq) > 1 && i < topic.getSeq();
    }
}
