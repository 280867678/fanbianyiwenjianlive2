package com.umeng.socialize.bean;

import com.tencent.rtmp.TXLiveConstants;
import com.umeng.socialize.utils.C16509h;

/* loaded from: classes5.dex */
public enum UmengErrorCode {
    UnKnowCode(2000),
    AuthorizeFailed(TXLiveConstants.PLAY_EVT_RTMP_STREAM_BEGIN),
    ShareFailed(TXLiveConstants.PLAY_EVT_RCV_FIRST_I_FRAME),
    RequestForUserProfileFailed(TXLiveConstants.PLAY_EVT_PLAY_BEGIN),
    ShareDataNil(TXLiveConstants.PLAY_EVT_PLAY_BEGIN),
    ShareDataTypeIllegal(TXLiveConstants.PLAY_EVT_PLAY_BEGIN),
    NotInstall(TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER);
    

    /* renamed from: a */
    private final int f50798a;

    UmengErrorCode(int i) {
        this.f50798a = i;
    }

    public String getMessage() {
        if (this == UnKnowCode) {
            return m23291a() + "未知错误----";
        } else if (this == AuthorizeFailed) {
            return m23291a() + "授权失败----";
        } else if (this == ShareFailed) {
            return m23291a() + "分享失败----";
        } else if (this == RequestForUserProfileFailed) {
            return m23291a() + "获取用户资料失败----";
        } else if (this == ShareDataNil) {
            return m23291a() + "分享内容为空";
        } else if (this == ShareDataTypeIllegal) {
            return m23291a() + "分享内容不合法----";
        } else if (this != NotInstall) {
            return "unkonw";
        } else {
            return m23291a() + "没有安装应用 点击查看错误：" + C16509h.f51802I;
        }
    }

    /* renamed from: a */
    private String m23291a() {
        return "错误码：" + this.f50798a + " 错误信息：";
    }
}
