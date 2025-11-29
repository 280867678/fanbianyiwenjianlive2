package tencent.p692vh;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.vh.n */
/* loaded from: classes.dex */
public final class LTSearchFragment implements TextWatcher {
    public final /* synthetic */ C5890o this$0;

    public LTSearchFragment(C5890o oVar) {
        this.this$0 = oVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C5890o oVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C5890o.f22633q0;
                ((RecyclerView) oVar.m2204e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) oVar.m2204e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                oVar.m2201h1();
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
