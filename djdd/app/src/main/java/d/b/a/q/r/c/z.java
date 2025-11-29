package d.b.a.q.r.c;

import a.b.a.g0;
import android.graphics.Bitmap;
import d.b.a.q.k;
import d.b.a.q.l;
import d.b.a.q.p.u;

/* compiled from: UnitBitmapDecoder.java */
/* loaded from: classes.dex */
public final class z implements l<Bitmap, Bitmap> {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UnitBitmapDecoder.java */
    /* loaded from: classes.dex */
    public static final class a implements u<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f7017a;

        a(@g0 Bitmap bitmap) {
            this.f7017a = bitmap;
        }

        @Override // d.b.a.q.p.u
        public void a() {
        }

        @Override // d.b.a.q.p.u
        public int b() {
            return d.b.a.w.l.a(this.f7017a);
        }

        @Override // d.b.a.q.p.u
        @g0
        public Class<Bitmap> c() {
            return Bitmap.class;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.b.a.q.p.u
        @g0
        public Bitmap get() {
            return this.f7017a;
        }
    }

    public boolean a(@g0 Bitmap bitmap, @g0 k kVar) {
        return true;
    }

    public u<Bitmap> a(@g0 Bitmap bitmap, int i2, int i3, @g0 k kVar) {
        return new a(bitmap);
    }
}
