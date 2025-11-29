package com.lingrui.app.ui.activity.my;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.internal.Utils;
import com.lingrui.app.base.BaseActivity_ViewBinding;
import com.shuiqiuyingshi.pvod.R;

/* loaded from: classes6.dex */
public class messageForumActivity_ViewBinding extends BaseActivity_ViewBinding {
    private messageForumActivity target;

    public messageForumActivity_ViewBinding(messageForumActivity messageforumactivity) {
        this(messageforumactivity, messageforumactivity.getWindow().getDecorView());
    }

    public messageForumActivity_ViewBinding(messageForumActivity messageforumactivity, View view) {
        super(messageforumactivity, view);
        this.target = messageforumactivity;
        messageforumactivity.etLeaveMessage = (EditText) Utils.findRequiredViewAsType(view, R.id.et_leave_message, "field 'etLeaveMessage'", EditText.class);
        messageforumactivity.tvSubmit = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_submit, "field 'tvSubmit'", TextView.class);
    }

    @Override // com.lingrui.app.base.BaseActivity_ViewBinding, butterknife.Unbinder
    public void unbind() {
        messageForumActivity messageforumactivity = this.target;
        if (messageforumactivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        messageforumactivity.etLeaveMessage = null;
        messageforumactivity.tvSubmit = null;
        super.unbind();
    }
}
