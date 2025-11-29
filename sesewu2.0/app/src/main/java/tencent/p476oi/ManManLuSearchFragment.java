package tencent.p476oi;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.oi.p */
/* loaded from: classes.dex */
public final class ManManLuSearchFragment implements TextWatcher {
    public final /* synthetic */ C4163q this$0;

    public ManManLuSearchFragment(C4163q qVar) {
        this.this$0 = qVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C4163q qVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C4163q.f16465o0;
                ((RecyclerView) qVar.m5321e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) qVar.m5321e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                qVar.m5318h1();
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
