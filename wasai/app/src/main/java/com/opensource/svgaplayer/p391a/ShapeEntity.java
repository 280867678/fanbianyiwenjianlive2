package com.opensource.svgaplayer.p391a;

import android.os.Parcelable;
import com.p271e.p273b.AndroidMessage;
import com.p271e.p273b.EnumAdapter;
import com.p271e.p273b.FieldEncoding;
import com.p271e.p273b.Message;
import com.p271e.p273b.ProtoAdapter;
import com.p271e.p273b.ProtoReader;
import com.p271e.p273b.ProtoWriter;
import com.p271e.p273b.WireEnum;
import com.p271e.p273b.p274a.C3004b;
import java.io.IOException;
import p462d.ByteString;

/* renamed from: com.opensource.svgaplayer.a.e */
/* loaded from: classes.dex */
public final class ShapeEntity extends AndroidMessage<ShapeEntity, C3667a> {

    /* renamed from: c */
    public final EnumC3688g f17058c;

    /* renamed from: d */
    public final C3678f f17059d;

    /* renamed from: e */
    public final Transform f17060e;

    /* renamed from: f */
    public final C3675e f17061f;

    /* renamed from: g */
    public final C3672d f17062g;

    /* renamed from: h */
    public final C3668b f17063h;

    /* renamed from: a */
    public static final ProtoAdapter<ShapeEntity> f17056a = new C3671c();
    public static final Parcelable.Creator<ShapeEntity> CREATOR = AndroidMessage.m10039a(f17056a);

    /* renamed from: b */
    public static final EnumC3688g f17057b = EnumC3688g.SHAPE;

    public ShapeEntity(EnumC3688g gVar, C3678f fVar, Transform gVar2, C3675e eVar, C3672d dVar, C3668b bVar, ByteString fVar2) {
        super(f17056a, fVar2);
        if (C3004b.m10036a(eVar, dVar, bVar) <= 1) {
            this.f17058c = gVar;
            this.f17059d = fVar;
            this.f17060e = gVar2;
            this.f17061f = eVar;
            this.f17062g = dVar;
            this.f17063h = bVar;
            return;
        }
        throw new IllegalArgumentException("at most one of shape, rect, ellipse may be non-null");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShapeEntity)) {
            return false;
        }
        ShapeEntity eVar = (ShapeEntity) obj;
        return m10028a().equals(eVar.m10028a()) && C3004b.m10037a(this.f17058c, eVar.f17058c) && C3004b.m10037a(this.f17059d, eVar.f17059d) && C3004b.m10037a(this.f17060e, eVar.f17060e) && C3004b.m10037a(this.f17061f, eVar.f17061f) && C3004b.m10037a(this.f17062g, eVar.f17062g) && C3004b.m10037a(this.f17063h, eVar.f17063h);
    }

    public int hashCode() {
        int i = this.f14830s;
        if (i != 0) {
            return i;
        }
        int hashCode = m10028a().hashCode() * 37;
        EnumC3688g gVar = this.f17058c;
        int i2 = 0;
        int hashCode2 = (hashCode + (gVar != null ? gVar.hashCode() : 0)) * 37;
        C3678f fVar = this.f17059d;
        int hashCode3 = (hashCode2 + (fVar != null ? fVar.hashCode() : 0)) * 37;
        Transform gVar2 = this.f17060e;
        int hashCode4 = (hashCode3 + (gVar2 != null ? gVar2.hashCode() : 0)) * 37;
        C3675e eVar = this.f17061f;
        int hashCode5 = (hashCode4 + (eVar != null ? eVar.hashCode() : 0)) * 37;
        C3672d dVar = this.f17062g;
        int hashCode6 = (hashCode5 + (dVar != null ? dVar.hashCode() : 0)) * 37;
        C3668b bVar = this.f17063h;
        if (bVar != null) {
            i2 = bVar.hashCode();
        }
        int i3 = hashCode6 + i2;
        this.f14830s = i3;
        return i3;
    }

    @Override // com.p271e.p273b.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f17058c != null) {
            sb.append(", type=");
            sb.append(this.f17058c);
        }
        if (this.f17059d != null) {
            sb.append(", styles=");
            sb.append(this.f17059d);
        }
        if (this.f17060e != null) {
            sb.append(", transform=");
            sb.append(this.f17060e);
        }
        if (this.f17061f != null) {
            sb.append(", shape=");
            sb.append(this.f17061f);
        }
        if (this.f17062g != null) {
            sb.append(", rect=");
            sb.append(this.f17062g);
        }
        if (this.f17063h != null) {
            sb.append(", ellipse=");
            sb.append(this.f17063h);
        }
        StringBuilder replace = sb.replace(0, 2, "ShapeEntity{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: ShapeEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.e$a */
    /* loaded from: classes.dex */
    public static final class C3667a extends Message.AbstractC3006a<ShapeEntity, C3667a> {

        /* renamed from: a */
        public EnumC3688g f17064a;

        /* renamed from: b */
        public C3678f f17065b;

        /* renamed from: c */
        public Transform f17066c;

        /* renamed from: d */
        public C3675e f17067d;

        /* renamed from: e */
        public C3672d f17068e;

        /* renamed from: f */
        public C3668b f17069f;

        /* renamed from: a */
        public C3667a m6969a(EnumC3688g gVar) {
            this.f17064a = gVar;
            return this;
        }

        /* renamed from: a */
        public C3667a m6970a(C3678f fVar) {
            this.f17065b = fVar;
            return this;
        }

        /* renamed from: a */
        public C3667a m6968a(Transform gVar) {
            this.f17066c = gVar;
            return this;
        }

        /* renamed from: a */
        public C3667a m6971a(C3675e eVar) {
            this.f17067d = eVar;
            this.f17068e = null;
            this.f17069f = null;
            return this;
        }

        /* renamed from: a */
        public C3667a m6972a(C3672d dVar) {
            this.f17068e = dVar;
            this.f17067d = null;
            this.f17069f = null;
            return this;
        }

        /* renamed from: a */
        public C3667a m6973a(C3668b bVar) {
            this.f17069f = bVar;
            this.f17067d = null;
            this.f17068e = null;
            return this;
        }

        /* renamed from: a */
        public ShapeEntity m6974a() {
            return new ShapeEntity(this.f17064a, this.f17065b, this.f17066c, this.f17067d, this.f17068e, this.f17069f, super.m10024b());
        }
    }

    /* compiled from: ShapeEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.e$g */
    /* loaded from: classes.dex */
    public enum EnumC3688g implements WireEnum {
        SHAPE(0),
        RECT(1),
        ELLIPSE(2),
        KEEP(3);
        

        /* renamed from: e */
        public static final ProtoAdapter<EnumC3688g> f17157e = new C3689a();

        /* renamed from: f */
        private final int f17159f;

        EnumC3688g(int i) {
            this.f17159f = i;
        }

        /* renamed from: a */
        public static EnumC3688g m6916a(int i) {
            switch (i) {
                case 0:
                    return SHAPE;
                case 1:
                    return RECT;
                case 2:
                    return ELLIPSE;
                case 3:
                    return KEEP;
                default:
                    return null;
            }
        }

        @Override // com.p271e.p273b.WireEnum
        /* renamed from: a */
        public int mo6917a() {
            return this.f17159f;
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$g$a */
        /* loaded from: classes.dex */
        private static final class C3689a extends EnumAdapter<EnumC3688g> {
            C3689a() {
                super(EnumC3688g.class);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public EnumC3688g mo6914b(int i) {
                return EnumC3688g.m6916a(i);
            }
        }
    }

    /* compiled from: ShapeEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.e$e */
    /* loaded from: classes.dex */
    public static final class C3675e extends AndroidMessage<C3675e, C3676a> {

        /* renamed from: b */
        public final String f17100b;

        /* renamed from: a */
        public static final ProtoAdapter<C3675e> f17099a = new C3677b();
        public static final Parcelable.Creator<C3675e> CREATOR = AndroidMessage.m10039a(f17099a);

        public C3675e(String str, ByteString fVar) {
            super(f17099a, fVar);
            this.f17100b = str;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C3675e)) {
                return false;
            }
            C3675e eVar = (C3675e) obj;
            return m10028a().equals(eVar.m10028a()) && C3004b.m10037a(this.f17100b, eVar.f17100b);
        }

        public int hashCode() {
            int i = this.f14830s;
            if (i != 0) {
                return i;
            }
            int hashCode = m10028a().hashCode() * 37;
            String str = this.f17100b;
            int hashCode2 = hashCode + (str != null ? str.hashCode() : 0);
            this.f14830s = hashCode2;
            return hashCode2;
        }

        @Override // com.p271e.p273b.Message
        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.f17100b != null) {
                sb.append(", d=");
                sb.append(this.f17100b);
            }
            StringBuilder replace = sb.replace(0, 2, "ShapeArgs{");
            replace.append('}');
            return replace.toString();
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$e$a */
        /* loaded from: classes.dex */
        public static final class C3676a extends Message.AbstractC3006a<C3675e, C3676a> {

            /* renamed from: a */
            public String f17101a;

            /* renamed from: a */
            public C3676a m6946a(String str) {
                this.f17101a = str;
                return this;
            }

            /* renamed from: a */
            public C3675e m6947a() {
                return new C3675e(this.f17101a, super.m10024b());
            }
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$e$b */
        /* loaded from: classes.dex */
        private static final class C3677b extends ProtoAdapter<C3675e> {
            public C3677b() {
                super(FieldEncoding.LENGTH_DELIMITED, C3675e.class);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo6897a(C3675e eVar) {
                return ProtoAdapter.f14847p.mo9966a(1, (int) eVar.f17100b) + eVar.m10028a().mo187g();
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo6899a(ProtoWriter hVar, C3675e eVar) throws IOException {
                ProtoAdapter.f14847p.mo9963a(hVar, 1, eVar.f17100b);
                hVar.m9942a(eVar.m10028a());
            }

            /* renamed from: a */
            public C3675e mo6896b(ProtoReader gVar) throws IOException {
                C3676a aVar = new C3676a();
                long a = gVar.m9959a();
                while (true) {
                    int b = gVar.m9956b();
                    if (b == -1) {
                        gVar.m9957a(a);
                        return aVar.m6947a();
                    } else if (b != 1) {
                        FieldEncoding c = gVar.m9954c();
                        aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                    } else {
                        aVar.m6946a(ProtoAdapter.f14847p.mo6896b(gVar));
                    }
                }
            }
        }
    }

    /* compiled from: ShapeEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.e$d */
    /* loaded from: classes.dex */
    public static final class C3672d extends AndroidMessage<C3672d, C3673a> {

        /* renamed from: g */
        public final Float f17089g;

        /* renamed from: h */
        public final Float f17090h;

        /* renamed from: i */
        public final Float f17091i;

        /* renamed from: j */
        public final Float f17092j;

        /* renamed from: k */
        public final Float f17093k;

        /* renamed from: a */
        public static final ProtoAdapter<C3672d> f17083a = new C3674b();
        public static final Parcelable.Creator<C3672d> CREATOR = AndroidMessage.m10039a(f17083a);

        /* renamed from: b */
        public static final Float f17084b = Float.valueOf(0.0f);

        /* renamed from: c */
        public static final Float f17085c = Float.valueOf(0.0f);

        /* renamed from: d */
        public static final Float f17086d = Float.valueOf(0.0f);

        /* renamed from: e */
        public static final Float f17087e = Float.valueOf(0.0f);

        /* renamed from: f */
        public static final Float f17088f = Float.valueOf(0.0f);

        public C3672d(Float f, Float f2, Float f3, Float f4, Float f5, ByteString fVar) {
            super(f17083a, fVar);
            this.f17089g = f;
            this.f17090h = f2;
            this.f17091i = f3;
            this.f17092j = f4;
            this.f17093k = f5;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C3672d)) {
                return false;
            }
            C3672d dVar = (C3672d) obj;
            return m10028a().equals(dVar.m10028a()) && C3004b.m10037a(this.f17089g, dVar.f17089g) && C3004b.m10037a(this.f17090h, dVar.f17090h) && C3004b.m10037a(this.f17091i, dVar.f17091i) && C3004b.m10037a(this.f17092j, dVar.f17092j) && C3004b.m10037a(this.f17093k, dVar.f17093k);
        }

        public int hashCode() {
            int i = this.f14830s;
            if (i != 0) {
                return i;
            }
            int hashCode = m10028a().hashCode() * 37;
            Float f = this.f17089g;
            int i2 = 0;
            int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
            Float f2 = this.f17090h;
            int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
            Float f3 = this.f17091i;
            int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
            Float f4 = this.f17092j;
            int hashCode5 = (hashCode4 + (f4 != null ? f4.hashCode() : 0)) * 37;
            Float f5 = this.f17093k;
            if (f5 != null) {
                i2 = f5.hashCode();
            }
            int i3 = hashCode5 + i2;
            this.f14830s = i3;
            return i3;
        }

        @Override // com.p271e.p273b.Message
        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.f17089g != null) {
                sb.append(", x=");
                sb.append(this.f17089g);
            }
            if (this.f17090h != null) {
                sb.append(", y=");
                sb.append(this.f17090h);
            }
            if (this.f17091i != null) {
                sb.append(", width=");
                sb.append(this.f17091i);
            }
            if (this.f17092j != null) {
                sb.append(", height=");
                sb.append(this.f17092j);
            }
            if (this.f17093k != null) {
                sb.append(", cornerRadius=");
                sb.append(this.f17093k);
            }
            StringBuilder replace = sb.replace(0, 2, "RectArgs{");
            replace.append('}');
            return replace.toString();
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$d$a */
        /* loaded from: classes.dex */
        public static final class C3673a extends Message.AbstractC3006a<C3672d, C3673a> {

            /* renamed from: a */
            public Float f17094a;

            /* renamed from: b */
            public Float f17095b;

            /* renamed from: c */
            public Float f17096c;

            /* renamed from: d */
            public Float f17097d;

            /* renamed from: e */
            public Float f17098e;

            /* renamed from: a */
            public C3673a m6955a(Float f) {
                this.f17094a = f;
                return this;
            }

            /* renamed from: b */
            public C3673a m6954b(Float f) {
                this.f17095b = f;
                return this;
            }

            /* renamed from: c */
            public C3673a m6953c(Float f) {
                this.f17096c = f;
                return this;
            }

            /* renamed from: d */
            public C3673a m6952d(Float f) {
                this.f17097d = f;
                return this;
            }

            /* renamed from: e */
            public C3673a m6951e(Float f) {
                this.f17098e = f;
                return this;
            }

            /* renamed from: a */
            public C3672d m6956a() {
                return new C3672d(this.f17094a, this.f17095b, this.f17096c, this.f17097d, this.f17098e, super.m10024b());
            }
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$d$b */
        /* loaded from: classes.dex */
        private static final class C3674b extends ProtoAdapter<C3672d> {
            public C3674b() {
                super(FieldEncoding.LENGTH_DELIMITED, C3672d.class);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo6897a(C3672d dVar) {
                return ProtoAdapter.f14845n.mo9966a(1, (int) dVar.f17089g) + ProtoAdapter.f14845n.mo9966a(2, (int) dVar.f17090h) + ProtoAdapter.f14845n.mo9966a(3, (int) dVar.f17091i) + ProtoAdapter.f14845n.mo9966a(4, (int) dVar.f17092j) + ProtoAdapter.f14845n.mo9966a(5, (int) dVar.f17093k) + dVar.m10028a().mo187g();
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo6899a(ProtoWriter hVar, C3672d dVar) throws IOException {
                ProtoAdapter.f14845n.mo9963a(hVar, 1, dVar.f17089g);
                ProtoAdapter.f14845n.mo9963a(hVar, 2, dVar.f17090h);
                ProtoAdapter.f14845n.mo9963a(hVar, 3, dVar.f17091i);
                ProtoAdapter.f14845n.mo9963a(hVar, 4, dVar.f17092j);
                ProtoAdapter.f14845n.mo9963a(hVar, 5, dVar.f17093k);
                hVar.m9942a(dVar.m10028a());
            }

            /* renamed from: a */
            public C3672d mo6896b(ProtoReader gVar) throws IOException {
                C3673a aVar = new C3673a();
                long a = gVar.m9959a();
                while (true) {
                    int b = gVar.m9956b();
                    if (b != -1) {
                        switch (b) {
                            case 1:
                                aVar.m6955a(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 2:
                                aVar.m6954b(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 3:
                                aVar.m6953c(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 4:
                                aVar.m6952d(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 5:
                                aVar.m6951e(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            default:
                                FieldEncoding c = gVar.m9954c();
                                aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                                break;
                        }
                    } else {
                        gVar.m9957a(a);
                        return aVar.m6956a();
                    }
                }
            }
        }
    }

    /* compiled from: ShapeEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.e$b */
    /* loaded from: classes.dex */
    public static final class C3668b extends AndroidMessage<C3668b, C3669a> {

        /* renamed from: f */
        public final Float f17075f;

        /* renamed from: g */
        public final Float f17076g;

        /* renamed from: h */
        public final Float f17077h;

        /* renamed from: i */
        public final Float f17078i;

        /* renamed from: a */
        public static final ProtoAdapter<C3668b> f17070a = new C3670b();
        public static final Parcelable.Creator<C3668b> CREATOR = AndroidMessage.m10039a(f17070a);

        /* renamed from: b */
        public static final Float f17071b = Float.valueOf(0.0f);

        /* renamed from: c */
        public static final Float f17072c = Float.valueOf(0.0f);

        /* renamed from: d */
        public static final Float f17073d = Float.valueOf(0.0f);

        /* renamed from: e */
        public static final Float f17074e = Float.valueOf(0.0f);

        public C3668b(Float f, Float f2, Float f3, Float f4, ByteString fVar) {
            super(f17070a, fVar);
            this.f17075f = f;
            this.f17076g = f2;
            this.f17077h = f3;
            this.f17078i = f4;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C3668b)) {
                return false;
            }
            C3668b bVar = (C3668b) obj;
            return m10028a().equals(bVar.m10028a()) && C3004b.m10037a(this.f17075f, bVar.f17075f) && C3004b.m10037a(this.f17076g, bVar.f17076g) && C3004b.m10037a(this.f17077h, bVar.f17077h) && C3004b.m10037a(this.f17078i, bVar.f17078i);
        }

        public int hashCode() {
            int i = this.f14830s;
            if (i != 0) {
                return i;
            }
            int hashCode = m10028a().hashCode() * 37;
            Float f = this.f17075f;
            int i2 = 0;
            int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
            Float f2 = this.f17076g;
            int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
            Float f3 = this.f17077h;
            int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
            Float f4 = this.f17078i;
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
            if (this.f17075f != null) {
                sb.append(", x=");
                sb.append(this.f17075f);
            }
            if (this.f17076g != null) {
                sb.append(", y=");
                sb.append(this.f17076g);
            }
            if (this.f17077h != null) {
                sb.append(", radiusX=");
                sb.append(this.f17077h);
            }
            if (this.f17078i != null) {
                sb.append(", radiusY=");
                sb.append(this.f17078i);
            }
            StringBuilder replace = sb.replace(0, 2, "EllipseArgs{");
            replace.append('}');
            return replace.toString();
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$b$a */
        /* loaded from: classes.dex */
        public static final class C3669a extends Message.AbstractC3006a<C3668b, C3669a> {

            /* renamed from: a */
            public Float f17079a;

            /* renamed from: b */
            public Float f17080b;

            /* renamed from: c */
            public Float f17081c;

            /* renamed from: d */
            public Float f17082d;

            /* renamed from: a */
            public C3669a m6966a(Float f) {
                this.f17079a = f;
                return this;
            }

            /* renamed from: b */
            public C3669a m6965b(Float f) {
                this.f17080b = f;
                return this;
            }

            /* renamed from: c */
            public C3669a m6964c(Float f) {
                this.f17081c = f;
                return this;
            }

            /* renamed from: d */
            public C3669a m6963d(Float f) {
                this.f17082d = f;
                return this;
            }

            /* renamed from: a */
            public C3668b m6967a() {
                return new C3668b(this.f17079a, this.f17080b, this.f17081c, this.f17082d, super.m10024b());
            }
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$b$b */
        /* loaded from: classes.dex */
        private static final class C3670b extends ProtoAdapter<C3668b> {
            public C3670b() {
                super(FieldEncoding.LENGTH_DELIMITED, C3668b.class);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo6897a(C3668b bVar) {
                return ProtoAdapter.f14845n.mo9966a(1, (int) bVar.f17075f) + ProtoAdapter.f14845n.mo9966a(2, (int) bVar.f17076g) + ProtoAdapter.f14845n.mo9966a(3, (int) bVar.f17077h) + ProtoAdapter.f14845n.mo9966a(4, (int) bVar.f17078i) + bVar.m10028a().mo187g();
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo6899a(ProtoWriter hVar, C3668b bVar) throws IOException {
                ProtoAdapter.f14845n.mo9963a(hVar, 1, bVar.f17075f);
                ProtoAdapter.f14845n.mo9963a(hVar, 2, bVar.f17076g);
                ProtoAdapter.f14845n.mo9963a(hVar, 3, bVar.f17077h);
                ProtoAdapter.f14845n.mo9963a(hVar, 4, bVar.f17078i);
                hVar.m9942a(bVar.m10028a());
            }

            /* renamed from: a */
            public C3668b mo6896b(ProtoReader gVar) throws IOException {
                C3669a aVar = new C3669a();
                long a = gVar.m9959a();
                while (true) {
                    int b = gVar.m9956b();
                    if (b != -1) {
                        switch (b) {
                            case 1:
                                aVar.m6966a(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 2:
                                aVar.m6965b(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 3:
                                aVar.m6964c(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 4:
                                aVar.m6963d(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            default:
                                FieldEncoding c = gVar.m9954c();
                                aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                                break;
                        }
                    } else {
                        gVar.m9957a(a);
                        return aVar.m6967a();
                    }
                }
            }
        }
    }

    /* compiled from: ShapeEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.e$f */
    /* loaded from: classes.dex */
    public static final class C3678f extends AndroidMessage<C3678f, C3679a> {

        /* renamed from: i */
        public final C3685e f17110i;

        /* renamed from: j */
        public final C3685e f17111j;

        /* renamed from: k */
        public final Float f17112k;

        /* renamed from: l */
        public final EnumC3680b f17113l;

        /* renamed from: m */
        public final EnumC3682c f17114m;

        /* renamed from: n */
        public final Float f17115n;

        /* renamed from: o */
        public final Float f17116o;

        /* renamed from: p */
        public final Float f17117p;

        /* renamed from: q */
        public final Float f17118q;

        /* renamed from: a */
        public static final ProtoAdapter<C3678f> f17102a = new C3684d();
        public static final Parcelable.Creator<C3678f> CREATOR = AndroidMessage.m10039a(f17102a);

        /* renamed from: b */
        public static final Float f17103b = Float.valueOf(0.0f);

        /* renamed from: c */
        public static final EnumC3680b f17104c = EnumC3680b.LineCap_BUTT;

        /* renamed from: d */
        public static final EnumC3682c f17105d = EnumC3682c.LineJoin_MITER;

        /* renamed from: e */
        public static final Float f17106e = Float.valueOf(0.0f);

        /* renamed from: f */
        public static final Float f17107f = Float.valueOf(0.0f);

        /* renamed from: g */
        public static final Float f17108g = Float.valueOf(0.0f);

        /* renamed from: h */
        public static final Float f17109h = Float.valueOf(0.0f);

        public C3678f(C3685e eVar, C3685e eVar2, Float f, EnumC3680b bVar, EnumC3682c cVar, Float f2, Float f3, Float f4, Float f5, ByteString fVar) {
            super(f17102a, fVar);
            this.f17110i = eVar;
            this.f17111j = eVar2;
            this.f17112k = f;
            this.f17113l = bVar;
            this.f17114m = cVar;
            this.f17115n = f2;
            this.f17116o = f3;
            this.f17117p = f4;
            this.f17118q = f5;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C3678f)) {
                return false;
            }
            C3678f fVar = (C3678f) obj;
            return m10028a().equals(fVar.m10028a()) && C3004b.m10037a(this.f17110i, fVar.f17110i) && C3004b.m10037a(this.f17111j, fVar.f17111j) && C3004b.m10037a(this.f17112k, fVar.f17112k) && C3004b.m10037a(this.f17113l, fVar.f17113l) && C3004b.m10037a(this.f17114m, fVar.f17114m) && C3004b.m10037a(this.f17115n, fVar.f17115n) && C3004b.m10037a(this.f17116o, fVar.f17116o) && C3004b.m10037a(this.f17117p, fVar.f17117p) && C3004b.m10037a(this.f17118q, fVar.f17118q);
        }

        public int hashCode() {
            int i = this.f14830s;
            if (i != 0) {
                return i;
            }
            int hashCode = m10028a().hashCode() * 37;
            C3685e eVar = this.f17110i;
            int i2 = 0;
            int hashCode2 = (hashCode + (eVar != null ? eVar.hashCode() : 0)) * 37;
            C3685e eVar2 = this.f17111j;
            int hashCode3 = (hashCode2 + (eVar2 != null ? eVar2.hashCode() : 0)) * 37;
            Float f = this.f17112k;
            int hashCode4 = (hashCode3 + (f != null ? f.hashCode() : 0)) * 37;
            EnumC3680b bVar = this.f17113l;
            int hashCode5 = (hashCode4 + (bVar != null ? bVar.hashCode() : 0)) * 37;
            EnumC3682c cVar = this.f17114m;
            int hashCode6 = (hashCode5 + (cVar != null ? cVar.hashCode() : 0)) * 37;
            Float f2 = this.f17115n;
            int hashCode7 = (hashCode6 + (f2 != null ? f2.hashCode() : 0)) * 37;
            Float f3 = this.f17116o;
            int hashCode8 = (hashCode7 + (f3 != null ? f3.hashCode() : 0)) * 37;
            Float f4 = this.f17117p;
            int hashCode9 = (hashCode8 + (f4 != null ? f4.hashCode() : 0)) * 37;
            Float f5 = this.f17118q;
            if (f5 != null) {
                i2 = f5.hashCode();
            }
            int i3 = hashCode9 + i2;
            this.f14830s = i3;
            return i3;
        }

        @Override // com.p271e.p273b.Message
        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.f17110i != null) {
                sb.append(", fill=");
                sb.append(this.f17110i);
            }
            if (this.f17111j != null) {
                sb.append(", stroke=");
                sb.append(this.f17111j);
            }
            if (this.f17112k != null) {
                sb.append(", strokeWidth=");
                sb.append(this.f17112k);
            }
            if (this.f17113l != null) {
                sb.append(", lineCap=");
                sb.append(this.f17113l);
            }
            if (this.f17114m != null) {
                sb.append(", lineJoin=");
                sb.append(this.f17114m);
            }
            if (this.f17115n != null) {
                sb.append(", miterLimit=");
                sb.append(this.f17115n);
            }
            if (this.f17116o != null) {
                sb.append(", lineDashI=");
                sb.append(this.f17116o);
            }
            if (this.f17117p != null) {
                sb.append(", lineDashII=");
                sb.append(this.f17117p);
            }
            if (this.f17118q != null) {
                sb.append(", lineDashIII=");
                sb.append(this.f17118q);
            }
            StringBuilder replace = sb.replace(0, 2, "ShapeStyle{");
            replace.append('}');
            return replace.toString();
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$f$a */
        /* loaded from: classes.dex */
        public static final class C3679a extends Message.AbstractC3006a<C3678f, C3679a> {

            /* renamed from: a */
            public C3685e f17119a;

            /* renamed from: b */
            public C3685e f17120b;

            /* renamed from: c */
            public Float f17121c;

            /* renamed from: d */
            public EnumC3680b f17122d;

            /* renamed from: e */
            public EnumC3682c f17123e;

            /* renamed from: f */
            public Float f17124f;

            /* renamed from: g */
            public Float f17125g;

            /* renamed from: h */
            public Float f17126h;

            /* renamed from: i */
            public Float f17127i;

            /* renamed from: a */
            public C3679a m6939a(C3685e eVar) {
                this.f17119a = eVar;
                return this;
            }

            /* renamed from: b */
            public C3679a m6937b(C3685e eVar) {
                this.f17120b = eVar;
                return this;
            }

            /* renamed from: a */
            public C3679a m6938a(Float f) {
                this.f17121c = f;
                return this;
            }

            /* renamed from: a */
            public C3679a m6941a(EnumC3680b bVar) {
                this.f17122d = bVar;
                return this;
            }

            /* renamed from: a */
            public C3679a m6940a(EnumC3682c cVar) {
                this.f17123e = cVar;
                return this;
            }

            /* renamed from: b */
            public C3679a m6936b(Float f) {
                this.f17124f = f;
                return this;
            }

            /* renamed from: c */
            public C3679a m6935c(Float f) {
                this.f17125g = f;
                return this;
            }

            /* renamed from: d */
            public C3679a m6934d(Float f) {
                this.f17126h = f;
                return this;
            }

            /* renamed from: e */
            public C3679a m6933e(Float f) {
                this.f17127i = f;
                return this;
            }

            /* renamed from: a */
            public C3678f m6942a() {
                return new C3678f(this.f17119a, this.f17120b, this.f17121c, this.f17122d, this.f17123e, this.f17124f, this.f17125g, this.f17126h, this.f17127i, super.m10024b());
            }
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$f$e */
        /* loaded from: classes.dex */
        public static final class C3685e extends AndroidMessage<C3685e, C3686a> {

            /* renamed from: f */
            public final Float f17145f;

            /* renamed from: g */
            public final Float f17146g;

            /* renamed from: h */
            public final Float f17147h;

            /* renamed from: i */
            public final Float f17148i;

            /* renamed from: a */
            public static final ProtoAdapter<C3685e> f17140a = new C3687b();
            public static final Parcelable.Creator<C3685e> CREATOR = AndroidMessage.m10039a(f17140a);

            /* renamed from: b */
            public static final Float f17141b = Float.valueOf(0.0f);

            /* renamed from: c */
            public static final Float f17142c = Float.valueOf(0.0f);

            /* renamed from: d */
            public static final Float f17143d = Float.valueOf(0.0f);

            /* renamed from: e */
            public static final Float f17144e = Float.valueOf(0.0f);

            public C3685e(Float f, Float f2, Float f3, Float f4, ByteString fVar) {
                super(f17140a, fVar);
                this.f17145f = f;
                this.f17146g = f2;
                this.f17147h = f3;
                this.f17148i = f4;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof C3685e)) {
                    return false;
                }
                C3685e eVar = (C3685e) obj;
                return m10028a().equals(eVar.m10028a()) && C3004b.m10037a(this.f17145f, eVar.f17145f) && C3004b.m10037a(this.f17146g, eVar.f17146g) && C3004b.m10037a(this.f17147h, eVar.f17147h) && C3004b.m10037a(this.f17148i, eVar.f17148i);
            }

            public int hashCode() {
                int i = this.f14830s;
                if (i != 0) {
                    return i;
                }
                int hashCode = m10028a().hashCode() * 37;
                Float f = this.f17145f;
                int i2 = 0;
                int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
                Float f2 = this.f17146g;
                int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
                Float f3 = this.f17147h;
                int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
                Float f4 = this.f17148i;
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
                if (this.f17145f != null) {
                    sb.append(", r=");
                    sb.append(this.f17145f);
                }
                if (this.f17146g != null) {
                    sb.append(", g=");
                    sb.append(this.f17146g);
                }
                if (this.f17147h != null) {
                    sb.append(", b=");
                    sb.append(this.f17147h);
                }
                if (this.f17148i != null) {
                    sb.append(", a=");
                    sb.append(this.f17148i);
                }
                StringBuilder replace = sb.replace(0, 2, "RGBAColor{");
                replace.append('}');
                return replace.toString();
            }

            /* compiled from: ShapeEntity.java */
            /* renamed from: com.opensource.svgaplayer.a.e$f$e$a */
            /* loaded from: classes.dex */
            public static final class C3686a extends Message.AbstractC3006a<C3685e, C3686a> {

                /* renamed from: a */
                public Float f17149a;

                /* renamed from: b */
                public Float f17150b;

                /* renamed from: c */
                public Float f17151c;

                /* renamed from: d */
                public Float f17152d;

                /* renamed from: a */
                public C3686a m6924a(Float f) {
                    this.f17149a = f;
                    return this;
                }

                /* renamed from: b */
                public C3686a m6923b(Float f) {
                    this.f17150b = f;
                    return this;
                }

                /* renamed from: c */
                public C3686a m6922c(Float f) {
                    this.f17151c = f;
                    return this;
                }

                /* renamed from: d */
                public C3686a m6921d(Float f) {
                    this.f17152d = f;
                    return this;
                }

                /* renamed from: a */
                public C3685e m6925a() {
                    return new C3685e(this.f17149a, this.f17150b, this.f17151c, this.f17152d, super.m10024b());
                }
            }

            /* compiled from: ShapeEntity.java */
            /* renamed from: com.opensource.svgaplayer.a.e$f$e$b */
            /* loaded from: classes.dex */
            private static final class C3687b extends ProtoAdapter<C3685e> {
                public C3687b() {
                    super(FieldEncoding.LENGTH_DELIMITED, C3685e.class);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public int mo6897a(C3685e eVar) {
                    return ProtoAdapter.f14845n.mo9966a(1, (int) eVar.f17145f) + ProtoAdapter.f14845n.mo9966a(2, (int) eVar.f17146g) + ProtoAdapter.f14845n.mo9966a(3, (int) eVar.f17147h) + ProtoAdapter.f14845n.mo9966a(4, (int) eVar.f17148i) + eVar.m10028a().mo187g();
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo6899a(ProtoWriter hVar, C3685e eVar) throws IOException {
                    ProtoAdapter.f14845n.mo9963a(hVar, 1, eVar.f17145f);
                    ProtoAdapter.f14845n.mo9963a(hVar, 2, eVar.f17146g);
                    ProtoAdapter.f14845n.mo9963a(hVar, 3, eVar.f17147h);
                    ProtoAdapter.f14845n.mo9963a(hVar, 4, eVar.f17148i);
                    hVar.m9942a(eVar.m10028a());
                }

                /* renamed from: a */
                public C3685e mo6896b(ProtoReader gVar) throws IOException {
                    C3686a aVar = new C3686a();
                    long a = gVar.m9959a();
                    while (true) {
                        int b = gVar.m9956b();
                        if (b != -1) {
                            switch (b) {
                                case 1:
                                    aVar.m6924a(ProtoAdapter.f14845n.mo6896b(gVar));
                                    break;
                                case 2:
                                    aVar.m6923b(ProtoAdapter.f14845n.mo6896b(gVar));
                                    break;
                                case 3:
                                    aVar.m6922c(ProtoAdapter.f14845n.mo6896b(gVar));
                                    break;
                                case 4:
                                    aVar.m6921d(ProtoAdapter.f14845n.mo6896b(gVar));
                                    break;
                                default:
                                    FieldEncoding c = gVar.m9954c();
                                    aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                                    break;
                            }
                        } else {
                            gVar.m9957a(a);
                            return aVar.m6925a();
                        }
                    }
                }
            }
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$f$b */
        /* loaded from: classes.dex */
        public enum EnumC3680b implements WireEnum {
            LineCap_BUTT(0),
            LineCap_ROUND(1),
            LineCap_SQUARE(2);
            

            /* renamed from: d */
            public static final ProtoAdapter<EnumC3680b> f17131d = new C3681a();

            /* renamed from: e */
            private final int f17133e;

            EnumC3680b(int i) {
                this.f17133e = i;
            }

            /* renamed from: a */
            public static EnumC3680b m6932a(int i) {
                switch (i) {
                    case 0:
                        return LineCap_BUTT;
                    case 1:
                        return LineCap_ROUND;
                    case 2:
                        return LineCap_SQUARE;
                    default:
                        return null;
                }
            }

            @Override // com.p271e.p273b.WireEnum
            /* renamed from: a */
            public int mo6917a() {
                return this.f17133e;
            }

            /* compiled from: ShapeEntity.java */
            /* renamed from: com.opensource.svgaplayer.a.e$f$b$a */
            /* loaded from: classes.dex */
            private static final class C3681a extends EnumAdapter<EnumC3680b> {
                C3681a() {
                    super(EnumC3680b.class);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public EnumC3680b mo6914b(int i) {
                    return EnumC3680b.m6932a(i);
                }
            }
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$f$c */
        /* loaded from: classes.dex */
        public enum EnumC3682c implements WireEnum {
            LineJoin_MITER(0),
            LineJoin_ROUND(1),
            LineJoin_BEVEL(2);
            

            /* renamed from: d */
            public static final ProtoAdapter<EnumC3682c> f17137d = new C3683a();

            /* renamed from: e */
            private final int f17139e;

            EnumC3682c(int i) {
                this.f17139e = i;
            }

            /* renamed from: a */
            public static EnumC3682c m6930a(int i) {
                switch (i) {
                    case 0:
                        return LineJoin_MITER;
                    case 1:
                        return LineJoin_ROUND;
                    case 2:
                        return LineJoin_BEVEL;
                    default:
                        return null;
                }
            }

            @Override // com.p271e.p273b.WireEnum
            /* renamed from: a */
            public int mo6917a() {
                return this.f17139e;
            }

            /* compiled from: ShapeEntity.java */
            /* renamed from: com.opensource.svgaplayer.a.e$f$c$a */
            /* loaded from: classes.dex */
            private static final class C3683a extends EnumAdapter<EnumC3682c> {
                C3683a() {
                    super(EnumC3682c.class);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public EnumC3682c mo6914b(int i) {
                    return EnumC3682c.m6930a(i);
                }
            }
        }

        /* compiled from: ShapeEntity.java */
        /* renamed from: com.opensource.svgaplayer.a.e$f$d */
        /* loaded from: classes.dex */
        private static final class C3684d extends ProtoAdapter<C3678f> {
            public C3684d() {
                super(FieldEncoding.LENGTH_DELIMITED, C3678f.class);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo6897a(C3678f fVar) {
                return C3685e.f17140a.mo9966a(1, (int) fVar.f17110i) + C3685e.f17140a.mo9966a(2, (int) fVar.f17111j) + ProtoAdapter.f14845n.mo9966a(3, (int) fVar.f17112k) + EnumC3680b.f17131d.mo9966a(4, (int) fVar.f17113l) + EnumC3682c.f17137d.mo9966a(5, (int) fVar.f17114m) + ProtoAdapter.f14845n.mo9966a(6, (int) fVar.f17115n) + ProtoAdapter.f14845n.mo9966a(7, (int) fVar.f17116o) + ProtoAdapter.f14845n.mo9966a(8, (int) fVar.f17117p) + ProtoAdapter.f14845n.mo9966a(9, (int) fVar.f17118q) + fVar.m10028a().mo187g();
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo6899a(ProtoWriter hVar, C3678f fVar) throws IOException {
                C3685e.f17140a.mo9963a(hVar, 1, fVar.f17110i);
                C3685e.f17140a.mo9963a(hVar, 2, fVar.f17111j);
                ProtoAdapter.f14845n.mo9963a(hVar, 3, fVar.f17112k);
                EnumC3680b.f17131d.mo9963a(hVar, 4, fVar.f17113l);
                EnumC3682c.f17137d.mo9963a(hVar, 5, fVar.f17114m);
                ProtoAdapter.f14845n.mo9963a(hVar, 6, fVar.f17115n);
                ProtoAdapter.f14845n.mo9963a(hVar, 7, fVar.f17116o);
                ProtoAdapter.f14845n.mo9963a(hVar, 8, fVar.f17117p);
                ProtoAdapter.f14845n.mo9963a(hVar, 9, fVar.f17118q);
                hVar.m9942a(fVar.m10028a());
            }

            /* renamed from: a */
            public C3678f mo6896b(ProtoReader gVar) throws IOException {
                C3679a aVar = new C3679a();
                long a = gVar.m9959a();
                while (true) {
                    int b = gVar.m9956b();
                    if (b != -1) {
                        switch (b) {
                            case 1:
                                aVar.m6939a(C3685e.f17140a.mo6896b(gVar));
                                break;
                            case 2:
                                aVar.m6937b(C3685e.f17140a.mo6896b(gVar));
                                break;
                            case 3:
                                aVar.m6938a(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 4:
                                try {
                                    aVar.m6941a(EnumC3680b.f17131d.mo6896b(gVar));
                                    break;
                                } catch (ProtoAdapter.C3022a e) {
                                    aVar.m10025a(b, FieldEncoding.VARINT, Long.valueOf(e.f14853a));
                                    break;
                                }
                            case 5:
                                try {
                                    aVar.m6940a(EnumC3682c.f17137d.mo6896b(gVar));
                                    break;
                                } catch (ProtoAdapter.C3022a e2) {
                                    aVar.m10025a(b, FieldEncoding.VARINT, Long.valueOf(e2.f14853a));
                                    break;
                                }
                            case 6:
                                aVar.m6936b(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 7:
                                aVar.m6935c(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 8:
                                aVar.m6934d(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            case 9:
                                aVar.m6933e(ProtoAdapter.f14845n.mo6896b(gVar));
                                break;
                            default:
                                FieldEncoding c = gVar.m9954c();
                                aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                                break;
                        }
                    } else {
                        gVar.m9957a(a);
                        return aVar.m6942a();
                    }
                }
            }
        }
    }

    /* compiled from: ShapeEntity.java */
    /* renamed from: com.opensource.svgaplayer.a.e$c */
    /* loaded from: classes.dex */
    private static final class C3671c extends ProtoAdapter<ShapeEntity> {
        public C3671c() {
            super(FieldEncoding.LENGTH_DELIMITED, ShapeEntity.class);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(ShapeEntity eVar) {
            return EnumC3688g.f17157e.mo9966a(1, (int) eVar.f17058c) + C3678f.f17102a.mo9966a(10, (int) eVar.f17059d) + Transform.f17165a.mo9966a(11, (int) eVar.f17060e) + C3675e.f17099a.mo9966a(2, (int) eVar.f17061f) + C3672d.f17083a.mo9966a(3, (int) eVar.f17062g) + C3668b.f17070a.mo9966a(4, (int) eVar.f17063h) + eVar.m10028a().mo187g();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, ShapeEntity eVar) throws IOException {
            EnumC3688g.f17157e.mo9963a(hVar, 1, eVar.f17058c);
            C3678f.f17102a.mo9963a(hVar, 10, eVar.f17059d);
            Transform.f17165a.mo9963a(hVar, 11, eVar.f17060e);
            C3675e.f17099a.mo9963a(hVar, 2, eVar.f17061f);
            C3672d.f17083a.mo9963a(hVar, 3, eVar.f17062g);
            C3668b.f17070a.mo9963a(hVar, 4, eVar.f17063h);
            hVar.m9942a(eVar.m10028a());
        }

        /* renamed from: a */
        public ShapeEntity mo6896b(ProtoReader gVar) throws IOException {
            C3667a aVar = new C3667a();
            long a = gVar.m9959a();
            while (true) {
                int b = gVar.m9956b();
                if (b != -1) {
                    switch (b) {
                        case 1:
                            try {
                                aVar.m6969a(EnumC3688g.f17157e.mo6896b(gVar));
                                break;
                            } catch (ProtoAdapter.C3022a e) {
                                aVar.m10025a(b, FieldEncoding.VARINT, Long.valueOf(e.f14853a));
                                break;
                            }
                        case 2:
                            aVar.m6971a(C3675e.f17099a.mo6896b(gVar));
                            break;
                        case 3:
                            aVar.m6972a(C3672d.f17083a.mo6896b(gVar));
                            break;
                        case 4:
                            aVar.m6973a(C3668b.f17070a.mo6896b(gVar));
                            break;
                        default:
                            switch (b) {
                                case 10:
                                    aVar.m6970a(C3678f.f17102a.mo6896b(gVar));
                                    continue;
                                case 11:
                                    aVar.m6968a(Transform.f17165a.mo6896b(gVar));
                                    continue;
                                default:
                                    FieldEncoding c = gVar.m9954c();
                                    aVar.m10025a(b, c, c.m10029a().mo6896b(gVar));
                                    continue;
                            }
                    }
                } else {
                    gVar.m9957a(a);
                    return aVar.m6974a();
                }
            }
        }
    }
}
