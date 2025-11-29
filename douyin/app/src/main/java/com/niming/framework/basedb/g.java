package com.niming.framework.basedb;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.c2.c;
import androidx.room.e1;
import androidx.room.t1;
import androidx.room.y1;
import b.k.a.h;
import java.util.Collections;
import java.util.List;

/* compiled from: ConfigDao_Impl.java */
/* loaded from: classes2.dex */
public final class g implements f {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f8286a;

    /* renamed from: b  reason: collision with root package name */
    private final e1<e> f8287b;

    /* renamed from: c  reason: collision with root package name */
    private final y1 f8288c;

    /* compiled from: ConfigDao_Impl.java */
    /* loaded from: classes2.dex */
    class a extends e1<e> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        /* renamed from: a */
        public void bind(h hVar, e eVar) {
            if (eVar.a() == null) {
                hVar.d(1);
            } else {
                hVar.a(1, eVar.a());
            }
            if (eVar.b() == null) {
                hVar.d(2);
            } else {
                hVar.a(2, eVar.b());
            }
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "INSERT OR REPLACE INTO `config_table` (`m_key`,`value`) VALUES (?,?)";
        }
    }

    /* compiled from: ConfigDao_Impl.java */
    /* loaded from: classes2.dex */
    class b extends y1 {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.y1
        public String createQuery() {
            return "delete from config_table where m_key=?";
        }
    }

    public g(RoomDatabase roomDatabase) {
        this.f8286a = roomDatabase;
        this.f8287b = new a(roomDatabase);
        this.f8288c = new b(roomDatabase);
    }

    @Override // com.niming.framework.basedb.f
    public void a(e eVar) {
        this.f8286a.assertNotSuspendingTransaction();
        this.f8286a.beginTransaction();
        try {
            this.f8287b.insert((e1<e>) eVar);
            this.f8286a.setTransactionSuccessful();
        } finally {
            this.f8286a.endTransaction();
        }
    }

    @Override // com.niming.framework.basedb.f
    public void delete(String str) {
        this.f8286a.assertNotSuspendingTransaction();
        h acquire = this.f8288c.acquire();
        if (str == null) {
            acquire.d(1);
        } else {
            acquire.a(1, str);
        }
        this.f8286a.beginTransaction();
        try {
            acquire.v();
            this.f8286a.setTransactionSuccessful();
        } finally {
            this.f8286a.endTransaction();
            this.f8288c.release(acquire);
        }
    }

    @Override // com.niming.framework.basedb.f
    public e get(String str) {
        t1 b2 = t1.b("select * from config_table where m_key =?", 1);
        if (str == null) {
            b2.d(1);
        } else {
            b2.a(1, str);
        }
        this.f8286a.assertNotSuspendingTransaction();
        e eVar = null;
        String str2 = null;
        Cursor a2 = c.a(this.f8286a, b2, false, null);
        try {
            int c2 = androidx.room.c2.b.c(a2, "m_key");
            int c3 = androidx.room.c2.b.c(a2, "value");
            if (a2.moveToFirst()) {
                e eVar2 = new e();
                eVar2.a(a2.isNull(c2) ? null : a2.getString(c2));
                if (!a2.isNull(c3)) {
                    str2 = a2.getString(c3);
                }
                eVar2.b(str2);
                eVar = eVar2;
            }
            return eVar;
        } finally {
            a2.close();
            b2.d();
        }
    }

    public static List<Class<?>> a() {
        return Collections.emptyList();
    }
}
