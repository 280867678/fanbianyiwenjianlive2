package androidx.room;

import androidx.annotation.RestrictTo;

/* compiled from: RoomMasterTable.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class r1 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f1903a = "room_master_table";

    /* renamed from: b  reason: collision with root package name */
    public static final String f1904b = "room_master_table";

    /* renamed from: c  reason: collision with root package name */
    private static final String f1905c = "id";

    /* renamed from: d  reason: collision with root package name */
    private static final String f1906d = "identity_hash";
    public static final String e = "42";
    public static final String f = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";
    public static final String g = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1";

    private r1() {
    }

    public static String a(String str) {
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')";
    }
}
