package tencent.p660ug;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.ug.j */
/* loaded from: classes.dex */
public final class KuaiGouSearchFragment implements TextWatcher {
    public final /* synthetic */ C5601k this$0;

    public KuaiGouSearchFragment(C5601k kVar) {
        this.this$0 = kVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C5601k kVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C5601k.f21391n0;
                ((RecyclerView) kVar.m3045e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) kVar.m3045e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                kVar.m3042h1();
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
