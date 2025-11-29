package a.p;

import a.e.i;
import a.p.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class j extends i implements Iterable<i> {
    public final i<i> i = new i<>(10);
    public int j;
    public String k;

    /* loaded from: classes.dex */
    public class a implements Iterator<i> {

        /* renamed from: b  reason: collision with root package name */
        public int f1202b = -1;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1203c = false;

        public a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1202b + 1 < j.this.i.i();
        }

        @Override // java.util.Iterator
        public i next() {
            if (hasNext()) {
                this.f1203c = true;
                i<i> iVar = j.this.i;
                int i = this.f1202b + 1;
                this.f1202b = i;
                return iVar.j(i);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f1203c) {
                j.this.i.j(this.f1202b).f1194c = null;
                i<i> iVar = j.this.i;
                int i = this.f1202b;
                Object[] objArr = iVar.f605d;
                Object obj = objArr[i];
                Object obj2 = i.f602f;
                if (obj != obj2) {
                    objArr[i] = obj2;
                    iVar.f603b = true;
                }
                this.f1202b = i - 1;
                this.f1203c = false;
                return;
            }
            throw new IllegalStateException("You must call next() before you can remove an element");
        }
    }

    public j(p<? extends j> pVar) {
        super(pVar);
    }

    @Override // a.p.i
    public i.a c(Uri uri) {
        i.a c2 = super.c(uri);
        a aVar = new a();
        while (aVar.hasNext()) {
            i.a c3 = ((i) aVar.next()).c(uri);
            if (c3 != null && (c2 == null || c3.compareTo(c2) > 0)) {
                c2 = c3;
            }
        }
        return c2;
    }

    @Override // a.p.i
    public void d(Context context, AttributeSet attributeSet) {
        super.d(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, a.p.s.a.f1230a);
        int resourceId = obtainAttributes.getResourceId(0, 0);
        this.j = resourceId;
        this.k = null;
        this.k = i.b(context, resourceId);
        obtainAttributes.recycle();
    }

    public final void f(i iVar) {
        int i = iVar.f1195d;
        if (i != 0) {
            i d2 = this.i.d(i);
            if (d2 != iVar) {
                if (iVar.f1194c == null) {
                    if (d2 != null) {
                        d2.f1194c = null;
                    }
                    iVar.f1194c = this;
                    this.i.g(iVar.f1195d, iVar);
                    return;
                }
                throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
            }
            return;
        }
        throw new IllegalArgumentException("Destinations must have an id. Call setId() or include an android:id in your navigation XML.");
    }

    public final i g(int i) {
        return h(i, true);
    }

    public final i h(int i, boolean z) {
        j jVar;
        i e2 = this.i.e(i, null);
        if (e2 != null) {
            return e2;
        }
        if (!z || (jVar = this.f1194c) == null) {
            return null;
        }
        return jVar.g(i);
    }

    @Override // java.lang.Iterable
    public final Iterator<i> iterator() {
        return new a();
    }
}
