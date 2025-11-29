package tencent.p698vn;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.vn.j */
/* loaded from: classes.dex */
public final class XiangYaoDSPSearchFragment implements TextWatcher {
    public final /* synthetic */ C5939k this$0;

    public XiangYaoDSPSearchFragment(C5939k kVar) {
        this.this$0 = kVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C5939k kVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C5939k.f22714n0;
                ((RecyclerView) kVar.m2179e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) kVar.m2179e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                kVar.m2176h1();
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
