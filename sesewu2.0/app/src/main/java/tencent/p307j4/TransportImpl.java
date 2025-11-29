package tencent.p307j4;

import tencent.p214g4.Encoding;
import tencent.p214g4.Transformer;
import tencent.p214g4.Transport;

/* renamed from: tencent.j4.r */
/* loaded from: classes.dex */
public final class TransportImpl<T> implements Transport<T> {

    /* renamed from: a */
    public final TransportContext f11482a;

    /* renamed from: b */
    public final String f11483b;

    /* renamed from: c */
    public final Encoding f11484c;

    /* renamed from: d */
    public final Transformer<T, byte[]> f11485d;

    /* renamed from: e */
    public final TransportInternal f11486e;

    public TransportImpl(TransportContext pVar, String str, Encoding aVar, Transformer<T, byte[]> cVar, TransportInternal sVar) {
        this.f11482a = pVar;
        this.f11483b = str;
        this.f11484c = aVar;
        this.f11485d = cVar;
        this.f11486e = sVar;
    }
}
