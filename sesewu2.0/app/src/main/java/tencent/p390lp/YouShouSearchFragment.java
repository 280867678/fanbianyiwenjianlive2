package tencent.p390lp;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.lp.n */
/* loaded from: classes.dex */
public final class YouShouSearchFragment implements TextWatcher {
    public final /* synthetic */ C3195o this$0;

    public YouShouSearchFragment(C3195o oVar) {
        this.this$0 = oVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C3195o oVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C3195o.f13549n0;
                ((RecyclerView) oVar.m7123e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) oVar.m7123e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                oVar.m7120h1();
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
