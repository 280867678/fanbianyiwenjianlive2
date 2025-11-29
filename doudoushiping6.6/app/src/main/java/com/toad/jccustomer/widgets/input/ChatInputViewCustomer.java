package com.toad.jccustomer.widgets.input;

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
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerTemplateUtil;
import com.toad.jccustomer.view.MessageActivity;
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
public class ChatInputViewCustomer extends LinearLayout implements TextWatcher, View.OnClickListener, ViewTreeObserver.OnPreDrawListener, CameraEventListener, OnFileSelectedListener, RecordControllerView.OnRecordActionListener {
    public static final String TAG = "ChatInputView";
    public static int sMenuHeight = 831;
    public ImageView iv_reply_close;
    public LinearLayout ll_empty;
    public LinearLayout ll_reply;
    public ImageButton mCameraBtn;
    public View mCameraBtnContainer;
    public CameraControllerListener mCameraControllerListener;
    public FrameLayout mCameraFl;
    public OnCameraCallbackListener mCameraListener;
    public CameraSupport mCameraSupport;
    public Button mCancelSendAudioBtn;
    public ImageButton mCaptureBtn;
    public EmoticonsEditText mChatInput;
    public LinearLayout mChatInputContainer;
    public Chronometer mChronometer;
    public ImageButton mCloseBtn;
    public Context mContext;
    public OnClickEditTextListener mEditTextListener;
    public ImageButton mEmojiBtn;
    public View mEmojiBtnContainer;
    public EmojiView mEmojiRl;
    public FileDescriptor mFD;
    public FileInputStream mFIS;
    public ImageButton mFullScreenBtn;
    public int mHeight;
    public InputMethodManager mImm;
    public CharSequence mInput;
    public Space mInputMarginLeft;
    public Space mInputMarginRight;
    public boolean mIsEarPhoneOn;
    public OnMenuClickListener mListener;
    public FrameLayout mMenuContainer;
    public LinearLayout mMenuItemContainer;
    public MenuManagerCustomer mMenuManager;
    public int mNowh;
    public int mOldh;
    public ImageButton mPayBtn;
    public View mPayBtnContainer;
    public boolean mPendingShowMenu;
    public File mPhoto;
    public ImageButton mPhotoBtn;
    public View mPhotoBtnContainer;
    public ProgressButton mPreviewPlayBtn;
    public LinearLayout mPreviewPlayLl;
    public LinearLayout mRecordContentLl;
    public RecordControllerView mRecordControllerView;
    public TextView mRecordHintTv;
    public long mRecordTime;
    public ImageButton mRecordVideoBtn;
    public RecordVoiceButton mRecordVoiceBtn;
    public RecordVoiceListener mRecordVoiceListener;
    public RelativeLayout mRecordVoiceRl;
    public ImageButton mSelectAlbumIb;
    public SelectPhotoView mSelectPhotoView;
    public Button mSendAudioBtn;
    public ImageButton mSendBtn;
    public TextView mSendCountTv;
    public boolean mSetData;
    public int mSoftKeyboardHeight;
    public ChatInputStyle mStyle;
    public ImageButton mSwitchCameraBtn;
    public TextureView mTextureView;
    public int mVideoDuration;
    public String mVideoFilePath;
    public int mWidth;
    public Window mWindow;
    public TextView reply_content;
    public ImageView reply_head_logo;
    public TextView reply_nickname;
    public ChatInputModel model = ChatInputModel.MODELA;
    public boolean isInit = false;
    public StoredMessage replyMessage = null;
    public boolean isLocked = true;
    public String hintText = null;
    public Drawable lockedDrawable = null;
    public JSONArray paywayList = null;
    public boolean mPlaying = false;
    public MediaPlayer mMediaPlayer = new MediaPlayer();
    public boolean mIsRecordVideoMode = false;
    public boolean mIsRecordingVideo = false;
    public boolean mFinishRecordingVideo = false;
    public int mCameraId = -1;
    public boolean mIsBackCamera = true;
    public boolean mIsFullScreen = false;
    public Rect mRect = new Rect();
    public View.OnClickListener replyClickListener = new View.OnClickListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatInputViewCustomer.this.setReplyMessage(null);
        }
    };
    public EmoticonClickListener emoticonClickListener = new EmoticonClickListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.6
        @Override // p477jc.chatinput.emoji.listener.EmoticonClickListener
        public void onEmoticonClick(Object obj, int i, boolean z) {
            if (z) {
                SimpleCommonUtils.delClick(ChatInputViewCustomer.this.mChatInput);
            } else if (obj != null && i != Constants.EMOTICON_CLICK_BIGIMAGE) {
                String str = null;
                if (obj instanceof EmojiBean) {
                    str = ((EmojiBean) obj).emoji;
                } else if (obj instanceof EmoticonEntity) {
                    str = ((EmoticonEntity) obj).getContent();
                }
                if (!TextUtils.isEmpty(str)) {
                    ChatInputViewCustomer.this.mChatInput.getText().insert(ChatInputViewCustomer.this.mChatInput.getSelectionStart(), str);
                }
            }
        }
    };
    public View.OnClickListener onMenuItemClickListener = new View.OnClickListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.8
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ChatInputViewCustomer.this.isLocked) {
                JCCoreApplication.showJcToast(" 已锁定");
            } else if (view.getId() == C14030R.C14033id.aurora_menuitem_ib_send) {
                if (ChatInputViewCustomer.this.onSubmit()) {
                    ChatInputViewCustomer.this.mChatInput.setText("");
                }
                if (ChatInputViewCustomer.this.mSelectPhotoView.getSelectFiles() != null && ChatInputViewCustomer.this.mSelectPhotoView.getSelectFiles().size() > 0) {
                    ChatInputViewCustomer.this.mListener.onSendFiles(ChatInputViewCustomer.this.mSelectPhotoView.getSelectFiles());
                    ChatInputViewCustomer.this.mSendBtn.setImageDrawable(ContextCompat.getDrawable(ChatInputViewCustomer.this.getContext(), C14030R.C14032drawable.jccore_aurora_menuitem_send));
                    ChatInputViewCustomer.this.mSendCountTv.setVisibility(4);
                    ChatInputViewCustomer.this.mSelectPhotoView.resetCheckState();
                    ChatInputViewCustomer.this.dismissMenuLayout();
                    ChatInputViewCustomer.this.mImm.hideSoftInputFromWindow(ChatInputViewCustomer.this.getWindowToken(), 0);
                    ChatInputViewCustomer.this.mWindow.setSoftInputMode(16);
                }
            } else {
                ChatInputViewCustomer.this.mMenuManager.hideCustomMenu();
                if (view.getId() == C14030R.C14033id.aurora_ll_menuitem_voice_container) {
                    if (ChatInputViewCustomer.this.mListener != null && ChatInputViewCustomer.this.mListener.switchToMicrophoneMode()) {
                        if (!(ChatInputViewCustomer.this.mRecordVoiceRl.getVisibility() == 0 && ChatInputViewCustomer.this.mMenuContainer.getVisibility() == 0)) {
                            if (ChatInputViewCustomer.this.isKeyboardVisible()) {
                                ChatInputViewCustomer.this.mPendingShowMenu = true;
                                EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewCustomer.this.mChatInput);
                            } else {
                                ChatInputViewCustomer.this.showMenuLayout();
                            }
                            ChatInputViewCustomer.this.showRecordVoiceLayout();
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (view.getId() == C14030R.C14033id.aurora_ll_menuitem_photo_container) {
                    ChatInputViewCustomer.this.mChatInput.clearFocus();
                    if (ChatInputViewCustomer.this.mListener != null && ChatInputViewCustomer.this.mListener.switchToGalleryMode()) {
                        if (ChatInputViewCustomer.this.isKeyboardVisible()) {
                            EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewCustomer.this.mChatInput);
                        }
                        if (ChatInputViewCustomer.this.mMenuContainer.getVisibility() == 0) {
                            ChatInputViewCustomer.this.dismissMenuLayout();
                        }
                        MessageActivity messageActivity = MessageActivity.f48816C;
                        if (messageActivity != null && !messageActivity.isDestroyed() && !messageActivity.isFinishing() && messageActivity.f48836s != null) {
                            messageActivity.m25302c(101);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (view.getId() == C14030R.C14033id.aurora_ll_menuitem_camera_container) {
                    ChatInputViewCustomer.this.mChatInput.clearFocus();
                    if (ChatInputViewCustomer.this.mListener != null && ChatInputViewCustomer.this.mListener.switchToCameraMode()) {
                        if (ChatInputViewCustomer.this.isKeyboardVisible()) {
                            EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewCustomer.this.mChatInput);
                        }
                        if (ChatInputViewCustomer.this.mMenuContainer.getVisibility() == 0) {
                            ChatInputViewCustomer.this.dismissMenuLayout();
                        }
                        MessageActivity messageActivity2 = MessageActivity.f48816C;
                        if (messageActivity2 != null && !messageActivity2.isDestroyed() && !messageActivity2.isFinishing() && messageActivity2.f48836s != null) {
                            messageActivity2.m25306b(103);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (view.getId() == C14030R.C14033id.aurora_ll_menuitem_emoji_container && ChatInputViewCustomer.this.mListener != null && ChatInputViewCustomer.this.mListener.switchToEmojiMode()) {
                    if (!(ChatInputViewCustomer.this.mEmojiRl.getVisibility() == 0 && ChatInputViewCustomer.this.mMenuContainer.getVisibility() == 0)) {
                        if (ChatInputViewCustomer.this.isKeyboardVisible()) {
                            ChatInputViewCustomer.this.mPendingShowMenu = true;
                            EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewCustomer.this.mChatInput);
                            ChatInputViewCustomer.this.showEmojiLayout();
                            ChatInputViewCustomer.this.mMenuContainer.setLayoutParams(new LinearLayout.LayoutParams(-1, ChatInputViewCustomer.this.mSoftKeyboardHeight == 0 ? ChatInputViewCustomer.sMenuHeight : ChatInputViewCustomer.this.mSoftKeyboardHeight));
                            return;
                        }
                        ChatInputViewCustomer.this.showMenuLayout();
                        ChatInputViewCustomer.this.showEmojiLayout();
                        ChatInputViewCustomer.this.mMenuContainer.setLayoutParams(new LinearLayout.LayoutParams(-1, ChatInputViewCustomer.this.mSoftKeyboardHeight == 0 ? ChatInputViewCustomer.sMenuHeight : ChatInputViewCustomer.this.mSoftKeyboardHeight));
                        if (!ChatInputViewCustomer.this.mChatInput.isFocused()) {
                            ChatInputViewCustomer.this.mChatInput.requestFocus();
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
                ChatInputViewCustomer.this.dismissMenuLayout();
            }
        }
    };
    public boolean showBottomMenu = true;
    public final Runnable measureAndLayout = new Runnable() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.17
        @Override // java.lang.Runnable
        public void run() {
            ChatInputViewCustomer chatInputViewCustomer = ChatInputViewCustomer.this;
            chatInputViewCustomer.measure(View.MeasureSpec.makeMeasureSpec(chatInputViewCustomer.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ChatInputViewCustomer.this.getHeight(), 1073741824));
            ChatInputViewCustomer chatInputViewCustomer2 = ChatInputViewCustomer.this;
            chatInputViewCustomer2.layout(chatInputViewCustomer2.getLeft(), ChatInputViewCustomer.this.getTop(), ChatInputViewCustomer.this.getRight(), ChatInputViewCustomer.this.getBottom());
        }
    };

    /* loaded from: classes5.dex */
    public enum ChatInputModel {
        MODELA,
        MODELB
    }

    public ChatInputViewCustomer(Context context) {
        super(context);
        init(context);
    }

    public ChatInputViewCustomer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public ChatInputViewCustomer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private long convertStrTimeToLong(String str) {
        String[] split = str.split(C16737c.f52579I);
        return SystemClock.elapsedRealtime() - (split.length == 2 ? ((Integer.parseInt(split[0]) * 60) * 1000) + (Integer.parseInt(split[1]) * 1000) : 0L);
    }

    private void fullScreen() {
        Activity activity = (Activity) getContext();
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags |= 1024;
        activity.getWindow().setAttributes(attributes);
        activity.getWindow().addFlags(512);
        this.mFullScreenBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_recover_screen);
        this.mFullScreenBtn.setVisibility(0);
        this.mChatInputContainer.setVisibility(8);
        this.mMenuItemContainer.setVisibility(8);
        int i = this.mHeight;
        if (Build.VERSION.SDK_INT >= 17) {
            Display defaultDisplay = this.mWindow.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            i = displayMetrics.heightPixels;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.mCaptureBtn.getLayoutParams());
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, dp2px(40.0f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(marginLayoutParams);
        layoutParams.gravity = 81;
        this.mCaptureBtn.setLayoutParams(layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(this.mRecordVideoBtn.getLayoutParams());
        marginLayoutParams2.setMargins(dp2px(20.0f), marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, dp2px(48.0f));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams2);
        layoutParams2.gravity = 8388691;
        this.mRecordVideoBtn.setLayoutParams(layoutParams2);
        ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(this.mSwitchCameraBtn.getLayoutParams());
        marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, dp2px(20.0f), dp2px(48.0f));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(marginLayoutParams3);
        layoutParams3.gravity = 8388693;
        this.mSwitchCameraBtn.setLayoutParams(layoutParams3);
        this.mMenuContainer.setLayoutParams(new LinearLayout.LayoutParams(-1, i));
        this.mTextureView.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
        this.mIsFullScreen = true;
    }

    private void init(Context context) {
        this.mContext = context;
        if (this.lockedDrawable == null) {
            Drawable drawable = context.getResources().getDrawable(C14030R.C14032drawable.jccore_icon_locked);
            this.lockedDrawable = drawable;
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.lockedDrawable.getMinimumHeight());
        }
        ChatInputModel chatInputModel = this.model;
        ChatInputModel chatInputModel2 = ChatInputModel.MODELA;
        LinearLayout.inflate(context, C14030R.C14034layout.jccustomer_view_chatinput_a, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(C14030R.C14033id.ll_empty);
        this.ll_empty = linearLayout;
        if (this.isInit) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = (LinearLayout) findViewById(C14030R.C14033id.ll_reply);
        this.ll_reply = linearLayout2;
        if (this.replyMessage == null) {
            linearLayout2.setVisibility(8);
        } else {
            linearLayout2.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(C14030R.C14033id.iv_reply_close);
        this.iv_reply_close = imageView;
        imageView.setOnClickListener(this.replyClickListener);
        this.reply_head_logo = (ImageView) findViewById(C14030R.C14033id.reply_head_logo);
        this.reply_nickname = (TextView) findViewById(C14030R.C14033id.reply_nickname);
        this.reply_content = (TextView) findViewById(C14030R.C14033id.reply_content);
        this.mChatInputContainer = (LinearLayout) findViewById(C14030R.C14033id.aurora_ll_input_container);
        this.mMenuItemContainer = (LinearLayout) findViewById(C14030R.C14033id.aurora_ll_menuitem_container);
        this.mMenuContainer = (FrameLayout) findViewById(C14030R.C14033id.aurora_fl_menu_container);
        this.mMenuManager = new MenuManagerCustomer(this, this.model);
        this.mChatInput = (EmoticonsEditText) findViewById(C14030R.C14033id.aurora_et_chat_input);
        this.mPayBtn = (ImageButton) findViewById(C14030R.C14033id.aurora_menuitem_ib_pay);
        this.mPhotoBtn = (ImageButton) findViewById(C14030R.C14033id.aurora_menuitem_ib_photo);
        this.mCameraBtn = (ImageButton) findViewById(C14030R.C14033id.aurora_menuitem_ib_camera);
        this.mEmojiBtn = (ImageButton) findViewById(C14030R.C14033id.aurora_menuitem_ib_emoji);
        ImageButton imageButton = (ImageButton) findViewById(C14030R.C14033id.aurora_menuitem_ib_send);
        this.mSendBtn = imageButton;
        imageButton.setBackgroundResource(Build.VERSION.SDK_INT < 21 ? C14030R.C14032drawable.jccore_button_send21_a : C14030R.C14032drawable.jccore_button_send_a);
        this.mSendBtn.setEnabled(false);
        this.mPayBtnContainer = findViewById(C14030R.C14033id.aurora_ll_menuitem_pay_container);
        this.mPhotoBtnContainer = findViewById(C14030R.C14033id.aurora_ll_menuitem_photo_container);
        this.mCameraBtnContainer = findViewById(C14030R.C14033id.aurora_ll_menuitem_camera_container);
        this.mEmojiBtnContainer = findViewById(C14030R.C14033id.aurora_ll_menuitem_emoji_container);
        View view = this.mPayBtnContainer;
        if (view != null) {
            view.setOnClickListener(this.onMenuItemClickListener);
        }
        this.mPhotoBtnContainer.setOnClickListener(this.onMenuItemClickListener);
        this.mCameraBtnContainer.setOnClickListener(this.onMenuItemClickListener);
        this.mEmojiBtnContainer.setOnClickListener(this.onMenuItemClickListener);
        this.mSendBtn.setOnClickListener(this.onMenuItemClickListener);
        this.mSendCountTv = (TextView) findViewById(C14030R.C14033id.aurora_menuitem_tv_send_count);
        this.mInputMarginLeft = (Space) findViewById(C14030R.C14033id.aurora_input_margin_left);
        this.mInputMarginRight = (Space) findViewById(C14030R.C14033id.aurora_input_margin_right);
        this.mRecordVoiceRl = (RelativeLayout) findViewById(C14030R.C14033id.aurora_rl_recordvoice_container);
        this.mPreviewPlayLl = (LinearLayout) findViewById(C14030R.C14033id.aurora_ll_recordvoice_preview_container);
        this.mPreviewPlayBtn = (ProgressButton) findViewById(C14030R.C14033id.aurora_pb_recordvoice_play_audio);
        this.mRecordContentLl = (LinearLayout) findViewById(C14030R.C14033id.aurora_ll_recordvoice_content_container);
        this.mRecordControllerView = (RecordControllerView) findViewById(C14030R.C14033id.aurora_rcv_recordvoice_controller);
        this.mChronometer = (Chronometer) findViewById(C14030R.C14033id.aurora_chronometer_recordvoice);
        this.mRecordHintTv = (TextView) findViewById(C14030R.C14033id.aurora_tv_recordvoice_hint);
        this.mSendAudioBtn = (Button) findViewById(C14030R.C14033id.aurora_btn_recordvoice_send);
        this.mCancelSendAudioBtn = (Button) findViewById(C14030R.C14033id.aurora_btn_recordvoice_cancel);
        this.mRecordVoiceBtn = (RecordVoiceButton) findViewById(C14030R.C14033id.aurora_rvb_recordvoice_record);
        this.mCameraFl = (FrameLayout) findViewById(C14030R.C14033id.aurora_fl_camera_container);
        this.mTextureView = (TextureView) findViewById(C14030R.C14033id.aurora_txtv_camera_texture);
        this.mCloseBtn = (ImageButton) findViewById(C14030R.C14033id.aurora_ib_camera_close);
        this.mFullScreenBtn = (ImageButton) findViewById(C14030R.C14033id.aurora_ib_camera_full_screen);
        this.mRecordVideoBtn = (ImageButton) findViewById(C14030R.C14033id.aurora_ib_camera_record_video);
        this.mCaptureBtn = (ImageButton) findViewById(C14030R.C14033id.aurora_ib_camera_capture);
        this.mSwitchCameraBtn = (ImageButton) findViewById(C14030R.C14033id.aurora_ib_camera_switch);
        this.mSelectPhotoView = (SelectPhotoView) findViewById(C14030R.C14033id.aurora_view_selectphoto);
        this.mSelectAlbumIb = (ImageButton) findViewById(C14030R.C14033id.aurora_imagebtn_selectphoto_album);
        this.mSelectPhotoView.setOnFileSelectedListener(this);
        this.mSelectPhotoView.initData();
        this.mEmojiRl = (EmojiView) findViewById(C14030R.C14033id.aurora_rl_emoji_container);
        this.mMenuContainer.setVisibility(8);
        this.mChatInput.addTextChangedListener(this);
        this.mChatInput.setOnBackKeyClickListener(new EmoticonsEditText.OnBackKeyClickListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.3
            @Override // p477jc.chatinput.emoji.widget.EmoticonsEditText.OnBackKeyClickListener
            public void onBackKeyClick() {
                if (ChatInputViewCustomer.this.mMenuContainer.getVisibility() == 0) {
                    ChatInputViewCustomer.this.dismissMenuLayout();
                } else if (ChatInputViewCustomer.this.isKeyboardVisible()) {
                    EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewCustomer.this.mChatInput);
                }
            }
        });
        this.mRecordVoiceBtn.setRecordController(this.mRecordControllerView);
        this.mPreviewPlayBtn.setOnClickListener(this);
        this.mCancelSendAudioBtn.setOnClickListener(this);
        this.mSendAudioBtn.setOnClickListener(this);
        this.mCloseBtn.setOnClickListener(this);
        this.mFullScreenBtn.setOnClickListener(this);
        this.mRecordVideoBtn.setOnClickListener(this);
        this.mCaptureBtn.setOnClickListener(this);
        this.mSwitchCameraBtn.setOnClickListener(this);
        this.mImm = (InputMethodManager) context.getSystemService("input_method");
        this.mWindow = ((Activity) context).getWindow();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.mWidth = i;
        this.mHeight = displayMetrics.heightPixels;
        this.mRecordControllerView.setWidth(i);
        this.mRecordControllerView.setOnControllerListener(this);
        getViewTreeObserver().addOnPreDrawListener(this);
        this.mChatInput.setOnTouchListener(new View.OnTouchListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                if (ChatInputViewCustomer.this.mEditTextListener != null) {
                    ChatInputViewCustomer.this.mEditTextListener.onTouchEditText();
                }
                if (ChatInputViewCustomer.this.mChatInput.isFocused()) {
                    return false;
                }
                ChatInputViewCustomer.this.mChatInput.setFocusable(true);
                ChatInputViewCustomer.this.mChatInput.setFocusableInTouchMode(true);
                return false;
            }
        });
        this.mEmojiRl.getDelete().setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                SimpleCommonUtils.delClick(ChatInputViewCustomer.this.mChatInput);
            }
        });
    }

    private void init(Context context, AttributeSet attributeSet) {
        init(context);
        if (attributeSet != null) {
            this.mStyle = ChatInputStyle.parse(context, attributeSet);
        }
        this.mChatInput.setMaxLines(this.mStyle.getInputMaxLines());
        this.mChatInput.setHint(this.mStyle.getInputHint());
        this.mChatInput.setText(this.mStyle.getInputText());
        int i = 0;
        this.mChatInput.setTextSize(0, this.mStyle.getInputTextSize());
        this.mChatInput.setTextColor(this.mStyle.getInputTextColor());
        this.mChatInput.setHintTextColor(this.mStyle.getInputHintColor());
        this.mInputMarginLeft.getLayoutParams().width = this.mStyle.getInputMarginLeft();
        this.mInputMarginRight.getLayoutParams().width = this.mStyle.getInputMarginRight();
        this.mPhotoBtn.setBackground(this.mStyle.getPhotoBtnBg());
        this.mPhotoBtn.setImageResource(this.mStyle.getPhotoBtnIcon());
        this.mCameraBtn.setBackground(this.mStyle.getCameraBtnBg());
        this.mCameraBtn.setImageResource(this.mStyle.getCameraBtnIcon());
        this.mSendCountTv.setBackground(this.mStyle.getSendCountBg());
        ImageButton imageButton = this.mSelectAlbumIb;
        if (!this.mStyle.getShowSelectAlbum()) {
            i = 4;
        }
        imageButton.setVisibility(i);
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setAudioStreamType(2);
            this.mMediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.7
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer2, int i2, int i3) {
                    return false;
                }
            });
        }
        SimpleCommonUtils.initEmoticonsEditText(this.mChatInput);
        this.mEmojiRl.setAdapter(SimpleCommonUtils.getCommonAdapter(this.mContext, this.emoticonClickListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onSubmit() {
        OnMenuClickListener onMenuClickListener = this.mListener;
        return onMenuClickListener != null && onMenuClickListener.onSendTextMessage(this.mInput);
    }

    private void playVideo() {
        try {
            this.mCameraSupport.release();
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.mMediaPlayer = mediaPlayer;
            mediaPlayer.setDataSource(this.mVideoFilePath);
            Surface surface = new Surface(this.mTextureView.getSurfaceTexture());
            this.mMediaPlayer.setSurface(surface);
            surface.release();
            this.mMediaPlayer.setLooping(true);
            this.mMediaPlayer.prepareAsync();
            this.mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.12
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer2) {
                    mediaPlayer2.start();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void playVoice() {
        try {
            try {
                try {
                    this.mMediaPlayer.reset();
                    FileInputStream fileInputStream = new FileInputStream(this.mRecordVoiceBtn.getRecordFile());
                    this.mFIS = fileInputStream;
                    FileDescriptor fd = fileInputStream.getFD();
                    this.mFD = fd;
                    this.mMediaPlayer.setDataSource(fd);
                    if (this.mIsEarPhoneOn) {
                        this.mMediaPlayer.setAudioStreamType(0);
                    } else {
                        this.mMediaPlayer.setAudioStreamType(3);
                    }
                    this.mMediaPlayer.prepare();
                    this.mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.10
                        @Override // android.media.MediaPlayer.OnPreparedListener
                        public void onPrepared(MediaPlayer mediaPlayer) {
                            ChatInputViewCustomer.this.mChronometer.setBase(SystemClock.elapsedRealtime());
                            ChatInputViewCustomer.this.mPreviewPlayBtn.startPlay();
                            ChatInputViewCustomer.this.mChronometer.start();
                            mediaPlayer.start();
                            ChatInputViewCustomer.this.mPlaying = true;
                        }
                    });
                    this.mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.11
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public void onCompletion(MediaPlayer mediaPlayer) {
                            mediaPlayer.stop();
                            ChatInputViewCustomer.this.mSetData = false;
                            ChatInputViewCustomer.this.mChronometer.stop();
                            ChatInputViewCustomer.this.mPlaying = false;
                            ChatInputViewCustomer.this.mPreviewPlayBtn.finishPlay();
                        }
                    });
                    if (this.mFIS != null) {
                        this.mFIS.close();
                    }
                } catch (Throwable th) {
                    try {
                        if (this.mFIS != null) {
                            this.mFIS.close();
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                Toast.makeText(getContext(), getContext().getString(C14030R.string.jccore_file_not_found_toast), 0).show();
                e2.printStackTrace();
                if (this.mFIS != null) {
                    this.mFIS.close();
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    private void recoverScreen() {
        final Activity activity = (Activity) getContext();
        activity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.14
            @Override // java.lang.Runnable
            public void run() {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                attributes.flags &= -1025;
                activity.getWindow().setAttributes(attributes);
                activity.getWindow().clearFlags(512);
                ChatInputViewCustomer.this.mIsFullScreen = false;
                ChatInputViewCustomer.this.mIsRecordingVideo = false;
                ChatInputViewCustomer.this.mIsRecordVideoMode = false;
                int i = 8;
                ChatInputViewCustomer.this.mCloseBtn.setVisibility(8);
                ChatInputViewCustomer.this.mFullScreenBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_full_screen);
                ChatInputViewCustomer.this.mFullScreenBtn.setVisibility(0);
                ChatInputViewCustomer.this.mChatInputContainer.setVisibility(0);
                LinearLayout linearLayout = ChatInputViewCustomer.this.mMenuItemContainer;
                if (ChatInputViewCustomer.this.isShowBottomMenu()) {
                    i = 0;
                }
                linearLayout.setVisibility(i);
                int i2 = ChatInputViewCustomer.sMenuHeight;
                if (ChatInputViewCustomer.this.mSoftKeyboardHeight != 0) {
                    i2 = ChatInputViewCustomer.this.mSoftKeyboardHeight;
                }
                ChatInputViewCustomer.this.setMenuContainerHeight(i2);
                ChatInputViewCustomer.this.mTextureView.setLayoutParams(new FrameLayout.LayoutParams(-1, i2));
                ChatInputViewCustomer.this.mRecordVideoBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_record_video);
                ChatInputViewCustomer.this.showRecordVideoBtn();
                ChatInputViewCustomer.this.mSwitchCameraBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_switch_camera);
                ChatInputViewCustomer.this.mSwitchCameraBtn.setVisibility(0);
                ChatInputViewCustomer.this.mCaptureBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_menuitem_send_pres);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(ChatInputViewCustomer.this.mCaptureBtn.getLayoutParams());
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, ChatInputViewCustomer.this.dp2px(12.0f));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(marginLayoutParams);
                layoutParams.gravity = 81;
                ChatInputViewCustomer.this.mCaptureBtn.setLayoutParams(layoutParams);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(ChatInputViewCustomer.this.mRecordVideoBtn.getLayoutParams());
                marginLayoutParams2.setMargins(ChatInputViewCustomer.this.dp2px(20.0f), marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, ChatInputViewCustomer.this.dp2px(20.0f));
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams2);
                layoutParams2.gravity = 8388691;
                ChatInputViewCustomer.this.mRecordVideoBtn.setLayoutParams(layoutParams2);
                ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(ChatInputViewCustomer.this.mSwitchCameraBtn.getLayoutParams());
                marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, ChatInputViewCustomer.this.dp2px(20.0f), ChatInputViewCustomer.this.dp2px(20.0f));
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(marginLayoutParams3);
                layoutParams3.gravity = 8388693;
                ChatInputViewCustomer.this.mSwitchCameraBtn.setLayoutParams(layoutParams3);
            }
        });
    }

    private void setCursor(Drawable drawable) {
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(this.mChatInput, drawable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void triggerSendButtonAnimation(ImageButton imageButton, final boolean z, final boolean z2) {
        Drawable findDrawableByLayerId;
        if (z) {
            this.mSendBtn.setEnabled(true);
            if (Build.VERSION.SDK_INT >= 21) {
                Drawable background = this.mSendBtn.getBackground();
                if ((background instanceof RippleDrawable) && (findDrawableByLayerId = ((RippleDrawable) background).findDrawableByLayerId(C14030R.C14033id.mybg)) != null) {
                    findDrawableByLayerId.setColorFilter(JCCustomerTemplateUtil.getInstance().getThemeColor(), PorterDuff.Mode.SRC_ATOP);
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
        animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.15
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ChatInputViewCustomer.this.mSendCountTv.bringToFront();
                if (Build.VERSION.SDK_INT <= 19) {
                    ChatInputViewCustomer.this.requestLayout();
                    ChatInputViewCustomer.this.invalidate();
                }
                if (ChatInputViewCustomer.this.mSelectPhotoView.getSelectFiles() != null && ChatInputViewCustomer.this.mSelectPhotoView.getSelectFiles().size() > 0) {
                    ChatInputViewCustomer.this.mSendCountTv.setVisibility(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.16
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Drawable drawable;
                int i;
                if (z) {
                    ChatInputViewCustomer.this.mSendBtn.setEnabled(true);
                    if (Build.VERSION.SDK_INT >= 21) {
                        Drawable background2 = ChatInputViewCustomer.this.mSendBtn.getBackground();
                        if ((background2 instanceof RippleDrawable) && (drawable = ((RippleDrawable) background2).findDrawableByLayerId(C14030R.C14033id.mybg)) != null) {
                            i = JCCustomerTemplateUtil.getInstance().getThemeColor();
                            drawable.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
                        }
                    }
                } else {
                    ChatInputViewCustomer.this.mSendBtn.setEnabled(false);
                    if (Build.VERSION.SDK_INT >= 21) {
                        Drawable background3 = ChatInputViewCustomer.this.mSendBtn.getBackground();
                        if ((background3 instanceof RippleDrawable) && (drawable = ((RippleDrawable) background3).findDrawableByLayerId(C14030R.C14033id.mybg)) != null) {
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
                    ChatInputViewCustomer.this.mSendCountTv.setVisibility(4);
                }
            }
        });
        animatorSet.start();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void dismissCameraLayout() {
        CameraSupport cameraSupport = this.mCameraSupport;
        if (cameraSupport != null) {
            cameraSupport.release();
            this.mCameraSupport = null;
        }
        this.mCameraFl.setVisibility(8);
        this.mTextureView.setLayoutParams(new FrameLayout.LayoutParams(-1, sMenuHeight));
    }

    public void dismissEmojiLayout() {
        this.mEmojiRl.setVisibility(8);
        this.mEmojiBtn.setImageResource(C14030R.C14032drawable.jccore_inputbar_icon_emoji_default);
    }

    public void dismissMenuLayout() {
        this.mMenuManager.hideCustomMenu();
        this.mMenuContainer.setVisibility(8);
        CameraSupport cameraSupport = this.mCameraSupport;
        if (cameraSupport != null) {
            cameraSupport.release();
            this.mCameraSupport = null;
        }
        this.mEmojiBtn.setImageResource(C14030R.C14032drawable.jccore_inputbar_icon_emoji_default);
    }

    public void dismissPhotoLayout() {
        this.mSelectPhotoView.setVisibility(8);
    }

    public void dismissRecordVoiceLayout() {
        this.mRecordVoiceRl.setVisibility(8);
    }

    public int dp2px(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public ImageButton getCameraBtn() {
        return this.mCameraBtn;
    }

    public View getCameraBtnContainer() {
        return this.mCameraBtnContainer;
    }

    public FrameLayout getCameraContainer() {
        return this.mCameraFl;
    }

    public LinearLayout getChatInputContainer() {
        return this.mChatInputContainer;
    }

    public int getDistanceFromInputToBottom() {
        (isShowBottomMenu() ? this.mMenuItemContainer : this.mChatInputContainer).getGlobalVisibleRect(this.mRect);
        return this.mHeight - this.mRect.bottom;
    }

    public ImageButton getEmojiBtn() {
        return this.mEmojiBtn;
    }

    public View getEmojiBtnContainer() {
        return this.mEmojiBtnContainer;
    }

    public EmojiView getEmojiContainer() {
        return this.mEmojiRl;
    }

    public EditText getInputView() {
        return this.mChatInput;
    }

    public FrameLayout getMenuContainer() {
        return this.mMenuContainer;
    }

    public LinearLayout getMenuItemContainer() {
        return this.mMenuItemContainer;
    }

    public MenuManagerCustomer getMenuManager() {
        return this.mMenuManager;
    }

    public int getMenuState() {
        return this.mMenuContainer.getVisibility();
    }

    public ImageButton getPayBtn() {
        return this.mPayBtn;
    }

    public View getPayeBtnContainer() {
        return this.mPayBtnContainer;
    }

    public ImageButton getPhotoBtn() {
        return this.mPhotoBtn;
    }

    public View getPhotoBtnContainer() {
        return this.mPhotoBtnContainer;
    }

    public ImageButton getRecordVideoBtn() {
        return this.mRecordVideoBtn;
    }

    public RecordVoiceButton getRecordVoiceButton() {
        return this.mRecordVoiceBtn;
    }

    public StoredMessage getReplyMessage() {
        return this.replyMessage;
    }

    public ImageButton getSelectAlbumBtn() {
        return this.mSelectAlbumIb;
    }

    public SelectPhotoView getSelectPhotoView() {
        return this.mSelectPhotoView;
    }

    public FrameLayout getSelectPictureContainer() {
        return this.mSelectPhotoView;
    }

    public ImageButton getSendBtn() {
        return this.mSendBtn;
    }

    public int getSoftKeyboardHeight() {
        int i = this.mSoftKeyboardHeight;
        return i > 0 ? i : sMenuHeight;
    }

    public ChatInputStyle getStyle() {
        return this.mStyle;
    }

    public RelativeLayout getVoiceContainer() {
        return this.mRecordVoiceRl;
    }

    public void hideDefaultMenuLayout() {
        this.mRecordVoiceRl.setVisibility(8);
        this.mSelectPhotoView.setVisibility(8);
        this.mCameraFl.setVisibility(8);
        this.mEmojiRl.setVisibility(8);
        this.mEmojiBtn.setImageResource(C14030R.C14032drawable.jccore_inputbar_icon_emoji_default);
    }

    public void initCamera() {
        this.mCameraSupport = Build.VERSION.SDK_INT >= 21 ? new CameraNew(getContext(), this.mTextureView) : new CameraOld(getContext(), this.mTextureView);
        ViewGroup.LayoutParams layoutParams = this.mTextureView.getLayoutParams();
        int i = this.mSoftKeyboardHeight;
        if (i == 0) {
            i = sMenuHeight;
        }
        layoutParams.height = i;
        this.mTextureView.setLayoutParams(layoutParams);
        Log.e("ChatInputView", "TextureView height: " + this.mTextureView.getHeight());
        this.mCameraSupport.setCameraCallbackListener(this.mCameraListener);
        this.mCameraSupport.setCameraEventListener(this);
        int i2 = 0;
        while (true) {
            if (i2 >= Camera.getNumberOfCameras()) {
                break;
            }
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i2, cameraInfo);
            if (cameraInfo.facing == 0) {
                this.mCameraId = i2;
                this.mIsBackCamera = true;
                break;
            }
            i2++;
        }
        if (this.mTextureView.isAvailable()) {
            this.mCameraSupport.open(this.mCameraId, this.mWidth, sMenuHeight, this.mIsBackCamera, this.mStyle.getCameraQuality());
        } else {
            this.mTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.13
                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
                    Log.d("ChatInputView", "Opening camera");
                    if (ChatInputViewCustomer.this.mCameraSupport == null) {
                        ChatInputViewCustomer.this.initCamera();
                    } else {
                        ChatInputViewCustomer.this.mCameraSupport.open(ChatInputViewCustomer.this.mCameraId, i3, i4, ChatInputViewCustomer.this.mIsBackCamera, ChatInputViewCustomer.this.mStyle.getCameraQuality());
                    }
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                    if (ChatInputViewCustomer.this.mCameraSupport == null) {
                        return false;
                    }
                    ChatInputViewCustomer.this.mCameraSupport.release();
                    return false;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
                    Log.d("ChatInputView", "Texture size changed, Opening camera");
                    if (ChatInputViewCustomer.this.mTextureView.getVisibility() == 0 && ChatInputViewCustomer.this.mCameraSupport != null) {
                        ChatInputViewCustomer.this.mCameraSupport.open(ChatInputViewCustomer.this.mCameraId, i3, i4, ChatInputViewCustomer.this.mIsBackCamera, ChatInputViewCustomer.this.mStyle.getCameraQuality());
                    }
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }
            });
        }
    }

    public void initModul(ChatInputModel chatInputModel) {
        this.model = chatInputModel;
        this.isInit = true;
        removeAllViews();
        init(getContext(), null);
    }

    public void invisibleMenuLayout() {
        this.mMenuContainer.setVisibility(4);
    }

    public boolean isFullScreen() {
        return this.mIsFullScreen;
    }

    public boolean isKeyboardVisible() {
        return (getDistanceFromInputToBottom() > 300 && this.mMenuContainer.getVisibility() == 8) || (getDistanceFromInputToBottom() > this.mMenuContainer.getHeight() + 300 && this.mMenuContainer.getVisibility() == 0);
    }

    public boolean isShowBottomMenu() {
        return this.showBottomMenu;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mMediaPlayer == null) {
            this.mMediaPlayer = new MediaPlayer();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CameraSupport cameraSupport;
        int i;
        int width;
        int height;
        String str;
        if (view.getId() == C14030R.C14033id.aurora_pb_recordvoice_play_audio) {
            if (this.mPlaying) {
                this.mSetData = true;
                this.mMediaPlayer.pause();
                this.mChronometer.stop();
                this.mPlaying = false;
                this.mPreviewPlayBtn.stopPlay();
            } else if (this.mSetData) {
                this.mPreviewPlayBtn.startPlay();
                this.mMediaPlayer.start();
                this.mPlaying = true;
                Chronometer chronometer = this.mChronometer;
                chronometer.setBase(convertStrTimeToLong(chronometer.getText().toString()));
                this.mChronometer.start();
            } else {
                playVoice();
            }
        } else if (view.getId() == C14030R.C14033id.aurora_btn_recordvoice_cancel) {
            this.mPreviewPlayLl.setVisibility(8);
            this.mRecordContentLl.setVisibility(0);
            this.mRecordVoiceBtn.cancelRecord();
            this.mChronometer.setText("00:00");
            RecordVoiceListener recordVoiceListener = this.mRecordVoiceListener;
            if (recordVoiceListener != null) {
                recordVoiceListener.onPreviewCancel();
            }
        } else if (view.getId() == C14030R.C14033id.aurora_btn_recordvoice_send) {
            this.mPreviewPlayLl.setVisibility(8);
            dismissMenuLayout();
            this.mRecordVoiceBtn.finishRecord();
            this.mChronometer.setText("00:00");
            RecordVoiceListener recordVoiceListener2 = this.mRecordVoiceListener;
            if (recordVoiceListener2 != null) {
                recordVoiceListener2.onPreviewSend();
            }
        } else if (view.getId() == C14030R.C14033id.aurora_ib_camera_full_screen) {
            if (!this.mIsFullScreen) {
                CameraControllerListener cameraControllerListener = this.mCameraControllerListener;
                if (cameraControllerListener != null) {
                    cameraControllerListener.onFullScreenClick();
                }
                fullScreen();
                return;
            }
            CameraControllerListener cameraControllerListener2 = this.mCameraControllerListener;
            if (cameraControllerListener2 != null) {
                cameraControllerListener2.onRecoverScreenClick();
            }
            recoverScreen();
        } else if (view.getId() == C14030R.C14033id.aurora_ib_camera_record_video) {
            CameraControllerListener cameraControllerListener3 = this.mCameraControllerListener;
            if (cameraControllerListener3 != null) {
                cameraControllerListener3.onSwitchCameraModeClick(!this.mIsRecordVideoMode);
            }
            if (!this.mIsRecordVideoMode) {
                this.mIsRecordVideoMode = true;
                this.mCaptureBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_record_video_start);
                this.mRecordVideoBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_camera);
                fullScreen();
                this.mCloseBtn.setVisibility(0);
                return;
            }
            this.mIsRecordVideoMode = false;
            this.mRecordVideoBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_record_video);
            this.mCaptureBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_menuitem_send_pres);
            this.mFullScreenBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_recover_screen);
            this.mFullScreenBtn.setVisibility(0);
            this.mCloseBtn.setVisibility(8);
        } else if (view.getId() == C14030R.C14033id.aurora_ib_camera_capture) {
            if (this.mIsRecordVideoMode) {
                if (!this.mIsRecordingVideo) {
                    this.mCameraSupport.startRecordingVideo();
                    new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.9
                        @Override // java.lang.Runnable
                        public void run() {
                            ChatInputViewCustomer.this.mCaptureBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_record_video_stop);
                            ChatInputViewCustomer.this.mRecordVideoBtn.setVisibility(8);
                            ChatInputViewCustomer.this.mSwitchCameraBtn.setVisibility(8);
                            ChatInputViewCustomer.this.mCloseBtn.setVisibility(0);
                        }
                    }, 200L);
                    this.mIsRecordingVideo = true;
                    return;
                }
                this.mVideoFilePath = this.mCameraSupport.finishRecordingVideo();
                this.mIsRecordingVideo = false;
                this.mIsRecordVideoMode = false;
                this.mFinishRecordingVideo = true;
                this.mCaptureBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_menuitem_send_pres);
                this.mRecordVideoBtn.setVisibility(8);
                this.mSwitchCameraBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_delete_video);
                this.mSwitchCameraBtn.setVisibility(0);
                if (this.mVideoFilePath != null) {
                    playVideo();
                }
            } else if (this.mFinishRecordingVideo) {
                if (!(this.mListener == null || (str = this.mVideoFilePath) == null)) {
                    File file = new File(str);
                    VideoItem videoItem = new VideoItem(this.mVideoFilePath, file.getName(), file.length() + "", System.currentTimeMillis() + "", this.mMediaPlayer.getDuration() / 1000);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(videoItem);
                    this.mListener.onSendFiles(arrayList);
                    this.mVideoFilePath = null;
                }
                this.mFinishRecordingVideo = false;
                this.mMediaPlayer.stop();
                this.mMediaPlayer.release();
                recoverScreen();
                dismissMenuLayout();
            } else {
                this.mCameraSupport.takePicture();
            }
        } else if (view.getId() == C14030R.C14033id.aurora_ib_camera_close) {
            try {
                if (this.mCameraControllerListener != null) {
                    this.mCameraControllerListener.onCloseCameraClick();
                }
                this.mMediaPlayer.stop();
                this.mMediaPlayer.release();
                if (this.mCameraSupport != null) {
                    this.mCameraSupport.cancelRecordingVideo();
                }
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
            recoverScreen();
            dismissMenuLayout();
            this.mIsRecordVideoMode = false;
            this.mIsRecordingVideo = false;
            if (this.mFinishRecordingVideo) {
                this.mFinishRecordingVideo = false;
            }
        } else if (view.getId() == C14030R.C14033id.aurora_ib_camera_switch) {
            if (this.mFinishRecordingVideo) {
                this.mCameraSupport.cancelRecordingVideo();
                this.mSwitchCameraBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_switch_camera);
                this.mRecordVideoBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_camera);
                showRecordVideoBtn();
                this.mVideoFilePath = null;
                this.mFinishRecordingVideo = false;
                this.mIsRecordVideoMode = true;
                this.mCaptureBtn.setBackgroundResource(C14030R.C14032drawable.jccore_aurora_preview_record_video_start);
                this.mMediaPlayer.stop();
                this.mMediaPlayer.release();
                cameraSupport = this.mCameraSupport;
                i = this.mCameraId;
                width = this.mWidth;
                height = this.mHeight;
            } else {
                for (int i2 = 0; i2 < Camera.getNumberOfCameras(); i2++) {
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(i2, cameraInfo);
                    if (this.mIsBackCamera) {
                        if (cameraInfo.facing == 1) {
                            this.mCameraId = i2;
                            this.mIsBackCamera = false;
                            this.mCameraSupport.release();
                            cameraSupport = this.mCameraSupport;
                            i = this.mCameraId;
                            width = this.mTextureView.getWidth();
                            height = this.mTextureView.getHeight();
                        }
                    } else if (cameraInfo.facing == 0) {
                        this.mCameraId = i2;
                        this.mIsBackCamera = true;
                        this.mCameraSupport.release();
                        cameraSupport = this.mCameraSupport;
                        i = this.mCameraId;
                        width = this.mTextureView.getWidth();
                        height = this.mTextureView.getHeight();
                    }
                }
                return;
            }
            cameraSupport.open(i, width, height, this.mIsBackCamera, this.mStyle.getCameraQuality());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CameraSupport cameraSupport = this.mCameraSupport;
        if (cameraSupport != null) {
            cameraSupport.release();
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        getViewTreeObserver().removeOnPreDrawListener(this);
        this.mMediaPlayer = null;
    }

    @Override // p477jc.chatinput.listener.OnFileSelectedListener
    public void onFileDeselected() {
        int size = this.mSelectPhotoView.getSelectFiles().size();
        Log.i("ChatInputView", "deselect file size: " + size);
        if (size > 0) {
            this.mSendCountTv.setText(String.valueOf(size));
            return;
        }
        this.mSendCountTv.setVisibility(4);
        if (this.mInput.length() == 0) {
            triggerSendButtonAnimation(this.mSendBtn, false, true);
        }
    }

    @Override // p477jc.chatinput.listener.OnFileSelectedListener
    public void onFileSelected() {
        int size = this.mSelectPhotoView.getSelectFiles().size();
        Log.i("ChatInputView", "select file size: " + size);
        if (this.mInput.length() == 0 && size == 1) {
            triggerSendButtonAnimation(this.mSendBtn, true, true);
        } else if (this.mInput.length() > 0 && this.mSendCountTv.getVisibility() != 0) {
            this.mSendCountTv.setVisibility(0);
        }
        this.mSendCountTv.setText(String.valueOf(size));
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onFinish() {
        this.mChronometer.stop();
        this.mChronometer.setText("00:00");
        this.mChronometer.setVisibility(8);
        this.mRecordHintTv.setVisibility(0);
    }

    @Override // p477jc.chatinput.listener.CameraEventListener
    public void onFinishTakePicture() {
        if (this.mIsFullScreen) {
            recoverScreen();
        }
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onLeftUpTapped() {
        this.mChronometer.stop();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.mChronometer.getBase();
        this.mRecordTime = elapsedRealtime;
        this.mPreviewPlayBtn.setMax(Math.round((float) (elapsedRealtime / 1000)));
        this.mChronometer.setVisibility(0);
        this.mRecordHintTv.setVisibility(4);
        this.mPreviewPlayLl.setVisibility(0);
        this.mRecordContentLl.setVisibility(8);
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onMovedLeft() {
        this.mChronometer.setVisibility(4);
        this.mRecordHintTv.setVisibility(0);
        this.mRecordHintTv.setText(getContext().getString(C14030R.string.jccore_preview_play_audio_hint));
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onMovedRight() {
        this.mChronometer.setVisibility(4);
        this.mRecordHintTv.setVisibility(0);
        this.mRecordHintTv.setText(getContext().getString(C14030R.string.jccore_cancel_record_voice_hint));
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onMoving() {
        this.mChronometer.setVisibility(0);
        this.mRecordHintTv.setVisibility(4);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (this.mPendingShowMenu) {
            if (isKeyboardVisible()) {
                ViewGroup.LayoutParams layoutParams = this.mMenuContainer.getLayoutParams();
                int distanceFromInputToBottom = getDistanceFromInputToBottom();
                Log.d("ChatInputView", "Distance from bottom: " + distanceFromInputToBottom);
                if (distanceFromInputToBottom < this.mHeight / 2 && distanceFromInputToBottom > 300 && distanceFromInputToBottom != layoutParams.height) {
                    layoutParams.height = distanceFromInputToBottom;
                    this.mSoftKeyboardHeight = distanceFromInputToBottom;
                    this.mMenuContainer.setLayoutParams(layoutParams);
                }
                return false;
            }
            showMenuLayout();
            this.mPendingShowMenu = false;
            return false;
        } else if (this.mMenuContainer.getVisibility() != 0 || !isKeyboardVisible()) {
            return true;
        } else {
            dismissMenuLayout();
            return false;
        }
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onRightUpTapped() {
        this.mChronometer.stop();
        this.mChronometer.setText("00:00");
        this.mChronometer.setVisibility(4);
        this.mRecordHintTv.setText(getContext().getString(C14030R.string.jccore_record_voice_hint));
        this.mRecordHintTv.setVisibility(0);
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onStart() {
        Log.e("ChatInputView", "starting chronometer");
        this.mChronometer.setVisibility(0);
        this.mRecordHintTv.setVisibility(4);
        this.mChronometer.setBase(SystemClock.elapsedRealtime());
        this.mChronometer.start();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.mInput = charSequence;
        if (this.mSelectPhotoView.getSelectFiles() != null && this.mSelectPhotoView.getSelectFiles().size() != 0) {
            return;
        }
        if ((charSequence.length() >= 1 && i == 0 && i2 == 0) || (charSequence.length() >= 1 && !this.mSendBtn.isEnabled())) {
            triggerSendButtonAnimation(this.mSendBtn, true, false);
        } else if (charSequence.length() == 0 && i2 >= 1) {
            triggerSendButtonAnimation(this.mSendBtn, false, false);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.mHeight <= 0) {
            getRootView().getGlobalVisibleRect(this.mRect);
            this.mHeight = this.mRect.bottom;
            Log.d("ChatInputView", "Window focus changed, height: " + this.mHeight);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        CameraSupport cameraSupport;
        super.onWindowVisibilityChanged(i);
        if (i == 8 && (cameraSupport = this.mCameraSupport) != null) {
            cameraSupport.release();
        }
    }

    public void pauseVoice() {
        try {
            this.mMediaPlayer.pause();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        post(this.measureAndLayout);
    }

    public void setAudioPlayByEarPhone(int i) {
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        int streamVolume = audioManager.getStreamVolume(0);
        audioManager.setMode(2);
        if (i == 0) {
            this.mIsEarPhoneOn = false;
            audioManager.setSpeakerphoneOn(true);
            audioManager.setStreamVolume(0, audioManager.getStreamMaxVolume(0), 0);
            return;
        }
        this.mIsEarPhoneOn = true;
        audioManager.setSpeakerphoneOn(false);
        audioManager.setStreamVolume(0, streamVolume, 0);
    }

    @Deprecated
    public void setCameraCaptureFile(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.mPhoto = new File(str, str2 + ".png");
    }

    public void setCameraControllerListener(CameraControllerListener cameraControllerListener) {
        this.mCameraControllerListener = cameraControllerListener;
    }

    public void setCameraQuality(float f) {
        this.mStyle.setCameraQuality(f);
    }

    public void setCustomMenuClickListener(CustomMenuEventListener customMenuEventListener) {
        this.mMenuManager.setCustomMenuClickListener(customMenuEventListener);
    }

    public void setHintText(String str) {
        this.hintText = str;
        this.mChatInput.setHint(TextUtils.isEmpty(str) ? "" : this.hintText);
    }

    public void setLock(boolean z) {
        Drawable findDrawableByLayerId;
        this.isLocked = z;
        if (z) {
            this.mChatInput.setCompoundDrawables(this.lockedDrawable, null, null, null);
            this.mChatInput.setEnabled(false);
        } else {
            this.mChatInput.setCompoundDrawables(null, null, null, null);
            this.mChatInput.setEnabled(true);
        }
        this.mSendBtn.setEnabled(false);
        if (Build.VERSION.SDK_INT >= 21) {
            Drawable background = this.mSendBtn.getBackground();
            if ((background instanceof RippleDrawable) && (findDrawableByLayerId = ((RippleDrawable) background).findDrawableByLayerId(C14030R.C14033id.mybg)) != null) {
                findDrawableByLayerId.setColorFilter(Color.parseColor("#cccccc"), PorterDuff.Mode.SRC_ATOP);
            }
        }
    }

    public void setMenuClickListener(OnMenuClickListener onMenuClickListener) {
        this.mListener = onMenuClickListener;
    }

    public void setMenuContainerHeight(int i) {
        if (sMenuHeight != i && i > 0) {
            sMenuHeight = i;
            this.mMenuContainer.setLayoutParams(new LinearLayout.LayoutParams(-1, i));
        }
    }

    public void setOnCameraCallbackListener(OnCameraCallbackListener onCameraCallbackListener) {
        this.mCameraListener = onCameraCallbackListener;
    }

    public void setOnClickEditTextListener(OnClickEditTextListener onClickEditTextListener) {
        this.mEditTextListener = onClickEditTextListener;
    }

    public void setPendingShowMenu(boolean z) {
        this.mPendingShowMenu = z;
    }

    public void setRecordVoiceListener(RecordVoiceListener recordVoiceListener) {
        this.mRecordVoiceBtn.setRecordVoiceListener(recordVoiceListener);
        this.mRecordVoiceListener = recordVoiceListener;
    }

    public void setReplyMessage(final StoredMessage storedMessage) {
        MessageActivity messageActivity = MessageActivity.f48816C;
        if (messageActivity != null && !messageActivity.isFinishing() && !messageActivity.isDestroyed() && messageActivity.f48836s != null) {
            this.replyMessage = storedMessage;
            if (storedMessage == null) {
                this.ll_reply.setVisibility(8);
                return;
            }
            this.ll_reply.setVisibility(0);
            if (storedMessage.isMine()) {
                TextView textView = this.reply_nickname;
                textView.setText("" + JCCoreInterface.getInstance().getJcCoreUserData().getNickname());
            } else {
                String userNickname = Cache.getTinode().getUserNickname(storedMessage.from);
                TextView textView2 = this.reply_nickname;
                textView2.setText("" + userNickname);
            }
            if (storedMessage.msgType == 0) {
                new AsyncTask<Object, Object, Object>() { // from class: com.toad.jccustomer.widgets.input.ChatInputViewCustomer.1
                    public Map<String, Object> map = null;

                    @Override // android.os.AsyncTask
                    public Object doInBackground(Object[] objArr) {
                        this.map = SpanFormatter.parseReply(storedMessage);
                        return null;
                    }

                    @Override // android.os.AsyncTask
                    public void onPostExecute(Object obj) {
                        if (this.map != null) {
                            String str = "" + this.map.get("text");
                            if (!JCCoreHttpInterface.isNull(str)) {
                                ChatInputViewCustomer.this.reply_content.setText(str);
                            } else {
                                ChatInputViewCustomer.this.reply_content.setText("[图片]");
                            }
                            String str2 = "" + this.map.get("reVal");
                            if (JCCoreHttpInterface.isNull(str2)) {
                                ChatInputViewCustomer.this.reply_head_logo.setVisibility(8);
                                ChatInputViewCustomer.this.reply_head_logo.setBackgroundColor(Color.parseColor("#FAFAFA"));
                                return;
                            }
                            ChatInputViewCustomer.this.reply_head_logo.setVisibility(0);
                            try {
                                byte[] decode = Base64.decode(str2, 0);
                                ChatInputViewCustomer.this.reply_head_logo.setBackground(new BitmapDrawable(ChatInputViewCustomer.this.getContext().getResources(), BitmapFactory.decodeByteArray(decode, 0, decode.length)));
                            } catch (ClassCastException | IllegalArgumentException | NullPointerException e) {
                                e.printStackTrace();
                                ChatInputViewCustomer.this.reply_head_logo.setBackgroundColor(Color.parseColor("#FAFAFA"));
                            }
                            super.onPostExecute(obj);
                        }
                    }
                }.execute(new Object[0]);
            } else {
                this.reply_head_logo.setVisibility(8);
                this.reply_content.setText("");
            }
            OnClickEditTextListener onClickEditTextListener = this.mEditTextListener;
            if (onClickEditTextListener != null) {
                onClickEditTextListener.onTouchEditText();
            }
        }
    }

    public void setShowBottomMenu(Boolean bool) {
        this.showBottomMenu = bool.booleanValue();
        this.mMenuItemContainer.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    public void showCameraLayout() {
        this.mRecordVoiceRl.setVisibility(8);
        this.mSelectPhotoView.setVisibility(8);
        this.mEmojiRl.setVisibility(8);
        this.mCameraFl.setVisibility(0);
    }

    public void showEmojiLayout() {
        this.mRecordVoiceRl.setVisibility(8);
        this.mSelectPhotoView.setVisibility(8);
        this.mCameraFl.setVisibility(8);
        this.mEmojiRl.setVisibility(0);
        this.mEmojiBtn.setImageResource(C14030R.C14032drawable.jccore_inputbar_icon_emoji_select);
    }

    public void showMenuLayout() {
        EmoticonsKeyboardUtils.closeSoftKeyboard(this.mChatInput);
        this.mMenuContainer.setVisibility(0);
    }

    public void showRecordVideoBtn() {
        int i;
        ImageButton imageButton;
        if (this.mRecordVideoBtn.getTag() == null || !(this.mRecordVideoBtn.getTag() instanceof String) || !((String) this.mRecordVideoBtn.getTag()).equals("GONE")) {
            imageButton = this.mRecordVideoBtn;
            i = 0;
        } else {
            imageButton = this.mRecordVideoBtn;
            i = 8;
        }
        imageButton.setVisibility(i);
    }

    public void showRecordVoiceLayout() {
        this.mSelectPhotoView.setVisibility(8);
        this.mCameraFl.setVisibility(8);
        this.mEmojiRl.setVisibility(8);
        this.mRecordVoiceRl.setVisibility(0);
        this.mRecordContentLl.setVisibility(0);
        this.mPreviewPlayLl.setVisibility(8);
    }

    public void showSelectPhotoLayout() {
        this.mRecordVoiceRl.setVisibility(8);
        this.mCameraFl.setVisibility(8);
        this.mEmojiRl.setVisibility(8);
        this.mSelectPhotoView.setVisibility(0);
    }
}
