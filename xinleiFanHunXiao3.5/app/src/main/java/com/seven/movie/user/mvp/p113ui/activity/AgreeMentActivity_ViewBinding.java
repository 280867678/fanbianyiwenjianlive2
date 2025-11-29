package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.AgreeMentActivity_ViewBinding */
/* loaded from: classes6.dex */
public class AgreeMentActivity_ViewBinding implements Unbinder {
    private AgreeMentActivity target;

    @UiThread
    public AgreeMentActivity_ViewBinding(AgreeMentActivity agreeMentActivity) {
        this(agreeMentActivity, agreeMentActivity.getWindow().getDecorView());
    }

    @UiThread
    public AgreeMentActivity_ViewBinding(AgreeMentActivity agreeMentActivity, View view) {
        this.target = agreeMentActivity;
        agreeMentActivity.sbUserTitle = (StatusBar) Utils.findRequiredViewAsType(view, C5753R.C5758id.sb_user_title, "field 'sbUserTitle'", StatusBar.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        AgreeMentActivity agreeMentActivity = this.target;
        if (agreeMentActivity != null) {
            this.target = null;
            agreeMentActivity.sbUserTitle = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
