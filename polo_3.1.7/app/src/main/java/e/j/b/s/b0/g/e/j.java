package e.j.b.s.b0.g.e;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.slzhibo.library.utils.ConstantUtils;
import e.j.b.o.a;

/* compiled from: AbstractExpandedDecoder.java */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    public final a f11194a;

    /* renamed from: b  reason: collision with root package name */
    public final r f11195b;

    public j(a aVar) {
        this.f11194a = aVar;
        this.f11195b = new r(aVar);
    }

    public final r a() {
        return this.f11195b;
    }

    public final a b() {
        return this.f11194a;
    }

    public abstract String c() throws NotFoundException, FormatException;

    public static j a(a aVar) {
        if (aVar.b(1)) {
            return new g(aVar);
        }
        if (!aVar.b(2)) {
            return new k(aVar);
        }
        int a2 = r.a(aVar, 1, 4);
        if (a2 == 4) {
            return new a(aVar);
        }
        if (a2 == 5) {
            return new b(aVar);
        }
        int a3 = r.a(aVar, 1, 5);
        if (a3 == 12) {
            return new c(aVar);
        }
        if (a3 == 13) {
            return new d(aVar);
        }
        switch (r.a(aVar, 1, 7)) {
            case 56:
                return new e(aVar, "310", "11");
            case 57:
                return new e(aVar, "320", "11");
            case 58:
                return new e(aVar, "310", "13");
            case 59:
                return new e(aVar, "320", "13");
            case 60:
                return new e(aVar, "310", ConstantUtils.DEFAULT_CHARACTER_LIMIT);
            case 61:
                return new e(aVar, "320", ConstantUtils.DEFAULT_CHARACTER_LIMIT);
            case 62:
                return new e(aVar, "310", "17");
            case 63:
                return new e(aVar, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(aVar)));
        }
    }
}
