package com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMElem;
import com.tencent.imsdk.TIMFileElem;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import com.tencent.qcloud.tim.uikit.utils.FileUtil;
import com.tencent.qcloud.tim.uikit.utils.ToastUtil;

/* loaded from: classes.dex */
public class MessageFileHolder extends MessageContentHolder {
    private ImageView fileIconImage;
    private TextView fileNameText;
    private TextView fileSizeText;
    private TextView fileStatusText;

    public MessageFileHolder(View view) {
        super(view);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageEmptyHolder
    public int getVariableLayout() {
        return C4267R.C4270layout.message_adapter_content_file;
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageEmptyHolder
    public void initVariableViews() {
        this.fileNameText = (TextView) this.rootView.findViewById(C4267R.C4269id.file_name_tv);
        this.fileSizeText = (TextView) this.rootView.findViewById(C4267R.C4269id.file_size_tv);
        this.fileStatusText = (TextView) this.rootView.findViewById(C4267R.C4269id.file_status_tv);
        this.fileIconImage = (ImageView) this.rootView.findViewById(C4267R.C4269id.file_icon_iv);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageContentHolder
    public void layoutVariableViews(MessageInfo messageInfo, int i) {
        TIMElem element = messageInfo.getElement();
        if (element instanceof TIMFileElem) {
            TIMFileElem tIMFileElem = (TIMFileElem) element;
            final String dataPath = messageInfo.getDataPath();
            this.fileNameText.setText(tIMFileElem.getFileName());
            this.fileSizeText.setText(FileUtil.FormetFileSize(tIMFileElem.getFileSize()));
            this.msgContentFrame.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageFileHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ToastUtil.toastLongMessage("文件路径:" + dataPath);
                }
            });
            if (messageInfo.getStatus() == 2 || messageInfo.getStatus() == 0) {
                this.fileStatusText.setText(C4267R.string.sended);
            } else if (messageInfo.getStatus() == 4) {
                this.fileStatusText.setText(C4267R.string.downloading);
            } else if (messageInfo.getStatus() == 6) {
                this.fileStatusText.setText(C4267R.string.downloaded);
            } else if (messageInfo.getStatus() == 5) {
                this.fileStatusText.setText(C4267R.string.un_download);
                this.msgContentFrame.setOnClickListener(new View$OnClickListenerC44342(messageInfo, tIMFileElem, dataPath));
            }
        }
    }

    /* renamed from: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageFileHolder$2 */
    /* loaded from: classes.dex */
    class View$OnClickListenerC44342 implements View.OnClickListener {
        final /* synthetic */ TIMFileElem val$fileElem;
        final /* synthetic */ MessageInfo val$msg;
        final /* synthetic */ String val$path;

        View$OnClickListenerC44342(MessageInfo messageInfo, TIMFileElem tIMFileElem, String str) {
            this.val$msg = messageInfo;
            this.val$fileElem = tIMFileElem;
            this.val$path = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$msg.setStatus(4);
            MessageFileHolder.this.sendingProgress.setVisibility(0);
            MessageFileHolder.this.fileStatusText.setText(C4267R.string.downloading);
            this.val$fileElem.getToFile(this.val$path, new TIMCallBack() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageFileHolder.2.1
                @Override // com.tencent.imsdk.TIMCallBack
                public void onError(int i, String str) {
                    ToastUtil.toastLongMessage("getToFile fail:" + i + ContainerUtils.KEY_VALUE_DELIMITER + str);
                    MessageFileHolder.this.fileStatusText.setText(C4267R.string.un_download);
                    MessageFileHolder.this.sendingProgress.setVisibility(8);
                }

                @Override // com.tencent.imsdk.TIMCallBack
                public void onSuccess() {
                    View$OnClickListenerC44342.this.val$msg.setDataPath(View$OnClickListenerC44342.this.val$path);
                    MessageFileHolder.this.fileStatusText.setText(C4267R.string.downloaded);
                    View$OnClickListenerC44342.this.val$msg.setStatus(6);
                    MessageFileHolder.this.sendingProgress.setVisibility(8);
                    MessageFileHolder.this.msgContentFrame.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageFileHolder.2.1.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            ToastUtil.toastLongMessage("文件路径:" + View$OnClickListenerC44342.this.val$path);
                        }
                    });
                }
            });
        }
    }
}
