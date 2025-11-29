package com.seven.movie.user.mvp.p113ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.user.C5749R;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.UserMessageFrament_ViewBinding */
/* loaded from: classes6.dex */
public class UserMessageFrament_ViewBinding implements Unbinder {
    private UserMessageFrament target;

    @UiThread
    public UserMessageFrament_ViewBinding(UserMessageFrament userMessageFrament, View view) {
        this.target = userMessageFrament;
        userMessageFrament.rvUserMessage = (MyRecyclerView) Utils.findRequiredViewAsType(view, C5749R.C5754id.rv_user_message, "field 'rvUserMessage'", MyRecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        UserMessageFrament userMessageFrament = this.target;
        if (userMessageFrament != null) {
            this.target = null;
            userMessageFrament.rvUserMessage = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
