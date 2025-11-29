package tencent.p065be;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.be.m */
/* loaded from: classes.dex */
public final class BLSearchFragment implements TextWatcher {
    public final /* synthetic */ C1069n this$0;

    public BLSearchFragment(C1069n nVar) {
        this.this$0 = nVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C1069n nVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C1069n.f6027n0;
                ((RecyclerView) nVar.m9672e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) nVar.m9672e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                nVar.m9669h1();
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
