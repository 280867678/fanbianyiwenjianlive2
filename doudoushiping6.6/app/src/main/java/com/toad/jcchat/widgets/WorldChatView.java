package com.toad.jcchat.widgets;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Handler;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.ComTopic;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.holder.ViewHoldUtil$DefaultWorldChatMsgViewHolder;
import java.util.List;
import p477jc.glide.Glide;
import p477jc.glide.RequestBuilder;
import p477jc.glide.request.RequestOptions;
import p477jc.glide.request.target.SimpleTarget;
import p477jc.glide.request.transition.Transition;
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.messages.CustomMsgConfig;
import p477jc.imui.messages.MessageList;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class WorldChatView extends LinearLayout {

    /* renamed from: g */
    private static final String f48328g = "com.toad.jcchat.widgets.WorldChatView";

    /* renamed from: a */
    Context f48329a;

    /* renamed from: b */
    MsgListAdapter f48330b;

    /* renamed from: c */
    MessageList f48331c;

    /* renamed from: d */
    Topic f48332d;

    /* renamed from: e */
    Handler f48333e;

    /* renamed from: f */
    public ComTopic.ComListener<VxCard> f48334f;

    public WorldChatView(Context context) {
        super(context);
        this.f48334f = new ComTopic.ComListener<VxCard>() { // from class: com.toad.jcchat.widgets.WorldChatView.4
            @Override // co.tinode.tinodesdk.Topic.JcTopicListener
            public void onData(final MsgServerData msgServerData) {
                WorldChatView worldChatView = WorldChatView.this;
                if (worldChatView.f48330b != null) {
                    worldChatView.f48333e.post(new Runnable() { // from class: com.toad.jcchat.widgets.WorldChatView.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            StoredMessage storedMessage = new StoredMessage(msgServerData);
                            storedMessage.setType(13);
                            WorldChatView.this.f48330b.addToStart(storedMessage, true);
                        }
                    });
                }
            }
        };
    }

    public WorldChatView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f48334f = new ComTopic.ComListener<VxCard>() { // from class: com.toad.jcchat.widgets.WorldChatView.4
            @Override // co.tinode.tinodesdk.Topic.JcTopicListener
            public void onData(final MsgServerData msgServerData) {
                WorldChatView worldChatView = WorldChatView.this;
                if (worldChatView.f48330b != null) {
                    worldChatView.f48333e.post(new Runnable() { // from class: com.toad.jcchat.widgets.WorldChatView.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            StoredMessage storedMessage = new StoredMessage(msgServerData);
                            storedMessage.setType(13);
                            WorldChatView.this.f48330b.addToStart(storedMessage, true);
                        }
                    });
                }
            }
        };
        this.f48329a = context;
        LayoutInflater.from(context).inflate(C13465R.C13469layout.jcchat_item_worldchat, this);
        this.f48331c = (MessageList) findViewById(C13465R.C13468id.msg_list);
        this.f48333e = new Handler();
        m25534b();
    }

    /* renamed from: a */
    public void m25536a(Activity activity) {
        Topic e = C13472a.m26100a().m26054e();
        this.f48332d = e;
        if (e != null) {
            this.f48330b.clear();
            List<StoredMessage> loadAllChatMessage = MessageDb.loadAllChatMessage(this.f48332d, -1L, -1);
            m25535a(loadAllChatMessage);
            this.f48330b.addToEnd(loadAllChatMessage);
            this.f48331c.scrollToPosition(0);
            this.f48332d.setListener(this.f48334f);
            m25533c();
        }
    }

    /* renamed from: a */
    public void m25535a(List<StoredMessage> list) {
        for (StoredMessage storedMessage : list) {
            storedMessage.setType(13);
        }
    }

    /* renamed from: b */
    public void m25534b() {
        this.f48331c.setShowSenderDisplayName(false);
        this.f48331c.setShowReceiverDisplayName(false);
        MsgListAdapter.HoldersConfig holdersConfig = new MsgListAdapter.HoldersConfig();
        float f = getResources().getDisplayMetrics().density;
        final float f2 = f * 60.0f;
        final float f3 = f * 200.0f;
        MsgListAdapter msgListAdapter = new MsgListAdapter("0", holdersConfig, new ImageLoader() { // from class: com.toad.jcchat.widgets.WorldChatView.1
            @Override // p477jc.imui.commons.ImageLoader
            public void loadAvatarImage(ImageView imageView, String str) {
                if (str.contains("R.drawable")) {
                    imageView.setImageResource(Integer.valueOf(WorldChatView.this.getResources().getIdentifier(str.replace("R.drawable.", ""), "drawable", WorldChatView.this.getContext().getPackageName())).intValue());
                } else {
                    Glide.with(WorldChatView.this.getContext()).load(str).apply(new RequestOptions().placeholder(C13465R.C13467drawable.jcchat_photo_left_circle)).into(imageView);
                }
            }

            @Override // p477jc.imui.commons.ImageLoader
            public void loadImage(final ImageView imageView, String str) {
                Glide.with(WorldChatView.this.getContext()).asBitmap().load(str).apply(new RequestOptions().fitCenter().placeholder(C13465R.C13467drawable.jccore_aurora_picture_not_found)).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.toad.jcchat.widgets.WorldChatView.1.1
                    /* renamed from: a */
                    public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                        float f4;
                        float f5;
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        Log.d(WorldChatView.f48328g, "Image width " + width + " height: " + height);
                        float f6 = 3.0f;
                        if (width > height) {
                            f5 = width;
                            C139681 r1 = C139681.this;
                            float f7 = f3;
                            if (f5 > f7) {
                                float f8 = (f7 / f5) * height;
                                f4 = f2;
                                if (f8 > f4) {
                                    f4 = f8;
                                }
                                f5 = f3;
                            } else {
                                float f9 = f2;
                                if (f5 < f9) {
                                    float f10 = (f9 / f5) * height;
                                    f4 = f3;
                                    if (f10 < f4) {
                                        f4 = f10;
                                    }
                                    f5 = f2;
                                } else {
                                    float f11 = width / height;
                                    if (f11 <= 3.0f) {
                                        f6 = f11;
                                    }
                                    f4 = f6 * height;
                                }
                            }
                        } else {
                            float f12 = height;
                            C139681 r12 = C139681.this;
                            float f13 = f3;
                            if (f12 > f13) {
                                float f14 = (f13 / f12) * width;
                                float f15 = f2;
                                f5 = f14 > f15 ? f14 : f15;
                                f4 = f3;
                            } else {
                                float f16 = f2;
                                if (f12 < f16) {
                                    float f17 = (f16 / f12) * width;
                                    float f18 = f3;
                                    f5 = f17 < f18 ? f17 : f18;
                                    f4 = f2;
                                } else {
                                    float f19 = height / width;
                                    if (f19 <= 3.0f) {
                                        f6 = f19;
                                    }
                                    f5 = f6 * width;
                                    f4 = f12;
                                }
                            }
                        }
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        layoutParams.width = (int) f5;
                        layoutParams.height = (int) f4;
                        imageView.setLayoutParams(layoutParams);
                        Matrix matrix = new Matrix();
                        matrix.postScale(f5 / width, f4 / height);
                        imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                    }
                });
            }

            @Override // p477jc.imui.commons.ImageLoader
            public void loadImageBase64(ImageView imageView, StoredMessage storedMessage) {
            }

            @Override // p477jc.imui.commons.ImageLoader
            public void loadImageBase64(ImageView imageView, String str) {
            }

            @Override // p477jc.imui.commons.ImageLoader
            public void loadImageSource(ImageView imageView, String str) {
            }

            @Override // p477jc.imui.commons.ImageLoader
            public void loadImageSourcePlugin(ImageView imageView, String str) {
            }

            @Override // p477jc.imui.commons.ImageLoader
            public void loadVideo(ImageView imageView, String str) {
                Glide.with(WorldChatView.this.getContext()).asBitmap().load(str).apply(new RequestOptions().frame(5000000L).override(200, 400)).into(imageView);
            }
        });
        this.f48330b = msgListAdapter;
        this.f48331c.setAdapter(msgListAdapter);
        this.f48330b.addCustomMsgType(13, new CustomMsgConfig(13, C13465R.C13469layout.jcchat_item_worldchat_msg, true, ViewHoldUtil$DefaultWorldChatMsgViewHolder.class));
    }

    /* renamed from: c */
    public void m25533c() {
        Topic topic = this.f48332d;
        if (topic != null && !topic.isAttached() && Cache.getTinode().isConnected()) {
            this.f48332d.cleanSendingkey();
            Topic topic2 = this.f48332d;
            topic2.subscribe(null, topic2.getMetaGetBuilder().withGetDesc().withGetSub().withGetData().withGetDel().build()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jcchat.widgets.WorldChatView.2
                /* renamed from: a */
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    MsgServerCtrl msgServerCtrl;
                    Topic topic3;
                    if (serverMessage == null || (msgServerCtrl = serverMessage.ctrl) == null || msgServerCtrl.code != 304 || (topic3 = WorldChatView.this.f48332d) == null) {
                        return null;
                    }
                    topic3.reSubscribe();
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jcchat.widgets.WorldChatView.3
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                    Log.e("我失败了", "" + e);
                    return null;
                }
            });
        }
    }

    /* renamed from: d */
    public void m25532d() {
        Topic topic = this.f48332d;
        if (topic != null) {
            topic.setListener(null);
            try {
                if (this.f48332d.isAttached()) {
                    this.f48332d.leave();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
