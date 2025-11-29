package tencent.p539qj;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.qj.l */
/* loaded from: classes.dex */
public final class NingMengSearchFragment implements TextWatcher {
    public final /* synthetic */ C4660m this$0;

    public NingMengSearchFragment(C4660m mVar) {
        this.this$0 = mVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C4660m mVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C4660m.f18212n0;
                ((RecyclerView) mVar.m4505e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) mVar.m4505e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                mVar.m4502h1();
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
