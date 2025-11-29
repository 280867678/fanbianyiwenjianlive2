package com.tencent.liteav.e;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.liteav.c.h;
import com.tencent.liteav.c.k;
import com.tencent.liteav.i.b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoTimelistThumbnailGenerate.java */
/* loaded from: classes3.dex */
public class ag extends e {
    private b.a n;
    private s p = new s() { // from class: com.tencent.liteav.e.ag.1
        @Override // com.tencent.liteav.e.s
        public void a(int i, long j, Bitmap bitmap) {
            if (ag.this.n != null) {
                ag.this.n.a(i, j / 1000, bitmap);
            }
        }
    };
    private ArrayList<Long> o = new ArrayList<>();

    @Override // com.tencent.liteav.e.e
    protected int a(int i, int i2, int i3, long j) {
        return i;
    }

    @Override // com.tencent.liteav.e.e
    protected void a(long j) {
    }

    @Override // com.tencent.liteav.e.e
    protected void d() {
    }

    @Override // com.tencent.liteav.e.e
    protected void e() {
    }

    public ag(Context context) {
        super(context);
        this.c = new af();
        this.f.a(this.p);
    }

    public void a(b.a aVar) {
        this.n = aVar;
    }

    @Override // com.tencent.liteav.e.e
    public void a() {
        a(k.a().f979a);
        f();
        super.a();
    }

    protected void f() {
        h.a().a(this.o);
        this.c.a(h.a().b());
    }

    public void a(int i) {
        h.a().a(i);
    }

    public void b(int i) {
        h.a().b(i);
    }

    public void a(List<Long> list) {
        this.o.clear();
        for (int i = 0; i < list.size(); i++) {
            this.o.add(Long.valueOf(list.get(i).longValue() * 1000));
        }
    }

    @Override // com.tencent.liteav.e.e
    public void c() {
        super.c();
        this.o.clear();
        this.p = null;
    }

    public void b(boolean z) {
        d dVar = this.c;
        if (dVar != null) {
            dVar.a(z);
        }
    }
}
