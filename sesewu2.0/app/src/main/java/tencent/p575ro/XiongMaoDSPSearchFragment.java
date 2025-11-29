package tencent.p575ro;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.ro.l */
/* loaded from: classes.dex */
public final class XiongMaoDSPSearchFragment implements TextWatcher {
    public final /* synthetic */ C5229m this$0;

    public XiongMaoDSPSearchFragment(C5229m mVar) {
        this.this$0 = mVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C5229m mVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C5229m.f20036n0;
                ((RecyclerView) mVar.m3739e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) mVar.m3739e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                mVar.m3736h1();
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
