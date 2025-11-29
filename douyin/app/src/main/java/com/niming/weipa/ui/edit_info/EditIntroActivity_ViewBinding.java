package com.niming.weipa.ui.edit_info;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.niming.framework.widget.TitleView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class EditIntroActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private EditIntroActivity f8482b;

    @UiThread
    public EditIntroActivity_ViewBinding(EditIntroActivity editIntroActivity) {
        this(editIntroActivity, editIntroActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        EditIntroActivity editIntroActivity = this.f8482b;
        if (editIntroActivity != null) {
            this.f8482b = null;
            editIntroActivity.title_view = null;
            editIntroActivity.etEditProfileIntro = null;
            editIntroActivity.tvTextNum = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public EditIntroActivity_ViewBinding(EditIntroActivity editIntroActivity, View view) {
        this.f8482b = editIntroActivity;
        editIntroActivity.title_view = (TitleView) e.c(view, R.id.title_view, "field 'title_view'", TitleView.class);
        editIntroActivity.etEditProfileIntro = (EditText) e.c(view, R.id.etEditProfileIntro, "field 'etEditProfileIntro'", EditText.class);
        editIntroActivity.tvTextNum = (TextView) e.c(view, R.id.tvTextNum, "field 'tvTextNum'", TextView.class);
    }
}
