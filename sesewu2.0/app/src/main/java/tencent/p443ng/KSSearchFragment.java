package tencent.p443ng;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.ng.j */
/* loaded from: classes.dex */
public final class KSSearchFragment implements TextWatcher {
    public final /* synthetic */ C3477k this$0;

    public KSSearchFragment(C3477k kVar) {
        this.this$0 = kVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C3477k kVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C3477k.f14862o0;
                ((RecyclerView) kVar.m6770e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) kVar.m6770e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                kVar.m6767h1();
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
