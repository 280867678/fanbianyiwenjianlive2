package d.b.a.q.p.a0;

import a.b.a.g0;
import a.b.v.l.p;
import com.duoduo.util.n;
import d.b.a.q.h;
import d.b.a.w.g;
import d.b.a.w.j;
import d.b.a.w.l;
import d.b.a.w.n.a;
import d.b.a.w.n.c;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: SafeKeyGenerator.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final g<h, String> f6539a = new g<>(1000);

    /* renamed from: b  reason: collision with root package name */
    private final p.a<b> f6540b = d.b.a.w.n.a.b(10, new a());

    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: classes.dex */
    class a implements a.d<b> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.b.a.w.n.a.d
        public b a() {
            try {
                return new b(MessageDigest.getInstance(n.SHA256));
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: classes.dex */
    public static final class b implements a.f {

        /* renamed from: a  reason: collision with root package name */
        final MessageDigest f6542a;

        /* renamed from: b  reason: collision with root package name */
        private final c f6543b = c.b();

        b(MessageDigest messageDigest) {
            this.f6542a = messageDigest;
        }

        @Override // d.b.a.w.n.a.f
        @g0
        public c d() {
            return this.f6543b;
        }
    }

    private String b(h hVar) {
        b bVar = (b) j.a(this.f6540b.a());
        try {
            hVar.a(bVar.f6542a);
            return l.a(bVar.f6542a.digest());
        } finally {
            this.f6540b.a(bVar);
        }
    }

    public String a(h hVar) {
        String b2;
        synchronized (this.f6539a) {
            b2 = this.f6539a.b(hVar);
        }
        if (b2 == null) {
            b2 = b(hVar);
        }
        synchronized (this.f6539a) {
            this.f6539a.b(hVar, b2);
        }
        return b2;
    }
}
