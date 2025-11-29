package androidx.room;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;

/* renamed from: androidx.room.e */
/* loaded from: classes.dex */
public class Room {

    /* renamed from: a */
    static final String f6899a = "ROOM";

    /* renamed from: b */
    public static final String f6900b = "room_master_table";

    /* renamed from: c */
    private static final String f6901c = "_CursorConverter";

    @NonNull
    /* renamed from: a */
    public static <T extends RoomDatabase> RoomDatabase.C0914a<T> m31898a(@NonNull Context context, @NonNull Class<T> cls, @NonNull String str) {
        if (str != null && str.trim().length() != 0) {
            return new RoomDatabase.C0914a<>(context, cls, str);
        }
        throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
    }

    @NonNull
    /* renamed from: a */
    public static <T extends RoomDatabase> RoomDatabase.C0914a<T> m31899a(@NonNull Context context, @NonNull Class<T> cls) {
        return new RoomDatabase.C0914a<>(context, cls, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public static <T, C> T m31897a(Class<C> cls, String str) {
        String str2;
        String name = cls.getPackage().getName();
        String canonicalName = cls.getCanonicalName();
        if (!name.isEmpty()) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String str3 = canonicalName.replace('.', '_') + str;
        try {
            if (name.isEmpty()) {
                str2 = str3;
            } else {
                str2 = name + "." + str3;
            }
            return (T) Class.forName(str2).newInstance();
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("cannot find implementation for " + cls.getCanonicalName() + ". " + str3 + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor" + cls.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName());
        }
    }
}
