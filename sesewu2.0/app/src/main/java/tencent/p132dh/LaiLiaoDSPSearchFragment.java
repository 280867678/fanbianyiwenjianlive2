package tencent.p132dh;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.dh.o */
/* loaded from: classes.dex */
public final class LaiLiaoDSPSearchFragment implements TextWatcher {
    public final /* synthetic */ C1597p this$0;

    public LaiLiaoDSPSearchFragment(C1597p pVar) {
        this.this$0 = pVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C1597p pVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C1597p.f7929n0;
                ((RecyclerView) pVar.m9050e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) pVar.m9050e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                pVar.m9047h1();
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
