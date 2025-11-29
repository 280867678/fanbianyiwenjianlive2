package d.b.a.w;

import a.b.a.g0;
import a.b.a.h0;
import android.view.View;
import d.b.a.f;
import d.b.a.u.k.p;
import java.util.Arrays;

/* compiled from: ViewPreloadSizeProvider.java */
/* loaded from: classes.dex */
public class m<T> implements f.b<T>, d.b.a.u.k.m {

    /* renamed from: a  reason: collision with root package name */
    private int[] f7288a;

    /* renamed from: b  reason: collision with root package name */
    private a f7289b;

    /* compiled from: ViewPreloadSizeProvider.java */
    /* loaded from: classes.dex */
    private static final class a extends p<View, Object> {
        a(@g0 View view, @g0 d.b.a.u.k.m mVar) {
            super(view);
            b(mVar);
        }

        @Override // d.b.a.u.k.n
        public void a(@g0 Object obj, @h0 d.b.a.u.l.f<? super Object> fVar) {
        }
    }

    public m() {
    }

    @Override // d.b.a.f.b
    @h0
    public int[] a(@g0 T t, int i2, int i3) {
        int[] iArr = this.f7288a;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    public m(@g0 View view) {
        this.f7289b = new a(view, this);
    }

    @Override // d.b.a.u.k.m
    public void a(int i2, int i3) {
        this.f7288a = new int[]{i2, i3};
        this.f7289b = null;
    }

    public void a(@g0 View view) {
        if (this.f7288a == null && this.f7289b == null) {
            this.f7289b = new a(view, this);
        }
    }
}
