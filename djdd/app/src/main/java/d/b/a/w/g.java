package d.b.a.w;

import a.b.a.g0;
import a.b.a.h0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* loaded from: classes.dex */
public class g<T, Y> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<T, Y> f7273a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b  reason: collision with root package name */
    private final long f7274b;

    /* renamed from: c  reason: collision with root package name */
    private long f7275c;

    /* renamed from: d  reason: collision with root package name */
    private long f7276d;

    public g(long j2) {
        this.f7274b = j2;
        this.f7275c = j2;
    }

    private void e() {
        a(this.f7275c);
    }

    public synchronized void a(float f2) {
        if (f2 >= CropImageView.DEFAULT_ASPECT_RATIO) {
            this.f7275c = Math.round(((float) this.f7274b) * f2);
            e();
        } else {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
    }

    protected void a(@g0 T t, @h0 Y y) {
    }

    public synchronized long b() {
        return this.f7275c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int c(@h0 Y y) {
        return 1;
    }

    public synchronized long c() {
        return this.f7276d;
    }

    protected synchronized int d() {
        return this.f7273a.size();
    }

    @h0
    public synchronized Y b(@g0 T t) {
        return this.f7273a.get(t);
    }

    @h0
    public synchronized Y d(@g0 T t) {
        Y remove;
        remove = this.f7273a.remove(t);
        if (remove != null) {
            this.f7276d -= c(remove);
        }
        return remove;
    }

    @h0
    public synchronized Y b(@g0 T t, @h0 Y y) {
        long c2 = c(y);
        if (c2 >= this.f7275c) {
            a(t, y);
            return null;
        }
        if (y != null) {
            this.f7276d += c2;
        }
        Y put = this.f7273a.put(t, y);
        if (put != null) {
            this.f7276d -= c(put);
            if (!put.equals(y)) {
                a(t, put);
            }
        }
        e();
        return put;
    }

    public synchronized boolean a(@g0 T t) {
        return this.f7273a.containsKey(t);
    }

    public void a() {
        a(0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void a(long j2) {
        while (this.f7276d > j2) {
            Iterator<Map.Entry<T, Y>> it = this.f7273a.entrySet().iterator();
            Map.Entry<T, Y> next = it.next();
            Y value = next.getValue();
            this.f7276d -= c(value);
            T key = next.getKey();
            it.remove();
            a(key, value);
        }
    }
}
