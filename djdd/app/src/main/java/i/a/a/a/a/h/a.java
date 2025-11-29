package i.a.a.a.a.h;

/* compiled from: AbstractContentBody.java */
/* loaded from: classes.dex */
public abstract class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f12578a;

    /* renamed from: b  reason: collision with root package name */
    private final String f12579b;

    /* renamed from: c  reason: collision with root package name */
    private final String f12580c;

    public a(String str) {
        if (str != null) {
            this.f12578a = str;
            int indexOf = str.indexOf(47);
            if (indexOf != -1) {
                this.f12579b = str.substring(0, indexOf);
                this.f12580c = str.substring(indexOf + 1);
                return;
            }
            this.f12579b = str;
            this.f12580c = null;
            return;
        }
        throw new IllegalArgumentException("MIME type may not be null");
    }

    @Override // i.a.a.a.a.h.d
    public String c() {
        return this.f12580c;
    }

    @Override // i.a.a.a.a.h.d
    public String d() {
        return this.f12578a;
    }

    @Override // i.a.a.a.a.h.d
    public String getMediaType() {
        return this.f12579b;
    }
}
