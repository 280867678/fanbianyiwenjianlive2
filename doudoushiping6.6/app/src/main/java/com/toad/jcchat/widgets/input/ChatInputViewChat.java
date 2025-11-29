package com.toad.jcchat.widgets.input;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.hardware.Camera;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.widget.Space;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.JCChatTemplateUtil;
import com.toad.jcchat.view.MessageActivity;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import p477jc.chatinput.ChatInputStyle;
import p477jc.chatinput.camera.CameraNew;
import p477jc.chatinput.camera.CameraOld;
import p477jc.chatinput.camera.CameraSupport;
import p477jc.chatinput.emoji.Constants;
import p477jc.chatinput.emoji.EmojiBean;
import p477jc.chatinput.emoji.EmojiView;
import p477jc.chatinput.emoji.EmoticonsKeyboardUtils;
import p477jc.chatinput.emoji.data.EmoticonEntity;
import p477jc.chatinput.emoji.listener.EmoticonClickListener;
import p477jc.chatinput.emoji.widget.EmoticonsEditText;
import p477jc.chatinput.listener.CameraControllerListener;
import p477jc.chatinput.listener.CameraEventListener;
import p477jc.chatinput.listener.CustomMenuEventListener;
import p477jc.chatinput.listener.OnCameraCallbackListener;
import p477jc.chatinput.listener.OnClickEditTextListener;
import p477jc.chatinput.listener.OnFileSelectedListener;
import p477jc.chatinput.listener.OnMenuClickListener;
import p477jc.chatinput.listener.RecordVoiceListener;
import p477jc.chatinput.model.VideoItem;
import p477jc.chatinput.photo.SelectPhotoView;
import p477jc.chatinput.record.ProgressButton;
import p477jc.chatinput.record.RecordControllerView;
import p477jc.chatinput.record.RecordVoiceButton;
import p477jc.chatinput.utils.SimpleCommonUtils;

/* loaded from: classes5.dex */
public class ChatInputViewChat extends LinearLayout implements TextWatcher, View.OnClickListener, ViewTreeObserver.OnPreDrawListener, CameraEventListener, OnFileSelectedListener, RecordControllerView.OnRecordActionListener {

    /* renamed from: a */
    public static int f48497a = 831;

    /* renamed from: e */
    private static final String f48498e = "ChatInputView";

    /* renamed from: A */
    private LinearLayout f48499A;

    /* renamed from: B */
    private ProgressButton f48500B;

    /* renamed from: C */
    private Button f48501C;

    /* renamed from: D */
    private Button f48502D;

    /* renamed from: E */
    private LinearLayout f48503E;

    /* renamed from: F */
    private RecordControllerView f48504F;

    /* renamed from: G */
    private Chronometer f48505G;

    /* renamed from: H */
    private TextView f48506H;

    /* renamed from: I */
    private RecordVoiceButton f48507I;

    /* renamed from: J */
    private ImageButton f48508J;

    /* renamed from: K */
    private FrameLayout f48509K;

    /* renamed from: L */
    private TextureView f48510L;

    /* renamed from: M */
    private ImageButton f48511M;

    /* renamed from: N */
    private ImageButton f48512N;

    /* renamed from: O */
    private ImageButton f48513O;

    /* renamed from: P */
    private ImageButton f48514P;

    /* renamed from: Q */
    private ImageButton f48515Q;

    /* renamed from: R */
    private OnMenuClickListener f48516R;

    /* renamed from: S */
    private OnCameraCallbackListener f48517S;

    /* renamed from: T */
    private OnClickEditTextListener f48518T;

    /* renamed from: U */
    private CameraControllerListener f48519U;

    /* renamed from: V */
    private RecordVoiceListener f48520V;

    /* renamed from: W */
    private EmojiView f48521W;

    /* renamed from: aA */
    private Context f48522aA;

    /* renamed from: aC */
    private View f48524aC;

    /* renamed from: aD */
    private View f48525aD;

    /* renamed from: aE */
    private View f48526aE;

    /* renamed from: aF */
    private View f48527aF;

    /* renamed from: aG */
    private LinearLayout f48528aG;

    /* renamed from: aH */
    private LinearLayout f48529aH;

    /* renamed from: aI */
    private ImageView f48530aI;

    /* renamed from: aJ */
    private ImageView f48531aJ;

    /* renamed from: aK */
    private TextView f48532aK;

    /* renamed from: aL */
    private TextView f48533aL;

    /* renamed from: aM */
    private C14014a f48534aM;

    /* renamed from: aa */
    private ChatInputStyle f48538aa;

    /* renamed from: ab */
    private InputMethodManager f48539ab;

    /* renamed from: ac */
    private Window f48540ac;

    /* renamed from: ad */
    private int f48541ad;

    /* renamed from: ae */
    private int f48542ae;

    /* renamed from: af */
    private int f48543af;

    /* renamed from: ag */
    private int f48544ag;

    /* renamed from: ah */
    private int f48545ah;

    /* renamed from: ai */
    private boolean f48546ai;

    /* renamed from: aj */
    private long f48547aj;

    /* renamed from: ap */
    private String f48553ap;

    /* renamed from: aq */
    private int f48554aq;

    /* renamed from: ar */
    private boolean f48555ar;

    /* renamed from: as */
    private FileInputStream f48556as;

    /* renamed from: at */
    private FileDescriptor f48557at;

    /* renamed from: au */
    private boolean f48558au;

    /* renamed from: av */
    private File f48559av;

    /* renamed from: aw */
    private CameraSupport f48560aw;

    /* renamed from: b */
    SelectPhotoView f48564b;

    /* renamed from: m */
    private EmoticonsEditText f48574m;

    /* renamed from: n */
    private TextView f48575n;

    /* renamed from: o */
    private CharSequence f48576o;

    /* renamed from: p */
    private Space f48577p;

    /* renamed from: q */
    private Space f48578q;

    /* renamed from: r */
    private ImageButton f48579r;

    /* renamed from: s */
    private ImageButton f48580s;

    /* renamed from: t */
    private ImageButton f48581t;

    /* renamed from: u */
    private ImageButton f48582u;

    /* renamed from: v */
    private ImageButton f48583v;

    /* renamed from: w */
    private LinearLayout f48584w;

    /* renamed from: x */
    private LinearLayout f48585x;

    /* renamed from: y */
    private FrameLayout f48586y;

    /* renamed from: z */
    private RelativeLayout f48587z;

    /* renamed from: f */
    private ChatInputModel f48567f = ChatInputModel.MODELA;

    /* renamed from: g */
    private boolean f48568g = false;

    /* renamed from: h */
    private StoredMessage f48569h = null;

    /* renamed from: i */
    private boolean f48570i = true;

    /* renamed from: j */
    private String f48571j = null;

    /* renamed from: k */
    private Drawable f48572k = null;

    /* renamed from: l */
    private JSONArray f48573l = null;

    /* renamed from: ak */
    private boolean f48548ak = false;

    /* renamed from: al */
    private MediaPlayer f48549al = new MediaPlayer();

    /* renamed from: am */
    private boolean f48550am = false;

    /* renamed from: an */
    private boolean f48551an = false;

    /* renamed from: ao */
    private boolean f48552ao = false;

    /* renamed from: ax */
    private int f48561ax = -1;

    /* renamed from: ay */
    private boolean f48562ay = true;

    /* renamed from: az */
    private boolean f48563az = false;

    /* renamed from: aB */
    private Rect f48523aB = new Rect();

    /* renamed from: c */
    public View.OnClickListener f48565c = new View.OnClickListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.10
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatInputViewChat.this.setReplyMessage(null);
        }
    };

    /* renamed from: d */
    EmoticonClickListener f48566d = new EmoticonClickListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.14
        @Override // p477jc.chatinput.emoji.listener.EmoticonClickListener
        public void onEmoticonClick(Object obj, int i, boolean z) {
            if (z) {
                SimpleCommonUtils.delClick(ChatInputViewChat.this.f48574m);
            } else if (obj != null && i != Constants.EMOTICON_CLICK_BIGIMAGE) {
                String str = null;
                if (obj instanceof EmojiBean) {
                    str = ((EmojiBean) obj).emoji;
                } else if (obj instanceof EmoticonEntity) {
                    str = ((EmoticonEntity) obj).getContent();
                }
                if (!TextUtils.isEmpty(str)) {
                    ChatInputViewChat.this.f48574m.getText().insert(ChatInputViewChat.this.f48574m.getSelectionStart(), str);
                }
            }
        }
    };

    /* renamed from: aN */
    private View.OnClickListener f48535aN = new View.OnClickListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.16
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ChatInputViewChat.this.f48570i) {
                JCCoreApplication.showJcToast(" 已锁定");
            } else if (view.getId() == C13465R.C13468id.aurora_menuitem_ib_send) {
                if (ChatInputViewChat.this.m25392w()) {
                    ChatInputViewChat.this.f48574m.setText("");
                }
                if (ChatInputViewChat.this.f48564b.getSelectFiles() != null && ChatInputViewChat.this.f48564b.getSelectFiles().size() > 0) {
                    ChatInputViewChat.this.f48516R.onSendFiles(ChatInputViewChat.this.f48564b.getSelectFiles());
                    ChatInputViewChat.this.f48583v.setImageDrawable(ContextCompat.getDrawable(ChatInputViewChat.this.getContext(), C13465R.C13467drawable.jccore_aurora_menuitem_send));
                    ChatInputViewChat.this.f48575n.setVisibility(4);
                    ChatInputViewChat.this.f48564b.resetCheckState();
                    ChatInputViewChat.this.m25436c();
                    ChatInputViewChat.this.f48539ab.hideSoftInputFromWindow(ChatInputViewChat.this.getWindowToken(), 0);
                    ChatInputViewChat.this.f48540ac.setSoftInputMode(16);
                }
            } else {
                ChatInputViewChat.this.f48534aM.m25382a();
                if (view.getId() == C13465R.C13468id.aurora_ll_menuitem_voice_container) {
                    if (ChatInputViewChat.this.f48516R != null && ChatInputViewChat.this.f48516R.switchToMicrophoneMode()) {
                        if (!(ChatInputViewChat.this.f48587z.getVisibility() == 0 && ChatInputViewChat.this.f48586y.getVisibility() == 0)) {
                            if (ChatInputViewChat.this.m25406p()) {
                                ChatInputViewChat.this.f48546ai = true;
                                EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewChat.this.f48574m);
                            } else {
                                ChatInputViewChat.this.m25430e();
                            }
                            ChatInputViewChat.this.m25427f();
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (view.getId() == C13465R.C13468id.aurora_ll_menuitem_photo_container) {
                    ChatInputViewChat.this.f48574m.clearFocus();
                    if (ChatInputViewChat.this.f48516R != null && ChatInputViewChat.this.f48516R.switchToGalleryMode()) {
                        if (ChatInputViewChat.this.m25406p()) {
                            EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewChat.this.f48574m);
                        }
                        if (ChatInputViewChat.this.f48586y.getVisibility() == 0) {
                            ChatInputViewChat.this.m25436c();
                        }
                        MessageActivity messageActivity = MessageActivity.f48025a;
                        if (messageActivity != null && !messageActivity.isDestroyed() && !messageActivity.isFinishing() && messageActivity.f48031f != null) {
                            messageActivity.m25679a(101);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (view.getId() == C13465R.C13468id.aurora_ll_menuitem_camera_container) {
                    ChatInputViewChat.this.f48574m.clearFocus();
                    if (ChatInputViewChat.this.f48516R != null && ChatInputViewChat.this.f48516R.switchToCameraMode()) {
                        if (ChatInputViewChat.this.m25406p()) {
                            EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewChat.this.f48574m);
                        }
                        if (ChatInputViewChat.this.f48586y.getVisibility() == 0) {
                            ChatInputViewChat.this.m25436c();
                        }
                        MessageActivity messageActivity2 = MessageActivity.f48025a;
                        if (messageActivity2 != null && !messageActivity2.isDestroyed() && !messageActivity2.isFinishing() && messageActivity2.f48031f != null) {
                            messageActivity2.m25671b(103);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (view.getId() == C13465R.C13468id.aurora_ll_menuitem_emoji_container && ChatInputViewChat.this.f48516R != null && ChatInputViewChat.this.f48516R.switchToEmojiMode()) {
                    if (!(ChatInputViewChat.this.f48521W.getVisibility() == 0 && ChatInputViewChat.this.f48586y.getVisibility() == 0)) {
                        if (ChatInputViewChat.this.m25406p()) {
                            ChatInputViewChat.this.f48546ai = true;
                            EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewChat.this.f48574m);
                            ChatInputViewChat.this.m25412m();
                            ChatInputViewChat.this.f48586y.setLayoutParams(new LinearLayout.LayoutParams(-1, ChatInputViewChat.this.f48543af == 0 ? ChatInputViewChat.f48497a : ChatInputViewChat.this.f48543af));
                            return;
                        }
                        ChatInputViewChat.this.m25430e();
                        ChatInputViewChat.this.m25412m();
                        ChatInputViewChat.this.f48586y.setLayoutParams(new LinearLayout.LayoutParams(-1, ChatInputViewChat.this.f48543af == 0 ? ChatInputViewChat.f48497a : ChatInputViewChat.this.f48543af));
                        if (!ChatInputViewChat.this.f48574m.isFocused()) {
                            ChatInputViewChat.this.f48574m.requestFocus();
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
                ChatInputViewChat.this.m25436c();
            }
        }
    };

    /* renamed from: aO */
    private boolean f48536aO = true;

    /* renamed from: aP */
    private final Runnable f48537aP = new Runnable() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.9
        @Override // java.lang.Runnable
        public void run() {
            ChatInputViewChat chatInputViewChat = ChatInputViewChat.this;
            chatInputViewChat.measure(View.MeasureSpec.makeMeasureSpec(chatInputViewChat.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ChatInputViewChat.this.getHeight(), 1073741824));
            ChatInputViewChat chatInputViewChat2 = ChatInputViewChat.this;
            chatInputViewChat2.layout(chatInputViewChat2.getLeft(), ChatInputViewChat.this.getTop(), ChatInputViewChat.this.getRight(), ChatInputViewChat.this.getBottom());
        }
    };

    /* loaded from: classes5.dex */
    public enum ChatInputModel {
        MODELA,
        MODELB
    }

    public ChatInputViewChat(Context context) {
        super(context);
        m25446a(context);
    }

    public ChatInputViewChat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25445a(context, attributeSet);
    }

    public ChatInputViewChat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m25445a(context, attributeSet);
    }

    /* renamed from: a */
    private long m25440a(String str) {
        String[] split = str.split(C16737c.f52579I);
        return SystemClock.elapsedRealtime() - (split.length == 2 ? ((Integer.parseInt(split[0]) * 60) * 1000) + (Integer.parseInt(split[1]) * 1000) : 0L);
    }

    /* renamed from: a */
    private void m25446a(Context context) {
        this.f48522aA = context;
        if (this.f48572k == null) {
            Drawable drawable = context.getResources().getDrawable(C13465R.C13467drawable.jccore_icon_locked);
            this.f48572k = drawable;
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.f48572k.getMinimumHeight());
        }
        ChatInputModel chatInputModel = this.f48567f;
        ChatInputModel chatInputModel2 = ChatInputModel.MODELA;
        LinearLayout.inflate(context, C13465R.C13469layout.jcchat_view_chatinput_a, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(C13465R.C13468id.ll_empty);
        this.f48528aG = linearLayout;
        if (this.f48568g) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = (LinearLayout) findViewById(C13465R.C13468id.ll_reply);
        this.f48529aH = linearLayout2;
        if (this.f48569h == null) {
            linearLayout2.setVisibility(8);
        } else {
            linearLayout2.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(C13465R.C13468id.iv_reply_close);
        this.f48530aI = imageView;
        imageView.setOnClickListener(this.f48565c);
        this.f48531aJ = (ImageView) findViewById(C13465R.C13468id.reply_head_logo);
        this.f48532aK = (TextView) findViewById(C13465R.C13468id.reply_nickname);
        this.f48533aL = (TextView) findViewById(C13465R.C13468id.reply_content);
        this.f48584w = (LinearLayout) findViewById(C13465R.C13468id.aurora_ll_input_container);
        this.f48585x = (LinearLayout) findViewById(C13465R.C13468id.aurora_ll_menuitem_container);
        this.f48586y = (FrameLayout) findViewById(C13465R.C13468id.aurora_fl_menu_container);
        this.f48534aM = new C14014a(this, this.f48567f);
        this.f48574m = (EmoticonsEditText) findViewById(C13465R.C13468id.aurora_et_chat_input);
        this.f48579r = (ImageButton) findViewById(C13465R.C13468id.aurora_menuitem_ib_pay);
        this.f48581t = (ImageButton) findViewById(C13465R.C13468id.aurora_menuitem_ib_photo);
        this.f48580s = (ImageButton) findViewById(C13465R.C13468id.aurora_menuitem_ib_camera);
        this.f48582u = (ImageButton) findViewById(C13465R.C13468id.aurora_menuitem_ib_emoji);
        ImageButton imageButton = (ImageButton) findViewById(C13465R.C13468id.aurora_menuitem_ib_send);
        this.f48583v = imageButton;
        imageButton.setBackgroundResource(Build.VERSION.SDK_INT < 21 ? C13465R.C13467drawable.jccore_button_send21_a : C13465R.C13467drawable.jccore_button_send_a);
        this.f48583v.setEnabled(false);
        this.f48525aD = findViewById(C13465R.C13468id.aurora_ll_menuitem_pay_container);
        this.f48526aE = findViewById(C13465R.C13468id.aurora_ll_menuitem_photo_container);
        this.f48524aC = findViewById(C13465R.C13468id.aurora_ll_menuitem_camera_container);
        this.f48527aF = findViewById(C13465R.C13468id.aurora_ll_menuitem_emoji_container);
        View view = this.f48525aD;
        if (view != null) {
            view.setOnClickListener(this.f48535aN);
        }
        this.f48526aE.setOnClickListener(this.f48535aN);
        this.f48524aC.setOnClickListener(this.f48535aN);
        this.f48527aF.setOnClickListener(this.f48535aN);
        this.f48583v.setOnClickListener(this.f48535aN);
        this.f48575n = (TextView) findViewById(C13465R.C13468id.aurora_menuitem_tv_send_count);
        this.f48577p = (Space) findViewById(C13465R.C13468id.aurora_input_margin_left);
        this.f48578q = (Space) findViewById(C13465R.C13468id.aurora_input_margin_right);
        this.f48587z = (RelativeLayout) findViewById(C13465R.C13468id.aurora_rl_recordvoice_container);
        this.f48499A = (LinearLayout) findViewById(C13465R.C13468id.aurora_ll_recordvoice_preview_container);
        this.f48500B = (ProgressButton) findViewById(C13465R.C13468id.aurora_pb_recordvoice_play_audio);
        this.f48503E = (LinearLayout) findViewById(C13465R.C13468id.aurora_ll_recordvoice_content_container);
        this.f48504F = (RecordControllerView) findViewById(C13465R.C13468id.aurora_rcv_recordvoice_controller);
        this.f48505G = (Chronometer) findViewById(C13465R.C13468id.aurora_chronometer_recordvoice);
        this.f48506H = (TextView) findViewById(C13465R.C13468id.aurora_tv_recordvoice_hint);
        this.f48501C = (Button) findViewById(C13465R.C13468id.aurora_btn_recordvoice_send);
        this.f48502D = (Button) findViewById(C13465R.C13468id.aurora_btn_recordvoice_cancel);
        this.f48507I = (RecordVoiceButton) findViewById(C13465R.C13468id.aurora_rvb_recordvoice_record);
        this.f48509K = (FrameLayout) findViewById(C13465R.C13468id.aurora_fl_camera_container);
        this.f48510L = (TextureView) findViewById(C13465R.C13468id.aurora_txtv_camera_texture);
        this.f48512N = (ImageButton) findViewById(C13465R.C13468id.aurora_ib_camera_close);
        this.f48514P = (ImageButton) findViewById(C13465R.C13468id.aurora_ib_camera_full_screen);
        this.f48515Q = (ImageButton) findViewById(C13465R.C13468id.aurora_ib_camera_record_video);
        this.f48511M = (ImageButton) findViewById(C13465R.C13468id.aurora_ib_camera_capture);
        this.f48513O = (ImageButton) findViewById(C13465R.C13468id.aurora_ib_camera_switch);
        this.f48564b = (SelectPhotoView) findViewById(C13465R.C13468id.aurora_view_selectphoto);
        this.f48508J = (ImageButton) findViewById(C13465R.C13468id.aurora_imagebtn_selectphoto_album);
        this.f48564b.setOnFileSelectedListener(this);
        this.f48564b.initData();
        this.f48521W = (EmojiView) findViewById(C13465R.C13468id.aurora_rl_emoji_container);
        this.f48586y.setVisibility(8);
        this.f48574m.addTextChangedListener(this);
        this.f48574m.setOnBackKeyClickListener(new EmoticonsEditText.OnBackKeyClickListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.11
            @Override // p477jc.chatinput.emoji.widget.EmoticonsEditText.OnBackKeyClickListener
            public void onBackKeyClick() {
                if (ChatInputViewChat.this.f48586y.getVisibility() == 0) {
                    ChatInputViewChat.this.m25436c();
                } else if (ChatInputViewChat.this.m25406p()) {
                    EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewChat.this.f48574m);
                }
            }
        });
        this.f48507I.setRecordController(this.f48504F);
        this.f48500B.setOnClickListener(this);
        this.f48502D.setOnClickListener(this);
        this.f48501C.setOnClickListener(this);
        this.f48512N.setOnClickListener(this);
        this.f48514P.setOnClickListener(this);
        this.f48515Q.setOnClickListener(this);
        this.f48511M.setOnClickListener(this);
        this.f48513O.setOnClickListener(this);
        this.f48539ab = (InputMethodManager) context.getSystemService("input_method");
        this.f48540ac = ((Activity) context).getWindow();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.f48541ad = i;
        this.f48542ae = displayMetrics.heightPixels;
        this.f48504F.setWidth(i);
        this.f48504F.setOnControllerListener(this);
        getViewTreeObserver().addOnPreDrawListener(this);
        this.f48574m.setOnTouchListener(new View.OnTouchListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.12
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                if (ChatInputViewChat.this.f48518T != null) {
                    ChatInputViewChat.this.f48518T.onTouchEditText();
                }
                if (ChatInputViewChat.this.f48574m.isFocused()) {
                    return false;
                }
                ChatInputViewChat.this.f48574m.setFocusable(true);
                ChatInputViewChat.this.f48574m.setFocusableInTouchMode(true);
                return false;
            }
        });
        this.f48521W.getDelete().setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                SimpleCommonUtils.delClick(ChatInputViewChat.this.f48574m);
            }
        });
    }

    /* renamed from: a */
    private void m25445a(Context context, AttributeSet attributeSet) {
        m25446a(context);
        if (attributeSet != null) {
            this.f48538aa = ChatInputStyle.parse(context, attributeSet);
        }
        this.f48574m.setMaxLines(this.f48538aa.getInputMaxLines());
        this.f48574m.setHint(this.f48538aa.getInputHint());
        this.f48574m.setText(this.f48538aa.getInputText());
        int i = 0;
        this.f48574m.setTextSize(0, this.f48538aa.getInputTextSize());
        this.f48574m.setTextColor(this.f48538aa.getInputTextColor());
        this.f48574m.setHintTextColor(this.f48538aa.getInputHintColor());
        this.f48577p.getLayoutParams().width = this.f48538aa.getInputMarginLeft();
        this.f48578q.getLayoutParams().width = this.f48538aa.getInputMarginRight();
        this.f48581t.setBackground(this.f48538aa.getPhotoBtnBg());
        this.f48581t.setImageResource(this.f48538aa.getPhotoBtnIcon());
        this.f48580s.setBackground(this.f48538aa.getCameraBtnBg());
        this.f48580s.setImageResource(this.f48538aa.getCameraBtnIcon());
        this.f48575n.setBackground(this.f48538aa.getSendCountBg());
        ImageButton imageButton = this.f48508J;
        if (!this.f48538aa.getShowSelectAlbum()) {
            i = 4;
        }
        imageButton.setVisibility(i);
        MediaPlayer mediaPlayer = this.f48549al;
        if (mediaPlayer != null) {
            mediaPlayer.setAudioStreamType(2);
            this.f48549al.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.15
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer2, int i2, int i3) {
                    return false;
                }
            });
        }
        SimpleCommonUtils.initEmoticonsEditText(this.f48574m);
        this.f48521W.setAdapter(SimpleCommonUtils.getCommonAdapter(this.f48522aA, this.f48566d));
    }

    /* renamed from: a */
    private void m25444a(ImageButton imageButton, final boolean z, final boolean z2) {
        Drawable findDrawableByLayerId;
        if (z) {
            this.f48583v.setEnabled(true);
            if (Build.VERSION.SDK_INT >= 21) {
                Drawable background = this.f48583v.getBackground();
                if ((background instanceof RippleDrawable) && (findDrawableByLayerId = ((RippleDrawable) background).findDrawableByLayerId(C13465R.C13468id.mybg)) != null) {
                    findDrawableByLayerId.setColorFilter(JCChatTemplateUtil.m26123a().m26114g(), PorterDuff.Mode.SRC_ATOP);
                    return;
                }
                return;
            }
            return;
        }
        float[] fArr = {0.6f};
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(imageButton, "scaleX", fArr), ObjectAnimator.ofFloat(imageButton, "scaleY", fArr));
        animatorSet.setDuration(100L);
        float[] fArr2 = {1.0f};
        final AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(imageButton, "scaleX", fArr2), ObjectAnimator.ofFloat(imageButton, "scaleY", fArr2));
        animatorSet2.setDuration(100L);
        animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.7
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ChatInputViewChat.this.f48575n.bringToFront();
                if (Build.VERSION.SDK_INT <= 19) {
                    ChatInputViewChat.this.requestLayout();
                    ChatInputViewChat.this.invalidate();
                }
                if (ChatInputViewChat.this.f48564b.getSelectFiles() != null && ChatInputViewChat.this.f48564b.getSelectFiles().size() > 0) {
                    ChatInputViewChat.this.f48575n.setVisibility(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Drawable drawable;
                int i;
                if (z) {
                    ChatInputViewChat.this.f48583v.setEnabled(true);
                    if (Build.VERSION.SDK_INT >= 21) {
                        Drawable background2 = ChatInputViewChat.this.f48583v.getBackground();
                        if ((background2 instanceof RippleDrawable) && (drawable = ((RippleDrawable) background2).findDrawableByLayerId(C13465R.C13468id.mybg)) != null) {
                            i = JCChatTemplateUtil.m26123a().m26114g();
                            drawable.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
                        }
                    }
                } else {
                    ChatInputViewChat.this.f48583v.setEnabled(false);
                    if (Build.VERSION.SDK_INT >= 21) {
                        Drawable background3 = ChatInputViewChat.this.f48583v.getBackground();
                        if ((background3 instanceof RippleDrawable) && (drawable = ((RippleDrawable) background3).findDrawableByLayerId(C13465R.C13468id.mybg)) != null) {
                            i = Color.parseColor("#cccccc");
                            drawable.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
                        }
                    }
                }
                animatorSet2.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (!z && z2) {
                    ChatInputViewChat.this.f48575n.setVisibility(4);
                }
            }
        });
        animatorSet.start();
    }

    /* renamed from: s */
    private void m25400s() {
        try {
            try {
                try {
                    this.f48549al.reset();
                    FileInputStream fileInputStream = new FileInputStream(this.f48507I.getRecordFile());
                    this.f48556as = fileInputStream;
                    FileDescriptor fd = fileInputStream.getFD();
                    this.f48557at = fd;
                    this.f48549al.setDataSource(fd);
                    if (this.f48558au) {
                        this.f48549al.setAudioStreamType(0);
                    } else {
                        this.f48549al.setAudioStreamType(3);
                    }
                    this.f48549al.prepare();
                    this.f48549al.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.2
                        @Override // android.media.MediaPlayer.OnPreparedListener
                        public void onPrepared(MediaPlayer mediaPlayer) {
                            ChatInputViewChat.this.f48505G.setBase(SystemClock.elapsedRealtime());
                            ChatInputViewChat.this.f48500B.startPlay();
                            ChatInputViewChat.this.f48505G.start();
                            mediaPlayer.start();
                            ChatInputViewChat.this.f48548ak = true;
                        }
                    });
                    this.f48549al.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.3
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public void onCompletion(MediaPlayer mediaPlayer) {
                            mediaPlayer.stop();
                            ChatInputViewChat.this.f48555ar = false;
                            ChatInputViewChat.this.f48505G.stop();
                            ChatInputViewChat.this.f48548ak = false;
                            ChatInputViewChat.this.f48500B.finishPlay();
                        }
                    });
                    if (this.f48556as != null) {
                        this.f48556as.close();
                    }
                } catch (Throwable th) {
                    try {
                        if (this.f48556as != null) {
                            this.f48556as.close();
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                Toast.makeText(getContext(), getContext().getString(C13465R.string.jccore_file_not_found_toast), 0).show();
                e2.printStackTrace();
                if (this.f48556as != null) {
                    this.f48556as.close();
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    private void setCursor(Drawable drawable) {
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(this.f48574m, drawable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: t */
    private void m25398t() {
        try {
            this.f48560aw.release();
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f48549al = mediaPlayer;
            mediaPlayer.setDataSource(this.f48553ap);
            Surface surface = new Surface(this.f48510L.getSurfaceTexture());
            this.f48549al.setSurface(surface);
            surface.release();
            this.f48549al.setLooping(true);
            this.f48549al.prepareAsync();
            this.f48549al.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.4
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer2) {
                    mediaPlayer2.start();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: u */
    private void m25396u() {
        Activity activity = (Activity) getContext();
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags |= 1024;
        activity.getWindow().setAttributes(attributes);
        activity.getWindow().addFlags(512);
        this.f48514P.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_recover_screen);
        this.f48514P.setVisibility(0);
        this.f48584w.setVisibility(8);
        this.f48585x.setVisibility(8);
        int i = this.f48542ae;
        if (Build.VERSION.SDK_INT >= 17) {
            Display defaultDisplay = this.f48540ac.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            i = displayMetrics.heightPixels;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.f48511M.getLayoutParams());
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, m25447a(40.0f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(marginLayoutParams);
        layoutParams.gravity = 81;
        this.f48511M.setLayoutParams(layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(this.f48515Q.getLayoutParams());
        marginLayoutParams2.setMargins(m25447a(20.0f), marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, m25447a(48.0f));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams2);
        layoutParams2.gravity = 8388691;
        this.f48515Q.setLayoutParams(layoutParams2);
        ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(this.f48513O.getLayoutParams());
        marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, m25447a(20.0f), m25447a(48.0f));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(marginLayoutParams3);
        layoutParams3.gravity = 8388693;
        this.f48513O.setLayoutParams(layoutParams3);
        this.f48586y.setLayoutParams(new LinearLayout.LayoutParams(-1, i));
        this.f48510L.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
        this.f48563az = true;
    }

    /* renamed from: v */
    private void m25394v() {
        final Activity activity = (Activity) getContext();
        activity.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.6
            @Override // java.lang.Runnable
            public void run() {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                attributes.flags &= -1025;
                activity.getWindow().setAttributes(attributes);
                activity.getWindow().clearFlags(512);
                ChatInputViewChat.this.f48563az = false;
                ChatInputViewChat.this.f48551an = false;
                ChatInputViewChat.this.f48550am = false;
                int i = 8;
                ChatInputViewChat.this.f48512N.setVisibility(8);
                ChatInputViewChat.this.f48514P.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_full_screen);
                ChatInputViewChat.this.f48514P.setVisibility(0);
                ChatInputViewChat.this.f48584w.setVisibility(0);
                LinearLayout linearLayout = ChatInputViewChat.this.f48585x;
                if (ChatInputViewChat.this.m25402r()) {
                    i = 0;
                }
                linearLayout.setVisibility(i);
                int i2 = ChatInputViewChat.f48497a;
                if (ChatInputViewChat.this.f48543af != 0) {
                    i2 = ChatInputViewChat.this.f48543af;
                }
                ChatInputViewChat.this.setMenuContainerHeight(i2);
                ChatInputViewChat.this.f48510L.setLayoutParams(new FrameLayout.LayoutParams(-1, i2));
                ChatInputViewChat.this.f48515Q.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_record_video);
                ChatInputViewChat.this.m25416k();
                ChatInputViewChat.this.f48513O.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_switch_camera);
                ChatInputViewChat.this.f48513O.setVisibility(0);
                ChatInputViewChat.this.f48511M.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_menuitem_send_pres);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(ChatInputViewChat.this.f48511M.getLayoutParams());
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, ChatInputViewChat.this.m25447a(12.0f));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(marginLayoutParams);
                layoutParams.gravity = 81;
                ChatInputViewChat.this.f48511M.setLayoutParams(layoutParams);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(ChatInputViewChat.this.f48515Q.getLayoutParams());
                marginLayoutParams2.setMargins(ChatInputViewChat.this.m25447a(20.0f), marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, ChatInputViewChat.this.m25447a(20.0f));
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams2);
                layoutParams2.gravity = 8388691;
                ChatInputViewChat.this.f48515Q.setLayoutParams(layoutParams2);
                ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(ChatInputViewChat.this.f48513O.getLayoutParams());
                marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, ChatInputViewChat.this.m25447a(20.0f), ChatInputViewChat.this.m25447a(20.0f));
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(marginLayoutParams3);
                layoutParams3.gravity = 8388693;
                ChatInputViewChat.this.f48513O.setLayoutParams(layoutParams3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public boolean m25392w() {
        OnMenuClickListener onMenuClickListener = this.f48516R;
        return onMenuClickListener != null && onMenuClickListener.onSendTextMessage(this.f48576o);
    }

    /* renamed from: a */
    public int m25447a(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public void m25448a() {
        try {
            this.f48549al.pause();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m25443a(ChatInputModel chatInputModel) {
        this.f48567f = chatInputModel;
        this.f48568g = true;
        removeAllViews();
        m25445a(getContext(), (AttributeSet) null);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    /* renamed from: b */
    public void m25439b() {
        this.f48560aw = Build.VERSION.SDK_INT >= 21 ? new CameraNew(getContext(), this.f48510L) : new CameraOld(getContext(), this.f48510L);
        ViewGroup.LayoutParams layoutParams = this.f48510L.getLayoutParams();
        int i = this.f48543af;
        if (i == 0) {
            i = f48497a;
        }
        layoutParams.height = i;
        this.f48510L.setLayoutParams(layoutParams);
        Log.e("ChatInputView", "TextureView height: " + this.f48510L.getHeight());
        this.f48560aw.setCameraCallbackListener(this.f48517S);
        this.f48560aw.setCameraEventListener(this);
        int i2 = 0;
        while (true) {
            if (i2 >= Camera.getNumberOfCameras()) {
                break;
            }
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i2, cameraInfo);
            if (cameraInfo.facing == 0) {
                this.f48561ax = i2;
                this.f48562ay = true;
                break;
            }
            i2++;
        }
        if (this.f48510L.isAvailable()) {
            this.f48560aw.open(this.f48561ax, this.f48541ad, f48497a, this.f48562ay, this.f48538aa.getCameraQuality());
        } else {
            this.f48510L.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.5
                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
                    Log.d("ChatInputView", "Opening camera");
                    if (ChatInputViewChat.this.f48560aw == null) {
                        ChatInputViewChat.this.m25439b();
                    } else {
                        ChatInputViewChat.this.f48560aw.open(ChatInputViewChat.this.f48561ax, i3, i4, ChatInputViewChat.this.f48562ay, ChatInputViewChat.this.f48538aa.getCameraQuality());
                    }
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                    if (ChatInputViewChat.this.f48560aw == null) {
                        return false;
                    }
                    ChatInputViewChat.this.f48560aw.release();
                    return false;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
                    Log.d("ChatInputView", "Texture size changed, Opening camera");
                    if (ChatInputViewChat.this.f48510L.getVisibility() == 0 && ChatInputViewChat.this.f48560aw != null) {
                        ChatInputViewChat.this.f48560aw.open(ChatInputViewChat.this.f48561ax, i3, i4, ChatInputViewChat.this.f48562ay, ChatInputViewChat.this.f48538aa.getCameraQuality());
                    }
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }
            });
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* renamed from: c */
    public void m25436c() {
        this.f48534aM.m25382a();
        this.f48586y.setVisibility(8);
        CameraSupport cameraSupport = this.f48560aw;
        if (cameraSupport != null) {
            cameraSupport.release();
            this.f48560aw = null;
        }
        this.f48582u.setImageResource(C13465R.C13467drawable.jccore_inputbar_icon_emoji_default);
    }

    /* renamed from: d */
    public void m25433d() {
        this.f48586y.setVisibility(4);
    }

    /* renamed from: e */
    public void m25430e() {
        EmoticonsKeyboardUtils.closeSoftKeyboard(this.f48574m);
        this.f48586y.setVisibility(0);
    }

    /* renamed from: f */
    public void m25427f() {
        this.f48564b.setVisibility(8);
        this.f48509K.setVisibility(8);
        this.f48521W.setVisibility(8);
        this.f48587z.setVisibility(0);
        this.f48503E.setVisibility(0);
        this.f48499A.setVisibility(8);
    }

    /* renamed from: g */
    public void m25424g() {
        this.f48587z.setVisibility(8);
    }

    public ImageButton getCameraBtn() {
        return this.f48580s;
    }

    public View getCameraBtnContainer() {
        return this.f48524aC;
    }

    public FrameLayout getCameraContainer() {
        return this.f48509K;
    }

    public LinearLayout getChatInputContainer() {
        return this.f48584w;
    }

    public int getDistanceFromInputToBottom() {
        (m25402r() ? this.f48585x : this.f48584w).getGlobalVisibleRect(this.f48523aB);
        return this.f48542ae - this.f48523aB.bottom;
    }

    public ImageButton getEmojiBtn() {
        return this.f48582u;
    }

    public View getEmojiBtnContainer() {
        return this.f48527aF;
    }

    public EmojiView getEmojiContainer() {
        return this.f48521W;
    }

    public EditText getInputView() {
        return this.f48574m;
    }

    public FrameLayout getMenuContainer() {
        return this.f48586y;
    }

    public LinearLayout getMenuItemContainer() {
        return this.f48585x;
    }

    public C14014a getMenuManager() {
        return this.f48534aM;
    }

    public int getMenuState() {
        return this.f48586y.getVisibility();
    }

    public ImageButton getPayBtn() {
        return this.f48579r;
    }

    public View getPayeBtnContainer() {
        return this.f48525aD;
    }

    public ImageButton getPhotoBtn() {
        return this.f48581t;
    }

    public View getPhotoBtnContainer() {
        return this.f48526aE;
    }

    public ImageButton getRecordVideoBtn() {
        return this.f48515Q;
    }

    public RecordVoiceButton getRecordVoiceButton() {
        return this.f48507I;
    }

    public StoredMessage getReplyMessage() {
        return this.f48569h;
    }

    public ImageButton getSelectAlbumBtn() {
        return this.f48508J;
    }

    public SelectPhotoView getSelectPhotoView() {
        return this.f48564b;
    }

    public FrameLayout getSelectPictureContainer() {
        return this.f48564b;
    }

    public ImageButton getSendBtn() {
        return this.f48583v;
    }

    public int getSoftKeyboardHeight() {
        int i = this.f48543af;
        return i > 0 ? i : f48497a;
    }

    public ChatInputStyle getStyle() {
        return this.f48538aa;
    }

    public RelativeLayout getVoiceContainer() {
        return this.f48587z;
    }

    /* renamed from: h */
    public void m25422h() {
        this.f48587z.setVisibility(8);
        this.f48509K.setVisibility(8);
        this.f48521W.setVisibility(8);
        this.f48564b.setVisibility(0);
    }

    /* renamed from: i */
    public void m25420i() {
        this.f48564b.setVisibility(8);
    }

    /* renamed from: j */
    public void m25418j() {
        this.f48587z.setVisibility(8);
        this.f48564b.setVisibility(8);
        this.f48521W.setVisibility(8);
        this.f48509K.setVisibility(0);
    }

    /* renamed from: k */
    public void m25416k() {
        int i;
        ImageButton imageButton;
        if (this.f48515Q.getTag() == null || !(this.f48515Q.getTag() instanceof String) || !((String) this.f48515Q.getTag()).equals("GONE")) {
            imageButton = this.f48515Q;
            i = 0;
        } else {
            imageButton = this.f48515Q;
            i = 8;
        }
        imageButton.setVisibility(i);
    }

    /* renamed from: l */
    public void m25414l() {
        CameraSupport cameraSupport = this.f48560aw;
        if (cameraSupport != null) {
            cameraSupport.release();
            this.f48560aw = null;
        }
        this.f48509K.setVisibility(8);
        this.f48510L.setLayoutParams(new FrameLayout.LayoutParams(-1, f48497a));
    }

    /* renamed from: m */
    public void m25412m() {
        this.f48587z.setVisibility(8);
        this.f48564b.setVisibility(8);
        this.f48509K.setVisibility(8);
        this.f48521W.setVisibility(0);
        this.f48582u.setImageResource(C13465R.C13467drawable.jccore_inputbar_icon_emoji_select);
    }

    /* renamed from: n */
    public void m25410n() {
        this.f48587z.setVisibility(8);
        this.f48564b.setVisibility(8);
        this.f48509K.setVisibility(8);
        this.f48521W.setVisibility(8);
        this.f48582u.setImageResource(C13465R.C13467drawable.jccore_inputbar_icon_emoji_default);
    }

    /* renamed from: o */
    public void m25408o() {
        this.f48521W.setVisibility(8);
        this.f48582u.setImageResource(C13465R.C13467drawable.jccore_inputbar_icon_emoji_default);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f48549al == null) {
            this.f48549al = new MediaPlayer();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CameraSupport cameraSupport;
        int i;
        int width;
        int height;
        String str;
        if (view.getId() == C13465R.C13468id.aurora_pb_recordvoice_play_audio) {
            if (this.f48548ak) {
                this.f48555ar = true;
                this.f48549al.pause();
                this.f48505G.stop();
                this.f48548ak = false;
                this.f48500B.stopPlay();
            } else if (this.f48555ar) {
                this.f48500B.startPlay();
                this.f48549al.start();
                this.f48548ak = true;
                Chronometer chronometer = this.f48505G;
                chronometer.setBase(m25440a(chronometer.getText().toString()));
                this.f48505G.start();
            } else {
                m25400s();
            }
        } else if (view.getId() == C13465R.C13468id.aurora_btn_recordvoice_cancel) {
            this.f48499A.setVisibility(8);
            this.f48503E.setVisibility(0);
            this.f48507I.cancelRecord();
            this.f48505G.setText("00:00");
            RecordVoiceListener recordVoiceListener = this.f48520V;
            if (recordVoiceListener != null) {
                recordVoiceListener.onPreviewCancel();
            }
        } else if (view.getId() == C13465R.C13468id.aurora_btn_recordvoice_send) {
            this.f48499A.setVisibility(8);
            m25436c();
            this.f48507I.finishRecord();
            this.f48505G.setText("00:00");
            RecordVoiceListener recordVoiceListener2 = this.f48520V;
            if (recordVoiceListener2 != null) {
                recordVoiceListener2.onPreviewSend();
            }
        } else if (view.getId() == C13465R.C13468id.aurora_ib_camera_full_screen) {
            if (!this.f48563az) {
                CameraControllerListener cameraControllerListener = this.f48519U;
                if (cameraControllerListener != null) {
                    cameraControllerListener.onFullScreenClick();
                }
                m25396u();
                return;
            }
            CameraControllerListener cameraControllerListener2 = this.f48519U;
            if (cameraControllerListener2 != null) {
                cameraControllerListener2.onRecoverScreenClick();
            }
            m25394v();
        } else if (view.getId() == C13465R.C13468id.aurora_ib_camera_record_video) {
            CameraControllerListener cameraControllerListener3 = this.f48519U;
            if (cameraControllerListener3 != null) {
                cameraControllerListener3.onSwitchCameraModeClick(!this.f48550am);
            }
            if (!this.f48550am) {
                this.f48550am = true;
                this.f48511M.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_record_video_start);
                this.f48515Q.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_camera);
                m25396u();
                this.f48512N.setVisibility(0);
                return;
            }
            this.f48550am = false;
            this.f48515Q.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_record_video);
            this.f48511M.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_menuitem_send_pres);
            this.f48514P.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_recover_screen);
            this.f48514P.setVisibility(0);
            this.f48512N.setVisibility(8);
        } else if (view.getId() == C13465R.C13468id.aurora_ib_camera_capture) {
            if (this.f48550am) {
                if (!this.f48551an) {
                    this.f48560aw.startRecordingVideo();
                    new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.17
                        @Override // java.lang.Runnable
                        public void run() {
                            ChatInputViewChat.this.f48511M.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_record_video_stop);
                            ChatInputViewChat.this.f48515Q.setVisibility(8);
                            ChatInputViewChat.this.f48513O.setVisibility(8);
                            ChatInputViewChat.this.f48512N.setVisibility(0);
                        }
                    }, 200L);
                    this.f48551an = true;
                    return;
                }
                this.f48553ap = this.f48560aw.finishRecordingVideo();
                this.f48551an = false;
                this.f48550am = false;
                this.f48552ao = true;
                this.f48511M.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_menuitem_send_pres);
                this.f48515Q.setVisibility(8);
                this.f48513O.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_delete_video);
                this.f48513O.setVisibility(0);
                if (this.f48553ap != null) {
                    m25398t();
                }
            } else if (this.f48552ao) {
                if (!(this.f48516R == null || (str = this.f48553ap) == null)) {
                    File file = new File(str);
                    VideoItem videoItem = new VideoItem(this.f48553ap, file.getName(), file.length() + "", System.currentTimeMillis() + "", this.f48549al.getDuration() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(videoItem);
                    this.f48516R.onSendFiles(arrayList);
                    this.f48553ap = null;
                }
                this.f48552ao = false;
                this.f48549al.stop();
                this.f48549al.release();
                m25394v();
                m25436c();
            } else {
                this.f48560aw.takePicture();
            }
        } else if (view.getId() == C13465R.C13468id.aurora_ib_camera_close) {
            try {
                if (this.f48519U != null) {
                    this.f48519U.onCloseCameraClick();
                }
                this.f48549al.stop();
                this.f48549al.release();
                if (this.f48560aw != null) {
                    this.f48560aw.cancelRecordingVideo();
                }
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
            m25394v();
            m25436c();
            this.f48550am = false;
            this.f48551an = false;
            if (this.f48552ao) {
                this.f48552ao = false;
            }
        } else if (view.getId() == C13465R.C13468id.aurora_ib_camera_switch) {
            if (this.f48552ao) {
                this.f48560aw.cancelRecordingVideo();
                this.f48513O.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_switch_camera);
                this.f48515Q.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_camera);
                m25416k();
                this.f48553ap = null;
                this.f48552ao = false;
                this.f48550am = true;
                this.f48511M.setBackgroundResource(C13465R.C13467drawable.jccore_aurora_preview_record_video_start);
                this.f48549al.stop();
                this.f48549al.release();
                cameraSupport = this.f48560aw;
                i = this.f48561ax;
                width = this.f48541ad;
                height = this.f48542ae;
            } else {
                for (int i2 = 0; i2 < Camera.getNumberOfCameras(); i2++) {
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(i2, cameraInfo);
                    if (this.f48562ay) {
                        if (cameraInfo.facing == 1) {
                            this.f48561ax = i2;
                            this.f48562ay = false;
                            this.f48560aw.release();
                            cameraSupport = this.f48560aw;
                            i = this.f48561ax;
                            width = this.f48510L.getWidth();
                            height = this.f48510L.getHeight();
                        }
                    } else if (cameraInfo.facing == 0) {
                        this.f48561ax = i2;
                        this.f48562ay = true;
                        this.f48560aw.release();
                        cameraSupport = this.f48560aw;
                        i = this.f48561ax;
                        width = this.f48510L.getWidth();
                        height = this.f48510L.getHeight();
                    }
                }
                return;
            }
            cameraSupport.open(i, width, height, this.f48562ay, this.f48538aa.getCameraQuality());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CameraSupport cameraSupport = this.f48560aw;
        if (cameraSupport != null) {
            cameraSupport.release();
        }
        MediaPlayer mediaPlayer = this.f48549al;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        getViewTreeObserver().removeOnPreDrawListener(this);
        this.f48549al = null;
    }

    @Override // p477jc.chatinput.listener.OnFileSelectedListener
    public void onFileDeselected() {
        int size = this.f48564b.getSelectFiles().size();
        Log.i("ChatInputView", "deselect file size: " + size);
        if (size > 0) {
            this.f48575n.setText(String.valueOf(size));
            return;
        }
        this.f48575n.setVisibility(4);
        if (this.f48576o.length() == 0) {
            m25444a(this.f48583v, false, true);
        }
    }

    @Override // p477jc.chatinput.listener.OnFileSelectedListener
    public void onFileSelected() {
        int size = this.f48564b.getSelectFiles().size();
        Log.i("ChatInputView", "select file size: " + size);
        if (this.f48576o.length() == 0 && size == 1) {
            m25444a(this.f48583v, true, true);
        } else if (this.f48576o.length() > 0 && this.f48575n.getVisibility() != 0) {
            this.f48575n.setVisibility(0);
        }
        this.f48575n.setText(String.valueOf(size));
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onFinish() {
        this.f48505G.stop();
        this.f48505G.setText("00:00");
        this.f48505G.setVisibility(8);
        this.f48506H.setVisibility(0);
    }

    @Override // p477jc.chatinput.listener.CameraEventListener
    public void onFinishTakePicture() {
        if (this.f48563az) {
            m25394v();
        }
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onLeftUpTapped() {
        this.f48505G.stop();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f48505G.getBase();
        this.f48547aj = elapsedRealtime;
        this.f48500B.setMax(Math.round((float) (elapsedRealtime / 1000)));
        this.f48505G.setVisibility(0);
        this.f48506H.setVisibility(4);
        this.f48499A.setVisibility(0);
        this.f48503E.setVisibility(8);
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onMovedLeft() {
        this.f48505G.setVisibility(4);
        this.f48506H.setVisibility(0);
        this.f48506H.setText(getContext().getString(C13465R.string.jccore_preview_play_audio_hint));
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onMovedRight() {
        this.f48505G.setVisibility(4);
        this.f48506H.setVisibility(0);
        this.f48506H.setText(getContext().getString(C13465R.string.jccore_cancel_record_voice_hint));
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onMoving() {
        this.f48505G.setVisibility(0);
        this.f48506H.setVisibility(4);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (this.f48546ai) {
            if (m25406p()) {
                ViewGroup.LayoutParams layoutParams = this.f48586y.getLayoutParams();
                int distanceFromInputToBottom = getDistanceFromInputToBottom();
                Log.d("ChatInputView", "Distance from bottom: " + distanceFromInputToBottom);
                if (distanceFromInputToBottom < this.f48542ae / 2 && distanceFromInputToBottom > 300 && distanceFromInputToBottom != layoutParams.height) {
                    layoutParams.height = distanceFromInputToBottom;
                    this.f48543af = distanceFromInputToBottom;
                    this.f48586y.setLayoutParams(layoutParams);
                }
                return false;
            }
            m25430e();
            this.f48546ai = false;
            return false;
        } else if (this.f48586y.getVisibility() != 0 || !m25406p()) {
            return true;
        } else {
            m25436c();
            return false;
        }
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onRightUpTapped() {
        this.f48505G.stop();
        this.f48505G.setText("00:00");
        this.f48505G.setVisibility(4);
        this.f48506H.setText(getContext().getString(C13465R.string.jccore_record_voice_hint));
        this.f48506H.setVisibility(0);
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onStart() {
        Log.e("ChatInputView", "starting chronometer");
        this.f48505G.setVisibility(0);
        this.f48506H.setVisibility(4);
        this.f48505G.setBase(SystemClock.elapsedRealtime());
        this.f48505G.start();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.f48576o = charSequence;
        if (this.f48564b.getSelectFiles() != null && this.f48564b.getSelectFiles().size() != 0) {
            return;
        }
        if ((charSequence.length() >= 1 && i == 0 && i2 == 0) || (charSequence.length() >= 1 && !this.f48583v.isEnabled())) {
            m25444a(this.f48583v, true, false);
        } else if (charSequence.length() == 0 && i2 >= 1) {
            m25444a(this.f48583v, false, false);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.f48542ae <= 0) {
            getRootView().getGlobalVisibleRect(this.f48523aB);
            this.f48542ae = this.f48523aB.bottom;
            Log.d("ChatInputView", "Window focus changed, height: " + this.f48542ae);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        CameraSupport cameraSupport;
        super.onWindowVisibilityChanged(i);
        if (i == 8 && (cameraSupport = this.f48560aw) != null) {
            cameraSupport.release();
        }
    }

    /* renamed from: p */
    public boolean m25406p() {
        return (getDistanceFromInputToBottom() > 300 && this.f48586y.getVisibility() == 8) || (getDistanceFromInputToBottom() > this.f48586y.getHeight() + 300 && this.f48586y.getVisibility() == 0);
    }

    /* renamed from: q */
    public boolean m25404q() {
        return this.f48563az;
    }

    /* renamed from: r */
    public boolean m25402r() {
        return this.f48536aO;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        post(this.f48537aP);
    }

    public void setAudioPlayByEarPhone(int i) {
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        int streamVolume = audioManager.getStreamVolume(0);
        audioManager.setMode(2);
        if (i == 0) {
            this.f48558au = false;
            audioManager.setSpeakerphoneOn(true);
            audioManager.setStreamVolume(0, audioManager.getStreamMaxVolume(0), 0);
            return;
        }
        this.f48558au = true;
        audioManager.setSpeakerphoneOn(false);
        audioManager.setStreamVolume(0, streamVolume, 0);
    }

    @Deprecated
    public void setCameraCaptureFile(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f48559av = new File(str, str2 + ".png");
    }

    public void setCameraControllerListener(CameraControllerListener cameraControllerListener) {
        this.f48519U = cameraControllerListener;
    }

    public void setCameraQuality(float f) {
        this.f48538aa.setCameraQuality(f);
    }

    public void setCustomMenuClickListener(CustomMenuEventListener customMenuEventListener) {
        this.f48534aM.m25375a(customMenuEventListener);
    }

    public void setHintText(String str) {
        this.f48571j = str;
        this.f48574m.setHint(TextUtils.isEmpty(str) ? "" : this.f48571j);
    }

    public void setLock(boolean z) {
        Drawable findDrawableByLayerId;
        this.f48570i = z;
        if (z) {
            this.f48574m.setCompoundDrawables(this.f48572k, null, null, null);
            this.f48574m.setEnabled(false);
        } else {
            this.f48574m.setCompoundDrawables(null, null, null, null);
            this.f48574m.setEnabled(true);
        }
        this.f48583v.setEnabled(false);
        if (Build.VERSION.SDK_INT >= 21) {
            Drawable background = this.f48583v.getBackground();
            if ((background instanceof RippleDrawable) && (findDrawableByLayerId = ((RippleDrawable) background).findDrawableByLayerId(C13465R.C13468id.mybg)) != null) {
                findDrawableByLayerId.setColorFilter(Color.parseColor("#cccccc"), PorterDuff.Mode.SRC_ATOP);
            }
        }
    }

    public void setMenuClickListener(OnMenuClickListener onMenuClickListener) {
        this.f48516R = onMenuClickListener;
    }

    public void setMenuContainerHeight(int i) {
        if (f48497a != i && i > 0) {
            f48497a = i;
            this.f48586y.setLayoutParams(new LinearLayout.LayoutParams(-1, i));
        }
    }

    public void setOnCameraCallbackListener(OnCameraCallbackListener onCameraCallbackListener) {
        this.f48517S = onCameraCallbackListener;
    }

    public void setOnClickEditTextListener(OnClickEditTextListener onClickEditTextListener) {
        this.f48518T = onClickEditTextListener;
    }

    public void setPendingShowMenu(boolean z) {
        this.f48546ai = z;
    }

    public void setRecordVoiceListener(RecordVoiceListener recordVoiceListener) {
        this.f48507I.setRecordVoiceListener(recordVoiceListener);
        this.f48520V = recordVoiceListener;
    }

    public void setReplyMessage(final StoredMessage storedMessage) {
        MessageActivity messageActivity = MessageActivity.f48025a;
        if (messageActivity != null && !messageActivity.isFinishing() && !messageActivity.isDestroyed() && messageActivity.f48031f != null) {
            this.f48569h = storedMessage;
            if (storedMessage == null) {
                this.f48529aH.setVisibility(8);
                return;
            }
            this.f48529aH.setVisibility(0);
            if (storedMessage.isMine()) {
                TextView textView = this.f48532aK;
                textView.setText("" + JCCoreInterface.getInstance().getJcCoreUserData().getNickname());
            } else {
                String userNickname = Cache.getTinode().getUserNickname(storedMessage.from);
                TextView textView2 = this.f48532aK;
                textView2.setText("" + userNickname);
            }
            if (storedMessage.msgType == 0) {
                new AsyncTask<Object, Object, Object>() { // from class: com.toad.jcchat.widgets.input.ChatInputViewChat.1

                    /* renamed from: a */
                    Map<String, Object> f48588a = null;

                    @Override // android.os.AsyncTask
                    protected Object doInBackground(Object[] objArr) {
                        this.f48588a = SpanFormatter.parseReply(storedMessage);
                        return null;
                    }

                    @Override // android.os.AsyncTask
                    protected void onPostExecute(Object obj) {
                        if (this.f48588a != null) {
                            String str = "" + this.f48588a.get("text");
                            if (!JCCoreHttpInterface.isNull(str)) {
                                ChatInputViewChat.this.f48533aL.setText(str);
                            } else {
                                ChatInputViewChat.this.f48533aL.setText("[图片]");
                            }
                            String str2 = "" + this.f48588a.get("reVal");
                            if (JCCoreHttpInterface.isNull(str2)) {
                                ChatInputViewChat.this.f48531aJ.setVisibility(8);
                                ChatInputViewChat.this.f48531aJ.setBackgroundColor(Color.parseColor("#FAFAFA"));
                                return;
                            }
                            ChatInputViewChat.this.f48531aJ.setVisibility(0);
                            try {
                                byte[] decode = Base64.decode(str2, 0);
                                ChatInputViewChat.this.f48531aJ.setBackground(new BitmapDrawable(ChatInputViewChat.this.getContext().getResources(), BitmapFactory.decodeByteArray(decode, 0, decode.length)));
                            } catch (ClassCastException | IllegalArgumentException | NullPointerException e) {
                                e.printStackTrace();
                                ChatInputViewChat.this.f48531aJ.setBackgroundColor(Color.parseColor("#FAFAFA"));
                            }
                            super.onPostExecute(obj);
                        }
                    }
                }.execute(new Object[0]);
            } else {
                this.f48531aJ.setVisibility(8);
                this.f48533aL.setText("");
            }
            OnClickEditTextListener onClickEditTextListener = this.f48518T;
            if (onClickEditTextListener != null) {
                onClickEditTextListener.onTouchEditText();
            }
        }
    }

    public void setShowBottomMenu(Boolean bool) {
        this.f48536aO = bool.booleanValue();
        this.f48585x.setVisibility(bool.booleanValue() ? 0 : 8);
    }
}
