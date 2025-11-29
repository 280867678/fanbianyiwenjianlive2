package tencent.p790ym;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.ym.j */
/* loaded from: classes.dex */
public final class WoWoSearchFragment implements TextWatcher {
    public final /* synthetic */ C7067k this$0;

    public WoWoSearchFragment(C7067k kVar) {
        this.this$0 = kVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C7067k kVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C7067k.f26615n0;
                ((RecyclerView) kVar.m512e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) kVar.m512e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                kVar.m509h1();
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
