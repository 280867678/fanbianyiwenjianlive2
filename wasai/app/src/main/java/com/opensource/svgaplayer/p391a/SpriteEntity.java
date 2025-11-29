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

/* renamed from: com.opensource.svgaplayer.a.f */
/* loaded from: classes.dex */
public final class SpriteEntity extends AndroidMessage<SpriteEntity, C3690a> {

    /* renamed from: b */
    public final String f17161b;

    /* renamed from: c */
    public final List<FrameEntity> f17162c;

    /* renamed from: a */
    public static final ProtoAdapter<SpriteEntity> f17160a = new C3691b();
    public static final Parcelable.Creator<SpriteEntity> CREATOR = AndroidMessage.m10039a(f17160a);

    public SpriteEntity(String str, List<FrameEntity> list, ByteString fVar) {
        super(f17160a, fVar);
        this.f17161b = str;
        this.f17162c = C3004b.m10035a("frames", (List) list);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SpriteEntity)) {
            return false;
        }
        SpriteEntity fVar = (SpriteEntity) obj;
        return m10028a().equals(fVar.m10028a()) && C3004b.m10037a(this.f17161b, fVar.f17161b) && this.f17162c.equals(fVar.f17162c);
    }

    public int hashCode() {
        int i = this.f14830s;
        if (i != 0) {
            return i;
        }
        int hashCode = m10028a().hashCode() * 37;
        String str = this.f17161b;
        int hashCode2 = ((hashCode + (str != null ? str.hashCode() : 0)) * 37) + this.f17162c.hashCode();
        this.f14830s = hashCode2;
        return hashCode2;
    }

    @Override // com.p271e.p273b.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f17161b != null) {
            sb.append(", imageKey=");
            sb.append(this.f17161b);
        }
        if (!this.f17162c.isEmpty()) {
            sb.append(", frames=");
            sb.append(this.f17162c);
        }
        StringBuilder replace = sb.replace(0, 2, "SpriteEntity{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: SpriteEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.f$a */
    /* loaded from: classes.dex */
    public static final class C3690a extends Message.AbstractC3006a<SpriteEntity, C3690a> {

        /* renamed from: a */
        public String f17163a;

        /* renamed from: b */
        public List<FrameEntity> f17164b = C3004b.m10038a();

        /* renamed from: a */
        public C3690a m6912a(String str) {
            this.f17163a = str;
            return this;
        }

        /* renamed from: a */
        public SpriteEntity m6913a() {
            return new SpriteEntity(this.f17163a, this.f17164b, super.m10024b());
        }
    }

    /* compiled from: SpriteEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.f$b */
    /* loaded from: classes.dex */
    private static final class C3691b extends ProtoAdapter<SpriteEntity> {
        public C3691b() {
            super(FieldEncoding.LENGTH_DELIMITED, SpriteEntity.class);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(SpriteEntity fVar) {
            return ProtoAdapter.f14847p.mo9966a(1, (int) fVar.f17161b) + FrameEntity.f17008a.m10022a().mo9966a(2, (int) fVar.f17162c) + fVar.m10028a().mo187g();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, SpriteEntity fVar) throws IOException {
            ProtoAdapter.f14847p.mo9963a(hVar, 1, fVar.f17161b);
            FrameEntity.f17008a.m10022a().mo9963a(hVar, 2, fVar.f17162c);
            hVar.m9942a(fVar.m10028a());
        }

        /* renamed from: a */
        public SpriteEntity mo6896b(ProtoReader gVar) throws IOException {
            C3690a aVar = new C3690a();
            long a = gVar.m9959a();
            while (true) {
                int b = gVar.m9956b();
                if (b != -1) {
                    switch (b) {
                        case 1:
                            aVar.m6912a(ProtoAdapter.f14847p.mo6896b(gVar));
                            break;
                        case 2:
                            aVar.f17164b.add(FrameEntity.f17008a.mo6896b(gVar));
                            break;
                        default:
                            FieldEncoding c = gVar.m9954c();
                            aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                            break;
                    }
                } else {
                    gVar.m9957a(a);
                    return aVar.m6913a();
                }
            }
        }
    }
}
