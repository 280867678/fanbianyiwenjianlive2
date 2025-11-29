package tencent.p647u3;

import java.io.StringReader;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;

/* renamed from: tencent.u3.a */
/* loaded from: classes.dex */
public class BaiduResponseConverter extends StringResponseConverter {

    /* renamed from: b */
    public final C4098j f21027b;

    /* renamed from: c */
    public final AbstractC4102z<?> f21028c;

    public BaiduResponseConverter(C4098j jVar, AbstractC4102z<?> zVar) {
        this.f21027b = jVar;
        this.f21028c = zVar;
    }

    @Override // tencent.p647u3.StringResponseConverter
    /* renamed from: b */
    public Object mo3132b(String str) {
        if (str.length() > 20) {
            str = str.substring(17, str.length() - 2);
        }
        StringReader stringReader = new StringReader(str);
        try {
            return this.f21028c.mo3803a(this.f21027b.m5365f(stringReader));
        } finally {
            stringReader.close();
        }
    }

    @Override // tencent.p647u3.StringResponseConverter
    /* renamed from: c */
    public String mo3131c() {
        return "GBK";
    }
}
