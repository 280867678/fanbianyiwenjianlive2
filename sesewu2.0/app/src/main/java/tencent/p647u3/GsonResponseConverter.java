package tencent.p647u3;

import java.io.StringReader;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;

/* renamed from: tencent.u3.c */
/* loaded from: classes.dex */
public class GsonResponseConverter extends StringResponseConverter {

    /* renamed from: b */
    public final C4098j f21033b;

    /* renamed from: c */
    public final AbstractC4102z<?> f21034c;

    public GsonResponseConverter(C4098j jVar, AbstractC4102z<?> zVar) {
        this.f21033b = jVar;
        this.f21034c = zVar;
    }

    @Override // tencent.p647u3.StringResponseConverter
    /* renamed from: b */
    public Object mo3132b(String str) {
        StringReader stringReader = new StringReader(str);
        try {
            return this.f21034c.mo3803a(this.f21033b.m5365f(stringReader));
        } finally {
            stringReader.close();
        }
    }
}
