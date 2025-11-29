package tencent.p044ao;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.ao.l */
/* loaded from: classes.dex */
public final class XiaoHuangShuDSPSearchFragment implements TextWatcher {
    public final /* synthetic */ C0953m this$0;

    public XiaoHuangShuDSPSearchFragment(C0953m mVar) {
        this.this$0 = mVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C0953m mVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C0953m.f5611n0;
                ((RecyclerView) mVar.m9860e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) mVar.m9860e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                mVar.m9857h1();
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
