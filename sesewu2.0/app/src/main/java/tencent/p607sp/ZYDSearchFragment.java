package tencent.p607sp;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* renamed from: tencent.sp.o */
/* loaded from: classes.dex */
public final class ZYDSearchFragment implements TextWatcher {
    public final /* synthetic */ C5379p this$0;

    public ZYDSearchFragment(C5379p pVar) {
        this.this$0 = pVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C5379p pVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C5379p.f20394n0;
                ((RecyclerView) pVar.m3449e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) pVar.m3449e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                pVar.m3446h1();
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
