package co.tinode.tinodesdk.p041db;

import android.database.Cursor;
import co.tinode.tinodesdk.LocalData;
import co.tinode.tinodesdk.User;
import java.util.Date;

/* renamed from: co.tinode.tinodesdk.db.StoredUser */
/* loaded from: classes2.dex */
public class StoredUser implements LocalData.Payload {

    /* renamed from: id */
    public long f3954id;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r5v2, types: [P, java.lang.Object] */
    public static <Pu> void deserialize(User<Pu> user, Cursor cursor) {
        StoredUser storedUser = new StoredUser();
        storedUser.f3954id = cursor.getLong(0);
        user.uid = cursor.getString(2);
        user.updated = new Date(cursor.getLong(3));
        user.pub = BaseDb.deserialize(cursor.getString(5));
        user.setLocal(storedUser);
    }
}
