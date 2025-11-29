package b.c.a.a;

import android.text.Editable;
import android.text.TextWatcher;
import com.junge.algorithmAide.Activity.LogListViewActivity;

/* loaded from: classes.dex */
public class r implements TextWatcher {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LogListViewActivity f2584b;

    public r(LogListViewActivity logListViewActivity) {
        this.f2584b = logListViewActivity;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        try {
            this.f2584b.y(editable.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
