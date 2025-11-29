package com.tencent.wxop.stat.common;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.common.k */
/* loaded from: classes5.dex */
public class C13403k extends AbstractC13401i {

    /* renamed from: g */
    static final /* synthetic */ boolean f46892g = !C13400h.class.desiredAssertionStatus();

    /* renamed from: h */
    private static final byte[] f46893h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: i */
    private static final byte[] f46894i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: c */
    int f46895c;

    /* renamed from: d */
    public final boolean f46896d;

    /* renamed from: e */
    public final boolean f46897e;

    /* renamed from: f */
    public final boolean f46898f;

    /* renamed from: j */
    private final byte[] f46899j;

    /* renamed from: k */
    private int f46900k;

    /* renamed from: l */
    private final byte[] f46901l;

    public C13403k(int i, byte[] bArr) {
        this.f46885a = bArr;
        boolean z = true;
        this.f46896d = (i & 1) == 0;
        this.f46897e = (i & 2) == 0;
        this.f46898f = (i & 4) == 0 ? false : z;
        this.f46901l = (i & 8) == 0 ? f46893h : f46894i;
        this.f46899j = new byte[2];
        this.f46895c = 0;
        this.f46900k = this.f46897e ? 19 : -1;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
        */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00e1 -> B:22:0x008d). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m26259a(byte[] r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wxop.stat.common.C13403k.m26259a(byte[], int, int, boolean):boolean");
    }
}
