package tencent.p647u3;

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

/* renamed from: tencent.u3.b */
/* loaded from: classes.dex */
public class GsonRequestConverter<T> implements Converter<T, AbstractC2790h0> {

    /* renamed from: c */
    public static final MediaType f21029c = MediaType.m7568c("application/json; charset=UTF-8");

    /* renamed from: d */
    public static final Charset f21030d = Charset.forName("UTF-8");

    /* renamed from: a */
    public final C4098j f21031a;

    /* renamed from: b */
    public final AbstractC4102z<T> f21032b;

    public GsonRequestConverter(C4098j jVar, AbstractC4102z<T> zVar) {
        this.f21031a = jVar;
        this.f21032b = zVar;
    }

    @Override // tencent.p081bu.Converter
    /* renamed from: a */
    public AbstractC2790h0 mo2205a(Object obj) {
        C5969f fVar = new C5969f();
        JsonWriter g = this.f21031a.m5364g(new OutputStreamWriter(new Buffer(fVar), f21030d));
        this.f21032b.mo3802b(g, obj);
        g.close();
        return new RequestBody(f21029c, fVar.m2125n0());
    }
}
