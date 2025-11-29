package d.l.c;

/* loaded from: classes.dex */
public final class v8 extends w8 {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f10960a;

    /* renamed from: b  reason: collision with root package name */
    private int f10961b;

    /* renamed from: c  reason: collision with root package name */
    private int f10962c;

    @Override // d.l.c.w8
    /* renamed from: a */
    public int mo5960a() {
        return this.f10961b;
    }

    @Override // d.l.c.w8
    /* renamed from: a */
    public int mo5959a(byte[] bArr, int i2, int i3) {
        int b2 = b();
        if (i3 > b2) {
            i3 = b2;
        }
        if (i3 > 0) {
            System.arraycopy(this.f10960a, this.f10961b, bArr, i2, i3);
            a(i3);
        }
        return i3;
    }

    @Override // d.l.c.w8
    public void a(int i2) {
        this.f10961b += i2;
    }

    public void a(byte[] bArr) {
        b(bArr, 0, bArr.length);
    }

    @Override // d.l.c.w8
    /* renamed from: a  reason: collision with other method in class */
    public void mo5959a(byte[] bArr, int i2, int i3) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // d.l.c.w8
    /* renamed from: a  reason: collision with other method in class */
    public byte[] mo5960a() {
        return this.f10960a;
    }

    @Override // d.l.c.w8
    public int b() {
        return this.f10962c - this.f10961b;
    }

    @Override // d.l.c.w8
    public void b(byte[] bArr, int i2, int i3) {
        this.f10960a = bArr;
        this.f10961b = i2;
        this.f10962c = i2 + i3;
    }
}
