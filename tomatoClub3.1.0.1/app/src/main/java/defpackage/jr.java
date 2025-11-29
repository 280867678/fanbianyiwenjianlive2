package defpackage;

import android.content.Context;
import com.tencent.ugc.TXRecordCommon;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.common.j;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: EventsFilesManager.java */
/* renamed from: jr  reason: default package */
/* loaded from: classes2.dex */
public abstract class jr<T> {
    protected final Context a;
    protected final ir<T> b;
    protected final j c;
    protected final kr d;
    private final int e;
    protected final List<lr> f = new CopyOnWriteArrayList();

    /* compiled from: EventsFilesManager.java */
    /* renamed from: jr$a */
    /* loaded from: classes2.dex */
    class a implements Comparator<b> {
        a(jr jrVar) {
        }

        /* renamed from: a */
        public int compare(b bVar, b bVar2) {
            return (int) (bVar.b - bVar2.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EventsFilesManager.java */
    /* renamed from: jr$b */
    /* loaded from: classes2.dex */
    public static class b {
        final File a;
        final long b;

        public b(File file, long j) {
            this.a = file;
            this.b = j;
        }
    }

    public jr(Context context, ir<T> irVar, j jVar, kr krVar, int i) throws IOException {
        this.a = context.getApplicationContext();
        this.b = irVar;
        this.d = krVar;
        this.c = jVar;
        this.c.a();
        this.e = i;
    }

    private void b(String str) {
        for (lr lrVar : this.f) {
            try {
                lrVar.a(str);
            } catch (Exception e) {
                CommonUtils.a(this.a, "One of the roll over listeners threw an exception", e);
            }
        }
    }

    public void a(T t) throws IOException {
        byte[] a2 = this.b.a(t);
        a(a2.length);
        this.d.a(a2);
    }

    protected abstract String c();

    public List<File> d() {
        return this.d.a(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e() {
        return TXRecordCommon.AUDIO_SAMPLERATE_8000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int f() {
        return this.e;
    }

    public boolean g() throws IOException {
        String str;
        boolean z = true;
        if (!this.d.b()) {
            str = c();
            this.d.a(str);
            CommonUtils.a(this.a, 4, "Fabric", String.format(Locale.US, "generated new file %s", str));
            this.c.a();
        } else {
            str = null;
            z = false;
        }
        b(str);
        return z;
    }

    public void a(lr lrVar) {
        if (lrVar != null) {
            this.f.add(lrVar);
        }
    }

    public void b() {
        List<File> c = this.d.c();
        int f = f();
        if (c.size() > f) {
            int size = c.size() - f;
            CommonUtils.c(this.a, String.format(Locale.US, "Found %d files in  roll over directory, this is greater than %d, deleting %d oldest files", Integer.valueOf(c.size()), Integer.valueOf(f), Integer.valueOf(size)));
            TreeSet treeSet = new TreeSet(new a(this));
            for (File file : c) {
                treeSet.add(new b(file, a(file.getName())));
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = treeSet.iterator();
            while (it2.hasNext()) {
                arrayList.add(((b) it2.next()).a);
                if (arrayList.size() == size) {
                    break;
                }
            }
            this.d.a(arrayList);
        }
    }

    private void a(int i) throws IOException {
        if (!this.d.a(i, e())) {
            CommonUtils.a(this.a, 4, "Fabric", String.format(Locale.US, "session analytics events file is %d bytes, new event is %d bytes, this is over flush limit of %d, rolling it over", Integer.valueOf(this.d.a()), Integer.valueOf(i), Integer.valueOf(e())));
            g();
        }
    }

    public void a(List<File> list) {
        this.d.a(list);
    }

    public void a() {
        kr krVar = this.d;
        krVar.a(krVar.c());
        this.d.d();
    }

    public long a(String str) {
        String[] split = str.split("_");
        if (split.length != 3) {
            return 0L;
        }
        try {
            return Long.valueOf(split[2]).longValue();
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }
}
