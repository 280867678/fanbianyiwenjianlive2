package tencent.p541ql;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.ql.k */
/* loaded from: classes.dex */
public final class ShanQueSearchFragment implements TextWatcher {
    public final /* synthetic */ C4688l this$0;

    public ShanQueSearchFragment(C4688l lVar) {
        this.this$0 = lVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C4688l lVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C4688l.f18275n0;
                ((RecyclerView) lVar.m4494e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) lVar.m4494e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                lVar.m4491h1();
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
