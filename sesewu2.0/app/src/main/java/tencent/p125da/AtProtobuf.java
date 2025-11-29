package tencent.p125da;

import java.lang.annotation.Annotation;
import java.util.Objects;
import tencent.p125da.Protobuf;

/* renamed from: tencent.da.c */
/* loaded from: classes.dex */
public final class AtProtobuf implements Protobuf {

    /* renamed from: a */
    public final int f7475a;

    public AtProtobuf(int i, Protobuf.EnumC1511a aVar) {
        this.f7475a = i;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return Protobuf.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Protobuf)) {
            return false;
        }
        AtProtobuf cVar = (AtProtobuf) ((Protobuf) obj);
        if (this.f7475a == cVar.f7475a) {
            Protobuf.EnumC1511a aVar = Protobuf.EnumC1511a.DEFAULT;
            Objects.requireNonNull(cVar);
            if (aVar.equals(aVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return (this.f7475a ^ 14552422) + (Protobuf.EnumC1511a.DEFAULT.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f7475a + "intEncoding=" + Protobuf.EnumC1511a.DEFAULT + ')';
    }
}
