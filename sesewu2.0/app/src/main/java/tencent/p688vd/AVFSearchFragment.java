package tencent.p688vd;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.vd.n */
/* loaded from: classes.dex */
public final class AVFSearchFragment implements TextWatcher {
    public final /* synthetic */ C5870o this$0;

    public AVFSearchFragment(C5870o oVar) {
        this.this$0 = oVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C5870o oVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C5870o.f22585o0;
                ((RecyclerView) oVar.m2225e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) oVar.m2225e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                oVar.m2222h1();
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
