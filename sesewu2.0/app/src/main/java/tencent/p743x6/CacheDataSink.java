package tencent.p743x6;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import tencent.p681v6.C5817h0;
import tencent.p712w6.DataSink;
import tencent.p712w6.DataSpec;
import tencent.p743x6.AbstractC6734c;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ReusableBufferedOutputStream;

/* renamed from: tencent.x6.d */
/* loaded from: classes.dex */
public final class CacheDataSink implements DataSink {

    /* renamed from: a */
    public final AbstractC6734c f25224a;

    /* renamed from: b */
    public final long f25225b;

    /* renamed from: c */
    public final int f25226c;

    /* renamed from: d */
    public DataSpec f25227d;

    /* renamed from: e */
    public long f25228e;

    /* renamed from: f */
    public File f25229f;

    /* renamed from: g */
    public OutputStream f25230g;

    /* renamed from: h */
    public long f25231h;

    /* renamed from: i */
    public long f25232i;

    /* renamed from: j */
    public ReusableBufferedOutputStream f25233j;

    /* compiled from: CacheDataSink.java */
    /* renamed from: tencent.x6.d$a */
    /* loaded from: classes.dex */
    public static final class C6737a extends AbstractC6734c.C6735a {
        public C6737a(IOException iOException) {
            super(iOException);
        }
    }

    public CacheDataSink(AbstractC6734c cVar, long j, int i) {
        C5817h0.m2424s(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        if (i2 != 0 && j < 2097152) {
            Log.w("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f25224a = cVar;
        this.f25225b = i2 == 0 ? RecyclerView.FOREVER_NS : j;
        this.f25226c = i;
    }

    @Override // tencent.p712w6.DataSink
    /* renamed from: a */
    public void mo1347a(DataSpec mVar) {
        Objects.requireNonNull(mVar.f23481h);
        if (mVar.f23480g != -1 || !mVar.m1882c(2)) {
            this.f25227d = mVar;
            this.f25228e = mVar.m1882c(4) ? this.f25225b : RecyclerView.FOREVER_NS;
            this.f25232i = 0L;
            try {
                m1345c(mVar);
            } catch (IOException e) {
                throw new C6737a(e);
            }
        } else {
            this.f25227d = null;
        }
    }

    /* renamed from: b */
    public final void m1346b() {
        OutputStream outputStream = this.f25230g;
        if (outputStream != null) {
            try {
                outputStream.flush();
                OutputStream outputStream2 = this.f25230g;
                int i = C6958m0.f26345a;
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (IOException unused) {
                    }
                }
                this.f25230g = null;
                File file = this.f25229f;
                this.f25229f = null;
                this.f25224a.mo1298b(file, this.f25231h);
            } catch (Throwable th) {
                OutputStream outputStream3 = this.f25230g;
                int i2 = C6958m0.f26345a;
                if (outputStream3 != null) {
                    try {
                        outputStream3.close();
                    } catch (IOException unused2) {
                    }
                }
                this.f25230g = null;
                File file2 = this.f25229f;
                this.f25229f = null;
                file2.delete();
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final void m1345c(DataSpec mVar) {
        long j = mVar.f23480g;
        long j2 = -1;
        if (j != -1) {
            j2 = Math.min(j - this.f25232i, this.f25228e);
        }
        AbstractC6734c cVar = this.f25224a;
        String str = mVar.f23481h;
        int i = C6958m0.f26345a;
        this.f25229f = cVar.mo1299a(str, mVar.f23479f + this.f25232i, j2);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f25229f);
        if (this.f25226c > 0) {
            ReusableBufferedOutputStream e0Var = this.f25233j;
            if (e0Var == null) {
                this.f25233j = new ReusableBufferedOutputStream(fileOutputStream, this.f25226c);
            } else {
                e0Var.m693b(fileOutputStream);
            }
            this.f25230g = this.f25233j;
        } else {
            this.f25230g = fileOutputStream;
        }
        this.f25231h = 0L;
    }

    @Override // tencent.p712w6.DataSink
    public void close() {
        if (this.f25227d != null) {
            try {
                m1346b();
            } catch (IOException e) {
                throw new C6737a(e);
            }
        }
    }

    @Override // tencent.p712w6.DataSink
    public void write(byte[] bArr, int i, int i2) {
        DataSpec mVar = this.f25227d;
        if (mVar != null) {
            int i3 = 0;
            while (i3 < i2) {
                try {
                    if (this.f25231h == this.f25228e) {
                        m1346b();
                        m1345c(mVar);
                    }
                    int min = (int) Math.min(i2 - i3, this.f25228e - this.f25231h);
                    OutputStream outputStream = this.f25230g;
                    int i4 = C6958m0.f26345a;
                    outputStream.write(bArr, i + i3, min);
                    i3 += min;
                    long j = min;
                    this.f25231h += j;
                    this.f25232i += j;
                } catch (IOException e) {
                    throw new C6737a(e);
                }
            }
        }
    }
}
