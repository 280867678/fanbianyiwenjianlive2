package com.limit.cache.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import com.basics.frame.dialog.AbsDialogFragment;
import com.basics.frame.widget.C3412i;
import com.blankj.utilcode.util.C3460l;
import com.p490wr.p491xf0493707.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p092k.C1461a;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1471d0;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;

/* loaded from: classes.dex */
public class InputDialogFragment extends AbsDialogFragment {

    /* renamed from: a */
    private String f23251a;

    /* renamed from: b */
    private String f23252b;

    /* renamed from: c */
    private EditText f23253c;

    /* renamed from: d */
    private int f23254d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.InputDialogFragment$a */
    /* loaded from: classes.dex */
    public class C5517a extends AbstractC3183d<Object> {

        /* renamed from: d */
        final /* synthetic */ String f23255d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5517a(Activity activity, boolean z, String str) {
            super(activity, z);
            this.f23255d = str;
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: g */
        protected void mo5611g(Object obj) {
            InputDialogFragment.this.f23253c.setText("");
            C1467b0.m21713e(((AbsDialogFragment) InputDialogFragment.this).mContext, "提交成功");
            C8162c.m177c().m168l(new C1461a(this.f23255d));
            InputDialogFragment.this.dismiss();
        }
    }

    public InputDialogFragment(String str, String str2) {
        this.f23252b = str;
        this.f23251a = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ boolean m8109P(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (C3412i.m15482a()) {
                if (TextUtils.isEmpty(this.f23253c.getText().toString())) {
                    C1467b0.m21713e(this.mContext, getString(R.string.input_comment_content_tips));
                    return true;
                }
                m8108Q();
            }
            return true;
        }
        return false;
    }

    /* renamed from: Q */
    private void m8108Q() {
        String trim = this.f23253c.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            C1467b0.m21713e(this.mContext, "请输入1-200字符");
            return;
        }
        C3460l.m15282c(this.f23253c);
        C3182c.m15947d().m15926m(this.f23252b, this.f23251a, trim).m2583k(C1493w.m21634f((RxAppCompatActivity) this.mContext)).mo2505d(new C5517a(getActivity(), true, trim));
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return true;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.inputDialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_video_input;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        EditText editText = (EditText) this.mRootView.findViewById(R.id.input);
        this.f23253c = editText;
        C3460l.m15281d(editText);
        this.f23253c.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.dialog.k
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return InputDialogFragment.this.m8109P(textView, i, keyEvent);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        window.setWindowAnimations(R.style.bottomToTopAnim);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        int m21710a = C1471d0.m21710a(this.mContext, 48);
        this.f23254d = m21710a;
        attributes.height = m21710a;
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }
}
