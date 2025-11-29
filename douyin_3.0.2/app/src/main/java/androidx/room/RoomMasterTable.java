package androidx.room;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.room.f */
/* loaded from: classes.dex */
public class RoomMasterTable {

    /* renamed from: a */
    public static final String f6902a = "room_master_table";

    /* renamed from: b */
    public static final String f6903b = "room_master_table";

    /* renamed from: c */
    public static final String f6904c = "42";

    /* renamed from: d */
    public static final String f6905d = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";

    /* renamed from: e */
    public static final String f6906e = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1";

    /* renamed from: f */
    private static final String f6907f = "id";

    /* renamed from: g */
    private static final String f6908g = "identity_hash";

    /* renamed from: a */
    public static String m31896a(String str) {
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"" + str + "\")";
    }

    private RoomMasterTable() {
    }
}
