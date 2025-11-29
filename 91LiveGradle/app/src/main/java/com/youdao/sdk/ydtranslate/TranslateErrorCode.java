package com.youdao.sdk.ydtranslate;

import com.netease.nis.captcha.Captcha;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsReaderView;
import com.zzz.ipfssdk.callback.exception.CodeState;

/* loaded from: classes3.dex */
public enum TranslateErrorCode {
    NO_OFFLINE_RESOURCE_ERROR("No offline resource.", 5),
    CONTEXT_ERROR("context is null.", 4),
    JSON_PARSE_PARAMETER_ERROR("inputs and parameters are mismatch.", 3),
    JSON_PARSE_ERROR("parse errorcode error.", 2),
    HTTP_REQUEST_ERROR("Http request error.", 1),
    STORAGE_PERMISSION_ERROR("Storage permission request.", 0),
    INPUT_PARAM_ILLEGAL("input paramters is illegal", 100),
    INPUT_PARAM_ILLEGAL_MUST("input paramters must be filled", 101),
    INPUT_PARAM_ILLEGAL_NOT_SPPORT_LANG("not support langage", 102),
    INPUT_PARAM_ILLEGAL_TEXT_TOO_LONG("input text is too long", 103),
    INPUT_PARAM_ILLEGAL_VER_NOT_SUPPORTED("api version is not supported", 104),
    INPUT_PARAM_ILLEGAL_SIGN_NOT_SUPPORTED("request sign is not supported", 105),
    INPUT_PARAM_ILLEGAL_RESPONSE("response is illegal", 106),
    INPUT_PARAM_ILLEGAL_ENCRYPT("encryption is illegal", 107),
    INPUT_PARAM_ILLEGAL_KEY_INVALID("app key is not valid", 108),
    INVALID_BATCH_LOG("batchlog is not valid", 109),
    INVALID_INSTANCE_KEY("instance is not valid", 110),
    INVALID_DEVELOPERID("develop id is not valid", 111),
    INVALID_PRODUCTID("productid is not valid", 112),
    INVALID_TEXTS_INPUT("request text is null", 113),
    INPUT_DECRYPTION_ERROR("server decryption fails.", TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM),
    INPUT_DECRYPTION_ERROR_SIGN("server sign do not matchs.", TbsListener.ErrorCode.APK_PATH_ERROR),
    INVALID_IP("invalid access ip.", TbsListener.ErrorCode.APK_VERSION_ERROR),
    SERVER_LOOKUP_DICT_ERROR("lookup of dict error.", 301),
    SERVER_LOOKUP_MINORITY_ERROR("lookup of minority language error.", TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY),
    SERVER_LOOKUP_ERROR("lookup of server error.", TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER),
    ACCOUNT_OVERDUE_BILL("acount overdue bills error.", TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_INNER),
    TRANS_MAX_QUERY_COUNT_ERROR("more than the maximum number of queries.", TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON),
    TRANS_MAX_QUERY_LENGTH_ERROR("more than the maximum characters of queries.", TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX),
    TRANS_LANGUAGE_ERROR("not support translate language.", Captcha.WEB_VIEW_HTTP_ERROR),
    TRANS_CHARACTER_ERROR("synthetic character is too long.", Captcha.WEB_VIEW_HTTPS_ERROR),
    TRANS_SPEECH_FORMAT_ERROR("unsupported audio file types.", 2005),
    TRANS_SPEECH_SOUND_ERROR("unsupported sound file types.", 2006),
    TRANS_SPEECH_DECRYPT_ERROR("decryption failure.", 2201),
    TRANS_SPEECH_SERVER_ERROR("server failure.", 2301),
    TRANS_SPEECH_FREQUENCY_ERROR("limited access frequency, please visit later.", 2411),
    TRANS_SPEECH_MAX_QUERY_LENGTH_ERROR("more than the maximum characters of queries.", 2412),
    TRANS_SPEECH_SOUND_FORMAT_ERROR("unsupported audio types.", CodeState.CODES.CODE_QUERY_RESOURCE_TOKEN_ERROR),
    TRANS_SPEECH_SOUND_RATE_ERROR("unsupported audio rate.", CodeState.CODES.CODE_QUERY_RESOURCE_NO_THIS_RESOURCE),
    TRANS_SPEECH_SOUND_CHANNEL_ERROR("unsupported audio channel.", CodeState.CODES.CODE_QUERY_RESOURCE_ROOTNODE_NOT_EXIST),
    TRANS_SPEECH_SOUND_UPLOADTYPE_ERROR("unsupported audio translate type.", CodeState.CODES.CODE_QUERY_RESOURCE_NODE_NOT_EXIST),
    TRANS_SPEECH_SOUND_LANGUAGE_ERROR("unsupported audio translate type.", CodeState.CODES.CODE_QUERY_RESOURCE_BACK2SRC_NOT_COMPLETED),
    TRANS_SPEECH_SOUND_RECOGNIZE_ERROR("unsupported audio translate type.", CodeState.CODES.CODE_QUERY_RESOURCE_P2P_DISABLE),
    TRANS_SPEECH_SOUND_LARGE_ERROR("audio file is too large.", CodeState.CODES.CODE_QUERY_RESOURCE_PARAM_ERROR),
    TRANS_SPEECH_SOUND_LONG_ERROR("audio file is too long.", CodeState.CODES.CODE_QUERY_RESOURCE_NORMAL),
    TRANS_SPEECH_SOUND_AUDIO_TYPE_ERROR("audio file formate is not support.", CodeState.CODES.CODE_QUERY_RESOURCE_HTTP_REQUEST_ERR),
    TRANS_SPEECH_SOUND_VOICE_TYPE_ERROR("audio voice is not support.", CodeState.CODES.CODE_QUERY_RESOURCE_HTTP_REQUEST_ERR),
    TRANS_SPEECH_SOUND_DECRYPT_ERROR("audio decrypt error.", 3201),
    TRANS_SPEECH_RECOGNIZE_ERROR("audio recognize error.", 3301),
    TRANS_SPEECH_TRANSLATE_ERROR("audio translate error.", 3302),
    TRANS_SPEECH_TRANSLATE_SERVER_ERROR("audio translate server error.", 3303),
    TRANS_SPEECH_TRANSLATE_FREQUENCY_ERROR("limited access frequency, please visit later.", 3411),
    TRANS_SPEECH_TRANSLATE_MAX_QUERY_LENGTH_ERROR("more than the maximum characters of queries.", 3412),
    TRANS_UNSUPPORT_OCRTYPE("unsupported ocr types.", TbsReaderView.ReaderCallback.HIDDEN_BAR),
    TRANS_UNSUPPORT_OCR_IMG_TYPE("unsupported ocr image type.", TbsReaderView.ReaderCallback.SHOW_BAR),
    TRANS_UNSUPPORT_OCR_LANG_TYPE("unsupported ocr language type.", TbsReaderView.ReaderCallback.COPY_SELECT_TEXT),
    TRANS_QUERY_IMAGE_TOO_LARGE("ocr image is too large.", TbsReaderView.ReaderCallback.SEARCH_SELECT_TEXT),
    TRANS_UNSUPPORT_OCR_IMG_FILE("unsupported ocr image file.", TbsReaderView.ReaderCallback.READER_TOAST),
    TRANS_EMPTY_IMG_FILE("image file is null.", TbsReaderView.ReaderCallback.SHOW_DIALOG),
    TRANS_IMG_DECRYPT_ERROR("decrypt image error.", 5201),
    TRANS_OCR_PARA_QUERY_FAILED("ocr translate error.", 5301),
    TRANS_OCR_MAX_QUERY_COUNT_ERROR("more than the maximum sizes of queries.", 5411),
    TRANS_OCR_MAX_QUERY_SIZE_ERROR("more than the maximum characters of queries.", 5412),
    UN_SPECIFIC_ERROR("un specific error.");
    
    private final int code;
    private final String message;

    public int getCode() {
        return this.code;
    }

    TranslateErrorCode(String str) {
        this.message = str;
        this.code = 0;
    }

    TranslateErrorCode(String str, int i) {
        this.message = str;
        this.code = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.message;
    }
}
