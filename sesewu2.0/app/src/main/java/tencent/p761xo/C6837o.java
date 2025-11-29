package tencent.p761xo;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* compiled from: YaBoSearchFragment.kt */
/* renamed from: tencent.xo.o */
/* loaded from: classes.dex */
public final class C6837o implements TextWatcher {
    public final /* synthetic */ YaBoSearchFragment this$0;

    public C6837o(YaBoSearchFragment nVar) {
        this.this$0 = nVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            YaBoSearchFragment nVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = YaBoSearchFragment.f25563p0;
                ((RecyclerView) nVar.m1220e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) nVar.m1220e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                nVar.m1217h1();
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
