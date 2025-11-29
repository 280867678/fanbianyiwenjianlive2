package tencent.p201fm;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.fm.j */
/* loaded from: classes.dex */
public final class TianMeiFakeSearchFragment implements TextWatcher {
    public final /* synthetic */ C2029k this$0;

    public TianMeiFakeSearchFragment(C2029k kVar) {
        this.this$0 = kVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C2029k kVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C2029k.f9353n0;
                ((RecyclerView) kVar.m8557e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) kVar.m8557e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                kVar.m8555g1();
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
