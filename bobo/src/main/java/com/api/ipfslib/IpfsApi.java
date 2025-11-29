package com.api.ipfslib;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.callback.ResultCallBack;
import java.io.File;

public class IpfsApi {
    private static final String CACHE_PATH = (Environment.getExternalStorageDirectory().getPath() + "/avbobo/Ipfs");
    private static final String TAG = "IpfsAction";
    private OnInitListener listener;
    private Context mContext;

    interface OnIPFSResultCallback {
        void onFail(String str);

        void onSuccess(String str);
    }

    interface OnInitListener {
        void onFail();

        void onSuccess();
    }

    private static class SingletonHolder {
        private static final IpfsApi INSTANCE = new IpfsApi();

        private SingletonHolder() {
        }
    }

    public static IpfsApi getSingleton() {
        return SingletonHolder.INSTANCE;
    }

    public void initSdk(Context context, String str, String str2, OnInitListener onInitListener) {
        this.mContext = context;
        if (onInitListener != null) {
            this.listener = onInitListener;
        }
        IpfsSDK.getInstance().setEnableLog(false);
        setCdnAutoEnable(true);
        try {
            if (str2.lastIndexOf(File.separator) != str2.length() - 1) {
                str2 = str2 + File.separator;
            }
            IpfsSDK.getInstance().init(context, str, str2, CACHE_PATH);
            onInitListener.onSuccess();
        } catch (Exception e) {
            e.printStackTrace();
            if (onInitListener != null) {
                onInitListener.onFail();
            }
        }
    }

    public boolean isCdnEnable() {
        return IpfsSDK.getInstance().isCdnEnable();
    }

    public void setCdnAutoEnable(boolean z) {
        IpfsSDK.getInstance().setCdnAutoEnable(z);
    }

    public boolean isProxyWorkMode(String str) {
        return str.contains("127.0.0.1");
    }

    public int getWorkMode(String str) {
        return IpfsSDK.getInstance().getWorkMode(str);
    }

    public void getVodResourceUrl(String str, final String str2, int i, final OnIPFSResultCallback onIPFSResultCallback) {
        IpfsSDK.getInstance().getVodResourceUrl(str, str2, i, false, new ResultCallBack() {
            /* class com.api.ipfslib.IpfsApi.AnonymousClass1 */

            @Override // com.zzz.ipfssdk.callback.ResultCallBack
            public void onResult(String str, int i, String str2) {
                if (i != 0 || TextUtils.isEmpty(str)) {
                    Log.e(IpfsApi.TAG, "获取代理Url失败>>errorCode>>" + i + ">>errorMsg>>" + str2);
                    OnIPFSResultCallback onIPFSResultCallback = onIPFSResultCallback;
                    if (onIPFSResultCallback != null) {
                        onIPFSResultCallback.onFail(str2);
                        return;
                    }
                    return;
                }
                OnIPFSResultCallback onIPFSResultCallback2 = onIPFSResultCallback;
                if (onIPFSResultCallback2 != null) {
                    onIPFSResultCallback2.onSuccess(str);
                }
            }
        });
    }

    public void stop(String str) {
        IpfsSDK.getInstance().stop(str);
    }

    public void stopAll() {
        IpfsSDK.getInstance().stopAll();
    }

    public void release() {
        IpfsSDK.getInstance().stopAll();
    }
}
