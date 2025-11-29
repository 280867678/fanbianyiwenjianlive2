package tencent.p121d6;

import tencent.p583s1.outline;
import tencent.p587s5.EventMessage;

/* renamed from: tencent.d6.e */
/* loaded from: classes.dex */
public final class EventStream {

    /* renamed from: a */
    public final EventMessage[] f7348a;

    /* renamed from: b */
    public final long[] f7349b;

    /* renamed from: c */
    public final String f7350c;

    /* renamed from: d */
    public final String f7351d;

    public EventStream(String str, String str2, long j, long[] jArr, EventMessage[] aVarArr) {
        this.f7350c = str;
        this.f7351d = str2;
        this.f7349b = jArr;
        this.f7348a = aVarArr;
    }

    /* renamed from: a */
    public String m9179a() {
        String str = this.f7350c;
        String str2 = this.f7351d;
        return outline.m3603s(outline.m3657I(str2, outline.m3657I(str, 1)), str, "/", str2);
    }
}
