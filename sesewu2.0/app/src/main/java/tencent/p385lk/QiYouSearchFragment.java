package tencent.p385lk;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.lk.n */
/* loaded from: classes.dex */
public final class QiYouSearchFragment implements TextWatcher {
    public final /* synthetic */ C3151o this$0;

    public QiYouSearchFragment(C3151o oVar) {
        this.this$0 = oVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C3151o oVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C3151o.f13475n0;
                ((RecyclerView) oVar.m7141e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) oVar.m7141e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                oVar.m7138h1();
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
