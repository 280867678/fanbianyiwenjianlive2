package tencent.p204fp;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.fp.o */
/* loaded from: classes.dex */
public final class YTSearchFragment implements TextWatcher {
    public final /* synthetic */ C2049p this$0;

    public YTSearchFragment(C2049p pVar) {
        this.this$0 = pVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C2049p pVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C2049p.f9385n0;
                ((RecyclerView) pVar.m8539e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) pVar.m8539e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                pVar.m8536h1();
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
