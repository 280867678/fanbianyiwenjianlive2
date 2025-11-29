package com.seven.movie.user.mvp.p113ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.SystemMessageFragment_ViewBinding */
/* loaded from: classes6.dex */
public class SystemMessageFragment_ViewBinding implements Unbinder {
    private SystemMessageFragment target;

    @UiThread
    public SystemMessageFragment_ViewBinding(SystemMessageFragment systemMessageFragment, View view) {
        this.target = systemMessageFragment;
        systemMessageFragment.rvUserMessage = (MyRecyclerView) Utils.findRequiredViewAsType(view, C5753R.C5758id.rv_user_message, "field 'rvUserMessage'", MyRecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SystemMessageFragment systemMessageFragment = this.target;
        if (systemMessageFragment != null) {
            this.target = null;
            systemMessageFragment.rvUserMessage = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
