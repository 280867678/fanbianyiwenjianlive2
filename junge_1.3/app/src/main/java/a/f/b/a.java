package a.f.b;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: g  reason: collision with root package name */
    public int f705g;
    public int h;
    public a.f.a.h.a i;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // a.f.b.b
    public void b(AttributeSet attributeSet) {
        super.b(null);
        a.f.a.h.a aVar = new a.f.a.h.a();
        this.i = aVar;
        this.f709e = aVar;
        f();
    }

    public int getType() {
        return this.f705g;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.i.m0 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        if (r5 == 6) goto L_0x0029;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        if (r5 == 6) goto L_0x001f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setType(int r5) {
        /*
            r4 = this;
            r4.f705g = r5
            r4.h = r5
            android.content.res.Resources r5 = r4.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
            int r5 = r5.getLayoutDirection()
            r0 = 0
            r1 = 1
            if (r1 != r5) goto L_0x0016
            r5 = 1
            goto L_0x0017
        L_0x0016:
            r5 = 0
        L_0x0017:
            r2 = 6
            r3 = 5
            if (r5 == 0) goto L_0x0025
            int r5 = r4.f705g
            if (r5 != r3) goto L_0x0022
        L_0x001f:
            r4.h = r1
            goto L_0x002f
        L_0x0022:
            if (r5 != r2) goto L_0x002f
            goto L_0x0029
        L_0x0025:
            int r5 = r4.f705g
            if (r5 != r3) goto L_0x002c
        L_0x0029:
            r4.h = r0
            goto L_0x002f
        L_0x002c:
            if (r5 != r2) goto L_0x002f
            goto L_0x001f
        L_0x002f:
            a.f.a.h.a r5 = r4.i
            int r0 = r4.h
            r5.k0 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.b.a.setType(int):void");
    }
}
