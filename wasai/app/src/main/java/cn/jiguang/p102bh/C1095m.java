package cn.jiguang.p102bh;

/* renamed from: cn.jiguang.bh.m */
/* loaded from: classes.dex */
public class C1095m extends AbstractC1090i {

    /* renamed from: e */
    private int f5796e;

    /* renamed from: f */
    private int f5797f;

    /* renamed from: g */
    private int f5798g;

    /* renamed from: h */
    private C1088g f5799h;

    @Override // cn.jiguang.p102bh.AbstractC1090i
    /* renamed from: a */
    void mo20010a(C1083b bVar) {
        this.f5796e = bVar.m20118g();
        this.f5797f = bVar.m20118g();
        this.f5798g = bVar.m20118g();
        this.f5799h = new C1088g(bVar);
    }

    @Override // cn.jiguang.p102bh.AbstractC1090i
    /* renamed from: a */
    void mo20009a(C1084c cVar, C1080a aVar, boolean z) {
        cVar.m20107c(this.f5796e);
        cVar.m20107c(this.f5797f);
        cVar.m20107c(this.f5798g);
        this.f5799h.m20075a(cVar, (C1080a) null, z);
    }

    @Override // cn.jiguang.p102bh.AbstractC1090i
    /* renamed from: b */
    String mo20008b() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f5796e + " ");
        stringBuffer.append(this.f5797f + " ");
        stringBuffer.append(this.f5798g + " ");
        stringBuffer.append(this.f5799h);
        return stringBuffer.toString();
    }

    /* renamed from: j */
    public int m20007j() {
        return this.f5798g;
    }

    /* renamed from: k */
    public C1088g m20006k() {
        return this.f5799h;
    }
}
