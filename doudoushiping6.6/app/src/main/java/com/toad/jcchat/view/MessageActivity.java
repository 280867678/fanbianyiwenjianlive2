package com.toad.jcchat.view;

import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.app.ActionBar;
import android.support.p022v7.app.AlertDialog;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.Toolbar;
import android.util.Base64;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PathUtils;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.PopupList;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.DefaultUser;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerInfo;
import co.tinode.tinodesdk.model.VCard;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.StoredMessageContainer;
import co.tinode.tinodesdk.p041db.StoredTopic;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultEventChatViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultRecvIReplyImageSourceViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultRecvIReplyImageViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultRecvIReplyTextViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultRecvImageSourceViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultRecvImageViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultRecvTxtViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultSendImageSourceViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultSendImageViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultSendReplyImageSourceViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultSendReplyImageViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultSendReplyTextViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultSendTxtViewHolder;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultSystemViewHolder;
import com.toad.jcchat.p398b.AbstractC13506ad;
import com.toad.jcchat.p398b.C13545j;
import com.toad.jcchat.widgets.BottomDialog;
import com.toad.jcchat.widgets.C13991c;
import com.toad.jcchat.widgets.MarqueeTextView;
import com.toad.jcchat.widgets.input.ChatInputViewChat;
import com.toad.jcchat.widgets.input.ChatViewChat;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import p477jc.chatinput.listener.OnMenuClickListener;
import p477jc.chatinput.model.FileItem;
import p477jc.glide.Glide;
import p477jc.glide.RequestBuilder;
import p477jc.glide.load.model.GlideUrl;
import p477jc.glide.request.RequestOptions;
import p477jc.glide.request.target.SimpleTarget;
import p477jc.glide.request.transition.Transition;
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.CustomMsgConfig;
import p477jc.imui.messages.MessageList;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.messages.ViewHolderController;
import p477jc.imui.messages.ptr.PtrHandler;
import p477jc.imui.messages.ptr.PullToRefreshLayout;
import p477jc.imui.utils.SoftKeyBoardListener;
import p477jc.photopicker.activity.BGAPhotoPickerActivity;
import p477jc.photopicker.activity.BGAPhotoPreviewActivity;
import p477jc.photopicker.util.BGAPhotoHelper;
import p477jc.photopicker.util.BGAPhotoPickerUtil;

/* loaded from: classes5.dex */
public class MessageActivity extends JCCoreBasicActivity implements SensorEventListener, View.OnTouchListener, AbstractC13956k, MsgListAdapter.OnMsgLongClickListener {

    /* renamed from: a */
    public static MessageActivity f48025a = null;

    /* renamed from: l */
    private static final String f48026l = "com.toad.jcchat.view.MessageActivity";

    /* renamed from: b */
    BottomDialog f48027b;

    /* renamed from: c */
    Toolbar f48028c;

    /* renamed from: d */
    MenuItem f48029d;

    /* renamed from: e */
    ChatInputViewChat f48030e;

    /* renamed from: f */
    public AbstractC13506ad f48031f;

    /* renamed from: g */
    ImageView f48032g;

    /* renamed from: h */
    ClipboardManager f48033h;

    /* renamed from: i */
    ImageButton f48034i;

    /* renamed from: j */
    MarqueeTextView f48035j;

    /* renamed from: k */
    TextView f48036k;

    /* renamed from: m */
    private int f48037m = 1;

    /* renamed from: n */
    private int f48038n = 0;

    /* renamed from: o */
    private BGAPhotoHelper f48039o;

    /* renamed from: p */
    private ChatViewChat f48040p;

    /* renamed from: q */
    private MsgListAdapter f48041q;

    /* renamed from: r */
    private InputMethodManager f48042r;

    /* renamed from: s */
    private Window f48043s;

    /* renamed from: t */
    private C13870a f48044t;

    /* renamed from: u */
    private SensorManager f48045u;

    /* renamed from: v */
    private Sensor f48046v;

    /* renamed from: w */
    private PowerManager f48047w;

    /* renamed from: x */
    private PowerManager.WakeLock f48048x;

    /* renamed from: com.toad.jcchat.view.MessageActivity$a */
    /* loaded from: classes5.dex */
    private class C13870a extends BroadcastReceiver {
        private C13870a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.HEADSET_PLUG") && intent.hasExtra(TransferTable.f7661e)) {
                MessageActivity.this.f48041q.setAudioPlayByEarPhone(intent.getIntExtra(TransferTable.f7661e, 0));
            }
        }
    }

    /* renamed from: a */
    private void m25676a(Topic topic, long j) {
        boolean z;
        MessageList messageList;
        C13545j jVar = new C13545j(this, this, topic, j);
        this.f48031f = jVar;
        jVar.mo26002a();
        if (this.f48031f.mo25984d().isChatType()) {
            messageList = this.f48040p.getMessageListView();
            z = false;
        } else {
            messageList = this.f48040p.getMessageListView();
            z = true;
        }
        messageList.setShowReceiverDisplayName(z);
        int l = this.f48031f.mo25976l();
        if (l > 0) {
            this.f48038n = l;
            this.f48040p.getChatInputView().setMenuContainerHeight(l);
        }
    }

    /* renamed from: m */
    private void m25657m() {
        try {
            PowerManager powerManager = (PowerManager) getSystemService("power");
            this.f48047w = powerManager;
            this.f48048x = powerManager.newWakeLock(32, f48026l);
            SensorManager sensorManager = (SensorManager) getSystemService(C16041ao.f49848aa);
            this.f48045u = sensorManager;
            Sensor defaultSensor = sensorManager.getDefaultSensor(8);
            this.f48046v = defaultSensor;
            this.f48045u.registerListener(this, defaultSensor, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: n */
    private void m25656n() {
        PowerManager.WakeLock wakeLock = this.f48048x;
        if (wakeLock != null) {
            wakeLock.setReferenceCounted(false);
            this.f48048x.release();
            this.f48048x = null;
        }
    }

    /* renamed from: o */
    private void m25655o() {
        if (this.f48048x == null) {
            this.f48048x = this.f48047w.newWakeLock(32, f48026l);
        }
        this.f48048x.acquire();
    }

    /* renamed from: p */
    private void m25654p() {
        float f = getResources().getDisplayMetrics().density;
        MsgListAdapter msgListAdapter = new MsgListAdapter("0", new MsgListAdapter.HoldersConfig(), new ImageLoader() { // from class: com.toad.jcchat.view.MessageActivity.29
            @Override // p477jc.imui.commons.ImageLoader
            public void loadAvatarImage(ImageView imageView, String str) {
                if (str.contains("R.drawable")) {
                    imageView.setImageResource(Integer.valueOf(MessageActivity.this.getResources().getIdentifier(str.replace("R.drawable.", ""), "drawable", MessageActivity.this.getPackageName())).intValue());
                } else {
                    Glide.with((FragmentActivity) MessageActivity.this).load(str).apply(new RequestOptions().placeholder(C13465R.C13467drawable.jcchat_photo_left).error(C13465R.C13467drawable.jcchat_photo_left)).into(imageView);
                }
            }

            @Override // p477jc.imui.commons.ImageLoader
            public void loadImageMulti(int i, final ImageView imageView, String str) {
                RequestBuilder<Bitmap> apply;
                SimpleTarget<Bitmap> simpleTarget;
                BitmapDrawable bitmapDrawable;
                try {
                    if (i == 1) {
                        byte[] decode = Base64.decode(str, 0);
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                        float dp2px = JCUtil.dp2px(MessageActivity.this, 256.0f);
                        float dp2px2 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        layoutParams.width = (int) dp2px;
                        layoutParams.height = (int) dp2px2;
                        imageView.setLayoutParams(layoutParams);
                        bitmapDrawable = new BitmapDrawable(MessageActivity.this.getResources(), decodeByteArray);
                    } else {
                        if (i == 2) {
                            apply = Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C13465R.C13467drawable.jccore_aurora_picture_not_found).error(C13465R.C13467drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: com.toad.jcchat.view.MessageActivity.29.1
                                /* renamed from: a */
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px3 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                    float dp2px4 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                    layoutParams2.width = (int) dp2px3;
                                    layoutParams2.height = (int) dp2px4;
                                    imageView.setLayoutParams(layoutParams2);
                                    String str2 = MessageActivity.f48026l;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams2.width + " imageview height:" + layoutParams2.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px3 / ((float) width), dp2px4 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }
                            };
                        } else if (i == 3) {
                            apply = Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C13465R.C13467drawable.jccore_aurora_picture_not_found).error(C13465R.C13467drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: com.toad.jcchat.view.MessageActivity.29.2
                                /* renamed from: a */
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px3 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                    float dp2px4 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                    layoutParams2.width = (int) dp2px3;
                                    layoutParams2.height = (int) dp2px4;
                                    imageView.setLayoutParams(layoutParams2);
                                    String str2 = MessageActivity.f48026l;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams2.width + " imageview height:" + layoutParams2.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px3 / ((float) width), dp2px4 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }
                            };
                        } else if (i == 4) {
                            byte[] decode2 = Base64.decode(str, 0);
                            bitmapDrawable = new BitmapDrawable(MessageActivity.this.getResources(), BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
                        } else if (i == 5) {
                            byte[] decode3 = Base64.decode(str, 0);
                            Bitmap decodeByteArray2 = BitmapFactory.decodeByteArray(decode3, 0, decode3.length);
                            float dp2px3 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                            float dp2px4 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                            layoutParams2.width = (int) dp2px3;
                            layoutParams2.height = (int) dp2px4;
                            imageView.setLayoutParams(layoutParams2);
                            bitmapDrawable = new BitmapDrawable(MessageActivity.this.getResources(), decodeByteArray2);
                        } else if (i == 6) {
                            apply = Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C13465R.C13467drawable.jccore_aurora_picture_not_found).error(C13465R.C13467drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: com.toad.jcchat.view.MessageActivity.29.3
                                /* renamed from: a */
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                    float dp2px6 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = MessageActivity.f48026l;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }
                            };
                        } else if (i == 7) {
                            apply = Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C13465R.C13467drawable.jccore_aurora_picture_not_found).error(C13465R.C13467drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: com.toad.jcchat.view.MessageActivity.29.4
                                /* renamed from: a */
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                    float dp2px6 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = MessageActivity.f48026l;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }
                            };
                        } else if (i == 8 && str != null) {
                            if (str.startsWith("file")) {
                                Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C13465R.C13467drawable.jccore_aurora_picture_not_found).error(C13465R.C13467drawable.jccore_aurora_picture_not_found)).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.toad.jcchat.view.MessageActivity.29.5
                                    /* renamed from: a */
                                    public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                        int width = bitmap.getWidth();
                                        int height = bitmap.getHeight();
                                        float dp2px5 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                        float dp2px6 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                        layoutParams3.width = (int) dp2px5;
                                        layoutParams3.height = (int) dp2px6;
                                        imageView.setLayoutParams(layoutParams3);
                                        String str2 = MessageActivity.f48026l;
                                        Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                        Matrix matrix = new Matrix();
                                        matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                        imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                    }
                                });
                                return;
                            }
                            apply = Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C13465R.C13467drawable.jccore_aurora_picture_not_found).error(C13465R.C13467drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: com.toad.jcchat.view.MessageActivity.29.6
                                /* renamed from: a */
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                    float dp2px6 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = MessageActivity.f48026l;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }
                            };
                        } else {
                            return;
                        }
                        apply.into((RequestBuilder<Bitmap>) simpleTarget);
                        return;
                    }
                    imageView.setBackground(bitmapDrawable);
                } catch (ClassCastException | IllegalArgumentException | NullPointerException unused) {
                    imageView.setBackgroundColor(Color.parseColor("#FAFAFA"));
                }
            }
        });
        this.f48041q = msgListAdapter;
        msgListAdapter.setMsgLongClickListener(this);
        this.f48041q.setOnAvatarClickListener(new MsgListAdapter.OnAvatarClickListener<StoredMessage>() { // from class: com.toad.jcchat.view.MessageActivity.30
            /* renamed from: a */
            public void onAvatarClick(StoredMessage storedMessage) {
                Intent intent;
                long j;
                Topic d = MessageActivity.this.f48031f.mo25984d();
                if (d != null) {
                    if (d.isGrpType()) {
                        DefaultUser defaultUser = (DefaultUser) storedMessage.getFromUser();
                        if (defaultUser != null && !JCCoreHttpInterface.isNull(defaultUser.getId())) {
                            j = Long.parseLong(defaultUser.getId());
                            if (JCCoreInterface.getInstance().getJcCoreUserData().getId() != j) {
                                intent = new Intent(MessageActivity.this, UserDetailActivity.class);
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else if (d.isChatType()) {
                        intent = new Intent(MessageActivity.this, UserDetailActivity.class);
                        j = Long.parseLong(d.getUserId());
                    } else {
                        return;
                    }
                    intent.putExtra(TopicDb.COLUMN_NAME_USERID, j);
                    MessageActivity.this.startActivity(intent);
                }
            }
        });
        this.f48041q.addCustomMsgType(15, new CustomMsgConfig(15, C13465R.C13469layout.jcchat_item_system, true, ViewHoldUtil$DefaultSystemViewHolder.class));
        this.f48041q.addCustomMsgType(25, new CustomMsgConfig(25, C13465R.C13469layout.jcchat_message_right_single_text, true, ViewHoldUtil$DefaultSendTxtViewHolder.class));
        this.f48041q.addCustomMsgType(26, new CustomMsgConfig(26, C13465R.C13469layout.jcchat_message_left_single_text, true, ViewHoldUtil$DefaultRecvTxtViewHolder.class));
        this.f48041q.addCustomMsgType(30, new CustomMsgConfig(30, C13465R.C13469layout.jcchat_message_right_reply_text2text, true, ViewHoldUtil$DefaultSendReplyTextViewHolder.class));
        this.f48041q.addCustomMsgType(31, new CustomMsgConfig(31, C13465R.C13469layout.jcchat_message_right_reply_image2text, true, ViewHoldUtil$DefaultSendReplyImageViewHolder.class));
        this.f48041q.addCustomMsgType(32, new CustomMsgConfig(32, C13465R.C13469layout.jcchat_message_right_reply_image2text, true, ViewHoldUtil$DefaultSendReplyImageSourceViewHolder.class));
        this.f48041q.addCustomMsgType(33, new CustomMsgConfig(33, C13465R.C13469layout.jcchat_message_left_reply_text2text, true, ViewHoldUtil$DefaultRecvIReplyTextViewHolder.class));
        this.f48041q.addCustomMsgType(34, new CustomMsgConfig(34, C13465R.C13469layout.jcchat_message_left_single_reply_image2text, true, ViewHoldUtil$DefaultRecvIReplyImageViewHolder.class));
        this.f48041q.addCustomMsgType(35, new CustomMsgConfig(35, C13465R.C13469layout.jcchat_message_left_single_reply_image2text, true, ViewHoldUtil$DefaultRecvIReplyImageSourceViewHolder.class));
        this.f48041q.addCustomMsgType(36, new CustomMsgConfig(36, C13465R.C13469layout.jcchat_message_right_single_image, true, ViewHoldUtil$DefaultSendImageViewHolder.class));
        this.f48041q.addCustomMsgType(37, new CustomMsgConfig(37, C13465R.C13469layout.jcchat_message_left_single_image, true, ViewHoldUtil$DefaultRecvImageViewHolder.class));
        this.f48041q.addCustomMsgType(38, new CustomMsgConfig(38, C13465R.C13469layout.jcchat_message_right_single_image, true, ViewHoldUtil$DefaultSendImageSourceViewHolder.class));
        this.f48041q.addCustomMsgType(39, new CustomMsgConfig(39, C13465R.C13469layout.jcchat_message_left_single_image, true, ViewHoldUtil$DefaultRecvImageSourceViewHolder.class));
        this.f48041q.addCustomMsgType(100, new CustomMsgConfig(100, C13465R.C13469layout.jccore_item_event_message, true, ViewHoldUtil$DefaultEventChatViewHolder.class));
        this.f48040p.getPtrLayout().setPtrHandler(new PtrHandler() { // from class: com.toad.jcchat.view.MessageActivity.2
            @Override // p477jc.imui.messages.ptr.PtrHandler
            public void onRefreshBegin(PullToRefreshLayout pullToRefreshLayout) {
                MessageActivity.this.m25653q();
            }
        });
        this.f48040p.setAdapter(this.f48041q);
        this.f48040p.getMessageListView().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.toad.jcchat.view.MessageActivity.3
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int i3;
                ImageButton imageButton;
                super.onScrolled(recyclerView, i, i2);
                if (((LinearLayoutManager) MessageActivity.this.f48040p.getMessageListView().getLayoutManager()).findFirstCompletelyVisibleItemPosition() < 2) {
                    imageButton = MessageActivity.this.f48034i;
                    i3 = 8;
                } else {
                    imageButton = MessageActivity.this.f48034i;
                    i3 = 0;
                }
                imageButton.setVisibility(i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m25653q() {
        StoredMessage storedMessage;
        Topic d = this.f48031f.mo25984d();
        if (d == null || (storedMessage = (StoredMessage) this.f48041q.getLastMessage()) == null) {
            this.f48040p.getPtrLayout().refreshComplete();
            return;
        }
        StoredMessageContainer loadChatMessage = MessageDb.loadChatMessage(d, storedMessage.f3987ts.getTime(), 20);
        if (loadChatMessage.getMessageCount() < 20 && loadChatMessage.getList().size() > 0 && StoredTopic.isAllDataLoaded(d)) {
            StoredMessage storedMessage2 = new StoredMessage();
            storedMessage2.msgType = -100;
            storedMessage2.f3987ts = loadChatMessage.getList().get(loadChatMessage.getList().size() - 1).f3987ts;
            loadChatMessage.getList().add(storedMessage2);
        }
        StoredMessage storedMessage3 = (StoredMessage) this.f48041q.getLastMessage();
        if (loadChatMessage.getMessageCount() > 0 && storedMessage3 != null && !JCUtil.isSameDay(storedMessage3.f3987ts, loadChatMessage.getList().get(0).f3987ts)) {
            StoredMessage storedMessage4 = new StoredMessage();
            storedMessage4.msgType = -100;
            storedMessage4.f3987ts = storedMessage3.f3987ts;
            loadChatMessage.getList().add(0, storedMessage4);
        }
        for (StoredMessage storedMessage5 : loadChatMessage.getList()) {
            m25675a(d, storedMessage5);
            m25670b(d, storedMessage5);
        }
        this.f48041q.addToEnd(loadChatMessage.getList());
        if (loadChatMessage.getMessageCount() < 20) {
            this.f48031f.mo25977k();
        } else {
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    MessageActivity.this.m25672b();
                }
            }, 300L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m25652r() {
        this.f48040p.setMsgListHeight(false);
        new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.6
            @Override // java.lang.Runnable
            public void run() {
                MessageActivity.this.f48040p.getMessageListView().smoothScrollToPosition(0);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m25651s() {
        this.f48040p.setMsgListHeight(false);
        new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                MessageActivity.this.f48040p.getMessageListView().scrollToPosition(0);
            }
        }, 200L);
    }

    /* renamed from: a */
    public void m25679a(int i) {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, i);
        } else {
            startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(this.f48037m).selectedPhotos(null).pauseOnScroll(false).build(), i);
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: a */
    public void mo25583a(int i, String str) {
        m25661f();
        if (i == 1) {
            JCCoreApplication.showJcToast("举报成功");
            runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.28
                @Override // java.lang.Runnable
                public void run() {
                    C13991c.m25466a();
                }
            });
            return;
        }
        JCCoreApplication.showJcToast("" + str);
    }

    /* renamed from: a */
    public void m25678a(int i, Map<String, Object> map) {
        BottomDialog bottomDialog = new BottomDialog(this, i, new BottomDialog.AbstractC13966a() { // from class: com.toad.jcchat.view.MessageActivity.14
            @Override // com.toad.jcchat.widgets.BottomDialog.AbstractC13966a
            /* renamed from: a */
            public void mo25548a(BottomDialog.ITEM item, int i2, Map<String, Object> map2) {
                MessageActivity.this.f48031f.mo25991a(map2);
                if (i2 != 1) {
                    return;
                }
                if (BottomDialog.ITEM.ITEM1 == item) {
                    MessageActivity.this.m25679a(101);
                } else if (BottomDialog.ITEM.ITEM2 == item) {
                    MessageActivity.this.m25671b(103);
                }
            }
        }, map);
        this.f48027b = bottomDialog;
        bottomDialog.m25550a();
    }

    /* renamed from: a */
    public void m25677a(long j) {
        Log.e("世界频道浏览图片", "" + j);
        ArrayList<Object> arrayList = new ArrayList<>();
        List messageList = this.f48041q.getMessageList();
        int i = -1;
        boolean z = false;
        for (int i2 = 0; i2 < messageList.size(); i2++) {
            StoredMessage storedMessage = (StoredMessage) messageList.get(i2);
            SpanFormatter.getDraftyType(storedMessage);
            Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "IM");
            if (!(entityByTp == null || entityByTp.getData() == null)) {
                String str = "" + entityByTp.getData().get("ref");
                if (JCCoreHttpInterface.isNull(str)) {
                    arrayList.add(Base64.decode("" + entityByTp.getData().get("val"), 0));
                } else {
                    if (!str.startsWith("file")) {
                        str = Cache.getTinode().getBaseUrlStr() + str;
                    }
                    arrayList.add(str);
                }
                if (!z) {
                    i++;
                    if (storedMessage.f3951id == j) {
                        z = true;
                    }
                }
            }
        }
        Collections.reverse(arrayList);
        startActivity(new BGAPhotoPreviewActivity.IntentBuilder(this).previewPhotosMulti(arrayList).currentPosition((i < 0 || i >= arrayList.size()) ? arrayList.size() - 1 : (arrayList.size() - 1) - i).build());
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25675a(co.tinode.tinodesdk.Topic r13, co.tinode.tinodesdk.p041db.StoredMessage r14) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.view.MessageActivity.m25675a(co.tinode.tinodesdk.Topic, co.tinode.tinodesdk.db.StoredMessage):void");
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: a */
    public void mo25582a(final StoredMessage storedMessage) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.11
            @Override // java.lang.Runnable
            public void run() {
                Topic d = MessageActivity.this.f48031f.mo25984d();
                if (d != null) {
                    StoredMessage storedMessage2 = (StoredMessage) MessageActivity.this.f48041q.getFirstMessage();
                    if (storedMessage2 == null || storedMessage.f3987ts.after(storedMessage2.f3987ts)) {
                        MessageActivity.this.m25675a(d, storedMessage);
                        MessageActivity.this.m25670b(d, storedMessage);
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) MessageActivity.this.f48040p.getMessageListView().getLayoutManager();
                        boolean z = false;
                        if (storedMessage2 == null) {
                            StoredMessage storedMessage3 = new StoredMessage();
                            storedMessage3.msgType = -100;
                            storedMessage3.f3987ts = storedMessage.f3987ts;
                            MessageActivity.this.m25675a(d, storedMessage3);
                            MessageActivity.this.f48041q.addToStart(storedMessage3, false);
                        }
                        if (MessageActivity.this.f48031f.mo25985c() == -1) {
                            MsgListAdapter msgListAdapter = MessageActivity.this.f48041q;
                            StoredMessage storedMessage4 = storedMessage;
                            if (linearLayoutManager.findFirstCompletelyVisibleItemPosition() < 2) {
                                z = true;
                            }
                            msgListAdapter.addToStart(storedMessage4, z);
                            return;
                        }
                        MessageActivity.this.f48041q.addToStart(storedMessage);
                        MessageActivity.this.m25659i();
                        return;
                    }
                    Log.e("旧息消息", "" + storedMessage.seq + ConstantUtils.PLACEHOLDER_STR_TWO + storedMessage.f3987ts + ConstantUtils.PLACEHOLDER_STR_ONE + storedMessage.content);
                }
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: a */
    public void mo25581a(MsgServerInfo msgServerInfo) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.13
            @Override // java.lang.Runnable
            public void run() {
                Topic d = MessageActivity.this.f48031f.mo25984d();
                if (d != null) {
                    List messageList = MessageActivity.this.f48041q.getMessageList();
                    for (int i = 0; i < messageList.size(); i++) {
                        StoredMessage storedMessage = (StoredMessage) messageList.get(i);
                        if (storedMessage.isMine() && storedMessage.getMessageStatus() != IMessage.MessageStatus.SEND_READ) {
                            MessageActivity.this.m25670b(d, storedMessage);
                            MessageActivity.this.f48041q.notifyItemChanged(i);
                        }
                    }
                    if (MessageActivity.this.f48031f.mo25985c() != -1) {
                        MessageActivity.this.m25659i();
                    }
                }
            }
        });
    }

    /* renamed from: b */
    public void m25672b() {
        this.f48040p.getPtrLayout().refreshComplete();
    }

    /* renamed from: b */
    public void m25671b(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"}, i);
            return;
        }
        BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
        this.f48039o = bGAPhotoHelper;
        try {
            startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(this), i);
        } catch (Exception unused) {
            BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: b */
    public void mo25580b(final long j) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.23
            @Override // java.lang.Runnable
            public void run() {
                Topic d = MessageActivity.this.f48031f.mo25984d();
                if (d != null) {
                    StoredMessage loadMessageById = MessageDb.loadMessageById(MessageActivity.this.f48031f.mo25984d(), j);
                    MessageActivity.this.m25675a(d, loadMessageById);
                    MessageActivity.this.m25669b(loadMessageById);
                }
            }
        });
    }

    /* renamed from: b */
    public void m25670b(Topic topic, StoredMessage storedMessage) {
        IMessage.MessageStatus messageStatus;
        IMessage.MessageStatus messageStatus2;
        if (topic.isChatWorldType()) {
            int i = storedMessage.status;
            if (i <= 3) {
                if (topic == null || !topic.comtainsSendingKey(storedMessage.getId())) {
                    if (topic != null) {
                        topic.comtainsSendingSuccessKey(storedMessage.getId());
                    }
                    messageStatus2 = IMessage.MessageStatus.SEND_READ;
                } else {
                    messageStatus2 = IMessage.MessageStatus.SEND_GOING;
                }
            } else if (i == 8) {
                messageStatus2 = IMessage.MessageStatus.RECEIVE_FAILED;
            } else {
                if (topic.msgReadCount(storedMessage.seq) <= 0) {
                    topic.msgRecvCount(storedMessage.seq);
                }
                messageStatus2 = IMessage.MessageStatus.SEND_READ;
            }
            storedMessage.setMessageStatus(messageStatus2);
            return;
        }
        int i2 = storedMessage.status;
        if (i2 <= 3) {
            if (topic == null || !topic.comtainsSendingKey(storedMessage.getId())) {
                if (topic != null) {
                    topic.comtainsSendingSuccessKey(storedMessage.getId());
                }
                messageStatus = IMessage.MessageStatus.SEND_SUCCEED;
            } else {
                messageStatus = IMessage.MessageStatus.SEND_GOING;
            }
        } else if (i2 == 8) {
            messageStatus = IMessage.MessageStatus.RECEIVE_FAILED;
        } else if (topic.msgReadCount(storedMessage.seq) > 0) {
            messageStatus = IMessage.MessageStatus.SEND_READ;
        } else {
            topic.msgRecvCount(storedMessage.seq);
            messageStatus = IMessage.MessageStatus.SEND_SUCCEED;
        }
        storedMessage.setMessageStatus(messageStatus);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25669b(co.tinode.tinodesdk.p041db.StoredMessage r9) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.view.MessageActivity.m25669b(co.tinode.tinodesdk.db.StoredMessage):void");
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: c */
    public void mo25579c() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.5
            @Override // java.lang.Runnable
            public void run() {
                StoredMessage storedMessage;
                Topic d = MessageActivity.this.f48031f.mo25984d();
                if (!(d == null || (storedMessage = (StoredMessage) MessageActivity.this.f48041q.getLastMessage()) == null)) {
                    StoredMessageContainer loadChatMessage = MessageDb.loadChatMessage(d, storedMessage.f3987ts.getTime(), 20);
                    if (loadChatMessage.getMessageCount() < 20 && loadChatMessage.getList().size() > 0 && StoredTopic.isAllDataLoaded(d)) {
                        StoredMessage storedMessage2 = new StoredMessage();
                        storedMessage2.msgType = -100;
                        storedMessage2.f3987ts = loadChatMessage.getList().get(loadChatMessage.getList().size() - 1).f3987ts;
                        loadChatMessage.getList().add(storedMessage2);
                    }
                    StoredMessage storedMessage3 = (StoredMessage) MessageActivity.this.f48041q.getLastMessage();
                    if (loadChatMessage.getMessageCount() > 0 && storedMessage3 != null && !JCUtil.isSameDay(storedMessage3.f3987ts, loadChatMessage.getList().get(0).f3987ts)) {
                        StoredMessage storedMessage4 = new StoredMessage();
                        storedMessage4.msgType = -100;
                        storedMessage4.f3987ts = storedMessage3.f3987ts;
                        loadChatMessage.getList().add(0, storedMessage4);
                    }
                    for (StoredMessage storedMessage5 : loadChatMessage.getList()) {
                        MessageActivity.this.m25675a(d, storedMessage5);
                        MessageActivity.this.m25670b(d, storedMessage5);
                    }
                    MessageActivity.this.f48041q.addToEnd(loadChatMessage.getList());
                    Log.e("服务历史数据加载", "" + loadChatMessage.getList().size() + ConstantUtils.PLACEHOLDER_STR_TWO);
                }
                MessageActivity.this.m25672b();
            }
        });
    }

    /* renamed from: c */
    public void m25667c(int i) {
        ArrayList<Object> arrayList = new ArrayList<>();
        List messageList = this.f48041q.getMessageList();
        int i2 = -1;
        boolean z = false;
        for (int i3 = 0; i3 < messageList.size(); i3++) {
            StoredMessage storedMessage = (StoredMessage) messageList.get(i3);
            SpanFormatter.getDraftyType(storedMessage);
            Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "IM");
            if (!(entityByTp == null || entityByTp.getData() == null)) {
                String str = "" + entityByTp.getData().get("ref");
                if (JCCoreHttpInterface.isNull(str)) {
                    arrayList.add(Base64.decode("" + entityByTp.getData().get("val"), 0));
                } else {
                    if (!str.startsWith("file")) {
                        str = Cache.getTinode().getBaseUrlStr() + str;
                    }
                    arrayList.add(str);
                }
                if (!z) {
                    i2++;
                    if (storedMessage.seq == i) {
                        z = true;
                    }
                }
            }
        }
        Collections.reverse(arrayList);
        startActivity(new BGAPhotoPreviewActivity.IntentBuilder(this).previewPhotosMulti(arrayList).currentPosition((i2 < 0 || i2 >= arrayList.size()) ? arrayList.size() - 1 : (arrayList.size() - 1) - i2).build());
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: c */
    public void mo25578c(final long j) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.24
            @Override // java.lang.Runnable
            public void run() {
                StoredMessage loadMessageById;
                Topic d = MessageActivity.this.f48031f.mo25984d();
                if (d != null && (loadMessageById = MessageDb.loadMessageById(MessageActivity.this.f48031f.mo25984d(), j)) != null) {
                    MessageActivity.this.m25675a(d, loadMessageById);
                    MessageActivity.this.f48041q.updateMessage(loadMessageById);
                }
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: d */
    public void mo25577d() {
        m25672b();
    }

    /* renamed from: d */
    public void m25665d(int i) {
        MsgListAdapter msgListAdapter = this.f48041q;
        if (msgListAdapter != null) {
            List messageList = msgListAdapter.getMessageList();
            if (this.f48041q != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= messageList.size()) {
                        i2 = -1;
                        break;
                    }
                    StoredMessage storedMessage = (StoredMessage) messageList.get(i2);
                    if (storedMessage.seq == i) {
                        storedMessage.setLight(true);
                        break;
                    }
                    i2++;
                }
                if (i2 != -1) {
                    this.f48040p.getMessageListView().scrollToPosition(i2);
                    this.f48041q.notifyItemChanged(i2);
                }
            }
        }
    }

    /* renamed from: e */
    public void m25663e() {
        startActivityForResult(new Intent(this, GroupDetailActivity.class), 201);
    }

    /* renamed from: f */
    public void m25661f() {
        hideWwatDialog();
    }

    @Override // android.app.Activity
    public void finish() {
        View currentFocus = getCurrentFocus();
        InputMethodManager inputMethodManager = this.f48042r;
        if (!(inputMethodManager == null || currentFocus == null)) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        super.finish();
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: g */
    public void mo25576g() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.9
            @Override // java.lang.Runnable
            public void run() {
                int i;
                ImageView imageView;
                ActionBar supportActionBar;
                String str;
                Topic d = MessageActivity.this.f48031f.mo25984d();
                if (d != null) {
                    if (d.isChatWorldType()) {
                        supportActionBar = MessageActivity.this.getSupportActionBar();
                        str = "世界频道";
                    } else if (d.isChatSystemType()) {
                        supportActionBar = MessageActivity.this.getSupportActionBar();
                        str = "系统消息";
                    } else if (d.isGrpType()) {
                        ActionBar supportActionBar2 = MessageActivity.this.getSupportActionBar();
                        supportActionBar2.setTitle("" + d.getGroupName());
                        MessageActivity.this.f48032g.setVisibility(8);
                    } else {
                        String userNickname = Cache.getTinode().getUserNickname(d.getName());
                        ActionBar supportActionBar3 = MessageActivity.this.getSupportActionBar();
                        supportActionBar3.setTitle("" + userNickname);
                        MessageActivity.this.f48032g.setVisibility(0);
                        if (Cache.getTinode().isTopicOnline(d.getName())) {
                            imageView = MessageActivity.this.f48032g;
                            i = C13465R.C13467drawable.jcchat_shape_icon_online;
                        } else {
                            imageView = MessageActivity.this.f48032g;
                            i = C13465R.C13467drawable.jcchat_shape_icon_offline;
                        }
                        imageView.setImageResource(i);
                        return;
                    }
                    supportActionBar.setTitle(str);
                    MessageActivity.this.f48032g.setVisibility(8);
                }
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: h */
    public void mo25575h() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.10
            @Override // java.lang.Runnable
            public void run() {
                Topic d = MessageActivity.this.f48031f.mo25984d();
                long c = MessageActivity.this.f48031f.mo25985c();
                if (d != null) {
                    StoredMessage storedMessage = null;
                    if (c != -1) {
                        storedMessage = MessageDb.loadMessageById(d, c);
                    }
                    if (storedMessage == null) {
                        StoredMessageContainer loadChatMessage = MessageDb.loadChatMessage(MessageActivity.this.f48031f.mo25984d(), -1L, 20);
                        if (loadChatMessage.getMessageCount() < 20 && loadChatMessage.getList().size() > 0 && StoredTopic.isAllDataLoaded(d)) {
                            StoredMessage storedMessage2 = new StoredMessage();
                            storedMessage2.msgType = -100;
                            storedMessage2.f3987ts = loadChatMessage.getList().get(loadChatMessage.getList().size() - 1).f3987ts;
                            loadChatMessage.getList().add(storedMessage2);
                        }
                        for (int i = 0; i < loadChatMessage.getList().size(); i++) {
                            StoredMessage storedMessage3 = loadChatMessage.getList().get(i);
                            MessageActivity.this.m25675a(d, storedMessage3);
                            MessageActivity.this.m25670b(d, storedMessage3);
                        }
                        MessageActivity.this.f48041q.addToEnd(loadChatMessage.getList());
                        MessageActivity.this.f48040p.getMessageListView().scrollToPosition(0);
                        return;
                    }
                    StoredMessageContainer loadChatMessageByMessage = MessageDb.loadChatMessageByMessage(d, storedMessage);
                    if (loadChatMessageByMessage.getMessageCount() < 20 && loadChatMessageByMessage.getList().size() > 0 && StoredTopic.isAllDataLoaded(d)) {
                        StoredMessage storedMessage4 = new StoredMessage();
                        storedMessage4.msgType = -100;
                        storedMessage4.f3987ts = loadChatMessageByMessage.getList().get(loadChatMessageByMessage.getList().size() - 1).f3987ts;
                        loadChatMessageByMessage.getList().add(storedMessage4);
                    }
                    for (int i2 = 0; i2 < loadChatMessageByMessage.getList().size(); i2++) {
                        StoredMessage storedMessage5 = loadChatMessageByMessage.getList().get(i2);
                        MessageActivity.this.m25675a(d, storedMessage5);
                        MessageActivity.this.m25670b(d, storedMessage5);
                    }
                    MessageActivity.this.f48041q.addToEnd(loadChatMessageByMessage.getList());
                    MessageActivity.this.m25659i();
                }
            }
        });
    }

    /* renamed from: i */
    public void m25659i() {
        List messageList = this.f48041q.getMessageList();
        for (int i = 0; i < messageList.size(); i++) {
            if (((StoredMessage) messageList.get(i)).f3951id == this.f48031f.mo25985c()) {
                this.f48041q.notifyDataSetChanged();
                this.f48040p.getMessageListView().scrollToPosition(i);
                return;
            }
        }
    }

    /* renamed from: j */
    public void m25658j() {
        String str;
        VCard.Photo photo;
        Topic d = this.f48031f.mo25984d();
        if (d != null && d.isGrpType()) {
            int i = 0;
            for (StoredMessage storedMessage : this.f48041q.getMessageList()) {
                if (storedMessage.msgType == 0 && !storedMessage.isMine()) {
                    VxCard vxCard = (VxCard) d.getSubscription(storedMessage.from).pub;
                    String str2 = "";
                    if (vxCard == null || (str = vxCard.f3996fn) == null) {
                        str = str2;
                    }
                    String str3 = (vxCard == null || (photo = vxCard.photo) == null) ? str2 : photo.url;
                    if (vxCard != null) {
                        str2 = vxCard.appuid;
                    }
                    if (JCCoreHttpInterface.isNull(str3)) {
                        str3 = JCCoreInterface.getInstance().getJcCoreUserData().getDefaultLogo();
                    }
                    storedMessage.setUserInfo(new DefaultUser(str2, str, str3));
                    i++;
                }
            }
            if (i > 0) {
                this.f48041q.notifyDataSetChanged();
            }
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: k */
    public void mo25574k() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.15
            @Override // java.lang.Runnable
            public void run() {
                C13991c.m25459b(MessageActivity.this, new DialogInterface.OnClickListener() { // from class: com.toad.jcchat.view.MessageActivity.15.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        MessageActivity.this.finish();
                    }
                });
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13956k
    /* renamed from: l */
    public void mo25573l() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.MessageActivity.16
            @Override // java.lang.Runnable
            public void run() {
                C13991c.m25456c(MessageActivity.this, new DialogInterface.OnClickListener() { // from class: com.toad.jcchat.view.MessageActivity.16.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        MessageActivity.this.finish();
                    }
                });
            }
        });
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
        if (r0 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ce, code lost:
        if (r5 != null) goto L40;
     */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(final int r8, int r9, android.content.Intent r10) {
        /*
            r7 = this;
            r0 = -1
            if (r9 != r0) goto Ldc
            r0 = 101(0x65, float:1.42E-43)
            java.lang.String r1 = "issource"
            java.lang.String r2 = "操作失败，网络或服务器异常"
            r3 = 0
            r4 = 0
            if (r8 == r0) goto L6c
            r0 = 103(0x67, float:1.44E-43)
            if (r8 == r0) goto L1c
            r0 = 201(0xc9, float:2.82E-43)
            if (r8 == r0) goto L17
            goto Ldc
        L17:
            r7.mo25576g()
            goto Ldc
        L1c:
            boolean r0 = co.tinode.tinodesdk.basic.network.NetUtil.isNetConnect()
            if (r0 != 0) goto L26
            co.tinode.tinodesdk.JCCoreApplication.showJcToast(r2)
            return
        L26:
            if (r10 != 0) goto L2a
            r0 = 0
            goto L2e
        L2a:
            boolean r0 = r10.getBooleanExtra(r1, r4)
        L2e:
            jc.photopicker.util.BGAPhotoHelper r1 = r7.f48039o
            java.lang.String r1 = r1.getCameraFilePath()
            if (r0 == 0) goto L55
            com.toad.jcchat.widgets.input.ChatViewChat r0 = r7.f48040p
            com.toad.jcchat.widgets.input.ChatInputViewChat r0 = r0.getChatInputView()
            co.tinode.tinodesdk.db.StoredMessage r0 = r0.getReplyMessage()
            com.toad.jcchat.view.MessageActivity$19 r2 = new com.toad.jcchat.view.MessageActivity$19
            r2.<init>()
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r2.execute(r0)
        L4a:
            com.toad.jcchat.widgets.input.ChatViewChat r0 = r7.f48040p
            com.toad.jcchat.widgets.input.ChatInputViewChat r0 = r0.getChatInputView()
            r0.setReplyMessage(r3)
            goto Ldc
        L55:
            com.toad.jcchat.widgets.input.ChatViewChat r0 = r7.f48040p
            com.toad.jcchat.widgets.input.ChatInputViewChat r0 = r0.getChatInputView()
            co.tinode.tinodesdk.db.StoredMessage r0 = r0.getReplyMessage()
            com.toad.jcchat.view.MessageActivity$20 r2 = new com.toad.jcchat.view.MessageActivity$20
            r2.<init>()
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r2.execute(r1)
            if (r0 == 0) goto Ldc
            goto L4a
        L6c:
            boolean r0 = co.tinode.tinodesdk.basic.network.NetUtil.isNetConnect()
            if (r0 != 0) goto L76
            co.tinode.tinodesdk.JCCoreApplication.showJcToast(r2)
            return
        L76:
            if (r10 != 0) goto L7a
            r0 = 0
            goto L7e
        L7a:
            boolean r0 = r10.getBooleanExtra(r1, r4)
        L7e:
            java.util.ArrayList r1 = p477jc.photopicker.activity.BGAPhotoPickerActivity.getSelectedPhotos(r10)
            int r2 = r1.size()
            r5 = 1
            if (r2 >= r5) goto L8a
            return
        L8a:
            java.util.Iterator r1 = r1.iterator()
        L8e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Ldc
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            if (r0 == 0) goto Lba
            com.toad.jcchat.widgets.input.ChatViewChat r5 = r7.f48040p
            com.toad.jcchat.widgets.input.ChatInputViewChat r5 = r5.getChatInputView()
            co.tinode.tinodesdk.db.StoredMessage r5 = r5.getReplyMessage()
            com.toad.jcchat.view.MessageActivity$17 r6 = new com.toad.jcchat.view.MessageActivity$17
            r6.<init>()
            java.lang.Object[] r2 = new java.lang.Object[r4]
            r6.execute(r2)
        Lb0:
            com.toad.jcchat.widgets.input.ChatViewChat r2 = r7.f48040p
            com.toad.jcchat.widgets.input.ChatInputViewChat r2 = r2.getChatInputView()
            r2.setReplyMessage(r3)
            goto Ld1
        Lba:
            com.toad.jcchat.widgets.input.ChatViewChat r5 = r7.f48040p
            com.toad.jcchat.widgets.input.ChatInputViewChat r5 = r5.getChatInputView()
            co.tinode.tinodesdk.db.StoredMessage r5 = r5.getReplyMessage()
            com.toad.jcchat.view.MessageActivity$18 r6 = new com.toad.jcchat.view.MessageActivity$18
            r6.<init>()
            java.lang.Object[] r2 = new java.lang.Object[r4]
            r6.execute(r2)
            if (r5 == 0) goto Ld1
            goto Lb0
        Ld1:
            r5 = 200(0xc8, double:9.9E-322)
            java.lang.Thread.sleep(r5)     // Catch: java.lang.InterruptedException -> Ld7
            goto L8e
        Ld7:
            r2 = move-exception
            r2.printStackTrace()
            goto L8e
        Ldc:
            super.onActivityResult(r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.view.MessageActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        this.f48033h = (ClipboardManager) getSystemService("clipboard");
        setContentView(C13465R.C13469layout.jcchat_activity_message);
        ImageButton imageButton = (ImageButton) findViewById(C13465R.C13468id.ib_down);
        this.f48034i = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.MessageActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MessageActivity.this.m25651s();
            }
        });
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f48028c = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("消息");
        f48025a = this;
        JCCoreInterface.getInstance().cleanNotification();
        this.f48042r = (InputMethodManager) getSystemService("input_method");
        this.f48043s = getWindow();
        m25657m();
        this.f48040p = (ChatViewChat) findViewById(C13465R.C13468id.chat_view);
        this.f48030e = (ChatInputViewChat) findViewById(C13465R.C13468id.chat_input);
        this.f48032g = (ImageView) findViewById(C13465R.C13468id.iv_online_status);
        this.f48040p.m25387a();
        m25654p();
        this.f48044t = new C13870a();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        registerReceiver(this.f48044t, intentFilter);
        this.f48040p.setOnTouchListener(this);
        this.f48040p.setMenuClickListener(new OnMenuClickListener() { // from class: com.toad.jcchat.view.MessageActivity.12
            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public void onSendFiles(List<FileItem> list) {
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean onSendTextMessage(CharSequence charSequence) {
                if (charSequence.length() == 0) {
                    MessageActivity.this.m25678a(1, new HashMap());
                    return false;
                }
                String trim = charSequence.toString().trim();
                if (JCCoreHttpInterface.isNull(trim)) {
                    JCCoreApplication.showJcToast("消息内容不能为空！");
                    return false;
                } else if (!NetUtil.isNetConnect()) {
                    JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                    return false;
                } else {
                    StoredMessage replyMessage = MessageActivity.this.f48040p.getChatInputView().getReplyMessage();
                    if (replyMessage != null) {
                        MessageActivity.this.f48031f.mo25996a(replyMessage, trim);
                        MessageActivity.this.f48040p.getChatInputView().setReplyMessage(null);
                    } else {
                        MessageActivity.this.f48031f.mo25995a(trim);
                    }
                    return true;
                }
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToCameraMode() {
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToEmojiMode() {
                MessageActivity.this.m25652r();
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToGalleryMode() {
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToMicrophoneMode() {
                return true;
            }
        });
        this.f48040p.getChatInputView().getInputView().setOnTouchListener(new View.OnTouchListener() { // from class: com.toad.jcchat.view.MessageActivity.21
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                MessageActivity.this.m25651s();
                MessageActivity.this.f48031f.mo25999a(-1L);
                return false;
            }
        });
        this.f48040p.getSelectAlbumBtn().setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.MessageActivity.25
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Toast.makeText(MessageActivity.this, "OnClick select album button", 0).show();
            }
        });
        this.f48030e.setShowBottomMenu(Boolean.FALSE);
        this.f48030e.m25410n();
        SoftKeyBoardListener.setListener(this, new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() { // from class: com.toad.jcchat.view.MessageActivity.26
            @Override // p477jc.imui.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardHide(int i) {
                ChatInputViewChat chatInputView = MessageActivity.this.f48040p.getChatInputView();
                if (chatInputView.getMenuState() == 0) {
                    chatInputView.m25436c();
                }
                MessageActivity.this.f48040p.setMsgListHeight(true);
            }

            @Override // p477jc.imui.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardShow(int i) {
                if (MessageActivity.this.f48038n == 0) {
                    MessageActivity.this.f48038n = i;
                    MessageActivity messageActivity = MessageActivity.this;
                    messageActivity.f48031f.mo25989b(messageActivity.f48038n);
                    MessageActivity.this.f48040p.getChatInputView().setMenuContainerHeight(MessageActivity.this.f48038n);
                }
                if (MessageActivity.this.f48031f.mo25985c() == -1) {
                    MessageActivity.this.m25652r();
                }
            }
        });
        Topic d = C13472a.m26100a().m26056d();
        if (d == null) {
            finish();
        }
        m25676a(d, getIntent().getLongExtra("jumpmsgid", -1L));
        this.f48040p.m25386a(ChatInputViewChat.ChatInputModel.MODELA);
        this.f48040p.getChatInputView().setLock(false);
        this.f48035j = (MarqueeTextView) findViewById(C13465R.C13468id.tv_warnMessage);
        if (!JCCoreHttpInterface.isNull(JCCoreInterface.getInstance().getJcCoreUserData().getTips())) {
            this.f48035j.setText(JCCoreInterface.getInstance().getJcCoreUserData().getTips());
            this.f48035j.m25547a();
            this.f48035j.setVisibility(0);
        } else {
            this.f48035j.setVisibility(8);
        }
        TextView textView = (TextView) findViewById(C13465R.C13468id.tv_report);
        this.f48036k = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.MessageActivity.27
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C13991c.m25463a(MessageActivity.this, new C13991c.AbstractC13994a() { // from class: com.toad.jcchat.view.MessageActivity.27.1
                    @Override // com.toad.jcchat.widgets.C13991c.AbstractC13994a
                    /* renamed from: a */
                    public void mo25453a(AlertDialog alertDialog, String str) {
                        if (JCCoreHttpInterface.isNull(str)) {
                            JCCoreApplication.showJcToast("请填写您的举报理由");
                            return;
                        }
                        MessageActivity.this.showWaitDialog();
                        MessageActivity.this.f48031f.mo25986b(str);
                    }
                });
            }
        });
        if (d == null || d.isChatType()) {
            this.f48036k.setVisibility(0);
        } else {
            this.f48036k.setVisibility(8);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Topic d;
        MenuItem menuItem;
        getMenuInflater().inflate(C13465R.C13470menu.jcchat_menu_more, menu);
        MenuItem findItem = menu.findItem(C13465R.C13468id.action_more);
        this.f48029d = findItem;
        findItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jcchat.view.MessageActivity.8
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem2) {
                MessageActivity.this.m25663e();
                return false;
            }
        });
        AbstractC13506ad adVar = this.f48031f;
        boolean z = false;
        if (adVar == null || (d = adVar.mo25984d()) == null) {
            return false;
        }
        if (!d.isChatSystemType() && !d.isChatWorldType() && d.isGrpType()) {
            menuItem = this.f48029d;
            z = true;
        } else {
            menuItem = this.f48029d;
        }
        menuItem.setVisible(z);
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AbstractC13506ad adVar = this.f48031f;
        if (adVar != null) {
            adVar.mo25981g();
        }
        super.onDestroy();
        C13870a aVar = this.f48044t;
        if (aVar != null) {
            unregisterReceiver(aVar);
        }
        SensorManager sensorManager = this.f48045u;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.OnMsgLongClickListener
    public void onMessageLongClick(View view, IMessage iMessage) {
        Topic d = this.f48031f.mo25984d();
        if (d != null && !d.isChatSystemType()) {
            final StoredMessage storedMessage = (StoredMessage) iMessage;
            final ArrayList arrayList = new ArrayList();
            if (!d.isChatWorldType() || d.isChatSystemType()) {
                arrayList.add("回复");
            }
            if (SpanFormatter.isText(storedMessage)) {
                arrayList.add("复制");
            }
            if (arrayList.size() >= 1) {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                PopupList popupList = new PopupList(view.getContext());
                int[] iArr2 = new int[2];
                this.f48040p.getPtrLayout().getLocationOnScreen(iArr2);
                popupList.setHeaderHeight(iArr2[1] + 240);
                popupList.showPopupListWindow(view, 0, iArr[0] + (view.getWidth() / 4), iArr[1], arrayList, new PopupList.PopupListListener() { // from class: com.toad.jcchat.view.MessageActivity.22
                    @Override // co.tinode.tinodesdk.basic.PopupList.PopupListListener
                    public void onPopupListClick(View view2, int i, int i2) {
                        if (((String) arrayList.get(i2)).equals("回复")) {
                            MessageActivity.this.f48040p.getChatInputView().setReplyMessage(storedMessage);
                        } else if (((String) arrayList.get(i2)).equals("复制")) {
                            StoredMessage storedMessage2 = storedMessage;
                            int i3 = storedMessage2.msgType;
                            if (i3 == 50) {
                                ClipboardManager clipboardManager = MessageActivity.this.f48033h;
                                clipboardManager.setText(storedMessage2.getJsonString("title") + AbstractC19894d.f60851a + ("" + storedMessage.getJsonString(C16398a.f51310e)));
                            } else if (i3 == 0) {
                                new AsyncTask<Object, Object, Object>() { // from class: com.toad.jcchat.view.MessageActivity.22.1

                                    /* renamed from: a */
                                    Map<String, Object> f48079a = null;

                                    @Override // android.os.AsyncTask
                                    protected Object doInBackground(Object[] objArr) {
                                        this.f48079a = SpanFormatter.parseReply(storedMessage);
                                        return null;
                                    }

                                    @Override // android.os.AsyncTask
                                    protected void onPostExecute(Object obj) {
                                        if (this.f48079a != null) {
                                            String str = "" + this.f48079a.get("text");
                                            if (!JCCoreHttpInterface.isNull(str)) {
                                                MessageActivity.this.f48033h.setText(str);
                                            }
                                            super.onPostExecute(obj);
                                        }
                                    }
                                }.execute(new Object[0]);
                            } else {
                                MessageActivity.this.f48033h.setText("");
                            }
                            JCCoreApplication.showJcToast("复制成功");
                        }
                    }

                    @Override // co.tinode.tinodesdk.basic.PopupList.PopupListListener
                    public boolean showPopupList(View view2, View view3, int i) {
                        return true;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        boolean z;
        MenuItem menuItem;
        Topic d = C13472a.m26100a().m26056d();
        if (d == null) {
            finish();
        }
        AbstractC13506ad adVar = this.f48031f;
        if (adVar != null) {
            adVar.mo25981g();
        }
        if (d != null) {
            if (!d.isChatSystemType() && !d.isChatWorldType() && d.isGrpType()) {
                menuItem = this.f48029d;
                z = true;
            } else {
                menuItem = this.f48029d;
                z = false;
            }
            menuItem.setVisible(z);
        }
        this.f48041q.clear();
        m25676a(d, -1L);
        super.onNewIntent(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f48031f.mo25982f();
        super.onPause();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 103) {
            if (iArr.length > 0 && iArr[0] == 0) {
                BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
                this.f48039o = bGAPhotoHelper;
                try {
                    startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(this), i);
                    return;
                } catch (Exception unused) {
                    BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
                    return;
                }
            }
        } else if (i != 101) {
            return;
        } else {
            if (iArr.length > 0 && iArr[0] == 0) {
                startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(this.f48037m).selectedPhotos(null).pauseOnScroll(false).build(), i);
                return;
            }
        }
        JCCoreApplication.showJcToast("权限被拒绝");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        m25658j();
        this.f48031f.mo25983e();
        super.onResume();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        try {
            if (!audioManager.isBluetoothA2dpOn() && !audioManager.isWiredHeadsetOn()) {
                if (this.f48041q.getMediaPlayer().isPlaying()) {
                    if (sensorEvent.values[0] >= this.f48046v.getMaximumRange()) {
                        this.f48041q.setAudioPlayByEarPhone(0);
                        m25656n();
                    } else {
                        this.f48041q.setAudioPlayByEarPhone(2);
                        ViewHolderController.getInstance().replayVoice();
                        m25655o();
                    }
                } else if (this.f48048x != null && this.f48048x.isHeld()) {
                    this.f48048x.release();
                    this.f48048x = null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f48040p.setMsgListHeight(true);
            ChatInputViewChat chatInputView = this.f48040p.getChatInputView();
            if (chatInputView.getMenuState() == 0) {
                chatInputView.m25436c();
            }
            try {
                View currentFocus = getCurrentFocus();
                if (!(this.f48042r == null || currentFocus == null)) {
                    this.f48042r.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                    this.f48043s.setSoftInputMode(16);
                    view.clearFocus();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f48031f.mo25999a(-1L);
        } else if (action == 1) {
            view.performClick();
        }
        return false;
    }
}
