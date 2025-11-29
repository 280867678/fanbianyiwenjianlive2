package com.niming.weipa.p298ui.edit_info;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.niming.framework.widget.TitleView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.edit_info.EditNicknameActivity_ViewBinding */
/* loaded from: classes2.dex */
public class EditNicknameActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private EditNicknameActivity f29584b;

    /* renamed from: c */
    private View f29585c;

    @UiThread
    public EditNicknameActivity_ViewBinding(EditNicknameActivity editNicknameActivity) {
        this(editNicknameActivity, editNicknameActivity.getWindow().getDecorView());
    }

    @UiThread
    public EditNicknameActivity_ViewBinding(final EditNicknameActivity editNicknameActivity, View view) {
        this.f29584b = editNicknameActivity;
        editNicknameActivity.title_view = (TitleView) Utils.m34300b(view, R.id.title_view, "field 'title_view'", TitleView.class);
        editNicknameActivity.etEditNickname = (EditText) Utils.m34300b(view, R.id.etEditNickname, "field 'etEditNickname'", EditText.class);
        editNicknameActivity.tvTextNum = (TextView) Utils.m34300b(view, R.id.tvTextNum, "field 'tvTextNum'", TextView.class);
        View a = Utils.m34304a(view, (int) R.id.ivClear, "method 'onClick'");
        this.f29585c = a;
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
        EditNicknameActivity editNicknameActivity = this.f29584b;
        if (editNicknameActivity != null) {
            this.f29584b = null;
            editNicknameActivity.title_view = null;
            editNicknameActivity.etEditNickname = null;
            editNicknameActivity.tvTextNum = null;
            this.f29585c.setOnClickListener(null);
            this.f29585c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
