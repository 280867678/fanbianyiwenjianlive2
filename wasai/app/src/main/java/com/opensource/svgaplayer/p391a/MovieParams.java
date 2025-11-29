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

/* renamed from: com.opensource.svgaplayer.a.d */
/* loaded from: classes.dex */
public final class MovieParams extends AndroidMessage<MovieParams, C3665a> {

    /* renamed from: f */
    public final Float f17048f;

    /* renamed from: g */
    public final Float f17049g;

    /* renamed from: h */
    public final Integer f17050h;

    /* renamed from: i */
    public final Integer f17051i;

    /* renamed from: a */
    public static final ProtoAdapter<MovieParams> f17043a = new C3666b();
    public static final Parcelable.Creator<MovieParams> CREATOR = AndroidMessage.m10039a(f17043a);

    /* renamed from: b */
    public static final Float f17044b = Float.valueOf(0.0f);

    /* renamed from: c */
    public static final Float f17045c = Float.valueOf(0.0f);

    /* renamed from: d */
    public static final Integer f17046d = 0;

    /* renamed from: e */
    public static final Integer f17047e = 0;

    public MovieParams(Float f, Float f2, Integer num, Integer num2, ByteString fVar) {
        super(f17043a, fVar);
        this.f17048f = f;
        this.f17049g = f2;
        this.f17050h = num;
        this.f17051i = num2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MovieParams)) {
            return false;
        }
        MovieParams dVar = (MovieParams) obj;
        return m10028a().equals(dVar.m10028a()) && C3004b.m10037a(this.f17048f, dVar.f17048f) && C3004b.m10037a(this.f17049g, dVar.f17049g) && C3004b.m10037a(this.f17050h, dVar.f17050h) && C3004b.m10037a(this.f17051i, dVar.f17051i);
    }

    public int hashCode() {
        int i = this.f14830s;
        if (i != 0) {
            return i;
        }
        int hashCode = m10028a().hashCode() * 37;
        Float f = this.f17048f;
        int i2 = 0;
        int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.f17049g;
        int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Integer num = this.f17050h;
        int hashCode4 = (hashCode3 + (num != null ? num.hashCode() : 0)) * 37;
        Integer num2 = this.f17051i;
        if (num2 != null) {
            i2 = num2.hashCode();
        }
        int i3 = hashCode4 + i2;
        this.f14830s = i3;
        return i3;
    }

    @Override // com.p271e.p273b.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f17048f != null) {
            sb.append(", viewBoxWidth=");
            sb.append(this.f17048f);
        }
        if (this.f17049g != null) {
            sb.append(", viewBoxHeight=");
            sb.append(this.f17049g);
        }
        if (this.f17050h != null) {
            sb.append(", fps=");
            sb.append(this.f17050h);
        }
        if (this.f17051i != null) {
            sb.append(", frames=");
            sb.append(this.f17051i);
        }
        StringBuilder replace = sb.replace(0, 2, "MovieParams{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: MovieParams.java */
    /* renamed from: com.opensource.svgaplayer.a.d$a */
    /* loaded from: classes.dex */
    public static final class C3665a extends Message.AbstractC3006a<MovieParams, C3665a> {

        /* renamed from: a */
        public Float f17052a;

        /* renamed from: b */
        public Float f17053b;

        /* renamed from: c */
        public Integer f17054c;

        /* renamed from: d */
        public Integer f17055d;

        /* renamed from: a */
        public C3665a m6981a(Float f) {
            this.f17052a = f;
            return this;
        }

        /* renamed from: b */
        public C3665a m6979b(Float f) {
            this.f17053b = f;
            return this;
        }

        /* renamed from: a */
        public C3665a m6980a(Integer num) {
            this.f17054c = num;
            return this;
        }

        /* renamed from: b */
        public C3665a m6978b(Integer num) {
            this.f17055d = num;
            return this;
        }

        /* renamed from: a */
        public MovieParams m6982a() {
            return new MovieParams(this.f17052a, this.f17053b, this.f17054c, this.f17055d, super.m10024b());
        }
    }

    /* compiled from: MovieParams.java */
    /* renamed from: com.opensource.svgaplayer.a.d$b */
    /* loaded from: classes.dex */
    private static final class C3666b extends ProtoAdapter<MovieParams> {
        public C3666b() {
            super(FieldEncoding.LENGTH_DELIMITED, MovieParams.class);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(MovieParams dVar) {
            return ProtoAdapter.f14845n.mo9966a(1, (int) dVar.f17048f) + ProtoAdapter.f14845n.mo9966a(2, (int) dVar.f17049g) + ProtoAdapter.f14835d.mo9966a(3, (int) dVar.f17050h) + ProtoAdapter.f14835d.mo9966a(4, (int) dVar.f17051i) + dVar.m10028a().mo187g();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, MovieParams dVar) throws IOException {
            ProtoAdapter.f14845n.mo9963a(hVar, 1, dVar.f17048f);
            ProtoAdapter.f14845n.mo9963a(hVar, 2, dVar.f17049g);
            ProtoAdapter.f14835d.mo9963a(hVar, 3, dVar.f17050h);
            ProtoAdapter.f14835d.mo9963a(hVar, 4, dVar.f17051i);
            hVar.m9942a(dVar.m10028a());
        }

        /* renamed from: a */
        public MovieParams mo6896b(ProtoReader gVar) throws IOException {
            C3665a aVar = new C3665a();
            long a = gVar.m9959a();
            while (true) {
                int b = gVar.m9956b();
                if (b != -1) {
                    switch (b) {
                        case 1:
                            aVar.m6981a(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 2:
                            aVar.m6979b(ProtoAdapter.f14845n.mo6896b(gVar));
                            break;
                        case 3:
                            aVar.m6980a(ProtoAdapter.f14835d.mo6896b(gVar));
                            break;
                        case 4:
                            aVar.m6978b(ProtoAdapter.f14835d.mo6896b(gVar));
                            break;
                        default:
                            FieldEncoding c = gVar.m9954c();
                            aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                            break;
                    }
                } else {
                    gVar.m9957a(a);
                    return aVar.m6982a();
                }
            }
        }
    }
}
