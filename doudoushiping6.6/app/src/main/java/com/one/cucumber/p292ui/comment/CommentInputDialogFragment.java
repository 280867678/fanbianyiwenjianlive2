package com.one.cucumber.p292ui.comment;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.DialogFragment;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.event.ShowDismissDialogEvent;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;

/* renamed from: com.one.cucumber.ui.comment.CommentInputDialogFragment */
/* loaded from: classes4.dex */
public class CommentInputDialogFragment extends DialogFragment {

    /* renamed from: a */
    public static final int f31426a = 224;

    /* renamed from: b */
    public static final int f31427b = 225;

    /* renamed from: f */
    private static int f31428f;

    /* renamed from: h */
    private static boolean f31429h;

    /* renamed from: k */
    private static String f31430k;

    /* renamed from: l */
    private static int f31431l;

    /* renamed from: m */
    private static int f31432m;

    /* renamed from: c */
    private EditText f31433c;

    /* renamed from: d */
    private TextView f31434d;

    /* renamed from: e */
    private ImageView f31435e;

    /* renamed from: g */
    private int f31436g;

    /* renamed from: i */
    private TextView f31437i;

    /* renamed from: j */
    private boolean f31438j;

    public void onEventMainThread(ShowDismissDialogEvent showDismissDialogEvent) {
    }

    /* renamed from: a */
    public static CommentInputDialogFragment m40125a(int i, String str, boolean z, int i2, int i3) {
        f31428f = i;
        f31430k = str;
        f31429h = z;
        f31431l = i2;
        f31432m = i3;
        return new CommentInputDialogFragment();
    }

    /* renamed from: a */
    public void m40118a(boolean z) {
        f31429h = z;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        window.setAttributes(attributes);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getDialog().setCanceledOnTouchOutside(false);
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C8607R.style.MyDialog);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        View inflate = layoutInflater.inflate(C8607R.C8611layout.comment_input_dialog, (ViewGroup) null);
        m40116b(inflate);
        m40124a(inflate);
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.one.cucumber.ui.comment.CommentInputDialogFragment.1
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                EventBus.getDefault().post(new ShowDismissDialogEvent(true));
                return false;
            }
        });
        return inflate;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        EventBus.getDefault().post(new ShowDismissDialogEvent(true));
    }

    /* renamed from: b */
    private void m40116b(final View view) {
        this.f31433c = (EditText) view.findViewById(C8607R.C8610id.text_dialog_comment_edit);
        this.f31437i = (TextView) view.findViewById(C8607R.C8610id.text_comment_input_font_count);
        this.f31434d = (TextView) view.findViewById(C8607R.C8610id.text_inputdialog_send);
        this.f31435e = (ImageView) view.findViewById(C8607R.C8610id.image_dialog_comment_close);
        if (f31429h) {
            f31430k = "";
        }
        if (!"".equals(f31430k)) {
            this.f31433c.setHint(f31430k);
        }
        this.f31435e.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.CommentInputDialogFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EventBus.getDefault().post(new ShowDismissDialogEvent(true));
                CommentInputDialogFragment.this.m40113c(view);
            }
        });
        this.f31434d.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.CommentInputDialogFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String trim = CommentInputDialogFragment.this.f31433c.getText().toString().trim();
                if (trim.isEmpty()) {
                    C10650ay.m36464b(CommentInputDialogFragment.this.getString(C8607R.string.comment_content_message), 0);
                } else if (C10680c.m36294f(trim)) {
                    C10650ay.m36464b(CommentInputDialogFragment.this.getString(C8607R.string.comment_content_message_emoj), 0);
                } else {
                    CommentInputDialogFragment.this.f31434d.setEnabled(false);
                    CommentInputDialogFragment.this.f31433c.getText().clear();
                    Intent intent = new Intent();
                    intent.putExtra("comment_text", trim);
                    intent.putExtra("secionid", CommentInputDialogFragment.f31431l);
                    intent.putExtra(C16398a.f51281O, CommentInputDialogFragment.f31432m);
                    if (CommentInputDialogFragment.f31429h) {
                        CommentInputDialogFragment.this.f31436g = 224;
                    } else {
                        CommentInputDialogFragment.this.f31436g = 225;
                    }
                    CommentInputDialogFragment.this.getTargetFragment().onActivityResult(CommentInputDialogFragment.this.f31436g, -1, intent);
                    CommentInputDialogFragment.this.m40113c(view);
                }
            }
        });
        this.f31433c.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.comment.CommentInputDialogFragment.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int length = editable.length();
                TextView textView = CommentInputDialogFragment.this.f31437i;
                textView.setText(length + "/50");
                if (length == 49) {
                    CommentInputDialogFragment.this.f31438j = true;
                }
                if (length == 50 && CommentInputDialogFragment.this.f31438j) {
                    CommentInputDialogFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.comment.CommentInputDialogFragment.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C10650ay.m36464b("已达到最大字数输入限制", 1);
                        }
                    });
                    CommentInputDialogFragment.this.f31438j = false;
                }
            }
        });
        getDialog().setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.one.cucumber.ui.comment.CommentInputDialogFragment.5
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.comment.CommentInputDialogFragment.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CommentInputDialogFragment.this.m40123a(CommentInputDialogFragment.this.f31433c);
                    }
                }, 700L);
            }
        });
    }

    /* renamed from: a */
    public void m40124a(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        view.startAnimation(translateAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m40113c(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.one.cucumber.ui.comment.CommentInputDialogFragment.6
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                CommentInputDialogFragment.this.dismiss();
            }
        });
        view.startAnimation(translateAnimation);
    }

    /* renamed from: a */
    public void m40123a(EditText editText) {
        if (editText != null) {
            editText.setFocusable(true);
            editText.setFocusableInTouchMode(true);
            editText.requestFocus();
            if (getContext() != null) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(editText, 0);
            }
        }
    }
}
