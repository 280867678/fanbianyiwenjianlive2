package tencent.p145du;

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

/* renamed from: tencent.du.b */
/* loaded from: classes.dex */
public final class GsonRequestBodyConverter<T> implements Converter<T, AbstractC2790h0> {

    /* renamed from: c */
    public static final MediaType f8098c = MediaType.m7569b("application/json; charset=UTF-8");

    /* renamed from: d */
    public static final Charset f8099d = Charset.forName("UTF-8");

    /* renamed from: a */
    public final C4098j f8100a;

    /* renamed from: b */
    public final AbstractC4102z<T> f8101b;

    public GsonRequestBodyConverter(C4098j jVar, AbstractC4102z<T> zVar) {
        this.f8100a = jVar;
        this.f8101b = zVar;
    }

    @Override // tencent.p081bu.Converter
    /* renamed from: a */
    public AbstractC2790h0 mo2205a(Object obj) {
        C5969f fVar = new C5969f();
        JsonWriter g = this.f8100a.m5364g(new OutputStreamWriter(new Buffer(fVar), f8099d));
        this.f8101b.mo3802b(g, obj);
        g.close();
        return new RequestBody(f8098c, fVar.m2125n0());
    }
}
