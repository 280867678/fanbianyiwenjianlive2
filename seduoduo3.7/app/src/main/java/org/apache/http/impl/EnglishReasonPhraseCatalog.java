package org.apache.http.impl;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Locale;
import org.apache.http.ReasonPhraseCatalog;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class EnglishReasonPhraseCatalog implements ReasonPhraseCatalog {

    /* renamed from: a */
    public static final EnglishReasonPhraseCatalog f43066a = new EnglishReasonPhraseCatalog();

    /* renamed from: b */
    public static final String[][] f43067b = {null, new String[3], new String[8], new String[8], new String[25], new String[8]};

    static {
        m1666a(200, "OK");
        m1666a((int) TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, "Created");
        m1666a((int) TbsListener.ErrorCode.APK_PATH_ERROR, "Accepted");
        m1666a((int) TbsListener.ErrorCode.APK_INVALID, "No Content");
        m1666a(301, "Moved Permanently");
        m1666a((int) TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, "Moved Temporarily");
        m1666a((int) TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, "Not Modified");
        m1666a((int) TbsListener.ErrorCode.INFO_CODE_BASE, "Bad Request");
        m1666a((int) TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_INNER, "Unauthorized");
        m1666a((int) TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR, "Forbidden");
        m1666a((int) TbsListener.ErrorCode.INFO_DISABLE_X5, "Not Found");
        m1666a((int) TbsListener.ErrorCode.INFO_CODE_MINIQB, "Internal Server Error");
        m1666a((int) TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS, "Not Implemented");
        m1666a((int) TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE, "Bad Gateway");
        m1666a(503, "Service Unavailable");
        m1666a(100, "Continue");
        m1666a((int) TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, "Temporary Redirect");
        m1666a((int) TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, "Method Not Allowed");
        m1666a((int) TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE, "Conflict");
        m1666a((int) TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX, "Precondition Failed");
        m1666a((int) TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX, "Request Too Long");
        m1666a((int) TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED, "Request-URI Too Long");
        m1666a((int) TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT, "Unsupported Media Type");
        m1666a(300, "Multiple Choices");
        m1666a((int) TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, "See Other");
        m1666a(305, "Use Proxy");
        m1666a((int) TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, "Payment Required");
        m1666a((int) TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, "Not Acceptable");
        m1666a((int) TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5, "Proxy Authentication Required");
        m1666a((int) TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, "Request Timeout");
        m1666a(101, "Switching Protocols");
        m1666a((int) TbsListener.ErrorCode.APK_VERSION_ERROR, "Non Authoritative Information");
        m1666a((int) TbsListener.ErrorCode.UNZIP_DIR_ERROR, "Reset Content");
        m1666a((int) TbsListener.ErrorCode.UNZIP_IO_ERROR, "Partial Content");
        m1666a((int) TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, "Gateway Timeout");
        m1666a((int) TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, "Http Version Not Supported");
        m1666a((int) TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE, "Gone");
        m1666a((int) TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON, "Length Required");
        m1666a((int) TbsListener.ErrorCode.INFO_USE_BACKUP_FILE_INSTALL_BY_SERVER, "Requested Range Not Satisfiable");
        m1666a((int) TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, "Expectation Failed");
        m1666a(102, "Processing");
        m1666a((int) TbsListener.ErrorCode.UNZIP_OTHER_ERROR, "Multi-Status");
        m1666a(422, "Unprocessable Entity");
        m1666a((int) TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, "Insufficient Space On Resource");
        m1666a(420, "Method Failure");
        m1666a(423, "Locked");
        m1666a((int) TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT, "Insufficient Storage");
        m1666a(424, "Failed Dependency");
    }

    @Override // org.apache.http.ReasonPhraseCatalog
    /* renamed from: a */
    public String mo1665a(int i, Locale locale) {
        boolean z = i >= 100 && i < 600;
        Args.m473a(z, "Unknown category for status code " + i);
        int i2 = i / 100;
        int i3 = i - (i2 * 100);
        String[][] strArr = f43067b;
        if (strArr[i2].length > i3) {
            return strArr[i2][i3];
        }
        return null;
    }

    /* renamed from: a */
    public static void m1666a(int i, String str) {
        int i2 = i / 100;
        f43067b[i2][i - (i2 * 100)] = str;
    }
}
