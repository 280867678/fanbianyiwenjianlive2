package tencent.p386ll;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;

/* compiled from: SGSearchFragment.kt */
/* renamed from: tencent.ll.h */
/* loaded from: classes.dex */
public final class C3158h implements TextWatcher {
    public final /* synthetic */ C3159i this$0;

    public C3158h(C3159i iVar) {
        this.this$0 = iVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            C3159i iVar = this.this$0;
            if (editable.toString().length() == 0) {
                int i = C3159i.f13489p0;
                ((RecyclerView) iVar.m7137e1(R.id.lt_rv_search_result)).setVisibility(4);
                ((RecyclerView) iVar.m7137e1(R.id.lt_rv_search_tui_jian)).setVisibility(0);
                iVar.m7135g1();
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
