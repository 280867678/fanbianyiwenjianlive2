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
import com.basics.frame.widget.C3323f;
import com.blankj.utilcode.util.C3369l;
import com.p486fq.p000x2d5a7ca1.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p092k.C1430a;
import p063c.p089d.p090a.p093l.C1436b0;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.C3140c;

/* loaded from: classes.dex */
public class InputDialogFragment extends AbsDialogFragment {

    /* renamed from: a */
    private String f20810a;

    /* renamed from: b */
    private String f20811b;

    /* renamed from: c */
    private EditText f20812c;

    /* renamed from: d */
    private int f20813d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.InputDialogFragment$a */
    /* loaded from: classes.dex */
    public class C5388a extends AbstractC3141d<Object> {

        /* renamed from: d */
        final /* synthetic */ String f20814d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5388a(Activity activity, boolean z, String str) {
            super(activity, z);
            this.f20814d = str;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: g */
        protected void mo10577g(Object obj) {
            InputDialogFragment.this.f20812c.setText("");
            C1465z.m7463e(((AbsDialogFragment) InputDialogFragment.this).mContext, "提交成功");
            C7759c.m32683c().mo26425l(new C1430a(this.f20814d));
            InputDialogFragment.this.dismiss();
        }
    }

    public InputDialogFragment(String str, String str2) {
        this.f20811b = str;
        this.f20810a = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ boolean mo20891L(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (C3323f.m15249a()) {
                if (TextUtils.isEmpty(this.f20812c.getText().toString())) {
                    C1465z.m7463e(this.mContext, getString(R.string.input_comment_content_tips));
                    return true;
                }
                m24028M();
            }
            return true;
        }
        return false;
    }

    /* renamed from: M */
    private void m24028M() {
        String trim = this.f20812c.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            C1465z.m7463e(this.mContext, "请输入1-200字符");
            return;
        }
        C3369l.m15453c(this.f20812c);
        C3140c.m14823c().mo10588i(this.f20811b, this.f20810a, trim).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.mContext)).mo24598d(new C5388a(getActivity(), true, trim));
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
        this.f20812c = editText;
        C3369l.m15454d(editText);
        this.f20812c.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.dialog.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return InputDialogFragment.this.mo20891L(textView, i, keyEvent);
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
        int m7349a = C1436b0.m7349a(this.mContext, 48);
        this.f20813d = m7349a;
        attributes.height = m7349a;
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }
}
