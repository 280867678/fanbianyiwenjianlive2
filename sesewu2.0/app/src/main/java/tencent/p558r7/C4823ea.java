package tencent.p558r7;

import java.util.ArrayList;
import java.util.List;
import tencent.p465o7.C3686b4;
import tencent.p465o7.C3851m4;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.ea */
/* loaded from: classes.dex */
public final class C4823ea {

    /* renamed from: a */
    public C3851m4 f18820a;

    /* renamed from: b */
    public List f18821b;

    /* renamed from: c */
    public List f18822c;

    /* renamed from: d */
    public long f18823d;

    /* renamed from: e */
    public final /* synthetic */ C4859ha f18824e;

    public /* synthetic */ C4823ea(C4859ha haVar) {
        this.f18824e = haVar;
    }

    /* renamed from: a */
    public final boolean m4270a(long j, C3686b4 b4Var) {
        if (this.f18822c == null) {
            this.f18822c = new ArrayList();
        }
        if (this.f18821b == null) {
            this.f18821b = new ArrayList();
        }
        if (this.f18822c.size() > 0 && ((((C3686b4) this.f18822c.get(0)).m6369v() / 1000) / 60) / 60 != ((b4Var.m6369v() / 1000) / 60) / 60) {
            return false;
        }
        long e = this.f18823d + b4Var.mo5602e();
        this.f18824e.m4219K();
        if (e >= Math.max(0, ((Integer) C4924n3.f19174i.m4056a(null)).intValue())) {
            return false;
        }
        this.f18823d = e;
        this.f18822c.add(b4Var);
        this.f18821b.add(Long.valueOf(j));
        int size = this.f18822c.size();
        this.f18824e.m4219K();
        return size < Math.max(1, ((Integer) C4924n3.f19176j.m4056a(null)).intValue());
    }
}
