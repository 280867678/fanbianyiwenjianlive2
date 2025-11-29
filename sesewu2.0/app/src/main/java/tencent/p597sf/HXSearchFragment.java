package tencent.p597sf;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.sf.n */
/* loaded from: classes.dex */
public final class HXSearchFragment implements TextWatcher {
    public final /* synthetic */ C5307o this$0;

    public HXSearchFragment(C5307o oVar) {
        this.this$0 = oVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C5307o oVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C5307o.f20262n0;
                ((RecyclerView) oVar.m3513e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) oVar.m3513e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                oVar.m3510h1();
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
