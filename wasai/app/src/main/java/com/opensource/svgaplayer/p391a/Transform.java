package com.opensource.svgaplayer.p391a;

import android.os.Parcelable;
import com.p271e.p273b.AndroidMessage;
import com.p271e.p273b.FieldEncoding;
import com.p271e.p273b.Message;
import com.p271e.p273b.ProtoAdapter;
import com.p271e.p273b.ProtoReader;
import com.p271e.p273b.ProtoWriter;
import com.p271e.p273b.p274a.C3004b;
import java.io.IOException;
import p462d.ByteString;

/* renamed from: com.opensource.svgaplayer.a.g */
/* loaded from: classes.dex */
public final class Transform extends AndroidMessage<Transform, C3692a> {

    /* renamed from: h */
    public final Float f17172h;

    /* renamed from: i */
    public final Float f17173i;

    /* renamed from: j */
    public final Float f17174j;

    /* renamed from: k */
    public final Float f17175k;

    /* renamed from: l */
    public final Float f17176l;

    /* renamed from: m */
    public final Float f17177m;

    /* renamed from: a */
    public static final ProtoAdapter<Transform> f17165a = new C3693b();
    public static final Parcelable.Creator<Transform> CREATOR = AndroidMessage.m10039a(f17165a);

    /* renamed from: b */
    public static final Float f17166b = Float.valueOf(0.0f);

    /* renamed from: c */
    public static final Float f17167c = Float.valueOf(0.0f);

    /* renamed from: d */
    public static final Float f17168d = Float.valueOf(0.0f);

    /* renamed from: e */
    public static final Float f17169e = Float.valueOf(0.0f);

    /* renamed from: f */
    public static final Float f17170f = Float.valueOf(0.0f);

    /* renamed from: g */
    public static final Float f17171g = Float.valueOf(0.0f);

    public Transform(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, ByteString fVar) {
        super(f17165a, fVar);
        this.f17172h = f;
        this.f17173i = f2;
        this.f17174j = f3;
        this.f17175k = f4;
        this.f17176l = f5;
        this.f17177m = f6;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Transform)) {
            return false;
        }
        Transform gVar = (Transform) obj;
        return m10028a().equals(gVar.m10028a()) && C3004b.m10037a(this.f17172h, gVar.f17172h) && C3004b.m10037a(this.f17173i, gVar.f17173i) && C3004b.m10037a(this.f17174j, gVar.f17174j) && C3004b.m10037a(this.f17175k, gVar.f17175k) && C3004b.m10037a(this.f17176l, gVar.f17176l) && C3004b.m10037a(this.f17177m, gVar.f17177m);
    }

    public int hashCode() {
        int i = this.f14830s;
        if (i != 0) {
            return i;
        }
        int hashCode = m10028a().hashCode() * 37;
        Float f = this.f17172h;
        int i2 = 0;
        int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.f17173i;
        int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.f17174j;
        int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.f17175k;
        int hashCode5 = (hashCode4 + (f4 != null ? f4.hashCode() : 0)) * 37;
        Float f5 = this.f17176l;
        int hashCode6 = (hashCode5 + (f5 != null ? f5.hashCode() : 0)) * 37;
        Float f6 = this.f17177m;
        if (f6 != null) {
            i2 = f6.hashCode();
        }
        int i3 = hashCode6 + i2;
        this.f14830s = i3;
        return i3;
    }

    @Override // com.p271e.p273b.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f17172h != null) {
            sb.append(", a=");
            sb.append(this.f17172h);
        }
        if (this.f17173i != null) {
            sb.append(", b=");
            sb.append(this.f17173i);
        }
        if (this.f17174j != null) {
            sb.append(", c=");
            sb.append(this.f17174j);
        }
        if (this.f17175k != null) {
            sb.append(", d=");
            sb.append(this.f17175k);
        }
        if (this.f17176l != null) {
            sb.append(", tx=");
            sb.append(this.f17176l);
        }
        if (this.f17177m != null) {
            sb.append(", ty=");
            sb.append(this.f17177m);
        }
        StringBuilder replace = sb.replace(0, 2, "Transform{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: Transform.java */
    /* renamed from: com.opensource.svgaplayer.a.g$a */
    /* loaded from: classes.dex */
    public static final class C3692a extends Message.AbstractC3006a<Transform, C3692a> {

        /* renamed from: a */
        public Float f17178a;

        /* renamed from: b */
        public Float f17179b;

        /* renamed from: c */
        public Float f17180c;

        /* renamed from: d */
        public Float f17181d;

        /* renamed from: e */
        public Float f17182e;

        /* renamed from: f */
        public Float f17183f;

        /* renamed from: a */
        public C3692a m6907a(Float f) {
            this.f17178a = f;
            return this;
        }

        /* renamed from: b */
        public C3692a m6906b(Float f) {
            this.f17179b = f;
            return this;
        }

        /* renamed from: c */
        public C3692a m6905c(Float f) {
            this.f17180c = f;
            return this;
        }

        /* renamed from: d */
        public C3692a m6904d(Float f) {
            this.f17181d = f;
            return this;
        }

        /* renamed from: e */
        public C3692a m6903e(Float f) {
            this.f17182e = f;
            return this;
        }

        /* renamed from: f */
        public C3692a m6902f(Float f) {
            this.f17183f = f;
            return this;
        }

        /* renamed from: a */
        public Transform m6908a() {
            return new Transform(this.f17178a, this.f17179b, this.f17180c, this.f17181d, this.f17182e, this.f17183f, super.m10024b());
        }
    }

    /* compiled from: Transform.java */
    /* renamed from: com.opensource.svgaplayer.a.g$b */
    /* loaded from: classes.dex */
    private static final class C3693b extends ProtoAdapter<Transform> {
        public C3693b() {
            super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Transform gVar) {
            return ProtoAdapter.f14845n.mo9966a(1, (int) gVar.f17172h) + ProtoAdapter.f14845n.mo9966a(2, (int) gVar.f17173i) + ProtoAdapter.f14845n.mo9966a(3, (int) gVar.f17174j) + ProtoAdapter.f14845n.mo9966a(4, (int) gVar.f17175k) + ProtoAdapter.f14845n.mo9966a(5, (int) gVar.f17176l) + ProtoAdapter.f14845n.mo9966a(6, (int) gVar.f17177m) + gVar.m10028a().mo187g();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Transform gVar) throws IOException {
            ProtoAdapter.f14845n.mo9963a(hVar, 1, gVar.f17172h);
            ProtoAdapter.f14845n.mo9963a(hVar, 2, gVar.f17173i);
            ProtoAdapter.f14845n.mo9963a(hVar, 3, gVar.f17174j);
            ProtoAdapter.f14845n.mo9963a(hVar, 4, gVar.f17175k);
            ProtoAdapter.f14845n.mo9963a(hVar, 5, gVar.f17176l);
            ProtoAdapter.f14845n.mo9963a(hVar, 6, gVar.f17177m);
            hVar.m9942a(gVar.m10028a());
        }

        /* renamed from: a */
        public Transform mo6896b(ProtoReader gVar) throws IOException {
            C3692a aVar = new C3692a();
            long a = gVar.m9959a();
            while (true) {
                int b = gVar.m9956b();
                if (b != -1) {
                    switch (b) {
                        case 1:
                            aVar.m6907a(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 2:
                            aVar.m6906b(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 3:
                            aVar.m6905c(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 4:
                            aVar.m6904d(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 5:
                            aVar.m6903e(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 6:
                            aVar.m6902f(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        default:
                            FieldEncoding c = gVar.m9954c();
                            aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                            break;
                    }
                } else {
                    gVar.m9957a(a);
                    return aVar.m6908a();
                }
            }
        }
    }
}
