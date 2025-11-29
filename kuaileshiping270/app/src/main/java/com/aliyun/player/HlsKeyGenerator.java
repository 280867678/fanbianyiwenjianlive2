package com.aliyun.player;

import com.aliyun.utils.NativeLoader;

/* loaded from: classes3.dex */
public class HlsKeyGenerator {
    public static HlsKeyGenerator instance = null;
    public OnKeyGenerateListener mOnKeyGenerateListener = null;

    /* loaded from: classes3.dex */
    public interface OnKeyGenerateListener {
        byte[] getHlsKey(String str);

        void onHlsKeyInfoInit(String str, int i);
    }

    static {
        NativeLoader.loadPlayer();
    }

    public static byte[] getHlsKey(String str) {
        OnKeyGenerateListener onKeyGenerateListener = getInstance().mOnKeyGenerateListener;
        if (onKeyGenerateListener != null) {
            return onKeyGenerateListener.getHlsKey(str);
        }
        return null;
    }

    public static HlsKeyGenerator getInstance() {
        if (instance == null) {
            synchronized (HlsKeyGenerator.class) {
                if (instance == null) {
                    instance = new HlsKeyGenerator();
                }
            }
        }
        return instance;
    }

    public static void onHlsKeyInfoInit(String str, int i) {
        OnKeyGenerateListener onKeyGenerateListener = getInstance().mOnKeyGenerateListener;
        if (onKeyGenerateListener != null) {
            onKeyGenerateListener.onHlsKeyInfoInit(str, i);
        }
    }

    public void setOnKeyGenerateListener(OnKeyGenerateListener onKeyGenerateListener) {
        this.mOnKeyGenerateListener = onKeyGenerateListener;
    }
}
