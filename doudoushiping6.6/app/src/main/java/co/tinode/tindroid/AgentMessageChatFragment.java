package co.tinode.tindroid;

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import co.tinode.tindroid.MessageAgentActivity;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultAutoTxtFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultBuDanViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultEventChatViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultHideViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultMetaViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultNoPassViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultOrderCloseViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultOrderStateChangeViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultPayWayFastViewHolderViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultPayWayListFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultPayWayTipsViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRechargeSuccessFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRechargeSuccessViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvIReplyImageFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvIReplyImageSourceFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvIReplyTextFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvImageFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvImageSourceFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvTxtFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendImageFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendImageSourceFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendReplyImageFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendReplyImageSourceFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendReplyTextFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendTxtFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSuccessSmallViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSuccessViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultUploadPluginFastViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultWelcomeViewHolder;
import co.tinode.tindroid.presenter.MessageAgentPresenterImpl;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tindroid.widgets.input.ChatInputViewAgent;
import co.tinode.tindroid.widgets.input.ChatViewAgent;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.PopupList;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.StoredTopic;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p477jc.chatinput.listener.OnClickEditTextListener;
import p477jc.chatinput.listener.OnMenuClickListener;
import p477jc.chatinput.model.FileItem;
import p477jc.glide.Glide;
import p477jc.glide.RequestBuilder;
import p477jc.glide.RequestManager;
import p477jc.glide.load.model.GlideUrl;
import p477jc.glide.request.RequestOptions;
import p477jc.glide.request.target.SimpleTarget;
import p477jc.glide.request.transition.Transition;
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.CustomMsgConfig;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.messages.ViewHolderController;
import p477jc.imui.messages.ptr.PtrHandler;
import p477jc.imui.messages.ptr.PullToRefreshLayout;
import p477jc.mall.p487e.AbstractC18986c;

/* loaded from: classes2.dex */
public class AgentMessageChatFragment extends Fragment implements SensorEventListener, View.OnTouchListener, MsgListAdapter.OnMsgLongClickListener {

    /* renamed from: o */
    public static final String f3506o = "co.tinode.tindroid.AgentMessageChatFragment";

    /* renamed from: a */
    public MsgListAdapter f3507a;

    /* renamed from: b */
    public ChatViewAgent f3508b;

    /* renamed from: c */
    public InputMethodManager f3509c;

    /* renamed from: d */
    public PowerManager.WakeLock f3510d;

    /* renamed from: e */
    public Sensor f3511e;

    /* renamed from: f */
    public PowerManager f3512f;

    /* renamed from: g */
    public SensorManager f3513g;

    /* renamed from: h */
    public ClipboardManager f3514h;

    /* renamed from: i */
    public LinearLayout f3515i;

    /* renamed from: j */
    public SimplePaddingDecoration f3516j;

    /* renamed from: k */
    public ImageButton f3517k;

    /* renamed from: l */
    public int f3518l = 0;

    /* renamed from: m */
    public View.OnClickListener f3519m = new View.OnClickListener() { // from class: co.tinode.tindroid.AgentMessageChatFragment.9
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC18986c cVar;
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                return;
            }
            MessageAgentActivity messageAgentActivity = (MessageAgentActivity) AgentMessageChatFragment.this.getActivity();
            if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && (cVar = messageAgentActivity.f3724d) != null) {
                ((MessageAgentPresenterImpl) cVar).m68506a("我充好了");
            }
        }
    };

    /* renamed from: n */
    public DialogUtil.PaywayListListener f3520n = new DialogUtil.PaywayListListener() { // from class: co.tinode.tindroid.AgentMessageChatFragment.10
        @Override // co.tinode.tindroid.widgets.DialogUtil.PaywayListListener
        public void onSelectListener(String str) {
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                return;
            }
            MessageAgentActivity messageAgentActivity = (MessageAgentActivity) AgentMessageChatFragment.this.getActivity();
            if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && messageAgentActivity.f3724d != null) {
                messageAgentActivity.m68543a(str);
            }
        }
    };

    /* loaded from: classes2.dex */
    public class SimplePaddingDecoration extends RecyclerView.ItemDecoration {
        public int dividerHeightBottom;
        public int dividerHeightTop;
        public boolean isBottomPadding = true;

        public SimplePaddingDecoration(Context context) {
            this.dividerHeightTop = 140;
            this.dividerHeightBottom = 120;
            this.dividerHeightTop = (int) JCUtil.dp2px(context, 44.0f);
            this.dividerHeightBottom = (int) JCUtil.dp2px(context, 42.0f);
        }

        @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            if (!this.isBottomPadding || recyclerView.getChildAdapterPosition(view) != 0) {
                rect.top = 0;
                rect.bottom = 0;
                return;
            }
            rect.bottom = this.dividerHeightBottom;
            rect.top = 0;
        }

        public void setBottomPadding(boolean z) {
            this.isBottomPadding = z;
        }
    }

    /* renamed from: a */
    public static void m68606a(AgentMessageChatFragment agentMessageChatFragment) {
        agentMessageChatFragment.f3508b.setMsgListHeight(false);
        agentMessageChatFragment.f3508b.getMessageListView().scrollToPosition(0);
    }

    /* renamed from: a */
    public void m68607a(View view) {
        ChatViewAgent chatViewAgent = this.f3508b;
        if (chatViewAgent != null) {
            ChatInputViewAgent chatInputView = chatViewAgent.getChatInputView();
            if (chatInputView.getMenuState() == 0) {
                chatInputView.dismissMenuLayout();
            }
            this.f3508b.setMsgListHeight(true);
            try {
                View currentFocus = getActivity().getCurrentFocus();
                if (this.f3509c != null && currentFocus != null) {
                    this.f3509c.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                    if (view != null) {
                        view.clearFocus();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m68605a(co.tinode.tinodesdk.p041db.StoredMessage r9) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.AgentMessageChatFragment.m68605a(co.tinode.tinodesdk.db.StoredMessage):void");
    }

    /* renamed from: b */
    public void m68604b() {
        MessageAgentActivity messageAgentActivity = (MessageAgentActivity) getActivity();
        if (messageAgentActivity != null && !messageAgentActivity.isFinishing() && !messageAgentActivity.isDestroyed() && messageAgentActivity.f3724d != null) {
            if (JCCoreInterface.getInstance().getJcCoreUserData().getPaymentView() == 1) {
                this.f3508b.initModel(ChatInputViewAgent.ChatInputModel.MODELA);
                this.f3516j.setBottomPadding(false);
                this.f3515i.setVisibility(8);
            } else if (JCCoreInterface.getInstance().getJcCoreUserData().getPaymentView() == 2) {
                this.f3508b.initModel(ChatInputViewAgent.ChatInputModel.MODELB);
                this.f3516j.setBottomPadding(true);
                this.f3515i.setVisibility(0);
            }
            this.f3508b.getChatInputView().setLock(false);
            if (JCCoreInterface.getInstance().getJcCoreUserData().getPaymentView() == 1) {
                this.f3508b.getChatInputView().setHintText("请输入文字");
            } else if (JCCoreInterface.getInstance().getJcCoreUserData().getPaymentView() == 2) {
                this.f3508b.getChatInputView().setHintText("输入您想说的内容...");
                this.f3508b.getChatInputView().setPaywayList(((MessageAgentPresenterImpl) messageAgentActivity.f3724d).f3888e, this.f3519m, this.f3520n, this.f3515i);
            }
        }
    }

    /* renamed from: b */
    public void m68603b(StoredMessage storedMessage) {
        int i = storedMessage.msgType;
        int i2 = 13;
        if (i != 1) {
            if (i == 2) {
                i2 = 14;
            } else if (i == 103) {
                i2 = 15;
            } else if (i == 4) {
                i2 = 16;
            } else if (i == 115) {
                i2 = 17;
            } else if (i == 106) {
                i2 = 18;
            } else if (i == 7) {
                MessageAgentActivity messageAgentActivity = (MessageAgentActivity) getActivity();
                i2 = (messageAgentActivity == null || messageAgentActivity.isDestroyed() || messageAgentActivity.f3724d == null) ? 19 : 29;
            } else if (i == 8) {
                i2 = 20;
            } else if (i == 109) {
                i2 = 21;
            } else if (i == 10) {
                i2 = 22;
            } else if (i == 11) {
                i2 = 23;
            } else if (i == 12) {
                i2 = 24;
            } else if (i == 13) {
                i2 = 40;
            } else if (i == 114) {
                i2 = 27;
            } else if (i == 0) {
                Drafty.DraftyType draftyType = SpanFormatter.getDraftyType(storedMessage);
                if (draftyType == Drafty.DraftyType.SENT_TEXT) {
                    i2 = 25;
                } else if (draftyType == Drafty.DraftyType.SENT_IMAGE) {
                    i2 = 36;
                } else if (draftyType == Drafty.DraftyType.SENT_IMAGE_SOURCE) {
                    i2 = 38;
                } else if (draftyType == Drafty.DraftyType.RECV_TEXT) {
                    i2 = 26;
                } else if (draftyType == Drafty.DraftyType.RECV_IMAGE) {
                    i2 = 37;
                } else if (draftyType == Drafty.DraftyType.RECV_IMAGE_SOURCE) {
                    i2 = 39;
                } else if (draftyType == Drafty.DraftyType.SENT_REPLY_TEXT) {
                    i2 = 30;
                } else if (draftyType == Drafty.DraftyType.SENT_REPLY_IMAGE) {
                    i2 = 31;
                } else if (draftyType == Drafty.DraftyType.SENT_REPLY_IMAGE_SOURCE) {
                    i2 = 32;
                } else if (draftyType == Drafty.DraftyType.RECV_REPLY_TEXT) {
                    i2 = 33;
                } else if (draftyType == Drafty.DraftyType.RECV_REPLY_IMAGE) {
                    i2 = 34;
                } else if (draftyType == Drafty.DraftyType.RECV_REPLY_IMAGE_SOURCE) {
                    i2 = 35;
                } else {
                    return;
                }
            } else if (i == -100) {
                storedMessage.setType(100);
                storedMessage.setText(JCUtil.getAutoTime(storedMessage.f3987ts));
                return;
            } else {
                i2 = 28;
            }
        }
        storedMessage.setType(i2);
    }

    /* renamed from: c */
    public void m68602c(final StoredMessage storedMessage) {
        AbstractC18986c cVar;
        MessageAgentActivity messageAgentActivity = (MessageAgentActivity) getActivity();
        if (storedMessage == null && messageAgentActivity == null && this.f3518l < 2) {
            Log.e("重新拉取", "" + this.f3518l);
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.AgentMessageChatFragment.8
                @Override // java.lang.Runnable
                public void run() {
                    AgentMessageChatFragment.this.m68602c(storedMessage);
                }
            }, (long) (this.f3518l * 500));
            this.f3518l = this.f3518l + 1;
        } else if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && (cVar = messageAgentActivity.f3724d) != null) {
            MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) cVar;
            if (messageAgentPresenterImpl.f3887d != null) {
                messageAgentPresenterImpl.f3893j = -1L;
                messageAgentPresenterImpl.f3895l = -1L;
                messageAgentPresenterImpl.f3894k = -1L;
                if (storedMessage == null) {
                    this.f3507a.clear();
                    List<StoredMessage> loadAllOrderMessage = MessageDb.loadAllOrderMessage(((MessageAgentPresenterImpl) messageAgentActivity.f3724d).f3887d);
                    if ((loadAllOrderMessage.size() < 20 && loadAllOrderMessage.size() > 0) || (loadAllOrderMessage.size() > 0 && StoredTopic.isAllDataLoaded(((MessageAgentPresenterImpl) messageAgentActivity.f3724d).f3887d))) {
                        StoredMessage storedMessage2 = new StoredMessage();
                        storedMessage2.msgType = -100;
                        storedMessage2.f3987ts = loadAllOrderMessage.get(loadAllOrderMessage.size() - 1).f3987ts;
                        loadAllOrderMessage.add(storedMessage2);
                    }
                    for (StoredMessage storedMessage3 : loadAllOrderMessage) {
                        m68603b(storedMessage3);
                    }
                    this.f3507a.addToEnd(loadAllOrderMessage);
                    m68608a();
                    m68608a();
                    this.f3507a.getLayoutManager().scrollToPosition(0);
                    int size = loadAllOrderMessage.size();
                    if (size > 0 && size < 20) {
                        ((MessageAgentPresenterImpl) messageAgentActivity.f3724d).m68504b();
                        return;
                    }
                    return;
                }
                m68605a(storedMessage);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f3514h = (ClipboardManager) getContext().getSystemService("clipboard");
        this.f3509c = (InputMethodManager) getActivity().getSystemService("input_method");
        try {
            PowerManager powerManager = (PowerManager) getActivity().getSystemService("power");
            this.f3512f = powerManager;
            this.f3510d = powerManager.newWakeLock(32, f3506o);
            SensorManager sensorManager = (SensorManager) getActivity().getSystemService(C16041ao.f49848aa);
            this.f3513g = sensorManager;
            Sensor defaultSensor = sensorManager.getDefaultSensor(8);
            this.f3511e = defaultSensor;
            this.f3513g.registerListener(this, defaultSensor, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C1528R.C1532layout.ui_agentmessagelist, viewGroup, false);
        ImageButton imageButton = (ImageButton) inflate.findViewById(C1528R.C1531id.ib_down);
        this.f3517k = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.AgentMessageChatFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AgentMessageChatFragment.m68606a(AgentMessageChatFragment.this);
            }
        });
        this.f3515i = (LinearLayout) inflate.findViewById(C1528R.C1531id.layout_scroll_layout);
        ChatViewAgent chatViewAgent = (ChatViewAgent) inflate.findViewById(C1528R.C1531id.chat_view);
        this.f3508b = chatViewAgent;
        chatViewAgent.initModule();
        this.f3508b.getChatInputView().setViewType(2);
        MsgListAdapter.HoldersConfig holdersConfig = new MsgListAdapter.HoldersConfig();
        float f = getResources().getDisplayMetrics().density;
        MsgListAdapter msgListAdapter = new MsgListAdapter("0", holdersConfig, new ImageLoader() { // from class: co.tinode.tindroid.AgentMessageChatFragment.2
            @Override // p477jc.imui.commons.ImageLoader
            public void loadAvatarImage(ImageView imageView, String str) {
                if (str.contains("R.drawable")) {
                    imageView.setImageResource(Integer.valueOf(AgentMessageChatFragment.this.getResources().getIdentifier(str.replace("R.drawable.", ""), "drawable", AgentMessageChatFragment.this.getContext().getPackageName())).intValue());
                    return;
                }
                RequestManager with = Glide.with(AgentMessageChatFragment.this.getContext());
                if (JCCoreHttpInterface.isNull(str)) {
                    str = JCCoreInterface.getInstance().getJcCoreUserData().getDefaultAgentLogo();
                }
                with.load(str).apply(new RequestOptions().placeholder(C1528R.C1530drawable.ui_photo_left)).into(imageView);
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
                        float dp2px = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 256.0f);
                        float dp2px2 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 228.0f);
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        layoutParams.width = (int) dp2px;
                        layoutParams.height = (int) dp2px2;
                        imageView.setLayoutParams(layoutParams);
                        bitmapDrawable = new BitmapDrawable(AgentMessageChatFragment.this.getContext().getResources(), decodeByteArray);
                    } else {
                        if (i == 2) {
                            apply = Glide.with(AgentMessageChatFragment.this.getContext()).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageChatFragment.2.1
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px3 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 256.0f);
                                    float dp2px4 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 228.0f);
                                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                    layoutParams2.width = (int) dp2px3;
                                    layoutParams2.height = (int) dp2px4;
                                    imageView.setLayoutParams(layoutParams2);
                                    String str2 = AgentMessageChatFragment.f3506o;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams2.width + " imageview height:" + layoutParams2.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px3 / ((float) width), dp2px4 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }

                                @Override // p477jc.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                }
                            };
                        } else if (i == 3) {
                            apply = Glide.with(AgentMessageChatFragment.this.getContext()).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageChatFragment.2.2
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px3 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 256.0f);
                                    float dp2px4 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 228.0f);
                                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                    layoutParams2.width = (int) dp2px3;
                                    layoutParams2.height = (int) dp2px4;
                                    imageView.setLayoutParams(layoutParams2);
                                    String str2 = AgentMessageChatFragment.f3506o;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams2.width + " imageview height:" + layoutParams2.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px3 / ((float) width), dp2px4 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }

                                @Override // p477jc.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                }
                            };
                        } else if (i == 4) {
                            byte[] decode2 = Base64.decode(str, 0);
                            bitmapDrawable = new BitmapDrawable(AgentMessageChatFragment.this.getContext().getResources(), BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
                        } else if (i == 5) {
                            byte[] decode3 = Base64.decode(str, 0);
                            Bitmap decodeByteArray2 = BitmapFactory.decodeByteArray(decode3, 0, decode3.length);
                            float dp2px3 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 256.0f);
                            float dp2px4 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 228.0f);
                            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                            layoutParams2.width = (int) dp2px3;
                            layoutParams2.height = (int) dp2px4;
                            imageView.setLayoutParams(layoutParams2);
                            bitmapDrawable = new BitmapDrawable(AgentMessageChatFragment.this.getContext().getResources(), decodeByteArray2);
                        } else if (i == 6) {
                            apply = Glide.with(AgentMessageChatFragment.this.getContext()).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageChatFragment.2.3
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 256.0f);
                                    float dp2px6 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = AgentMessageChatFragment.f3506o;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }

                                @Override // p477jc.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                }
                            };
                        } else if (i == 7) {
                            apply = Glide.with(AgentMessageChatFragment.this.getContext()).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageChatFragment.2.4
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 256.0f);
                                    float dp2px6 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = AgentMessageChatFragment.f3506o;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }

                                @Override // p477jc.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                }
                            };
                        } else if (i == 8 && str != null) {
                            if (str.startsWith("file")) {
                                Glide.with(AgentMessageChatFragment.this.getContext()).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found)).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageChatFragment.2.5
                                    public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                        int width = bitmap.getWidth();
                                        int height = bitmap.getHeight();
                                        float dp2px5 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 256.0f);
                                        float dp2px6 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 228.0f);
                                        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                        layoutParams3.width = (int) dp2px5;
                                        layoutParams3.height = (int) dp2px6;
                                        imageView.setLayoutParams(layoutParams3);
                                        String str2 = AgentMessageChatFragment.f3506o;
                                        Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                        Matrix matrix = new Matrix();
                                        matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                        imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                    }

                                    @Override // p477jc.glide.request.target.Target
                                    public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                        onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                    }
                                });
                                return;
                            }
                            apply = Glide.with(AgentMessageChatFragment.this.getContext()).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageChatFragment.2.6
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 256.0f);
                                    float dp2px6 = JCUtil.dp2px(AgentMessageChatFragment.this.getContext(), 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = AgentMessageChatFragment.f3506o;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }

                                @Override // p477jc.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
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
        this.f3507a = msgListAdapter;
        this.f3508b.setAdapter(msgListAdapter);
        this.f3508b.setOnTouchListener(this);
        this.f3508b.setMenuClickListener(new OnMenuClickListener() { // from class: co.tinode.tindroid.AgentMessageChatFragment.3
            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public void onSendFiles(List<FileItem> list) {
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean onSendTextMessage(CharSequence charSequence) {
                String str;
                if (charSequence.length() == 0) {
                    return false;
                }
                final String trim = charSequence.toString().trim();
                if (JCCoreHttpInterface.isNull(trim)) {
                    str = "消息内容不能为空！";
                } else if (!NetUtil.isNetConnect()) {
                    str = "操作失败，网络或服务器异常";
                } else {
                    MessageAgentActivity messageAgentActivity = (MessageAgentActivity) AgentMessageChatFragment.this.getActivity();
                    if (messageAgentActivity == null || messageAgentActivity.isDestroyed() || messageAgentActivity.isFinishing() || messageAgentActivity.f3724d == null) {
                        return false;
                    }
                    final StoredMessage replyMessage = AgentMessageChatFragment.this.f3508b.getChatInputView().getReplyMessage();
                    if (replyMessage != null) {
                        final MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) messageAgentActivity.f3724d;
                        if (messageAgentPresenterImpl != null) {
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.7
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    final MessageAgentPresenterImpl messageAgentPresenterImpl2 = messageAgentPresenterImpl;
                                    StoredMessage storedMessage = replyMessage;
                                    String str2 = trim;
                                    if (messageAgentPresenterImpl2 != null) {
                                        Map<String, Object> parseReply = SpanFormatter.parseReply(storedMessage);
                                        SqlStore store = BaseDb.getInstance().getStore();
                                        if (store != null && store.isReady()) {
                                            final Drafty parseOrder = Drafty.parseOrder("", 1, str2);
                                            parseOrder.attachEnt(parseReply);
                                            final long msgDraft = store.msgDraft(messageAgentPresenterImpl2.f3887d, parseOrder);
                                            store.msgReady(messageAgentPresenterImpl2.f3887d, msgDraft, null);
                                            ((MessageAgentActivity) messageAgentPresenterImpl2.f3886c).m68546a(msgDraft);
                                            messageAgentPresenterImpl2.f3887d.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.6
                                                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                                    Map<String, Object> map;
                                                    MsgServerCtrl msgServerCtrl = serverMessage.ctrl;
                                                    if (!(msgServerCtrl == null || (map = msgServerCtrl.params) == null || !map.containsKey(TopicDb.COLUMN_NAME_SEQ))) {
                                                        Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                                                        if (obj instanceof Integer) {
                                                            messageAgentPresenterImpl2.f3887d.setContent(((Integer) obj).intValue(), parseOrder);
                                                            messageAgentPresenterImpl2.f3887d.setMsgTime(serverMessage.ctrl.f3985ts);
                                                        }
                                                    }
                                                    ((MessageAgentActivity) messageAgentPresenterImpl2.f3886c).m68540b(msgDraft);
                                                    return null;
                                                }
                                            });
                                        }
                                        return null;
                                    }
                                    throw null;
                                }
                            }.execute(new Object[0]);
                            AgentMessageChatFragment.this.f3508b.getChatInputView().setReplyMessage(null);
                            return true;
                        }
                        throw null;
                    }
                    ((MessageAgentPresenterImpl) messageAgentActivity.f3724d).m68506a(trim);
                    return true;
                }
                JCCoreApplication.showJcToast(str);
                return false;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToCameraMode() {
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToEmojiMode() {
                AgentMessageChatFragment.m68606a(AgentMessageChatFragment.this);
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToGalleryMode() {
                AgentMessageChatFragment.this.f3508b.getChatInputView().getSelectPhotoView().updateData();
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToMicrophoneMode() {
                return true;
            }
        });
        this.f3508b.getChatInputView().setOnClickEditTextListener(new OnClickEditTextListener() { // from class: co.tinode.tindroid.AgentMessageChatFragment.4
            @Override // p477jc.chatinput.listener.OnClickEditTextListener
            public void onTouchEditText() {
                AgentMessageChatFragment.m68606a(AgentMessageChatFragment.this);
            }
        });
        this.f3508b.getChatInputView().getInputView().setOnTouchListener(new View.OnTouchListener() { // from class: co.tinode.tindroid.AgentMessageChatFragment.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                AgentMessageChatFragment.m68606a(AgentMessageChatFragment.this);
                return false;
            }
        });
        this.f3507a.setMsgLongClickListener(this);
        this.f3508b.getPtrLayout().setPtrHandler(new PtrHandler() { // from class: co.tinode.tindroid.AgentMessageChatFragment.6
            @Override // p477jc.imui.messages.ptr.PtrHandler
            public void onRefreshBegin(PullToRefreshLayout pullToRefreshLayout) {
                AbstractC18986c cVar;
                AgentMessageChatFragment.this.f3508b.getPtrLayout().refreshComplete();
                MessageAgentActivity messageAgentActivity = (MessageAgentActivity) AgentMessageChatFragment.this.getActivity();
                if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && (cVar = messageAgentActivity.f3724d) != null) {
                    ((MessageAgentPresenterImpl) cVar).m68504b();
                }
            }
        });
        this.f3507a.addCustomMsgType(13, new CustomMsgConfig(13, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultOrderStateChangeViewHolder.class));
        this.f3507a.addCustomMsgType(14, new CustomMsgConfig(14, C1528R.C1532layout.ui_message_left_welcome, true, ViewHoldUtil$DefaultWelcomeViewHolder.class));
        this.f3507a.addCustomMsgType(15, new CustomMsgConfig(15, C1528R.C1532layout.ui_message_left_paytype, true, ViewHoldUtil$DefaultPayWayListFastViewHolder.class));
        this.f3507a.addCustomMsgType(16, new CustomMsgConfig(16, C1528R.C1532layout.ui_message_hide, true, ViewHoldUtil$DefaultHideViewHolder.class));
        this.f3507a.addCustomMsgType(17, new CustomMsgConfig(17, C1528R.C1532layout.ui_message_left_paytype_select, true, ViewHoldUtil$DefaultPayWayFastViewHolderViewHolder.class));
        this.f3507a.addCustomMsgType(18, new CustomMsgConfig(18, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultPayWayTipsViewHolder.class));
        this.f3507a.addCustomMsgType(19, new CustomMsgConfig(19, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultOrderCloseViewHolder.class));
        this.f3507a.addCustomMsgType(20, new CustomMsgConfig(20, C1528R.C1532layout.ui_message_left_upload, true, ViewHoldUtil$DefaultUploadPluginFastViewHolder.class));
        this.f3507a.addCustomMsgType(21, new CustomMsgConfig(21, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultSuccessViewHolder.class));
        this.f3507a.addCustomMsgType(22, new CustomMsgConfig(22, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultNoPassViewHolder.class));
        this.f3507a.addCustomMsgType(23, new CustomMsgConfig(23, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultBuDanViewHolder.class));
        this.f3507a.addCustomMsgType(24, new CustomMsgConfig(24, C1528R.C1532layout.ui_message_left_single_text, true, ViewHoldUtil$DefaultAutoTxtFastViewHolder.class));
        this.f3507a.addCustomMsgType(25, new CustomMsgConfig(25, C1528R.C1532layout.ui_message_right_single_text, true, ViewHoldUtil$DefaultSendTxtFastViewHolder.class));
        this.f3507a.addCustomMsgType(26, new CustomMsgConfig(26, C1528R.C1532layout.ui_message_left_single_text, true, ViewHoldUtil$DefaultRecvTxtFastViewHolder.class));
        this.f3507a.addCustomMsgType(27, new CustomMsgConfig(27, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultRechargeSuccessFastViewHolder.class));
        this.f3507a.addCustomMsgType(28, new CustomMsgConfig(28, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultMetaViewHolder.class));
        this.f3507a.addCustomMsgType(29, new CustomMsgConfig(29, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultSuccessSmallViewHolder.class));
        this.f3507a.addCustomMsgType(30, new CustomMsgConfig(30, C1528R.C1532layout.ui_message_right_reply_text2text, true, ViewHoldUtil$DefaultSendReplyTextFastViewHolder.class));
        this.f3507a.addCustomMsgType(31, new CustomMsgConfig(31, C1528R.C1532layout.ui_message_right_reply_image2text, true, ViewHoldUtil$DefaultSendReplyImageFastViewHolder.class));
        this.f3507a.addCustomMsgType(32, new CustomMsgConfig(32, C1528R.C1532layout.ui_message_right_reply_image2text, true, ViewHoldUtil$DefaultSendReplyImageSourceFastViewHolder.class));
        this.f3507a.addCustomMsgType(33, new CustomMsgConfig(33, C1528R.C1532layout.ui_message_left_reply_text2text, true, ViewHoldUtil$DefaultRecvIReplyTextFastViewHolder.class));
        this.f3507a.addCustomMsgType(34, new CustomMsgConfig(34, C1528R.C1532layout.ui_message_left_single_reply_image2text, true, ViewHoldUtil$DefaultRecvIReplyImageFastViewHolder.class));
        this.f3507a.addCustomMsgType(35, new CustomMsgConfig(35, C1528R.C1532layout.ui_message_left_single_reply_image2text, true, ViewHoldUtil$DefaultRecvIReplyImageSourceFastViewHolder.class));
        this.f3507a.addCustomMsgType(36, new CustomMsgConfig(36, C1528R.C1532layout.ui_message_right_single_image, true, ViewHoldUtil$DefaultSendImageFastViewHolder.class));
        this.f3507a.addCustomMsgType(37, new CustomMsgConfig(37, C1528R.C1532layout.ui_message_left_single_image, true, ViewHoldUtil$DefaultRecvImageFastViewHolder.class));
        this.f3507a.addCustomMsgType(38, new CustomMsgConfig(38, C1528R.C1532layout.ui_message_right_single_image, true, ViewHoldUtil$DefaultSendImageSourceFastViewHolder.class));
        this.f3507a.addCustomMsgType(39, new CustomMsgConfig(39, C1528R.C1532layout.ui_message_left_single_image, true, ViewHoldUtil$DefaultRecvImageSourceFastViewHolder.class));
        this.f3507a.addCustomMsgType(40, new CustomMsgConfig(40, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultRechargeSuccessViewHolder.class));
        this.f3507a.addCustomMsgType(100, new CustomMsgConfig(100, C1528R.C1532layout.jccore_item_event_message, true, ViewHoldUtil$DefaultEventChatViewHolder.class));
        this.f3516j = new SimplePaddingDecoration(getContext());
        this.f3508b.getMessageListView().addItemDecoration(this.f3516j);
        this.f3508b.getMessageListView().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: co.tinode.tindroid.AgentMessageChatFragment.7
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int i3;
                ImageButton imageButton2;
                super.onScrolled(recyclerView, i, i2);
                if (((LinearLayoutManager) AgentMessageChatFragment.this.f3508b.getMessageListView().getLayoutManager()).findFirstCompletelyVisibleItemPosition() < 2) {
                    imageButton2 = AgentMessageChatFragment.this.f3517k;
                    i3 = 8;
                } else {
                    imageButton2 = AgentMessageChatFragment.this.f3517k;
                    i3 = 0;
                }
                imageButton2.setVisibility(i3);
            }
        });
        m68604b();
        return inflate;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m68607a((View) null);
        this.f3513g.unregisterListener(this);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.OnMsgLongClickListener
    public void onMessageLongClick(View view, IMessage iMessage) {
        final StoredMessage storedMessage = (StoredMessage) iMessage;
        ArrayList arrayList = new ArrayList();
        arrayList.add("回复");
        if (SpanFormatter.isText(storedMessage)) {
            arrayList.add("复制");
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        PopupList popupList = new PopupList(view.getContext());
        int[] iArr2 = new int[2];
        this.f3508b.getLocationOnScreen(iArr2);
        popupList.setHeaderHeight(iArr2[1] + 240);
        popupList.showPopupListWindow(view, 0, iArr[0] + (view.getWidth() / 4), iArr[1], arrayList, new PopupList.PopupListListener() { // from class: co.tinode.tindroid.AgentMessageChatFragment.11
            @Override // co.tinode.tinodesdk.basic.PopupList.PopupListListener
            public void onPopupListClick(View view2, int i, int i2) {
                ClipboardManager clipboardManager;
                StringBuilder sb;
                StoredMessage storedMessage2;
                String str;
                if (i2 == 0) {
                    AgentMessageChatFragment.this.f3508b.getChatInputView().setReplyMessage(storedMessage);
                } else if (i2 == 1) {
                    StoredMessage storedMessage3 = storedMessage;
                    int i3 = storedMessage3.msgType;
                    if (i3 == 2) {
                        clipboardManager = AgentMessageChatFragment.this.f3514h;
                        sb = new StringBuilder();
                        sb.append("");
                        storedMessage2 = storedMessage;
                        str = "welcome";
                    } else if (i3 == 12) {
                        storedMessage3.setType(24);
                        clipboardManager = AgentMessageChatFragment.this.f3514h;
                        sb = new StringBuilder();
                        sb.append("");
                        storedMessage2 = storedMessage;
                        str = C16398a.f51310e;
                    } else {
                        if (i3 == 0) {
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.AgentMessageChatFragment.11.1
                                public Map<String, Object> map = null;

                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    this.map = SpanFormatter.parseReply(storedMessage);
                                    return null;
                                }

                                @Override // android.os.AsyncTask
                                public void onPostExecute(Object obj) {
                                    if (this.map != null) {
                                        String str2 = "" + this.map.get("text");
                                        if (!JCCoreHttpInterface.isNull(str2)) {
                                            AgentMessageChatFragment.this.f3514h.setText(str2);
                                        }
                                        super.onPostExecute(obj);
                                    }
                                }
                            }.execute(new Object[0]);
                        } else {
                            AgentMessageChatFragment.this.f3514h.setText("");
                        }
                        JCCoreApplication.showJcToast("复制成功");
                    }
                    sb.append(storedMessage2.getJsonString(str));
                    clipboardManager.setText(sb.toString());
                    JCCoreApplication.showJcToast("复制成功");
                }
            }

            @Override // co.tinode.tinodesdk.basic.PopupList.PopupListListener
            public boolean showPopupList(View view2, View view3, int i) {
                return true;
            }
        });
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        AudioManager audioManager = (AudioManager) getActivity().getSystemService("audio");
        try {
            if (!audioManager.isBluetoothA2dpOn() && !audioManager.isWiredHeadsetOn()) {
                if (this.f3507a.getMediaPlayer().isPlaying()) {
                    if (sensorEvent.values[0] >= this.f3511e.getMaximumRange()) {
                        this.f3507a.setAudioPlayByEarPhone(0);
                        PowerManager.WakeLock wakeLock = this.f3510d;
                        if (wakeLock != null) {
                            wakeLock.setReferenceCounted(false);
                            this.f3510d.release();
                            this.f3510d = null;
                            return;
                        }
                        return;
                    }
                    this.f3507a.setAudioPlayByEarPhone(2);
                    ViewHolderController.getInstance().replayVoice();
                    if (this.f3510d == null) {
                        this.f3510d = this.f3512f.newWakeLock(32, f3506o);
                    }
                    this.f3510d.acquire();
                } else if (this.f3510d != null && this.f3510d.isHeld()) {
                    this.f3510d.release();
                    this.f3510d = null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            m68607a(view);
            return false;
        } else if (action != 1) {
            return false;
        } else {
            view.performClick();
            return false;
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            m68607a((View) null);
        }
    }

    /* renamed from: a */
    public void m68608a() {
        long j;
        long j2;
        long j3;
        MessageAgentActivity messageAgentActivity = (MessageAgentActivity) getActivity();
        if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && messageAgentActivity.f3724d != null) {
            List messageList = this.f3507a.getMessageList();
            int i = 0;
            while (true) {
                if (i >= messageList.size()) {
                    i = -1;
                    j = -1;
                    break;
                }
                StoredMessage storedMessage = (StoredMessage) messageList.get(i);
                if (storedMessage.msgType == 103) {
                    j = storedMessage.f3951id;
                    break;
                }
                i++;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= messageList.size()) {
                    i2 = -1;
                    j2 = -1;
                    break;
                }
                StoredMessage storedMessage2 = (StoredMessage) messageList.get(i2);
                if (storedMessage2.msgType == 115) {
                    j2 = storedMessage2.f3951id;
                    break;
                }
                i2++;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= messageList.size()) {
                    i3 = -1;
                    j3 = -1;
                    break;
                }
                StoredMessage storedMessage3 = (StoredMessage) messageList.get(i3);
                if (storedMessage3.msgType == 8) {
                    j3 = storedMessage3.f3951id;
                    break;
                }
                i3++;
            }
            int i4 = 0;
            while (true) {
                if (i4 >= messageList.size()) {
                    i4 = -1;
                    break;
                } else if (((StoredMessage) messageList.get(i4)).msgType == 114) {
                    break;
                } else {
                    i4++;
                }
            }
            long j4 = -1;
            if (!(j2 == -1 || j == -1 || i >= i2)) {
                j2 = -1;
            }
            if (!(j2 == -1 || j3 == -1 || i2 >= i3)) {
                j3 = -1;
            }
            if (!(j == -1 || j3 == -1 || i >= i3)) {
                j3 = -1;
            }
            if (i4 != -1 && i4 < i) {
                j = -1;
            }
            if (i4 != -1 && i4 < i2) {
                j2 = -1;
            }
            if (i4 == -1 || i4 >= i3) {
                j4 = j;
            }
            MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) messageAgentActivity.f3724d;
            messageAgentPresenterImpl.f3893j = j3;
            messageAgentPresenterImpl.f3895l = j2;
            messageAgentPresenterImpl.f3894k = j4;
            if (messageAgentPresenterImpl != null) {
                this.f3507a.notifyDataSetChanged();
                return;
            }
            throw null;
        }
    }
}
