package tencent.p712w6;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.w6.p */
/* loaded from: classes.dex */
public final class DefaultDataSource implements AbstractC6127k {

    /* renamed from: a */
    public final Context f23527a;

    /* renamed from: b */
    public final List<TransferListener> f23528b = new ArrayList();

    /* renamed from: c */
    public final AbstractC6127k f23529c;

    /* renamed from: d */
    public AbstractC6127k f23530d;

    /* renamed from: e */
    public AbstractC6127k f23531e;

    /* renamed from: f */
    public AbstractC6127k f23532f;

    /* renamed from: g */
    public AbstractC6127k f23533g;

    /* renamed from: h */
    public AbstractC6127k f23534h;

    /* renamed from: i */
    public AbstractC6127k f23535i;

    /* renamed from: j */
    public AbstractC6127k f23536j;

    /* renamed from: k */
    public AbstractC6127k f23537k;

    public DefaultDataSource(Context context, AbstractC6127k kVar) {
        this.f23527a = context.getApplicationContext();
        Objects.requireNonNull(kVar);
        this.f23529c = kVar;
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        boolean z = true;
        C5817h0.m2426r(this.f23537k == null);
        String scheme = mVar.f23474a.getScheme();
        Uri uri = mVar.f23474a;
        int i = C6958m0.f26345a;
        String scheme2 = uri.getScheme();
        if (!TextUtils.isEmpty(scheme2) && !"file".equals(scheme2)) {
            z = false;
        }
        if (z) {
            String path = mVar.f23474a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f23530d == null) {
                    FileDataSource tVar = new FileDataSource();
                    this.f23530d = tVar;
                    m1861l(tVar);
                }
                this.f23537k = this.f23530d;
            } else {
                if (this.f23531e == null) {
                    AssetDataSource dVar = new AssetDataSource(this.f23527a);
                    this.f23531e = dVar;
                    m1861l(dVar);
                }
                this.f23537k = this.f23531e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f23531e == null) {
                AssetDataSource dVar2 = new AssetDataSource(this.f23527a);
                this.f23531e = dVar2;
                m1861l(dVar2);
            }
            this.f23537k = this.f23531e;
        } else if ("content".equals(scheme)) {
            if (this.f23532f == null) {
                ContentDataSource gVar = new ContentDataSource(this.f23527a);
                this.f23532f = gVar;
                m1861l(gVar);
            }
            this.f23537k = this.f23532f;
        } else if ("rtmp".equals(scheme)) {
            if (this.f23533g == null) {
                try {
                    AbstractC6127k kVar = (AbstractC6127k) Class.forName("tencent.c5.a").getConstructor(new Class[0]).newInstance(new Object[0]);
                    this.f23533g = kVar;
                    m1861l(kVar);
                } catch (ClassNotFoundException unused) {
                    Log.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating RTMP extension", e);
                }
                if (this.f23533g == null) {
                    this.f23533g = this.f23529c;
                }
            }
            this.f23537k = this.f23533g;
        } else if ("udp".equals(scheme)) {
            if (this.f23534h == null) {
                UdpDataSource e0Var = new UdpDataSource();
                this.f23534h = e0Var;
                m1861l(e0Var);
            }
            this.f23537k = this.f23534h;
        } else if ("data".equals(scheme)) {
            if (this.f23535i == null) {
                DataSchemeDataSource iVar = new DataSchemeDataSource();
                this.f23535i = iVar;
                m1861l(iVar);
            }
            this.f23537k = this.f23535i;
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            if (this.f23536j == null) {
                RawResourceDataSource a0Var = new RawResourceDataSource(this.f23527a);
                this.f23536j = a0Var;
                m1861l(a0Var);
            }
            this.f23537k = this.f23536j;
        } else {
            this.f23537k = this.f23529c;
        }
        return this.f23537k.mo226a(mVar);
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        AbstractC6127k kVar = this.f23537k;
        Objects.requireNonNull(kVar);
        return kVar.mo225c(bArr, i, i2);
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        AbstractC6127k kVar = this.f23537k;
        if (kVar != null) {
            try {
                kVar.close();
            } finally {
                this.f23537k = null;
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        AbstractC6127k kVar = this.f23537k;
        return kVar == null ? Collections.emptyMap() : kVar.mo224i();
    }

    /* renamed from: l */
    public final void m1861l(AbstractC6127k kVar) {
        for (int i = 0; i < this.f23528b.size(); i++) {
            kVar.mo223m(this.f23528b.get(i));
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: m */
    public void mo223m(TransferListener d0Var) {
        Objects.requireNonNull(d0Var);
        this.f23529c.mo223m(d0Var);
        this.f23528b.add(d0Var);
        AbstractC6127k kVar = this.f23530d;
        if (kVar != null) {
            kVar.mo223m(d0Var);
        }
        AbstractC6127k kVar2 = this.f23531e;
        if (kVar2 != null) {
            kVar2.mo223m(d0Var);
        }
        AbstractC6127k kVar3 = this.f23532f;
        if (kVar3 != null) {
            kVar3.mo223m(d0Var);
        }
        AbstractC6127k kVar4 = this.f23533g;
        if (kVar4 != null) {
            kVar4.mo223m(d0Var);
        }
        AbstractC6127k kVar5 = this.f23534h;
        if (kVar5 != null) {
            kVar5.mo223m(d0Var);
        }
        AbstractC6127k kVar6 = this.f23535i;
        if (kVar6 != null) {
            kVar6.mo223m(d0Var);
        }
        AbstractC6127k kVar7 = this.f23536j;
        if (kVar7 != null) {
            kVar7.mo223m(d0Var);
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        AbstractC6127k kVar = this.f23537k;
        if (kVar == null) {
            return null;
        }
        return kVar.mo222n();
    }
}
