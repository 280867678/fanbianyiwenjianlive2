package p477jc.imui.messages;

import p477jc.imui.commons.models.IMessage;

/* renamed from: jc.imui.messages.CustomMsgConfig */
/* loaded from: classes.dex */
public class CustomMsgConfig {
    private Class<? extends BaseMessageViewHolder<? extends IMessage>> mClass;
    private boolean mIsSender;
    private int mResId;
    private int mViewType;

    public CustomMsgConfig(int i, int i2, boolean z, Class<? extends BaseMessageViewHolder<? extends IMessage>> cls) {
        this.mViewType = i;
        this.mResId = i2;
        this.mIsSender = z;
        this.mClass = cls;
    }

    public void setViewType(int i) {
        this.mViewType = i;
    }

    public int getViewType() {
        return this.mViewType;
    }

    public void setResourceId(int i) {
        this.mResId = i;
    }

    public int getResourceId() {
        return this.mResId;
    }

    public void setIsSender(boolean z) {
        this.mIsSender = z;
    }

    public boolean getIsSender() {
        return this.mIsSender;
    }

    public void setClazz(Class<? extends BaseMessageViewHolder<? extends IMessage>> cls) {
        this.mClass = cls;
    }

    public Class<? extends BaseMessageViewHolder<? extends IMessage>> getClazz() {
        return this.mClass;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    /* renamed from: jc.imui.messages.CustomMsgConfig$Builder */
    /* loaded from: classes.dex */
    public static class Builder {
        private Class<? extends BaseMessageViewHolder<? extends IMessage>> mClass;
        private boolean mIsSender;
        private int mResId;
        private int mViewType;

        public Builder setViewType(int i) {
            this.mViewType = i;
            return this;
        }

        public Builder setResourceId(int i) {
            this.mResId = i;
            return this;
        }

        public Builder setIsSender(boolean z) {
            this.mIsSender = z;
            return this;
        }

        public Builder setClass(Class<? extends BaseMessageViewHolder<? extends IMessage>> cls) {
            this.mClass = cls;
            return this;
        }

        public CustomMsgConfig build() {
            return new CustomMsgConfig(this.mViewType, this.mResId, this.mIsSender, this.mClass);
        }
    }
}
