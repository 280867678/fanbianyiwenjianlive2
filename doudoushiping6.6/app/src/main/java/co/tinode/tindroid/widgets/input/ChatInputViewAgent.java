package co.tinode.tindroid.widgets.input;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.hardware.Camera;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.support.p019v4.widget.Space;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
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
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tindroid.MessageActivity;
import co.tinode.tindroid.MessageAgentActivity;
import co.tinode.tindroid.presenter.MessageAgentPresenterImpl;
import co.tinode.tindroid.presenter.MessagePresenterImpl;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.model.JCMyOrderData;
import co.tinode.tinodesdk.model.JCPayTypeData;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.one.cucumber.constants.C8890b;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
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
import p477jc.mall.p487e.AbstractC18986c;
import p477jc.mall.p487e.AbstractC18987d;

/* loaded from: classes2.dex */
public class ChatInputViewAgent extends LinearLayout implements TextWatcher, View.OnClickListener, ViewTreeObserver.OnPreDrawListener, CameraEventListener, OnFileSelectedListener, RecordControllerView.OnRecordActionListener {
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
    public MenuManagerAgent mMenuManager;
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
    public int viewType = 1;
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
    public View.OnClickListener replyClickListener = new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatInputViewAgent.this.setReplyMessage(null);
        }
    };
    public EmoticonClickListener emoticonClickListener = new EmoticonClickListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.7
        @Override // p477jc.chatinput.emoji.listener.EmoticonClickListener
        public void onEmoticonClick(Object obj, int i, boolean z) {
            if (z) {
                SimpleCommonUtils.delClick(ChatInputViewAgent.this.mChatInput);
            } else if (obj != null && i != Constants.EMOTICON_CLICK_BIGIMAGE) {
                String str = null;
                if (obj instanceof EmojiBean) {
                    str = ((EmojiBean) obj).emoji;
                } else if (obj instanceof EmoticonEntity) {
                    str = ((EmoticonEntity) obj).getContent();
                }
                if (!TextUtils.isEmpty(str)) {
                    ChatInputViewAgent.this.mChatInput.getText().insert(ChatInputViewAgent.this.mChatInput.getSelectionStart(), str);
                }
            }
        }
    };
    public View.OnClickListener onMenuItemClickListener = new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.9
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC18987d dVar;
            AbstractC18986c cVar;
            if (ChatInputViewAgent.this.isLocked) {
                JCCoreApplication.showJcToast(" 已锁定");
            } else if (view.getId() != C1528R.C1531id.aurora_menuitem_ib_send) {
                ChatInputViewAgent.this.mMenuManager.hideCustomMenu();
                if (view.getId() == C1528R.C1531id.aurora_ll_menuitem_voice_container) {
                    if (ChatInputViewAgent.this.mListener != null && ChatInputViewAgent.this.mListener.switchToMicrophoneMode()) {
                        if (!(ChatInputViewAgent.this.mRecordVoiceRl.getVisibility() == 0 && ChatInputViewAgent.this.mMenuContainer.getVisibility() == 0)) {
                            if (ChatInputViewAgent.this.isKeyboardVisible()) {
                                ChatInputViewAgent.this.mPendingShowMenu = true;
                                EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewAgent.this.mChatInput);
                            } else {
                                ChatInputViewAgent.this.showMenuLayout();
                            }
                            ChatInputViewAgent.this.showRecordVoiceLayout();
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (view.getId() == C1528R.C1531id.aurora_ll_menuitem_pay_container) {
                    ChatInputViewAgent.this.mChatInput.clearFocus();
                    if (ChatInputViewAgent.this.mListener != null && ChatInputViewAgent.this.mListener.switchToMicrophoneMode()) {
                        if (ChatInputViewAgent.this.isKeyboardVisible()) {
                            EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewAgent.this.mChatInput);
                        }
                        if (ChatInputViewAgent.this.mMenuContainer.getVisibility() == 0) {
                            ChatInputViewAgent.this.dismissMenuLayout();
                        }
                        if (ChatInputViewAgent.this.viewType == 2) {
                            MessageAgentActivity messageAgentActivity = MessageAgentActivity.f3720o;
                            if (messageAgentActivity != null && !messageAgentActivity.isFinishing() && !messageAgentActivity.isDestroyed() && (cVar = messageAgentActivity.f3724d) != null) {
                                JSONArray jSONArray = ((MessageAgentPresenterImpl) cVar).f3888e;
                                if (jSONArray == null) {
                                    JCCoreApplication.showJcToast("获取失败");
                                    return;
                                } else {
                                    DialogUtil.displayPayTypeListFast(messageAgentActivity, jSONArray, 0L, true, messageAgentActivity.f3734n);
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            MessageActivity messageActivity = MessageActivity.f3700t;
                            if (messageActivity != null && !messageActivity.isDestroyed() && !messageActivity.isFinishing() && (dVar = messageActivity.f3704d) != null) {
                                MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) dVar;
                                JCMyOrderData jCMyOrderData = messagePresenterImpl.f3907i;
                                JSONArray jSONArray2 = messagePresenterImpl.f3911m;
                                if (jSONArray2 == null || jCMyOrderData == null) {
                                    JCCoreApplication.showJcToast("获取失败");
                                    return;
                                } else {
                                    DialogUtil.displayPayTypeList(messageActivity, jSONArray2, jCMyOrderData.getShouldAmount(), ((MessagePresenterImpl) messageActivity.f3704d).f3910l, messageActivity.f3719s);
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } else if (view.getId() == C1528R.C1531id.aurora_ll_menuitem_photo_container) {
                    ChatInputViewAgent.this.mChatInput.clearFocus();
                    if (ChatInputViewAgent.this.mListener != null && ChatInputViewAgent.this.mListener.switchToGalleryMode()) {
                        if (ChatInputViewAgent.this.isKeyboardVisible()) {
                            EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewAgent.this.mChatInput);
                        }
                        if (ChatInputViewAgent.this.mMenuContainer.getVisibility() == 0) {
                            ChatInputViewAgent.this.dismissMenuLayout();
                        }
                        if (ChatInputViewAgent.this.viewType == 2) {
                            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                            if (messageAgentActivity2 != null && !messageAgentActivity2.isFinishing() && !messageAgentActivity2.isDestroyed() && messageAgentActivity2.f3724d != null) {
                                messageAgentActivity2.m68538c(101);
                                return;
                            }
                            return;
                        }
                        MessageActivity messageActivity2 = MessageActivity.f3700t;
                        if (messageActivity2 != null && !messageActivity2.isDestroyed() && !messageActivity2.isFinishing() && messageActivity2.f3704d != null) {
                            messageActivity2.m68551c(101);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (view.getId() == C1528R.C1531id.aurora_ll_menuitem_camera_container) {
                    ChatInputViewAgent.this.mChatInput.clearFocus();
                    if (ChatInputViewAgent.this.mListener != null && ChatInputViewAgent.this.mListener.switchToCameraMode()) {
                        if (ChatInputViewAgent.this.isKeyboardVisible()) {
                            EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewAgent.this.mChatInput);
                        }
                        if (ChatInputViewAgent.this.mMenuContainer.getVisibility() == 0) {
                            ChatInputViewAgent.this.dismissMenuLayout();
                        }
                        if (ChatInputViewAgent.this.viewType == 2) {
                            MessageAgentActivity messageAgentActivity3 = MessageAgentActivity.f3720o;
                            if (messageAgentActivity3 != null && !messageAgentActivity3.isFinishing() && !messageAgentActivity3.isDestroyed() && messageAgentActivity3.f3724d != null) {
                                messageAgentActivity3.m68541b(103);
                                return;
                            }
                            return;
                        }
                        MessageActivity messageActivity3 = MessageActivity.f3700t;
                        if (messageActivity3 != null && !messageActivity3.isDestroyed() && !messageActivity3.isFinishing() && messageActivity3.f3704d != null) {
                            messageActivity3.m68555b(103);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (view.getId() == C1528R.C1531id.aurora_ll_menuitem_emoji_container && ChatInputViewAgent.this.mListener != null && ChatInputViewAgent.this.mListener.switchToEmojiMode()) {
                    if (!(ChatInputViewAgent.this.mEmojiRl.getVisibility() == 0 && ChatInputViewAgent.this.mMenuContainer.getVisibility() == 0)) {
                        if (ChatInputViewAgent.this.isKeyboardVisible()) {
                            ChatInputViewAgent.this.mPendingShowMenu = true;
                            EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewAgent.this.mChatInput);
                            ChatInputViewAgent.this.showEmojiLayout();
                            ChatInputViewAgent.this.mMenuContainer.setLayoutParams(new LinearLayout.LayoutParams(-1, ChatInputViewAgent.this.mSoftKeyboardHeight == 0 ? ChatInputViewAgent.sMenuHeight : ChatInputViewAgent.this.mSoftKeyboardHeight));
                            return;
                        }
                        ChatInputViewAgent.this.showMenuLayout();
                        ChatInputViewAgent.this.showEmojiLayout();
                        ChatInputViewAgent.this.mMenuContainer.setLayoutParams(new LinearLayout.LayoutParams(-1, ChatInputViewAgent.this.mSoftKeyboardHeight == 0 ? ChatInputViewAgent.sMenuHeight : ChatInputViewAgent.this.mSoftKeyboardHeight));
                        if (!ChatInputViewAgent.this.mChatInput.isFocused()) {
                            ChatInputViewAgent.this.mChatInput.requestFocus();
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
                ChatInputViewAgent.this.dismissMenuLayout();
            } else if (ChatInputViewAgent.this.onSubmit()) {
                ChatInputViewAgent.this.mChatInput.setText("");
            }
        }
    };
    public boolean showBottomMenu = true;
    public final Runnable measureAndLayout = new Runnable() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.18
        @Override // java.lang.Runnable
        public void run() {
            ChatInputViewAgent chatInputViewAgent = ChatInputViewAgent.this;
            chatInputViewAgent.measure(View.MeasureSpec.makeMeasureSpec(chatInputViewAgent.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ChatInputViewAgent.this.getHeight(), 1073741824));
            ChatInputViewAgent chatInputViewAgent2 = ChatInputViewAgent.this;
            chatInputViewAgent2.layout(chatInputViewAgent2.getLeft(), ChatInputViewAgent.this.getTop(), ChatInputViewAgent.this.getRight(), ChatInputViewAgent.this.getBottom());
        }
    };

    /* loaded from: classes2.dex */
    public enum ChatInputModel {
        MODELA,
        MODELB
    }

    public ChatInputViewAgent(Context context) {
        super(context);
        init(context);
    }

    public ChatInputViewAgent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public ChatInputViewAgent(Context context, AttributeSet attributeSet, int i) {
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
        this.mFullScreenBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_recover_screen);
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
        ImageButton imageButton;
        int i;
        this.mContext = context;
        if (this.lockedDrawable == null) {
            Drawable drawable = context.getResources().getDrawable(C1528R.C1530drawable.jccore_icon_locked);
            this.lockedDrawable = drawable;
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.lockedDrawable.getMinimumHeight());
        }
        LinearLayout.inflate(context, this.model == ChatInputModel.MODELA ? C1528R.C1532layout.ui_view_chatinput_a : C1528R.C1532layout.ui_view_chatinput_b, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(C1528R.C1531id.ll_empty);
        this.ll_empty = linearLayout;
        boolean z = this.isInit;
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(C1528R.C1531id.ll_reply);
        this.ll_reply = linearLayout2;
        if (this.replyMessage == null) {
            linearLayout2.setVisibility(8);
        } else {
            linearLayout2.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(C1528R.C1531id.iv_reply_close);
        this.iv_reply_close = imageView;
        imageView.setOnClickListener(this.replyClickListener);
        this.reply_head_logo = (ImageView) findViewById(C1528R.C1531id.reply_head_logo);
        this.reply_nickname = (TextView) findViewById(C1528R.C1531id.reply_nickname);
        this.reply_content = (TextView) findViewById(C1528R.C1531id.reply_content);
        this.mChatInputContainer = (LinearLayout) findViewById(C1528R.C1531id.aurora_ll_input_container);
        this.mMenuItemContainer = (LinearLayout) findViewById(C1528R.C1531id.aurora_ll_menuitem_container);
        this.mMenuContainer = (FrameLayout) findViewById(C1528R.C1531id.aurora_fl_menu_container);
        this.mMenuManager = new MenuManagerAgent(this, this.model);
        this.mChatInput = (EmoticonsEditText) findViewById(C1528R.C1531id.aurora_et_chat_input);
        this.mPayBtn = (ImageButton) findViewById(C1528R.C1531id.aurora_menuitem_ib_pay);
        this.mPhotoBtn = (ImageButton) findViewById(C1528R.C1531id.aurora_menuitem_ib_photo);
        this.mCameraBtn = (ImageButton) findViewById(C1528R.C1531id.aurora_menuitem_ib_camera);
        this.mEmojiBtn = (ImageButton) findViewById(C1528R.C1531id.aurora_menuitem_ib_emoji);
        ImageButton imageButton2 = (ImageButton) findViewById(C1528R.C1531id.aurora_menuitem_ib_send);
        this.mSendBtn = imageButton2;
        imageButton2.setEnabled(false);
        if (this.model != ChatInputModel.MODELB ? Build.VERSION.SDK_INT >= 21 : Build.VERSION.SDK_INT >= 21) {
            imageButton = this.mSendBtn;
            i = C1528R.C1530drawable.jccore_button_send_a;
        } else {
            imageButton = this.mSendBtn;
            i = C1528R.C1530drawable.jccore_button_send21_a;
        }
        imageButton.setBackgroundResource(i);
        this.mPayBtnContainer = findViewById(C1528R.C1531id.aurora_ll_menuitem_pay_container);
        this.mPhotoBtnContainer = findViewById(C1528R.C1531id.aurora_ll_menuitem_photo_container);
        this.mCameraBtnContainer = findViewById(C1528R.C1531id.aurora_ll_menuitem_camera_container);
        this.mEmojiBtnContainer = findViewById(C1528R.C1531id.aurora_ll_menuitem_emoji_container);
        View view = this.mPayBtnContainer;
        if (view != null) {
            view.setOnClickListener(this.onMenuItemClickListener);
        }
        this.mPhotoBtnContainer.setOnClickListener(this.onMenuItemClickListener);
        this.mCameraBtnContainer.setOnClickListener(this.onMenuItemClickListener);
        this.mEmojiBtnContainer.setOnClickListener(this.onMenuItemClickListener);
        this.mSendBtn.setOnClickListener(this.onMenuItemClickListener);
        this.mSendCountTv = (TextView) findViewById(C1528R.C1531id.aurora_menuitem_tv_send_count);
        this.mInputMarginLeft = (Space) findViewById(C1528R.C1531id.aurora_input_margin_left);
        this.mInputMarginRight = (Space) findViewById(C1528R.C1531id.aurora_input_margin_right);
        this.mRecordVoiceRl = (RelativeLayout) findViewById(C1528R.C1531id.aurora_rl_recordvoice_container);
        this.mPreviewPlayLl = (LinearLayout) findViewById(C1528R.C1531id.aurora_ll_recordvoice_preview_container);
        this.mPreviewPlayBtn = (ProgressButton) findViewById(C1528R.C1531id.aurora_pb_recordvoice_play_audio);
        this.mRecordContentLl = (LinearLayout) findViewById(C1528R.C1531id.aurora_ll_recordvoice_content_container);
        this.mRecordControllerView = (RecordControllerView) findViewById(C1528R.C1531id.aurora_rcv_recordvoice_controller);
        this.mChronometer = (Chronometer) findViewById(C1528R.C1531id.aurora_chronometer_recordvoice);
        this.mRecordHintTv = (TextView) findViewById(C1528R.C1531id.aurora_tv_recordvoice_hint);
        this.mSendAudioBtn = (Button) findViewById(C1528R.C1531id.aurora_btn_recordvoice_send);
        this.mCancelSendAudioBtn = (Button) findViewById(C1528R.C1531id.aurora_btn_recordvoice_cancel);
        this.mRecordVoiceBtn = (RecordVoiceButton) findViewById(C1528R.C1531id.aurora_rvb_recordvoice_record);
        this.mCameraFl = (FrameLayout) findViewById(C1528R.C1531id.aurora_fl_camera_container);
        this.mTextureView = (TextureView) findViewById(C1528R.C1531id.aurora_txtv_camera_texture);
        this.mCloseBtn = (ImageButton) findViewById(C1528R.C1531id.aurora_ib_camera_close);
        this.mFullScreenBtn = (ImageButton) findViewById(C1528R.C1531id.aurora_ib_camera_full_screen);
        this.mRecordVideoBtn = (ImageButton) findViewById(C1528R.C1531id.aurora_ib_camera_record_video);
        this.mCaptureBtn = (ImageButton) findViewById(C1528R.C1531id.aurora_ib_camera_capture);
        this.mSwitchCameraBtn = (ImageButton) findViewById(C1528R.C1531id.aurora_ib_camera_switch);
        this.mSelectPhotoView = (SelectPhotoView) findViewById(C1528R.C1531id.aurora_view_selectphoto);
        this.mSelectAlbumIb = (ImageButton) findViewById(C1528R.C1531id.aurora_imagebtn_selectphoto_album);
        this.mSelectPhotoView.setOnFileSelectedListener(this);
        this.mSelectPhotoView.initData();
        this.mEmojiRl = (EmojiView) findViewById(C1528R.C1531id.aurora_rl_emoji_container);
        this.mMenuContainer.setVisibility(8);
        this.mChatInput.addTextChangedListener(this);
        this.mChatInput.setOnBackKeyClickListener(new EmoticonsEditText.OnBackKeyClickListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.4
            @Override // p477jc.chatinput.emoji.widget.EmoticonsEditText.OnBackKeyClickListener
            public void onBackKeyClick() {
                if (ChatInputViewAgent.this.mMenuContainer.getVisibility() == 0) {
                    ChatInputViewAgent.this.dismissMenuLayout();
                } else if (ChatInputViewAgent.this.isKeyboardVisible()) {
                    EmoticonsKeyboardUtils.closeSoftKeyboard(ChatInputViewAgent.this.mChatInput);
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
        int i2 = displayMetrics.widthPixels;
        this.mWidth = i2;
        this.mHeight = displayMetrics.heightPixels;
        this.mRecordControllerView.setWidth(i2);
        this.mRecordControllerView.setOnControllerListener(this);
        getViewTreeObserver().addOnPreDrawListener(this);
        this.mChatInput.setOnTouchListener(new View.OnTouchListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                if (ChatInputViewAgent.this.mEditTextListener != null) {
                    ChatInputViewAgent.this.mEditTextListener.onTouchEditText();
                }
                if (ChatInputViewAgent.this.mChatInput.isFocused()) {
                    return false;
                }
                ChatInputViewAgent.this.mChatInput.setFocusable(true);
                ChatInputViewAgent.this.mChatInput.setFocusableInTouchMode(true);
                return false;
            }
        });
        this.mEmojiRl.getDelete().setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                SimpleCommonUtils.delClick(ChatInputViewAgent.this.mChatInput);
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
            this.mMediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.8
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
            this.mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.13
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
                    this.mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.11
                        @Override // android.media.MediaPlayer.OnPreparedListener
                        public void onPrepared(MediaPlayer mediaPlayer) {
                            ChatInputViewAgent.this.mChronometer.setBase(SystemClock.elapsedRealtime());
                            ChatInputViewAgent.this.mPreviewPlayBtn.startPlay();
                            ChatInputViewAgent.this.mChronometer.start();
                            mediaPlayer.start();
                            ChatInputViewAgent.this.mPlaying = true;
                        }
                    });
                    this.mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.12
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public void onCompletion(MediaPlayer mediaPlayer) {
                            mediaPlayer.stop();
                            ChatInputViewAgent.this.mSetData = false;
                            ChatInputViewAgent.this.mChronometer.stop();
                            ChatInputViewAgent.this.mPlaying = false;
                            ChatInputViewAgent.this.mPreviewPlayBtn.finishPlay();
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
                Toast.makeText(getContext(), getContext().getString(C1528R.string.jccore_file_not_found_toast), 0).show();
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
        activity.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.15
            @Override // java.lang.Runnable
            public void run() {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                attributes.flags &= -1025;
                activity.getWindow().setAttributes(attributes);
                activity.getWindow().clearFlags(512);
                ChatInputViewAgent.this.mIsFullScreen = false;
                ChatInputViewAgent.this.mIsRecordingVideo = false;
                ChatInputViewAgent.this.mIsRecordVideoMode = false;
                int i = 8;
                ChatInputViewAgent.this.mCloseBtn.setVisibility(8);
                ChatInputViewAgent.this.mFullScreenBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_full_screen);
                ChatInputViewAgent.this.mFullScreenBtn.setVisibility(0);
                ChatInputViewAgent.this.mChatInputContainer.setVisibility(0);
                LinearLayout linearLayout = ChatInputViewAgent.this.mMenuItemContainer;
                if (ChatInputViewAgent.this.isShowBottomMenu()) {
                    i = 0;
                }
                linearLayout.setVisibility(i);
                int i2 = ChatInputViewAgent.sMenuHeight;
                if (ChatInputViewAgent.this.mSoftKeyboardHeight != 0) {
                    i2 = ChatInputViewAgent.this.mSoftKeyboardHeight;
                }
                ChatInputViewAgent.this.setMenuContainerHeight(i2);
                ChatInputViewAgent.this.mTextureView.setLayoutParams(new FrameLayout.LayoutParams(-1, i2));
                ChatInputViewAgent.this.mRecordVideoBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_record_video);
                ChatInputViewAgent.this.showRecordVideoBtn();
                ChatInputViewAgent.this.mSwitchCameraBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_switch_camera);
                ChatInputViewAgent.this.mSwitchCameraBtn.setVisibility(0);
                ChatInputViewAgent.this.mCaptureBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_menuitem_send_pres);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(ChatInputViewAgent.this.mCaptureBtn.getLayoutParams());
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, ChatInputViewAgent.this.dp2px(12.0f));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(marginLayoutParams);
                layoutParams.gravity = 81;
                ChatInputViewAgent.this.mCaptureBtn.setLayoutParams(layoutParams);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(ChatInputViewAgent.this.mRecordVideoBtn.getLayoutParams());
                marginLayoutParams2.setMargins(ChatInputViewAgent.this.dp2px(20.0f), marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, ChatInputViewAgent.this.dp2px(20.0f));
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams2);
                layoutParams2.gravity = 8388691;
                ChatInputViewAgent.this.mRecordVideoBtn.setLayoutParams(layoutParams2);
                ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(ChatInputViewAgent.this.mSwitchCameraBtn.getLayoutParams());
                marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, ChatInputViewAgent.this.dp2px(20.0f), ChatInputViewAgent.this.dp2px(20.0f));
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(marginLayoutParams3);
                layoutParams3.gravity = 8388693;
                ChatInputViewAgent.this.mSwitchCameraBtn.setLayoutParams(layoutParams3);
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
                if ((background instanceof RippleDrawable) && (findDrawableByLayerId = ((RippleDrawable) background).findDrawableByLayerId(C1528R.C1531id.mybg)) != null) {
                    findDrawableByLayerId.setColorFilter(JCUITemplateUtil.getInstance().getThemeColor(), PorterDuff.Mode.SRC_ATOP);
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
        animatorSet2.addListener(new Animator.AnimatorListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.16
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ChatInputViewAgent.this.mSendCountTv.bringToFront();
                if (Build.VERSION.SDK_INT <= 19) {
                    ChatInputViewAgent.this.requestLayout();
                    ChatInputViewAgent.this.invalidate();
                }
                if (ChatInputViewAgent.this.mSelectPhotoView.getSelectFiles() != null && ChatInputViewAgent.this.mSelectPhotoView.getSelectFiles().size() > 0) {
                    ChatInputViewAgent.this.mSendCountTv.setVisibility(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.17
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Drawable drawable;
                int i;
                if (z) {
                    ChatInputViewAgent.this.mSendBtn.setEnabled(true);
                    if (Build.VERSION.SDK_INT >= 21) {
                        Drawable background2 = ChatInputViewAgent.this.mSendBtn.getBackground();
                        if ((background2 instanceof RippleDrawable) && (drawable = ((RippleDrawable) background2).findDrawableByLayerId(C1528R.C1531id.mybg)) != null) {
                            i = JCUITemplateUtil.getInstance().getThemeColor();
                            drawable.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
                        }
                    }
                } else {
                    ChatInputViewAgent.this.mSendBtn.setEnabled(false);
                    if (Build.VERSION.SDK_INT >= 21) {
                        Drawable background3 = ChatInputViewAgent.this.mSendBtn.getBackground();
                        if ((background3 instanceof RippleDrawable) && (drawable = ((RippleDrawable) background3).findDrawableByLayerId(C1528R.C1531id.mybg)) != null) {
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
                    ChatInputViewAgent.this.mSendCountTv.setVisibility(4);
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
        this.mEmojiBtn.setImageResource(C1528R.C1530drawable.jccore_inputbar_icon_emoji_default);
    }

    public void dismissMenuLayout() {
        this.mMenuManager.hideCustomMenu();
        this.mMenuContainer.setVisibility(8);
        CameraSupport cameraSupport = this.mCameraSupport;
        if (cameraSupport != null) {
            cameraSupport.release();
            this.mCameraSupport = null;
        }
        this.mEmojiBtn.setImageResource(C1528R.C1530drawable.jccore_inputbar_icon_emoji_default);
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

    public MenuManagerAgent getMenuManager() {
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

    public int getViewType() {
        return this.viewType;
    }

    public RelativeLayout getVoiceContainer() {
        return this.mRecordVoiceRl;
    }

    public void hideDefaultMenuLayout() {
        this.mRecordVoiceRl.setVisibility(8);
        this.mSelectPhotoView.setVisibility(8);
        this.mCameraFl.setVisibility(8);
        this.mEmojiRl.setVisibility(8);
        this.mEmojiBtn.setImageResource(C1528R.C1530drawable.jccore_inputbar_icon_emoji_default);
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
            this.mTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.14
                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
                    Log.d("ChatInputView", "Opening camera");
                    if (ChatInputViewAgent.this.mCameraSupport == null) {
                        ChatInputViewAgent.this.initCamera();
                    } else {
                        ChatInputViewAgent.this.mCameraSupport.open(ChatInputViewAgent.this.mCameraId, i3, i4, ChatInputViewAgent.this.mIsBackCamera, ChatInputViewAgent.this.mStyle.getCameraQuality());
                    }
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                    if (ChatInputViewAgent.this.mCameraSupport == null) {
                        return false;
                    }
                    ChatInputViewAgent.this.mCameraSupport.release();
                    return false;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
                    Log.d("ChatInputView", "Texture size changed, Opening camera");
                    if (ChatInputViewAgent.this.mTextureView.getVisibility() == 0 && ChatInputViewAgent.this.mCameraSupport != null) {
                        ChatInputViewAgent.this.mCameraSupport.open(ChatInputViewAgent.this.mCameraId, i3, i4, ChatInputViewAgent.this.mIsBackCamera, ChatInputViewAgent.this.mStyle.getCameraQuality());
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
        if (view.getId() == C1528R.C1531id.aurora_pb_recordvoice_play_audio) {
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
        } else if (view.getId() == C1528R.C1531id.aurora_btn_recordvoice_cancel) {
            this.mPreviewPlayLl.setVisibility(8);
            this.mRecordContentLl.setVisibility(0);
            this.mRecordVoiceBtn.cancelRecord();
            this.mChronometer.setText("00:00");
            RecordVoiceListener recordVoiceListener = this.mRecordVoiceListener;
            if (recordVoiceListener != null) {
                recordVoiceListener.onPreviewCancel();
            }
        } else if (view.getId() == C1528R.C1531id.aurora_btn_recordvoice_send) {
            this.mPreviewPlayLl.setVisibility(8);
            dismissMenuLayout();
            this.mRecordVoiceBtn.finishRecord();
            this.mChronometer.setText("00:00");
            RecordVoiceListener recordVoiceListener2 = this.mRecordVoiceListener;
            if (recordVoiceListener2 != null) {
                recordVoiceListener2.onPreviewSend();
            }
        } else if (view.getId() == C1528R.C1531id.aurora_ib_camera_full_screen) {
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
        } else if (view.getId() == C1528R.C1531id.aurora_ib_camera_record_video) {
            CameraControllerListener cameraControllerListener3 = this.mCameraControllerListener;
            if (cameraControllerListener3 != null) {
                cameraControllerListener3.onSwitchCameraModeClick(!this.mIsRecordVideoMode);
            }
            if (!this.mIsRecordVideoMode) {
                this.mIsRecordVideoMode = true;
                this.mCaptureBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_record_video_start);
                this.mRecordVideoBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_camera);
                fullScreen();
                this.mCloseBtn.setVisibility(0);
                return;
            }
            this.mIsRecordVideoMode = false;
            this.mRecordVideoBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_record_video);
            this.mCaptureBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_menuitem_send_pres);
            this.mFullScreenBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_recover_screen);
            this.mFullScreenBtn.setVisibility(0);
            this.mCloseBtn.setVisibility(8);
        } else if (view.getId() == C1528R.C1531id.aurora_ib_camera_capture) {
            if (this.mIsRecordVideoMode) {
                if (!this.mIsRecordingVideo) {
                    this.mCameraSupport.startRecordingVideo();
                    new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.10
                        @Override // java.lang.Runnable
                        public void run() {
                            ChatInputViewAgent.this.mCaptureBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_record_video_stop);
                            ChatInputViewAgent.this.mRecordVideoBtn.setVisibility(8);
                            ChatInputViewAgent.this.mSwitchCameraBtn.setVisibility(8);
                            ChatInputViewAgent.this.mCloseBtn.setVisibility(0);
                        }
                    }, 200L);
                    this.mIsRecordingVideo = true;
                    return;
                }
                this.mVideoFilePath = this.mCameraSupport.finishRecordingVideo();
                this.mIsRecordingVideo = false;
                this.mIsRecordVideoMode = false;
                this.mFinishRecordingVideo = true;
                this.mCaptureBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_menuitem_send_pres);
                this.mRecordVideoBtn.setVisibility(8);
                this.mSwitchCameraBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_delete_video);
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
        } else if (view.getId() == C1528R.C1531id.aurora_ib_camera_close) {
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
        } else if (view.getId() == C1528R.C1531id.aurora_ib_camera_switch) {
            if (this.mFinishRecordingVideo) {
                this.mCameraSupport.cancelRecordingVideo();
                this.mSwitchCameraBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_switch_camera);
                this.mRecordVideoBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_camera);
                showRecordVideoBtn();
                this.mVideoFilePath = null;
                this.mFinishRecordingVideo = false;
                this.mIsRecordVideoMode = true;
                this.mCaptureBtn.setBackgroundResource(C1528R.C1530drawable.jccore_aurora_preview_record_video_start);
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
        this.mRecordHintTv.setText(getContext().getString(C1528R.string.jccore_preview_play_audio_hint));
    }

    @Override // p477jc.chatinput.record.RecordControllerView.OnRecordActionListener
    public void onMovedRight() {
        this.mChronometer.setVisibility(4);
        this.mRecordHintTv.setVisibility(0);
        this.mRecordHintTv.setText(getContext().getString(C1528R.string.jccore_cancel_record_voice_hint));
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
        this.mRecordHintTv.setText(getContext().getString(C1528R.string.jccore_record_voice_hint));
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
            if ((background instanceof RippleDrawable) && (findDrawableByLayerId = ((RippleDrawable) background).findDrawableByLayerId(C1528R.C1531id.mybg)) != null) {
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

    public void setPaywayList(JSONArray jSONArray, View.OnClickListener onClickListener, final DialogUtil.PaywayListListener paywayListListener, LinearLayout linearLayout) {
        int i;
        int i2;
        if (this.viewType == 2) {
            MessageAgentActivity messageAgentActivity = MessageAgentActivity.f3720o;
            if (messageAgentActivity == null || messageAgentActivity.isFinishing() || messageAgentActivity.isDestroyed() || messageAgentActivity.f3724d == null) {
                return;
            }
        } else {
            MessageActivity messageActivity = MessageActivity.f3700t;
            if (messageActivity == null || messageActivity.isFinishing() || messageActivity.isDestroyed() || messageActivity.f3704d == null) {
                return;
            }
        }
        this.paywayList = jSONArray;
        if (jSONArray != null) {
            linearLayout.setVisibility(0);
            linearLayout.removeAllViews();
            TextView textView = (TextView) LinearLayout.inflate(getContext(), C1528R.C1532layout.ui_item_scroll_paytype, null);
            textView.setText("我充好了");
            textView.setOnClickListener(onClickListener);
            linearLayout.addView(textView);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.setMargins(15, 0, 15, 0);
            textView.setLayoutParams(layoutParams);
            if (!this.isLocked) {
                textView.setEnabled(true);
                i = Color.parseColor("#3B82D9");
            } else {
                textView.setEnabled(false);
                i = Color.parseColor(C8890b.f28920r);
            }
            textView.setTextColor(i);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                TextView textView2 = (TextView) LinearLayout.inflate(getContext(), C1528R.C1532layout.ui_item_scroll_paytype, null);
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i3);
                    final String string = jSONObject.isNull("benefitWayName") ? "" : jSONObject.getString("benefitWayName");
                    JCPayTypeData payTypeByPayWayName = JCUIInterface.getPayTypeByPayWayName(string);
                    textView2.setText("" + payTypeByPayWayName.getName());
                    textView2.setLayoutParams(layoutParams);
                    textView2.setBackgroundResource(payTypeByPayWayName.getRes_scroll_bg());
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.widgets.input.ChatInputViewAgent.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            DialogUtil.PaywayListListener paywayListListener2 = paywayListListener;
                            if (paywayListListener2 != null) {
                                paywayListListener2.onSelectListener(string);
                            }
                        }
                    });
                    if (!this.isLocked) {
                        textView2.setEnabled(true);
                        i2 = payTypeByPayWayName.getRes_scroll_textcolor();
                    } else {
                        textView2.setEnabled(false);
                        i2 = Color.parseColor(C8890b.f28920r);
                    }
                    textView2.setTextColor(i2);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                linearLayout.addView(textView2);
            }
        } else if (linearLayout != null) {
            linearLayout.setVisibility(8);
            linearLayout.removeAllViews();
        }
    }

    public void setPendingShowMenu(boolean z) {
        this.mPendingShowMenu = z;
    }

    public void setRecordVoiceListener(RecordVoiceListener recordVoiceListener) {
        this.mRecordVoiceBtn.setRecordVoiceListener(recordVoiceListener);
        this.mRecordVoiceListener = recordVoiceListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setReplyMessage(final co.tinode.tinodesdk.p041db.StoredMessage r8) {
        /*
            r7 = this;
            int r0 = r7.viewType
            r1 = 2
            if (r0 != r1) goto L1a
            co.tinode.tindroid.MessageAgentActivity r0 = co.tinode.tindroid.MessageAgentActivity.f3720o
            if (r0 == 0) goto L19
            boolean r2 = r0.isFinishing()
            if (r2 != 0) goto L19
            boolean r2 = r0.isDestroyed()
            if (r2 != 0) goto L19
            jc.mall.e.c r0 = r0.f3724d
            if (r0 != 0) goto L30
        L19:
            return
        L1a:
            co.tinode.tindroid.MessageActivity r0 = co.tinode.tindroid.MessageActivity.f3700t
            if (r0 == 0) goto Le2
            boolean r2 = r0.isFinishing()
            if (r2 != 0) goto Le2
            boolean r2 = r0.isDestroyed()
            if (r2 != 0) goto Le2
            jc.mall.e.d r0 = r0.f3704d
            if (r0 != 0) goto L30
            goto Le2
        L30:
            r7.replyMessage = r8
            r0 = 8
            if (r8 != 0) goto L3d
            android.widget.LinearLayout r8 = r7.ll_reply
            r8.setVisibility(r0)
            goto Le2
        L3d:
            android.widget.LinearLayout r2 = r7.ll_reply
            r3 = 0
            r2.setVisibility(r3)
            boolean r2 = r8.isMine()
            java.lang.String r4 = ""
            if (r2 == 0) goto L6c
            android.widget.TextView r2 = r7.reply_nickname
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            co.tinode.tinodesdk.JCCoreInterface r6 = co.tinode.tinodesdk.JCCoreInterface.getInstance()
            co.tinode.tinodesdk.model.JCCoreUserData r6 = r6.getJcCoreUserData()
            java.lang.String r6 = r6.getNickname()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r2.setText(r5)
            goto L8a
        L6c:
            co.tinode.tinodesdk.Tinode r2 = co.tinode.tinodesdk.Cache.getTinode()
            java.lang.String r5 = r8.from
            java.lang.String r2 = r2.getUserNickname(r5)
            android.widget.TextView r5 = r7.reply_nickname
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r5.setText(r2)
        L8a:
            int r2 = r8.msgType
            if (r2 != r1) goto Lae
            android.widget.ImageView r1 = r7.reply_head_logo
            r1.setVisibility(r0)
            android.widget.TextView r0 = r7.reply_content
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            java.lang.String r2 = "welcome"
        L9f:
            java.lang.String r8 = r8.getJsonString(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.setText(r8)
            goto Ldb
        Lae:
            r1 = 12
            if (r2 != r1) goto Lc4
            android.widget.ImageView r1 = r7.reply_head_logo
            r1.setVisibility(r0)
            android.widget.TextView r0 = r7.reply_content
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            java.lang.String r2 = "content"
            goto L9f
        Lc4:
            if (r2 != 0) goto Ld1
            co.tinode.tindroid.widgets.input.ChatInputViewAgent$1 r0 = new co.tinode.tindroid.widgets.input.ChatInputViewAgent$1
            r0.<init>()
            java.lang.Object[] r8 = new java.lang.Object[r3]
            r0.execute(r8)
            goto Ldb
        Ld1:
            android.widget.ImageView r8 = r7.reply_head_logo
            r8.setVisibility(r0)
            android.widget.TextView r8 = r7.reply_content
            r8.setText(r4)
        Ldb:
            jc.chatinput.listener.OnClickEditTextListener r8 = r7.mEditTextListener
            if (r8 == 0) goto Le2
            r8.onTouchEditText()
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.widgets.input.ChatInputViewAgent.setReplyMessage(co.tinode.tinodesdk.db.StoredMessage):void");
    }

    public void setShowBottomMenu(Boolean bool) {
        this.showBottomMenu = bool.booleanValue();
        this.mMenuItemContainer.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    public void setViewType(int i) {
        this.viewType = i;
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
        this.mEmojiBtn.setImageResource(C1528R.C1530drawable.jccore_inputbar_icon_emoji_select);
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
