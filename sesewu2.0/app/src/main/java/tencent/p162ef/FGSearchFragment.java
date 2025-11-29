package tencent.p162ef;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.ef.m */
/* loaded from: classes.dex */
public final class FGSearchFragment implements TextWatcher {
    public final /* synthetic */ C1747n this$0;

    public FGSearchFragment(C1747n nVar) {
        this.this$0 = nVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C1747n nVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C1747n.f8481n0;
                ((RecyclerView) nVar.m8889e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) nVar.m8889e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                nVar.m8886h1();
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
