package tencent.p163eg;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.eg.m */
/* loaded from: classes.dex */
public final class KHSearchFragment implements TextWatcher {
    public final /* synthetic */ C1760n this$0;

    public KHSearchFragment(C1760n nVar) {
        this.this$0 = nVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C1760n nVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C1760n.f8500n0;
                ((RecyclerView) nVar.m8885e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) nVar.m8885e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                nVar.m8882h1();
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
