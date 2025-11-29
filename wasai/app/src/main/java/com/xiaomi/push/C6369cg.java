package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.xiaomi.push.service.C6665aq;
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

/* renamed from: com.xiaomi.push.cg */
/* loaded from: classes2.dex */
public class C6369cg {

    /* renamed from: a */
    private static volatile C6369cg f24142a;

    /* renamed from: a */
    private Context f24143a;

    /* renamed from: a */
    private AbstractC6368cf f24144a;

    /* renamed from: a */
    private final HashMap<String, AbstractC6367ce> f24146a = new HashMap<>();

    /* renamed from: a */
    private ThreadPoolExecutor f24147a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: a */
    private final ArrayList<AbstractRunnableC6370a> f24145a = new ArrayList<>();

    /* renamed from: com.xiaomi.push.cg$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractRunnableC6370a implements Runnable {

        /* renamed from: a */
        private AbstractRunnableC6370a f24150a;

        /* renamed from: a */
        private String f24151a;

        /* renamed from: a */
        private WeakReference<Context> f24152a;

        /* renamed from: b */
        protected String f24154b;

        /* renamed from: a */
        protected AbstractC6367ce f24149a = null;

        /* renamed from: a */
        private Random f24153a = new Random();

        /* renamed from: a */
        private int f24148a = 0;

        public AbstractRunnableC6370a(String str) {
            this.f24151a = str;
        }

        /* renamed from: a */
        public SQLiteDatabase mo2405a() {
            return this.f24149a.getWritableDatabase();
        }

        /* renamed from: a */
        public Object m2412a() {
            return null;
        }

        /* renamed from: a */
        public String m2411a() {
            return this.f24151a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void mo2402a(Context context) {
            AbstractRunnableC6370a aVar = this.f24150a;
            if (aVar != null) {
                aVar.mo2409a(context, m2412a());
            }
            m2406b(context);
        }

        /* renamed from: a */
        public abstract void mo2401a(Context context, SQLiteDatabase sQLiteDatabase);

        /* renamed from: a */
        public void mo2409a(Context context, Object obj) {
            C6369cg.m2420a(context).m2419a(this);
        }

        /* renamed from: a */
        void m2408a(AbstractC6367ce ceVar, Context context) {
            this.f24149a = ceVar;
            this.f24154b = this.f24149a.m2423a();
            this.f24152a = new WeakReference<>(context);
        }

        /* renamed from: a */
        public void m2407a(AbstractRunnableC6370a aVar) {
            this.f24150a = aVar;
        }

        /* renamed from: a */
        public boolean m2410a() {
            return this.f24149a == null || TextUtils.isEmpty(this.f24154b) || this.f24152a == null;
        }

        /* renamed from: b */
        public void m2406b(Context context) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context;
            WeakReference<Context> weakReference = this.f24152a;
            if (weakReference != null && (context = weakReference.get()) != null && context.getFilesDir() != null && this.f24149a != null && !TextUtils.isEmpty(this.f24151a)) {
                File file = new File(this.f24151a);
                AbstractRunnableC6751v.m410a(context, new File(file.getParentFile(), C6346bl.m2523b(file.getAbsolutePath())), new RunnableC6376ci(this, context));
            }
        }
    }

    /* renamed from: com.xiaomi.push.cg$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6371b<T> extends AbstractRunnableC6370a {

        /* renamed from: a */
        private int f24155a;

        /* renamed from: a */
        private String f24156a;

        /* renamed from: a */
        private List<String> f24157a;

        /* renamed from: a */
        private String[] f24158a;

        /* renamed from: b */
        private List<T> f24159b = new ArrayList();

        /* renamed from: c */
        private String f24160c;

        /* renamed from: d */
        private String f24161d;

        /* renamed from: e */
        private String f24162e;

        public AbstractC6371b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i) {
            super(str);
            this.f24157a = list;
            this.f24156a = str2;
            this.f24158a = strArr;
            this.f24160c = str3;
            this.f24161d = str4;
            this.f24162e = str5;
            this.f24155a = i;
        }

        @Override // com.xiaomi.push.C6369cg.AbstractRunnableC6370a
        /* renamed from: a */
        public SQLiteDatabase mo2405a() {
            return this.f24149a.getReadableDatabase();
        }

        /* renamed from: a */
        public abstract T mo2404a(Context context, Cursor cursor);

        @Override // com.xiaomi.push.C6369cg.AbstractRunnableC6370a
        /* renamed from: a */
        public void mo2401a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.f24159b.clear();
            List<String> list = this.f24157a;
            String str = null;
            if (list == null || list.size() <= 0) {
                strArr = null;
            } else {
                String[] strArr2 = new String[this.f24157a.size()];
                this.f24157a.toArray(strArr2);
                strArr = strArr2;
            }
            int i = this.f24155a;
            if (i > 0) {
                str = String.valueOf(i);
            }
            Cursor query = sQLiteDatabase.query(this.f24154b, strArr, this.f24156a, this.f24158a, this.f24160c, this.f24161d, this.f24162e, str);
            if (query != null && query.moveToFirst()) {
                do {
                    T a = mo2404a(context, query);
                    if (a != null) {
                        this.f24159b.add(a);
                    }
                } while (query.moveToNext());
                query.close();
            }
            mo2403a(context, (List) this.f24159b);
        }

        /* renamed from: a */
        public abstract void mo2403a(Context context, List<T> list);
    }

    /* renamed from: com.xiaomi.push.cg$c */
    /* loaded from: classes2.dex */
    public static class C6372c extends AbstractRunnableC6370a {

        /* renamed from: a */
        private ArrayList<AbstractRunnableC6370a> f24163a = new ArrayList<>();

        public C6372c(String str, ArrayList<AbstractRunnableC6370a> arrayList) {
            super(str);
            this.f24163a.addAll(arrayList);
        }

        @Override // com.xiaomi.push.C6369cg.AbstractRunnableC6370a
        /* renamed from: a */
        public final void mo2402a(Context context) {
            super.mo2402a(context);
            Iterator<AbstractRunnableC6370a> it2 = this.f24163a.iterator();
            while (it2.hasNext()) {
                AbstractRunnableC6370a next = it2.next();
                if (next != null) {
                    next.mo2402a(context);
                }
            }
        }

        @Override // com.xiaomi.push.C6369cg.AbstractRunnableC6370a
        /* renamed from: a */
        public void mo2401a(Context context, SQLiteDatabase sQLiteDatabase) {
            Iterator<AbstractRunnableC6370a> it2 = this.f24163a.iterator();
            while (it2.hasNext()) {
                AbstractRunnableC6370a next = it2.next();
                if (next != null) {
                    next.mo2401a(context, sQLiteDatabase);
                }
            }
        }
    }

    /* renamed from: com.xiaomi.push.cg$d */
    /* loaded from: classes2.dex */
    public static class C6373d extends AbstractRunnableC6370a {

        /* renamed from: a */
        private String f24164a;

        /* renamed from: a */
        protected String[] f24165a;

        public C6373d(String str, String str2, String[] strArr) {
            super(str);
            this.f24164a = str2;
            this.f24165a = strArr;
        }

        @Override // com.xiaomi.push.C6369cg.AbstractRunnableC6370a
        /* renamed from: a */
        public void mo2401a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.delete(this.f24154b, this.f24164a, this.f24165a);
        }
    }

    /* renamed from: com.xiaomi.push.cg$e */
    /* loaded from: classes2.dex */
    public static class C6374e extends AbstractRunnableC6370a {

        /* renamed from: a */
        private ContentValues f24166a;

        public C6374e(String str, ContentValues contentValues) {
            super(str);
            this.f24166a = contentValues;
        }

        @Override // com.xiaomi.push.C6369cg.AbstractRunnableC6370a
        /* renamed from: a */
        public void mo2401a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.insert(this.f24154b, null, this.f24166a);
        }
    }

    private C6369cg(Context context) {
        this.f24143a = context;
    }

    /* renamed from: a */
    private AbstractC6367ce m2416a(String str) {
        AbstractC6367ce ceVar = this.f24146a.get(str);
        if (ceVar == null) {
            synchronized (this.f24146a) {
                if (ceVar == null) {
                    ceVar = this.f24144a.m2422a(this.f24143a, str);
                    this.f24146a.put(str, ceVar);
                }
            }
        }
        return ceVar;
    }

    /* renamed from: a */
    public static C6369cg m2420a(Context context) {
        if (f24142a == null) {
            synchronized (C6369cg.class) {
                if (f24142a == null) {
                    f24142a = new C6369cg(context);
                }
            }
        }
        return f24142a;
    }

    /* renamed from: a */
    private void m2421a() {
        C6302ai.m2687a(this.f24143a).m2674b(new C6375ch(this), C6665aq.m676a(this.f24143a).m679a(EnumC6549hk.StatDataProcessFrequency.m1596a(), 5));
    }

    /* renamed from: a */
    public String m2415a(String str) {
        return m2416a(str).m2423a();
    }

    /* renamed from: a */
    public void m2419a(AbstractRunnableC6370a aVar) {
        AbstractC6367ce ceVar;
        if (aVar != null) {
            if (this.f24144a != null) {
                String a = aVar.m2411a();
                synchronized (this.f24146a) {
                    ceVar = this.f24146a.get(a);
                    if (ceVar == null) {
                        ceVar = this.f24144a.m2422a(this.f24143a, a);
                        this.f24146a.put(a, ceVar);
                    }
                }
                if (!this.f24147a.isShutdown()) {
                    aVar.m2408a(ceVar, this.f24143a);
                    synchronized (this.f24145a) {
                        this.f24145a.add(aVar);
                        m2421a();
                    }
                    return;
                }
                return;
            }
            throw new IllegalStateException("should exec init method first!");
        }
    }

    /* renamed from: a */
    public void m2417a(Runnable runnable) {
        if (!this.f24147a.isShutdown()) {
            this.f24147a.execute(runnable);
        }
    }

    /* renamed from: a */
    public void m2414a(ArrayList<AbstractRunnableC6370a> arrayList) {
        if (this.f24144a != null) {
            HashMap hashMap = new HashMap();
            if (!this.f24147a.isShutdown()) {
                Iterator<AbstractRunnableC6370a> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    AbstractRunnableC6370a next = it2.next();
                    if (next.m2410a()) {
                        next.m2408a(m2416a(next.m2411a()), this.f24143a);
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get(next.m2411a());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        hashMap.put(next.m2411a(), arrayList2);
                    }
                    arrayList2.add(next);
                }
                for (String str : hashMap.keySet()) {
                    ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                    if (arrayList3 != null && arrayList3.size() > 0) {
                        C6372c cVar = new C6372c(str, arrayList3);
                        cVar.m2408a(((AbstractRunnableC6370a) arrayList3.get(0)).f24149a, this.f24143a);
                        this.f24147a.execute(cVar);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("should exec setDbHelperFactory method first!");
    }

    /* renamed from: b */
    public void m2413b(AbstractRunnableC6370a aVar) {
        AbstractC6367ce ceVar;
        if (aVar != null) {
            if (this.f24144a != null) {
                String a = aVar.m2411a();
                synchronized (this.f24146a) {
                    ceVar = this.f24146a.get(a);
                    if (ceVar == null) {
                        ceVar = this.f24144a.m2422a(this.f24143a, a);
                        this.f24146a.put(a, ceVar);
                    }
                }
                if (!this.f24147a.isShutdown()) {
                    aVar.m2408a(ceVar, this.f24143a);
                    m2417a((Runnable) aVar);
                    return;
                }
                return;
            }
            throw new IllegalStateException("should exec init method first!");
        }
    }
}
