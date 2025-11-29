package com.niming.weipa.p274ui.edit_info;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;

/* renamed from: com.niming.weipa.ui.edit_info.EditIntroActivity_ViewBinding */
/* loaded from: classes2.dex */
public class EditIntroActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private EditIntroActivity f27248b;

    @UiThread
    public EditIntroActivity_ViewBinding(EditIntroActivity editIntroActivity) {
        this(editIntroActivity, editIntroActivity.getWindow().getDecorView());
    }

    @UiThread
    public EditIntroActivity_ViewBinding(EditIntroActivity editIntroActivity, View view) {
        this.f27248b = editIntroActivity;
        editIntroActivity.title_view = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'title_view'", TitleView.class);
        editIntroActivity.etEditProfileIntro = (EditText) Utils.m30443b(view, R.id.etEditProfileIntro, "field 'etEditProfileIntro'", EditText.class);
        editIntroActivity.tvTextNum = (TextView) Utils.m30443b(view, R.id.tvTextNum, "field 'tvTextNum'", TextView.class);
        editIntroActivity.flIntroContainer = (FrameLayout) Utils.m30443b(view, R.id.flIntroContainer, "field 'flIntroContainer'", FrameLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        EditIntroActivity editIntroActivity = this.f27248b;
        if (editIntroActivity != null) {
            this.f27248b = null;
            editIntroActivity.title_view = null;
            editIntroActivity.etEditProfileIntro = null;
            editIntroActivity.tvTextNum = null;
            editIntroActivity.flIntroContainer = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
