package tencent.p690vf;

import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import tencent.p081bu.Converter;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.MediaType;
import tencent.p332jt.RequestBody;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p685va.JsonWriter;
import tencent.p704vt.Buffer;
import tencent.p704vt.C5969f;

/* renamed from: tencent.vf.e */
/* loaded from: classes.dex */
public final class KHRequestBodyCovert<T> implements Converter<T, AbstractC2790h0> {

    /* renamed from: c */
    public static final MediaType f22609c = MediaType.m7569b("application/json; charset=UTF-8");

    /* renamed from: d */
    public static final Charset f22610d = Charset.forName("UTF-8");

    /* renamed from: a */
    public final C4098j f22611a;

    /* renamed from: b */
    public final AbstractC4102z<T> f22612b;

    public KHRequestBodyCovert(C4098j jVar, AbstractC4102z<T> zVar) {
        this.f22611a = jVar;
        this.f22612b = zVar;
    }

    @Override // tencent.p081bu.Converter
    /* renamed from: a */
    public AbstractC2790h0 mo2205a(Object obj) {
        C5969f fVar = new C5969f();
        JsonWriter g = this.f22611a.m5364g(new OutputStreamWriter(new Buffer(fVar), f22610d));
        this.f22612b.mo3802b(g, obj);
        g.close();
        return new RequestBody(f22609c, fVar.m2125n0());
    }
}
