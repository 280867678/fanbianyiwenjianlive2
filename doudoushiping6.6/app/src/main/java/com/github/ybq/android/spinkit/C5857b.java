package com.github.ybq.android.spinkit;

import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.github.ybq.android.spinkit.p187c.C5877a;
import com.github.ybq.android.spinkit.p187c.C5879b;
import com.github.ybq.android.spinkit.p187c.C5881c;
import com.github.ybq.android.spinkit.p187c.C5884d;
import com.github.ybq.android.spinkit.p187c.C5886e;
import com.github.ybq.android.spinkit.p187c.C5888f;
import com.github.ybq.android.spinkit.p187c.C5890g;
import com.github.ybq.android.spinkit.p187c.C5891h;
import com.github.ybq.android.spinkit.p187c.C5892i;
import com.github.ybq.android.spinkit.p187c.C5893j;
import com.github.ybq.android.spinkit.p187c.C5894k;
import com.github.ybq.android.spinkit.p187c.C5895l;
import com.github.ybq.android.spinkit.p187c.C5896m;
import com.github.ybq.android.spinkit.p187c.C5898n;
import com.github.ybq.android.spinkit.p187c.C5900o;

/* renamed from: com.github.ybq.android.spinkit.b */
/* loaded from: classes4.dex */
public class C5857b {
    /* renamed from: a */
    public static AbstractC5864f m51380a(Style style) {
        switch (style) {
            case ROTATING_PLANE:
                return new C5895l();
            case DOUBLE_BOUNCE:
                return new C5884d();
            case WAVE:
                return new C5900o();
            case WANDERING_CUBES:
                return new C5898n();
            case PULSE:
                return new C5892i();
            case CHASING_DOTS:
                return new C5877a();
            case THREE_BOUNCE:
                return new C5896m();
            case CIRCLE:
                return new C5879b();
            case CUBE_GRID:
                return new C5881c();
            case FADING_CIRCLE:
                return new C5886e();
            case FOLDING_CUBE:
                return new C5888f();
            case ROTATING_CIRCLE:
                return new C5894k();
            case MULTIPLE_PULSE:
                return new C5890g();
            case PULSE_RING:
                return new C5893j();
            case MULTIPLE_PULSE_RING:
                return new C5891h();
            default:
                return null;
        }
    }
}
