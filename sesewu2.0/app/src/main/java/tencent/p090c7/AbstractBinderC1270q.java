package tencent.p090c7;

import java.lang.ref.WeakReference;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.q */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1270q extends AbstractBinderC1268o {

    /* renamed from: d */
    public static final WeakReference<byte[]> f6616d = new WeakReference<>(null);

    /* renamed from: c */
    public WeakReference<byte[]> f6617c = f6616d;

    public AbstractBinderC1270q(byte[] bArr) {
        super(bArr);
    }

    @Override // tencent.p090c7.AbstractBinderC1268o
    /* renamed from: C */
    public final byte[] mo9492C() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.f6617c.get();
            if (bArr == null) {
                bArr = mo9491D();
                this.f6617c = new WeakReference<>(bArr);
            }
        }
        return bArr;
    }

    /* renamed from: D */
    public abstract byte[] mo9491D();
}
