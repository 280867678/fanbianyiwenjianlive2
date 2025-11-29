package tencent.p465o7;

import java.io.IOException;
import tencent.p465o7.AbstractC3974u7;
import tencent.p465o7.C3914q7;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.q7 */
/* loaded from: classes.dex */
public class C3914q7<MessageType extends AbstractC3974u7<MessageType, BuilderType>, BuilderType extends C3914q7<MessageType, BuilderType>> extends AbstractC3823k6<MessageType, BuilderType> {

    /* renamed from: a */
    public final AbstractC3974u7 f16028a;

    /* renamed from: b */
    public AbstractC3974u7 f16029b;

    /* renamed from: c */
    public boolean f16030c = false;

    public C3914q7(MessageType messagetype) {
        this.f16028a = messagetype;
        this.f16029b = (AbstractC3974u7) messagetype.mo5488r(4, null, null);
    }

    @Override // tencent.p465o7.AbstractC4020x8
    /* renamed from: a */
    public final /* synthetic */ AbstractC4005w8 mo5554a() {
        return this.f16028a;
    }

    /* renamed from: f */
    public final C3914q7 clone() {
        C3914q7 q7Var = (C3914q7) this.f16028a.mo5488r(5, null, null);
        q7Var.m5791g(m5788j());
        return q7Var;
    }

    /* renamed from: g */
    public final C3914q7 m5791g(AbstractC3974u7 u7Var) {
        if (this.f16030c) {
            m5787k();
            this.f16030c = false;
        }
        AbstractC3974u7 u7Var2 = this.f16029b;
        C3721d9.f15614c.m6298a(u7Var2.getClass()).mo5457d(u7Var2, u7Var);
        return this;
    }

    /* renamed from: h */
    public final C3914q7 m5790h(byte[] bArr, int i, int i2, C3764g7 g7Var) {
        if (this.f16030c) {
            m5787k();
            this.f16030c = false;
        }
        try {
            C3721d9.f15614c.m6298a(this.f16029b.getClass()).mo5456e(this.f16029b, bArr, 0, i2, new C3883o6(g7Var));
            return this;
        } catch (IndexOutOfBoundsException unused) {
            throw C3705c8.m6308d();
        } catch (C3705c8 e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
        if (r3 != false) goto L11;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final MessageType m5789i() {
        /*
            r5 = this;
            tencent.o7.u7 r0 = r5.m5788j()
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r0.mo5488r(r1, r2, r2)
            java.lang.Byte r3 = (java.lang.Byte) r3
            byte r3 = r3.byteValue()
            if (r3 != r1) goto L13
            goto L2e
        L13:
            if (r3 == 0) goto L2f
            tencent.o7.d9 r3 = tencent.p465o7.C3721d9.f15614c
            java.lang.Class r4 = r0.getClass()
            tencent.o7.g9 r3 = r3.m6298a(r4)
            boolean r3 = r3.mo5453h(r0)
            if (r1 == r3) goto L27
            r1 = r2
            goto L28
        L27:
            r1 = r0
        L28:
            r4 = 2
            r0.mo5488r(r4, r1, r2)
            if (r3 == 0) goto L2f
        L2e:
            return r0
        L2f:
            tencent.o7.t9 r0 = new tencent.o7.t9
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C3914q7.m5789i():tencent.o7.u7");
    }

    /* renamed from: j */
    public MessageType m5788j() {
        if (this.f16030c) {
            return (MessageType) this.f16029b;
        }
        AbstractC3974u7 u7Var = this.f16029b;
        C3721d9.f15614c.m6298a(u7Var.getClass()).mo5459b(u7Var);
        this.f16030c = true;
        return (MessageType) this.f16029b;
    }

    /* renamed from: k */
    public void m5787k() {
        AbstractC3974u7 u7Var = (AbstractC3974u7) this.f16029b.mo5488r(4, null, null);
        C3721d9.f15614c.m6298a(u7Var.getClass()).mo5457d(u7Var, this.f16029b);
        this.f16029b = u7Var;
    }
}
