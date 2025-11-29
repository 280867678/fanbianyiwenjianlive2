package com.tencent.cos.xml.utils;

import android.text.TextUtils;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes2.dex */
public class URLEncodeUtils {
    public static String cosPathEncode(String str) throws CosXmlClientException {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        try {
            String[] split = str.split("/", -1);
            int length = split.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 != 0 || !"".equals(split[i2])) {
                    if (length > 1 && i2 == length - 1 && "".equals(split[i2])) {
                        break;
                    }
                    if (!"".equals(split[i2])) {
                        String[] split2 = split[i2].split(ConstantUtils.PLACEHOLDER_STR_ONE, -1);
                        int length2 = split2.length;
                        for (int i3 = 0; i3 < length2; i3++) {
                            if (i3 != 0 || !"".equals(split2[i3])) {
                                if (length2 > 1 && i3 == length2 - 1 && "".equals(split2[i3])) {
                                    break;
                                }
                                sb.append(URLEncoder.encode(split2[i3], EncryptUtil.CHARSET));
                                if (i3 != length2 - 1) {
                                    sb.append("%20");
                                }
                            } else {
                                sb.append("%20");
                            }
                        }
                    }
                    if (i2 != length - 1) {
                        sb.append("/");
                    }
                } else {
                    sb.append(IOUtils.DIR_SEPARATOR_UNIX);
                }
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e2) {
            throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), e2);
        }
    }
}
