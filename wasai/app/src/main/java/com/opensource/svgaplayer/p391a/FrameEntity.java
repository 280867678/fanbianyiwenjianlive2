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
import java.util.List;
import p462d.ByteString;

/* renamed from: com.opensource.svgaplayer.a.a */
/* loaded from: classes.dex */
public final class FrameEntity extends AndroidMessage<FrameEntity, C3659a> {

    /* renamed from: c */
    public final Float f17010c;

    /* renamed from: d */
    public final Layout f17011d;

    /* renamed from: e */
    public final Transform f17012e;

    /* renamed from: f */
    public final String f17013f;

    /* renamed from: g */
    public final List<ShapeEntity> f17014g;

    /* renamed from: a */
    public static final ProtoAdapter<FrameEntity> f17008a = new C3660b();
    public static final Parcelable.Creator<FrameEntity> CREATOR = AndroidMessage.m10039a(f17008a);

    /* renamed from: b */
    public static final Float f17009b = Float.valueOf(0.0f);

    public FrameEntity(Float f, Layout bVar, Transform gVar, String str, List<ShapeEntity> list, ByteString fVar) {
        super(f17008a, fVar);
        this.f17010c = f;
        this.f17011d = bVar;
        this.f17012e = gVar;
        this.f17013f = str;
        this.f17014g = C3004b.m10035a("shapes", (List) list);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FrameEntity)) {
            return false;
        }
        FrameEntity aVar = (FrameEntity) obj;
        return m10028a().equals(aVar.m10028a()) && C3004b.m10037a(this.f17010c, aVar.f17010c) && C3004b.m10037a(this.f17011d, aVar.f17011d) && C3004b.m10037a(this.f17012e, aVar.f17012e) && C3004b.m10037a(this.f17013f, aVar.f17013f) && this.f17014g.equals(aVar.f17014g);
    }

    public int hashCode() {
        int i = this.f14830s;
        if (i != 0) {
            return i;
        }
        int hashCode = m10028a().hashCode() * 37;
        Float f = this.f17010c;
        int i2 = 0;
        int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
        Layout bVar = this.f17011d;
        int hashCode3 = (hashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 37;
        Transform gVar = this.f17012e;
        int hashCode4 = (hashCode3 + (gVar != null ? gVar.hashCode() : 0)) * 37;
        String str = this.f17013f;
        if (str != null) {
            i2 = str.hashCode();
        }
        int hashCode5 = ((hashCode4 + i2) * 37) + this.f17014g.hashCode();
        this.f14830s = hashCode5;
        return hashCode5;
    }

    @Override // com.p271e.p273b.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f17010c != null) {
            sb.append(", alpha=");
            sb.append(this.f17010c);
        }
        if (this.f17011d != null) {
            sb.append(", layout=");
            sb.append(this.f17011d);
        }
        if (this.f17012e != null) {
            sb.append(", transform=");
            sb.append(this.f17012e);
        }
        if (this.f17013f != null) {
            sb.append(", clipPath=");
            sb.append(this.f17013f);
        }
        if (!this.f17014g.isEmpty()) {
            sb.append(", shapes=");
            sb.append(this.f17014g);
        }
        StringBuilder replace = sb.replace(0, 2, "FrameEntity{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: FrameEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.a$a */
    /* loaded from: classes.dex */
    public static final class C3659a extends Message.AbstractC3006a<FrameEntity, C3659a> {

        /* renamed from: a */
        public Float f17015a;

        /* renamed from: b */
        public Layout f17016b;

        /* renamed from: c */
        public Transform f17017c;

        /* renamed from: d */
        public String f17018d;

        /* renamed from: e */
        public List<ShapeEntity> f17019e = C3004b.m10038a();

        /* renamed from: a */
        public C3659a m7001a(Float f) {
            this.f17015a = f;
            return this;
        }

        /* renamed from: a */
        public C3659a m7003a(Layout bVar) {
            this.f17016b = bVar;
            return this;
        }

        /* renamed from: a */
        public C3659a m7002a(Transform gVar) {
            this.f17017c = gVar;
            return this;
        }

        /* renamed from: a */
        public C3659a m7000a(String str) {
            this.f17018d = str;
            return this;
        }

        /* renamed from: a */
        public FrameEntity m7004a() {
            return new FrameEntity(this.f17015a, this.f17016b, this.f17017c, this.f17018d, this.f17019e, super.m10024b());
        }
    }

    /* compiled from: FrameEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.a$b */
    /* loaded from: classes.dex */
    private static final class C3660b extends ProtoAdapter<FrameEntity> {
        public C3660b() {
            super(FieldEncoding.LENGTH_DELIMITED, FrameEntity.class);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(FrameEntity aVar) {
            return ProtoAdapter.f14845n.mo9966a(1, (int) aVar.f17010c) + Layout.f17020a.mo9966a(2, (int) aVar.f17011d) + Transform.f17165a.mo9966a(3, (int) aVar.f17012e) + ProtoAdapter.f14847p.mo9966a(4, (int) aVar.f17013f) + ShapeEntity.f17056a.m10022a().mo9966a(5, (int) aVar.f17014g) + aVar.m10028a().mo187g();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, FrameEntity aVar) throws IOException {
            ProtoAdapter.f14845n.mo9963a(hVar, 1, aVar.f17010c);
            Layout.f17020a.mo9963a(hVar, 2, aVar.f17011d);
            Transform.f17165a.mo9963a(hVar, 3, aVar.f17012e);
            ProtoAdapter.f14847p.mo9963a(hVar, 4, aVar.f17013f);
            ShapeEntity.f17056a.m10022a().mo9963a(hVar, 5, aVar.f17014g);
            hVar.m9942a(aVar.m10028a());
        }

        /* renamed from: a */
        public FrameEntity mo6896b(ProtoReader gVar) throws IOException {
            C3659a aVar = new C3659a();
            long a = gVar.m9959a();
            while (true) {
                int b = gVar.m9956b();
                if (b != -1) {
                    switch (b) {
                        case 1:
                            aVar.m7001a(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 2:
                            aVar.m7003a(Layout.f17020a.mo6896b(gVar));
                            break;
                        case 3:
                            aVar.m7002a(Transform.f17165a.mo6896b(gVar));
                            break;
                        case 4:
                            aVar.m7000a(ProtoAdapter.f14847p.mo6896b(gVar));
                            break;
                        case 5:
                            aVar.f17019e.add(ShapeEntity.f17056a.mo6896b(gVar));
                            break;
                        default:
                            FieldEncoding c = gVar.m9954c();
                            aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                            break;
                    }
                } else {
                    gVar.m9957a(a);
                    return aVar.m7004a();
                }
            }
        }
    }
}
