package com.android.p331dx.p334io;

/* renamed from: com.android.dx.io.CodeReader */
/* loaded from: classes.dex */
public final class CodeReader {

    /* renamed from: a */
    public Visitor f10159a = null;

    /* renamed from: b */
    public Visitor f10160b = null;

    /* renamed from: c */
    public Visitor f10161c = null;

    /* renamed from: d */
    public Visitor f10162d = null;

    /* renamed from: e */
    public Visitor f10163e = null;

    /* renamed from: f */
    public Visitor f10164f = null;

    /* renamed from: g */
    public Visitor f10165g = null;

    /* renamed from: com.android.dx.io.CodeReader$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C27251 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10166a = new int[IndexType.values().length];

        static {
            try {
                f10166a[IndexType.STRING_REF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10166a[IndexType.TYPE_REF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10166a[IndexType.FIELD_REF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10166a[IndexType.METHOD_REF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10166a[IndexType.METHOD_AND_PROTO_REF.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10166a[IndexType.CALL_SITE_REF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: com.android.dx.io.CodeReader$Visitor */
    /* loaded from: classes.dex */
    public interface Visitor {
    }

    /* renamed from: a */
    public void m34093a(Visitor visitor) {
        this.f10159a = visitor;
        this.f10160b = visitor;
        this.f10161c = visitor;
        this.f10162d = visitor;
        this.f10163e = visitor;
        this.f10164f = visitor;
        this.f10165g = visitor;
    }

    /* renamed from: b */
    public void m34092b(Visitor visitor) {
        this.f10165g = visitor;
    }

    /* renamed from: c */
    public void m34091c(Visitor visitor) {
        this.f10162d = visitor;
    }

    /* renamed from: d */
    public void m34090d(Visitor visitor) {
        this.f10164f = visitor;
    }

    /* renamed from: e */
    public void m34089e(Visitor visitor) {
        this.f10163e = visitor;
    }

    /* renamed from: f */
    public void m34088f(Visitor visitor) {
        this.f10160b = visitor;
    }

    /* renamed from: g */
    public void m34087g(Visitor visitor) {
        this.f10161c = visitor;
    }
}
