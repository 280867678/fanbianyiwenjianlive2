package tencent.p524q4;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import tencent.p125da.ProtobufEncoder;
import tencent.p214g4.Encoding;
import tencent.p307j4.EncodedPayload;
import tencent.p307j4.EventInternal;
import tencent.p307j4.ProtoEncoderDoNotUse;
import tencent.p307j4.TransportContext;
import tencent.p338k4.AutoValue_BackendRequest;
import tencent.p338k4.BackendRegistry;
import tencent.p338k4.BackendResponse;
import tencent.p338k4.TransportBackend;
import tencent.p431n4.ClientMetrics;
import tencent.p431n4.LogEventDropped;
import tencent.p555r4.ClientHealthMetricsStore;
import tencent.p555r4.EventStore;
import tencent.p555r4.PersistedEvent;
import tencent.p586s4.SynchronizationGuard;
import tencent.p617t4.Clock;
import tencent.p676v1.C5708a;

/* renamed from: tencent.q4.t */
/* loaded from: classes.dex */
public class Uploader {

    /* renamed from: a */
    public final Context f17708a;

    /* renamed from: b */
    public final BackendRegistry f17709b;

    /* renamed from: c */
    public final EventStore f17710c;

    /* renamed from: d */
    public final WorkScheduler f17711d;

    /* renamed from: e */
    public final Executor f17712e;

    /* renamed from: f */
    public final SynchronizationGuard f17713f;

    /* renamed from: g */
    public final Clock f17714g;

    /* renamed from: h */
    public final Clock f17715h;

    /* renamed from: i */
    public final ClientHealthMetricsStore f17716i;

    public Uploader(Context context, BackendRegistry eVar, EventStore a0Var, WorkScheduler xVar, Executor executor, SynchronizationGuard bVar, Clock aVar, Clock aVar2, ClientHealthMetricsStore zVar) {
        this.f17708a = context;
        this.f17709b = eVar;
        this.f17710c = a0Var;
        this.f17711d = xVar;
        this.f17712e = executor;
        this.f17713f = bVar;
        this.f17714g = aVar;
        this.f17715h = aVar2;
        this.f17716i = zVar;
    }

    /* renamed from: a */
    public void m4723a(final TransportContext pVar, int i) {
        BackendResponse gVar;
        TransportBackend b = this.f17709b.mo7496b(pVar.mo7839b());
        final long j = 0;
        while (((Boolean) this.f17713f.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.e
            @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
            /* renamed from: S */
            public final Object mo3586S() {
                Uploader tVar = Uploader.this;
                return Boolean.valueOf(tVar.f17710c.mo4433U(pVar));
            }
        })).booleanValue()) {
            final Iterable<PersistedEvent> iterable = (Iterable) this.f17713f.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.g
                @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
                /* renamed from: S */
                public final Object mo3586S() {
                    Uploader tVar = Uploader.this;
                    return tVar.f17710c.mo4425p(pVar);
                }
            });
            if (iterable.iterator().hasNext()) {
                boolean z = false;
                if (b == null) {
                    C5708a.m2921M("Uploader", "Unknown backend for %s, deleting event batch for it...", pVar);
                    gVar = BackendResponse.m7503a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (PersistedEvent g0Var : iterable) {
                        arrayList.add(g0Var.mo4415a());
                    }
                    if (pVar.mo7838c() != null) {
                        SynchronizationGuard bVar = this.f17713f;
                        final ClientHealthMetricsStore zVar = this.f17716i;
                        Objects.requireNonNull(zVar);
                        ClientMetrics aVar = (ClientMetrics) bVar.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.o
                            @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
                            /* renamed from: S */
                            public final Object mo3586S() {
                                return ClientHealthMetricsStore.this.mo4411q();
                            }
                        });
                        EventInternal.AbstractC2585a a = EventInternal.m7858a();
                        a.mo7844e(this.f17714g.mo3412a());
                        a.mo7842g(this.f17715h.mo3412a());
                        a.mo7843f("GDT_CLIENT_METRICS");
                        Encoding aVar2 = new Encoding("proto");
                        Objects.requireNonNull(aVar);
                        ProtobufEncoder hVar = ProtoEncoderDoNotUse.f11476a;
                        Objects.requireNonNull(hVar);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            hVar.m9093a(aVar, byteArrayOutputStream);
                        } catch (IOException unused) {
                        }
                        a.mo7845d(new EncodedPayload(aVar2, byteArrayOutputStream.toByteArray()));
                        arrayList.add(b.mo7494a(a.mo7847b()));
                    }
                    gVar = b.mo7493b(new AutoValue_BackendRequest(arrayList, pVar.mo7838c(), null));
                }
                if (gVar.mo7501c() == BackendResponse.EnumC2827a.TRANSIENT_ERROR) {
                    this.f17713f.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.h
                        @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
                        /* renamed from: S */
                        public final Object mo3586S() {
                            Uploader tVar = Uploader.this;
                            Iterable<PersistedEvent> iterable2 = iterable;
                            TransportContext pVar2 = pVar;
                            long j2 = j;
                            tVar.f17710c.mo4431Y(iterable2);
                            tVar.f17710c.mo4424y(pVar2, tVar.f17714g.mo3412a() + j2);
                            return null;
                        }
                    });
                    this.f17711d.mo4721b(pVar, i + 1, true);
                    return;
                }
                this.f17713f.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.j
                    @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
                    /* renamed from: S */
                    public final Object mo3586S() {
                        Uploader tVar = Uploader.this;
                        tVar.f17710c.mo4427j(iterable);
                        return null;
                    }
                });
                if (gVar.mo7501c() == BackendResponse.EnumC2827a.OK) {
                    j = Math.max(j, gVar.mo7502b());
                    if (pVar.mo7838c() != null) {
                        z = true;
                    }
                    if (z) {
                        this.f17713f.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.l
                            @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
                            /* renamed from: S */
                            public final Object mo3586S() {
                                Uploader.this.f17716i.mo4412Q();
                                return null;
                            }
                        });
                    }
                } else if (gVar.mo7501c() == BackendResponse.EnumC2827a.INVALID_PAYLOAD) {
                    final HashMap hashMap = new HashMap();
                    for (PersistedEvent g0Var2 : iterable) {
                        String h = g0Var2.mo4415a().mo7851h();
                        if (!hashMap.containsKey(h)) {
                            hashMap.put(h, 1);
                        } else {
                            hashMap.put(h, Integer.valueOf(((Integer) hashMap.get(h)).intValue() + 1));
                        }
                    }
                    this.f17713f.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.f
                        @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
                        /* renamed from: S */
                        public final Object mo3586S() {
                            Uploader tVar = Uploader.this;
                            Map map = hashMap;
                            Objects.requireNonNull(tVar);
                            for (Map.Entry entry : map.entrySet()) {
                                tVar.f17716i.mo4410s(((Integer) entry.getValue()).intValue(), LogEventDropped.EnumC3387a.INVALID_PAYLOD, (String) entry.getKey());
                            }
                            return null;
                        }
                    });
                }
            } else {
                return;
            }
        }
        this.f17713f.mo3587b(new SynchronizationGuard.AbstractC5255a() { // from class: tencent.q4.i
            @Override // tencent.p586s4.SynchronizationGuard.AbstractC5255a
            /* renamed from: S */
            public final Object mo3586S() {
                Uploader tVar = Uploader.this;
                tVar.f17710c.mo4424y(pVar, tVar.f17714g.mo3412a() + j);
                return null;
            }
        });
    }
}
