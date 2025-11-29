package com.niming.weipa.p274ui.profile.profile_home;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity_ViewBinding */
/* loaded from: classes2.dex */
public class PersonalHomePageActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private PersonalHomePageActivity f28318b;

    @UiThread
    public PersonalHomePageActivity_ViewBinding(PersonalHomePageActivity personalHomePageActivity) {
        this(personalHomePageActivity, personalHomePageActivity.getWindow().getDecorView());
    }

    @UiThread
    public PersonalHomePageActivity_ViewBinding(PersonalHomePageActivity personalHomePageActivity, View view) {
        this.f28318b = personalHomePageActivity;
        personalHomePageActivity.flPersonalHomePage = (FrameLayout) Utils.m30443b(view, R.id.flPersonalHomePage, "field 'flPersonalHomePage'", FrameLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PersonalHomePageActivity personalHomePageActivity = this.f28318b;
        if (personalHomePageActivity != null) {
            this.f28318b = null;
            personalHomePageActivity.flPersonalHomePage = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
