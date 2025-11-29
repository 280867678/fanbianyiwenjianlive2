package tencent.p327jo;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.jo.k */
/* loaded from: classes.dex */
public final class XiaoZhuSearchFragment implements TextWatcher {
    public final /* synthetic */ C2772l this$0;

    public XiaoZhuSearchFragment(C2772l lVar) {
        this.this$0 = lVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C2772l lVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C2772l.f12003n0;
                ((RecyclerView) lVar.m7696e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) lVar.m7696e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                lVar.m7693h1();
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
