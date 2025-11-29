package com.niming.framework.basedb;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {C5152e.class, C5148a.class}, version = 1)
/* loaded from: classes2.dex */
public abstract class BaseAppDatabase extends RoomDatabase {

    /* renamed from: a */
    private static volatile BaseAppDatabase f28748a;

    /* renamed from: a */
    public abstract ConfigDao mo12085a();

    /* renamed from: b */
    public abstract CacheDao mo12082b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static BaseAppDatabase m12086a(Context context) {
        if (f28748a == null) {
            synchronized (BaseAppDatabase.class) {
                if (f28748a == null) {
                    f28748a = (BaseAppDatabase) Room.m35896a(context.getApplicationContext(), BaseAppDatabase.class, "base_database").m35996a().m35983e();
                }
            }
        }
        return f28748a;
    }
}
