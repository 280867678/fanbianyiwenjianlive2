package tencent.p525q5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p525q5.Metadata;
import tencent.p679v4.BaseRenderer;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.q5.f */
/* loaded from: classes.dex */
public final class MetadataRenderer extends BaseRenderer implements Handler.Callback {

    /* renamed from: l */
    public final MetadataDecoderFactory f17737l;

    /* renamed from: m */
    public final MetadataOutput f17738m;

    /* renamed from: n */
    public final Handler f17739n;

    /* renamed from: o */
    public final MetadataInputBuffer f17740o;

    /* renamed from: p */
    public MetadataDecoder f17741p;

    /* renamed from: q */
    public boolean f17742q;

    /* renamed from: r */
    public boolean f17743r;

    /* renamed from: s */
    public long f17744s;

    /* renamed from: t */
    public long f17745t;

    /* renamed from: u */
    public Metadata f17746u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetadataRenderer(MetadataOutput eVar, Looper looper) {
        super(5);
        Handler handler;
        MetadataDecoderFactory cVar = MetadataDecoderFactory.f17735a;
        Objects.requireNonNull(eVar);
        this.f17738m = eVar;
        if (looper == null) {
            handler = null;
        } else {
            int i = C6958m0.f26345a;
            handler = new Handler(looper, this);
        }
        this.f17739n = handler;
        this.f17737l = cVar;
        this.f17740o = new MetadataInputBuffer();
        this.f17745t = -9223372036854775807L;
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: B */
    public void mo176B() {
        this.f17746u = null;
        this.f17745t = -9223372036854775807L;
        this.f17741p = null;
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: D */
    public void mo174D(long j, boolean z) {
        this.f17746u = null;
        this.f17745t = -9223372036854775807L;
        this.f17742q = false;
        this.f17743r = false;
    }

    @Override // tencent.p679v4.BaseRenderer
    /* renamed from: H */
    public void mo2803H(Format[] y0VarArr, long j, long j2) {
        this.f17741p = this.f17737l.mo4718a(y0VarArr[0]);
    }

    /* renamed from: J */
    public final void m4716J(Metadata aVar, List<Metadata.AbstractC4477b> list) {
        int i = 0;
        while (true) {
            Metadata.AbstractC4477b[] bVarArr = aVar.f17734a;
            if (i < bVarArr.length) {
                Format m = bVarArr[i].mo3585m();
                if (m == null || !this.f17737l.mo4717c(m)) {
                    list.add(aVar.f17734a[i]);
                } else {
                    MetadataDecoder a = this.f17737l.mo4718a(m);
                    byte[] r = aVar.f17734a[i].mo3584r();
                    Objects.requireNonNull(r);
                    this.f17740o.mo375n();
                    this.f17740o.m373p(r.length);
                    ByteBuffer byteBuffer = this.f17740o.f26955c;
                    int i2 = C6958m0.f26345a;
                    byteBuffer.put(r);
                    this.f17740o.m372q();
                    Metadata a2 = a.mo4715a(this.f17740o);
                    if (a2 != null) {
                        m4716J(a2, list);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: a */
    public boolean mo1457a() {
        return this.f17743r;
    }

    @Override // tencent.p679v4.RendererCapabilities
    /* renamed from: c */
    public int mo2716c(Format y0Var) {
        if (!this.f17737l.mo4717c(y0Var)) {
            return 0;
        }
        return (y0Var.f22192O == null ? 4 : 2) | 0 | 0;
    }

    @Override // tencent.p679v4.Renderer, tencent.p679v4.RendererCapabilities
    /* renamed from: f */
    public String mo143f() {
        return "MetadataRenderer";
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: g */
    public boolean mo141g() {
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            this.f17738m.onMetadata((Metadata) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // tencent.p679v4.Renderer
    /* renamed from: l */
    public void mo2742l(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.f17742q && this.f17746u == null) {
                this.f17740o.mo375n();
                FormatHolder A = m2804A();
                int I = m2802I(A, this.f17740o, 0);
                if (I == -4) {
                    if (this.f17740o.m377l()) {
                        this.f17742q = true;
                    } else {
                        MetadataInputBuffer dVar = this.f17740o;
                        dVar.f17736i = this.f17744s;
                        dVar.m372q();
                        MetadataDecoder bVar = this.f17741p;
                        int i = C6958m0.f26345a;
                        Metadata a = bVar.mo4715a(this.f17740o);
                        if (a != null) {
                            ArrayList arrayList = new ArrayList(a.f17734a.length);
                            m4716J(a, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f17746u = new Metadata(arrayList);
                                this.f17745t = this.f17740o.f26957e;
                            }
                        }
                    }
                } else if (I == -5) {
                    Format y0Var = A.f22260b;
                    Objects.requireNonNull(y0Var);
                    this.f17744s = y0Var.f22209p;
                }
            }
            Metadata aVar = this.f17746u;
            if (aVar == null || this.f17745t > j) {
                z = false;
            } else {
                Handler handler = this.f17739n;
                if (handler != null) {
                    handler.obtainMessage(0, aVar).sendToTarget();
                } else {
                    this.f17738m.onMetadata(aVar);
                }
                this.f17746u = null;
                this.f17745t = -9223372036854775807L;
                z = true;
            }
            if (this.f17742q && this.f17746u == null) {
                this.f17743r = true;
            }
        }
    }
}
