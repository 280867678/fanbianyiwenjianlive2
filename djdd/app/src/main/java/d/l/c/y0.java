package d.l.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.xiaomi.push.service.h;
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

/* loaded from: classes.dex */
public class y0 {

    /* renamed from: f  reason: collision with root package name */
    private static volatile y0 f11021f;

    /* renamed from: a  reason: collision with root package name */
    private Context f11022a;

    /* renamed from: b  reason: collision with root package name */
    private x0 f11023b;

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, w0> f11024c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private ThreadPoolExecutor f11025d = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<a> f11026e = new ArrayList<>();

    /* loaded from: classes.dex */
    public static abstract class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        protected String f11027a;

        /* renamed from: c  reason: collision with root package name */
        private String f11029c;

        /* renamed from: d  reason: collision with root package name */
        private WeakReference<Context> f11030d;

        /* renamed from: g  reason: collision with root package name */
        private a f11033g;

        /* renamed from: b  reason: collision with root package name */
        protected w0 f11028b = null;

        /* renamed from: e  reason: collision with root package name */
        private Random f11031e = new Random();

        /* renamed from: f  reason: collision with root package name */
        private int f11032f = 0;

        public a(String str) {
            this.f11029c = str;
        }

        public SQLiteDatabase a() {
            return this.f11028b.getWritableDatabase();
        }

        /* renamed from: a  reason: collision with other method in class */
        public Object m5985a() {
            return null;
        }

        /* renamed from: a  reason: collision with other method in class */
        public String m5986a() {
            return this.f11029c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(Context context) {
            a aVar = this.f11033g;
            if (aVar != null) {
                aVar.a(context, m5985a());
            }
            b(context);
        }

        public abstract void a(Context context, SQLiteDatabase sQLiteDatabase);

        public void a(Context context, Object obj) {
            y0.a(context).a(this);
        }

        void a(w0 w0Var, Context context) {
            this.f11028b = w0Var;
            this.f11027a = this.f11028b.a();
            this.f11030d = new WeakReference<>(context);
        }

        public void a(a aVar) {
            this.f11033g = aVar;
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m5987a() {
            return this.f11028b == null || TextUtils.isEmpty(this.f11027a) || this.f11030d == null;
        }

        public void b(Context context) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context;
            WeakReference<Context> weakReference = this.f11030d;
            if (weakReference != null && (context = weakReference.get()) != null && context.getFilesDir() != null && this.f11028b != null && !TextUtils.isEmpty(this.f11029c)) {
                File file = new File(this.f11029c);
                j9.a(context, new File(file.getParentFile(), y.b(file.getAbsolutePath())), new a1(this, context));
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b<T> extends a {

        /* renamed from: h  reason: collision with root package name */
        private List<String> f11034h;

        /* renamed from: i  reason: collision with root package name */
        private String f11035i;

        /* renamed from: j  reason: collision with root package name */
        private String[] f11036j;

        /* renamed from: k  reason: collision with root package name */
        private String f11037k;
        private String l;
        private String m;
        private int n;
        private List<T> o = new ArrayList();

        public b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i2) {
            super(str);
            this.f11034h = list;
            this.f11035i = str2;
            this.f11036j = strArr;
            this.f11037k = str3;
            this.l = str4;
            this.m = str5;
            this.n = i2;
        }

        @Override // d.l.c.y0.a
        public SQLiteDatabase a() {
            return this.f11028b.getReadableDatabase();
        }

        public abstract T a(Context context, Cursor cursor);

        @Override // d.l.c.y0.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.o.clear();
            List<String> list = this.f11034h;
            String str = null;
            if (list == null || list.size() <= 0) {
                strArr = null;
            } else {
                String[] strArr2 = new String[this.f11034h.size()];
                this.f11034h.toArray(strArr2);
                strArr = strArr2;
            }
            int i2 = this.n;
            if (i2 > 0) {
                str = String.valueOf(i2);
            }
            Cursor query = sQLiteDatabase.query(this.f11027a, strArr, this.f11035i, this.f11036j, this.f11037k, this.l, this.m, str);
            if (query != null && query.moveToFirst()) {
                do {
                    T a2 = a(context, query);
                    if (a2 != null) {
                        this.o.add(a2);
                    }
                } while (query.moveToNext());
                query.close();
            }
            a(context, (List) this.o);
        }

        public abstract void a(Context context, List<T> list);
    }

    /* loaded from: classes.dex */
    public static class c extends a {

        /* renamed from: h  reason: collision with root package name */
        private ArrayList<a> f11038h = new ArrayList<>();

        public c(String str, ArrayList<a> arrayList) {
            super(str);
            this.f11038h.addAll(arrayList);
        }

        @Override // d.l.c.y0.a
        public final void a(Context context) {
            super.a(context);
            Iterator<a> it = this.f11038h.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(context);
                }
            }
        }

        @Override // d.l.c.y0.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            Iterator<a> it = this.f11038h.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(context, sQLiteDatabase);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class d extends a {

        /* renamed from: h  reason: collision with root package name */
        private String f11039h;

        /* renamed from: i  reason: collision with root package name */
        protected String[] f11040i;

        public d(String str, String str2, String[] strArr) {
            super(str);
            this.f11039h = str2;
            this.f11040i = strArr;
        }

        @Override // d.l.c.y0.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.delete(this.f11027a, this.f11039h, this.f11040i);
        }
    }

    /* loaded from: classes.dex */
    public static class e extends a {

        /* renamed from: h  reason: collision with root package name */
        private ContentValues f11041h;

        public e(String str, ContentValues contentValues) {
            super(str);
            this.f11041h = contentValues;
        }

        @Override // d.l.c.y0.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.insert(this.f11027a, null, this.f11041h);
        }
    }

    private y0(Context context) {
        this.f11022a = context;
    }

    private w0 a(String str) {
        w0 w0Var = this.f11024c.get(str);
        if (w0Var == null) {
            synchronized (this.f11024c) {
                if (w0Var == null) {
                    w0Var = this.f11023b.a(this.f11022a, str);
                    this.f11024c.put(str, w0Var);
                }
            }
        }
        return w0Var;
    }

    public static y0 a(Context context) {
        if (f11021f == null) {
            synchronized (y0.class) {
                if (f11021f == null) {
                    f11021f = new y0(context);
                }
            }
        }
        return f11021f;
    }

    private void a() {
        j.a(this.f11022a).b(new z0(this), h.a(this.f11022a).a(t6.StatDataProcessFrequency.a(), 5));
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5984a(String str) {
        return a(str).a();
    }

    public void a(a aVar) {
        w0 w0Var;
        if (aVar != null) {
            if (this.f11023b != null) {
                String a2 = aVar.m5986a();
                synchronized (this.f11024c) {
                    w0Var = this.f11024c.get(a2);
                    if (w0Var == null) {
                        w0Var = this.f11023b.a(this.f11022a, a2);
                        this.f11024c.put(a2, w0Var);
                    }
                }
                if (!this.f11025d.isShutdown()) {
                    aVar.a(w0Var, this.f11022a);
                    synchronized (this.f11026e) {
                        this.f11026e.add(aVar);
                        a();
                    }
                    return;
                }
                return;
            }
            throw new IllegalStateException("should exec init method first!");
        }
    }

    public void a(Runnable runnable) {
        if (!this.f11025d.isShutdown()) {
            this.f11025d.execute(runnable);
        }
    }

    public void a(ArrayList<a> arrayList) {
        if (this.f11023b != null) {
            HashMap hashMap = new HashMap();
            if (!this.f11025d.isShutdown()) {
                Iterator<a> it = arrayList.iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.m5987a()) {
                        next.a(a(next.m5986a()), this.f11022a);
                    }
                    ArrayList arrayList2 = (ArrayList) hashMap.get(next.m5986a());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        hashMap.put(next.m5986a(), arrayList2);
                    }
                    arrayList2.add(next);
                }
                for (String str : hashMap.keySet()) {
                    ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                    if (arrayList3 != null && arrayList3.size() > 0) {
                        c cVar = new c(str, arrayList3);
                        cVar.a(((a) arrayList3.get(0)).f11028b, this.f11022a);
                        this.f11025d.execute(cVar);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("should exec setDbHelperFactory method first!");
    }

    public void b(a aVar) {
        w0 w0Var;
        if (aVar != null) {
            if (this.f11023b != null) {
                String a2 = aVar.m5986a();
                synchronized (this.f11024c) {
                    w0Var = this.f11024c.get(a2);
                    if (w0Var == null) {
                        w0Var = this.f11023b.a(this.f11022a, a2);
                        this.f11024c.put(a2, w0Var);
                    }
                }
                if (!this.f11025d.isShutdown()) {
                    aVar.a(w0Var, this.f11022a);
                    a((Runnable) aVar);
                    return;
                }
                return;
            }
            throw new IllegalStateException("should exec init method first!");
        }
    }
}
