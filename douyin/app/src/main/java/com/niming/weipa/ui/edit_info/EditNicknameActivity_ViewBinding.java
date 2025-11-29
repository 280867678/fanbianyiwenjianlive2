package com.niming.weipa.ui.edit_info;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.c;
import butterknife.internal.e;
import com.niming.framework.widget.TitleView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class EditNicknameActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private EditNicknameActivity f8485b;

    /* renamed from: c  reason: collision with root package name */
    private View f8486c;

    /* loaded from: classes2.dex */
    class a extends c {
        final /* synthetic */ EditNicknameActivity o0;

        a(EditNicknameActivity editNicknameActivity) {
            this.o0 = editNicknameActivity;
        }

        @Override // butterknife.internal.c
        public void doClick(View view) {
            this.o0.onClick(view);
        }
    }

    @UiThread
    public EditNicknameActivity_ViewBinding(EditNicknameActivity editNicknameActivity) {
        this(editNicknameActivity, editNicknameActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        EditNicknameActivity editNicknameActivity = this.f8485b;
        if (editNicknameActivity != null) {
            this.f8485b = null;
            editNicknameActivity.title_view = null;
            editNicknameActivity.etEditNickname = null;
            editNicknameActivity.tvTextNum = null;
            this.f8486c.setOnClickListener(null);
            this.f8486c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public EditNicknameActivity_ViewBinding(EditNicknameActivity editNicknameActivity, View view) {
        this.f8485b = editNicknameActivity;
        editNicknameActivity.title_view = (TitleView) e.c(view, R.id.title_view, "field 'title_view'", TitleView.class);
        editNicknameActivity.etEditNickname = (EditText) e.c(view, R.id.etEditNickname, "field 'etEditNickname'", EditText.class);
        editNicknameActivity.tvTextNum = (TextView) e.c(view, R.id.tvTextNum, "field 'tvTextNum'", TextView.class);
        View a2 = e.a(view, (int) R.id.ivClear, "method 'onClick'");
        this.f8486c = a2;
        a2.setOnClickListener(new a(editNicknameActivity));
    }
}
