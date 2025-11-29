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
import java.util.Map;
import p462d.ByteString;

/* renamed from: com.opensource.svgaplayer.a.c */
/* loaded from: classes.dex */
public final class MovieEntity extends AndroidMessage<MovieEntity, C3663a> {

    /* renamed from: b */
    public final String f17034b;

    /* renamed from: c */
    public final MovieParams f17035c;

    /* renamed from: d */
    public final Map<String, ByteString> f17036d;

    /* renamed from: e */
    public final List<SpriteEntity> f17037e;

    /* renamed from: a */
    public static final ProtoAdapter<MovieEntity> f17033a = new C3664b();
    public static final Parcelable.Creator<MovieEntity> CREATOR = AndroidMessage.m10039a(f17033a);

    public MovieEntity(String str, MovieParams dVar, Map<String, ByteString> map, List<SpriteEntity> list, ByteString fVar) {
        super(f17033a, fVar);
        this.f17034b = str;
        this.f17035c = dVar;
        this.f17036d = C3004b.m10034a("images", (Map) map);
        this.f17037e = C3004b.m10035a("sprites", (List) list);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MovieEntity)) {
            return false;
        }
        MovieEntity cVar = (MovieEntity) obj;
        return m10028a().equals(cVar.m10028a()) && C3004b.m10037a(this.f17034b, cVar.f17034b) && C3004b.m10037a(this.f17035c, cVar.f17035c) && this.f17036d.equals(cVar.f17036d) && this.f17037e.equals(cVar.f17037e);
    }

    public int hashCode() {
        int i = this.f14830s;
        if (i != 0) {
            return i;
        }
        int hashCode = m10028a().hashCode() * 37;
        String str = this.f17034b;
        int i2 = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 37;
        MovieParams dVar = this.f17035c;
        if (dVar != null) {
            i2 = dVar.hashCode();
        }
        int hashCode3 = ((((hashCode2 + i2) * 37) + this.f17036d.hashCode()) * 37) + this.f17037e.hashCode();
        this.f14830s = hashCode3;
        return hashCode3;
    }

    @Override // com.p271e.p273b.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f17034b != null) {
            sb.append(", version=");
            sb.append(this.f17034b);
        }
        if (this.f17035c != null) {
            sb.append(", params=");
            sb.append(this.f17035c);
        }
        if (!this.f17036d.isEmpty()) {
            sb.append(", images=");
            sb.append(this.f17036d);
        }
        if (!this.f17037e.isEmpty()) {
            sb.append(", sprites=");
            sb.append(this.f17037e);
        }
        StringBuilder replace = sb.replace(0, 2, "MovieEntity{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: MovieEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.c$a */
    /* loaded from: classes.dex */
    public static final class C3663a extends Message.AbstractC3006a<MovieEntity, C3663a> {

        /* renamed from: a */
        public String f17038a;

        /* renamed from: b */
        public MovieParams f17039b;

        /* renamed from: c */
        public Map<String, ByteString> f17040c = C3004b.m10033b();

        /* renamed from: d */
        public List<SpriteEntity> f17041d = C3004b.m10038a();

        /* renamed from: a */
        public C3663a m6986a(String str) {
            this.f17038a = str;
            return this;
        }

        /* renamed from: a */
        public C3663a m6987a(MovieParams dVar) {
            this.f17039b = dVar;
            return this;
        }

        /* renamed from: a */
        public MovieEntity m6988a() {
            return new MovieEntity(this.f17038a, this.f17039b, this.f17040c, this.f17041d, super.m10024b());
        }
    }

    /* compiled from: MovieEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.c$b */
    /* loaded from: classes.dex */
    private static final class C3664b extends ProtoAdapter<MovieEntity> {

        /* renamed from: r */
        private final ProtoAdapter<Map<String, ByteString>> f17042r = ProtoAdapter.m10021a(ProtoAdapter.f14847p, ProtoAdapter.f14848q);

        public C3664b() {
            super(FieldEncoding.LENGTH_DELIMITED, MovieEntity.class);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(MovieEntity cVar) {
            return ProtoAdapter.f14847p.mo9966a(1, (int) cVar.f17034b) + MovieParams.f17043a.mo9966a(2, (int) cVar.f17035c) + this.f17042r.mo9966a(3, (int) cVar.f17036d) + SpriteEntity.f17160a.m10022a().mo9966a(4, (int) cVar.f17037e) + cVar.m10028a().mo187g();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, MovieEntity cVar) throws IOException {
            ProtoAdapter.f14847p.mo9963a(hVar, 1, cVar.f17034b);
            MovieParams.f17043a.mo9963a(hVar, 2, cVar.f17035c);
            this.f17042r.mo9963a(hVar, 3, cVar.f17036d);
            SpriteEntity.f17160a.m10022a().mo9963a(hVar, 4, cVar.f17037e);
            hVar.m9942a(cVar.m10028a());
        }

        /* renamed from: a */
        public MovieEntity mo6896b(ProtoReader gVar) throws IOException {
            C3663a aVar = new C3663a();
            long a = gVar.m9959a();
            while (true) {
                int b = gVar.m9956b();
                if (b != -1) {
                    switch (b) {
                        case 1:
                            aVar.m6986a(ProtoAdapter.f14847p.mo6896b(gVar));
                            break;
                        case 2:
                            aVar.m6987a(MovieParams.f17043a.mo6896b(gVar));
                            break;
                        case 3:
                            aVar.f17040c.putAll(this.f17042r.mo6896b(gVar));
                            break;
                        case 4:
                            aVar.f17041d.add(SpriteEntity.f17160a.mo6896b(gVar));
                            break;
                        default:
                            FieldEncoding c = gVar.m9954c();
                            aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                            break;
                    }
                } else {
                    gVar.m9957a(a);
                    return aVar.m6988a();
                }
            }
        }
    }
}
