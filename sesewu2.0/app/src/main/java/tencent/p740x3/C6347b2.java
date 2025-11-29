package tencent.p740x3;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import tencent.p676v1.C5708a;

/* JADX WARN: Incorrect class signature, class is equals to this class: <ObjectType:Ljava/lang/Object;>Ltencent/x3/b2<TObjectType;>; */
/* renamed from: tencent.x3.b2 */
/* loaded from: classes.dex */
public final class C6347b2<ObjectType> implements AbstractC6380d2 {

    /* renamed from: a */
    public final AbstractC6380d2<ObjectType> f24131a;

    public C6347b2(AbstractC6380d2<ObjectType> d2Var) {
        this.f24131a = d2Var;
    }

    @Override // tencent.p740x3.AbstractC6380d2
    /* renamed from: a */
    public final void mo1468a(OutputStream outputStream, ObjectType objecttype) {
        Throwable th;
        if (outputStream != null) {
            GZIPOutputStream gZIPOutputStream = null;
            try {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(outputStream);
                try {
                    AbstractC6380d2<ObjectType> d2Var = this.f24131a;
                    if (!(d2Var == null || objecttype == null)) {
                        d2Var.mo1468a(gZIPOutputStream2, objecttype);
                    }
                    C5708a.m2891i(gZIPOutputStream2);
                } catch (Throwable th2) {
                    th = th2;
                    gZIPOutputStream = gZIPOutputStream2;
                    C5708a.m2891i(gZIPOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v2 */
    @Override // tencent.p740x3.AbstractC6380d2
    /* renamed from: b */
    public final ObjectType mo1467b(InputStream inputStream) {
        Throwable th;
        ?? r0 = (ObjectType) false;
        if (inputStream == null) {
            return null;
        }
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
            try {
                AbstractC6380d2<ObjectType> d2Var = this.f24131a;
                ObjectType objecttype = r0;
                if (d2Var != null) {
                    objecttype = d2Var.mo1467b(gZIPInputStream);
                }
                C5708a.m2891i(gZIPInputStream);
                return objecttype;
            } catch (Throwable th2) {
                th = th2;
                r0 = (ObjectType) gZIPInputStream;
                C5708a.m2891i(r0);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
