package com.gen.p060mh.webapps.modules;

import com.gen.p060mh.webapps.listener.IErrorInfo;
import com.tencent.smtt.sdk.TbsListener;

/* renamed from: com.gen.mh.webapps.modules.LoadErrorInfo */
public enum LoadErrorInfo implements IErrorInfo {
    UNKNOWN_TYPE(TbsListener.ErrorCode.INFO_CODE_BASE, "不能识别小程序"),
    CHECK_FAIL(TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_INNER, "验证失败"),
    LOAD_FAIL(TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, "加载失败"),
    UNZIP_FAIL(300, "解压失败"),
    FILE_INFO_FAIL(301, "不能获取文件信息"),
    CREATE_DIR_FAIL(TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, "增量更新,创建目录失败"),
    WRITE_FILE_FAIL(TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, "增量更新,写入文件失败"),
    DOWNLOAD_FILE_FAIL(TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, "增量更新,下载文件失败"),
    REQUEST_LIST_FAIL(305, "增量更新,请求列表失败"),
    NO_REQUEST_URL(TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, "完整更新,无请求地址"),
    REQUEST_FINISH(TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, "完整更新,请求已经结束"),
    GET_RANGE_FAIL(TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL, "完整更新,获得文件容量失败"),
    SAVE_INFO_FAIL(309, "完整更新,保存文件信息失败"),
    FILE_EMPTY(310, "完整更新,文件为空"),
    DOWNLOAD_ZIP_FAIL(311, "完整更新,下载失败"),
    NO_NETWORK(200, "无网络"),
    NO_API_HOST(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, "没有API HOST"),
    NO_AUTHORIZE_ID(TbsListener.ErrorCode.APK_PATH_ERROR, "没有授权ID"),
    OTHER_ERROR(TbsListener.ErrorCode.APK_VERSION_ERROR, "其他异常");
    
    private String appId;
    private int code;
    private String message;

    @Override // com.gen.p060mh.webapps.listener.IErrorInfo
    public String toString() {
        return this.appId + " | " + this.code + " | " + this.message;
    }

    private LoadErrorInfo(int i, String str) {
        this.code = i;
        this.message = str;
    }

    @Override // com.gen.p060mh.webapps.listener.IErrorInfo
    public int getCode() {
        return this.code;
    }

    @Override // com.gen.p060mh.webapps.listener.IErrorInfo
    public String getMessage() {
        return this.message;
    }

    @Override // com.gen.p060mh.webapps.listener.IErrorInfo
    public String getAppId() {
        return this.appId;
    }

    @Override // com.gen.p060mh.webapps.listener.IErrorInfo
    public void setAppInfo(String str) {
        this.appId = str;
    }
}
