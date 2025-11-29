package androidx.core.p003os;

import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.C1872sw;
import com.google.android.exoplayer2.util.C1907tw;

/* renamed from: androidx.core.os.TraceKt */
/* loaded from: classes3.dex */
public final class TraceKt {
    public static final <T> T trace(String str, AbstractC1618lv<? extends T> lvVar) {
        C1907tw.OooO0o0(str, "sectionName");
        C1907tw.OooO0o0(lvVar, "block");
        TraceCompat.beginSection(str);
        try {
            return lvVar.invoke();
        } finally {
            C1872sw.OooO0O0(1);
            TraceCompat.endSection();
            C1872sw.OooO00o(1);
        }
    }
}
