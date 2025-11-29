package androidx.room;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.room.k */
/* loaded from: classes.dex */
public class RoomMasterTable {

    /* renamed from: a */
    public static final String f8258a = "room_master_table";

    /* renamed from: b */
    public static final String f8259b = "room_master_table";

    /* renamed from: c */
    public static final String f8260c = "42";

    /* renamed from: d */
    public static final String f8261d = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";

    /* renamed from: e */
    public static final String f8262e = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1";

    /* renamed from: f */
    private static final String f8263f = "id";

    /* renamed from: g */
    private static final String f8264g = "identity_hash";

    /* renamed from: a */
    public static String m35894a(String str) {
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')";
    }

    private RoomMasterTable() {
    }
}
