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
import com.limit.cache.bean.SendCommentEvent;
import com.limit.cache.bean.VideoData;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1436b0;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;

/* loaded from: classes.dex */
public class VideoInputDialogFragment extends AbsDialogFragment {

    /* renamed from: a */
    private String f20870a;

    /* renamed from: b */
    private EditText f20871b;

    /* renamed from: c */
    private int f20872c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.VideoInputDialogFragment$a */
    /* loaded from: classes.dex */
    public class C5400a extends AbstractC5445c<VideoData> {

        /* renamed from: d */
        final /* synthetic */ String f20873d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5400a(Activity activity, boolean z, String str) {
            super(activity, z);
            this.f20873d = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(VideoData videoData) {
            VideoInputDialogFragment.this.f20871b.setText("");
            C1465z.m7463e(((AbsDialogFragment) VideoInputDialogFragment.this).mContext, "提交成功");
            C7759c.m32683c().mo26425l(new SendCommentEvent(this.f20873d));
            VideoInputDialogFragment.this.dismiss();
        }
    }

    public VideoInputDialogFragment(String str) {
        this.f20870a = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ boolean mo20922L(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (C3323f.m15249a()) {
                if (TextUtils.isEmpty(this.f20871b.getText().toString())) {
                    C1465z.m7463e(this.mContext, getString(R.string.input_comment_content_tips));
                    return true;
                }
                m24104M();
            }
            return true;
        }
        return false;
    }

    /* renamed from: M */
    private void m24104M() {
        String trim = this.f20871b.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            C1465z.m7463e(this.mContext, "请输入1-200字符");
            return;
        }
        C3369l.m15453c(this.f20871b);
        C5456i.m24297b().mo21046l(this.f20870a, trim).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.mContext)).mo24598d(new C5400a(getActivity(), true, trim));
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
        this.f20871b = editText;
        C3369l.m15454d(editText);
        this.f20871b.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.dialog.x
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return VideoInputDialogFragment.this.mo20922L(textView, i, keyEvent);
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
        this.f20872c = m7349a;
        attributes.height = m7349a;
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }
}
