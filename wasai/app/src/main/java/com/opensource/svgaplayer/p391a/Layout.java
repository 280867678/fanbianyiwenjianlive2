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

/* renamed from: com.opensource.svgaplayer.a.b */
/* loaded from: classes.dex */
public final class Layout extends AndroidMessage<Layout, C3661a> {

    /* renamed from: f */
    public final Float f17025f;

    /* renamed from: g */
    public final Float f17026g;

    /* renamed from: h */
    public final Float f17027h;

    /* renamed from: i */
    public final Float f17028i;

    /* renamed from: a */
    public static final ProtoAdapter<Layout> f17020a = new C3662b();
    public static final Parcelable.Creator<Layout> CREATOR = AndroidMessage.m10039a(f17020a);

    /* renamed from: b */
    public static final Float f17021b = Float.valueOf(0.0f);

    /* renamed from: c */
    public static final Float f17022c = Float.valueOf(0.0f);

    /* renamed from: d */
    public static final Float f17023d = Float.valueOf(0.0f);

    /* renamed from: e */
    public static final Float f17024e = Float.valueOf(0.0f);

    public Layout(Float f, Float f2, Float f3, Float f4, ByteString fVar) {
        super(f17020a, fVar);
        this.f17025f = f;
        this.f17026g = f2;
        this.f17027h = f3;
        this.f17028i = f4;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Layout)) {
            return false;
        }
        Layout bVar = (Layout) obj;
        return m10028a().equals(bVar.m10028a()) && C3004b.m10037a(this.f17025f, bVar.f17025f) && C3004b.m10037a(this.f17026g, bVar.f17026g) && C3004b.m10037a(this.f17027h, bVar.f17027h) && C3004b.m10037a(this.f17028i, bVar.f17028i);
    }

    public int hashCode() {
        int i = this.f14830s;
        if (i != 0) {
            return i;
        }
        int hashCode = m10028a().hashCode() * 37;
        Float f = this.f17025f;
        int i2 = 0;
        int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.f17026g;
        int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.f17027h;
        int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.f17028i;
        if (f4 != null) {
            i2 = f4.hashCode();
        }
        int i3 = hashCode4 + i2;
        this.f14830s = i3;
        return i3;
    }

    @Override // com.p271e.p273b.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f17025f != null) {
            sb.append(", x=");
            sb.append(this.f17025f);
        }
        if (this.f17026g != null) {
            sb.append(", y=");
            sb.append(this.f17026g);
        }
        if (this.f17027h != null) {
            sb.append(", width=");
            sb.append(this.f17027h);
        }
        if (this.f17028i != null) {
            sb.append(", height=");
            sb.append(this.f17028i);
        }
        StringBuilder replace = sb.replace(0, 2, "Layout{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: Layout.java */
    /* renamed from: com.opensource.svgaplayer.a.b$a */
    /* loaded from: classes.dex */
    public static final class C3661a extends Message.AbstractC3006a<Layout, C3661a> {

        /* renamed from: a */
        public Float f17029a;

        /* renamed from: b */
        public Float f17030b;

        /* renamed from: c */
        public Float f17031c;

        /* renamed from: d */
        public Float f17032d;

        /* renamed from: a */
        public C3661a m6995a(Float f) {
            this.f17029a = f;
            return this;
        }

        /* renamed from: b */
        public C3661a m6994b(Float f) {
            this.f17030b = f;
            return this;
        }

        /* renamed from: c */
        public C3661a m6993c(Float f) {
            this.f17031c = f;
            return this;
        }

        /* renamed from: d */
        public C3661a m6992d(Float f) {
            this.f17032d = f;
            return this;
        }

        /* renamed from: a */
        public Layout m6996a() {
            return new Layout(this.f17029a, this.f17030b, this.f17031c, this.f17032d, super.m10024b());
        }
    }

    /* compiled from: Layout.java */
    /* renamed from: com.opensource.svgaplayer.a.b$b */
    /* loaded from: classes.dex */
    private static final class C3662b extends ProtoAdapter<Layout> {
        public C3662b() {
            super(FieldEncoding.LENGTH_DELIMITED, Layout.class);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Layout bVar) {
            return ProtoAdapter.f14845n.mo9966a(1, (int) bVar.f17025f) + ProtoAdapter.f14845n.mo9966a(2, (int) bVar.f17026g) + ProtoAdapter.f14845n.mo9966a(3, (int) bVar.f17027h) + ProtoAdapter.f14845n.mo9966a(4, (int) bVar.f17028i) + bVar.m10028a().mo187g();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Layout bVar) throws IOException {
            ProtoAdapter.f14845n.mo9963a(hVar, 1, bVar.f17025f);
            ProtoAdapter.f14845n.mo9963a(hVar, 2, bVar.f17026g);
            ProtoAdapter.f14845n.mo9963a(hVar, 3, bVar.f17027h);
            ProtoAdapter.f14845n.mo9963a(hVar, 4, bVar.f17028i);
            hVar.m9942a(bVar.m10028a());
        }

        /* renamed from: a */
        public Layout mo6896b(ProtoReader gVar) throws IOException {
            C3661a aVar = new C3661a();
            long a = gVar.m9959a();
            while (true) {
                int b = gVar.m9956b();
                if (b != -1) {
                    switch (b) {
                        case 1:
                            aVar.m6995a(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 2:
                            aVar.m6994b(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 3:
                            aVar.m6993c(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 4:
                            aVar.m6992d(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        default:
                            FieldEncoding c = gVar.m9954c();
                            aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                            break;
                    }
                } else {
                    gVar.m9957a(a);
                    return aVar.m6996a();
                }
            }
        }
    }
}
