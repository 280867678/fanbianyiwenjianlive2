package tencent.p136dl;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.dl.n */
/* loaded from: classes.dex */
public final class RiYeSearchFragment implements TextWatcher {
    public final /* synthetic */ C1638o this$0;

    public RiYeSearchFragment(C1638o oVar) {
        this.this$0 = oVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C1638o oVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C1638o.f7996n0;
                ((RecyclerView) oVar.m9036e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) oVar.m9036e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                oVar.m9033h1();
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
