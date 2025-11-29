package com.google.zxing.s.c0.g.e;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

/* compiled from: AbstractExpandedDecoder.java */
/* loaded from: classes2.dex */
public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    private final a f7584a;

    /* renamed from: b  reason: collision with root package name */
    private final s f7585b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(a aVar) {
        this.f7584a = aVar;
        this.f7585b = new s(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final s a() {
        return this.f7585b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final a b() {
        return this.f7584a;
    }

    public abstract String c() throws NotFoundException, FormatException;

    public static j a(a aVar) {
        if (aVar.b(1)) {
            return new g(aVar);
        }
        if (!aVar.b(2)) {
            return new k(aVar);
        }
        int a2 = s.a(aVar, 1, 4);
        if (a2 == 4) {
            return new a(aVar);
        }
        if (a2 == 5) {
            return new b(aVar);
        }
        int a3 = s.a(aVar, 1, 5);
        if (a3 == 12) {
            return new c(aVar);
        }
        if (a3 == 13) {
            return new d(aVar);
        }
        switch (s.a(aVar, 1, 7)) {
            case 56:
                return new e(aVar, "310", "11");
            case 57:
                return new e(aVar, "320", "11");
            case 58:
                return new e(aVar, "310", "13");
            case 59:
                return new e(aVar, "320", "13");
            case 60:
                return new e(aVar, "310", "15");
            case 61:
                return new e(aVar, "320", "15");
            case 62:
                return new e(aVar, "310", "17");
            case 63:
                return new e(aVar, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(aVar)));
        }
    }
}
