package b.b.a.a.x;

import android.graphics.Canvas;
import android.graphics.Matrix;
import b.b.a.a.w.a;
import b.b.a.a.x.m;
import java.util.List;

/* loaded from: classes.dex */
public class l extends m.f {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f2378b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Matrix f2379c;

    public l(m mVar, List list, Matrix matrix) {
        this.f2378b = list;
        this.f2379c = matrix;
    }

    @Override // b.b.a.a.x.m.f
    public void a(Matrix matrix, a aVar, int i, Canvas canvas) {
        for (m.f fVar : this.f2378b) {
            fVar.a(this.f2379c, aVar, i, canvas);
        }
    }
}
