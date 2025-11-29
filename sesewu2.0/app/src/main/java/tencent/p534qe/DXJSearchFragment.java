package tencent.p534qe;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.qe.k */
/* loaded from: classes.dex */
public final class DXJSearchFragment implements TextWatcher {
    public final /* synthetic */ C4613l this$0;

    public DXJSearchFragment(C4613l lVar) {
        this.this$0 = lVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C4613l lVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C4613l.f18140n0;
                ((RecyclerView) lVar.m4544e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) lVar.m4544e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                lVar.m4541h1();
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
