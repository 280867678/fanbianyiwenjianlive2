package com.alipay.share.sdk.openapi;

import android.os.Bundle;
import android.util.Log;
import com.alipay.share.sdk.Constant;
import com.alipay.share.sdk.openapi.APMediaMessage;

/* loaded from: classes2.dex */
public class SendMessageToZFB {

    /* loaded from: classes2.dex */
    public static class Resp extends BaseResp {
        @Override // com.alipay.share.sdk.openapi.BaseResp
        final boolean checkArgs() {
            return true;
        }

        @Override // com.alipay.share.sdk.openapi.BaseResp
        public int getType() {
            return 1;
        }

        public Resp() {
        }

        public Resp(Bundle bundle) {
            fromBundle(bundle);
        }

        @Override // com.alipay.share.sdk.openapi.BaseResp
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
        }

        @Override // com.alipay.share.sdk.openapi.BaseResp
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
        }
    }

    /* loaded from: classes2.dex */
    public static class Req extends BaseReq {
        private static final String TAG = "APSDK.SendToZFB.Req";
        public static final int ZFBSceneSession = 0;
        public static final int ZFBSceneTimeLine = 1;
        public APMediaMessage message;
        public int scene = 0;

        @Override // com.alipay.share.sdk.openapi.BaseReq
        public int getType() {
            return 1;
        }

        public Req() {
        }

        public Req(Bundle bundle) {
            fromBundle(bundle);
        }

        @Override // com.alipay.share.sdk.openapi.BaseReq
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.message = APMediaMessage.Builder.fromBundle(bundle);
            this.scene = bundle.getInt(Constant.EXTRA_SEND_MESSAGE_SCENE);
        }

        @Override // com.alipay.share.sdk.openapi.BaseReq
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putAll(APMediaMessage.Builder.toBundle(this.message));
            bundle.putInt(Constant.EXTRA_SEND_MESSAGE_SCENE, this.scene);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.alipay.share.sdk.openapi.BaseReq
        public final boolean checkArgs() {
            APMediaMessage aPMediaMessage = this.message;
            if (aPMediaMessage != null) {
                return aPMediaMessage.checkArgs();
            }
            Log.e(TAG, "checkArgs fail ,message is null");
            return false;
        }
    }
}
