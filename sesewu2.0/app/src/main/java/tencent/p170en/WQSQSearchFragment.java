package tencent.p170en;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.en.j */
/* loaded from: classes.dex */
public final class WQSQSearchFragment implements TextWatcher {
    public final /* synthetic */ C1786k this$0;

    public WQSQSearchFragment(C1786k kVar) {
        this.this$0 = kVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C1786k kVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C1786k.f8554o0;
                ((RecyclerView) kVar.m8875e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) kVar.m8875e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                kVar.m8872h1();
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
