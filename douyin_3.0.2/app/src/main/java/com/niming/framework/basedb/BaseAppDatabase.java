package com.niming.framework.basedb;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {C4754e.class, C4750a.class}, version = 1)
/* loaded from: classes2.dex */
public abstract class BaseAppDatabase extends RoomDatabase {

    /* renamed from: a */
    private static volatile BaseAppDatabase f26538a;

    /* renamed from: a */
    public abstract ConfigDao mo9702a();

    /* renamed from: b */
    public abstract CacheDao mo9699b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static BaseAppDatabase m9703a(Context context) {
        if (f26538a == null) {
            synchronized (BaseAppDatabase.class) {
                if (f26538a == null) {
                    f26538a = (BaseAppDatabase) Room.m31898a(context.getApplicationContext(), BaseAppDatabase.class, "base_database").m31951a().m31943c();
                }
            }
        }
        return f26538a;
    }
}
