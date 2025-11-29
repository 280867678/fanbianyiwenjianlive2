package com;

import android.annotation.SuppressLint;
import android.content.Context;
import arm.jf;
import arm.m6;
import arm.q6;
import arm.t6;
import arm.u6;
import arm.v6;
import arm.ve;
import arm.we;
import arm.xe;
import arm.ye;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: ۢۖۖۢۢۢۢۢۢۖۖۖۖۢۢۢۢۢۖۖۢۢۖۖۖۖۢۖۢۖ */
/* renamed from: com.ou */
/* loaded from: classes6.dex */
public class C11197ou<TranscodeType> extends ve<t6<TranscodeType>> implements Cloneable {

    /* renamed from: A */
    public final Context f38326A;

    /* renamed from: B */
    public final ComponentCallbacks2C11272po f38327B;

    /* renamed from: C */
    public final Class<TranscodeType> f38328C;

    /* renamed from: D */
    public final C7986kI f38329D;

    /* renamed from: E */
    public v6<?, ? super TranscodeType> f38330E;

    /* renamed from: F */
    public Object f38331F;

    /* renamed from: G */
    public List<ye<TranscodeType>> f38332G;

    /* renamed from: H */
    public boolean f38333H = true;

    /* renamed from: I */
    public boolean f38334I;

    static {
        C12063tF tFVar = (C12063tF) ((C12063tF) ((C12063tF) new C12063tF().m34279a(AbstractC11198ov.f38336b)).m34281a(EnumC8499mm.LOW)).m34276a(true);
    }

    @SuppressLint({"CheckResult"})
    public C11197ou(m6 m6Var, u6 u6Var, Class<TranscodeType> cls, Context context) {
        this.f38327B = u6Var;
        this.f38328C = cls;
        this.f38326A = context;
        C7986kI kIVar = u6Var.f38564a.f26028c;
        AbstractC7635iA iAVar = kIVar.f26085f.get(cls);
        if (iAVar == null) {
            for (Map.Entry<Class<?>, v6<?, ?>> entry : kIVar.f26085f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    iAVar = (AbstractC7635iA) entry.getValue();
                }
            }
        }
        this.f38330E = iAVar == null ? C7986kI.f26079k : iAVar;
        this.f38329D = m6Var.f26028c;
        for (AbstractC11494sU sUVar : u6Var.f38573j) {
            if (sUVar != null) {
                if (this.f38332G == null) {
                    this.f38332G = new ArrayList();
                }
                this.f38332G.add(sUVar);
            }
        }
        m34267a((ve<?>) u6Var.m34051f());
    }

    /* renamed from: a */
    public t6<TranscodeType> m34267a(ve<?> veVar) {
        C11458rl.m33503a(veVar, "Argument must not be null");
        return (C11197ou) super.m34280a(veVar);
    }

    public AbstractC11196ot clone() {
        C11197ou ouVar = (C11197ou) super.clone();
        ouVar.f38330E = ouVar.f38330E.clone();
        return ouVar;
    }

    /* renamed from: clone  reason: collision with other method in class */
    public Object m73598clone() {
        C11197ou ouVar = (C11197ou) super.clone();
        ouVar.f38330E = ouVar.f38330E.clone();
        return ouVar;
    }

    /* renamed from: a */
    public final we m34264a(Object obj, jf<TranscodeType> jfVar, ye<TranscodeType> yeVar, xe xeVar, v6<?, ? super TranscodeType> v6Var, q6 q6Var, int i, int i2, ve<?> veVar, Executor executor) {
        return m34265a(obj, (AbstractC3476bQ) jfVar, (AbstractC11494sU) yeVar, veVar, xeVar, (AbstractC7635iA) v6Var, q6Var, i, i2, executor);
    }

    /* renamed from: a */
    public final <Y extends jf<TranscodeType>> Y m34269a(Y y, ye<TranscodeType> yeVar, ve<?> veVar, Executor executor) {
        C11458rl.m33503a(y, "Argument must not be null");
        if (this.f38334I) {
            we a = m34264a(new Object(), (AbstractC3476bQ) y, (AbstractC11494sU) yeVar, (xe) null, (AbstractC7635iA) this.f38330E, (q6) veVar.f38303d, veVar.f38310k, veVar.f38309j, veVar, executor);
            AbstractC2398aR c = y.m60334c();
            if (a.m67798a(c)) {
                if (!(!veVar.f38308i && c.m67799a())) {
                    C11458rl.m33503a(c, "Argument must not be null");
                    if (!c.isRunning()) {
                        c.m67796c();
                    }
                    return y;
                }
            }
            this.f38327B.m34058a((jf<?>) y);
            y.m60339a(a);
            this.f38327B.m34057a(y, a);
            return y;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public arm.kf<android.widget.ImageView, TranscodeType> m34270a(android.widget.ImageView r6) {
        /*
            r5 = this;
            com.C12065tH.m31492a()
            java.lang.String r0 = "Argument must not be null"
            com.C11458rl.m33503a(r6, r0)
            r0 = 2048(0x800, float:2.87E-42)
            boolean r0 = r5.m34287a(r0)
            r1 = 0
            if (r0 != 0) goto L78
            boolean r0 = r5.f38313n
            if (r0 == 0) goto L78
            android.widget.ImageView$ScaleType r0 = r6.getScaleType()
            if (r0 == 0) goto L78
            int[] r0 = com.C11195os.f38298a
            android.widget.ImageView$ScaleType r2 = r6.getScaleType()
            int r2 = r2.ordinal()
            r0 = r0[r2]
            r2 = 1
            switch(r0) {
                case 1: goto L65;
                case 2: goto L50;
                case 3: goto L3b;
                case 4: goto L3b;
                case 5: goto L3b;
                case 6: goto L2c;
                default: goto L2b;
            }
        L2b:
            goto L78
        L2c:
            com.ot r0 = r5.clone()
            if (r0 == 0) goto L3a
            com.aH r3 = com.AbstractC2388aH.f4492b
            com.tC r4 = new com.tC
            r4.<init>()
            goto L5d
        L3a:
            throw r1
        L3b:
            com.ot r0 = r5.clone()
            if (r0 == 0) goto L4f
            com.aH r3 = com.AbstractC2388aH.f4491a
            com.fe r4 = new com.fe
            r4.<init>()
            com.ot r0 = r0.m34285a(r3, r4)
            r0.f38324y = r2
            goto L79
        L4f:
            throw r1
        L50:
            com.ot r0 = r5.clone()
            if (r0 == 0) goto L64
            com.aH r3 = com.AbstractC2388aH.f4492b
            com.tC r4 = new com.tC
            r4.<init>()
        L5d:
            com.ot r0 = r0.m34285a(r3, r4)
            r0.f38324y = r2
            goto L79
        L64:
            throw r1
        L65:
            com.ot r0 = r5.clone()
            if (r0 == 0) goto L77
            com.aH r2 = com.AbstractC2388aH.f4493c
            com.sR r3 = new com.sR
            r3.<init>()
            com.ot r0 = r0.m34285a(r2, r3)
            goto L79
        L77:
            throw r1
        L78:
            r0 = r5
        L79:
            com.kI r2 = r5.f38329D
            java.lang.Class<TranscodeType> r3 = r5.f38328C
            com.fL r2 = r2.f26082c
            if (r2 == 0) goto Lbe
            java.lang.Class<android.graphics.Bitmap> r2 = android.graphics.Bitmap.class
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L8f
            com.cT r2 = new com.cT
            r2.<init>(r6)
            goto L9c
        L8f:
            java.lang.Class<android.graphics.drawable.Drawable> r2 = android.graphics.drawable.Drawable.class
            boolean r2 = r2.isAssignableFrom(r3)
            if (r2 == 0) goto La2
            com.eu r2 = new com.eu
            r2.<init>(r6)
        L9c:
            java.util.concurrent.Executor r6 = com.C11216pM.f38360a
            r5.m34269a(r2, r1, r0, r6)
            return r2
        La2:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unhandled class: "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = ", try .as*(Class).transcode(ResourceTranscoder)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        Lbe:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C11197ou.m34270a(android.widget.ImageView):com.cR");
    }

    /* renamed from: a */
    public t6<TranscodeType> m34266a(Object obj) {
        this.f38331F = obj;
        this.f38334I = true;
        return this;
    }

    /* renamed from: a */
    public final we m34265a(Object obj, jf<TranscodeType> jfVar, ye<TranscodeType> yeVar, ve<?> veVar, xe xeVar, v6<?, ? super TranscodeType> v6Var, q6 q6Var, int i, int i2, Executor executor) {
        Context context = this.f38326A;
        C7986kI kIVar = this.f38329D;
        return new C2400aT(context, kIVar, obj, this.f38331F, this.f38328C, veVar, i, i2, q6Var, jfVar, yeVar, this.f38332G, xeVar, kIVar.f26086g, v6Var.f25466a, executor);
    }
}
