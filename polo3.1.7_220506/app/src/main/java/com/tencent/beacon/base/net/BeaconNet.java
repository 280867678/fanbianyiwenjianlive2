package com.tencent.beacon.base.net;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.tencent.beacon.base.net.adapter.HttpAdapter;
import com.tencent.beacon.base.net.adapter.NetAdapter;
import com.tencent.beacon.base.net.adapter.SocketAdapter;
import com.tencent.beacon.base.net.p031a.Callback;
import com.tencent.beacon.base.net.p031a.HttpCall;
import com.tencent.beacon.base.net.p031a.HttpRequestEntity;
import com.tencent.beacon.base.net.p031a.JceCall;
import com.tencent.beacon.base.net.p031a.JceRequestEntity;
import com.tencent.beacon.base.net.p032b.ByteConverterFactory;
import com.tencent.beacon.base.net.p032b.ByteV2ConverterFactory;
import com.tencent.beacon.base.net.p033c.NetworkStateReceiver;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p028e.ELog;
import java.io.Closeable;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.tencent.beacon.base.net.d */
/* loaded from: classes2.dex */
public final class BeaconNet implements NetQualityMonitor, NetworkStateReceiver.AbstractC3291a, Closeable {

    /* renamed from: a */
    public static volatile BeaconNet f9967a;

    /* renamed from: b */
    public NetAdapter f9968b;

    /* renamed from: d */
    public ByteConverterFactory f9970d;

    /* renamed from: e */
    public ByteV2ConverterFactory f9971e;

    /* renamed from: f */
    public Context f9972f;

    /* renamed from: g */
    public NetAdapter f9973g;

    /* renamed from: j */
    public NetAdapter f9976j;

    /* renamed from: c */
    public final List<NetAdapter> f9969c = new LinkedList();

    /* renamed from: h */
    public final AtomicBoolean f9974h = new AtomicBoolean(false);

    /* renamed from: i */
    public final AtomicInteger f9975i = new AtomicInteger();

    /* compiled from: BeaconNet.java */
    /* renamed from: com.tencent.beacon.base.net.d$a */
    /* loaded from: classes2.dex */
    public class C3292a implements Callback<byte[]> {

        /* renamed from: b */
        public final /* synthetic */ JceRequestEntity f9977b;

        /* renamed from: c */
        public final /* synthetic */ boolean f9978c;

        /* renamed from: d */
        public final /* synthetic */ Callback f9979d;

        public C3292a(JceRequestEntity kVar, boolean z, Callback bVar) {
            this.f9977b = kVar;
            this.f9978c = z;
            this.f9979d = bVar;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo983a(byte[] bArr) {
            if (bArr == null || bArr.length <= 0) {
                mo985a(new NetFailure(this.f9977b.m12848g().name(), this.f9978c ? "402" : "452", 200, "raw response == null", null));
                return;
            }
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("jceRequest: ");
                sb.append(this.f9977b.m12848g());
                sb.append(" request success!");
                ELog.m12910a("[BeaconNet]", sb.toString(), new Object[0]);
                this.f9979d.mo983a((Callback) bArr);
                BeaconNet.this.m12755f();
            } catch (Exception e) {
                mo985a(new NetFailure(this.f9977b.m12848g().name(), this.f9978c ? "403" : "453", 200, e.getMessage(), e));
            }
        }

        @Override // com.tencent.beacon.base.net.p031a.Callback
        /* renamed from: a */
        public void mo985a(NetFailure eVar) {
            ELog.m12910a("[BeaconNet]", "jceRequest: " + eVar.toString(), new Object[0]);
            BeaconNet.this.m12760a(eVar);
            this.f9979d.mo985a(eVar);
            BeaconNet.this.m12755f();
        }
    }

    /* compiled from: BeaconNet.java */
    /* renamed from: com.tencent.beacon.base.net.d$b */
    /* loaded from: classes2.dex */
    public class C3293b implements Callback<BResponse> {

        /* renamed from: b */
        public final /* synthetic */ HttpRequestEntity f9981b;

        /* renamed from: c */
        public final /* synthetic */ Callback f9982c;

        public C3293b(HttpRequestEntity fVar, Callback bVar) {
            this.f9981b = fVar;
            this.f9982c = bVar;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo983a(BResponse aVar) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("httpRequest: ");
                sb.append(this.f9981b.m12866h());
                sb.append(" request success!");
                ELog.m12910a("[BeaconNet]", sb.toString(), new Object[0]);
                this.f9982c.mo983a((Callback) aVar);
                BeaconNet.this.m12755f();
            } catch (Exception e) {
                mo985a(new NetFailure(this.f9981b.m12866h(), "453", 200, e.getMessage(), e));
            }
        }

        @Override // com.tencent.beacon.base.net.p031a.Callback
        /* renamed from: a */
        public void mo985a(NetFailure eVar) {
            ELog.m12910a("[BeaconNet]", "httpRequest: " + eVar.toString(), new Object[0]);
            BeaconNet.this.m12760a(eVar);
            this.f9982c.mo985a(eVar);
            BeaconNet.this.m12755f();
        }
    }

    /* renamed from: c */
    public static synchronized BeaconNet m12758c() {
        BeaconNet dVar;
        synchronized (BeaconNet.class) {
            if (f9967a == null) {
                f9967a = new BeaconNet();
            }
            dVar = f9967a;
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m12755f() {
        ELog.m12910a("[BeaconNet]", "current net connected num: %d", Integer.valueOf(this.f9975i.decrementAndGet()));
    }

    /* renamed from: g */
    private void m12754g() {
        ELog.m12910a("[BeaconNet]", "current net connected num: %d", Integer.valueOf(this.f9975i.incrementAndGet()));
    }

    /* renamed from: b */
    public void m12759b(NetAdapter cVar) {
        this.f9968b = cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f9974h.set(true);
        ELog.m12910a("[BeaconNet]", "network can't use. close BeaconNet.", new Object[0]);
    }

    /* renamed from: d */
    public boolean m12757d() {
        return this.f9975i.get() >= 5;
    }

    /* renamed from: e */
    public void m12756e() {
        this.f9974h.set(false);
    }

    /* renamed from: a */
    public void m12767a(Context context, NetAdapter cVar) {
        this.f9972f = context;
        if (cVar == null) {
            cVar = new HttpAdapter();
        }
        this.f9973g = SocketAdapter.m12829a();
        this.f9976j = cVar;
        this.f9969c.add(this.f9973g);
        this.f9969c.add(cVar);
        this.f9970d = ByteConverterFactory.m12821a();
        this.f9971e = ByteV2ConverterFactory.m12812a();
        NetworkStateReceiver.m12770a(context, this);
    }

    @Override // com.tencent.beacon.base.net.p033c.NetworkStateReceiver.AbstractC3291a
    /* renamed from: b */
    public void mo12524b() {
        this.f9974h.set(true);
        ELog.m12910a("[BeaconNet]", "network can't use. close BeaconNet.", new Object[0]);
    }

    /* renamed from: a */
    public void m12763a(JceRequestEntity kVar, Callback<byte[]> bVar) {
        boolean z = false;
        if (this.f9974h.get()) {
            bVar.mo985a(new NetFailure(kVar.m12848g().name(), null, 0, "BeaconNet close."));
            return;
        }
        NetAdapter a = m12762a(this.f9968b);
        if (a == this.f9973g) {
            z = true;
        }
        m12754g();
        if (kVar.m12848g() == RequestType.EVENT) {
            a = this.f9973g;
        }
        a.mo12826a(kVar, new C3292a(kVar, z, bVar));
    }

    /* renamed from: a */
    public void m12765a(HttpRequestEntity fVar, Callback<BResponse> bVar) {
        if (this.f9974h.get()) {
            bVar.mo985a(new NetFailure(fVar.m12866h(), null, 0, "BeaconNet close."));
            return;
        }
        m12754g();
        this.f9976j.mo12827a(fVar, new C3293b(fVar, bVar));
    }

    /* renamed from: a */
    public JceCall m12764a(JceRequestEntity kVar) {
        return new JceCall(kVar);
    }

    /* renamed from: a */
    public HttpCall m12766a(HttpRequestEntity fVar) {
        return new HttpCall(fVar);
    }

    @NonNull
    /* renamed from: a */
    public NetAdapter m12762a(@Nullable NetAdapter cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("skip adapter: ");
        sb.append(cVar == null ? "" : cVar.getClass().getSimpleName());
        ELog.m12910a("[BeaconNet]", sb.toString(), new Object[0]);
        int indexOf = this.f9969c.indexOf(cVar) + 1;
        if (indexOf >= this.f9969c.size()) {
            indexOf = 0;
        }
        return this.f9969c.get(indexOf);
    }

    /* renamed from: a */
    public void m12760a(@NonNull NetFailure eVar) {
        if (!eVar.f9984a.equals("atta") && !TextUtils.isEmpty(eVar.f9985b)) {
            AttaReport.m13056b().m13059a(eVar.f9985b, eVar.toString(), eVar.f9988e);
        }
    }

    @Override // com.tencent.beacon.base.net.p033c.NetworkStateReceiver.AbstractC3291a
    /* renamed from: a */
    public void mo12529a() {
        this.f9974h.set(false);
        ELog.m12910a("[BeaconNet]", "network recovery. open BeaconNet.", new Object[0]);
    }
}
