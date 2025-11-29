package com.niming.weipa.p298ui.edit_info;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.TitleView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.edit_info.EditIntroActivity_ViewBinding */
/* loaded from: classes2.dex */
public class EditIntroActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private EditIntroActivity f29578b;

    @UiThread
    public EditIntroActivity_ViewBinding(EditIntroActivity editIntroActivity) {
        this(editIntroActivity, editIntroActivity.getWindow().getDecorView());
    }

    @UiThread
    public EditIntroActivity_ViewBinding(EditIntroActivity editIntroActivity, View view) {
        this.f29578b = editIntroActivity;
        editIntroActivity.title_view = (TitleView) Utils.m34300b(view, R.id.title_view, "field 'title_view'", TitleView.class);
        editIntroActivity.etEditProfileIntro = (EditText) Utils.m34300b(view, R.id.etEditProfileIntro, "field 'etEditProfileIntro'", EditText.class);
        editIntroActivity.tvTextNum = (TextView) Utils.m34300b(view, R.id.tvTextNum, "field 'tvTextNum'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        EditIntroActivity editIntroActivity = this.f29578b;
        if (editIntroActivity != null) {
            this.f29578b = null;
            editIntroActivity.title_view = null;
            editIntroActivity.etEditProfileIntro = null;
            editIntroActivity.tvTextNum = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
