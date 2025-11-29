package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.SetIconView;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.SetIconActivity_ViewBinding */
/* loaded from: classes6.dex */
public class SetIconActivity_ViewBinding implements Unbinder {
    private SetIconActivity target;

    @UiThread
    public SetIconActivity_ViewBinding(SetIconActivity setIconActivity) {
        this(setIconActivity, setIconActivity.getWindow().getDecorView());
    }

    @UiThread
    public SetIconActivity_ViewBinding(SetIconActivity setIconActivity, View view) {
        this.target = setIconActivity;
        setIconActivity.svOne = (SetIconView) Utils.findRequiredViewAsType(view, C5753R.C5758id.sv_one, "field 'svOne'", SetIconView.class);
        setIconActivity.svTwo = (SetIconView) Utils.findRequiredViewAsType(view, C5753R.C5758id.sv_two, "field 'svTwo'", SetIconView.class);
        setIconActivity.svThree = (SetIconView) Utils.findRequiredViewAsType(view, C5753R.C5758id.sv_three, "field 'svThree'", SetIconView.class);
        setIconActivity.svFour = (SetIconView) Utils.findRequiredViewAsType(view, C5753R.C5758id.sv_four, "field 'svFour'", SetIconView.class);
        setIconActivity.svFive = (SetIconView) Utils.findRequiredViewAsType(view, C5753R.C5758id.sv_five, "field 'svFive'", SetIconView.class);
        setIconActivity.svSix = (SetIconView) Utils.findRequiredViewAsType(view, C5753R.C5758id.sv_six, "field 'svSix'", SetIconView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SetIconActivity setIconActivity = this.target;
        if (setIconActivity != null) {
            this.target = null;
            setIconActivity.svOne = null;
            setIconActivity.svTwo = null;
            setIconActivity.svThree = null;
            setIconActivity.svFour = null;
            setIconActivity.svFive = null;
            setIconActivity.svSix = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
