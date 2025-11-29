package p007b.p012b.p013a.p016c.p019c;

import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.net.URLDecoder;
import java.util.regex.Matcher;
import p007b.p012b.p013a.AbstractC0705l;
import p007b.p012b.p013a.C0601K;
import p007b.p012b.p013a.p016c.C0642b;
import p007b.p012b.p013a.p016c.p017a.AbstractC0627a;
import p007b.p012b.p013a.p016c.p019c.C0670q;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.c.c.g */
public class C0660g extends C0670q.AbstractC0671a {

    /* renamed from: C */
    public final /* synthetic */ AbstractC0705l f238C;

    /* renamed from: D */
    public final /* synthetic */ C0661h f239D;

    /* renamed from: r */
    public C0670q.AbstractC0671a f240r = this;

    /* renamed from: s */
    public AbstractC0676s f241s;

    /* renamed from: t */
    public String f242t;

    /* renamed from: u */
    public String f243u;

    /* renamed from: v */
    public boolean f244v;

    /* renamed from: w */
    public boolean f245w;

    /* renamed from: x */
    public C0668o f246x;

    /* renamed from: y */
    public boolean f247y;

    /* renamed from: z */
    public boolean f248z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0660g(C0661h hVar, AbstractC0705l lVar) {
        super(hVar.f249a);
        this.f239D = hVar;
        this.f238C = lVar;
        new RunnableC0655b(this);
        new C0656c(this);
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0666m
    /* renamed from: a */
    public AbstractC0627a mo11355a(C0642b bVar) {
        String[] split = mo11379l().split(ConstantUtils.PLACEHOLDER_STR_ONE);
        this.f242t = split[1];
        this.f243u = URLDecoder.decode(this.f242t.split("\\?")[0]);
        this.f261n = split[0];
        C0670q.C0674d a = this.f239D.f249a.mo11399a(this.f261n, this.f243u);
        if (a == null) {
            return null;
        }
        Matcher matcher = a.f283c;
        this.f241s = a.f284d;
        AbstractC0654a aVar = a.f285e;
        if (aVar == null) {
            return null;
        }
        return aVar.mo11351a(bVar);
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0603a, p007b.p012b.p013a.p016c.p019c.AbstractC0666m
    /* renamed from: a */
    public void mo11271a(Exception exc) {
        this.f245w = true;
        super.mo11271a(exc);
        this.f258j.mo11373a(new C0659f(this));
        if (exc != null) {
            this.f258j.close();
            return;
        }
        mo11359o();
        if (mo11378k().mo11314h() && !this.f248z) {
            mo11360p();
        }
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0666m
    /* renamed from: b */
    public AbstractC0627a mo11356b(C0642b bVar) {
        return this.f239D.f249a.mo11361a(bVar);
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0663j
    public String getPath() {
        return this.f243u;
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0666m
    /* renamed from: m */
    public void mo11358m() {
        C0642b i = mo11372i();
        if (this.f247y || !"100-continue".equals(i.mo11333b("Expect"))) {
            this.f246x = new C0658e(this, this.f238C, this);
            this.f248z = this.f239D.f249a.mo11369b(this, this.f246x);
            if (!this.f248z) {
                if (this.f241s == null) {
                    this.f246x.mo11384a(TbsListener.ErrorCode.INFO_DISABLE_X5);
                    this.f246x.end();
                } else if (!mo11378k().mo11314h() || this.f245w) {
                    mo11360p();
                }
            }
        } else {
            pause();
            C0601K.m95a(this.f258j, "HTTP/1.1 100 Continue\r\n\r\n".getBytes(), new C0657d(this));
        }
    }

    /* renamed from: o */
    public final void mo11359o() {
        if (this.f245w && this.f244v && !this.f239D.f249a.mo11367a((AbstractC0667n) this.f246x)) {
            if (this.f239D.f249a.mo11366a(this.f240r, this.f246x)) {
                this.f239D.mo11274a(this.f238C);
            } else {
                this.f238C.close();
            }
        }
    }

    /* renamed from: p */
    public void mo11360p() {
        this.f239D.f249a.mo11364a(this.f241s, this, this.f246x);
    }
}
