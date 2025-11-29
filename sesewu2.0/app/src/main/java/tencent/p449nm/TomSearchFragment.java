package tencent.p449nm;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.nm.j */
/* loaded from: classes.dex */
public final class TomSearchFragment implements TextWatcher {
    public final /* synthetic */ C3522k this$0;

    public TomSearchFragment(C3522k kVar) {
        this.this$0 = kVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C3522k kVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C3522k.f14951n0;
                ((RecyclerView) kVar.m6721e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) kVar.m6721e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                kVar.m6718h1();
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
