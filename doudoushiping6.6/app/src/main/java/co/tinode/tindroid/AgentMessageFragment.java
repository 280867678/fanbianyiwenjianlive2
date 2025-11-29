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
import co.tinode.tindroid.MessageActivity;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultAutoTxtViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultBuDanViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultHideViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultMetaViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultNoPassViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultOrderCloseViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultOrderStateChangeViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultPayWayListViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultPayWayTipsViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultPayWayViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRechargeSuccessViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvIReplyImageSourceViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvIReplyImageViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvIReplyTextViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvImageSourceViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvImageViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultRecvTxtViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendImageSourceViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendImageViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendReplyImageSourceViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendReplyImageViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendReplyTextViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSendTxtViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSuccessSmallViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultSuccessViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultUploadPluginViewHolder;
import co.tinode.tindroid.holder.ViewHoldUtil$DefaultWelcomeViewHolder;
import co.tinode.tindroid.presenter.MessagePresenterImpl;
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
import co.tinode.tinodesdk.model.JCMyOrderData;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.StoredTopic;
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
import p477jc.mall.p487e.AbstractC18987d;

/* loaded from: classes2.dex */
public class AgentMessageFragment extends Fragment implements SensorEventListener, View.OnTouchListener, MsgListAdapter.OnMsgLongClickListener {

    /* renamed from: o */
    public static final String f3521o = "co.tinode.tindroid.AgentMessageFragment";

    /* renamed from: a */
    public MsgListAdapter f3522a;

    /* renamed from: b */
    public ChatViewAgent f3523b;

    /* renamed from: c */
    public InputMethodManager f3524c;

    /* renamed from: d */
    public PowerManager.WakeLock f3525d;

    /* renamed from: e */
    public Sensor f3526e;

    /* renamed from: f */
    public PowerManager f3527f;

    /* renamed from: g */
    public SensorManager f3528g;

    /* renamed from: h */
    public ClipboardManager f3529h;

    /* renamed from: i */
    public LinearLayout f3530i;

    /* renamed from: j */
    public SimplePaddingDecoration f3531j;

    /* renamed from: k */
    public ImageButton f3532k;

    /* renamed from: l */
    public int f3533l = 0;

    /* renamed from: m */
    public View.OnClickListener f3534m = new View.OnClickListener() { // from class: co.tinode.tindroid.AgentMessageFragment.10
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC18987d dVar;
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                return;
            }
            MessageActivity messageActivity = (MessageActivity) AgentMessageFragment.this.getActivity();
            if (messageActivity != null && !messageActivity.isDestroyed() && (dVar = messageActivity.f3704d) != null) {
                ((MessagePresenterImpl) dVar).m68492a("我充好了");
            }
        }
    };

    /* renamed from: n */
    public DialogUtil.PaywayListListener f3535n = new DialogUtil.PaywayListListener() { // from class: co.tinode.tindroid.AgentMessageFragment.11
        @Override // co.tinode.tindroid.widgets.DialogUtil.PaywayListListener
        public void onSelectListener(String str) {
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                return;
            }
            MessageActivity messageActivity = (MessageActivity) AgentMessageFragment.this.getActivity();
            if (messageActivity != null && !messageActivity.isDestroyed() && messageActivity.f3704d != null) {
                messageActivity.m68558a(str);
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
    public static void m68599a(AgentMessageFragment agentMessageFragment) {
        agentMessageFragment.f3523b.setMsgListHeight(false);
        new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.AgentMessageFragment.12
            @Override // java.lang.Runnable
            public void run() {
                AgentMessageFragment.this.f3523b.getMessageListView().scrollToPosition(0);
            }
        }, 200L);
    }

    /* renamed from: a */
    public void m68600a(View view) {
        ChatViewAgent chatViewAgent = this.f3523b;
        if (chatViewAgent != null) {
            ChatInputViewAgent chatInputView = chatViewAgent.getChatInputView();
            if (chatInputView.getMenuState() == 0) {
                chatInputView.dismissMenuLayout();
            }
            this.f3523b.setMsgListHeight(true);
            try {
                View currentFocus = getActivity().getCurrentFocus();
                if (this.f3524c != null && currentFocus != null) {
                    this.f3524c.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                    if (view != null) {
                        view.clearFocus();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public void m68597b(StoredMessage storedMessage) {
        AbstractC18987d dVar;
        int i = storedMessage.msgType;
        int i2 = 15;
        if (i == 1) {
            i2 = 13;
        } else if (i == 2) {
            i2 = 14;
        } else if (i != 3) {
            if (i == 4) {
                i2 = 16;
            } else if (i == 15 || i == 5) {
                i2 = 17;
            } else if (i == 6) {
                i2 = 18;
            } else if (i == 7) {
                MessageActivity messageActivity = (MessageActivity) getActivity();
                i2 = (messageActivity == null || messageActivity.isDestroyed() || (dVar = messageActivity.f3704d) == null || ((MessagePresenterImpl) dVar).f3904f != 2) ? 19 : 29;
            } else if (i == 8) {
                i2 = 20;
            } else if (i == 9) {
                i2 = 21;
            } else if (i == 10) {
                i2 = 22;
            } else if (i == 11) {
                i2 = 23;
            } else if (i == 12) {
                i2 = 24;
            } else if (i == 13 || i == 14) {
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
                storedMessage.setTypeBuildIn(IMessage.MessageType.EVENT.ordinal());
                storedMessage.setText(JCUtil.getAutoTime(storedMessage.f3987ts));
                return;
            } else {
                i2 = 28;
            }
        }
        storedMessage.setType(i2);
    }

    /* renamed from: c */
    public void m68596c(final StoredMessage storedMessage) {
        AbstractC18987d dVar;
        AbstractC18987d dVar2;
        JCMyOrderData jCMyOrderData;
        MessageActivity messageActivity = (MessageActivity) getActivity();
        if (storedMessage == null && messageActivity == null && this.f3533l < 2) {
            Log.e("重新拉取", "" + this.f3533l);
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.AgentMessageFragment.9
                @Override // java.lang.Runnable
                public void run() {
                    AgentMessageFragment.this.m68596c(storedMessage);
                }
            }, (long) (this.f3533l * 500));
            this.f3533l = this.f3533l + 1;
        } else if (messageActivity != null && !messageActivity.isDestroyed() && (dVar = messageActivity.f3704d) != null) {
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) dVar;
            if (!(messagePresenterImpl.f3905g == null || messagePresenterImpl.f3907i == null)) {
                messagePresenterImpl.f3918t = -1L;
                messagePresenterImpl.f3920v = -1L;
                messagePresenterImpl.f3919u = -1L;
                messagePresenterImpl.f3921w = false;
                if (storedMessage == null) {
                    this.f3522a.clear();
                    List<StoredMessage> loadAllOrderMessage = MessageDb.loadAllOrderMessage(((MessagePresenterImpl) messageActivity.f3704d).f3905g);
                    if ((loadAllOrderMessage.size() < 20 && loadAllOrderMessage.size() > 0) || (loadAllOrderMessage.size() > 0 && StoredTopic.isAllDataLoaded(((MessagePresenterImpl) messageActivity.f3704d).f3905g))) {
                        StoredMessage storedMessage2 = new StoredMessage();
                        storedMessage2.msgType = -100;
                        storedMessage2.f3987ts = loadAllOrderMessage.get(loadAllOrderMessage.size() - 1).f3987ts;
                        loadAllOrderMessage.add(storedMessage2);
                    }
                    for (StoredMessage storedMessage3 : loadAllOrderMessage) {
                        m68597b(storedMessage3);
                    }
                    this.f3522a.addToEnd(loadAllOrderMessage);
                    m68601a();
                    MessageActivity messageActivity2 = (MessageActivity) getActivity();
                    if (!(messageActivity2 == null || messageActivity2.isDestroyed() || (dVar2 = messageActivity2.f3704d) == null)) {
                        MessagePresenterImpl messagePresenterImpl2 = (MessagePresenterImpl) dVar2;
                        if (!(messagePresenterImpl2.f3905g == null || (jCMyOrderData = messagePresenterImpl2.f3907i) == null || jCMyOrderData.getStatus() != 1)) {
                            MessagePresenterImpl messagePresenterImpl3 = (MessagePresenterImpl) messageActivity2.f3704d;
                            if (messagePresenterImpl3.f3918t == -1 && messagePresenterImpl3.f3920v == -1 && messagePresenterImpl3.f3919u == -1) {
                                messagePresenterImpl3.f3918t = -1L;
                                messagePresenterImpl3.f3920v = -1L;
                                messagePresenterImpl3.f3919u = -1L;
                                m68601a();
                            }
                        }
                    }
                    this.f3522a.getLayoutManager().scrollToPosition(0);
                    int size = loadAllOrderMessage.size();
                    if (size > 0 && size < 20) {
                        ((MessagePresenterImpl) messageActivity.f3704d).m68485d();
                        return;
                    }
                    return;
                }
                m68598a(storedMessage);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f3529h = (ClipboardManager) getContext().getSystemService("clipboard");
        this.f3524c = (InputMethodManager) getActivity().getSystemService("input_method");
        getActivity().getWindow();
        try {
            PowerManager powerManager = (PowerManager) getActivity().getSystemService("power");
            this.f3527f = powerManager;
            this.f3525d = powerManager.newWakeLock(32, f3521o);
            SensorManager sensorManager = (SensorManager) getActivity().getSystemService(C16041ao.f49848aa);
            this.f3528g = sensorManager;
            Sensor defaultSensor = sensorManager.getDefaultSensor(8);
            this.f3526e = defaultSensor;
            this.f3528g.registerListener(this, defaultSensor, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C1528R.C1532layout.ui_agentmessagelist, viewGroup, false);
        ImageButton imageButton = (ImageButton) inflate.findViewById(C1528R.C1531id.ib_down);
        this.f3532k = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.AgentMessageFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AgentMessageFragment.m68599a(AgentMessageFragment.this);
            }
        });
        this.f3530i = (LinearLayout) inflate.findViewById(C1528R.C1531id.layout_scroll_layout);
        ChatViewAgent chatViewAgent = (ChatViewAgent) inflate.findViewById(C1528R.C1531id.chat_view);
        this.f3523b = chatViewAgent;
        chatViewAgent.initModule();
        MsgListAdapter.HoldersConfig holdersConfig = new MsgListAdapter.HoldersConfig();
        float f = getResources().getDisplayMetrics().density;
        MsgListAdapter msgListAdapter = new MsgListAdapter("0", holdersConfig, new ImageLoader() { // from class: co.tinode.tindroid.AgentMessageFragment.2
            @Override // p477jc.imui.commons.ImageLoader
            public void loadAvatarImage(ImageView imageView, String str) {
                if (str.contains("R.drawable")) {
                    imageView.setImageResource(Integer.valueOf(AgentMessageFragment.this.getResources().getIdentifier(str.replace("R.drawable.", ""), "drawable", AgentMessageFragment.this.getContext().getPackageName())).intValue());
                    return;
                }
                RequestManager with = Glide.with(AgentMessageFragment.this.getContext());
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
                        float dp2px = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 256.0f);
                        float dp2px2 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 228.0f);
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        layoutParams.width = (int) dp2px;
                        layoutParams.height = (int) dp2px2;
                        imageView.setLayoutParams(layoutParams);
                        bitmapDrawable = new BitmapDrawable(AgentMessageFragment.this.getContext().getResources(), decodeByteArray);
                    } else {
                        if (i == 2) {
                            apply = Glide.with(AgentMessageFragment.this.getContext()).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageFragment.2.1
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px3 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 256.0f);
                                    float dp2px4 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 228.0f);
                                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                    layoutParams2.width = (int) dp2px3;
                                    layoutParams2.height = (int) dp2px4;
                                    imageView.setLayoutParams(layoutParams2);
                                    String str2 = AgentMessageFragment.f3521o;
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
                            apply = Glide.with(AgentMessageFragment.this.getContext()).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageFragment.2.2
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px3 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 256.0f);
                                    float dp2px4 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 228.0f);
                                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                    layoutParams2.width = (int) dp2px3;
                                    layoutParams2.height = (int) dp2px4;
                                    imageView.setLayoutParams(layoutParams2);
                                    String str2 = AgentMessageFragment.f3521o;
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
                            bitmapDrawable = new BitmapDrawable(AgentMessageFragment.this.getContext().getResources(), BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
                        } else if (i == 5) {
                            byte[] decode3 = Base64.decode(str, 0);
                            Bitmap decodeByteArray2 = BitmapFactory.decodeByteArray(decode3, 0, decode3.length);
                            float dp2px3 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 256.0f);
                            float dp2px4 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 228.0f);
                            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                            layoutParams2.width = (int) dp2px3;
                            layoutParams2.height = (int) dp2px4;
                            imageView.setLayoutParams(layoutParams2);
                            bitmapDrawable = new BitmapDrawable(AgentMessageFragment.this.getContext().getResources(), decodeByteArray2);
                        } else if (i == 6) {
                            apply = Glide.with(AgentMessageFragment.this.getContext()).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageFragment.2.3
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 256.0f);
                                    float dp2px6 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = AgentMessageFragment.f3521o;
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
                            apply = Glide.with(AgentMessageFragment.this.getContext()).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageFragment.2.4
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 256.0f);
                                    float dp2px6 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = AgentMessageFragment.f3521o;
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
                                Glide.with(AgentMessageFragment.this.getContext()).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found)).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageFragment.2.5
                                    public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                        int width = bitmap.getWidth();
                                        int height = bitmap.getHeight();
                                        float dp2px5 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 256.0f);
                                        float dp2px6 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 228.0f);
                                        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                        layoutParams3.width = (int) dp2px5;
                                        layoutParams3.height = (int) dp2px6;
                                        imageView.setLayoutParams(layoutParams3);
                                        String str2 = AgentMessageFragment.f3521o;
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
                            apply = Glide.with(AgentMessageFragment.this.getContext()).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C1528R.C1530drawable.jccore_aurora_picture_not_found).error(C1528R.C1530drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: co.tinode.tindroid.AgentMessageFragment.2.6
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 256.0f);
                                    float dp2px6 = JCUtil.dp2px(AgentMessageFragment.this.getContext(), 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = AgentMessageFragment.f3521o;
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
        this.f3522a = msgListAdapter;
        this.f3523b.setAdapter(msgListAdapter);
        this.f3522a.setOnLoadMoreListener(new MsgListAdapter.OnLoadMoreListener() { // from class: co.tinode.tindroid.AgentMessageFragment.3
            @Override // p477jc.imui.messages.MsgListAdapter.OnLoadMoreListener
            public void onLoadMore(int i, int i2) {
            }
        });
        this.f3523b.setOnTouchListener(this);
        this.f3523b.setMenuClickListener(new OnMenuClickListener() { // from class: co.tinode.tindroid.AgentMessageFragment.4
            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public void onSendFiles(List<FileItem> list) {
                if (list == null || list.isEmpty()) {
                }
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
                    MessageActivity messageActivity = (MessageActivity) AgentMessageFragment.this.getActivity();
                    if (messageActivity == null || messageActivity.isDestroyed() || messageActivity.isFinishing() || messageActivity.f3704d == null) {
                        return false;
                    }
                    final StoredMessage replyMessage = AgentMessageFragment.this.f3523b.getChatInputView().getReplyMessage();
                    if (replyMessage != null) {
                        final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) messageActivity.f3704d;
                        if (messagePresenterImpl != null) {
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.8
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    final MessagePresenterImpl messagePresenterImpl2 = messagePresenterImpl;
                                    StoredMessage storedMessage = replyMessage;
                                    String str2 = trim;
                                    if (messagePresenterImpl2.f3907i != null) {
                                        Map<String, Object> parseReply = SpanFormatter.parseReply(storedMessage);
                                        SqlStore store = BaseDb.getInstance().getStore();
                                        if (store != null && store.isReady()) {
                                            Drafty parseOrder = Drafty.parseOrder(messagePresenterImpl2.f3903e, 1, str2);
                                            parseOrder.attachEnt(parseReply);
                                            final long msgDraft = store.msgDraft(messagePresenterImpl2.f3905g, parseOrder);
                                            store.msgReady(messagePresenterImpl2.f3905g, msgDraft, null);
                                            ((MessageActivity) messagePresenterImpl2.f3901c).m68561a(msgDraft);
                                            messagePresenterImpl2.f3905g.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.7
                                                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                                    ((MessageActivity) messagePresenterImpl2.f3901c).m68554b(msgDraft);
                                                    return null;
                                                }
                                            });
                                        }
                                    }
                                    return null;
                                }
                            }.execute(new Object[0]);
                            AgentMessageFragment.this.f3523b.getChatInputView().setReplyMessage(null);
                            return true;
                        }
                        throw null;
                    }
                    ((MessagePresenterImpl) messageActivity.f3704d).m68492a(trim);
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
                AgentMessageFragment.m68599a(AgentMessageFragment.this);
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToGalleryMode() {
                AgentMessageFragment.this.f3523b.getChatInputView().getSelectPhotoView().updateData();
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToMicrophoneMode() {
                return true;
            }
        });
        this.f3523b.getChatInputView().setOnClickEditTextListener(new OnClickEditTextListener() { // from class: co.tinode.tindroid.AgentMessageFragment.5
            @Override // p477jc.chatinput.listener.OnClickEditTextListener
            public void onTouchEditText() {
                AgentMessageFragment.m68599a(AgentMessageFragment.this);
            }
        });
        this.f3523b.getChatInputView().getInputView().setOnTouchListener(new View.OnTouchListener() { // from class: co.tinode.tindroid.AgentMessageFragment.6
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                AgentMessageFragment.m68599a(AgentMessageFragment.this);
                return false;
            }
        });
        this.f3522a.setMsgLongClickListener(this);
        this.f3523b.getPtrLayout().setPtrHandler(new PtrHandler() { // from class: co.tinode.tindroid.AgentMessageFragment.7
            @Override // p477jc.imui.messages.ptr.PtrHandler
            public void onRefreshBegin(PullToRefreshLayout pullToRefreshLayout) {
                AbstractC18987d dVar;
                AgentMessageFragment.this.f3523b.getPtrLayout().refreshComplete();
                MessageActivity messageActivity = (MessageActivity) AgentMessageFragment.this.getActivity();
                if (messageActivity != null && !messageActivity.isDestroyed() && (dVar = messageActivity.f3704d) != null) {
                    ((MessagePresenterImpl) dVar).m68485d();
                }
            }
        });
        this.f3522a.addCustomMsgType(13, new CustomMsgConfig(13, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultOrderStateChangeViewHolder.class));
        this.f3522a.addCustomMsgType(14, new CustomMsgConfig(14, C1528R.C1532layout.ui_message_left_welcome, true, ViewHoldUtil$DefaultWelcomeViewHolder.class));
        this.f3522a.addCustomMsgType(15, new CustomMsgConfig(15, C1528R.C1532layout.ui_message_left_paytype, true, ViewHoldUtil$DefaultPayWayListViewHolder.class));
        this.f3522a.addCustomMsgType(16, new CustomMsgConfig(16, C1528R.C1532layout.ui_message_hide, true, ViewHoldUtil$DefaultHideViewHolder.class));
        this.f3522a.addCustomMsgType(17, new CustomMsgConfig(17, C1528R.C1532layout.ui_message_left_paytype_select, true, ViewHoldUtil$DefaultPayWayViewHolder.class));
        this.f3522a.addCustomMsgType(18, new CustomMsgConfig(18, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultPayWayTipsViewHolder.class));
        this.f3522a.addCustomMsgType(19, new CustomMsgConfig(19, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultOrderCloseViewHolder.class));
        this.f3522a.addCustomMsgType(20, new CustomMsgConfig(20, C1528R.C1532layout.ui_message_left_upload, true, ViewHoldUtil$DefaultUploadPluginViewHolder.class));
        this.f3522a.addCustomMsgType(21, new CustomMsgConfig(21, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultSuccessViewHolder.class));
        this.f3522a.addCustomMsgType(22, new CustomMsgConfig(22, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultNoPassViewHolder.class));
        this.f3522a.addCustomMsgType(23, new CustomMsgConfig(23, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultBuDanViewHolder.class));
        this.f3522a.addCustomMsgType(24, new CustomMsgConfig(24, C1528R.C1532layout.ui_message_left_single_text, true, ViewHoldUtil$DefaultAutoTxtViewHolder.class));
        this.f3522a.addCustomMsgType(25, new CustomMsgConfig(25, C1528R.C1532layout.ui_message_right_single_text, true, ViewHoldUtil$DefaultSendTxtViewHolder.class));
        this.f3522a.addCustomMsgType(26, new CustomMsgConfig(26, C1528R.C1532layout.ui_message_left_single_text, true, ViewHoldUtil$DefaultRecvTxtViewHolder.class));
        this.f3522a.addCustomMsgType(27, new CustomMsgConfig(27, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultRechargeSuccessViewHolder.class));
        this.f3522a.addCustomMsgType(28, new CustomMsgConfig(28, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultMetaViewHolder.class));
        this.f3522a.addCustomMsgType(29, new CustomMsgConfig(29, C1528R.C1532layout.ui_meta_message, true, ViewHoldUtil$DefaultSuccessSmallViewHolder.class));
        this.f3522a.addCustomMsgType(30, new CustomMsgConfig(30, C1528R.C1532layout.ui_message_right_reply_text2text, true, ViewHoldUtil$DefaultSendReplyTextViewHolder.class));
        this.f3522a.addCustomMsgType(31, new CustomMsgConfig(31, C1528R.C1532layout.ui_message_right_reply_image2text, true, ViewHoldUtil$DefaultSendReplyImageViewHolder.class));
        this.f3522a.addCustomMsgType(32, new CustomMsgConfig(32, C1528R.C1532layout.ui_message_right_reply_image2text, true, ViewHoldUtil$DefaultSendReplyImageSourceViewHolder.class));
        this.f3522a.addCustomMsgType(33, new CustomMsgConfig(33, C1528R.C1532layout.ui_message_left_reply_text2text, true, ViewHoldUtil$DefaultRecvIReplyTextViewHolder.class));
        this.f3522a.addCustomMsgType(34, new CustomMsgConfig(34, C1528R.C1532layout.ui_message_left_single_reply_image2text, true, ViewHoldUtil$DefaultRecvIReplyImageViewHolder.class));
        this.f3522a.addCustomMsgType(35, new CustomMsgConfig(35, C1528R.C1532layout.ui_message_left_single_reply_image2text, true, ViewHoldUtil$DefaultRecvIReplyImageSourceViewHolder.class));
        this.f3522a.addCustomMsgType(36, new CustomMsgConfig(36, C1528R.C1532layout.ui_message_right_single_image, true, ViewHoldUtil$DefaultSendImageViewHolder.class));
        this.f3522a.addCustomMsgType(37, new CustomMsgConfig(37, C1528R.C1532layout.ui_message_left_single_image, true, ViewHoldUtil$DefaultRecvImageViewHolder.class));
        this.f3522a.addCustomMsgType(38, new CustomMsgConfig(38, C1528R.C1532layout.ui_message_right_single_image, true, ViewHoldUtil$DefaultSendImageSourceViewHolder.class));
        this.f3522a.addCustomMsgType(39, new CustomMsgConfig(39, C1528R.C1532layout.ui_message_left_single_image, true, ViewHoldUtil$DefaultRecvImageSourceViewHolder.class));
        this.f3531j = new SimplePaddingDecoration(getContext());
        this.f3523b.getMessageListView().addItemDecoration(this.f3531j);
        this.f3523b.getMessageListView().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: co.tinode.tindroid.AgentMessageFragment.8
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int i3;
                ImageButton imageButton2;
                super.onScrolled(recyclerView, i, i2);
                if (((LinearLayoutManager) AgentMessageFragment.this.f3523b.getMessageListView().getLayoutManager()).findFirstCompletelyVisibleItemPosition() < 2) {
                    imageButton2 = AgentMessageFragment.this.f3532k;
                    i3 = 8;
                } else {
                    imageButton2 = AgentMessageFragment.this.f3532k;
                    i3 = 0;
                }
                imageButton2.setVisibility(i3);
            }
        });
        return inflate;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f3528g.unregisterListener(this);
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
        this.f3523b.getLocationOnScreen(iArr2);
        popupList.setHeaderHeight(iArr2[1] + 240);
        popupList.showPopupListWindow(view, 0, iArr[0] + (view.getWidth() / 4), iArr[1], arrayList, new PopupList.PopupListListener() { // from class: co.tinode.tindroid.AgentMessageFragment.13
            @Override // co.tinode.tinodesdk.basic.PopupList.PopupListListener
            public void onPopupListClick(View view2, int i, int i2) {
                ClipboardManager clipboardManager;
                StringBuilder sb;
                StoredMessage storedMessage2;
                String str;
                if (i2 == 0) {
                    AgentMessageFragment.this.f3523b.getChatInputView().setReplyMessage(storedMessage);
                } else if (i2 == 1) {
                    StoredMessage storedMessage3 = storedMessage;
                    int i3 = storedMessage3.msgType;
                    if (i3 == 2) {
                        clipboardManager = AgentMessageFragment.this.f3529h;
                        sb = new StringBuilder();
                        sb.append("");
                        storedMessage2 = storedMessage;
                        str = "welcome";
                    } else if (i3 == 12) {
                        storedMessage3.setType(24);
                        clipboardManager = AgentMessageFragment.this.f3529h;
                        sb = new StringBuilder();
                        sb.append("");
                        storedMessage2 = storedMessage;
                        str = C16398a.f51310e;
                    } else {
                        if (i3 == 0) {
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.AgentMessageFragment.13.1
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
                                            AgentMessageFragment.this.f3529h.setText(str2);
                                        }
                                        super.onPostExecute(obj);
                                    }
                                }
                            }.execute(new Object[0]);
                        } else {
                            AgentMessageFragment.this.f3529h.setText("");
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
                if (this.f3522a.getMediaPlayer().isPlaying()) {
                    if (sensorEvent.values[0] >= this.f3526e.getMaximumRange()) {
                        this.f3522a.setAudioPlayByEarPhone(0);
                        PowerManager.WakeLock wakeLock = this.f3525d;
                        if (wakeLock != null) {
                            wakeLock.setReferenceCounted(false);
                            this.f3525d.release();
                            this.f3525d = null;
                            return;
                        }
                        return;
                    }
                    this.f3522a.setAudioPlayByEarPhone(2);
                    ViewHolderController.getInstance().replayVoice();
                    if (this.f3525d == null) {
                        this.f3525d = this.f3527f.newWakeLock(32, f3521o);
                    }
                    this.f3525d.acquire();
                } else if (this.f3525d != null && this.f3525d.isHeld()) {
                    this.f3525d.release();
                    this.f3525d = null;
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
            m68600a(view);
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
            m68600a((View) null);
        }
    }

    /* renamed from: a */
    public void m68601a() {
        AbstractC18987d dVar;
        JCMyOrderData jCMyOrderData;
        int i;
        long j;
        long j2;
        int i2;
        long j3;
        int i3;
        boolean z;
        StoredMessage storedMessage;
        StoredMessage storedMessage2;
        StoredMessage storedMessage3;
        int i4;
        MessageActivity messageActivity = (MessageActivity) getActivity();
        if (!(messageActivity == null || messageActivity.isDestroyed() || (dVar = messageActivity.f3704d) == null || (jCMyOrderData = ((MessagePresenterImpl) dVar).f3907i) == null)) {
            List<StoredMessage> messageList = this.f3522a.getMessageList();
            if (jCMyOrderData.getOrderType() == 2) {
                if (jCMyOrderData.getStatus() == 1 || (jCMyOrderData.getImStatus() == 1 && (jCMyOrderData.getStatus() == 6 || jCMyOrderData.getStatus() == 7 || jCMyOrderData.getStatus() == 8))) {
                    i4 = 0;
                    while (i4 < messageList.size()) {
                        storedMessage3 = (StoredMessage) messageList.get(i4);
                        if (storedMessage3.msgType == 3) {
                            i = i4;
                            j = storedMessage3.f3951id;
                            break;
                        }
                        i4++;
                    }
                }
                j = -1;
                i = -1;
            } else {
                if (jCMyOrderData.getStatus() == 1 || jCMyOrderData.getStatus() == 8) {
                    i4 = 0;
                    while (i4 < messageList.size()) {
                        storedMessage3 = (StoredMessage) messageList.get(i4);
                        if (storedMessage3.msgType == 3) {
                            i = i4;
                            j = storedMessage3.f3951id;
                            break;
                        }
                        i4++;
                    }
                }
                j = -1;
                i = -1;
            }
            if (jCMyOrderData.getOrderType() == 2) {
                if (jCMyOrderData.getStatus() == 1 || ((jCMyOrderData.getStatus() == 7 && jCMyOrderData.getImStatus() == 1) || (jCMyOrderData.getStatus() == 6 && jCMyOrderData.getImStatus() == 1))) {
                    for (int i5 = 0; i5 < messageList.size(); i5++) {
                        storedMessage2 = (StoredMessage) messageList.get(i5);
                        int i6 = storedMessage2.msgType;
                        if (i6 == 5 || i6 == 15) {
                            i2 = i5;
                            j2 = storedMessage2.f3951id;
                            break;
                        }
                    }
                }
                i2 = -1;
                j2 = -1;
            } else {
                if (jCMyOrderData.getStatus() == 1 || jCMyOrderData.getStatus() == 8) {
                    i2 = 0;
                    while (i2 < messageList.size()) {
                        storedMessage2 = (StoredMessage) messageList.get(i2);
                        int i7 = storedMessage2.msgType;
                        if (i7 != 5 && i7 != 15) {
                            i2++;
                        }
                        j2 = storedMessage2.f3951id;
                    }
                }
                i2 = -1;
                j2 = -1;
            }
            if (jCMyOrderData.getOrderType() == 2) {
                if (jCMyOrderData.getStatus() == 1 || ((jCMyOrderData.getStatus() == 7 && jCMyOrderData.getImStatus() == 1) || ((jCMyOrderData.getStatus() == 6 && jCMyOrderData.getImStatus() == 1) || (jCMyOrderData.getImStatus() == 1 && jCMyOrderData.getStatus() == 8)))) {
                    i3 = 0;
                    while (i3 < messageList.size()) {
                        storedMessage = (StoredMessage) messageList.get(i3);
                        if (storedMessage.msgType == 8) {
                            j3 = storedMessage.f3951id;
                            break;
                        }
                        i3++;
                    }
                }
                i3 = -1;
                j3 = -1;
            } else {
                if (jCMyOrderData.getStatus() == 1 || jCMyOrderData.getStatus() == 8) {
                    i3 = 0;
                    while (i3 < messageList.size()) {
                        storedMessage = (StoredMessage) messageList.get(i3);
                        if (storedMessage.msgType == 8) {
                            j3 = storedMessage.f3951id;
                            break;
                        }
                        i3++;
                    }
                }
                i3 = -1;
                j3 = -1;
            }
            if (jCMyOrderData.getOrderType() == 2) {
                boolean z2 = false;
                for (StoredMessage storedMessage4 : messageList) {
                    if (storedMessage4.msgType == 0) {
                        z2 = true;
                    }
                }
                z = z2;
            } else {
                z = false;
            }
            if (!(j2 == -1 || j == -1 || i >= i2)) {
                j2 = -1;
            }
            if (!(j2 == -1 || j3 == -1 || i2 >= i3)) {
                j3 = -1;
            }
            if (!(j == -1 || j3 == -1 || i >= i3)) {
                j3 = -1;
            }
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) messageActivity.f3704d;
            messagePresenterImpl.f3918t = j3;
            messagePresenterImpl.f3920v = j2;
            messagePresenterImpl.f3919u = j;
            messagePresenterImpl.f3921w = z;
            this.f3522a.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ba  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m68598a(co.tinode.tinodesdk.p041db.StoredMessage r9) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.AgentMessageFragment.m68598a(co.tinode.tinodesdk.db.StoredMessage):void");
    }
}
