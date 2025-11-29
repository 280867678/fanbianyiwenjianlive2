package mtopsdk.network.domain;

import e.a.a.c.b;
import f.b.c.d;
import java.io.Serializable;

/* compiled from: NetworkStats.java */
/* loaded from: classes.dex */
public class a implements Serializable, Cloneable {
    private static final long r = -3538602124202475612L;

    /* renamed from: a  reason: collision with root package name */
    public String f12922a = "";

    /* renamed from: b  reason: collision with root package name */
    public boolean f12923b = false;

    /* renamed from: c  reason: collision with root package name */
    public int f12924c = 0;

    /* renamed from: d  reason: collision with root package name */
    public String f12925d = "";

    /* renamed from: e  reason: collision with root package name */
    public String f12926e = "";

    /* renamed from: f  reason: collision with root package name */
    public boolean f12927f = false;

    /* renamed from: g  reason: collision with root package name */
    public long f12928g = 0;

    /* renamed from: h  reason: collision with root package name */
    public long f12929h = 0;

    /* renamed from: i  reason: collision with root package name */
    public long f12930i = 0;

    /* renamed from: j  reason: collision with root package name */
    public long f12931j = 0;

    /* renamed from: k  reason: collision with root package name */
    public long f12932k = 0;
    public long l = 0;
    public long m = 0;
    public long n = 0;
    public long o = 0;
    public int p;
    public String q;

    public String a() {
        StringBuilder sb = new StringBuilder((int) b.FILTER_TYPE_DUPLICATE_MERGE);
        sb.append("oneWayTime_ANet=");
        sb.append(this.f12928g);
        sb.append(",resultCode=");
        sb.append(this.f12924c);
        sb.append(",isRequestSuccess=");
        sb.append(this.f12923b);
        sb.append(",host=");
        sb.append(this.f12925d);
        sb.append(",ip_port=");
        sb.append(this.f12926e);
        sb.append(",isSSL=");
        sb.append(this.f12927f);
        sb.append(",connType=");
        sb.append(this.f12922a);
        sb.append(",processTime=");
        sb.append(this.f12932k);
        sb.append(",firstDataTime=");
        sb.append(this.f12930i);
        sb.append(",recDataTime=");
        sb.append(this.f12931j);
        sb.append(",sendWaitTime=");
        sb.append(this.f12929h);
        sb.append(",serverRT=");
        sb.append(this.l);
        sb.append(",sendSize=");
        sb.append(this.m);
        sb.append(",recvSize=");
        sb.append(this.n);
        sb.append(",dataSpeed=");
        sb.append(this.o);
        sb.append(",retryTimes=");
        sb.append(this.p);
        return sb.toString();
    }

    public String toString() {
        if (d.a(this.q)) {
            this.q = a();
        }
        StringBuilder sb = new StringBuilder((int) b.FILTER_TYPE_DUPLICATE_MERGE);
        sb.append("NetworkStats [");
        sb.append(this.q);
        sb.append("]");
        return sb.toString();
    }
}
