package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import e.j.b.b;
import e.j.b.j;
import e.j.b.o.a;
import java.util.Map;

/* compiled from: UPCAReader.java */
/* loaded from: classes.dex */
public final class s extends x {

    /* renamed from: i  reason: collision with root package name */
    public final x f11238i = new h();

    @Override // e.j.b.s.x
    public j a(int i2, a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return a(this.f11238i.a(i2, aVar, iArr, map));
    }

    @Override // e.j.b.s.x, e.j.b.s.q
    public j a(int i2, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return a(this.f11238i.a(i2, aVar, map));
    }

    @Override // e.j.b.s.q, e.j.b.i
    public j a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return a(this.f11238i.a(bVar, map));
    }

    @Override // e.j.b.s.x
    public BarcodeFormat a() {
        return BarcodeFormat.UPC_A;
    }

    @Override // e.j.b.s.x
    public int a(a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        return this.f11238i.a(aVar, iArr, sb);
    }

    public static j a(j jVar) throws FormatException {
        String e2 = jVar.e();
        if (e2.charAt(0) == '0') {
            j jVar2 = new j(e2.substring(1), null, jVar.d(), BarcodeFormat.UPC_A);
            if (jVar.c() != null) {
                jVar2.a(jVar.c());
            }
            return jVar2;
        }
        throw FormatException.getFormatInstance();
    }
}
