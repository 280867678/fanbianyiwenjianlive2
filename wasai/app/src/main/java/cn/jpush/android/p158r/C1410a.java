package cn.jpush.android.p158r;

import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import java.util.ArrayList;
import java.util.List;

/* renamed from: cn.jpush.android.r.a */
/* loaded from: classes.dex */
public class C1410a extends AbstractRunnableC1327e {

    /* renamed from: a */
    private final AbstractC1412a f6897a;

    /* renamed from: b */
    private String f6898b;

    /* renamed from: c */
    private volatile boolean f6899c;

    /* renamed from: d */
    private List<String> f6900d;

    /* renamed from: cn.jpush.android.r.a$a */
    /* loaded from: classes.dex */
    interface AbstractC1412a {
        /* renamed from: a */
        void mo18118a(String str);

        /* renamed from: a */
        void mo18117a(boolean z, int i);
    }

    public C1410a(final String str, AbstractC1412a aVar) {
        this.f6898b = str;
        this.f6897a = aVar;
        this.f6900d = new ArrayList<String>() { // from class: cn.jpush.android.r.a.1
            {
                add(str);
            }
        };
        this.f6526f = "InAppConnectThread";
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:24:0x00ce in {1, 12, 13, 14, 15, 19, 20, 23, 26, 28, 31, 34, 36, 37, 39, 40} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
    /* renamed from: a */
    public void mo17533a() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p158r.C1410a.mo17533a():void");
    }

    /* renamed from: b */
    public boolean m18170b() {
        return this.f6899c;
    }

    /* renamed from: c */
    public void m18169c() {
        Thread.currentThread().interrupt();
    }
}
