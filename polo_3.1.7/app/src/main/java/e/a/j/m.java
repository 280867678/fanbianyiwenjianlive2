package e.a.j;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import e.a.o.c;

/* compiled from: DecodedStreamBuffer.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: f  reason: collision with root package name */
    public static final c f7578f = LogFactory.a(m.class);

    /* renamed from: a  reason: collision with root package name */
    public byte[] f7579a;

    /* renamed from: b  reason: collision with root package name */
    public int f7580b;

    /* renamed from: c  reason: collision with root package name */
    public int f7581c;

    /* renamed from: d  reason: collision with root package name */
    public int f7582d = -1;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7583e;

    public m(int i2) {
        this.f7579a = new byte[i2];
        this.f7580b = i2;
    }

    public void a(byte[] bArr, int i2, int i3) {
        this.f7582d = -1;
        int i4 = this.f7581c;
        if (i4 + i3 > this.f7580b) {
            if (f7578f.a()) {
                f7578f.a("Buffer size " + this.f7580b + " has been exceeded and the input stream will not be repeatable. Freeing buffer memory");
            }
            this.f7583e = true;
            return;
        }
        System.arraycopy(bArr, i2, this.f7579a, i4, i3);
        this.f7581c += i3;
    }

    public byte b() {
        byte[] bArr = this.f7579a;
        int i2 = this.f7582d;
        this.f7582d = i2 + 1;
        return bArr[i2];
    }

    public void c() {
        if (!this.f7583e) {
            this.f7582d = 0;
            return;
        }
        throw new AmazonClientException("The input stream is not repeatable since the buffer size " + this.f7580b + " has been exceeded.");
    }

    public boolean a() {
        int i2 = this.f7582d;
        return i2 != -1 && i2 < this.f7581c;
    }
}
