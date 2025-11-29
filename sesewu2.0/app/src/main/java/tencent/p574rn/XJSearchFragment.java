package tencent.p574rn;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.rn.n */
/* loaded from: classes.dex */
public final class XJSearchFragment implements TextWatcher {
    public final /* synthetic */ C5217o this$0;

    public XJSearchFragment(C5217o oVar) {
        this.this$0 = oVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C5217o oVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C5217o.f20018n0;
                ((RecyclerView) oVar.m3743e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) oVar.m3743e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                oVar.m3740h1();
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
