package h;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Segment.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: h  reason: collision with root package name */
    static final int f12539h = 8192;

    /* renamed from: i  reason: collision with root package name */
    static final int f12540i = 1024;

    /* renamed from: a  reason: collision with root package name */
    final byte[] f12541a;

    /* renamed from: b  reason: collision with root package name */
    int f12542b;

    /* renamed from: c  reason: collision with root package name */
    int f12543c;

    /* renamed from: d  reason: collision with root package name */
    boolean f12544d;

    /* renamed from: e  reason: collision with root package name */
    boolean f12545e;

    /* renamed from: f  reason: collision with root package name */
    u f12546f;

    /* renamed from: g  reason: collision with root package name */
    u f12547g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u() {
        this.f12541a = new byte[8192];
        this.f12545e = true;
        this.f12544d = false;
    }

    public final u a(u uVar) {
        uVar.f12547g = this;
        uVar.f12546f = this.f12546f;
        this.f12546f.f12547g = uVar;
        this.f12546f = uVar;
        return uVar;
    }

    @Nullable
    public final u b() {
        u uVar = this.f12546f;
        if (uVar == this) {
            uVar = null;
        }
        u uVar2 = this.f12547g;
        uVar2.f12546f = this.f12546f;
        this.f12546f.f12547g = uVar2;
        this.f12546f = null;
        this.f12547g = null;
        return uVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final u c() {
        this.f12544d = true;
        return new u(this.f12541a, this.f12542b, this.f12543c, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final u d() {
        return new u((byte[]) this.f12541a.clone(), this.f12542b, this.f12543c, false, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        this.f12541a = bArr;
        this.f12542b = i2;
        this.f12543c = i3;
        this.f12544d = z;
        this.f12545e = z2;
    }

    public final u a(int i2) {
        u uVar;
        if (i2 <= 0 || i2 > this.f12543c - this.f12542b) {
            throw new IllegalArgumentException();
        }
        if (i2 >= f12540i) {
            uVar = c();
        } else {
            uVar = v.a();
            System.arraycopy(this.f12541a, this.f12542b, uVar.f12541a, 0, i2);
        }
        uVar.f12543c = uVar.f12542b + i2;
        this.f12542b += i2;
        this.f12547g.a(uVar);
        return uVar;
    }

    public final void a() {
        u uVar = this.f12547g;
        if (uVar == this) {
            throw new IllegalStateException();
        } else if (uVar.f12545e) {
            int i2 = this.f12543c - this.f12542b;
            if (i2 <= (8192 - uVar.f12543c) + (uVar.f12544d ? 0 : uVar.f12542b)) {
                a(this.f12547g, i2);
                b();
                v.a(this);
            }
        }
    }

    public final void a(u uVar, int i2) {
        if (uVar.f12545e) {
            int i3 = uVar.f12543c;
            if (i3 + i2 > 8192) {
                if (!uVar.f12544d) {
                    int i4 = uVar.f12542b;
                    if ((i3 + i2) - i4 <= 8192) {
                        byte[] bArr = uVar.f12541a;
                        System.arraycopy(bArr, i4, bArr, 0, i3 - i4);
                        uVar.f12543c -= uVar.f12542b;
                        uVar.f12542b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f12541a, this.f12542b, uVar.f12541a, uVar.f12543c, i2);
            uVar.f12543c += i2;
            this.f12542b += i2;
            return;
        }
        throw new IllegalArgumentException();
    }
}
