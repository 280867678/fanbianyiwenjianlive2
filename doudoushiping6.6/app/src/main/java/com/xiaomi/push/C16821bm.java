package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.xiaomi.push.service.C17219s;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.xiaomi.push.bm */
/* loaded from: classes3.dex */
public class C16821bm {

    /* renamed from: a */
    private static volatile C16821bm f52799a;

    /* renamed from: b */
    private Context f52800b;

    /* renamed from: c */
    private AbstractC16820bl f52801c;

    /* renamed from: d */
    private final HashMap<String, AbstractC16819bk> f52802d = new HashMap<>();

    /* renamed from: e */
    private ThreadPoolExecutor f52803e = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: f */
    private final ArrayList<AbstractRunnableC16822a> f52804f = new ArrayList<>();

    /* renamed from: com.xiaomi.push.bm$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractRunnableC16822a implements Runnable {

        /* renamed from: a */
        private String f52805a;

        /* renamed from: b */
        protected String f52806b;

        /* renamed from: d */
        private WeakReference<Context> f52808d;

        /* renamed from: g */
        private AbstractRunnableC16822a f52811g;

        /* renamed from: c */
        protected AbstractC16819bk f52807c = null;

        /* renamed from: e */
        private Random f52809e = new Random();

        /* renamed from: f */
        private int f52810f = 0;

        public AbstractRunnableC16822a(String str) {
            this.f52805a = str;
        }

        /* renamed from: a */
        public Object mo21288a() {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void mo21278a(Context context) {
            AbstractRunnableC16822a aVar = this.f52811g;
            if (aVar != null) {
                aVar.mo21287a(context, mo21288a());
            }
            m21283b(context);
        }

        /* renamed from: a */
        public abstract void mo21277a(Context context, SQLiteDatabase sQLiteDatabase);

        /* renamed from: a */
        public void mo21287a(Context context, Object obj) {
            C16821bm.m21296a(context).m21295a(this);
        }

        /* renamed from: a */
        void m21286a(AbstractC16819bk bkVar, Context context) {
            this.f52807c = bkVar;
            this.f52806b = this.f52807c.m21299a();
            this.f52808d = new WeakReference<>(context);
        }

        /* renamed from: a */
        public void m21285a(AbstractRunnableC16822a aVar) {
            this.f52811g = aVar;
        }

        /* renamed from: b */
        public void m21283b(Context context) {
        }

        /* renamed from: b */
        public boolean m21284b() {
            return this.f52807c == null || TextUtils.isEmpty(this.f52806b) || this.f52808d == null;
        }

        /* renamed from: c */
        public String m21282c() {
            return this.f52805a;
        }

        /* renamed from: d */
        public SQLiteDatabase mo21279d() {
            return this.f52807c.getWritableDatabase();
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context;
            WeakReference<Context> weakReference = this.f52808d;
            if (weakReference != null && (context = weakReference.get()) != null && context.getFilesDir() != null && this.f52807c != null && !TextUtils.isEmpty(this.f52805a)) {
                File file = new File(this.f52805a);
                AbstractRunnableC17078jg.m19635a(context, new File(file.getParentFile(), C16799ar.m21356b(file.getAbsolutePath())), new RunnableC16828bo(this, context));
            }
        }
    }

    /* renamed from: com.xiaomi.push.bm$b */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC16823b<T> extends AbstractRunnableC16822a {

        /* renamed from: a */
        private List<String> f52812a;

        /* renamed from: d */
        private String f52813d;

        /* renamed from: e */
        private String[] f52814e;

        /* renamed from: f */
        private String f52815f;

        /* renamed from: g */
        private String f52816g;

        /* renamed from: h */
        private String f52817h;

        /* renamed from: i */
        private int f52818i;

        /* renamed from: j */
        private List<T> f52819j = new ArrayList();

        public AbstractC16823b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i) {
            super(str);
            this.f52812a = list;
            this.f52813d = str2;
            this.f52814e = strArr;
            this.f52815f = str3;
            this.f52816g = str4;
            this.f52817h = str5;
            this.f52818i = i;
        }

        @Override // com.xiaomi.push.C16821bm.AbstractRunnableC16822a
        /* renamed from: a */
        public void mo21277a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.f52819j.clear();
            List<String> list = this.f52812a;
            String str = null;
            if (list == null || list.size() <= 0) {
                strArr = null;
            } else {
                String[] strArr2 = new String[this.f52812a.size()];
                this.f52812a.toArray(strArr2);
                strArr = strArr2;
            }
            int i = this.f52818i;
            if (i > 0) {
                str = String.valueOf(i);
            }
            Cursor query = sQLiteDatabase.query(this.f52806b, strArr, this.f52813d, this.f52814e, this.f52815f, this.f52816g, this.f52817h, str);
            if (query != null && query.moveToFirst()) {
                do {
                    T b = mo21280b(context, query);
                    if (b != null) {
                        this.f52819j.add(b);
                    }
                } while (query.moveToNext());
                query.close();
            }
            mo21281a(context, (List) this.f52819j);
        }

        /* renamed from: a */
        public abstract void mo21281a(Context context, List<T> list);

        /* renamed from: b */
        public abstract T mo21280b(Context context, Cursor cursor);

        @Override // com.xiaomi.push.C16821bm.AbstractRunnableC16822a
        /* renamed from: d */
        public SQLiteDatabase mo21279d() {
            return this.f52807c.getReadableDatabase();
        }
    }

    /* renamed from: com.xiaomi.push.bm$c */
    /* loaded from: classes3.dex */
    public static class C16824c extends AbstractRunnableC16822a {

        /* renamed from: a */
        private ArrayList<AbstractRunnableC16822a> f52820a = new ArrayList<>();

        public C16824c(String str, ArrayList<AbstractRunnableC16822a> arrayList) {
            super(str);
            this.f52820a.addAll(arrayList);
        }

        @Override // com.xiaomi.push.C16821bm.AbstractRunnableC16822a
        /* renamed from: a */
        public final void mo21278a(Context context) {
            super.mo21278a(context);
            Iterator<AbstractRunnableC16822a> it2 = this.f52820a.iterator();
            while (it2.hasNext()) {
                AbstractRunnableC16822a next = it2.next();
                if (next != null) {
                    next.mo21278a(context);
                }
            }
        }

        @Override // com.xiaomi.push.C16821bm.AbstractRunnableC16822a
        /* renamed from: a */
        public void mo21277a(Context context, SQLiteDatabase sQLiteDatabase) {
            Iterator<AbstractRunnableC16822a> it2 = this.f52820a.iterator();
            while (it2.hasNext()) {
                AbstractRunnableC16822a next = it2.next();
                if (next != null) {
                    next.mo21277a(context, sQLiteDatabase);
                }
            }
        }
    }

    /* renamed from: com.xiaomi.push.bm$d */
    /* loaded from: classes3.dex */
    public static class C16825d extends AbstractRunnableC16822a {

        /* renamed from: a */
        private String f52821a;

        /* renamed from: d */
        protected String[] f52822d;

        public C16825d(String str, String str2, String[] strArr) {
            super(str);
            this.f52821a = str2;
            this.f52822d = strArr;
        }

        @Override // com.xiaomi.push.C16821bm.AbstractRunnableC16822a
        /* renamed from: a */
        public void mo21277a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.delete(this.f52806b, this.f52821a, this.f52822d);
        }
    }

    /* renamed from: com.xiaomi.push.bm$e */
    /* loaded from: classes3.dex */
    public static class C16826e extends AbstractRunnableC16822a {

        /* renamed from: a */
        private ContentValues f52823a;

        public C16826e(String str, ContentValues contentValues) {
            super(str);
            this.f52823a = contentValues;
        }

        @Override // com.xiaomi.push.C16821bm.AbstractRunnableC16822a
        /* renamed from: a */
        public void mo21277a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.insert(this.f52806b, null, this.f52823a);
        }
    }

    private C16821bm(Context context) {
        this.f52800b = context;
    }

    /* renamed from: a */
    public static C16821bm m21296a(Context context) {
        if (f52799a == null) {
            synchronized (C16821bm.class) {
                if (f52799a == null) {
                    f52799a = new C16821bm(context);
                }
            }
        }
        return f52799a;
    }

    /* renamed from: a */
    private void m21297a() {
        C17088m.m19613a(this.f52800b).m19603b(new C16827bn(this), C17219s.m19098a(this.f52800b).m19101a(EnumC17027hk.StatDataProcessFrequency.m20262a(), 5));
    }

    /* renamed from: b */
    private AbstractC16819bk m21289b(String str) {
        AbstractC16819bk bkVar = this.f52802d.get(str);
        if (bkVar == null) {
            synchronized (this.f52802d) {
                if (bkVar == null) {
                    bkVar = this.f52801c.m21298a(this.f52800b, str);
                    this.f52802d.put(str, bkVar);
                }
            }
        }
        return bkVar;
    }

    /* renamed from: a */
    public String m21292a(String str) {
        return m21289b(str).m21299a();
    }

    /* renamed from: a */
    public void m21295a(AbstractRunnableC16822a aVar) {
        AbstractC16819bk bkVar;
        if (aVar != null) {
            if (this.f52801c != null) {
                String c = aVar.m21282c();
                synchronized (this.f52802d) {
                    bkVar = this.f52802d.get(c);
                    if (bkVar == null) {
                        bkVar = this.f52801c.m21298a(this.f52800b, c);
                        this.f52802d.put(c, bkVar);
                    }
                }
                if (!this.f52803e.isShutdown()) {
                    aVar.m21286a(bkVar, this.f52800b);
                    synchronized (this.f52804f) {
                        this.f52804f.add(aVar);
                        m21297a();
                    }
                    return;
                }
                return;
            }
            throw new IllegalStateException("should exec init method first!");
        }
    }

    /* renamed from: a */
    public void m21293a(Runnable runnable) {
        if (!this.f52803e.isShutdown()) {
            this.f52803e.execute(runnable);
        }
    }

    /* renamed from: a */
    public void m21291a(ArrayList<AbstractRunnableC16822a> arrayList) {
        if (this.f52801c != null) {
            HashMap hashMap = new HashMap();
            if (!this.f52803e.isShutdown()) {
                Iterator<AbstractRunnableC16822a> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    AbstractRunnableC16822a next = it2.next();
                    if (next.m21284b()) {
                        next.m21286a(m21289b(next.m21282c()), this.f52800b);
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get(next.m21282c());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        hashMap.put(next.m21282c(), arrayList2);
                    }
                    arrayList2.add(next);
                }
                for (String str : hashMap.keySet()) {
                    ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                    if (arrayList3 != null && arrayList3.size() > 0) {
                        C16824c cVar = new C16824c(str, arrayList3);
                        cVar.m21286a(((AbstractRunnableC16822a) arrayList3.get(0)).f52807c, this.f52800b);
                        this.f52803e.execute(cVar);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("should exec setDbHelperFactory method first!");
    }

    /* renamed from: b */
    public void m21290b(AbstractRunnableC16822a aVar) {
        AbstractC16819bk bkVar;
        if (aVar != null) {
            if (this.f52801c != null) {
                String c = aVar.m21282c();
                synchronized (this.f52802d) {
                    bkVar = this.f52802d.get(c);
                    if (bkVar == null) {
                        bkVar = this.f52801c.m21298a(this.f52800b, c);
                        this.f52802d.put(c, bkVar);
                    }
                }
                if (!this.f52803e.isShutdown()) {
                    aVar.m21286a(bkVar, this.f52800b);
                    m21293a((Runnable) aVar);
                    return;
                }
                return;
            }
            throw new IllegalStateException("should exec init method first!");
        }
    }
}
