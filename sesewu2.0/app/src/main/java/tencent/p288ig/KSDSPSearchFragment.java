package tencent.p288ig;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.ig.k */
/* loaded from: classes.dex */
public final class KSDSPSearchFragment implements TextWatcher {
    public final /* synthetic */ C2435l this$0;

    public KSDSPSearchFragment(C2435l lVar) {
        this.this$0 = lVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C2435l lVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C2435l.f10874n0;
                ((RecyclerView) lVar.m8114e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) lVar.m8114e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                lVar.m8111h1();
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
