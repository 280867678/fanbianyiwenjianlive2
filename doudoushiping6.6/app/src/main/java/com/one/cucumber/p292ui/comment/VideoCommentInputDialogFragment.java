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
import com.one.cucumber.entity.event.WonderfulSendShinFanCommentEvent;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment */
/* loaded from: classes4.dex */
public class VideoCommentInputDialogFragment extends DialogFragment {

    /* renamed from: a */
    public static final int f31574a = 224;

    /* renamed from: b */
    public static final int f31575b = 225;

    /* renamed from: d */
    private static boolean f31576d = false;

    /* renamed from: h */
    private static int f31577h = 0;

    /* renamed from: j */
    private static boolean f31578j = false;

    /* renamed from: n */
    private static String f31579n = null;

    /* renamed from: o */
    private static int f31580o = 0;

    /* renamed from: p */
    private static int f31581p = 0;

    /* renamed from: r */
    private static int f31582r = -1;

    /* renamed from: c */
    public View f31583c;

    /* renamed from: e */
    private EditText f31584e;

    /* renamed from: f */
    private TextView f31585f;

    /* renamed from: g */
    private ImageView f31586g;

    /* renamed from: i */
    private int f31587i;

    /* renamed from: k */
    private TextView f31588k;

    /* renamed from: l */
    private EditText f31589l;

    /* renamed from: m */
    private boolean f31590m;

    /* renamed from: q */
    private boolean f31591q;

    /* renamed from: a */
    public static VideoCommentInputDialogFragment m40025a(int i, String str, boolean z, int i2, int i3) {
        f31577h = i;
        f31579n = str;
        f31578j = z;
        f31580o = i2;
        f31581p = i3;
        return new VideoCommentInputDialogFragment();
    }

    /* renamed from: a */
    public void m40017a(boolean z) {
        f31578j = z;
    }

    /* renamed from: a */
    public void m40026a(int i) {
        f31582r = i;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        window.setAttributes(attributes);
        window.setBackgroundDrawable(new ColorDrawable(0));
        getDialog().setCanceledOnTouchOutside(false);
        m40024a(this.f31583c);
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C8607R.style.CommentMyDialog);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    public void onEventMainThread(ShowDismissDialogEvent showDismissDialogEvent) {
        m40008d(this.f31583c);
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
        this.f31583c = layoutInflater.inflate(C8607R.C8611layout.layout_video_number_comment_input_dialog, (ViewGroup) null);
        m40011c(this.f31583c);
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.1
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                EventBus.getDefault().post(new ShowDismissDialogEvent(true));
                return false;
            }
        });
        return this.f31583c;
    }

    /* renamed from: c */
    private void m40011c(final View view) {
        this.f31584e = (EditText) view.findViewById(C8607R.C8610id.text_dialog_comment_edit);
        this.f31588k = (TextView) view.findViewById(C8607R.C8610id.text_comment_input_font_count_number);
        this.f31585f = (TextView) view.findViewById(C8607R.C8610id.text_inputdialog_send);
        this.f31586g = (ImageView) view.findViewById(C8607R.C8610id.image_dialog_comment_close);
        this.f31589l = (EditText) view.findViewById(C8607R.C8610id.edit_number);
        C10624ag.m36660a("WONDERFUL", "请输入番号,mIsWonderfulShinfan=" + f31582r);
        this.f31584e.setHint(getActivity().getResources().getString(C8607R.string.comment_details_dialog_hint));
        if (f31582r == 2) {
            this.f31589l.setVisibility(0);
            this.f31588k.setVisibility(8);
        } else {
            this.f31589l.setVisibility(8);
            this.f31588k.setVisibility(0);
        }
        if (f31578j) {
            f31579n = "";
        }
        if (!"".equals(f31579n) && !f31579n.equals(getActivity().getResources().getString(C8607R.string.comment_details_dialog_hint))) {
            StringBuilder sb = new StringBuilder(f31579n);
            sb.insert(2, "@");
            f31579n = sb.toString();
            f31579n += "：";
            this.f31591q = true;
            this.f31584e.setHint(f31579n);
        }
        this.f31586g.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EventBus.getDefault().post(new ShowDismissDialogEvent(true));
                VideoCommentInputDialogFragment.this.m40008d(view);
            }
        });
        this.f31585f.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String trim = VideoCommentInputDialogFragment.this.f31584e.getText().toString().trim();
                String trim2 = VideoCommentInputDialogFragment.this.f31589l.getText().toString().trim();
                if (VideoCommentInputDialogFragment.f31582r == 2 && trim2.isEmpty()) {
                    C10650ay.m36464b(VideoCommentInputDialogFragment.this.getString(C8607R.string.please_enter_the_snori), 0);
                } else if (C10680c.m36294f(trim) || C10680c.m36294f(trim2)) {
                    C10650ay.m36464b(VideoCommentInputDialogFragment.this.getString(C8607R.string.comment_content_message_emoj), 0);
                } else {
                    VideoCommentInputDialogFragment.this.f31585f.setEnabled(false);
                    VideoCommentInputDialogFragment.this.f31584e.getText().clear();
                    VideoCommentInputDialogFragment.this.f31589l.getText().clear();
                    Intent intent = new Intent();
                    intent.putExtra("comment_text", trim);
                    intent.putExtra("secionid", VideoCommentInputDialogFragment.f31580o);
                    intent.putExtra(C16398a.f51281O, VideoCommentInputDialogFragment.f31581p);
                    if (VideoCommentInputDialogFragment.f31578j) {
                        VideoCommentInputDialogFragment.this.f31587i = 224;
                    } else {
                        VideoCommentInputDialogFragment.this.f31587i = 225;
                    }
                    if (VideoCommentInputDialogFragment.f31582r == 2) {
                        EventBus.getDefault().post(new WonderfulSendShinFanCommentEvent(trim, trim2, VideoCommentInputDialogFragment.f31580o, VideoCommentInputDialogFragment.f31581p));
                    }
                    VideoCommentInputDialogFragment.this.getTargetFragment().onActivityResult(VideoCommentInputDialogFragment.this.f31587i, -1, intent);
                    VideoCommentInputDialogFragment.this.m40008d(view);
                }
            }
        });
        this.f31584e.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int length = editable.length();
                TextView textView = VideoCommentInputDialogFragment.this.f31588k;
                textView.setText(length + "/100字");
                if (length == 99) {
                    VideoCommentInputDialogFragment.this.f31590m = true;
                }
                if (length == 100 && VideoCommentInputDialogFragment.this.f31590m) {
                    VideoCommentInputDialogFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C10650ay.m36464b("已达到最大字数输入限制", 1);
                        }
                    });
                    VideoCommentInputDialogFragment.this.f31590m = false;
                }
            }
        });
        this.f31589l.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String obj = VideoCommentInputDialogFragment.this.f31589l.getText().toString();
                String a = VideoCommentInputDialogFragment.m40018a(obj.toString());
                if (!obj.equals(a)) {
                    VideoCommentInputDialogFragment.this.f31589l.setText(a);
                    VideoCommentInputDialogFragment.this.f31589l.setSelection(a.length());
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int length = editable.length();
                TextView textView = VideoCommentInputDialogFragment.this.f31588k;
                textView.setText(length + "/100字");
                if (length == 99) {
                    VideoCommentInputDialogFragment.this.f31590m = true;
                }
                if (length == 100 && VideoCommentInputDialogFragment.this.f31590m) {
                    VideoCommentInputDialogFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C10650ay.m36464b("已达到最大字数输入限制", 1);
                        }
                    });
                    VideoCommentInputDialogFragment.this.f31590m = false;
                }
            }
        });
        getDialog().setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.6
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoCommentInputDialogFragment.this.m40023a(VideoCommentInputDialogFragment.this.f31584e);
                    }
                }, 700L);
            }
        });
    }

    /* renamed from: a */
    public static String m40018a(String str) throws PatternSyntaxException {
        return Pattern.compile("[^a-zA-Z0-9-_-]").matcher(str).replaceAll("").trim();
    }

    /* renamed from: b */
    public void m40015b(int i) {
        EditText editText = this.f31584e;
        if (editText != null) {
            editText.setHint("我来说两句~");
            C10624ag.m36660a("WONDERFUL", "NORMAL,mIsWonderfulShinfan=" + i);
        }
    }

    /* renamed from: a */
    public void m40024a(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        view.startAnimation(translateAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m40008d(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.7
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                VideoCommentInputDialogFragment.this.dismiss();
            }
        });
        view.startAnimation(translateAnimation);
    }

    /* renamed from: b */
    public void m40014b(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogFragment.8
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                VideoCommentInputDialogFragment.this.dismiss();
            }
        });
        view.startAnimation(translateAnimation);
    }

    /* renamed from: a */
    public void m40023a(EditText editText) {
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
