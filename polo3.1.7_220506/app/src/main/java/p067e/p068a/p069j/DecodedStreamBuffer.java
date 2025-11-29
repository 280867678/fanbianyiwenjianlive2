package p067e.p068a.p069j;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import p067e.p068a.p075o.Log;

/* renamed from: e.a.j.m */
/* loaded from: classes.dex */
public class DecodedStreamBuffer {

    /* renamed from: f */
    public static final Log f11798f = LogFactory.m21444a(DecodedStreamBuffer.class);

    /* renamed from: a */
    public byte[] f11799a;

    /* renamed from: b */
    public int f11800b;

    /* renamed from: c */
    public int f11801c;

    /* renamed from: d */
    public int f11802d = -1;

    /* renamed from: e */
    public boolean f11803e;

    public DecodedStreamBuffer(int i) {
        this.f11799a = new byte[i];
        this.f11800b = i;
    }

    /* renamed from: a */
    public void m10911a(byte[] bArr, int i, int i2) {
        this.f11802d = -1;
        int i3 = this.f11801c;
        if (i3 + i2 > this.f11800b) {
            if (f11798f.mo10793a()) {
                f11798f.mo10792a("Buffer size " + this.f11800b + " has been exceeded and the input stream will not be repeatable. Freeing buffer memory");
            }
            this.f11803e = true;
            return;
        }
        System.arraycopy(bArr, i, this.f11799a, i3, i2);
        this.f11801c += i2;
    }

    /* renamed from: b */
    public byte m10910b() {
        byte[] bArr = this.f11799a;
        int i = this.f11802d;
        this.f11802d = i + 1;
        return bArr[i];
    }

    /* renamed from: c */
    public void m10909c() {
        if (!this.f11803e) {
            this.f11802d = 0;
            return;
        }
        throw new AmazonClientException("The input stream is not repeatable since the buffer size " + this.f11800b + " has been exceeded.");
    }

    /* renamed from: a */
    public boolean m10912a() {
        int i = this.f11802d;
        return i != -1 && i < this.f11801c;
    }
}
