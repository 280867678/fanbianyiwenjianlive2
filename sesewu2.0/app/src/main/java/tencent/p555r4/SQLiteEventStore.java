package tencent.p555r4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.umeng.analytics.pro.UContent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import tencent.p214g4.Encoding;
import tencent.p307j4.AutoValue_EventInternal;
import tencent.p307j4.EncodedPayload;
import tencent.p307j4.EventInternal;
import tencent.p307j4.TransportContext;
import tencent.p369l4.AbstractC3032a;
import tencent.p431n4.ClientMetrics;
import tencent.p431n4.LogEventDropped;
import tencent.p555r4.SQLiteEventStore;
import tencent.p583s1.outline;
import tencent.p586s4.SynchronizationGuard;
import tencent.p617t4.Clock;
import tencent.p648u4.PriorityMapping;
import tencent.p676v1.C5708a;

/* renamed from: tencent.r4.h0 */
/* loaded from: classes.dex */
public class SQLiteEventStore implements EventStore, SynchronizationGuard, ClientHealthMetricsStore {

    /* renamed from: f */
    public static final Encoding f18501f = new Encoding("proto");

    /* renamed from: a */
    public final SchemaManager f18502a;

    /* renamed from: b */
    public final Clock f18503b;

    /* renamed from: c */
    public final Clock f18504c;

    /* renamed from: d */
    public final EventStoreConfig f18505d;

    /* renamed from: e */
    public final AbstractC3032a<String> f18506e;

    /* compiled from: SQLiteEventStore.java */
    /* renamed from: tencent.r4.h0$b */
    /* loaded from: classes.dex */
    public interface AbstractC4739b<T, U> {
        U apply(T t);
    }

    /* compiled from: SQLiteEventStore.java */
    /* renamed from: tencent.r4.h0$c */
    /* loaded from: classes.dex */
    public static class C4740c {

        /* renamed from: a */
        public final String f18507a;

        /* renamed from: b */
        public final String f18508b;

        public C4740c(String str, String str2, C4738a aVar) {
            this.f18507a = str;
            this.f18508b = str2;
        }
    }

    /* compiled from: SQLiteEventStore.java */
    /* renamed from: tencent.r4.h0$d */
    /* loaded from: classes.dex */
    public interface AbstractC4741d<T> {
        /* renamed from: a */
        T mo4421a();
    }

    public SQLiteEventStore(Clock aVar, Clock aVar2, EventStoreConfig b0Var, SchemaManager j0Var, AbstractC3032a<String> aVar3) {
        this.f18502a = j0Var;
        this.f18503b = aVar;
        this.f18504c = aVar2;
        this.f18505d = b0Var;
        this.f18506e = aVar3;
    }

    /* renamed from: d0 */
    public static String m4429d0(Iterable<PersistedEvent> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<PersistedEvent> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().mo4414b());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: k0 */
    public static <T> T m4426k0(Cursor cursor, AbstractC4739b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // tencent.p555r4.EventStore
    /* renamed from: E */
    public PersistedEvent mo4438E(final TransportContext pVar, final EventInternal lVar) {
        C5708a.m2920N("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", pVar.mo7837d(), lVar.mo7851h(), pVar.mo7839b());
        long longValue = ((Long) m4432W(new AbstractC4739b() { // from class: tencent.r4.m
            @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
            public final Object apply(Object obj) {
                long j;
                SQLiteEventStore h0Var = SQLiteEventStore.this;
                EventInternal lVar2 = lVar;
                TransportContext pVar2 = pVar;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                if (h0Var.m4435S().compileStatement("PRAGMA page_size").simpleQueryForLong() * h0Var.m4435S().compileStatement("PRAGMA page_count").simpleQueryForLong() >= h0Var.f18505d.mo4416e()) {
                    h0Var.mo4410s(1L, LogEventDropped.EnumC3387a.CACHE_FULL, lVar2.mo7851h());
                    return -1L;
                }
                Long T = h0Var.m4434T(sQLiteDatabase, pVar2);
                if (T != null) {
                    j = T.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", pVar2.mo7839b());
                    contentValues.put("priority", Integer.valueOf(PriorityMapping.m3129a(pVar2.mo7837d())));
                    contentValues.put("next_request_ms", (Integer) 0);
                    if (pVar2.mo7838c() != null) {
                        contentValues.put("extras", Base64.encodeToString(pVar2.mo7838c(), 0));
                    }
                    j = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int d = h0Var.f18505d.mo4417d();
                byte[] bArr = lVar2.mo7854e().f11474b;
                boolean z = bArr.length <= d;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(j));
                contentValues2.put("transport_name", lVar2.mo7851h());
                contentValues2.put("timestamp_ms", Long.valueOf(lVar2.mo7853f()));
                contentValues2.put("uptime_ms", Long.valueOf(lVar2.mo7850i()));
                contentValues2.put("payload_encoding", lVar2.mo7854e().f11473a.f9611a);
                contentValues2.put("code", lVar2.mo7855d());
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr : new byte[0]);
                long insert = sQLiteDatabase.insert(UContent.f3514ao, null, contentValues2);
                if (!z) {
                    int ceil = (int) Math.ceil(bArr.length / d);
                    for (int i = 1; i <= ceil; i++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr, (i - 1) * d, Math.min(i * d, bArr.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert));
                        contentValues3.put("sequence_num", Integer.valueOf(i));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(lVar2.mo7856c()).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert);
            }
        })).longValue();
        if (longValue < 1) {
            return null;
        }
        return new AutoValue_PersistedEvent(longValue, pVar, lVar);
    }

    @Override // tencent.p555r4.EventStore
    /* renamed from: F */
    public Iterable<TransportContext> mo4437F() {
        SQLiteDatabase S = m4435S();
        S.beginTransaction();
        try {
            List list = (List) m4426k0(S.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), C4737h.f18500a);
            S.setTransactionSuccessful();
            return list;
        } finally {
            S.endTransaction();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // tencent.p555r4.EventStore
    /* renamed from: K */
    public long mo4436K(TransportContext pVar) {
        Long l;
        Cursor rawQuery = m4435S().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{pVar.mo7839b(), String.valueOf(PriorityMapping.m3129a(pVar.mo7837d()))});
        try {
            if (rawQuery.moveToNext()) {
                l = Long.valueOf(rawQuery.getLong(0));
            } else {
                l = 0L;
            }
            rawQuery.close();
            return l.longValue();
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // tencent.p555r4.ClientHealthMetricsStore
    /* renamed from: Q */
    public void mo4412Q() {
        SQLiteDatabase S = m4435S();
        S.beginTransaction();
        try {
            Objects.requireNonNull(this);
            S.compileStatement("DELETE FROM log_event_dropped").execute();
            S.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f18503b.mo3412a()).execute();
            S.setTransactionSuccessful();
        } finally {
            S.endTransaction();
        }
    }

    /* renamed from: S */
    public SQLiteDatabase m4435S() {
        final SchemaManager j0Var = this.f18502a;
        Objects.requireNonNull(j0Var);
        return (SQLiteDatabase) m4430a0(new AbstractC4741d() { // from class: tencent.r4.w
            @Override // tencent.p555r4.SQLiteEventStore.AbstractC4741d
            /* renamed from: a */
            public final Object mo4421a() {
                return SchemaManager.this.getWritableDatabase();
            }
        }, C4727a.f18486a);
    }

    /* renamed from: T */
    public final Long m4434T(SQLiteDatabase sQLiteDatabase, TransportContext pVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pVar.mo7839b(), String.valueOf(PriorityMapping.m3129a(pVar.mo7837d()))));
        if (pVar.mo7838c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(pVar.mo7838c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !query.moveToNext() ? null : Long.valueOf(query.getLong(0));
        } finally {
            query.close();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // tencent.p555r4.EventStore
    /* renamed from: U */
    public boolean mo4433U(TransportContext pVar) {
        Boolean bool;
        SQLiteDatabase S = m4435S();
        S.beginTransaction();
        try {
            Long T = m4434T(S, pVar);
            if (T == null) {
                bool = Boolean.FALSE;
            } else {
                bool = (Boolean) m4426k0(m4435S().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{T.toString()}), C4756v.f18548a);
            }
            S.setTransactionSuccessful();
            S.endTransaction();
            return bool.booleanValue();
        } catch (Throwable th) {
            S.endTransaction();
            throw th;
        }
    }

    /* renamed from: W */
    public <T> T m4432W(AbstractC4739b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase S = m4435S();
        S.beginTransaction();
        try {
            T apply = bVar.apply(S);
            S.setTransactionSuccessful();
            return apply;
        } finally {
            S.endTransaction();
        }
    }

    @Override // tencent.p555r4.EventStore
    /* renamed from: Y */
    public void mo4431Y(Iterable<PersistedEvent> iterable) {
        if (iterable.iterator().hasNext()) {
            StringBuilder T = outline.m3646T("UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ");
            T.append(m4429d0(iterable));
            String sb = T.toString();
            SQLiteDatabase S = m4435S();
            S.beginTransaction();
            try {
                Objects.requireNonNull(this);
                S.compileStatement(sb).execute();
                m4426k0(S.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null), new AbstractC4739b() { // from class: tencent.r4.o
                    @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
                    public final Object apply(Object obj) {
                        SQLiteEventStore h0Var = SQLiteEventStore.this;
                        Cursor cursor = (Cursor) obj;
                        Objects.requireNonNull(h0Var);
                        while (cursor.moveToNext()) {
                            int i = cursor.getInt(0);
                            h0Var.mo4410s(i, LogEventDropped.EnumC3387a.MAX_RETRIES_REACHED, cursor.getString(1));
                        }
                        return null;
                    }
                });
                S.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                S.setTransactionSuccessful();
            } finally {
                S.endTransaction();
            }
        }
    }

    /* renamed from: a0 */
    public final <T> T m4430a0(AbstractC4741d<T> dVar, AbstractC4739b<Throwable, T> bVar) {
        long a = this.f18504c.mo3412a();
        while (true) {
            try {
                return dVar.mo4421a();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.f18504c.mo3412a() >= this.f18505d.mo4420a() + a) {
                    return bVar.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // tencent.p586s4.SynchronizationGuard
    /* renamed from: b */
    public <T> T mo3587b(SynchronizationGuard.AbstractC5255a<T> aVar) {
        final SQLiteDatabase S = m4435S();
        m4430a0(new AbstractC4741d() { // from class: tencent.r4.e
            @Override // tencent.p555r4.SQLiteEventStore.AbstractC4741d
            /* renamed from: a */
            public final Object mo4421a() {
                S.beginTransaction();
                return null;
            }
        }, C4728b.f18487a);
        try {
            T S2 = aVar.mo3586S();
            S.setTransactionSuccessful();
            return S2;
        } finally {
            S.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18502a.close();
    }

    /* JADX WARN: Finally extract failed */
    @Override // tencent.p555r4.EventStore
    /* renamed from: h */
    public int mo4428h() {
        long a = this.f18503b.mo3412a() - this.f18505d.mo4419b();
        SQLiteDatabase S = m4435S();
        S.beginTransaction();
        try {
            Objects.requireNonNull(this);
            String[] strArr = {String.valueOf(a)};
            m4426k0(S.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new AbstractC4739b() { // from class: tencent.r4.j
                @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
                public final Object apply(Object obj) {
                    SQLiteEventStore h0Var = SQLiteEventStore.this;
                    Cursor cursor = (Cursor) obj;
                    Objects.requireNonNull(h0Var);
                    while (cursor.moveToNext()) {
                        int i = cursor.getInt(0);
                        h0Var.mo4410s(i, LogEventDropped.EnumC3387a.MESSAGE_TOO_OLD, cursor.getString(1));
                    }
                    return null;
                }
            });
            Integer valueOf = Integer.valueOf(S.delete(UContent.f3514ao, "timestamp_ms < ?", strArr));
            S.setTransactionSuccessful();
            S.endTransaction();
            return valueOf.intValue();
        } catch (Throwable th) {
            S.endTransaction();
            throw th;
        }
    }

    @Override // tencent.p555r4.EventStore
    /* renamed from: j */
    public void mo4427j(Iterable<PersistedEvent> iterable) {
        if (iterable.iterator().hasNext()) {
            StringBuilder T = outline.m3646T("DELETE FROM events WHERE _id in ");
            T.append(m4429d0(iterable));
            m4435S().compileStatement(T.toString()).execute();
        }
    }

    @Override // tencent.p555r4.EventStore
    /* renamed from: p */
    public Iterable<PersistedEvent> mo4425p(final TransportContext pVar) {
        return (Iterable) m4432W(new AbstractC4739b() { // from class: tencent.r4.d
            /* JADX WARN: Finally extract failed */
            @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
            public final Object apply(Object obj) {
                final SQLiteEventStore h0Var = SQLiteEventStore.this;
                final TransportContext pVar2 = pVar;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                Objects.requireNonNull(h0Var);
                final ArrayList arrayList = new ArrayList();
                Long T = h0Var.m4434T(sQLiteDatabase, pVar2);
                if (T != null) {
                    SQLiteEventStore.m4426k0(sQLiteDatabase.query(UContent.f3514ao, new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{T.toString()}, null, null, null, String.valueOf(h0Var.f18505d.mo4418c())), new SQLiteEventStore.AbstractC4739b() { // from class: tencent.r4.l
                        @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
                        public final Object apply(Object obj2) {
                            Encoding aVar;
                            Encoding aVar2;
                            SQLiteEventStore h0Var2 = SQLiteEventStore.this;
                            List list = arrayList;
                            TransportContext pVar3 = pVar2;
                            Cursor cursor = (Cursor) obj2;
                            Objects.requireNonNull(h0Var2);
                            while (cursor.moveToNext()) {
                                long j = cursor.getLong(0);
                                boolean z = cursor.getInt(7) != 0;
                                EventInternal.AbstractC2585a a = EventInternal.m7858a();
                                a.mo7843f(cursor.getString(1));
                                a.mo7844e(cursor.getLong(2));
                                a.mo7842g(cursor.getLong(3));
                                if (z) {
                                    String string = cursor.getString(4);
                                    if (string == null) {
                                        aVar2 = SQLiteEventStore.f18501f;
                                    } else {
                                        aVar2 = new Encoding(string);
                                    }
                                    a.mo7845d(new EncodedPayload(aVar2, cursor.getBlob(5)));
                                } else {
                                    String string2 = cursor.getString(4);
                                    if (string2 == null) {
                                        aVar = SQLiteEventStore.f18501f;
                                    } else {
                                        aVar = new Encoding(string2);
                                    }
                                    a.mo7845d(new EncodedPayload(aVar, (byte[]) SQLiteEventStore.m4426k0(h0Var2.m4435S().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), C4736g.f18499a)));
                                }
                                if (!cursor.isNull(6)) {
                                    ((AutoValue_EventInternal.C2581b) a).f11449b = Integer.valueOf(cursor.getInt(6));
                                }
                                list.add(new AutoValue_PersistedEvent(j, pVar3, a.mo7847b()));
                            }
                            return null;
                        }
                    });
                }
                HashMap hashMap = new HashMap();
                StringBuilder sb = new StringBuilder("event_id IN (");
                for (int i = 0; i < arrayList.size(); i++) {
                    sb.append(((PersistedEvent) arrayList.get(i)).mo4414b());
                    if (i < arrayList.size() - 1) {
                        sb.append(',');
                    }
                }
                sb.append(')');
                Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                while (query.moveToNext()) {
                    try {
                        long j = query.getLong(0);
                        Set set = (Set) hashMap.get(Long.valueOf(j));
                        if (set == null) {
                            set = new HashSet();
                            hashMap.put(Long.valueOf(j), set);
                        }
                        set.add(new SQLiteEventStore.C4740c(query.getString(1), query.getString(2), null));
                    } catch (Throwable th) {
                        query.close();
                        throw th;
                    }
                }
                query.close();
                ListIterator listIterator = arrayList.listIterator();
                while (listIterator.hasNext()) {
                    PersistedEvent g0Var = (PersistedEvent) listIterator.next();
                    if (hashMap.containsKey(Long.valueOf(g0Var.mo4414b()))) {
                        EventInternal.AbstractC2585a j2 = g0Var.mo4415a().m7849j();
                        for (SQLiteEventStore.C4740c cVar : (Set) hashMap.get(Long.valueOf(g0Var.mo4414b()))) {
                            j2.m7848a(cVar.f18507a, cVar.f18508b);
                        }
                        listIterator.set(new AutoValue_PersistedEvent(g0Var.mo4414b(), g0Var.mo4413c(), j2.mo7847b()));
                    }
                }
                return arrayList;
            }
        });
    }

    @Override // tencent.p555r4.ClientHealthMetricsStore
    /* renamed from: q */
    public ClientMetrics mo4411q() {
        int i = ClientMetrics.f14266e;
        final ClientMetrics.C3386a aVar = new ClientMetrics.C3386a();
        final HashMap hashMap = new HashMap();
        SQLiteDatabase S = m4435S();
        S.beginTransaction();
        try {
            Objects.requireNonNull(this);
            ClientMetrics aVar2 = (ClientMetrics) m4426k0(S.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new AbstractC4739b() { // from class: tencent.r4.n
                /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
                /* JADX WARN: Removed duplicated region for block: B:33:0x0079 A[SYNTHETIC] */
                @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object apply(java.lang.Object r10) {
                    /*
                        Method dump skipped, instructions count: 290
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: tencent.p555r4.C4748n.apply(java.lang.Object):java.lang.Object");
                }
            });
            S.setTransactionSuccessful();
            return aVar2;
        } finally {
            S.endTransaction();
        }
    }

    @Override // tencent.p555r4.ClientHealthMetricsStore
    /* renamed from: s */
    public void mo4410s(final long j, final LogEventDropped.EnumC3387a aVar, final String str) {
        m4432W(new AbstractC4739b() { // from class: tencent.r4.i
            @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
            public final Object apply(Object obj) {
                String str2 = str;
                LogEventDropped.EnumC3387a aVar2 = aVar;
                long j2 = j;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                if (!((Boolean) SQLiteEventStore.m4426k0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str2, Integer.toString(aVar2.mo6876a())}), C4750p.f18542a)).booleanValue()) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("log_source", str2);
                    contentValues.put("reason", Integer.valueOf(aVar2.mo6876a()));
                    contentValues.put("events_dropped_count", Long.valueOf(j2));
                    sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                } else {
                    sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j2 + " WHERE log_source = ? AND reason = ?", new String[]{str2, Integer.toString(aVar2.mo6876a())});
                }
                return null;
            }
        });
    }

    @Override // tencent.p555r4.EventStore
    /* renamed from: y */
    public void mo4424y(final TransportContext pVar, final long j) {
        m4432W(new AbstractC4739b() { // from class: tencent.r4.f
            @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
            public final Object apply(Object obj) {
                long j2 = j;
                TransportContext pVar2 = pVar;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("next_request_ms", Long.valueOf(j2));
                if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{pVar2.mo7839b(), String.valueOf(PriorityMapping.m3129a(pVar2.mo7837d()))}) < 1) {
                    contentValues.put("backend_name", pVar2.mo7839b());
                    contentValues.put("priority", Integer.valueOf(PriorityMapping.m3129a(pVar2.mo7837d())));
                    sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                return null;
            }
        });
    }
}
