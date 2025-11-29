package com.one.tomato.thirdpart.ipfs;

import android.text.TextUtils;
import android.util.Pair;
import com.one.tomato.entity.p079db.SystemParam;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.LogUtil;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.callback.exception.CodeState;

public class IpfsUtil {
    public static SystemParam systemParam = DBUtil.getSystemParam();

    public static String getSyncProxyUrl(String str, String str2) {
        if (systemParam.IPFS_Switch == 0) {
            return str2;
        }
        try {
            LogUtil.m2060i("urlName = " + str + "\ncdnUrl = " + str2);
            Pair<String, CodeState> vodResourceUrl = IpfsSDK.getInstance().getVodResourceUrl(str, str2, 2000);
            String str3 = (String) vodResourceUrl.first;
            CodeState codeState = (CodeState) vodResourceUrl.second;
            if (TextUtils.isEmpty(str3)) {
                LogUtil.m2058e("获取节点代理地址失败, codeState = " + codeState.toString());
                str3 = str2;
            } else {
                LogUtil.m2060i("获取节点代理地址成功, codeState = " + codeState.toString());
            }
            int workMode = IpfsSDK.getInstance().getWorkMode(str3);
            if (workMode == 0) {
                LogUtil.m2060i("当前工作模式为 ： CDN模式");
            } else if (workMode != 1) {
                LogUtil.m2060i("当前工作模式为 ： 未知");
            } else {
                LogUtil.m2060i("当前工作模式为 ： P2P模式");
            }
            LogUtil.m2060i("proxyUrl = " + str3);
            return str3;
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    public static void syncStopAll() {
        if (systemParam.IPFS_Switch != 0) {
            IpfsSDK.getInstance().stopAll();
        }
    }

    public static void release() {
        if (systemParam.IPFS_Switch != 0) {
            IpfsSDK.getInstance().release();
        }
    }
}
