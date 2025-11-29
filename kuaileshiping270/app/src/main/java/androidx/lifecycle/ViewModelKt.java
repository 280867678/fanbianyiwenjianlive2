package androidx.lifecycle;

import com.google.android.exoplayer2.util.AbstractC2056xz;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.l00;
import com.google.android.exoplayer2.util.t10;

/* loaded from: classes3.dex */
public final class ViewModelKt {
    public static final String JOB_KEY = "androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY";

    public static final AbstractC2056xz getViewModelScope(ViewModel viewModel) {
        C1907tw.OooO0o0(viewModel, "$this$viewModelScope");
        AbstractC2056xz xzVar = (AbstractC2056xz) viewModel.getTag(JOB_KEY);
        if (xzVar != null) {
            return xzVar;
        }
        Object tagIfAbsent = viewModel.setTagIfAbsent(JOB_KEY, new CloseableCoroutineScope(t10.OooO0O0(null, 1, null).plus(l00.OooO0O0().OooOOOo())));
        C1907tw.OooO0Oo(tagIfAbsent, "setTagIfAbsent(\n        …Main.immediate)\n        )");
        return (AbstractC2056xz) tagIfAbsent;
    }
}
