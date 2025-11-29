package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;

/* renamed from: e.j.a.a.r0.j0.k.e */
/* loaded from: classes.dex */
public final class EventStream {

    /* renamed from: a */
    public final EventMessage[] f15222a;

    /* renamed from: b */
    public final long[] f15223b;

    /* renamed from: c */
    public final String f15224c;

    /* renamed from: d */
    public final String f15225d;

    /* renamed from: e */
    public final long f15226e;

    public EventStream(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        this.f15224c = str;
        this.f15225d = str2;
        this.f15226e = j;
        this.f15223b = jArr;
        this.f15222a = eventMessageArr;
    }

    /* renamed from: a */
    public String m7358a() {
        return this.f15224c + "/" + this.f15225d;
    }
}
