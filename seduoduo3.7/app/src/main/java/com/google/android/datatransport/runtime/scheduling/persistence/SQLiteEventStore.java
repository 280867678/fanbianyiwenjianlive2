package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
@WorkerThread
/* loaded from: classes.dex */
public class SQLiteEventStore implements EventStore, SynchronizationGuard {

    /* renamed from: a */
    public static final Encoding f13638a = Encoding.m31182a("proto");

    /* renamed from: b */
    public final SchemaManager f13639b;

    /* renamed from: c */
    public final Clock f13640c;

    /* renamed from: d */
    public final Clock f13641d;

    /* renamed from: e */
    public final EventStoreConfig f13642e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Function<T, U> {
        U apply(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Metadata {

        /* renamed from: a */
        public final String f13643a;

        /* renamed from: b */
        public final String f13644b;

        public Metadata(String str, String str2) {
            this.f13643a = str;
            this.f13644b = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Producer<T> {
        /* renamed from: a */
        T mo30845a();
    }

    @Inject
    public SQLiteEventStore(@WallTime Clock clock, @Monotonic Clock clock2, EventStoreConfig eventStoreConfig, SchemaManager schemaManager) {
        this.f13639b = schemaManager;
        this.f13640c = clock;
        this.f13641d = clock2;
        this.f13642e = eventStoreConfig;
    }

    /* renamed from: b */
    public static /* synthetic */ SQLiteDatabase m30873b(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    /* renamed from: c */
    public static String m30867c(Iterable<PersistedEvent> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<PersistedEvent> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().mo30908b());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: d */
    public static /* synthetic */ List m30864d(SQLiteDatabase sQLiteDatabase) {
        return (List) m30899a(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), SQLiteEventStore$$Lambda$20.m30853a());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* renamed from: P */
    public int mo30906P() {
        return ((Integer) m30892a(SQLiteEventStore$$Lambda$13.m30859a(this.f13640c.mo30823a() - this.f13642e.mo30929c()))).intValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* renamed from: Q */
    public Iterable<TransportContext> mo30905Q() {
        return (Iterable) m30892a(SQLiteEventStore$$Lambda$12.m30860a());
    }

    @VisibleForTesting
    /* renamed from: a */
    public SQLiteDatabase m30904a() {
        SchemaManager schemaManager = this.f13639b;
        schemaManager.getClass();
        return (SQLiteDatabase) m30891a(SQLiteEventStore$$Lambda$1.m30863a(schemaManager), SQLiteEventStore$$Lambda$4.m30851a());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13639b.close();
    }

    @Nullable
    /* renamed from: b */
    public final Long m30878b(SQLiteDatabase sQLiteDatabase, TransportContext transportContext) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(transportContext.mo31046b(), String.valueOf(PriorityMapping.m30821a(transportContext.mo31044d()))));
        if (transportContext.mo31045c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(transportContext.mo31045c(), 0));
        }
        return (Long) m30899a(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), SQLiteEventStore$$Lambda$6.m30849a());
    }

    /* renamed from: d */
    public static /* synthetic */ byte[] m30865d(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            i += blob.length;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr2 = (byte[]) arrayList.get(i3);
            System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
            i2 += bArr2.length;
        }
        return bArr;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    @Nullable
    /* renamed from: a */
    public PersistedEvent mo30893a(TransportContext transportContext, EventInternal eventInternal) {
        Logging.m30995a("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", transportContext.mo31044d(), eventInternal.mo31078g(), transportContext.mo31046b());
        long longValue = ((Long) m30892a(SQLiteEventStore$$Lambda$5.m30850a(this, transportContext, eventInternal))).longValue();
        if (longValue < 1) {
            return null;
        }
        return PersistedEvent.m30909a(longValue, transportContext, eventInternal);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* renamed from: c */
    public Iterable<PersistedEvent> mo30868c(TransportContext transportContext) {
        return (Iterable) m30892a(SQLiteEventStore$$Lambda$11.m30861a(this, transportContext));
    }

    /* renamed from: c */
    public static /* synthetic */ List m30871c(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(TransportContext.m31048a().mo31041a(cursor.getString(1)).mo31042a(PriorityMapping.m30822a(cursor.getInt(2))).mo31040a(m30886a(cursor.getString(3))).mo31043a());
        }
        return arrayList;
    }

    /* renamed from: a */
    public static /* synthetic */ Long m30889a(SQLiteEventStore sQLiteEventStore, TransportContext transportContext, EventInternal eventInternal, SQLiteDatabase sQLiteDatabase) {
        if (sQLiteEventStore.m30866d()) {
            return -1L;
        }
        long a = sQLiteEventStore.m30897a(sQLiteDatabase, transportContext);
        int e = sQLiteEventStore.f13642e.mo30927e();
        byte[] a2 = eventInternal.mo31081d().m31089a();
        boolean z = a2.length <= e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(a));
        contentValues.put("transport_name", eventInternal.mo31078g());
        contentValues.put("timestamp_ms", Long.valueOf(eventInternal.mo31080e()));
        contentValues.put("uptime_ms", Long.valueOf(eventInternal.mo31077h()));
        contentValues.put("payload_encoding", eventInternal.mo31081d().m31088b().m31183a());
        contentValues.put("code", eventInternal.mo31083c());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put("payload", z ? a2 : new byte[0]);
        long insert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            int ceil = (int) Math.ceil(a2.length / e);
            for (int i = 1; i <= ceil; i++) {
                byte[] copyOfRange = Arrays.copyOfRange(a2, (i - 1) * e, Math.min(i * e, a2.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(insert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : eventInternal.m31079f().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(insert));
            contentValues3.put(VUserManagerService.TAG_NAME, entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(insert);
    }

    /* renamed from: d */
    public final boolean m30866d() {
        return m30881b() * m30872c() >= this.f13642e.mo30926f();
    }

    /* renamed from: b */
    public static /* synthetic */ Long m30880b(Cursor cursor) {
        if (!cursor.moveToNext()) {
            return null;
        }
        return Long.valueOf(cursor.getLong(0));
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* renamed from: b */
    public void mo30875b(Iterable<PersistedEvent> iterable) {
        if (iterable.iterator().hasNext()) {
            m30892a(SQLiteEventStore$$Lambda$7.m30848a("UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m30867c(iterable)));
        }
    }

    /* renamed from: c */
    public final List<PersistedEvent> m30869c(SQLiteDatabase sQLiteDatabase, TransportContext transportContext) {
        ArrayList arrayList = new ArrayList();
        Long b = m30878b(sQLiteDatabase, transportContext);
        if (b == null) {
            return arrayList;
        }
        m30899a(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(this.f13642e.mo30928d())), SQLiteEventStore$$Lambda$15.m30858a(this, arrayList, transportContext));
        return arrayList;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* renamed from: b */
    public boolean mo30877b(TransportContext transportContext) {
        return ((Boolean) m30892a(SQLiteEventStore$$Lambda$9.m30846a(this, transportContext))).booleanValue();
    }

    /* renamed from: b */
    public static /* synthetic */ List m30876b(SQLiteEventStore sQLiteEventStore, TransportContext transportContext, SQLiteDatabase sQLiteDatabase) {
        List<PersistedEvent> c = sQLiteEventStore.m30869c(sQLiteDatabase, transportContext);
        sQLiteEventStore.m30883a(c, sQLiteEventStore.m30896a(sQLiteDatabase, c));
        return c;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m30879b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete("events", null, new String[0]);
        sQLiteDatabase.delete("transport_contexts", null, new String[0]);
        return null;
    }

    /* renamed from: b */
    public static Encoding m30874b(@Nullable String str) {
        if (str == null) {
            return f13638a;
        }
        return Encoding.m31182a(str);
    }

    /* renamed from: c */
    public final long m30872c() {
        return m30904a().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    /* renamed from: b */
    public final long m30881b() {
        return m30904a().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    /* renamed from: a */
    public final long m30897a(SQLiteDatabase sQLiteDatabase, TransportContext transportContext) {
        Long b = m30878b(sQLiteDatabase, transportContext);
        if (b != null) {
            return b.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", transportContext.mo31046b());
        contentValues.put("priority", Integer.valueOf(PriorityMapping.m30821a(transportContext.mo31044d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (transportContext.mo31045c() != null) {
            contentValues.put("extras", Base64.encodeToString(transportContext.mo31045c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    /* renamed from: a */
    public static /* synthetic */ Object m30885a(String str, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* renamed from: a */
    public void mo30887a(Iterable<PersistedEvent> iterable) {
        if (iterable.iterator().hasNext()) {
            m30904a().compileStatement("DELETE FROM events WHERE _id in " + m30867c(iterable)).execute();
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* renamed from: a */
    public long mo30895a(TransportContext transportContext) {
        return ((Long) m30899a(m30904a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{transportContext.mo31046b(), String.valueOf(PriorityMapping.m30821a(transportContext.mo31044d()))}), SQLiteEventStore$$Lambda$8.m30847a())).longValue();
    }

    /* renamed from: a */
    public static /* synthetic */ Long m30900a(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m30890a(SQLiteEventStore sQLiteEventStore, TransportContext transportContext, SQLiteDatabase sQLiteDatabase) {
        Long b = sQLiteEventStore.m30878b(sQLiteDatabase, transportContext);
        if (b == null) {
            return false;
        }
        return (Boolean) m30899a(sQLiteEventStore.m30904a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b.toString()}), SQLiteEventStore$$Lambda$21.m30852a());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    /* renamed from: a */
    public void mo30894a(TransportContext transportContext, long j) {
        m30892a(SQLiteEventStore$$Lambda$10.m30862a(j, transportContext));
    }

    /* renamed from: a */
    public static /* synthetic */ Object m30901a(long j, TransportContext transportContext, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{transportContext.mo31046b(), String.valueOf(PriorityMapping.m30821a(transportContext.mo31044d()))}) < 1) {
            contentValues.put("backend_name", transportContext.mo31046b());
            contentValues.put("priority", Integer.valueOf(PriorityMapping.m30821a(transportContext.mo31044d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* renamed from: a */
    public static byte[] m30886a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* renamed from: a */
    public static /* synthetic */ Object m30888a(SQLiteEventStore sQLiteEventStore, List list, TransportContext transportContext, Cursor cursor) {
        while (cursor.moveToNext()) {
            boolean z = false;
            long j = cursor.getLong(0);
            if (cursor.getInt(7) != 0) {
                z = true;
            }
            EventInternal.Builder b = EventInternal.m31087a().mo31071a(cursor.getString(1)).mo31074a(cursor.getLong(2)).mo31065b(cursor.getLong(3));
            if (z) {
                b.mo31073a(new EncodedPayload(m30874b(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                b.mo31073a(new EncodedPayload(m30874b(cursor.getString(4)), sQLiteEventStore.m30903a(j)));
            }
            if (!cursor.isNull(6)) {
                b.mo31072a(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(PersistedEvent.m30909a(j, transportContext, b.mo31075a()));
        }
        return null;
    }

    /* renamed from: a */
    public final byte[] m30903a(long j) {
        return (byte[]) m30899a(m30904a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), SQLiteEventStore$$Lambda$16.m30857a());
    }

    /* renamed from: a */
    public final Map<Long, Set<Metadata>> m30896a(SQLiteDatabase sQLiteDatabase, List<PersistedEvent> list) {
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).mo30908b());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        m30899a(sQLiteDatabase.query("event_metadata", new String[]{"event_id", VUserManagerService.TAG_NAME, "value"}, sb.toString(), null, null, null, null), SQLiteEventStore$$Lambda$17.m30856a(hashMap));
        return hashMap;
    }

    /* renamed from: a */
    public static /* synthetic */ Object m30882a(Map map, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            Set set = (Set) map.get(Long.valueOf(j));
            if (set == null) {
                set = new HashSet();
                map.put(Long.valueOf(j), set);
            }
            set.add(new Metadata(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    /* renamed from: a */
    public final List<PersistedEvent> m30883a(List<PersistedEvent> list, Map<Long, Set<Metadata>> map) {
        ListIterator<PersistedEvent> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            PersistedEvent next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.mo30908b()))) {
                EventInternal.Builder i = next.mo30910a().m31076i();
                for (Metadata metadata : map.get(Long.valueOf(next.mo30908b()))) {
                    i.m31068a(metadata.f13643a, metadata.f13644b);
                }
                listIterator.set(PersistedEvent.m30909a(next.mo30908b(), next.mo30907c(), i.mo31075a()));
            }
        }
        return list;
    }

    /* renamed from: a */
    public final <T> T m30891a(Producer<T> producer, Function<Throwable, T> function) {
        long a = this.f13641d.mo30823a();
        while (true) {
            try {
                return producer.mo30845a();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.f13641d.mo30823a() >= this.f13642e.mo30930b() + a) {
                    return function.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* renamed from: a */
    public final void m30898a(SQLiteDatabase sQLiteDatabase) {
        m30891a(SQLiteEventStore$$Lambda$18.m30855a(sQLiteDatabase), SQLiteEventStore$$Lambda$19.m30854a());
    }

    /* renamed from: a */
    public static /* synthetic */ Object m30884a(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard
    /* renamed from: a */
    public <T> T mo30830a(SynchronizationGuard.CriticalSection<T> criticalSection) {
        SQLiteDatabase a = m30904a();
        m30898a(a);
        try {
            T execute = criticalSection.execute();
            a.setTransactionSuccessful();
            return execute;
        } finally {
            a.endTransaction();
        }
    }

    /* renamed from: a */
    public final <T> T m30892a(Function<SQLiteDatabase, T> function) {
        SQLiteDatabase a = m30904a();
        a.beginTransaction();
        try {
            T apply = function.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    /* renamed from: a */
    public static <T> T m30899a(Cursor cursor, Function<Cursor, T> function) {
        try {
            return function.apply(cursor);
        } finally {
            cursor.close();
        }
    }
}
