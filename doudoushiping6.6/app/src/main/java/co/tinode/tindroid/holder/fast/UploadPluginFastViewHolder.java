package co.tinode.tindroid.holder.fast;

import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tindroid.MessageAgentActivity;
import co.tinode.tindroid.presenter.MessageAgentPresenterImpl;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.p041db.StoredMessage;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p487e.AbstractC18986c;

/* loaded from: classes2.dex */
public class UploadPluginFastViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public ImageView iv_add;
    public ImageView iv_source;
    public RelativeLayout layout_image;
    public LinearLayout messageBubble;
    public LinearLayout progressBar;
    public LinearLayout progressError;
    public TextView tv_reupload;
    public Button tv_submit;

    public UploadPluginFastViewHolder(View view) {
        super(view);
    }

    public UploadPluginFastViewHolder(View view, boolean z) {
        super(view);
        this.iv_add = (ImageView) view.findViewById(C1528R.C1531id.iv_add);
        this.tv_submit = (Button) view.findViewById(C1528R.C1531id.tv_submit);
        this.layout_image = (RelativeLayout) view.findViewById(C1528R.C1531id.layout_image);
        this.progressBar = (LinearLayout) view.findViewById(C1528R.C1531id.progressBar);
        this.progressError = (LinearLayout) view.findViewById(C1528R.C1531id.progressError);
        this.messageBubble = (LinearLayout) view.findViewById(C1528R.C1531id.messageBubble);
        this.tv_reupload = (TextView) view.findViewById(C1528R.C1531id.tv_reupload);
        this.iv_source = (ImageView) view.findViewById(C1528R.C1531id.iv_source);
        if (Build.VERSION.SDK_INT < 21) {
            this.tv_submit.setBackgroundResource(C1528R.C1530drawable.ui_button_yellow);
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((UploadPluginFastViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            String jsonString = storedMessage.getJsonString("imageData");
            String jsonString2 = storedMessage.getJsonString("ref");
            if (!JCCoreHttpInterface.isNull(jsonString2)) {
                if (!jsonString2.startsWith("file")) {
                    jsonString2 = Cache.getTinode().getBaseUrlStr() + jsonString2;
                }
                rederUrl(message, storedMessage, jsonString2);
                return;
            }
            renderBase64(message, storedMessage, jsonString);
        }
    }

    public void rederUrl(MESSAGE message, final StoredMessage storedMessage, final String str) {
        AbstractC18986c cVar;
        MessageAgentPresenterImpl messageAgentPresenterImpl;
        Topic topic;
        View.OnClickListener onClickListener;
        ImageView imageView;
        TextView textView;
        View.OnClickListener onClickListener2;
        this.progressError.setVisibility(8);
        this.progressBar.setVisibility(8);
        this.layout_image.setBackground(null);
        this.layout_image.setClickable(false);
        this.iv_source.setVisibility(0);
        this.iv_source.setClickable(true);
        if (!JCCoreHttpInterface.isNull(str)) {
            this.mImageLoader.loadImageMulti(8, this.iv_source, str);
        } else {
            this.iv_source.setBackgroundColor(Color.parseColor("#FAFAFA"));
        }
        MessageAgentActivity messageAgentActivity = MessageAgentActivity.f3720o;
        if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing() && (cVar = MessageAgentActivity.f3720o.f3724d) != null && (topic = (messageAgentPresenterImpl = (MessageAgentPresenterImpl) cVar).f3887d) != null) {
            if (messageAgentPresenterImpl.f3893j == storedMessage.f3951id) {
                int i = storedMessage.status;
                if (i <= 1) {
                    this.iv_add.setVisibility(8);
                    this.iv_add.setImageResource(C1528R.C1530drawable.ui_chat_icon_uploadscreenshot);
                    this.tv_submit.setText(" 提交审核");
                    this.tv_submit.setEnabled(true);
                    this.messageBubble.setEnabled(true);
                    this.tv_reupload.setEnabled(true);
                    this.tv_reupload.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
                    this.tv_submit.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.17
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (!NetUtil.isNetConnect()) {
                                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                return;
                            }
                            view.setEnabled(false);
                            UploadPluginFastViewHolder.this.progressBar.setVisibility(0);
                            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                            if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                MessageAgentActivity.f3720o.m68539b(storedMessage);
                            }
                        }
                    });
                    this.iv_source.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.18
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                            if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                Bundle bundle = new Bundle();
                                bundle.putString("ref", str);
                                MessageAgentActivity.f3720o.m68545a(bundle);
                            }
                        }
                    });
                    textView = this.tv_reupload;
                    onClickListener2 = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.19
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                            if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                MessageAgentActivity.f3720o.m68544a(storedMessage);
                            }
                        }
                    };
                } else if (i <= 3) {
                    if (topic != null) {
                        if (topic.comtainsSendingSuccessKey(storedMessage.getId())) {
                            this.iv_add.setOnClickListener(null);
                            this.iv_add.setVisibility(8);
                            this.progressBar.setVisibility(8);
                            this.tv_submit.setText("提交审核(成功)");
                            this.tv_submit.setEnabled(false);
                            this.tv_reupload.setTextColor(Color.parseColor("#999999"));
                            this.tv_reupload.setOnClickListener(null);
                            imageView = this.iv_source;
                            onClickListener = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.20
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("ref", str);
                                    MessageAgentActivity.f3720o.m68545a(bundle);
                                }
                            };
                            imageView.setOnClickListener(onClickListener);
                        } else if (topic.comtainsSendingKey(storedMessage.getId())) {
                            this.progressBar.setVisibility(0);
                            this.iv_add.setOnClickListener(null);
                            this.iv_add.setVisibility(8);
                            this.tv_submit.setText(" 提交审核(提交中)");
                            this.tv_submit.setEnabled(false);
                            this.tv_submit.setOnClickListener(null);
                            this.tv_reupload.setTextColor(Color.parseColor("#999999"));
                            this.tv_reupload.setOnClickListener(null);
                            this.layout_image.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.21
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("ref", str);
                                    MessageAgentActivity.f3720o.m68545a(bundle);
                                }
                            });
                        } else {
                            this.progressBar.setVisibility(8);
                            this.progressError.setVisibility(0);
                            this.iv_add.setVisibility(8);
                            this.tv_submit.setText("重新提交");
                            this.tv_submit.setEnabled(true);
                            this.tv_reupload.setEnabled(true);
                            this.tv_reupload.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
                            this.iv_source.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.22
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("ref", str);
                                    MessageAgentActivity.f3720o.m68545a(bundle);
                                }
                            });
                            this.tv_submit.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.23
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    if (!NetUtil.isNetConnect()) {
                                        JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                        return;
                                    }
                                    view.setEnabled(false);
                                    UploadPluginFastViewHolder.this.progressError.setVisibility(8);
                                    UploadPluginFastViewHolder.this.progressBar.setVisibility(0);
                                    MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                    if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                        MessageAgentActivity.f3720o.m68539b(storedMessage);
                                    }
                                }
                            });
                            textView = this.tv_reupload;
                            onClickListener2 = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.24
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                    if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                        MessageAgentActivity.f3720o.m68544a(storedMessage);
                                    }
                                }
                            };
                        }
                    } else {
                        return;
                    }
                } else if (i == 8) {
                    this.progressBar.setVisibility(8);
                    this.progressError.setVisibility(0);
                    this.iv_add.setVisibility(8);
                    this.tv_submit.setText("重新提交");
                    this.tv_submit.setEnabled(true);
                    this.tv_reupload.setEnabled(true);
                    this.tv_reupload.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
                    this.iv_source.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.25
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            Bundle bundle = new Bundle();
                            bundle.putString("ref", str);
                            MessageAgentActivity.f3720o.m68545a(bundle);
                        }
                    });
                    this.tv_submit.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.26
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (!NetUtil.isNetConnect()) {
                                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                return;
                            }
                            view.setEnabled(false);
                            UploadPluginFastViewHolder.this.progressError.setVisibility(8);
                            UploadPluginFastViewHolder.this.progressBar.setVisibility(0);
                            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                            if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                MessageAgentActivity.f3720o.m68539b(storedMessage);
                            }
                        }
                    });
                    textView = this.tv_reupload;
                    onClickListener2 = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.27
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                            if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                MessageAgentActivity.f3720o.m68544a(storedMessage);
                            }
                        }
                    };
                } else {
                    this.iv_add.setOnClickListener(null);
                    this.iv_add.setVisibility(8);
                    this.progressBar.setVisibility(8);
                    this.tv_submit.setText("提交审核(成功)");
                    this.tv_submit.setEnabled(false);
                    this.tv_submit.setOnClickListener(null);
                    this.tv_reupload.setTextColor(Color.parseColor("#999999"));
                    this.tv_reupload.setOnClickListener(null);
                    imageView = this.iv_source;
                    onClickListener = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.28
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                            if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                Bundle bundle = new Bundle();
                                bundle.putString("ref", str);
                                MessageAgentActivity.f3720o.m68545a(bundle);
                            }
                        }
                    };
                    imageView.setOnClickListener(onClickListener);
                }
                textView.setOnClickListener(onClickListener2);
            } else {
                this.iv_add.setVisibility(8);
                this.iv_source.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.29
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                        if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                            Bundle bundle = new Bundle();
                            bundle.putString("ref", str);
                            MessageAgentActivity.f3720o.m68545a(bundle);
                        }
                    }
                });
                Topic topic2 = ((MessageAgentPresenterImpl) MessageAgentActivity.f3720o.f3724d).f3887d;
                if (topic2 != null) {
                    if (storedMessage.status > 3 || topic2.comtainsSendingSuccessKey(storedMessage.getId())) {
                        this.tv_submit.setText("提交审核(成功)");
                    } else {
                        this.tv_submit.setText("提交审核");
                    }
                    this.tv_submit.setEnabled(false);
                    this.tv_submit.setOnClickListener(null);
                    this.messageBubble.setEnabled(false);
                    this.tv_reupload.setEnabled(false);
                    this.tv_reupload.setTextColor(Color.parseColor("#999999"));
                    this.tv_reupload.setOnClickListener(null);
                } else {
                    return;
                }
            }
            this.tv_submit.setVisibility(0);
            this.tv_reupload.setVisibility(0);
        }
    }

    public void renderBase64(MESSAGE message, final StoredMessage storedMessage, final String str) {
        MessageAgentActivity messageAgentActivity;
        AbstractC18986c cVar;
        MessageAgentPresenterImpl messageAgentPresenterImpl;
        Topic topic;
        View.OnClickListener onClickListener;
        RelativeLayout relativeLayout;
        TextView textView;
        View.OnClickListener onClickListener2;
        this.progressError.setVisibility(8);
        this.progressBar.setVisibility(8);
        this.iv_source.setVisibility(8);
        this.iv_source.setImageDrawable(null);
        this.iv_source.setClickable(false);
        if (!JCCoreHttpInterface.isNull(str)) {
            try {
                byte[] decode = Base64.decode(str, 0);
                this.layout_image.setBackground(new BitmapDrawable(this.mContext.getResources(), BitmapFactory.decodeByteArray(decode, 0, decode.length)));
            } catch (ClassCastException | IllegalArgumentException | NullPointerException unused) {
            }
            messageAgentActivity = MessageAgentActivity.f3720o;
            if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing() && (cVar = MessageAgentActivity.f3720o.f3724d) != null && (topic = (messageAgentPresenterImpl = (MessageAgentPresenterImpl) cVar).f3887d) != null) {
                if (messageAgentPresenterImpl.f3893j == storedMessage.f3951id) {
                    int i = storedMessage.status;
                    if (i <= 1) {
                        if (JCCoreHttpInterface.isNull(str)) {
                            this.iv_add.setVisibility(0);
                            this.iv_add.setImageResource(C1528R.C1530drawable.ui_chat_icon_uploadscreenshot);
                            this.tv_submit.setText("提交审核");
                            this.tv_submit.setEnabled(false);
                            this.tv_submit.setOnClickListener(null);
                            this.messageBubble.setEnabled(true);
                            this.tv_reupload.setEnabled(true);
                            this.tv_reupload.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
                            this.layout_image.setBackgroundColor(Color.parseColor("#FAFAFA"));
                            this.iv_add.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.1
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                    if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                        MessageAgentActivity.f3720o.m68544a(storedMessage);
                                    }
                                }
                            });
                            this.layout_image.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.2
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                    if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                        MessageAgentActivity.f3720o.m68544a(storedMessage);
                                    }
                                }
                            });
                            textView = this.tv_reupload;
                            onClickListener2 = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.3
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                    if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                        MessageAgentActivity.f3720o.m68544a(storedMessage);
                                    }
                                }
                            };
                        } else {
                            this.iv_add.setVisibility(8);
                            this.iv_add.setImageResource(C1528R.C1530drawable.ui_chat_icon_uploadscreenshot);
                            this.tv_submit.setText(" 提交审核");
                            this.tv_submit.setEnabled(true);
                            this.messageBubble.setEnabled(true);
                            this.tv_reupload.setEnabled(true);
                            this.tv_reupload.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
                            this.tv_submit.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.4
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    if (!NetUtil.isNetConnect()) {
                                        JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                        return;
                                    }
                                    view.setEnabled(false);
                                    UploadPluginFastViewHolder.this.progressBar.setVisibility(0);
                                    MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                    if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                        MessageAgentActivity.f3720o.m68539b(storedMessage);
                                    }
                                }
                            });
                            this.layout_image.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.5
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                    if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                        Bundle bundle = new Bundle();
                                        try {
                                            bundle.putByteArray("image", Base64.decode(str, 0));
                                            if (bundle.getByteArray("image") != null) {
                                                MessageAgentActivity.f3720o.m68545a(bundle);
                                            } else {
                                                JCCoreApplication.showJcToast("" + C1528R.string.broken_image);
                                            }
                                        } catch (ClassCastException unused2) {
                                        }
                                    }
                                }
                            });
                            textView = this.tv_reupload;
                            onClickListener2 = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.6
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                    if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                        MessageAgentActivity.f3720o.m68544a(storedMessage);
                                    }
                                }
                            };
                        }
                    } else if (i <= 3) {
                        if (topic != null) {
                            if (topic.comtainsSendingSuccessKey(storedMessage.getId())) {
                                this.iv_add.setOnClickListener(null);
                                this.iv_add.setVisibility(8);
                                this.progressBar.setVisibility(8);
                                this.tv_submit.setText("提交审核(成功)");
                                this.tv_submit.setEnabled(false);
                                this.tv_reupload.setTextColor(Color.parseColor("#999999"));
                                this.tv_reupload.setOnClickListener(null);
                                relativeLayout = this.layout_image;
                                onClickListener = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.7
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View view) {
                                        Bundle bundle = new Bundle();
                                        try {
                                            bundle.putByteArray("image", Base64.decode(str, 0));
                                        } catch (ClassCastException unused2) {
                                        }
                                        if (bundle.getByteArray("image") != null) {
                                            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                            if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                                MessageAgentActivity.f3720o.m68545a(bundle);
                                                return;
                                            }
                                            return;
                                        }
                                        JCCoreApplication.showJcToast("" + C1528R.string.broken_image);
                                    }
                                };
                            } else if (topic.comtainsSendingKey(storedMessage.getId())) {
                                this.progressBar.setVisibility(0);
                                this.iv_add.setOnClickListener(null);
                                this.iv_add.setVisibility(8);
                                this.tv_submit.setText(" 提交审核(提交中)");
                                this.tv_submit.setEnabled(false);
                                this.tv_submit.setOnClickListener(null);
                                this.tv_reupload.setTextColor(Color.parseColor("#999999"));
                                this.tv_reupload.setOnClickListener(null);
                                relativeLayout = this.layout_image;
                                onClickListener = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.8
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View view) {
                                        Bundle bundle = new Bundle();
                                        try {
                                            bundle.putByteArray("image", Base64.decode(str, 0));
                                        } catch (ClassCastException unused2) {
                                        }
                                        if (bundle.getByteArray("image") != null) {
                                            MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                            if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                                MessageAgentActivity.f3720o.m68545a(bundle);
                                                return;
                                            }
                                            return;
                                        }
                                        JCCoreApplication.showJcToast("" + C1528R.string.broken_image);
                                    }
                                };
                            } else {
                                this.progressBar.setVisibility(8);
                                this.progressError.setVisibility(0);
                                this.iv_add.setVisibility(8);
                                this.tv_submit.setText("重新提交");
                                this.tv_submit.setEnabled(true);
                                this.tv_reupload.setEnabled(true);
                                this.tv_reupload.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
                                this.layout_image.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.9
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View view) {
                                        Bundle bundle = new Bundle();
                                        try {
                                            bundle.putByteArray("image", Base64.decode(str, 0));
                                            if (bundle.getByteArray("image") != null) {
                                                MessageAgentActivity.f3720o.m68545a(bundle);
                                            } else {
                                                JCCoreApplication.showJcToast("" + C1528R.string.broken_image);
                                            }
                                        } catch (ClassCastException unused2) {
                                        }
                                    }
                                });
                                this.tv_submit.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.10
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View view) {
                                        if (!NetUtil.isNetConnect()) {
                                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                            return;
                                        }
                                        view.setEnabled(false);
                                        UploadPluginFastViewHolder.this.progressError.setVisibility(8);
                                        UploadPluginFastViewHolder.this.progressBar.setVisibility(0);
                                        MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                        if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                            MessageAgentActivity.f3720o.m68539b(storedMessage);
                                        }
                                    }
                                });
                                textView = this.tv_reupload;
                                onClickListener2 = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.11
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View view) {
                                        MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                        if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                            MessageAgentActivity.f3720o.m68544a(storedMessage);
                                        }
                                    }
                                };
                            }
                            relativeLayout.setOnClickListener(onClickListener);
                        } else {
                            return;
                        }
                    } else if (i == 8) {
                        this.progressBar.setVisibility(8);
                        this.progressError.setVisibility(0);
                        this.iv_add.setVisibility(8);
                        this.tv_submit.setText("重新提交");
                        this.tv_submit.setEnabled(true);
                        this.tv_reupload.setEnabled(true);
                        this.tv_reupload.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
                        this.layout_image.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.12
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                Bundle bundle = new Bundle();
                                try {
                                    bundle.putByteArray("image", Base64.decode(str, 0));
                                    if (bundle.getByteArray("image") != null) {
                                        MessageAgentActivity.f3720o.m68545a(bundle);
                                    } else {
                                        JCCoreApplication.showJcToast("" + C1528R.string.broken_image);
                                    }
                                } catch (ClassCastException unused2) {
                                }
                            }
                        });
                        this.tv_submit.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.13
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                if (!NetUtil.isNetConnect()) {
                                    JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                    return;
                                }
                                view.setEnabled(false);
                                UploadPluginFastViewHolder.this.progressError.setVisibility(8);
                                UploadPluginFastViewHolder.this.progressBar.setVisibility(0);
                                MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                    MessageAgentActivity.f3720o.m68539b(storedMessage);
                                }
                            }
                        });
                        textView = this.tv_reupload;
                        onClickListener2 = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.14
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                    MessageAgentActivity.f3720o.m68544a(storedMessage);
                                }
                            }
                        };
                    } else {
                        this.iv_add.setOnClickListener(null);
                        this.iv_add.setVisibility(8);
                        this.progressBar.setVisibility(8);
                        this.tv_submit.setText("提交审核(成功)");
                        this.tv_submit.setEnabled(false);
                        this.tv_submit.setOnClickListener(null);
                        this.tv_reupload.setTextColor(Color.parseColor("#999999"));
                        this.tv_reupload.setOnClickListener(null);
                        relativeLayout = this.layout_image;
                        onClickListener = new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.15
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing() && ((MessageAgentPresenterImpl) MessageAgentActivity.f3720o.f3724d).f3887d != null) {
                                    Bundle bundle = new Bundle();
                                    try {
                                        bundle.putByteArray("image", Base64.decode(str, 0));
                                        if (bundle.getByteArray("image") != null) {
                                            MessageAgentActivity.f3720o.m68545a(bundle);
                                        } else {
                                            JCCoreApplication.showJcToast("" + C1528R.string.broken_image);
                                        }
                                    } catch (ClassCastException unused2) {
                                    }
                                }
                            }
                        };
                        relativeLayout.setOnClickListener(onClickListener);
                    }
                    textView.setOnClickListener(onClickListener2);
                } else {
                    if (JCCoreHttpInterface.isNull(str)) {
                        this.layout_image.setBackgroundColor(Color.parseColor("#FAFAFA"));
                        this.iv_add.setImageResource(C1528R.C1530drawable.ui_chat_icon_uploadscreenshotoff);
                        this.iv_add.setVisibility(0);
                        this.iv_add.setOnClickListener(null);
                        this.layout_image.setOnClickListener(null);
                    } else {
                        this.iv_add.setVisibility(8);
                        this.layout_image.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.UploadPluginFastViewHolder.16
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                MessageAgentActivity messageAgentActivity2 = MessageAgentActivity.f3720o;
                                if (messageAgentActivity2 != null && !messageAgentActivity2.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                                    Bundle bundle = new Bundle();
                                    try {
                                        bundle.putByteArray("image", Base64.decode(str, 0));
                                        if (bundle.getByteArray("image") != null) {
                                            MessageAgentActivity.f3720o.m68545a(bundle);
                                        } else {
                                            JCCoreApplication.showJcToast("" + C1528R.string.broken_image);
                                        }
                                    } catch (ClassCastException unused2) {
                                    }
                                }
                            }
                        });
                    }
                    Topic topic2 = ((MessageAgentPresenterImpl) MessageAgentActivity.f3720o.f3724d).f3887d;
                    if (topic2 != null) {
                        if (storedMessage.status > 3 || topic2.comtainsSendingSuccessKey(storedMessage.getId())) {
                            this.tv_submit.setText("提交审核(成功)");
                        } else {
                            this.tv_submit.setText("提交审核");
                        }
                        this.tv_submit.setEnabled(false);
                        this.tv_submit.setOnClickListener(null);
                        this.messageBubble.setEnabled(false);
                        this.tv_reupload.setEnabled(false);
                        this.tv_reupload.setTextColor(Color.parseColor("#999999"));
                        this.tv_reupload.setOnClickListener(null);
                    } else {
                        return;
                    }
                }
                this.tv_submit.setVisibility(0);
                this.tv_reupload.setVisibility(0);
                return;
            }
            return;
        }
        this.layout_image.setBackgroundColor(Color.parseColor("#FAFAFA"));
        messageAgentActivity = MessageAgentActivity.f3720o;
        if (messageAgentActivity != null) {
        }
    }
}
