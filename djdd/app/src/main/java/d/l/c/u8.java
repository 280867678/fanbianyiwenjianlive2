package d.l.c;

/* loaded from: classes.dex */
public class u8 extends w8 {

    /* renamed from: a  reason: collision with root package name */
    private d8 f10926a;

    /* renamed from: b  reason: collision with root package name */
    private int f10927b;

    public u8(int i2) {
        this.f10926a = new d8(i2);
    }

    @Override // d.l.c.w8
    /* renamed from: a */
    public int mo5959a(byte[] bArr, int i2, int i3) {
        byte[] z = this.f10926a.m5683z();
        if (i3 > this.f10926a.z() - this.f10927b) {
            i3 = this.f10926a.z() - this.f10927b;
        }
        if (i3 > 0) {
            System.arraycopy(z, this.f10927b, bArr, i2, i3);
            this.f10927b += i3;
        }
        return i3;
    }

    @Override // d.l.c.w8
    /* renamed from: a  reason: collision with other method in class */
    public void mo5959a(byte[] bArr, int i2, int i3) {
        this.f10926a.write(bArr, i2, i3);
    }

    public int c() {
        return this.f10926a.size();
    }
}
