package g.k0.k;

import h.e;
import java.io.IOException;
import java.util.List;

/* compiled from: PushObserver.java */
/* loaded from: classes.dex */
public interface l {
    public static final l CANCEL = new a();

    /* compiled from: PushObserver.java */
    /* loaded from: classes.dex */
    class a implements l {
        a() {
        }

        @Override // g.k0.k.l
        public void a(int i2, b bVar) {
        }

        @Override // g.k0.k.l
        public boolean a(int i2, e eVar, int i3, boolean z) throws IOException {
            eVar.skip(i3);
            return true;
        }

        @Override // g.k0.k.l
        public boolean a(int i2, List<c> list) {
            return true;
        }

        @Override // g.k0.k.l
        public boolean a(int i2, List<c> list, boolean z) {
            return true;
        }
    }

    void a(int i2, b bVar);

    boolean a(int i2, e eVar, int i3, boolean z) throws IOException;

    boolean a(int i2, List<c> list);

    boolean a(int i2, List<c> list, boolean z);
}
