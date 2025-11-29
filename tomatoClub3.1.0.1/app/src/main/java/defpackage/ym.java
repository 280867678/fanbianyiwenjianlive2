package defpackage;

import android.support.annotation.FloatRange;
import android.view.ViewGroup;

/* compiled from: RefreshLayout.java */
/* renamed from: ym  reason: default package */
/* loaded from: classes2.dex */
public interface ym {
    ym a();

    ym a(@FloatRange(from = 1.0d, to = 10.0d) float f);

    ym a(int i);

    ym a(boolean z);

    ym b();

    ym b(boolean z);

    ym c(boolean z);

    ViewGroup getLayout();
}
