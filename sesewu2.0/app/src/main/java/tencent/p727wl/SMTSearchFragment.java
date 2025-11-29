package tencent.p727wl;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.wl.m */
/* loaded from: classes.dex */
public final class SMTSearchFragment implements TextWatcher {
    public final /* synthetic */ C6244n this$0;

    public SMTSearchFragment(C6244n nVar) {
        this.this$0 = nVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C6244n nVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C6244n.f23812o0;
                ((RecyclerView) nVar.m1769e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) nVar.m1769e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                nVar.m1766h1();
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
