package com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p245b.GlideException;
import com.bumptech.glide.p237e.RequestListener;
import com.bumptech.glide.p237e.p238a.Target;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMCustomElem;
import com.tencent.imsdk.TIMElem;
import com.tencent.imsdk.TIMFaceElem;
import com.tencent.imsdk.TIMImage;
import com.tencent.imsdk.TIMImageElem;
import com.tencent.imsdk.TIMImageType;
import com.tencent.imsdk.TIMSnapshot;
import com.tencent.imsdk.TIMVideo;
import com.tencent.imsdk.TIMVideoElem;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.TUIKit;
import com.tencent.qcloud.tim.uikit.component.face.FaceManager;
import com.tencent.qcloud.tim.uikit.component.photoview.PhotoViewActivity;
import com.tencent.qcloud.tim.uikit.component.picture.imageEngine.impl.GlideEngine;
import com.tencent.qcloud.tim.uikit.component.video.VideoViewActivity;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import com.tencent.qcloud.tim.uikit.utils.TUIKitLog;
import com.tencent.qcloud.tim.uikit.utils.ToastUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class MessageImageHolder extends MessageContentHolder {
    private static final int DEFAULT_MAX_SIZE = 540;
    private static final int DEFAULT_RADIUS = 10;
    private ImageView contentImage;
    private final List<String> downloadEles = new ArrayList();
    private boolean mClicking;
    private TextView videoDurationText;
    private ImageView videoPlayBtn;

    public MessageImageHolder(View view) {
        super(view);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageEmptyHolder
    public int getVariableLayout() {
        return C4267R.C4270layout.message_adapter_content_image;
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageEmptyHolder
    public void initVariableViews() {
        this.contentImage = (ImageView) this.rootView.findViewById(C4267R.C4269id.content_image_iv);
        this.videoPlayBtn = (ImageView) this.rootView.findViewById(C4267R.C4269id.video_play_btn);
        this.videoDurationText = (TextView) this.rootView.findViewById(C4267R.C4269id.video_duration_tv);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageContentHolder
    public void layoutVariableViews(MessageInfo messageInfo, int i) {
        this.msgContentFrame.setBackground(null);
        if (messageInfo.isSelf()) {
            this.contentImage.setScaleType(ImageView.ScaleType.FIT_END);
        } else {
            this.contentImage.setScaleType(ImageView.ScaleType.FIT_START);
        }
        switch (messageInfo.getMsgType()) {
            case 32:
            case 33:
                performImage(messageInfo, i);
                return;
            case 64:
            case 65:
                performVideo(messageInfo, i);
                return;
            case 112:
            case 113:
                performCustomFace(messageInfo, i);
                return;
            default:
                return;
        }
    }

    private void performCustomFace(MessageInfo messageInfo, int i) {
        this.videoPlayBtn.setVisibility(8);
        this.videoDurationText.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        this.contentImage.setLayoutParams(layoutParams);
        TIMElem element = messageInfo.getElement();
        if (element instanceof TIMFaceElem) {
            TIMFaceElem tIMFaceElem = (TIMFaceElem) element;
            String str = new String(tIMFaceElem.getData());
            if (!str.contains("@2x")) {
                str = str + "@2x";
            }
            Bitmap customBitmap = FaceManager.getCustomBitmap(tIMFaceElem.getIndex(), str);
            if (customBitmap == null) {
                Bitmap emoji = FaceManager.getEmoji(new String(tIMFaceElem.getData()));
                if (emoji == null) {
                    this.contentImage.setImageDrawable(this.rootView.getContext().getResources().getDrawable(C4267R.C4268drawable.ic_input_face_pressed));
                } else {
                    this.contentImage.setImageBitmap(emoji);
                }
            } else {
                this.contentImage.setImageBitmap(customBitmap);
            }
        }
    }

    private ViewGroup.LayoutParams getImageParams(ViewGroup.LayoutParams layoutParams, MessageInfo messageInfo) {
        if (messageInfo.getImgWidth() == 0 || messageInfo.getImgHeight() == 0) {
            return layoutParams;
        }
        if (messageInfo.getImgWidth() > messageInfo.getImgHeight()) {
            layoutParams.width = DEFAULT_MAX_SIZE;
            layoutParams.height = (messageInfo.getImgHeight() * DEFAULT_MAX_SIZE) / messageInfo.getImgWidth();
        } else {
            layoutParams.width = (messageInfo.getImgWidth() * DEFAULT_MAX_SIZE) / messageInfo.getImgHeight();
            layoutParams.height = DEFAULT_MAX_SIZE;
        }
        return layoutParams;
    }

    private void resetParentLayout() {
        ((FrameLayout) this.contentImage.getParent().getParent()).setPadding(17, 0, 13, 0);
    }

    private void performImage(final MessageInfo messageInfo, final int i) {
        ImageView imageView = this.contentImage;
        imageView.setLayoutParams(getImageParams(imageView.getLayoutParams(), messageInfo));
        resetParentLayout();
        this.videoPlayBtn.setVisibility(8);
        this.videoDurationText.setVisibility(8);
        TIMElem element = messageInfo.getElement();
        if (!(element instanceof TIMImageElem)) {
            performCustomImage(messageInfo, i);
            return;
        }
        final ArrayList<TIMImage> imageList = ((TIMImageElem) element).getImageList();
        if (TextUtils.isEmpty(messageInfo.getDataPath())) {
            int i2 = 0;
            while (true) {
                if (i2 >= imageList.size()) {
                    break;
                }
                final TIMImage tIMImage = imageList.get(i2);
                if (tIMImage.getType() == TIMImageType.Thumb) {
                    synchronized (this.downloadEles) {
                        if (!this.downloadEles.contains(tIMImage.getUuid())) {
                            this.downloadEles.add(tIMImage.getUuid());
                            final String str = TUIKitConstants.IMAGE_DOWNLOAD_DIR + tIMImage.getUuid();
                            tIMImage.getImage(str, new TIMCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.1
                                @Override // com.tencent.imsdk.TIMCallBack
                                public void onError(int i3, String str2) {
                                    MessageImageHolder.this.downloadEles.remove(tIMImage.getUuid());
                                    TUIKitLog.m5413e("MessageListAdapter img getImage", i3 + ":" + str2);
                                }

                                @Override // com.tencent.imsdk.TIMCallBack
                                public void onSuccess() {
                                    MessageImageHolder.this.downloadEles.remove(tIMImage.getUuid());
                                    messageInfo.setDataPath(str);
                                    GlideEngine.loadCornerImage(MessageImageHolder.this.contentImage, messageInfo.getDataPath(), null, 10.0f);
                                }
                            });
                        }
                    }
                } else {
                    i2++;
                }
            }
        } else {
            GlideEngine.loadCornerImage(this.contentImage, messageInfo.getDataPath(), null, 10.0f);
        }
        this.contentImage.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int i3 = 0;
                while (true) {
                    if (i3 >= imageList.size()) {
                        break;
                    }
                    TIMImage tIMImage2 = (TIMImage) imageList.get(i3);
                    if (tIMImage2.getType() == TIMImageType.Original) {
                        PhotoViewActivity.mCurrentOriginalImage = tIMImage2;
                        break;
                    }
                    i3++;
                }
                Intent intent = new Intent(TUIKit.getAppContext(), PhotoViewActivity.class);
                intent.addFlags(268435456);
                intent.putExtra(TUIKitConstants.IMAGE_DATA, messageInfo.getDataPath());
                intent.putExtra(TUIKitConstants.SELF_MESSAGE, messageInfo.isSelf());
                TUIKit.getAppContext().startActivity(intent);
            }
        });
        this.contentImage.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.3
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (MessageImageHolder.this.onItemClickListener == null) {
                    return true;
                }
                MessageImageHolder.this.onItemClickListener.onMessageLongClick(view, i, messageInfo);
                return true;
            }
        });
    }

    private void performCustomImage(final MessageInfo messageInfo, final int i) {
        if (messageInfo.getElement() instanceof TIMCustomElem) {
            if (!TextUtils.isEmpty(messageInfo.getDataPath())) {
                GlideEngine.loadCornerImage(this.contentImage, messageInfo.getDataPath(), null, 10.0f);
            }
            this.contentImage.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GlideEngine.loadImage((String) null, messageInfo.getDataPath(), new RequestListener<File>() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.4.1
                        @Override // com.bumptech.glide.p237e.RequestListener
                        public boolean onLoadFailed(GlideException qVar, Object obj, Target<File> hVar, boolean z) {
                            return false;
                        }

                        public boolean onResourceReady(File file, Object obj, Target<File> hVar, DataSource aVar, boolean z) {
                            PhotoViewActivity.mCurrentOriginalImage = null;
                            Intent intent = new Intent(TUIKit.getAppContext(), PhotoViewActivity.class);
                            intent.addFlags(268435456);
                            intent.putExtra(TUIKitConstants.IMAGE_DATA, file.getAbsolutePath());
                            intent.putExtra(TUIKitConstants.SELF_MESSAGE, messageInfo.isSelf());
                            TUIKit.getAppContext().startActivity(intent);
                            return false;
                        }
                    });
                }
            });
            this.contentImage.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.5
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (MessageImageHolder.this.onItemClickListener == null) {
                        return true;
                    }
                    MessageImageHolder.this.onItemClickListener.onMessageLongClick(view, i, messageInfo);
                    return true;
                }
            });
        }
    }

    private void performVideo(final MessageInfo messageInfo, final int i) {
        ImageView imageView = this.contentImage;
        imageView.setLayoutParams(getImageParams(imageView.getLayoutParams(), messageInfo));
        resetParentLayout();
        this.videoPlayBtn.setVisibility(0);
        this.videoDurationText.setVisibility(0);
        TIMElem element = messageInfo.getElement();
        if (element instanceof TIMVideoElem) {
            TIMVideoElem tIMVideoElem = (TIMVideoElem) element;
            final TIMVideo videoInfo = tIMVideoElem.getVideoInfo();
            if (!TextUtils.isEmpty(messageInfo.getDataPath())) {
                GlideEngine.loadCornerImage(this.contentImage, messageInfo.getDataPath(), null, 10.0f);
            } else {
                final TIMSnapshot snapshotInfo = tIMVideoElem.getSnapshotInfo();
                synchronized (this.downloadEles) {
                    if (!this.downloadEles.contains(snapshotInfo.getUuid())) {
                        this.downloadEles.add(snapshotInfo.getUuid());
                    }
                }
                final String str = TUIKitConstants.IMAGE_DOWNLOAD_DIR + tIMVideoElem.getSnapshotInfo().getUuid();
                tIMVideoElem.getSnapshotInfo().getImage(str, new TIMCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.6
                    @Override // com.tencent.imsdk.TIMCallBack
                    public void onError(int i2, String str2) {
                        MessageImageHolder.this.downloadEles.remove(snapshotInfo.getUuid());
                        TUIKitLog.m5413e("MessageListAdapter video getImage", i2 + ":" + str2);
                    }

                    @Override // com.tencent.imsdk.TIMCallBack
                    public void onSuccess() {
                        MessageImageHolder.this.downloadEles.remove(snapshotInfo.getUuid());
                        messageInfo.setDataPath(str);
                        GlideEngine.loadCornerImage(MessageImageHolder.this.contentImage, messageInfo.getDataPath(), null, 10.0f);
                    }
                });
            }
            String str2 = "00:" + videoInfo.getDuaration();
            if (videoInfo.getDuaration() < 10) {
                str2 = "00:0" + videoInfo.getDuaration();
            }
            this.videoDurationText.setText(str2);
            final String str3 = TUIKitConstants.VIDEO_DOWNLOAD_DIR + videoInfo.getUuid();
            File file = new File(str3);
            if (messageInfo.getStatus() == 2) {
                this.statusImage.setVisibility(8);
                this.sendingProgress.setVisibility(8);
            } else if (file.exists() && messageInfo.getStatus() == 1) {
                this.statusImage.setVisibility(8);
                this.sendingProgress.setVisibility(0);
            } else if (messageInfo.getStatus() == 3) {
                this.statusImage.setVisibility(0);
                this.sendingProgress.setVisibility(8);
            }
            this.msgContentFrame.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!MessageImageHolder.this.mClicking) {
                        MessageImageHolder.this.sendingProgress.setVisibility(0);
                        MessageImageHolder.this.mClicking = true;
                        if (new File(str3).exists()) {
                            MessageImageHolder.this.mAdapter.notifyItemChanged(i);
                            MessageImageHolder.this.mClicking = false;
                            MessageImageHolder.this.play(messageInfo);
                            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.7.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    MessageImageHolder.this.mClicking = false;
                                }
                            }, 200L);
                            return;
                        }
                        MessageImageHolder.this.getVideo(videoInfo, str3, messageInfo, true, i);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getVideo(TIMVideo tIMVideo, String str, final MessageInfo messageInfo, final boolean z, final int i) {
        tIMVideo.getVideo(str, new TIMCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.8
            @Override // com.tencent.imsdk.TIMCallBack
            public void onError(int i2, String str2) {
                ToastUtil.toastLongMessage("下载视频失败:" + i2 + ContainerUtils.KEY_VALUE_DELIMITER + str2);
                messageInfo.setStatus(6);
                MessageImageHolder.this.sendingProgress.setVisibility(8);
                MessageImageHolder.this.statusImage.setVisibility(0);
                MessageImageHolder.this.mAdapter.notifyItemChanged(i);
                MessageImageHolder.this.mClicking = false;
            }

            @Override // com.tencent.imsdk.TIMCallBack
            public void onSuccess() {
                MessageImageHolder.this.mAdapter.notifyItemChanged(i);
                if (z) {
                    MessageImageHolder.this.play(messageInfo);
                }
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageImageHolder.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MessageImageHolder.this.mClicking = false;
                    }
                }, 200L);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void play(MessageInfo messageInfo) {
        this.statusImage.setVisibility(8);
        this.sendingProgress.setVisibility(8);
        Intent intent = new Intent(TUIKit.getAppContext(), VideoViewActivity.class);
        intent.putExtra(TUIKitConstants.CAMERA_IMAGE_PATH, messageInfo.getDataPath());
        intent.putExtra(TUIKitConstants.CAMERA_VIDEO_PATH, messageInfo.getDataUri());
        intent.setFlags(268435456);
        TUIKit.getAppContext().startActivity(intent);
    }
}
