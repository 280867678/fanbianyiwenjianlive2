package tencent.p230gk;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.gk.l */
/* loaded from: classes.dex */
public final class QiuKuiSearchFragment implements TextWatcher {
    public final /* synthetic */ C2178m this$0;

    public QiuKuiSearchFragment(C2178m mVar) {
        this.this$0 = mVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C2178m mVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C2178m.f9918o0;
                ((RecyclerView) mVar.m8404e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) mVar.m8404e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                mVar.m8401h1();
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
