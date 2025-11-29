package com.one.cucumber.p292ui.comment;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.DialogFragment;
import android.support.p019v4.content.ContextCompat;
import android.text.Editable;
import android.text.TextUtils;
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
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.event.ShowDismissDialogEvent;
import com.one.cucumber.entity.event.WonderfulSendCommentEvent;
import com.one.cucumber.entity.event.WonderfulSendShinFanCommentEvent;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: com.one.cucumber.ui.comment.VideoCommentInputDialogDouyinFragment */
/* loaded from: classes4.dex */
public class VideoCommentInputDialogDouyinFragment extends DialogFragment {

    /* renamed from: a */
    public static final int f31551a = 224;

    /* renamed from: b */
    public static final int f31552b = 225;

    /* renamed from: d */
    private static boolean f31553d = false;

    /* renamed from: h */
    private static boolean f31554h = false;

    /* renamed from: j */
    private static String f31555j = null;

    /* renamed from: k */
    private static int f31556k = 0;

    /* renamed from: l */
    private static int f31557l = 0;

    /* renamed from: m */
    private static int f31558m = -1;

    /* renamed from: c */
    public View f31559c;

    /* renamed from: e */
    private EditText f31560e;

    /* renamed from: f */
    private TextView f31561f;

    /* renamed from: g */
    private int f31562g;

    /* renamed from: i */
    private boolean f31563i;

    /* renamed from: a */
    public static VideoCommentInputDialogDouyinFragment m40046a(int i, String str, boolean z, int i2, int i3) {
        f31555j = str;
        f31554h = z;
        f31556k = i2;
        f31557l = i3;
        return new VideoCommentInputDialogDouyinFragment();
    }

    /* renamed from: a */
    public void m40038a(boolean z) {
        f31554h = z;
    }

    /* renamed from: a */
    public void m40047a(int i) {
        f31558m = i;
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
        getDialog().setCanceledOnTouchOutside(true);
        m40045a(this.f31559c);
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C8607R.style.MyDialog);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    public void onEventMainThread(ShowDismissDialogEvent showDismissDialogEvent) {
        m40029d(this.f31559c);
    }

    @Override // android.support.p019v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        EventBus.getDefault().post(new ShowDismissDialogEvent(true));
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
        setStyle(0, C8607R.style.BottomSheetDialog);
        this.f31559c = layoutInflater.inflate(C8607R.C8611layout.layout_video_number_comment_input_dialog_douyin, (ViewGroup) null);
        m40032c(this.f31559c);
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogDouyinFragment.1
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                EventBus.getDefault().post(new ShowDismissDialogEvent(true));
                return false;
            }
        });
        return this.f31559c;
    }

    /* renamed from: c */
    private void m40032c(final View view) {
        this.f31560e = (EditText) view.findViewById(C8607R.C8610id.et_input);
        this.f31561f = (TextView) view.findViewById(C8607R.C8610id.tv_commit);
        this.f31561f.setClickable(false);
        this.f31560e.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogDouyinFragment.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String trim = charSequence.toString().trim();
                if (VideoCommentInputDialogDouyinFragment.this.getContext() == null) {
                    return;
                }
                if (TextUtils.isEmpty(trim)) {
                    VideoCommentInputDialogDouyinFragment.this.f31561f.setClickable(false);
                    VideoCommentInputDialogDouyinFragment.this.f31561f.setTextColor(ContextCompat.getColor(VideoCommentInputDialogDouyinFragment.this.getContext(), C8607R.color.dd_desc));
                    VideoCommentInputDialogDouyinFragment.this.f31561f.setBackgroundResource(C8607R.C8609drawable.shape_30_background);
                    return;
                }
                VideoCommentInputDialogDouyinFragment.this.f31561f.setTextColor(ContextCompat.getColor(VideoCommentInputDialogDouyinFragment.this.getContext(), C8607R.color.dd_title));
                VideoCommentInputDialogDouyinFragment.this.f31561f.setBackgroundResource(C8607R.C8609drawable.shape_30_theme);
                VideoCommentInputDialogDouyinFragment.this.f31561f.setClickable(true);
            }
        });
        int i = f31558m;
        if (i == 2) {
            C10624ag.m36660a("WONDERFUL", "请输入番号,mIsWonderfulShinfan=" + f31558m);
            this.f31560e.setHint("请输入番号");
        } else if (i == 1) {
            this.f31560e.setHint(getActivity().getResources().getString(C8607R.string.comment_details_dialog_hint));
            C10624ag.m36660a("WONDERFUL", "NORMAL,mIsWonderfulShinfan=" + f31558m);
        }
        if (f31554h) {
            f31555j = "";
        }
        if (!"".equals(f31555j) && !f31555j.equals(getActivity().getResources().getString(C8607R.string.comment_details_dialog_hint))) {
            StringBuilder sb = new StringBuilder(f31555j);
            sb.insert(2, "@");
            f31555j = sb.toString();
            f31555j += "：";
            this.f31560e.setHint(f31555j);
        }
        this.f31561f.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogDouyinFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String trim = VideoCommentInputDialogDouyinFragment.this.f31560e.getText().toString().trim();
                if (trim.isEmpty()) {
                    if (VideoCommentInputDialogDouyinFragment.f31558m == 2) {
                        C10650ay.m36464b("请输入番号", 0);
                    } else {
                        C10650ay.m36464b(VideoCommentInputDialogDouyinFragment.this.getString(C8607R.string.comment_content_message), 0);
                    }
                } else if (C10680c.m36294f(trim)) {
                    C10650ay.m36464b(VideoCommentInputDialogDouyinFragment.this.getString(C8607R.string.comment_content_message_emoj), 0);
                } else {
                    VideoCommentInputDialogDouyinFragment.this.f31561f.setEnabled(false);
                    VideoCommentInputDialogDouyinFragment.this.f31560e.getText().clear();
                    Intent intent = new Intent();
                    intent.putExtra("comment_text", trim);
                    intent.putExtra("secionid", VideoCommentInputDialogDouyinFragment.f31556k);
                    intent.putExtra(C16398a.f51281O, VideoCommentInputDialogDouyinFragment.f31557l);
                    if (VideoCommentInputDialogDouyinFragment.f31554h) {
                        VideoCommentInputDialogDouyinFragment.this.f31562g = 224;
                    } else {
                        VideoCommentInputDialogDouyinFragment.this.f31562g = 225;
                    }
                    int i2 = VideoCommentInputDialogDouyinFragment.f31558m;
                    if (i2 == 1) {
                        EventBus.getDefault().post(new WonderfulSendCommentEvent(trim, VideoCommentInputDialogDouyinFragment.f31556k, VideoCommentInputDialogDouyinFragment.f31557l));
                    } else if (i2 == 2) {
                        EventBus.getDefault().post(new WonderfulSendShinFanCommentEvent(trim, "", VideoCommentInputDialogDouyinFragment.f31556k, VideoCommentInputDialogDouyinFragment.f31557l));
                    }
                    VideoCommentInputDialogDouyinFragment.this.getTargetFragment().onActivityResult(VideoCommentInputDialogDouyinFragment.this.f31562g, -1, intent);
                    VideoCommentInputDialogDouyinFragment.this.m40029d(view);
                }
            }
        });
        this.f31560e.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogDouyinFragment.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                if (VideoCommentInputDialogDouyinFragment.f31558m == 2) {
                    String obj = VideoCommentInputDialogDouyinFragment.this.f31560e.getText().toString();
                    String a = VideoCommentInputDialogDouyinFragment.m40039a(obj.toString());
                    if (!obj.equals(a)) {
                        VideoCommentInputDialogDouyinFragment.this.f31560e.setText(a);
                        VideoCommentInputDialogDouyinFragment.this.f31560e.setSelection(a.length());
                    }
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int length = editable.length();
                if (length == 99) {
                    VideoCommentInputDialogDouyinFragment.this.f31563i = true;
                }
                if (length == 100 && VideoCommentInputDialogDouyinFragment.this.f31563i) {
                    VideoCommentInputDialogDouyinFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogDouyinFragment.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C10650ay.m36464b("已达到最大字数输入限制", 1);
                        }
                    });
                    VideoCommentInputDialogDouyinFragment.this.f31563i = false;
                }
            }
        });
        getDialog().setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogDouyinFragment.5
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogDouyinFragment.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoCommentInputDialogDouyinFragment.this.m40044a(VideoCommentInputDialogDouyinFragment.this.f31560e);
                    }
                }, 500L);
            }
        });
    }

    /* renamed from: a */
    public static String m40039a(String str) throws PatternSyntaxException {
        return Pattern.compile("[^a-zA-Z0-9-_-]").matcher(str).replaceAll("").trim();
    }

    /* renamed from: b */
    public void m40036b(int i) {
        EditText editText = this.f31560e;
        if (editText != null) {
            if (i == 2) {
                C10624ag.m36660a("WONDERFUL", "请输入番号,mIsWonderfulShinfan=" + i);
                this.f31560e.setHint("请输入番号");
            } else if (i == 1) {
                editText.setHint("我来说两句~");
                C10624ag.m36660a("WONDERFUL", "NORMAL,mIsWonderfulShinfan=" + i);
            }
        }
    }

    /* renamed from: a */
    public void m40045a(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        view.startAnimation(translateAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m40029d(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogDouyinFragment.6
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                VideoCommentInputDialogDouyinFragment.this.dismiss();
            }
        });
        view.startAnimation(translateAnimation);
    }

    /* renamed from: b */
    public void m40035b(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.one.cucumber.ui.comment.VideoCommentInputDialogDouyinFragment.7
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                VideoCommentInputDialogDouyinFragment.this.dismiss();
            }
        });
        view.startAnimation(translateAnimation);
    }

    /* renamed from: a */
    public void m40044a(EditText editText) {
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
