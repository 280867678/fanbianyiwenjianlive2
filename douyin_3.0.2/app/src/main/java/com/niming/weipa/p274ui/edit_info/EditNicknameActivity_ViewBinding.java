package com.niming.weipa.p274ui.edit_info;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;

/* renamed from: com.niming.weipa.ui.edit_info.EditNicknameActivity_ViewBinding */
/* loaded from: classes2.dex */
public class EditNicknameActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private EditNicknameActivity f27254b;

    /* renamed from: c */
    private View f27255c;

    @UiThread
    public EditNicknameActivity_ViewBinding(EditNicknameActivity editNicknameActivity) {
        this(editNicknameActivity, editNicknameActivity.getWindow().getDecorView());
    }

    @UiThread
    public EditNicknameActivity_ViewBinding(final EditNicknameActivity editNicknameActivity, View view) {
        this.f27254b = editNicknameActivity;
        editNicknameActivity.title_view = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'title_view'", TitleView.class);
        editNicknameActivity.etEditNickname = (EditText) Utils.m30443b(view, R.id.etEditNickname, "field 'etEditNickname'", EditText.class);
        editNicknameActivity.tvTextNum = (TextView) Utils.m30443b(view, R.id.tvTextNum, "field 'tvTextNum'", TextView.class);
        View a = Utils.m30447a(view, (int) R.id.ivClear, "method 'onClick'");
        this.f27255c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.edit_info.EditNicknameActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                editNicknameActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        EditNicknameActivity editNicknameActivity = this.f27254b;
        if (editNicknameActivity != null) {
            this.f27254b = null;
            editNicknameActivity.title_view = null;
            editNicknameActivity.etEditNickname = null;
            editNicknameActivity.tvTextNum = null;
            this.f27255c.setOnClickListener(null);
            this.f27255c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
