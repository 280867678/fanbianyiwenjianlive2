package tencent.p413mh;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.mh.r */
/* loaded from: classes.dex */
public final class LSJSearchFragment implements TextWatcher {
    public final /* synthetic */ C3259s this$0;

    public LSJSearchFragment(C3259s sVar) {
        this.this$0 = sVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C3259s sVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C3259s.f13879o0;
                ((RecyclerView) sVar.m7022e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) sVar.m7022e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                sVar.m7019h1();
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
