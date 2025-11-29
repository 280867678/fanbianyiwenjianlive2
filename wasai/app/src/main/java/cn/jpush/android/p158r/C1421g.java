package cn.jpush.android.p158r;

import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;

/* renamed from: cn.jpush.android.r.g */
/* loaded from: classes.dex */
public class C1421g extends AbstractRunnableC1327e {

    /* renamed from: a */
    private String f6941a;

    /* renamed from: b */
    private int f6942b;

    /* renamed from: c */
    private int f6943c;

    /* renamed from: d */
    private int f6944d;

    /* renamed from: e */
    private String f6945e;

    /* renamed from: g */
    private String f6946g;

    /* renamed from: h */
    private AbstractC1422a f6947h;

    /* renamed from: i */
    private volatile boolean f6948i;

    /* renamed from: j */
    private volatile boolean f6949j;

    /* renamed from: k */
    private volatile boolean f6950k;

    /* renamed from: l */
    private boolean f6951l;

    /* renamed from: m */
    private int f6952m;

    /* renamed from: cn.jpush.android.r.g$a */
    /* loaded from: classes.dex */
    interface AbstractC1422a {
        /* renamed from: a */
        void mo18105a(int i);

        /* renamed from: a */
        void mo18104a(int i, int i2, boolean z);

        /* renamed from: a */
        void mo18103a(int i, String str);

        /* renamed from: b */
        void mo18102b(int i);

        /* renamed from: c */
        void mo18101c(int i);

        /* renamed from: d */
        void mo18100d(int i);
    }

    public C1421g(C1416d dVar, int i, int i2, int i3, AbstractC1422a aVar) {
        this.f6526f = "InAppDownloadThread";
        this.f6941a = dVar.f6912b;
        this.f6942b = i;
        this.f6943c = i2;
        this.f6944d = i3;
        this.f6946g = dVar.m18157a();
        this.f6945e = dVar.m18155b();
        this.f6947h = aVar;
        this.f6951l = dVar.f6922l && dVar.f6921k;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:46:0x011e
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
    /* renamed from: a */
    public void mo17533a() {
        /*
            Method dump skipped, instructions count: 937
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p158r.C1421g.mo17533a():void");
    }

    /* renamed from: b */
    public void m18111b() {
        Logger.m18398d("InAppDownloadThread", "[pause], index: " + this.f6942b);
        this.f6948i = true;
    }

    /* renamed from: c */
    public void m18110c() {
        Logger.m18398d("InAppDownloadThread", "[resume], index: " + this.f6942b);
        this.f6948i = false;
    }

    /* renamed from: d */
    public void m18109d() {
        Logger.m18398d("InAppDownloadThread", "[cancel], index: " + this.f6942b);
        this.f6949j = true;
        Thread.currentThread().interrupt();
    }

    /* renamed from: e */
    public boolean m18108e() {
        return this.f6952m == 3;
    }

    /* renamed from: f */
    public boolean m18107f() {
        return this.f6952m == 4;
    }

    /* renamed from: g */
    public void m18106g() {
        Logger.m18398d("InAppDownloadThread", "[cancelByError], index: " + this.f6942b);
        this.f6950k = true;
        Thread.currentThread().interrupt();
    }
}
