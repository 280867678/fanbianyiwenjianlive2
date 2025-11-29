package tencent.p797yt;

import tencent.p053b2.FileCharsetDetector;

/* renamed from: tencent.yt.h */
/* loaded from: classes.dex */
public class C7096h {

    /* renamed from: a */
    public AbstractC7113y[] f26697a;

    /* renamed from: b */
    public AbstractC7100l[] f26698b;

    /* renamed from: f */
    public int f26702f;

    /* renamed from: g */
    public int f26703g;

    /* renamed from: k */
    public AbstractC7105q f26707k;

    /* renamed from: c */
    public C7099k f26699c = new C7099k();

    /* renamed from: d */
    public byte[] f26700d = new byte[16];

    /* renamed from: e */
    public int[] f26701e = new int[16];

    /* renamed from: j */
    public boolean f26706j = true;

    /* renamed from: i */
    public boolean f26705i = true;

    /* renamed from: h */
    public boolean f26704h = false;

    public C7096h() {
        this.f26697a = null;
        this.f26698b = null;
        this.f26697a = new AbstractC7113y[]{new C7112x(), new C7109u(), new C7097i(), new C7107s(), new C7098j(), new C7108t(), new C7094f(), new C7101m(), new C7103o(), new C7102n(), new C7106r(), new C7104p(), new C7095g(), new C7110v(), new C7111w()};
        this.f26698b = new AbstractC7100l[]{null, null, new C7090b(), null, new C7091c(), null, new C7089a(), new C7092d(), new C7093e(), null, null, null, null, null, null};
        int length = this.f26697a.length;
        this.f26703g = length;
        this.f26702f = length;
        for (int i = 0; i < this.f26702f; i++) {
            this.f26700d[i] = 0;
            this.f26701e[i] = i;
        }
        this.f26699c.m483b();
        this.f26707k = null;
    }

    /* renamed from: a */
    public void m486a(String str) {
        AbstractC7105q qVar = this.f26707k;
        if (qVar != null) {
            FileCharsetDetector aVar = FileCharsetDetector.this;
            aVar.f5717b = str;
            aVar.f5716a = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c2, code lost:
        if ((r12.f26699c.f26716a > 1) == false) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d3  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m485b(byte[] r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p797yt.C7096h.m485b(byte[], int, boolean):void");
    }
}
